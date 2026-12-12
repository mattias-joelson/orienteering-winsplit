package org.joelson.orienteering.eventclassparticipantresult.service;

import lombok.AllArgsConstructor;
import org.joelson.orienteering.common.exception.ElementNotFoundException;
import org.joelson.orienteering.eventclassparticipantresult.dto.EventClassParticipantResult;
import org.joelson.orienteering.eventclassparticipantresult.dto.EventClassParticipantStatus;
import org.joelson.orienteering.eventclassparticipantresult.entity.EventClassParticipantResultEntity;
import org.joelson.orienteering.eventclassparticipantresult.repository.EventClassParticipantResultRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Service
public class EventClassParticipantResultService {

    private final EventClassParticipantResultRepository participantResultRepository;

    public List<EventClassParticipantResult> getParticipantResults(int eventId, int classId) {
        List<EventClassParticipantResultEntity> participantResults =
                participantResultRepository.findByIdEventIdAndIdClassId(eventId, classId);
        if (participantResults.isEmpty()) {
            throw new ElementNotFoundException("Event class participant results not found.",
                    Map.of("eventId", eventId, "classId", classId));
        }
        participantResults.sort(EventClassParticipantResultService::compareparticipantResultEntityByPlacementStatusTotalDuration);
        return null;
    }

    private static int compareparticipantResultEntityByPlacementStatusTotalDuration(EventClassParticipantResultEntity result1, EventClassParticipantResultEntity result2) {
        int resultOrdinal1 = result1.getStatus().ordinal();
        int resultOrdinal2 = result2.getStatus().ordinal();
        if (resultOrdinal1 != resultOrdinal2) {
            return resultOrdinal1 - resultOrdinal2;
        }
        return result1.getTotalDuration().compareTo(result2.getTotalDuration());
    }

//    private final ParticipantService participantService;
//    private final EventClassParticipantLegResultRepository eventClassParticipantLegResultRepository;
//    private final EntityManager entityManager;
//
//    public Map<Participant, List<EventClassParticipantLegResult>> getParticipantResults(int eventId, int classId) {
//        List<EventClassParticipantLegResultEntity> results =
//                eventClassParticipantLegResultRepository.findByIdEventIdAndIdClassIdOrderByIdLegOrderAsc(eventId,
//                        classId);
//        if (results.isEmpty()) {
//            throw new ElementNotFoundException("Event class participant leg results not found.",
//                    Map.of("eventId", eventId, "classId", classId));
//        }
//
//        Set<Integer> participantIds = results.stream()
//                .map(result -> result.getId().getParticipantId())
//                .collect(Collectors.toSet());
//        Map<Integer, Participant> participantsById = participantService.getAllByIds(participantIds).stream()
//                .collect(Collectors.toMap(Participant::id, Function.identity()));
//
//        return results.stream()
//                .collect(Collectors.groupingBy(result -> participantsById.get(result.getId().getParticipantId()),
//                        LinkedHashMap::new,
//                        Collectors.mapping(EventClassParticipantLegResult::fromEntity, Collectors.toList())));
//    }
//
//    public void addParticipantsLegResults(int eventId, int classId, List<ParticipantDTO> participants) {
//        EventClassEntity eventClass = entityManager.getReference(EventClassEntity.class,
//                new EventClassId(eventId, classId));
//        for (ParticipantDTO participantDTO : participants) {
//            Participant participant = participantService.getOrCreate(participantDTO.name(), participantDTO.club());
//            ParticipantEntity participantEntity = entityManager.getReference(ParticipantEntity.class, participant
//            .id());
//            addParticipantLegResults(eventClass, participantEntity, participantDTO.legResults());
//        }
//    }
//
//    private void addParticipantLegResults(
//            EventClassEntity eventClass, ParticipantEntity participant, List<LegResultDTO> legResultDtos) {
//        for (int i = 0; i < legResultDtos.size(); i += 1) {
//            LegResultDTO legResultDto = legResultDtos.get(i);
//            EventClassParticipantLegResultEntity entity = new EventClassParticipantLegResultEntity(eventClass,
//                    participant, i, legResultDto.legDuration(), legResultDto.mistakeDuration(), legResultDto
//                    .estimatedLeg(),
//                    legResultDto.totalDuration(), legResultDto.estimatedTotal());
//            eventClassParticipantLegResultRepository.save(entity);
//        }
//    }
}
