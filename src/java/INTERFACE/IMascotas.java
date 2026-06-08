/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package INTERFACE;

import MODEL.Mascota;
import java.util.List;

/**
 *
 * @author James Rios
 */
public interface IMascotas {
    
    // VARIABLES LLAMADAS
    public boolean insertar(Mascota m);
    public List<Mascota> listarTodo();
    public Mascota buscarPorId(int id);
}

