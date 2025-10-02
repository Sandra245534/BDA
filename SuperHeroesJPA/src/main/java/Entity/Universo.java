/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Entity;

/**
 *
 * @author Sandra
 */
public enum Universo {
        MARVEL, DC, INDEPENDIENTE;
    
    public static Universo getMARVEL() {        
        return MARVEL;
    }

    public static Universo getDC() {
        return DC;
    }

    public static Universo getINDEPENDIENTE() {
        return INDEPENDIENTE;
    }
}
