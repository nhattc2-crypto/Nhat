package com.mycv.controller;

import com.mycv.model.CVData;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CVDynamicServlet", urlPatterns = {"/cv"}) 
public class CVDynamicServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        CVData data = new CVData();
        data.setHoTen("Trần Quang Minh Nhật");
        data.setViTri("Lập Trình Viên Java (Fresher)");
        data.setSdt("0356140036");
        data.setEmail("22t1020692@husc.edu.vn");
        data.setDiaChi("Tổ 1, Phú Bài, Huế");
        data.setMucTieu("Học hỏi kinh nghiệm thực tế, rèn luyện kỹ năng Java Backend, hướng tới trở thành lập trình viên fullstack.");
        data.setHocVan("Đại học Khoa học Huế (2022-2026)");
        data.setKinhNghiem("Tham gia đồ án môn học: Xây dựng website quản lý buôn bán cá cảnh (Java Servlet/JSP, MySQL, Bootstrap).");

        // Danh sách kỹ năng
        List<String> javaSkills = Arrays.asList(
            "Java Core, Lập trình hướng đối tượng (OOP)",
            "JSP/Servlet cơ bản",
            "Kinh nghiệm làm đồ án Web buôn bán cá cảnh"
        );

        List<String> webSkills = Arrays.asList(
            "HTML, CSS, JavaScript cơ bản",
            "Bootstrap (Responsive UI)",
            "Thiết kế giao diện Web"
        );

        List<String> dbSkills = Arrays.asList(
            "MySQL: SELECT, JOIN, GROUP BY",
            "Thiết kế cơ sở dữ liệu quan hệ",
            "Sử dụng công cụ HeidiSQL/DBeaver"
        );

        request.setAttribute("cvData", data);
        request.setAttribute("javaSkills", javaSkills);
        request.setAttribute("webSkills", webSkills);
        request.setAttribute("dbSkills", dbSkills);
        
        request.getRequestDispatcher("/cvView.jsp").forward(request, response);
    }
}
