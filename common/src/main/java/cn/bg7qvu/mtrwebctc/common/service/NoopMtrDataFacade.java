package cn.bg7qvu.mtrwebctc.common.service;

import cn.bg7qvu.mtrwebctc.common.api.DepotSummary;
import cn.bg7qvu.mtrwebctc.common.api.RouteSummary;
import cn.bg7qvu.mtrwebctc.common.api.StationSummary;
import cn.bg7qvu.mtrwebctc.common.api.TrainOccupancySnapshot;

import java.util.List;

public final class NoopMtrDataFacade implements MtrDataFacade {
    @Override
    public List<RouteSummary> listRoutes() {
        return List.of();
    }

    @Override
    public List<StationSummary> listStations() {
        return List.of();
    }

    @Override
    public List<DepotSummary> listDepots() {
        return List.of();
    }

    @Override
    public List<TrainOccupancySnapshot> listOccupancy() {
        return List.of();
    }
}
