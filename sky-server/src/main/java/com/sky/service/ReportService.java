package com.sky.service;

import com.sky.vo.TurnoverReportVO;
import com.sky.vo.UserReportVO;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public interface ReportService {


    public TurnoverReportVO getTurnoverStatistcs(LocalDate begin, LocalDate end);

    public UserReportVO getUserStatistcs(LocalDate begin, LocalDate end);
}
