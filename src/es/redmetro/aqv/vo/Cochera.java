package es.redmetro.aqv.vo;

public class Cochera {
    private int identificador;
    private boolean esDeposito;
    protected String nombre;
    protected String direccion;
	public int getIdentificador() {
		return identificador;
	}
	public void setIdentificador(int identificador) {
		this.identificador = identificador;
	}
	public boolean isEsDeposito() {
		return esDeposito;
	}
	public void setEsDeposito(boolean esDeposito) {
		this.esDeposito = esDeposito;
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
}