/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import entidades.Jugador;

/**
 *
 * @author Sandra
 */
public interface IJugadorDAO {

    public void insertar(Jugador e);

    public void actualizar(Jugador e);

    public void eliminar(Long e);

    Jugador buscar(Long id);

    List<Jugador> listar();

}
