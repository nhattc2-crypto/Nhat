<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>CV - ${cvData.hoTen}</title>
    <link rel="stylesheet" href="css/style.css"> 
</head>
<body>
    <div class="cv-container">
        <header>
            <div class="avatar">
                <img src="images/avatar.jpg" alt="Avatar">
            </div>
            <h1>${cvData.hoTen}</h1>
            <p class="job-title">${cvData.viTri}</p>
            <div class="contact-info">
                <p><strong>Điện thoại:</strong> ${cvData.sdt}</p>
                <p><strong>Email:</strong> ${cvData.email}</p>
                <p><strong>Địa chỉ:</strong> ${cvData.diaChi}</p>
            </div>
        </header>

        <section class="section">
            <h2>MỤC TIÊU NGHỀ NGHIỆP</h2>
            <p>${cvData.mucTieu}</p>
        </section>

        <section class="section">
            <h2>HỌC VẤN</h2>
            <div class="item">
                <p class="time">${cvData.hocVan}</p>
            </div>
        </section>

        <section class="section">
            <h2>KINH NGHIỆM LÀM VIỆC</h2>
            <div class="item">
                <p>${cvData.kinhNghiem}</p>
            </div>
        </section>
        
        <section class="section skills">
            <h2>KỸ NĂNG CHUYÊN MÔN (JAVA/WEB/DB)</h2>
            
            <h3>Java Backend:</h3>
            <ul>
                <c:forEach var="skill" items="${javaSkills}">
                    <li>${skill}</li>
                </c:forEach>
            </ul>
            
            <h3>Web/Frontend:</h3>
            <ul>
                <c:forEach var="skill" items="${webSkills}">
                    <li>${skill}</li>
                </c:forEach>
            </ul>
            
            <h3>Database/SQL:</h3>
            <ul>
                <c:forEach var="skill" items="${dbSkills}">
                    <li>${skill}</li>
                </c:forEach>
            </ul>
        </section>
    </div>
</body>
</html>
