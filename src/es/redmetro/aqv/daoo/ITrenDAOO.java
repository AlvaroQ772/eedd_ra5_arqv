package es.redmetro.aqv.daoo;
import es.redmetro.aqv.vo.Tren;

public interface ITrenDAOO {
    Tren buscarTrenPorId(int idTren);
    void anyadirTren(Tren tren);
    void actualizarInformacionTren(Tren tren);
    void borrarTren(int idTren);
}