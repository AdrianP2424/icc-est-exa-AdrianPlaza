import controllers.ShipmentController;

import java.nio.channels.ShutdownChannelGroupException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import models.Shipment; 
import models.PackageDimensions;
import data.ShipmentData;

public class App {
    public static void main(String[] args) {
        
        List<Shipment> shipments = ShipmentData.createShipments();

        ShipmentController controller = new ShipmentController();

        Set<Shipment> ordered =
           controller.filterAndSortShipments(shipments, 50000);
        
        List<Shipment> bulky =
           controller.classifyAndExtractShipments( shipments, "Bulky");





       

        
        System.out.println("MÉTODO A:" + ordered.size());
        System.out.print("bulky:" + bulky.size());
        TreeSet<Shipment> filtrados = controller.filterAndSortShipments(shipments, 2);
        for (Shipment s : filtrados) {
            System.out.println(s);
        }

        
        System.out.println("MÉTODO B: Clasificar y extraer");
        Map<String, Set<Integer>> mapa = controller.groupByVolume(shipments);
        for (Map.Entry<String, Set<Integer>> entry : mapa.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

