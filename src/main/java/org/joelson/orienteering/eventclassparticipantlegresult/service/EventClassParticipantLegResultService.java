package org.joelson.orienteering.eventclassparticipantlegresult.service;

import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import org.joelson.orienteering.common.exception.ElementNotFoundException;
import org.joelson.orienteering.eventclass.entity.EventClassEntity;
import org.joelson.orienteering.eventclass.entity.EventClassId;
import org.joelson.orienteering.eventclassparticipantlegresult.dto.EventClassParticipantLegResult;
import org.joelson.orienteering.eventclassparticipantlegresult.entity.EventClassParticipantLegResultEntity;
import org.joelson.orienteering.eventclassparticipantlegresult.repository.EventClassParticipantLegResultRepository;
import org.joelson.orienteering.participant.dto.Participant;
import org.joelson.orienteering.participant.entity.ParticipantEntity;
import org.joelson.orienteering.participant.service.ParticipantService;
import org.joelson.orienteering.winsplits.dto.LegResultDTO;
import org.joelson.orienteering.winsplits.dto.ParticipantDTO;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class EventClassParticipantLegResultService {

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
//            ParticipantEntity participantEntity = entityManager.getReference(ParticipantEntity.class, participant.id());
//            addParticipantLegResults(eventClass, participantEntity, participantDTO.legResults());
//        }
//    }
//
//    private void addParticipantLegResults(
//            EventClassEntity eventClass, ParticipantEntity participant, List<LegResultDTO> legResultDtos) {
//        for (int i = 0; i < legResultDtos.size(); i += 1) {
//            LegResultDTO legResultDto = legResultDtos.get(i);
//            EventClassParticipantLegResultEntity entity = new EventClassParticipantLegResultEntity(eventClass,
//                    participant, i, legResultDto.legDuration(), legResultDto.mistakeDuration(), legResultDto.estimatedLeg(),
//                    legResultDto.totalDuration(), legResultDto.estimatedTotal());
//            eventClassParticipantLegResultRepository.save(entity);
//        }
//    }
}
