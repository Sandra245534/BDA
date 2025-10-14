/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Logro;
import java.util.List;

/**
 *
 * @author Sandra
 */
public interface ILogroDAO {

    public void insertar(Logro e);

    public void actualizar(Logro e);

    public void eliminar(Long e);

    Logro buscar(Long id);

    List<Logro> listar();

}
