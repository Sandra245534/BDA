/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Direccion;
import java.util.List;

/**
 *
 * @author Sandra
 */
public interface IDireccionDAO {
    public void insertar(Direccion e);

    public void actualizar(Direccion e);

    public void eliminar(Long e);

    Direccion buscar(Long id);

    List<Direccion> listar();
}
