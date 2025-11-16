<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Система авиабронирования</title>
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

        .header p {
            font-size: 1.2rem;
            opacity: 0.9;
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

        .stats {
            background: white;
            padding: 2rem;
            margin: 2rem 0;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .btn {
            display: inline-block;
            background: #3498db;
            color: white;
            padding: 12px 24px;
            text-decoration: none;
            border-radius: 5px;
            margin: 0.5rem;
            transition: background-color 0.3s;
            border: none;
            cursor: pointer;
            font-size: 1rem;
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

        .search-form {
            background: white;
            padding: 2rem;
            margin: 2rem 0;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .search-input {
            padding: 12px;
            width: 400px;
            max-width: 100%;
            border: 2px solid #bdc3c7;
            border-radius: 5px;
            font-size: 1rem;
            margin-right: 10px;
        }

        .search-input:focus {
            outline: none;
            border-color: #3498db;
        }

        .quick-links {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 1rem;
            margin: 2rem 0;
        }

        .link-card {
            background: white;
            padding: 1.5rem;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
            text-align: center;
            transition: transform 0.3s;
        }

        .link-card:hover {
            transform: translateY(-5px);
        }

        .link-card h3 {
            color: #2c3e50;
            margin-bottom: 1rem;
        }

        .footer {
            background: #2c3e50;
            color: white;
            text-align: center;
            padding: 2rem 0;
            margin-top: 3rem;
        }

        @media (max-width: 768px) {
            .header h1 {
                font-size: 2rem;
            }

            .menu a {
                display: block;
                margin: 0.5rem 0;
            }

            .search-input {
                width: 100%;
                margin-bottom: 1rem;
            }
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="container">
            <h1>Система авиабронирования</h1>
            <p>Управление рейсами и бронированием</p>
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
        <div class="stats">
            <h2>Добро пожаловать в систему авиабронирования</h2>
            <p>Здесь вы можете просматривать расписание рейсов, искать подходящие варианты и анализировать статистику.</p>
        </div>

        <div class="search-form">
            <h3>Поиск рейсов</h3>
            <form action="${pageContext.request.contextPath}/flights" method="get">
                <input type="hidden" name="action" value="search">
                <input type="text" name="query" class="search-input"
                       placeholder="Введите номер рейса или направление...">
                <button type="submit" class="btn">Найти рейсы</button>
            </form>
        </div>

        <div class="quick-links">
            <div class="link-card">
                <h3>Все рейсы</h3>
                <p>Просмотр полного расписания всех доступных рейсов</p>
                <a href="${pageContext.request.contextPath}/flights" class="btn">Перейти</a>
            </div>

            <div class="link-card">
                <h3>Популярные направления</h3>
                <p>Быстрый доступ к рейсам в Москву, Санкт-Петербург и другие города</p>
                <a href="${pageContext.request.contextPath}/flights?action=filter&destination=Москва" class="btn btn-secondary">Москва</a>
                <a href="${pageContext.request.contextPath}/flights?action=filter&destination=Санкт-Петербург" class="btn btn-secondary">СПб</a>
            </div>

            <div class="link-card">
                <h3>Статистика</h3>
                <p>Анализ загруженности рейсов и ценовая статистика</p>
                <a href="${pageContext.request.contextPath}/report" class="btn">Смотреть отчеты</a>
            </div>
        </div>
    </div>

    <div class="footer">
        <div class="container">
            <p>&copy; 2024 Система авиабронирования. Все права защищены.</p>
            <p>Лабораторная работа №4 - Использование плагинов в Maven</p>
        </div>
    </div>
</body>
</html>