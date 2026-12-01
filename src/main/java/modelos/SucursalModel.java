
package modelos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.MysqlConexion;
import entidades.Sucursal;
import interfaces.SucursalInterface;

public class SucursalModel implements SucursalInterface {

    @Override
    public int registrar(Sucursal sucursal) {

        int value = 0;
        Connection cn = null;
        PreparedStatement psm = null;

        try {
            cn = MysqlConexion.getConexion();

            String sql = "INSERT INTO sucursal "
                    + "(nombre, region, provincia, distrito, direccion, gerente, dni_gerente, estado) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            psm = cn.prepareStatement(sql);

            psm.setString(1, sucursal.getNombre());
            psm.setString(2, sucursal.getRegion());
            psm.setString(3, sucursal.getProvincia());
            psm.setString(4, sucursal.getDistrito());
            psm.setString(5, sucursal.getDireccion());
            psm.setString(6, sucursal.getGerente());
            psm.setString(7, sucursal.getDni_gerente());
            psm.setBoolean(8, sucursal.isEstado());

            value = psm.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return value;
    }

    @Override
    public List<Sucursal> listar() {

        List<Sucursal> sucursalList = new ArrayList<Sucursal>();

        Connection cn = null;
        PreparedStatement psm = null;
        ResultSet rs = null;

        try {
            cn = MysqlConexion.getConexion();

            String sql = "SELECT * FROM sucursal";

            psm = cn.prepareStatement(sql);
            rs = psm.executeQuery();

            while (rs.next()) {

                Sucursal sucursal = new Sucursal();

                sucursal.setId_sucursal(rs.getInt("id_sucursal"));
                sucursal.setNombre(rs.getString("nombre"));
                sucursal.setRegion(rs.getString("region"));
                sucursal.setProvincia(rs.getString("provincia"));
                sucursal.setDistrito(rs.getString("distrito"));
                sucursal.setDireccion(rs.getString("direccion"));
                sucursal.setFecha_registro(rs.getTimestamp("fecha_registro"));
                sucursal.setGerente(rs.getString("gerente"));
                sucursal.setDni_gerente(rs.getString("dni_gerente"));
                sucursal.setEstado(rs.getBoolean("estado"));

                sucursalList.add(sucursal);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return sucursalList;
    }
}
