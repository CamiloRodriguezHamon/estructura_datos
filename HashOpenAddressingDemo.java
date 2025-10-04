import java.util.Arrays;

/**
 * Demostración de resolución de colisiones con direccionamiento abierto:
 *  - Sondeo lineal
 *  - Sondeo cuadrático
 *  - Doble hash
 *
 * Nota: No implementa borrado (no se requieren "tumbas"). Solo inserción y búsqueda.
 */
public class HashOpenAddressingDemo {

    /* ===================== SONDEO LINEAL ===================== */
    static class LinearProbingHash {
        private final Integer[] table;
        private final int m;

        public LinearProbingHash(int capacity) {
            this.m = capacity;
            this.table = new Integer[m];
        }

        private int h(int k) { return Math.floorMod(k, m); }

        public void put(int key) {
            int idx = h(key);
            int i = 0;
            while (table[idx] != null && !table[idx].equals(key)) {
                i++;
                if (i == m) throw new IllegalStateException("Tabla llena (lineal).");
                idx = (h(key) + i) % m; // +1, +2, +3, ...
            }
            table[idx] = key;
        }

        public boolean contains(int key) {
            int idx = h(key);
            int i = 0;
            while (table[idx] != null) {
                if (table[idx].equals(key)) return true;
                i++;
                if (i == m) return false;
                idx = (h(key) + i) % m;
            }
            return false;
        }

        public void dump() {
            System.out.println("Linear: " + Arrays.toString(table));
        }
    }

    /* =================== SONDEO CUADRÁTICO ==================== */
    static class QuadraticProbingHash {
        private final Integer[] table;
        private final int m;

        public QuadraticProbingHash(int capacity) {
            this.m = capacity;
            this.table = new Integer[m];
        }

        private int h(int k) { return Math.floorMod(k, m); }

        public void put(int key) {
            int base = h(key);
            int i = 0;
            int idx = base;
            while (table[idx] != null && !table[idx].equals(key)) {
                i++;
                if (i == m) throw new IllegalStateException("Tabla llena (cuadrático).");
                idx = (base + i * i) % m; // +1^2, +2^2, +3^2, ...
            }
            table[idx] = key;
        }

        public boolean contains(int key) {
            int base = h(key);
            int i = 0;
            int idx = base;
            while (table[idx] != null) {
                if (table[idx].equals(key)) return true;
                i++;
                if (i == m) return false;
                idx = (base + i * i) % m;
            }
            return false;
        }

        public void dump() {
            System.out.println("Quadratic: " + Arrays.toString(table));
        }
    }

    /* ======================= DOBLE HASH ======================= */
    static class DoubleHashingHash {
        private final Integer[] table;
        private final int m;
        private final int r; // primo menor que m, usado en h2

        public DoubleHashingHash(int capacity, int secondHashPrime) {
            this.m = capacity;
            this.r = secondHashPrime; // e.g., si m=10, usar r=7
            this.table = new Integer[m];
        }

        private int h1(int k) { return Math.floorMod(k, m); }
        private int h2(int k) {
            int step = r - Math.floorMod(k, r);
            return (step == 0) ? 1 : step; // evitar paso 0
        }

        public void put(int key) {
            int base = h1(key);
            int step = h2(key);
            int i = 0;
            int idx = base;
            while (table[idx] != null && !table[idx].equals(key)) {
                i++;
                if (i == m) throw new IllegalStateException("Tabla llena (doble hash).");
                idx = (base + i * step) % m;
            }
            table[idx] = key;
        }

        public boolean contains(int key) {
            int base = h1(key);
            int step = h2(key);
            int i = 0;
            int idx = base;
            while (table[idx] != null) {
                if (table[idx].equals(key)) return true;
                i++;
                if (i == m) return false;
                idx = (base + i * step) % m;
            }
            return false;
        }

        public void dump() {
            System.out.println("DoubleHash: " + Arrays.toString(table));
        }
    }

    /* ========================= DEMO ========================== */
    public static void main(String[] args) {
        int m = 10;      // tamaño de tabla
        int r = 7;       // primo < m para h2
        int[] keys = {12, 22, 32, 42, 52, 62, 72}; // muchas colisiones en h(k)=k % 10

        LinearProbingHash linear = new LinearProbingHash(m);
        QuadraticProbingHash quad = new QuadraticProbingHash(m);
        DoubleHashingHash dbl = new DoubleHashingHash(m, r);

        // Insertar
        for (int k : keys) {
            linear.put(k);
            quad.put(k);
            dbl.put(k);
        }

        // Mostrar tablas
        linear.dump();    // típico: 12 en 2, 22 en 3, 32 en 4, ...
        quad.dump();      // típico: 12 en 2, 22 en 3, 32 en 6, 42 en 1, ...
        dbl.dump();       // dispersión más uniforme según h2

        // Búsqueda de ejemplo
        int q1 = 32, q2 = 99;
        System.out.println("\nContains 32?");
        System.out.println("Linear: " + linear.contains(q1));
        System.out.println("Quadratic: " + quad.contains(q1));
        System.out.println("DoubleHash: " + dbl.contains(q1));

        System.out.println("\nContains 99?");
        System.out.println("Linear: " + linear.contains(q2));
        System.out.println("Quadratic: " + quad.contains(q2));
        System.out.println("DoubleHash: " + dbl.contains(q2));
    }
}
