<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="br.com.faeterj.alerta.model.Ocorrencia" %>

<!DOCTYPE html>
<html>
<head>
<title>Ocorrências</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body style="background-color:#F5F5F5;">

<div class="container mt-5">
    <h2 class="text-primary">Ocorrências Registradas</h2>

    <table class="table table-striped mt-4">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Tipo</th>
                <th>Descrição</th>
                <th>Local</th>
                <th>Data</th>
            </tr>
        </thead>

        <tbody>
            <%
                List<Ocorrencia> lista = (List<Ocorrencia>) request.getAttribute("lista");
                if (lista != null) {
                    for (Ocorrencia o : lista) {
            %>
            <tr>
                <td><%= o.getId() %></td>
                <td><%= o.getTipo() %></td>
                <td><%= o.getDescricao() %></td>
                <td><%= o.getLocalizacao() %></td>
                <td><%= o.getDataHora() %></td>
            </tr>
            <%  } } %>
        </tbody>
    </table>

    <!-- LINK CORRIGIDO -->
    <a href="${pageContext.request.contextPath}/views/home.jsp" class="btn btn-secondary">
        Voltar
    </a>
</div>

</body>
</html>