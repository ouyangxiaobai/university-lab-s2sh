package com.longIt.action;

/**
 * 用户新增
 */

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.longIt.model.*;
import com.longIt.service.EquipmentLogService;
import com.longIt.service.EquipmentService;
import com.longIt.service.LaboratoryService;
import com.longIt.service.RepairLogService;
import com.longIt.utils.JsonUtils;
import com.longIt.utils.Pager;
import com.longIt.utils.UUIDUtils;
import com.longIt.utils.UserUtils;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.struts2.ServletActionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller("equipmentlogAction")
@Scope("prototype")
public class EquipmentLogAction extends ActionSupport implements ModelDriven<EquipmentLog> {
    @Autowired
    private EquipmentService equipmentService;
    @Autowired
    private EquipmentLogService equipmentLogService;
    private EquipmentLog equipmentLog;
    private Map<String, Object> map = new HashMap();

    /**
     * list
     *
     * @return
     */
    public String list() {
        User user1 = UserUtils.getUser();
        if (user1 == null || user1.getId() == null) {
            ActionContext.getContext().put("login", 1);
            return SUCCESS;
        }
        Role role = user1.getRole();
        if (role.getEnName().equals("admin")) {
            Pager<EquipmentLog> pagers = equipmentLogService.getList(equipmentLog);
            ActionContext.getContext().put("pagers", pagers);
            ActionContext.getContext().put("user", user1);
            ActionContext.getContext().put("equipmentLog", equipmentLog);
        }
        return SUCCESS;
    }

    public void export() throws IOException {
        List<EquipmentLog> list = equipmentLogService.getList(equipmentLog).getDatas();
        // 生成Workbook
        HSSFWorkbook wb = new HSSFWorkbook();
        // 追加Sheet
        Sheet sheet = wb.createSheet("Sheet");
        // 总列数
        Integer CountColumnNum = 6;
        Cell[] firstCell = new Cell[CountColumnNum];
        String[] firstCellNames = new String[CountColumnNum];
        firstCellNames[0] = "实验室名称及型号";
        firstCellNames[1] = "借用人";
        firstCellNames[2] = "借用时间";
        firstCellNames[3] = "归还人";
        firstCellNames[4] = "归还时间";
        // 插入行
        Row firstRow = sheet.createRow(0);
        for (int j = 0; j < CountColumnNum; j++) {
            firstCell[j] = firstRow.createCell(j);
            firstCell[j].setCellValue(new HSSFRichTextString(firstCellNames[j]));
        }
        BigDecimal bd;
        for (int i = 0; i < list.size(); i++) {
        	 Row row = sheet.createRow(i + 1);
             Cell id = row.createCell(0);
        	 String  val1 = "";
             if(list.get(i)!=null && list.get(i).getEquipment()!=null && list.get(i).getEquipment().getXh()!=null) {
             	val1 = list.get(i).getEquipment().getXh().toString();
             }
             id.setCellValue(val1);
             
             Cell zzs = row.createCell(1);
             
             String val2 = "";
             if(list.get(i)!=null && list.get(i).getUser()!=null && list.get(i).getUser().getRealName()!=null) {
             	val2 = list.get(i).getUser().getRealName().toString();
             }
             zzs.setCellValue(val2);
             
       
             Cell xh = row.createCell(2);
             
             String  val3 = "";
             if(list.get(i)!=null && list.get(i).getTime()!=null) {
             	val3 = list.get(i).getTime().toString();
             }
             xh.setCellValue(val3);
             
             Cell gh = row.createCell(3);
             
             String  val4= "";
             if(list.get(i)!=null && list.get(i).getQx()!=null && list.get(i).getQx().getRealName()!=null) {
             	val4 = list.get(i).getQx().getRealName().toString();
             }
             gh.setCellValue(val4);

             String  val5 = "";
             Cell t = row.createCell(4);
             if(list.get(i)!=null && list.get(i).getEndTime()!=null) {
            	 val5 = list.get(i).getEndTime().toString();
              }
             t.setCellValue(val5);
        }
        // 创建文件输出流，准备输出电子表格
        HttpServletResponse response = ServletActionContext.getResponse();
        response.setContentType("application/vnd.ms-excel");//response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "attachment;filename=export.xls");
        OutputStream out = response.getOutputStream();
        wb.write(out);
        out.flush();
        out.close();
    }


    @Override
    public EquipmentLog getModel() {
        if (equipmentLog == null) {
            equipmentLog = new EquipmentLog();
        }
        return equipmentLog;
    }
}
