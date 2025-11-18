package org.uma.ed.datastructures.heap;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Comparator;
import java.util.Arrays;
import java.util.List;

/**
 * Conjunto de pruebas para la clase BinaryHeap
 */
class BinaryHeapTest {

    @Nested
    @DisplayName("Tests de Constructores")
    class ConstructorTests {

        @Test
        @DisplayName("Constructor con comparador y capacidad válida")
        void testConstructorWithComparatorAndCapacity() {
            Comparator<Integer> comparator = Comparator.naturalOrder();
            BinaryHeap<Integer> heap = new BinaryHeap<>(comparator, 20);

            assertTrue(heap.isEmpty());
            assertEquals(0, heap.size());
        }

        @Test
        @DisplayName("Constructor con capacidad inválida lanza excepción")
        void testConstructorWithInvalidCapacity() {
            Comparator<Integer> comparator = Comparator.naturalOrder();
            assertThrows(IllegalArgumentException.class,
                    () -> new BinaryHeap<>(comparator, 0));
            assertThrows(IllegalArgumentException.class,
                    () -> new BinaryHeap<>(comparator, -1));
        }

        @Test
        @DisplayName("Constructor con solo comparador")
        void testConstructorWithComparator() {
            Comparator<Integer> comparator = Comparator.naturalOrder();
            BinaryHeap<Integer> heap = new BinaryHeap<>(comparator);
            assertTrue(heap.isEmpty());
        }
    }

    @Nested
    @DisplayName("Tests de Métodos Estáticos de Creación")
    class StaticFactoryTests {

        @Test
        @DisplayName("empty() crea heap vacío")
        void testEmpty() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            assertTrue(heap.isEmpty());
            assertEquals(0, heap.size());
        }

        @Test
        @DisplayName("empty(comparator) crea heap vacío con comparador")
        void testEmptyWithComparator() {
            Comparator<Integer> comparatorrev = Comparator.reverseOrder();
            BinaryHeap<Integer> heap = BinaryHeap.empty(comparatorrev);
            assertTrue(heap.isEmpty());
        }

        @Test
        @DisplayName("withCapacity() crea heap con capacidad inicial")
        void testWithCapacity() {
            BinaryHeap<Integer> heap = BinaryHeap.withCapacity(50);
            assertTrue(heap.isEmpty());
        }

        @Test
        @DisplayName("withCapacity(comparator, capacity) crea heap correctamente")
        void testWithCapacityAndComparator() {
            Comparator<Integer> comparator = Comparator.naturalOrder();
            BinaryHeap<Integer> heap = BinaryHeap.withCapacity(comparator, 30);
            assertTrue(heap.isEmpty());
        }

        @Test
        @DisplayName("of() crea heap con elementos dados")
        void testOf() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 7, 1, 9, 2);
            assertEquals(6, heap.size());
            assertEquals(1, heap.minimum());
        }

        @Test
        @DisplayName("of(comparator, elements) con comparador reverso")
        void testOfWithReverseComparator() {
            BinaryHeap<Integer> heap = BinaryHeap.of(Comparator.reverseOrder(), 5, 3, 7, 1, 9);
            assertEquals(5, heap.size());
            assertEquals(9, heap.minimum()); // máximo con orden reverso
        }

        @Test
        @DisplayName("from(iterable) crea heap desde iterable")
        void testFrom() {
            List<Integer> list = Arrays.asList(4, 2, 8, 1, 5);
            BinaryHeap<Integer> heap = BinaryHeap.from(list);
            assertEquals(5, heap.size());
            assertEquals(1, heap.minimum());
        }

        @Test
        @DisplayName("from(comparator, iterable) con comparador personalizado")
        void testFromWithComparator() {
            List<Integer> list = Arrays.asList(4, 2, 8, 1, 5);
            BinaryHeap<Integer> heap = BinaryHeap.from(Comparator.reverseOrder(), list);
            assertEquals(5, heap.size());
            assertEquals(8, heap.minimum());
        }

        @Test
        @DisplayName("copyOf() crea copia exacta del heap")
        void testCopyOf() {
            BinaryHeap<Integer> original = BinaryHeap.of(5, 3, 7, 1, 9);
            BinaryHeap<Integer> copy = BinaryHeap.copyOf(original);

            assertEquals(original.size(), copy.size());
            assertEquals(original.minimum(), copy.minimum());

            // Modificar el original no debe afectar la copia
            original.deleteMinimum();
            assertNotEquals(original.size(), copy.size());
        }
    }

    @Nested
    @DisplayName("Tests de Operaciones Básicas")
    class BasicOperationsTests {

        @Test
        @DisplayName("isEmpty() retorna true para heap vacío")
        void testIsEmptyTrue() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            assertTrue(heap.isEmpty());
        }

        @Test
        @DisplayName("isEmpty() retorna false para heap con elementos")
        void testIsEmptyFalse() {
            BinaryHeap<Integer> heap = BinaryHeap.of(1, 2, 3);
            assertFalse(heap.isEmpty());
        }

        @Test
        @DisplayName("size() retorna tamaño correcto")
        void testSize() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            assertEquals(0, heap.size());

            heap.insert(1);
            assertEquals(1, heap.size());

            heap.insert(2);
            assertEquals(2, heap.size());
        }

        @Test
        @DisplayName("comparator() retorna el comparador usado")
        void testComparator() {
            Comparator<Integer> comp = Comparator.reverseOrder();
            BinaryHeap<Integer> heap = BinaryHeap.empty(comp);
            assertEquals(comp, heap.comparator());
        }

        @Test
        @DisplayName("clear() vacía el heap")
        void testClear() {
            BinaryHeap<Integer> heap = BinaryHeap.of(1, 2, 3, 4, 5);
            assertFalse(heap.isEmpty());

            heap.clear();
            assertTrue(heap.isEmpty());
            assertEquals(0, heap.size());
        }
    }

    @Nested
    @DisplayName("Tests de insert()")
    class InsertTests {

        @Test
        @DisplayName("insert() en heap vacío")
        void testInsertInEmpty() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            heap.insert(5);
            assertEquals(1, heap.size());
            assertEquals(5, heap.minimum());
        }

        @Test
        @DisplayName("insert() múltiples elementos mantiene propiedad min-heap")
        void testInsertMultiple() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            heap.insert(5);
            heap.insert(3);
            heap.insert(7);
            heap.insert(1);

            assertEquals(4, heap.size());
            assertEquals(1, heap.minimum());
        }

        @Test
        @DisplayName("insert() elementos en orden ascendente")
        void testInsertAscending() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            for (int i = 1; i <= 10; i++) {
                heap.insert(i);
            }
            assertEquals(10, heap.size());
            assertEquals(1, heap.minimum());
        }

        @Test
        @DisplayName("insert() elementos en orden descendente")
        void testInsertDescending() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            for (int i = 10; i >= 1; i--) {
                heap.insert(i);
            }
            assertEquals(10, heap.size());
            assertEquals(1, heap.minimum());
        }

        @Test
        @DisplayName("insert() aumenta capacidad automáticamente")
        void testInsertExpandsCapacity() {
            BinaryHeap<Integer> heap = BinaryHeap.withCapacity(2);
            for (int i = 0; i < 100; i++) {
                heap.insert(i);
            }
            assertEquals(100, heap.size());
        }
    }

    @Nested
    @DisplayName("Tests de minimum()")
    class MinimumTests {

        @Test
        @DisplayName("minimum() retorna el elemento mínimo")
        void testMinimum() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 7, 1, 9);
            assertEquals(1, heap.minimum());
        }

        @Test
        @DisplayName("minimum() no modifica el heap")
        void testMinimumDoesNotModify() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 7, 1, 9);
            int sizeBefore = heap.size();
            heap.minimum();
            assertEquals(sizeBefore, heap.size());
        }

        @Test
        @DisplayName("minimum() en heap vacío lanza excepción")
        void testMinimumOnEmpty() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            assertThrows(EmptyHeapException.class, heap::minimum);
        }

        @Test
        @DisplayName("minimum() con comparador reverso retorna máximo")
        void testMinimumWithReverseComparator() {
            BinaryHeap<Integer> heap = BinaryHeap.of(Comparator.reverseOrder(), 5, 3, 7, 1, 9);
            assertEquals(9, heap.minimum());
        }
    }

    @Nested
    @DisplayName("Tests de deleteMinimum()")
    class DeleteMinimumTests {

        @Test
        @DisplayName("deleteMinimum() elimina el mínimo")
        void testDeleteMinimum() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 7, 1, 9);
            heap.deleteMinimum();
            assertEquals(4, heap.size());
            assertEquals(3, heap.minimum());
        }

        @Test
        @DisplayName("deleteMinimum() múltiples veces")
        void testDeleteMinimumMultiple() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 7, 1, 9, 2, 4);

            heap.deleteMinimum();
            assertEquals(2, heap.minimum());

            heap.deleteMinimum();
            assertEquals(3, heap.minimum());

            heap.deleteMinimum();
            assertEquals(4, heap.minimum());
        }

        @Test
        @DisplayName("deleteMinimum() hasta vaciar el heap")
        void testDeleteMinimumUntilEmpty() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 7);

            heap.deleteMinimum();
            heap.deleteMinimum();
            heap.deleteMinimum();

            assertTrue(heap.isEmpty());
        }

        @Test
        @DisplayName("deleteMinimum() en heap vacío lanza excepción")
        void testDeleteMinimumOnEmpty() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            assertThrows(EmptyHeapException.class, heap::deleteMinimum);
        }

        @Test
        @DisplayName("deleteMinimum() mantiene propiedad de heap")
        void testDeleteMinimumMaintainsHeapProperty() {
            BinaryHeap<Integer> heap = BinaryHeap.of(1, 3, 2, 7, 5, 4, 6);
            int[] expected = {1, 2, 3, 4, 5, 6, 7};

            for (int exp : expected) {
                assertEquals(exp, heap.minimum());
                heap.deleteMinimum();
            }
            assertTrue(heap.isEmpty());
        }
    }

    @Nested
    @DisplayName("Tests de Integración")
    class IntegrationTests {

        @Test
        @DisplayName("Operaciones mixtas: insert y deleteMinimum")
        void testMixedOperations() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();

            heap.insert(5);
            heap.insert(3);
            assertEquals(3, heap.minimum());

            heap.deleteMinimum();
            assertEquals(5, heap.minimum());

            heap.insert(1);
            heap.insert(7);
            assertEquals(1, heap.minimum());

            heap.deleteMinimum();
            assertEquals(5, heap.minimum());
        }

        @Test
        @DisplayName("Heap sort usando el heap")
        void testHeapSort() {
            Integer[] values = {9, 3, 7, 1, 5, 2, 8, 4, 6};
            BinaryHeap<Integer> heap = BinaryHeap.of(values);

            Integer[] sorted = new Integer[values.length];
            for (int i = 0; i < sorted.length; i++) {
                sorted[i] = heap.minimum();
                heap.deleteMinimum();
            }

            for (int i = 0; i < sorted.length - 1; i++) {
                assertTrue(sorted[i] <= sorted[i + 1]);
            }
        }

        @Test
        @DisplayName("Heap con elementos duplicados")
        void testDuplicateElements() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 5, 1, 3, 1);
            assertEquals(6, heap.size());
            assertEquals(1, heap.minimum());

            heap.deleteMinimum();
            assertEquals(1, heap.minimum());
        }

        @Test
        @DisplayName("Heap con un solo elemento")
        void testSingleElement() {
            BinaryHeap<Integer> heap = BinaryHeap.of(42);
            assertEquals(1, heap.size());
            assertEquals(42, heap.minimum());

            heap.deleteMinimum();
            assertTrue(heap.isEmpty());
        }

        @Test
        @DisplayName("Heap con elementos negativos")
        void testNegativeElements() {
            BinaryHeap<Integer> heap = BinaryHeap.of(-5, -1, -10, 3, 0);
            assertEquals(-10, heap.minimum());

            heap.deleteMinimum();
            assertEquals(-5, heap.minimum());
        }
    }

    @Nested
    @DisplayName("Tests con Objetos Personalizados")
    class CustomObjectTests {

        record Person(String name, int age) implements Comparable<Person> {
            @Override
            public int compareTo(Person other) {
                return Integer.compare(this.age, other.age);
            }
        }

        @Test
        @DisplayName("Heap con objetos personalizados y orden natural")
        void testCustomObjectsNaturalOrder() {
            Person p1 = new Person("Ana", 25);
            Person p2 = new Person("Bob", 30);
            Person p3 = new Person("Carlos", 20);

            BinaryHeap<Person> heap = BinaryHeap.of(p1, p2, p3);
            assertEquals(p3, heap.minimum());
        }

        @Test
        @DisplayName("Heap con objetos personalizados y comparador personalizado")
        void testCustomObjectsCustomComparator() {
            Person p1 = new Person("Ana", 25);
            Person p2 = new Person("Bob", 30);
            Person p3 = new Person("Carlos", 20);

            Comparator<Person> byName = Comparator.comparing(Person::name);
            BinaryHeap<Person> heap = BinaryHeap.of(byName, p1, p2, p3);
            assertEquals(p1, heap.minimum());
        }
    }

    @Nested
    @DisplayName("Tests de toString()")
    class ToStringTests {

        @Test
        @DisplayName("toString() de heap vacío")
        void testToStringEmpty() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            String result = heap.toString();
            assertNotNull(result);
            assertTrue(result.contains("BinaryHeap"));
        }

        @Test
        @DisplayName("toString() de heap con elementos")
        void testToStringWithElements() {
            BinaryHeap<Integer> heap = BinaryHeap.of(5, 3, 7);
            String result = heap.toString();
            assertNotNull(result);
            assertTrue(result.contains("BinaryHeap"));
            assertTrue(result.contains("Node"));
        }
    }

    @Nested
    @DisplayName("Tests de Rendimiento y Límites")
    class PerformanceTests {

        @Test
        @DisplayName("Heap con gran cantidad de elementos")
        void testLargeHeap() {
            BinaryHeap<Integer> heap = BinaryHeap.empty();
            int n = 10000;

            for (int i = n; i > 0; i--) {
                heap.insert(i);
            }

            assertEquals(n, heap.size());
            assertEquals(1, heap.minimum());

            for (int i = 1; i <= n; i++) {
                assertEquals(i, heap.minimum());
                heap.deleteMinimum();
            }
            assertTrue(heap.isEmpty());
        }
    }
}