package controller;

import java.io.IOException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Estacao;
import model.ModelException;
import model.User;
import model.dao.DAOFactory;
import model.dao.EstacaoDAO;

@WebServlet(urlPatterns = {
    "/estacoes", "/estacao/form",
    "/estacao/insert", "/estacao/delete", "/estacao/update"
})
public class EstacoesController extends HttpServlet {
    
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String action = req.getRequestURI();
        
        switch (action) {
            case "/crud-manager/estacao/form": {
                CommonsController.listUsers(req);
                req.setAttribute("action", "insert");
                ControllerUtil.forward(req, resp, "/form-estacao.jsp");
                break;
            }
            case "/crud-manager/estacao/update": {
                int idEstacao = Integer.parseInt(req.getParameter("estacaoId"));
                EstacaoDAO dao = DAOFactory.createDAO(EstacaoDAO.class);
                
                Estacao estacao = null;
                try {
                    estacao = dao.findById(idEstacao);
                } catch (ModelException e) {
                    e.printStackTrace();
                }
                
                CommonsController.listUsers(req);
                req.setAttribute("action", "update");
                req.setAttribute("estacao", estacao);
                ControllerUtil.forward(req, resp, "/form-estacao.jsp");
                break;
            }
            default:
                listEstacoes(req);
                ControllerUtil.transferSessionMessagesToRequest(req);
                ControllerUtil.forward(req, resp, "/estacoes.jsp");
        }
    }

    private void listEstacoes(HttpServletRequest req) {
        EstacaoDAO dao = DAOFactory.createDAO(EstacaoDAO.class);
        try {
            List<Estacao> estacoes = dao.listAll();
            req.setAttribute("estacoes", estacoes);
        } catch (ModelException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        String action = req.getRequestURI();
        
        switch (action) {
            case "/crud-manager/estacao/insert":
                insertEstacao(req);
                break;
            case "/crud-manager/estacao/delete":
                deleteEstacao(req);
                break;
            case "/crud-manager/estacao/update":
                updateEstacao(req);
                break;
            default:
                System.out.println("URL inválida " + action);
        }
        
        ControllerUtil.redirect(resp, req.getContextPath() + "/estacoes");
    }

    private void insertEstacao(HttpServletRequest req) {
        Estacao est = new Estacao();
        est.setNome(req.getParameter("name"));
        est.setOxigenio(Double.parseDouble(req.getParameter("oxigenio")));

        String dataLanc = req.getParameter("lancamento");
        est.setLancamento(ControllerUtil.formatDate(dataLanc));
        est.setUser(new User(Integer.parseInt(req.getParameter("user"))));

        EstacaoDAO dao = DAOFactory.createDAO(EstacaoDAO.class);
        try {
            if (dao.save(est)) {
                ControllerUtil.sucessMessage(req, "Estação '" + est.getNome() + "' salva com sucesso.");
            } else {
                ControllerUtil.errorMessage(req, "Estação '" + est.getNome() + "' não pode ser salva.");
            }
        } catch (ModelException e) {
            e.printStackTrace();
            ControllerUtil.errorMessage(req, e.getMessage());
        }
    }


    private void updateEstacao(HttpServletRequest req) {
        Estacao est = new Estacao(Integer.parseInt(req.getParameter("estacaoId")));
        est.setNome(req.getParameter("name"));
        est.setOxigenio(Double.parseDouble(req.getParameter("oxigenio")));
        est.setLancamento(ControllerUtil.formatDate(req.getParameter("lancamento")));
        est.setUser(new User(Integer.parseInt(req.getParameter("user"))));
        
        EstacaoDAO dao = DAOFactory.createDAO(EstacaoDAO.class);
        try {
            if (dao.update(est)) {
                ControllerUtil.sucessMessage(req, "Estação '" + est.getNome() + "' atualizada com sucesso.");
            } else {
                ControllerUtil.errorMessage(req, "Estação '" + est.getNome() + "' não pode ser atualizada.");
            }
        } catch (ModelException e) {
            e.printStackTrace();
            ControllerUtil.errorMessage(req, e.getMessage());
        }
    }

    private void deleteEstacao(HttpServletRequest req) {
        int id = Integer.parseInt(req.getParameter("id"));
        EstacaoDAO dao = DAOFactory.createDAO(EstacaoDAO.class);
        try {
            Estacao est = dao.findById(id);
            if (est == null)
                throw new ModelException("Estação não encontrada para deleção.");
            
            if (dao.delete(est)) {
                ControllerUtil.sucessMessage(req, "Estação '" + est.getNome() + "' deletada com sucesso.");
            } else {
                ControllerUtil.errorMessage(req, "Estação '" + est.getNome() + "' não pode ser deletada.");
            }
        } catch (ModelException e) {
            if (e.getCause() instanceof SQLIntegrityConstraintViolationException) {
                ControllerUtil.errorMessage(req, e.getMessage());
            }
            e.printStackTrace();
            ControllerUtil.errorMessage(req, e.getMessage());
        }
    }
}
