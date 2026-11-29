package ec.edu.uagraria.postcosecha.servicio;

public class DemoTaller7 {
    public static void main(String[] args) {
        Inventario inv = new Inventario();
        inv.registrar(new ItemInventario("FRU-0001", "LoteFruta", "Mango exportacion", 420.0));
        inv.registrar(new ItemInventario("REC-0001", "LoteRechazado", "Merma por madurez", 65.0));
        inv.registrar(new ItemInventario("ACO-0001", "InsumoAcopio", "Jabas plasticas", 150.0));
        inv.registrar(new ItemInventario("FRU-0002", "LoteFruta", "Banano fresco", 580.0));
        inv.registrar(new ItemInventario("FRU-0001", "LoteFruta", "Mango (reingreso)", 80.0));

        System.out.println("Registros (List): " + inv.registros().size());
        System.out.println("Codigos unicos (Set): " + inv.codigosUnicos());
        System.out.println("Total por tipo (Map): " + inv.totalPorTipo());
        System.out.println("Ordenados por cantidad (Comparator):");
        inv.ordenadosPorCantidad().forEach(i ->
                System.out.printf("  %-9s %-15s %7.1f%n", i.codigo(), i.tipo(), i.cantidad()));

        inv.ordenadosPorCantidad().forEach(inv::encolarDespacho);
        System.out.println("Despacho (Deque): " + inv.despacharSiguiente().orElseThrow().codigo()
                + " | pendientes: " + inv.pendientesDespacho());
    }
}