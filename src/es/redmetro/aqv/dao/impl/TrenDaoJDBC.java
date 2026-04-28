package es.redmetro.aqv.dao.impl;
import es.redmetro.aqv.daoo.ITrenDAOO;
import es.redmetro.aqv.vo.Tren;
import java.sql.Connection;

public class TrenDaoJDBC implements ITrenDAOO {
    private Connection conexion;

    public Tren buscarTrenPorId(int idTren) { return null; }
    public void anyadirTren(Tren tren) {}
    public void actualizarInformacionTren(Tren tren) {}
    public void borrarTren(int idTren) {}
}