package es.redmetro.aqv.vo;

public class Estacion {
    private String codigo;
    private String nombre;
    public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public boolean isEsIntercambiador() {
		return esIntercambiador;
	}
	public void setEsIntercambiador(boolean esIntercambiador) {
		this.esIntercambiador = esIntercambiador;
	}
	private String direccion;
    public boolean esIntercambiador;
}