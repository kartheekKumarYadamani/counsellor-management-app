package org.belenits.counsellormanagementapp.service;

import org.belenits.counsellormanagementapp.response.DashboardResponse;

public interface DashboardService {

    DashboardResponse getDashboard(Integer counsellorId);

}