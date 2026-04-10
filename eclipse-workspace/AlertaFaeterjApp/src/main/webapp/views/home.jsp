<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>FAETERJ Alerta</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body style="background-color:#F5F5F5;">

<div class="container text-center mt-5">
    <h1 class="text-primary">FAETERJ Alerta</h1>
    <p class="text-muted">Sistema de comunicação de ocorrências</p>

    <div class="mt-4">
        <!-- LINK CORRIGIDO -->
        <a href="${pageContext.request.contextPath}/views/reportar.jsp" class="btn btn-primary">
            Reportar Ocorrência
        </a>

        <!-- LINK CORRIGIDO -->
        <a href="${pageContext.request.contextPath}/ocorrencia" class="btn btn-dark">
            Ver Ocorrências
        </a>
    </div>
</div>

</body>
</html>