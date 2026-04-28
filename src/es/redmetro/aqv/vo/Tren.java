package es.redmetro.aqv.vo;
import java.util.Date;

public class Tren {
    private String codigoTren;
    private String modelo;
    private String empresa;
    private Date fechaReserva;
    
    private Linea linea; 
    private Cochera cochera;
	public String getCodigoTren() {
		return codigoTren;
	}
	public void setCodigoTren(String codigoTren) {
		this.codigoTren = codigoTren;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getEmpresa() {
		return empresa;
	}
	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}
	public Date getFechaReserva() {
		return fechaReserva;
	}
	public void setFechaReserva(Date fechaReserva) {
		this.fechaReserva = fechaReserva;
	}
	public Linea getLinea() {
		return linea;
	}
	public void setLinea(Linea linea) {
		this.linea = linea;
	}
	public Cochera getCochera() {
		return cochera;
	}
	public void setCochera(Cochera cochera) {
		this.cochera = cochera;
	} 
}