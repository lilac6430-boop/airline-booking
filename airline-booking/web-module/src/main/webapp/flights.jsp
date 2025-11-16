<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Расписание рейсов</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            line-height: 1.6;
            color: #333;
            background-color: #f4f4f4;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 20px;
        }

        .header {
            background: linear-gradient(135deg, #2c3e50, #3498db);
            color: white;
            padding: 2rem 0;
            text-align: center;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .header h1 {
            font-size: 2.5rem;
            margin-bottom: 0.5rem;
        }

        .menu {
            background: #34495e;
            padding: 1rem 0;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }

        .menu a {
            color: white;
            text-decoration: none;
            margin: 0 1.5rem;
            padding: 0.5rem 1rem;
            border-radius: 5px;
            transition: background-color 0.3s;
        }

        .menu a:hover {
            background-color: rgba(255,255,255,0.1);
        }

        .filters {
            background: white;
            padding: 2rem;
            margin: 2rem 0;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .stats {
            background: #d4edda;
            padding: 1.5rem;
            margin: 1rem 0;
            border-radius: 10px;
            border-left: 4px solid #28a745;
        }

        .stats-warning {
            background: #fff3cd;
            border-left-color: #ffc107;
        }

        .btn {
            display: inline-block;
            background: #3498db;
            color: white;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 5px;
            margin: 0.25rem;
            transition: background-color 0.3s;
            border: none;
            cursor: pointer;
            font-size: 0.9rem;
        }

        .btn:hover {
            background: #2980b9;
        }

        .btn-secondary {
            background: #95a5a6;
        }

        .btn-secondary:hover {
            background: #7f8c8d;
        }

        .btn-success {
            background: #28a745;
        }

        .btn-success:hover {
            background: #218838;
        }

        .search-form {
            margin: 1rem 0;
        }

        .search-input {
            padding: 10px;
            width: 300px;
            border: 2px solid #bdc3c7;
            border-radius: 5px;
            font-size: 1rem;
            margin-right: 10px;
        }

        .search-input:focus {
            outline: none;
            border-color: #3498db;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin: 2rem 0;
            background: white;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            border-radius: 10px;
            overflow: hidden;
        }

        th, td {
            padding: 1rem;
            text-align: left;
            border-bottom: 1px solid #ecf0f1;
        }

        th {
            background: #34495e;
            color: white;
            font-weight: 600;
        }

        tr:hover {
            background-color: #f8f9fa;
        }

        .price {
            font-weight: bold;
            color: #27ae60;
        }

        .seats-low {
            color: #e74c3c;
            font-weight: bold;
        }

        .seats-medium {
            color: #f39c12;
        }

        .seats-high {
            color: #27ae60;
        }

        .no-flights {
            text-align: center;
            padding: 3rem;
            color: #7f8c8d;
        }

        .filter-section {
            margin: 1.5rem 0;
        }

        .filter-section h4 {
            margin-bottom: 1rem;
            color: #2c3e50;
        }

        @media (max-width: 768px) {
            table {
                display: block;
                overflow-x: auto;
            }

            .search-input {
                width: 100%;
                margin-bottom: 1rem;
            }

            .menu a {
                display: block;
                margin: 0.5rem 0;
            }
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="container">
            <h1>Расписание рейсов</h1>
            <p>Просмотр и управление информацией о рейсах</p>
        </div>
    </div>

    <div class="menu">
        <div class="container" style="text-align: center;">
            <a href="${pageContext.request.contextPath}/">Главная</a>
            <a href="${pageContext.request.contextPath}/flights">Все рейсы</a>
            <a href="${pageContext.request.contextPath}/report">Отчеты</a>
        </div>
    </div>

    <div class="container">
        <div class="filters">
            <h3>Фильтры и сортировка</h3>

            <form class="search-form" action="${pageContext.request.contextPath}/flights" method="get">
                <input type="hidden" name="action" value="search">
                <input type="text" name="query" value="${param.query}" class="search-input"
                       placeholder="Поиск по номеру рейса или направлению...">
                <button type="submit" class="btn">Найти</button>
            </form>

            <div class="filter-section">
                <h4>Фильтр по направлению:</h4>
                <c:forEach items="${destinations}" var="dest">
                    <a href="${pageContext.request.contextPath}/flights?action=filter&destination=${dest}"
                       class="btn ${param.destination == dest ? 'btn-success' : 'btn-secondary'}">${dest}</a>
                </c:forEach>
            </div>

            <div class="filter-section">
                <h4>Сортировка:</h4>
                <a href="${pageContext.request.contextPath}/flights?action=sort&sortBy=price" class="btn">По цене (возр.)</a>
                <a href="${pageContext.request.contextPath}/flights?action=sort&sortBy=time" class="btn">По времени вылета</a>
                <a href="${pageContext.request.contextPath}/fl