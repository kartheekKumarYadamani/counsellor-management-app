package org.belenits.counsellormanagementapp.response;

import lombok.Data;

@Data
public class DashboardResponse {

    private Long total;

    private Long open;

    private Long closed;

    private Long lost;

}