
package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import DAO.DAOFactory;
import entidades.Sucursal;
import interfaces.SucursalInterface;

@WebServlet("/SucursalServlet")
public class SucursalServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SucursalServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        DAOFactory dao = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
        SucursalInterface sucursalInterface = dao.getSucursal();

        request.setAttribute("sucursales", sucursalInterface.listar());
        request.getRequestDispatcher("Sucursal.jsp").forward(request, response);
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	
	    DAOFactory dao = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
	    SucursalInterface sucursalInterface = dao.getSucursal();
	
	    String accion = request.getParameter("accion");
	
	    // BOTÓN LISTAR
	    if ("listar".equals(accion)) {
	
	        request.setAttribute("sucursales", sucursalInterface.listar());
	
	    } else {
	
	        // BOTÓN REGISTRAR
	        String nombre = request.getParameter("nombre");
	        String region = request.getParameter("region");
	        String provincia = request.getParameter("provincia");
	        String distrito = request.getParameter("distrito");
	        String direccion = request.getParameter("direccion");
	        String gerente = request.getParameter("gerente");
	        String dni_gerente = request.getParameter("dni_gerente");
	        boolean estado = Boolean.parseBoolean(request.getParameter("estado"));
	
	        Sucursal sucursal = new Sucursal();
	
	        sucursal.setNombre(nombre);
	        sucursal.setRegion(region);
	        sucursal.setProvincia(provincia);
	        sucursal.setDistrito(distrito);
	        sucursal.setDireccion(direccion);
	        sucursal.setGerente(gerente);
	        sucursal.setDni_gerente(dni_gerente);
	        sucursal.setEstado(estado);
	
	        int resultado = sucursalInterface.registrar(sucursal);
	
	        if (resultado > 0) {
	            request.setAttribute("mensaje", "Sucursal registrada correctamente.");
	        } else {
	            request.setAttribute("error", "No se pudo registrar la sucursal.");
	        }
	
	        request.setAttribute("sucursales", sucursalInterface.listar());
	    }
	
	    request.getRequestDispatcher("Sucursal.jsp").forward(request, response);
	}

}
