package model.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import model.Estacao;
import model.ModelException;
import model.User;

public class MySQLEstacaoDAO implements EstacaoDAO {

    @Override
    public boolean save(Estacao estacao) throws ModelException {
        DBHandler db = new DBHandler();

        String sqlInsert = "INSERT INTO estacoes VALUES (DEFAULT, ?, ?, ?, ?);";

        db.prepareStatement(sqlInsert);

        db.setString(1, estacao.getNome());
        db.setDouble(2, estacao.getOxigenio());
        db.setDate(3, estacao.getLancamento() == null ? new Date() : estacao.getLancamento());
        db.setInt(4, estacao.getUser().getId());

        return db.executeUpdate() > 0;
    }

    @Override
    public boolean update(Estacao estacao) throws ModelException {
        DBHandler db = new DBHandler();

        String sqlUpdate = "UPDATE estacoes SET name = ?, oxigenio = ?, lancamento = ?, user_id = ? WHERE id = ?;";

        db.prepareStatement(sqlUpdate);

        db.setString(1, estacao.getNome());
        db.setDouble(2, estacao.getOxigenio());
        db.setDate(3, estacao.getLancamento() == null ? new Date() : estacao.getLancamento());
        db.setInt(4, estacao.getUser().getId());
        db.setInt(5, estacao.getId());

        return db.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Estacao estacao) throws ModelException {
        DBHandler db = new DBHandler();

        String sqlDelete = "DELETE FROM estacoes WHERE id = ?;";

        db.prepareStatement(sqlDelete);
        db.setInt(1, estacao.getId());

        return db.executeUpdate() > 0;
    }

    @Override
    public List<Estacao> listAll() throws ModelException {
        DBHandler db = new DBHandler();

        List<Estacao> estacoes = new ArrayList<>();

        String sqlQuery = "SELECT e.id AS estacao_id, e.*, u.* " +
                          "FROM estacoes e " +
                          "INNER JOIN users u ON e.user_id = u.id;";

        db.createStatement();
        db.executeQuery(sqlQuery);

        while (db.next()) {
            User user = new User(db.getInt("user_id"));
            user.setName(db.getString("nome"));
            user.setGender(db.getString("sexo"));
            user.setEmail(db.getString("email"));

            Estacao estacao = new Estacao(db.getInt("estacao_id"));
            estacao.setNome(db.getString("name"));
            estacao.setOxigenio(db.getDouble("oxigenio"));
            estacao.setLancamento(db.getDate("lancamento"));
            estacao.setUser(user);

            estacoes.add(estacao);
        }

        return estacoes;
    }

    @Override
    public Estacao findById(int id) throws ModelException {
        DBHandler db = new DBHandler();

        String sql = "SELECT * FROM estacoes WHERE id = ?;";

        db.prepareStatement(sql);
        db.setInt(1, id);
        db.executeQuery();

        Estacao e = null;
        while (db.next()) {
            e = new Estacao(id);
            e.setNome(db.getString("name"));
            e.setOxigenio(db.getDouble("oxigenio"));
            e.setLancamento(db.getDate("lancamento"));

            UserDAO userDAO = DAOFactory.createDAO(UserDAO.class);
            User user = userDAO.findById(db.getInt("user_id"));
            e.setUser(user);

            break;
        }

        return e;
    }
}
