package cn.bg7qvu.mtrwebctc.common.api;

public record TrainOccupancySnapshot(
        String trainId,
        String trainName,
        String routeName,
        String nextStationName,
        double speedKph,
        String occupancyType,
        String occupancyTargetId,
        String occupancyTargetName
) {
}
