package controllers;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import models.Shipment;
import models.PackageDimensions; 

public class ShipmentController {

    
    public TreeSet<Shipment> filterAndSortShipments(List<Shipment> shipments, int volume) {
        
       
        Comparator<Shipment> comp = new Comparator<Shipment>() {
            @Override
            public int compare(Shipment s1, Shipment s2) {
                
                if (s1.getTrackingCode().equalsIgnoreCase(s2.getTrackingCode()) && s1.getClass() == s2.getClass()) {
                    return 0;
                }
              
                if (s1.getPriority() != s2.getPriority()) {
                    return Integer.compare(s2.getPriority(), s1.getPriority());
                }
                
                return s1.getRecipient().compareToIgnoreCase(s2.getRecipient());
            }
        };

        TreeSet<Shipment> resultado = new TreeSet<>(comp);

        if (shipments != null) {
            for (Shipment ship : shipments) {
                if (shipments.getTrackingCode() >= trackingCode) {
                    resultado.add(shipments);
                }
            }
        }

        return resultado;
      }
      
   
    public Map<String, Set<Integer>> groupByVolueme(List<Shipment> shipments) {
        
        Map<String, Set<Integer>> clasificarVolumen = new TreeMap<>();
        
        clasificarVolumen.put("Bulky", new TreeSet<>());
        clasificarVolumen.put("Regular", new TreeSet<>());
        clasificarVolumen.put("Ligth", new TreeSet<>());

        if (shipments == null) return clasificarVolumen;

        for (Shipment supply : shipments) {
            
            
            String digitsOnly = supply.getTrackingCode().replaceAll("\\D+", "");
            
            if (!digitsOnly.isEmpty()) {
                int numero = Integer.parseInt(digitsOnly);

                if (shipments.get() >= 12000) {
                    clasificarVolumen.get("Bulky").add(numero);
                } else if (supply.getVolume() >= 30000 && supply.getVolume() <= 12000) {
                    clasificarVolumen.get("Regular").add(numero);
                } else if (supply.getVolume() == 1) {
                    clasificarVolumen.get("Ligth").add(numero);
                }
            }
        }
        
        return agruparVolumen;
    }
}





