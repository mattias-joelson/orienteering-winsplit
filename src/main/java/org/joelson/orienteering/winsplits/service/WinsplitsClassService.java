package org.joelson.orienteering.winsplits.service;

import org.joelson.orienteering.common.exception.ElementNotFoundException;
import org.joelson.orienteering.winsplits.dto.ClassResultDto;
import org.joelson.orienteering.winsplits.dto.LegDTO;
import org.joelson.orienteering.winsplits.dto.LegResultDTO;
import org.joelson.orienteering.winsplits.dto.ParticipantDTO;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class WinsplitsClassService {

    private static final String BOMMAD_TID = "Bommad tid: ";
    private static final String ESTIMATED = "Uppskattad tid";

    @Value("${winsplits.default.url}")
    String defaultUrl;

    @Value("${winsplits.table.url}")
    String tableUrl;

    public ClassResultDto getClassParticipants(int databaseId, int categoryId) {
        Document document = getTableDocument(databaseId, categoryId);
        Element table = document.getElementsByTag("table").first();
        if (table == null || table.childrenSize() == 0) {
            throw new ElementNotFoundException(
                    "Winsplits databaseId=" + databaseId + ", categoryId=" + categoryId + " not found.",
                    Map.of("databaseId", databaseId, "categoryId", categoryId));
        }
        Element tbody = table.child(0);

        List<LegDTO> legs = parseLegs(tbody.child(1));
        List<ParticipantDTO> participants = new ArrayList<>();
        for (int row = 2; row < tbody.childrenSize(); row += 2) {
            participants.add(parseParticipant(tbody.child(row), tbody.child(row + 1)));
        }
        return new ClassResultDto(legs, participants);
    }

    private Document getTableDocument(int databaseId, int categoryId) {
        try {
            Connection session = Jsoup.newSession();

            // 1. Initiate session through default.asp
            session.newRequest(
                            String.format("%s?page=table&databaseId=%d&categoryId=%d", defaultUrl, databaseId,
                                    categoryId))
                    .get();

            // 2. POST settings direct to default.asp in same session
            String postUrl = String.format("%s?page=table&databaseId=%d&categoryId=%d", defaultUrl, databaseId,
                    categoryId);

            session.newRequest(postUrl)
                    .data("settingsFontSize", "8")
                    .data("settingsStartTimes", "on")
                    .data("settingsShowPlaces", "on")
                    .data("settingsFinishTimes", "on")
                    .data("settingsToolTips", "on")
                    .data("settingsTimeLossConditionTime", "0.20")
                    .data("settingsTimeLossConditionPercent", "20")
                    .data("updateSettings", "OK") // SUBMIT setting must be provided
                    .method(Connection.Method.POST)
                    .execute();

            // 3. GET table.asp in same session
            return session.newRequest(
                            String.format("%s?databaseId=%d&categoryId=%d", tableUrl, databaseId, categoryId))
                    .get();
        } catch (IOException e) {
            throw new RuntimeException("Winsplits databaseId=" + databaseId + ", categoryId=" + categoryId, e);
        }
    }

    private List<LegDTO> parseLegs(Element controlRow) {
        List<Integer> controlNumbers = new ArrayList<>();
        for (int leg = 1; leg < controlRow.childrenSize() - 2; leg += 1) {
            String legText = controlRow.child(leg).text();
            int startParenthesis = legText.lastIndexOf('(');
            int endParenthesis = legText.lastIndexOf(')');
            int controlNumber = Integer.parseInt(legText.substring(startParenthesis + 1, endParenthesis));
            controlNumbers.add(controlNumber);
        }
        List<LegDTO> legs = new ArrayList<>(controlNumbers.size() + 1);
        legs.add(new LegDTO(LegDTO.START_OR_FINISH_CONTROL, controlNumbers.getFirst()));
        for (int control = 1; control < controlNumbers.size(); control += 1) {
            legs.add(new LegDTO(legs.getLast().toControl(), controlNumbers.get(control)));
        }
        legs.add(new LegDTO(controlNumbers.getLast(), LegDTO.START_OR_FINISH_CONTROL));
        return legs;
    }

    private ParticipantDTO parseParticipant(Element row0, Element row1) {
        String position = row0.child(0).text();
        String name = row0.child(1).text();
        String startTime = row0.child(2).text();
        String finishTime = row0.child(3).text();
        String club = row1.child(0).text();
        List<LegResultDTO> legResults = new ArrayList<>();
        for (int column = 5; column < row0.childrenSize(); column += 2) {
            String durationString = row0.child(column).text();
            if (durationString.equals(name)) {
                break;
            }
            AnalysisContent analysisContent0 = parseAnalysisContent(row0.child(column));
            String totalDurationString = row1.child(column - 4).text();
            AnalysisContent analysisContent1 = parseAnalysisContent(row1.child(column - 4));
            legResults.add(new LegResultDTO(parseDuration(durationString), analysisContent0.bomDuration,
                    analysisContent0.estimated, parseDuration(totalDurationString), analysisContent1.estimated));
        }
        return new ParticipantDTO(name, club, position, startTime, finishTime, legResults);
    }

    private record AnalysisContent(Duration bomDuration, boolean estimated) {
    }

    private static AnalysisContent parseAnalysisContent(Element cell) {
        if (cell.childrenSize() > 0) {
            Attribute attribute = cell.child(0).attribute("title");
            if (attribute != null) {
                String analysis = attribute.getValue();
                if (analysis.contains(BOMMAD_TID)) {
                    if (analysis.contains(ESTIMATED)) {
                        throw new IllegalStateException("Both bom and estimated: " + analysis);
                    }
                    return new AnalysisContent(
                            parseDuration(analysis.substring(analysis.indexOf(BOMMAD_TID) + BOMMAD_TID.length())),
                            false);
                } else if (analysis.contains(ESTIMATED)) {
                    return new AnalysisContent(null, true);
                }
            }
        }
        return new AnalysisContent(null, false);
    }

    private static Duration parseDuration(String s) {
        if (s.isEmpty()) {
            return null;
        }
        int minutesDivider = s.indexOf(':');
        int hours = (minutesDivider > 0) ? Integer.parseInt(s.substring(0, minutesDivider)) : 0;
        int secondsDivider = s.indexOf('.');
        int minutes = Integer.parseInt(s.substring(minutesDivider + 1, secondsDivider));
        int seconds = Integer.parseInt(s.substring(secondsDivider + 1));
        return Duration.ofHours(hours).plusMinutes(minutes).plusSeconds(seconds);
    }
}
