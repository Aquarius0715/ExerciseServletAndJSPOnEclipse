package servlet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * index.html からの POST を受けて:
 * 1) 入力値を日本語ラベルに整形し request 属性で Q1.jsp に渡す
 * 2) アプリ全体の集計( ServletContext )を更新
 * 3) result.jsp 用に Session にスナップショットを保持
 * 4) /WEB-INF/jsp/Q1.jsp へフォワード
 */
@WebServlet(urlPatterns = "/submit")
public class Q1Servlet extends HttpServlet {

    // 画面 value -> 表示日本語
    private static final Map<String, String> CRUST_LABEL = Map.of(
            "thin", "薄い",
            "deepdish", "ディープディッシュ",
            "stuffed", "スタッフド"
    );
    private static final Map<String, String> SAUCE_LABEL = Map.of(
            "tomato", "トマトソース",
            "pesto", "ペスト",
            "whitegarlic", "ホワイトガーリック"
    );
    private static final Map<String, String> TOPPING_LABEL = Map.of(
            "pepperoni", "ペパロニ",
            "mushrooms", "マッシュルーム",
            "pineapple", "パイナップル",
            "onions", "オニオン"
    );

    private static LinkedHashMap<String, Integer> newCrustMap() {
        LinkedHashMap<String, Integer> m = new LinkedHashMap<>();
        m.put("薄い", 0); m.put("ディープディッシュ", 0); m.put("スタッフド", 0);
        return m;
    }
    private static LinkedHashMap<String, Integer> newSauceMap() {
        LinkedHashMap<String, Integer> m = new LinkedHashMap<>();
        m.put("トマトソース", 0); m.put("ペスト", 0); m.put("ホワイトガーリック", 0);
        return m;
    }
    private static LinkedHashMap<String, Integer> newToppingMap() {
        LinkedHashMap<String, Integer> m = new LinkedHashMap<>();
        m.put("ペパロニ", 0); m.put("マッシュルーム", 0); m.put("パイナップル", 0); m.put("オニオン", 0);
        return m;
    }

    @SuppressWarnings("unchecked")
    private static LinkedHashMap<String, Integer> ensureMap(ServletContext app, String key, LinkedHashMap<String, Integer> init) {
        synchronized (app) {
            Object o = app.getAttribute(key);
            if (o instanceof LinkedHashMap) return (LinkedHashMap<String, Integer>) o;
            LinkedHashMap<String, Integer> m = new LinkedHashMap<>(init);
            app.setAttribute(key, m);
            return m;
        }
    }

    @SuppressWarnings("unchecked")
    private static List<String> ensureList(ServletContext app, String key) {
        synchronized (app) {
            Object o = app.getAttribute(key);
            if (o instanceof List) return (List<String>) o;
            List<String> l = Collections.synchronizedList(new ArrayList<>());
            app.setAttribute(key, l);
            return l;
        }
    }

    private static String nz(String s) { return s == null ? "" : s; }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();
        ServletContext app = getServletContext();

        // ===== 1) 入力値 → 日本語に整形（Q1.jsp用 EL属性） =====
        String name = nz(req.getParameter("name"));
        String comment = nz(req.getParameter("comment"));

        String crustCode = req.getParameter("crust");
        String sauceCode = req.getParameter("sauce");
        String[] toppingCodes = req.getParameterValues("toppings");

        String crustJa = CRUST_LABEL.getOrDefault(crustCode, nz(crustCode));
        String sauceJa = SAUCE_LABEL.getOrDefault(sauceCode, nz(sauceCode));

        List<String> toppingJaList = new ArrayList<>();
        if (toppingCodes != null) {
            for (String v : toppingCodes) {
                toppingJaList.add(TOPPING_LABEL.getOrDefault(v, v));
            }
        }
        String toppingsJa = String.join("、", toppingJaList);

        // Q1.jsp で表示する EL 属性
        req.setAttribute("name", name);
        req.setAttribute("crust", crustJa);
        req.setAttribute("toppings", toppingsJa);
        req.setAttribute("sauce", sauceJa);
        req.setAttribute("comment", comment);

        // ===== 2) 集計をアプリ全体に蓄積 =====
        LinkedHashMap<String, Integer> crustTotals   = ensureMap(app, "crustTotals",   newCrustMap());
        LinkedHashMap<String, Integer> sauceTotals   = ensureMap(app, "sauceTotals",   newSauceMap());
        LinkedHashMap<String, Integer> toppingTotals = ensureMap(app, "toppingTotals", newToppingMap());
        List<String> names      = ensureList(app, "names");
        List<String> overviews  = ensureList(app, "overviews"); // 備考＝overview扱い

        if (!crustJa.isEmpty()  && crustTotals.containsKey(crustJa))   crustTotals.put(crustJa, crustTotals.get(crustJa) + 1);
        if (!sauceJa.isEmpty()  && sauceTotals.containsKey(sauceJa))   sauceTotals.put(sauceJa, sauceTotals.get(sauceJa) + 1);
        for (String t : toppingJaList) {
            if (toppingTotals.containsKey(t)) toppingTotals.put(t, toppingTotals.get(t) + 1);
        }
        if (!name.isEmpty())     names.add(name);
        if (!comment.isEmpty())  overviews.add(comment);

        // ===== 3) result.jsp 用の Session スナップショット =====
        session.setAttribute("crustTotals",   new LinkedHashMap<>(crustTotals));
        session.setAttribute("sauceTotals",   new LinkedHashMap<>(sauceTotals));
        session.setAttribute("toppingTotals", new LinkedHashMap<>(toppingTotals));
        session.setAttribute("names",     new ArrayList<>(names));
        session.setAttribute("overviews", new ArrayList<>(overviews));

        // ===== 4) Q1.jsp にフォワード =====
        req.getRequestDispatcher("/WEB-INF/jsp/Q1.jsp").forward(req, resp);
    }
}