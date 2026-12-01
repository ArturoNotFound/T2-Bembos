package database;

import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {

        Connection cn = MysqlConexion.getConexion();

        if (cn != null) {
            System.out.println("CONEXION EXITOSA");
        } else {
            System.out.println("ERROR DE CONEXION");
        }
    }
}