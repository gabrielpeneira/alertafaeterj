<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Reportar Ocorrência</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body style="background-color:#F5F5F5;">

<div class="container mt-5">
    <h2 class="text-primary">Nova Ocorrência</h2>

    <!-- FORM CORRIGIDO -->
    <form action="${pageContext.request.contextPath}/ocorrencia" method="post" class="mt-4">

        <div class="mb-3">
            <label>Tipo</label>
            <input type="text" name="tipo" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Descrição</label>
            <textarea name="descricao" class="form-control" required></textarea>
        </div>

        <div class="mb-3">
            <label>Localização</label>
            <input type="text" name="localizacao" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-primary">Enviar</button>

        <!-- LINK CORRIGIDO -->
        <a href="${pageContext.request.contextPath}/views/home.jsp" class="btn btn-secondary">
            Voltar
        </a>

    </form>
</div>

</body>
</html>