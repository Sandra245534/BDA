/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.superheroesjpa;

import Entity.IdentidadSecreta;
import Entity.SuperHeroe;
import Entity.Universo;
import dao.ISuperHeroeDAO;
import dao.SuperHeroeDAO;

/**
 *
 * @author Sandra
 */
public class SuperHeroesJPA {

    public static void main(String[] args) {
        ISuperHeroeDAO dao = new SuperHeroeDAO();
        
        SuperHeroe spiderman = new SuperHeroe("Spider-Man", Universo.MARVEL, new IdentidadSecreta("Peter Parker", "New York", "Fotografo"), "Un gran poder conlleva una gran responsabilidad");
        SuperHeroe batman = new SuperHeroe("Batman", Universo.DC, new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"), "Soy la venganza");

    }
}
