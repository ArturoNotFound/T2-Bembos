package DAO;

import interfaces.SucursalInterface;

public abstract class DAOFactory {

    public static final int MYSQL = 1;
    public static final int ORACLE = 3;

    public abstract SucursalInterface getSucursal();

    public static DAOFactory getDaoFactory(int tipo) {

        switch (tipo) {
        case MYSQL: return new MySQLDAOFactory();
        case ORACLE: return null;
        default: return null;
        }
    }
}