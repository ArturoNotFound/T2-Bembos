package entidades;

import java.sql.Timestamp;

public class Sucursal {

    private int id_sucursal;
    private String nombre;
    private String region;
    private String provincia;
    private String distrito;
    private String direccion;
    private Timestamp fecha_registro;
    private String gerente;
    private String dni_gerente;
    private boolean estado;

    public Sucursal() {
    }

    public Sucursal(int id_sucursal, String nombre, String region,
            String provincia, String distrito, String direccion,
            Timestamp fecha_registro, String gerente,
            String dni_gerente, boolean estado) {

        this.id_sucursal = id_sucursal;
        this.nombre = nombre;
        this.region = region;
        this.provincia = provincia;
        this.distrito = distrito;
        this.direccion = direccion;
        this.fecha_registro = fecha_registro;
        this.gerente = gerente;
        this.dni_gerente = dni_gerente;
        this.estado = estado;
    }

    // Getters y Setters
    
	public int getId_sucursal() {
		return id_sucursal;
	}

	public void setId_sucursal(int id_sucursal) {
		this.id_sucursal = id_sucursal;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Timestamp getFecha_registro() {
		return fecha_registro;
	}

	public void setFecha_registro(Timestamp fecha_registro) {
		this.fecha_registro = fecha_registro;
	}

	public String getGerente() {
		return gerente;
	}

	public void setGerente(String gerente) {
		this.gerente = gerente;
	}

	public String getDni_gerente() {
		return dni_gerente;
	}

	public void setDni_gerente(String dni_gerente) {
		this.dni_gerente = dni_gerente;
	}

	public boolean isEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	} 
}