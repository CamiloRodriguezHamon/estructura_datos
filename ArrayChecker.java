package checker;

// Las importaciones siempre van después del 'package' y antes de la clase.
import java.util.HashSet;
import java.util.Set;

public class ArrayChecker {

    /**
     * Decide si S es un subconjunto de T. Complejidad esperada O(m + n).
     */
    public static boolean isSubset(int[] S, int[] T) {
        if (S == null) {
            return true;
        }
        if (T == null) {
            return S.length == 0;
        }

        // 1. Almacenar todos los elementos de T en un HashSet (O(n) esperado)
        Set<Integer> setT = new HashSet<>();
        for (int t : T) {
            setT.add(t);
        }

        // 2. Verificar si cada elemento de S existe en T (O(m) esperado)
        for (int s : S) {
            if (!setT.contains(s)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Método principal para probar la función isSubset.
     */
    public static void main(String[] args) {
        int[] S1 = {1, 3, 5};
        int[] T1 = {5, 2, 1, 3, 4}; 
        
        int[] S2 = {1, 9, 3};
        int[] T2 = {3, 1, 5, 7};
        
        System.out.println("S1 es subconjunto de T1: " + isSubset(S1, T1)); // Debería ser: true
        System.out.println("S2 es subconjunto de T2: " + isSubset(S2, T2)); // Debería ser: false
    }
}
