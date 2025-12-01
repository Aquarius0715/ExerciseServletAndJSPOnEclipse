<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>ピザ　アンケート　投票内容</title>
  <link rel="stylesheet" href="<%=request.getContextPath()%>/25333589_qspx.css">
</head>
<body>
<h2>ピザ　アンケート　投票内容</h2>

<%
  java.util.Map<String,Integer> crust = (java.util.Map<String,Integer>) session.getAttribute("crustTotals");
  java.util.Map<String,Integer> sauce = (java.util.Map<String,Integer>) session.getAttribute("sauceTotals");
  java.util.Map<String,Integer> topping = (java.util.Map<String,Integer>) session.getAttribute("toppingTotals");
  java.util.List<String> names = (java.util.List<String>) session.getAttribute("names");
  java.util.List<String> overviews = (java.util.List<String>) session.getAttribute("overviews");
  if (crust == null) crust = new java.util.LinkedHashMap<>();
  if (sauce == null) sauce = new java.util.LinkedHashMap<>();
  if (topping == null) topping = new java.util.LinkedHashMap<>();
  if (names == null) names = new java.util.ArrayList<>();
  if (overviews == null) overviews = new java.util.ArrayList<>();

  int nameRows = Math.max(names.size(), 1);
  int overviewRows = Math.max(overviews.size(), 1);
%>

<%!
  private static String esc(String s) {
    if (s == null) return "";
    return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
  }
%>

<table border="1" cellpadding="6" cellspacing="0">
  <tr>
    <th>項目</th>
    <th>選択肢</th>
    <th>投票数</th>
  </tr>

  <!-- 好きな生地 -->
  <tr>
    <td rowspan="3">好きな生地</td>
    <td>薄い</td>
    <td class="result-value"><%= crust.getOrDefault("薄い", 0) %></td>
  </tr>
  <tr>
    <td>ディープディッシュ</td>
    <td class="result-value"><%= crust.getOrDefault("ディープディッシュ", 0) %></td>
  </tr>
  <tr>
    <td>スタッフド</td>
    <td class="result-value"><%= crust.getOrDefault("スタッフド", 0) %></td>
  </tr>

  <!-- 好きなソース -->
  <tr>
    <td rowspan="3">好きなソース</td>
    <td>トマトソース</td>
    <td class="result-value"><%= sauce.getOrDefault("トマトソース", 0) %></td>
  </tr>
  <tr>
    <td>ペスト</td>
    <td class="result-value"><%= sauce.getOrDefault("ペスト", 0) %></td>
  </tr>
  <tr>
    <td>ホワイトガーリック</td>
    <td class="result-value"><%= sauce.getOrDefault("ホワイトガーリック", 0) %></td>
  </tr>

  <!-- 好きなトッピング -->
  <tr>
    <td rowspan="4">好きなトッピング</td>
    <td>ペパロニ</td>
    <td class="result-value"><%= topping.getOrDefault("ペパロニ", 0) %></td>
  </tr>
  <tr>
    <td>マッシュルーム</td>
    <td class="result-value"><%= topping.getOrDefault("マッシュルーム", 0) %></td>
  </tr>
  <tr>
    <td>パイナップル</td>
    <td class="result-value"><%= topping.getOrDefault("パイナップル", 0) %></td>
  </tr>
  <tr>
    <td>オニオン</td>
    <td class="result-value"><%= topping.getOrDefault("オニオン", 0) %></td>
  </tr>

  <!-- 名前 -->
  <tr>
    <td rowspan="<%= nameRows %>">名前</td>
    <td colspan="2"><%= names.size() > 0 ? esc(names.get(0)) : "—" %></td>
  </tr>
  <% for (int i = 1; i < names.size(); i++) { %>
  <tr><td colspan="2"><%= esc(names.get(i)) %></td></tr>
  <% } %>

  <!-- 概要 -->
  <tr>
    <td rowspan="<%= overviewRows %>">概要</td>
    <td colspan="2"><%= overviews.size() > 0 ? esc(overviews.get(0)) : "—" %></td>
  </tr>
  <% for (int i = 1; i < overviews.size(); i++) { %>
  <tr><td colspan="2"><%= esc(overviews.get(i)) %></td></tr>
  <% } %>

  <!-- 表の一番下に「投票する」ボタン（アンケートへ戻る） -->
  <tr>
    <td colspan="3" style="text-align:right;">
      <form action="<%=request.getContextPath()%>/index.html" method="get" style="display:inline;">
        <button type="submit">投票する</button>
      </form>
    </td>
  </tr>
</table>
</body>
</html>