
package com.example.autolocapi.interfaces;

import com.example.autolocapi.domain.Vehicule;

public interface ModificationVehicule {

    Vehicule ajouter(Vehicule vehicule);

    Vehicule modifier(Long id, Vehicule vehicule);

    void supprimer(Long id);
}
