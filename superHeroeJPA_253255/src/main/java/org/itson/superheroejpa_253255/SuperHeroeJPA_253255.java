/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.itson.superheroejpa_253255;

import DAO.ISuperHeroeDAO;
import DAO.SuperHeroeDAO;
import entity.IdentidadSecreta;
import entity.SuperHeroe;
import entity.Universo;

/**
 *
 * @author Laboratorios
 */
public class SuperHeroeJPA_253255 {

    public static void main(String[] args) {
        ISuperHeroeDAO dao = new SuperHeroeDAO();
        
        SuperHeroe spiderman = new SuperHeroe("Spider-Man", Universo.MARVEL, new IdentidadSecreta("Peter Parker", "New York", "Fotografo"), "Con un gran poder viene gran responsabilidad");
        SuperHeroe Batman = new SuperHeroe("Batman", Universo.DC, new IdentidadSecreta("Bruce Wayne", "Gotham", "Empresario"), "Soy la venganza");
        SuperHeroe Goku = new SuperHeroe("Goku", Universo.INDEPENDIENTE, new IdentidadSecreta("Kakarotto", "Planeta Tierra", "Guerrero"), "¡Kamehameha!");
    
        dao.insertar(Goku);
        dao.insertar(spiderman);
        dao.insertar(Batman);
        
        System.out.println("Lista inicial de superheroes: ");
        dao.listar().forEach(h -> System.out.println(h.getId() + " - " + h.getNombre() + " (" + h.getUniverso() + ")"));
        
        SuperHeroe batmanBD = dao.buscar(Batman.getId());
        batmanBD.getIdentidadSecreta().setCiudad("Ciudad Gotica");
        dao.actualizar(batmanBD);
        
        System.out.println("Lista despues de modificar a Batman");
        dao.listar().forEach(h -> System.out.println(h.getId() + " - " + h.getNombre() + " (" + h.getUniverso() + ")"));
        
        dao.eliminar(spiderman.getId());
        System.out.println("Lista despues de elimnar a Spider-MAn");
        dao.listar().forEach(h -> System.out.println(h.getId() + " - " + h.getNombre() + " (" + h.getUniverso() + ")"));
        
    }
}
