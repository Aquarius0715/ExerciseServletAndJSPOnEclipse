<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>ピザ購入アンケート</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/25333589_qspx.css">

    <style>
        td.result-value {
            color: red;
        }
        table {
            border-collapse: collapse;
        }
        th, td {
            vertical-align: top;
        }
    </style>
</head>
<body>
<form>
    <table border="1" cellpadding="6" cellspacing="0">
        <colgroup>
            <col style="width:20%">
            <col style="width:80%">
        </colgroup>

        <tr>
            <th colspan="2" class="title">ピザ購入アンケート</th>
        </tr>

        <tr>
            <th scope="row">お名前</th>
            <td class="input-cell result-value">${name}</td>
        </tr>

        <tr>
            <th scope="row">好きな生地</th>
            <td class="input-cell result-value">${crust}</td>
        </tr>

        <tr>
            <th scope="row">好きなトッピング</th>
            <td class="input-cell result-value">${toppings}</td>
        </tr>

        <tr>
            <th scope="row">好きなソース</th>
            <td class="input-cell result-value">${sauce}</td>
        </tr>

        <tr>
            <th scope="row">備考</th>
            <td class="input-cell result-value">${comment}</td>
        </tr>

        <tr>
            <td colspan="2" class="submit-cell">
                この内容で受け付けました。
            </td>
        </tr>
    </table>
</form>

<!-- ★ 表の下に「集計結果を見る」ボタン（GET /result） -->
<form action="${pageContext.request.contextPath}/result" method="get" style="margin-top: 12px;">
    <button type="submit">集計結果を見る</button>
</form>
</body>
</html>