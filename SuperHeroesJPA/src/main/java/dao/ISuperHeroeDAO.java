/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import Entity.SuperHeroe;
import java.util.List;

/**
 *
 * @author Sandra
 */
public interface ISuperHeroeDAO {
    public void insertar(SuperHeroe e);
    public void actualizar(SuperHeroe e);
    public void eliminar(Long e);
    SuperHeroe buscar(Long id);
    List<SuperHeroe> listar();
}
