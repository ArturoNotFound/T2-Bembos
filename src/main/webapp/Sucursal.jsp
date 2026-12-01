
<%@ page import="java.util.List,entidades.Sucursal" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestión de Sucursales - Bembos</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f5f6f7;
        }
        .card {
            border-radius: 10px;
        }
    </style>
</head>
<body>

<div class="container-fluid mt-4 px-4">
    <h2 class="mb-4">Gestión de Sucursales - Bembos</h2>

    <div class="row">

        <!-- FORMULARIO -->
        <div class="col-lg-4 mb-4">
            <div class="card p-4 shadow-sm">

                <h4 class="mb-3">Registrar Sucursal</h4>

                <form method="post" action="SucursalServlet">

                    <div class="mb-3">
                        <label class="form-label">Nombre de la sucursal</label>
                        <input name="nombre" type="text"
                            class="form-control" maxlength="100" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Región</label>
                        <input name="region" type="text"
                            class="form-control" maxlength="100" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Provincia</label>
                        <input name="provincia" type="text"
                            class="form-control" maxlength="100" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Distrito</label>
                        <input name="distrito" type="text"
                            class="form-control" maxlength="100" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Dirección</label>
                        <input name="direccion" type="text"
                            class="form-control" maxlength="200" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Gerente</label>
                        <input name="gerente" type="text"
                            class="form-control" maxlength="150" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">DNI del gerente</label>
                        <input name="dni_gerente" type="text"
                            class="form-control" minlength="8"
                            maxlength="8" pattern="[0-9]{8}" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Estado de la sucursal</label>
                        <select name="estado" class="form-select" required>
                            <option value="true" selected>Abierto</option>
                            <option value="false">Cerrado</option>
                        </select>
                    </div>

                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-primary">Registrar</button>

						<button type="submit" name="accion" value="listar"
						        formnovalidate class="btn btn-warning">
						    Listar
						</button>
						
						<button type="reset" class="btn btn-secondary">Limpiar</button>
                    </div>

                </form>
            </div>
        </div>

        <!-- TABLA -->
        <div class="col-lg-8 mb-4">
            <div class="card p-4 shadow-sm">

                <h4 class="mb-3">Sucursales Registradas</h4>

                <div class="table-responsive">
                    <table class="table table-hover table-bordered">

                        <thead class="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Región</th>
                                <th>Provincia</th>
                                <th>Distrito</th>
                                <th>Dirección</th>
                                <th>Fecha de registro</th>
                                <th>Gerente</th>
                                <th>DNI</th>
                                <th>Estado</th>
                            </tr>
                        </thead>

                        <tbody>
                        <%
                        List<Sucursal> lista =
                            (List<Sucursal>) request.getAttribute("sucursales");

                        if (lista != null && !lista.isEmpty()) {
                            for (Sucursal sucursal : lista) {
                        %>

                            <tr>
                                <td><%= sucursal.getId_sucursal() %></td>
                                <td><%= sucursal.getNombre() %></td>
                                <td><%= sucursal.getRegion() %></td>
                                <td><%= sucursal.getProvincia() %></td>
                                <td><%= sucursal.getDistrito() %></td>
                                <td><%= sucursal.getDireccion() %></td>
                                <td><%= sucursal.getFecha_registro() %></td>
                                <td><%= sucursal.getGerente() %></td>
                                <td><%= sucursal.getDni_gerente() %></td>

                                <td>
                                    <% if (sucursal.isEstado()) { %>
                                        <span class="badge bg-success">Abierto</span>
                                    <% } else { %>
                                        <span class="badge bg-danger">Cerrado</span>
                                    <% } %>
                                </td>
                            </tr>

                        <%
                            }
                        } else {
                        %>
                            <tr>
                                <td colspan="10" class="text-center">
                                    No hay sucursales registradas.
                                </td>
                            </tr>
                        <%
                        }
                        %>
                        </tbody>

                    </table>
                </div>
            </div>
        </div>

    </div>
</div>

</body>
</html>
