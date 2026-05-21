package ma.formations.jdbc.dao.article;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import ma.formations.jdbc.dao.DatabaseManager;
import ma.formations.jdbc.service.model.Article;

public class ArticleDaoImplJDBC implements IArticleDao {
@Override
public List<Article> findAll() {
List<Article> articles = new ArrayList<Article>();
try {
Connection connection = DatabaseManager.getInstance().getConnection();
Statement stmt = connection.createStatement();
ResultSet rs = stmt.executeQuery("select * from article");
while (rs.next()) {
articles.add(new Article(rs.getLong("id"), rs.getString("description"), rs.getDouble("quantite"),
rs.getDouble("price")));
}
rs.close();
stmt.close();
connection.close();
} catch (SQLException e) {
System.out.println("SQLException: " + e.getMessage());
System.out.println("SQLState: " + e.getSQLState());
System.out.println("VendorError: " + e.getErrorCode());
}
return articles;
}

@Override
public void save(Article a) {
    String sql = "INSERT INTO article(description, quantite, price) VALUES(?,?,?)";

    try (Connection conn = DatabaseManager.getInstance().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, a.getDescription());
        ps.setDouble(2, a.getQuantite());
        ps.setDouble(3, a.getPrice());

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

@Override
public void delete(Long id) {
    String sql = "DELETE FROM article WHERE id=?";

    try (Connection conn = DatabaseManager.getInstance().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setLong(1, id);

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

@Override
public void update(Article a) {
    String sql = "UPDATE article SET description=?, quantite=?, price=? WHERE id=?";

    try (Connection conn = DatabaseManager.getInstance().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, a.getDescription());
        ps.setDouble(2, a.getQuantite());
        ps.setDouble(3, a.getPrice());
        ps.setLong(4, a.getId());

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

@Override
public Article findById(Long id) {
    Article a = null;
    String sql = "SELECT * FROM article WHERE id=?";

    try (Connection conn = DatabaseManager.getInstance().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setLong(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                a = new Article(
                    rs.getLong("id"),
                    rs.getString("description"),
                    rs.getDouble("quantite"),
                    rs.getDouble("price")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return a;
}

@Override
public List<Article> search(String keyword) {
    List<Article> articles = new ArrayList<>();
    String sql = "SELECT * FROM article WHERE description LIKE ?";

    try (Connection conn = DatabaseManager.getInstance().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            articles.add(new Article(
                rs.getLong("id"),
                rs.getString("description"),
                rs.getDouble("quantite"),
                rs.getDouble("price")
            ));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return articles;
}
}
