//package com.buka.controller;
//
//import com.alibaba.excel.EasyExcel;
//import com.buka.excel.Flow;
//import com.buka.pojo.Merchant;
//import com.buka.service.FlowService;
//import com.buka.util.BeanUtils;
//import com.buka.util.SecurityUtils;
//import com.buka.util.WriteUtils;
//import com.buka.vo.FlowVo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.net.URLEncoder;
//import java.util.List;
//
//@Controller
//@RequestMapping("/excel")
//public class ExcelController {
//
//    @Autowired
//    private FlowService flowService;
//    @Autowired
//    private SecurityUtils securityUtils;
//    @Autowired
//    private WriteUtils writeUtils;
//
//    @GetMapping("/flow/download")
//    public void downloadFlow(HttpServletResponse response) throws IOException {
//        Merchant merchant = securityUtils.getCurrentUser();
//        List<FlowVo> flows = flowService.getFlowList();
//        List<Flow> dFlows = BeanUtils.copyList(flows, Flow.class);
//        writeUtils.settingCors(response);
//        // 前端用的头信息
//        response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
//        response.setContentType("application/vnd.ms-excel");
//        response.setCharacterEncoding("utf-8");
//        String filename = merchant.getMerchantName() + "的全部流水记录.xlsx";
//        response.setHeader("Content-disposition", "attachment;filename=" + URLEncoder.encode(filename, "utf-8"));
//        EasyExcel.write(response.getOutputStream(), Flow.class).sheet("全部流水").doWrite(dFlows);
//    }
//}
