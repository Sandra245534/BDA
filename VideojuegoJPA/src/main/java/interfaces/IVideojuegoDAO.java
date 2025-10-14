/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Videojuego;
import java.util.List;

/**
 *
 * @author Sandra
 */
public interface IVideojuegoDAO {

    public void insertar(Videojuego e);

    public void actualizar(Videojuego e);

    public void eliminar(Long e);

    Videojuego buscar(Long id);

    List<Videojuego> listar();
}
