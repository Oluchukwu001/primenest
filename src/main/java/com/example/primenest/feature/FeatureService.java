package com.example.primenest.feature;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.primenest.exceptions.BadRequestException;
import com.example.primenest.room.Room;
import com.example.primenest.room.RoomService;
import com.example.primenest.utils.ServiceUtil;
import com.example.primenest.utils.ValidationUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeatureService {

    private final FeatureRepository featureRepository;
    private final RoomService roomService;

    public Feature createFeature(
            FeatureRequestDTO request
    ) {

        validateFeature(request);

        validateDuplicateFeature(
                request.roomId(),
                request.featureType()
        );

        Room room =
                roomService.getRoomById(
                        request.roomId()
                );

        Feature feature = new Feature();

        feature.setFeatureType(
                request.featureType()
        );

        feature.setQuantity(
                request.quantity()
        );

        feature.setAvailable(
                request.available()
        );

        feature.setRoom(room);

        return featureRepository.save(feature);
    }

    public List<Feature> batchFeatures(
            List<FeatureRequestDTO> requests
    ) {

        ValidationUtil.requireNonNull(
                requests,
                "Feature requests cannot be null"
        );

        Set<String> seen = new HashSet<>();

        List<Feature> features = requests.stream()
                .map(request -> {

                    validateFeature(request);

                    String key =
                            request.roomId()
                            + "-"
                            + request.featureType();

                    if (!seen.add(key)) {
                        throw new BadRequestException(
                                "Duplicate feature in request: "
                                + request.featureType()
                        );
                    }

                    validateDuplicateFeature(
                            request.roomId(),
                            request.featureType()
                    );

                    Room room =
                            roomService.getRoomById(
                                    request.roomId()
                            );

                    Feature feature = new Feature();

                    feature.setFeatureType(
                            request.featureType()
                    );

                    feature.setQuantity(
                            request.quantity()
                    );

                    feature.setAvailable(
                            request.available()
                    );

                    feature.setRoom(room);

                    return feature;
                })
                .toList();

        return featureRepository.saveAll(features);
    }

    public Feature updateFeature(
            Long id,
            FeatureRequestDTO request
    ) {

        validateUpdateFeature(id);

        Feature feature =
                ServiceUtil.findOrThrow(
                        featureRepository,
                        id,
                        "Feature"
                );

        Long roomId = Optional
                .ofNullable(request.roomId())
                .orElse(feature.getRoom().getId());

        FeatureType featureType = Optional
                .ofNullable(request.featureType())
                .orElse(feature.getFeatureType());

        Optional<Feature> existingFeature =
                featureRepository
                .findByRoomIdAndFeatureType(
                        roomId,
                        featureType
                );

        if (
            existingFeature.isPresent() &&
            !existingFeature.get().getId().equals(id)
        ) {
            throw new BadRequestException(
                    "Feature already exists in this room"
            );
        }

        Room room =
                roomService.getRoomById(roomId);

        ServiceUtil.setIfPresent(
                request.featureType(),
                feature::setFeatureType
        );

        ServiceUtil.setIfPresent(request.quantity(),feature::setQuantity);

        ServiceUtil.setIfPresent(request.available(),feature::setAvailable);

        feature.setRoom(room);

        return featureRepository.save(feature);
    }

    public void deleteFeatureById(Long id) {

        ServiceUtil.softDelete(
                featureRepository,
                id,
                "Feature"
        );
    }

    public Feature getFeatureById(Long id) {

        return ServiceUtil.findOrThrow(
                featureRepository,
                id,
                "Feature"
        );
    }

    public List<Feature> getAllFeatures() {
        return featureRepository.findAll();
    }

    private void validateFeature(
            FeatureRequestDTO request
    ) {

        ValidationUtil.requireNonNull(
                request,
                "Request can't be null"
        );

        ValidationUtil.requireNonNull(
                request.featureType(),
                "Feature type is required"
        );

        ValidationUtil.requirePositive(
                request.quantity(),
                "Quantity must be positive"
        );

        ValidationUtil.requirePositive(
                request.roomId(),
                "Room id must be positive"
        );
    }

    private void validateUpdateFeature(Long id) {

        ValidationUtil.requirePositive(
                id,
                "Id must be positive"
        );
    }

    private void validateDuplicateFeature(
            Long roomId,
            FeatureType featureType
    ) {

        boolean exists =
                featureRepository
                .existsByRoomIdAndFeatureType(
                        roomId,
                        featureType
                );

        if (exists) {
            throw new BadRequestException(
                    "Feature already exists in this room"
            );
        }
    }
}