package com.sky.controller.admin;


import com.sky.result.Result;
import com.sky.service.ReportService;
import com.sky.vo.TurnoverReportVO;
import com.sky.vo.UserReportVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/admin/report")
@Slf4j
public class ReportCtroller {
    @Autowired
    private ReportService reportService;

    @GetMapping("turnOverStatistics")
    public Result<TurnoverReportVO> turnOverStatistics(
            @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate begin,
            @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate end){
        log.info("营业额统计{}-{}",end,begin);
        return Result.success(reportService.getTurnoverStatistcs(end,begin));
    }




    public Result<UserReportVO> userStatistcs( @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate begin,
                                               @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate end){


        log.info("用户统计{}-{}",begin,end);




        return Result.success(reportService.getUserStatistcs(begin,end));
    }




}
