package Dominio;

import java.util.ArrayList;

public class Lista {

    public Lista(String Nombre, int Edad, String Sexo) {
    }
    
    private ArrayList<Mascotas> Mascota = new ArrayList<>();
    
    public void AgregarMascota(Mascotas mascota) {
        Mascota.add(mascota);
    }
    
    public void EliminarMascota(int posicion){
        Mascota.remove(posicion);
    }
    
    public ArrayList<Mascotas> getMascotas(){
        return Mascota;
    }
}
