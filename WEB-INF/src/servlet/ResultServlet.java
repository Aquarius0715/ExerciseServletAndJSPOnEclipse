package servlet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * 集計結果のスナップショットを Session に用意して result.jsp を表示。
 * まだ投票が無い場合でもゼロで出るように最低限の初期化。
 */
@WebServlet(urlPatterns = "/result")
public class ResultServlet extends HttpServlet {

    private static LinkedHashMap<String, Integer> mapOf(String... labels) {
        LinkedHashMap<String, Integer> m = new LinkedHashMap<>();
        for (String s : labels) m.put(s, 0);
        return m;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        ServletContext app = getServletContext();

        @SuppressWarnings("unchecked")
        LinkedHashMap<String, Integer> crust =
                (LinkedHashMap<String, Integer>) app.getAttribute("crustTotals");
        if (crust == null) crust = mapOf("薄い", "ディープディッシュ", "スタッフド");

        @SuppressWarnings("unchecked")
        LinkedHashMap<String, Integer> sauce =
                (LinkedHashMap<String, Integer>) app.getAttribute("sauceTotals");
        if (sauce == null) sauce = mapOf("トマトソース", "ペスト", "ホワイトガーリック");

        @SuppressWarnings("unchecked")
        LinkedHashMap<String, Integer> topping =
                (LinkedHashMap<String, Integer>) app.getAttribute("toppingTotals");
        if (topping == null) topping = mapOf("ペパロニ", "マッシュルーム", "パイナップル", "オニオン");

        @SuppressWarnings("unchecked")
        List<String> names = (List<String>) app.getAttribute("names");
        if (names == null) names = new ArrayList<>();

        @SuppressWarnings("unchecked")
        List<String> overviews = (List<String>) app.getAttribute("overviews");
        if (overviews == null) overviews = new ArrayList<>();

        session.setAttribute("crustTotals", new LinkedHashMap<>(crust));
        session.setAttribute("sauceTotals", new LinkedHashMap<>(sauce));
        session.setAttribute("toppingTotals", new LinkedHashMap<>(topping));
        session.setAttribute("names", new ArrayList<>(names));
        session.setAttribute("overviews", new ArrayList<>(overviews));

        req.getRequestDispatcher("/WEB-INF/jsp/result.jsp").forward(req, resp);
    }
}