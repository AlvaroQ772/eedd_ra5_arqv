package es.redmetro.aqv.vo;
import java.util.Date;
import java.util.List;

public class Linea {
    private String codigoLinea;
    private int numero;
    private String nombreCorto;
    private String nombreLargo;
    private Date fechaInauguracion;
    private String numeroKms;
    
    private Color color; 
    private List<LineaEstacion> listaEstaciones;
	public String getCodigoLinea() {
		return codigoLinea;
	}
	public void setCodigoLinea(String codigoLinea) {
		this.codigoLinea = codigoLinea;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public String getNombreCorto() {
		return nombreCorto;
	}
	public void setNombreCorto(String nombreCorto) {
		this.nombreCorto = nombreCorto;
	}
	public String getNombreLargo() {
		return nombreLargo;
	}
	public void setNombreLargo(String nombreLargo) {
		this.nombreLargo = nombreLargo;
	}
	public Date getFechaInauguracion() {
		return fechaInauguracion;
	}
	public void setFechaInauguracion(Date fechaInauguracion) {
		this.fechaInauguracion = fechaInauguracion;
	}
	public String getNumeroKms() {
		return numeroKms;
	}
	public void setNumeroKms(String numeroKms) {
		this.numeroKms = numeroKms;
	}
	public Color getColor() {
		return color;
	}
	public void setColor(Color color) {
		this.color = color;
	}
	public List<LineaEstacion> getListaEstaciones() {
		return listaEstaciones;
	}
	public void setListaEstaciones(List<LineaEstacion> listaEstaciones) {
		this.listaEstaciones = listaEstaciones;
	} 
}