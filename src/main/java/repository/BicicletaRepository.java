package repository;

import db.Conexion;
import model.Bicicleta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BicicletaRepository {

    public void insertarStock(Bicicleta bicicleta) {
        String sql = "INSERT INTO bicicletas (marca, precio, disponibles) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bicicleta.getMarca());
            ps.setLong(2, bicicleta.getPrecio());
            ps.setInt(3, bicicleta.getDisponibles());
            ps.executeUpdate();
            System.out.println("Bicicleta insertada correctamente.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Bicicleta> listarBicicletas() {
        List<Bicicleta> bicicletas = new ArrayList<>();
        String sql = "SELECT * FROM bicicletas";
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                bicicletas.add(new Bicicleta(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getLong("precio"),
                        rs.getInt("disponibles")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicletas;
    }

    public Bicicleta consultarStockPorId(Integer id) {
        Bicicleta bicicleta = null;
        String sql = "SELECT id, marca, precio, disponibles FROM bicicletas WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    bicicleta = new Bicicleta(
                            rs.getInt("id"),
                            rs.getString("marca"),
                            rs.getLong("precio"),
                            rs.getInt("disponibles")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicleta;
    }

    public List<Bicicleta> consultarStockPorMarca(String marca) {
        List<Bicicleta> bicicletas = new ArrayList<>();
        String sql = "SELECT id, marca, precio, disponibles FROM bicicletas WHERE marca = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, marca);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    bicicletas.add(new Bicicleta(
                            rs.getInt("id"),
                            rs.getString("marca"),
                            rs.getLong("precio"),
                            rs.getInt("disponibles")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicletas;
    }

    public void eliminarStockPorId(Integer id) {
        String sql = "DELETE FROM bicicletas WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Bicicleta eliminada correctamente.");
            } else {
                System.out.println("No se encontró bicicleta con ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public void actualizarStock(Integer id, Integer nuevoStock) {
        String sql = "UPDATE bicicletas SET disponibles = ? WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevoStock);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
