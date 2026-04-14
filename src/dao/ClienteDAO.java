package dao;

import db.Conexion;
import modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private Conexion con = new Conexion();

    public boolean insertar(Cliente c){
        String sql = "INSERT INTO persona(nombre, edad, peso, estatura, imc, clasificacion) VALUES (?,?,?,?,?,?)";
        try(Connection cn = con.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getEdad());
            ps.setDouble(3, c.getPeso());
            ps.setDouble(4, c.getAltura());
            ps.setDouble(5, c.getImc());
            ps.setString(6, c.getNivel());
            return ps.executeUpdate() > 0;
        } catch(Exception e){ return false; }
    }

    public List<Cliente> obtener(){
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM persona";
        try(Connection cn = con.getConnection(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)){
            while(rs.next()){
                Cliente c = new Cliente();
                c.setNombre(rs.getString("nombre"));
                c.setImc(rs.getDouble("imc"));
                c.setNivel(rs.getString("clasificacion"));
                lista.add(c);
            }
        } catch(Exception e){ }
        return lista;
    }
}