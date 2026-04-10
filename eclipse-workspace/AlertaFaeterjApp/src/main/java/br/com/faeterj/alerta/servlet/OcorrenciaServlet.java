package br.com.faeterj.alerta.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import br.com.faeterj.alerta.dao.OcorrenciaDAO;
import br.com.faeterj.alerta.model.Ocorrencia;

/*@WebServlet("/ocorrencia")*/
public class OcorrenciaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private OcorrenciaDAO dao = new OcorrenciaDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Ocorrencia> lista = dao.listarTodos();
        request.setAttribute("lista", lista);

        request.getRequestDispatcher("views/ocorrencias.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tipo = request.getParameter("tipo");
        String descricao = request.getParameter("descricao");
        String localizacao = request.getParameter("localizacao");

        Ocorrencia o = new Ocorrencia(tipo, descricao, localizacao);
        dao.inserir(o);

        response.sendRedirect("ocorrencia");
    }
}