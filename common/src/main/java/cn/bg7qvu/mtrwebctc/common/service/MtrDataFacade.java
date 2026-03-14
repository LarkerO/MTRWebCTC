package cn.bg7qvu.mtrwebctc.common.service;

import cn.bg7qvu.mtrwebctc.common.api.DepotSummary;
import cn.bg7qvu.mtrwebctc.common.api.RouteSummary;
import cn.bg7qvu.mtrwebctc.common.api.StationSummary;
import cn.bg7qvu.mtrwebctc.common.api.TrainOccupancySnapshot;

import java.util.List;

public interface MtrDataFacade {
    List<RouteSummary> listRoutes();

    List<StationSummary> listStations();

    List<DepotSummary> listDepots();

    List<TrainOccupancySnapshot> listOccupancy();
}
