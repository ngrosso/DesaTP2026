package tp.algoritmos;

import tp.modelo.Expedicion;

public final class Ordenamientos {
    private Ordenamientos() {
    }

    public static final int PUNTAJE = 1, TESOROS = 2, TIEMPO = 3, CELDAS = 4;

    /**
     * Compara según criterio: negativo si a va antes que b, positivo si va después.
     * Empates: id ascendente para obtener orden determinista.
     */
    public static int comparar(Expedicion expedicionA, Expedicion expedicionB, int criterio) {
        int aux = 0;

        switch (criterio) {
            case PUNTAJE:
                if (expedicionA.getPuntaje() > expedicionB.getPuntaje()) {
                    aux = -1;
                } else if (expedicionA.getPuntaje() < expedicionB.getPuntaje()) {
                    aux = 1;
                } else {
                    if (expedicionA.getId() < expedicionB.getId()) {
                        aux = -1;
                    } else if (expedicionA.getId() > expedicionB.getId()) {
                        aux = 1;
                    }
                }
                break;

            case TESOROS:
                if (expedicionA.getTesorosRecuperados() > expedicionB.getTesorosRecuperados()) {
                    aux = -1;
                } else if (expedicionA.getTesorosRecuperados() < expedicionB.getTesorosRecuperados()) {
                    aux = 1;
                } else {
                    if (expedicionA.getId() < expedicionB.getId()) {
                        aux = -1;
                    } else if (expedicionA.getId() > expedicionB.getId()) {
                        aux = 1;
                    }
                }
                break;

            case TIEMPO:
                if (expedicionA.getTiempoNanos() < expedicionB.getTiempoNanos()) {
                    aux = -1;
                } else if (expedicionA.getTiempoNanos() > expedicionB.getTiempoNanos()) {
                    aux = 1;
                } else {
                    if (expedicionA.getId() < expedicionB.getId()) {
                        aux = -1;
                    } else if (expedicionA.getId() > expedicionB.getId()) {
                        aux = 1;
                    }
                }
                break;

            case CELDAS:
                if (expedicionA.getCeldasVisitadas() < expedicionB.getCeldasVisitadas()) {
                    aux = -1;
                } else if (expedicionA.getCeldasVisitadas() > expedicionB.getCeldasVisitadas()) {
                    aux = 1;
                } else {
                    if (expedicionA.getId() < expedicionB.getId()) {
                        aux = -1;
                    } else if (expedicionA.getId() > expedicionB.getId()) {
                        aux = 1;
                    }
                }
                break;

            // Caso especial para pruebas de ordenamiento estilo peor caso de tiempo
            case 5:
                if (expedicionA.getTiempoNanos() > expedicionB.getTiempoNanos()) {
                    aux = -1;
                } else if (expedicionA.getTiempoNanos() < expedicionB.getTiempoNanos()) {
                    aux = 1;
                } else {
                    if (expedicionA.getId() > expedicionB.getId()) {
                        aux = -1;
                    } else if (expedicionA.getId() < expedicionB.getId()) {
                        aux = 1;
                    }
                }
                break;
            default:
                System.out.println("Criterio invalido");
                break;
        }

        return aux;
    }

    /** Ordenar in-place; elegir un algoritmo de fuerza bruta. */
    public static void ordenarFuerzaBruta(Expedicion[] arrExpedicion, int criterio) {
        long inicio = System.nanoTime(), fin;

        if (arrExpedicion != null) {

            // System.out.println("Antes de ordenar");
            // mostrarArreglo(arrExpedicion);

            if (arrExpedicion.length > 1) {
                for (int i = 1; i < arrExpedicion.length; i++) {        
                    Expedicion expedicion = arrExpedicion[i];           // expedicion es la expedicion actual a comparar copiada del arreglo
                    int j = i - 1;                                      // inicializa j inmediatamente antes de i

                    // Cuando el while termina es porque j < 0 o porque arrExpedicion[j] ya no va después de expedicion 
                    while (j >= 0 && comparar(expedicion, arrExpedicion[j], criterio) < 0) {
                        arrExpedicion[j + 1] = arrExpedicion[j];        // Desplaza los elementos un lugar a la derecha
                        j = j - 1;                                      // retrocede el indice para comparar nuevamente
                    }
                    arrExpedicion[j + 1] = expedicion;                  // Inserta la expedicion en el hueco disponible
                }
            }

            // System.out.println("Despues de ordenar");
            // mostrarArreglo(arrExpedicion);
        }

        fin = System.nanoTime() - inicio;
        System.out.println("El metodo tardo: " + fin);
    }

    /** Ordenar in-place; elegir Heap Sort, Quick Sort o Merge Sort. */
    public static void ordenarDivideVenceras(Expedicion[] arrExpedicion, int criterio) {
        long inicio = System.nanoTime(), fin;

        if (arrExpedicion != null) {
            // System.out.println("Antes de ordenar");
            // mostrarArreglo(arrExpedicion);

            if (arrExpedicion.length > 1) {
                mergeSort(arrExpedicion, 0, arrExpedicion.length - 1, criterio);
            }

            // System.out.println("Despues de ordenar");
            // mostrarArreglo(arrExpedicion);
        }

        fin = System.nanoTime() - inicio;
        System.out.println("El metodo tardo: " + fin);
    }

    public static void mergeSort(Expedicion[] arrExpedicion, int izq, int der, int criterio) {
        if (izq < der) {
            int mid = (izq + der) / 2;
            mergeSort(arrExpedicion, izq, mid, criterio);       // Izquierda
            mergeSort(arrExpedicion, mid + 1, der, criterio);   // Derecha 
            merge(arrExpedicion, izq, mid, der, criterio);      // Junta en el arreglo original
        }
    }

    public static void merge(Expedicion[] arrExpedicion, int izq, int mid, int der, int criterio) {
        int eIzq = mid - izq + 1;   // cant elementos izq
        int eDer = der - mid;       // cant elementos der

        Expedicion[] L = new Expedicion[eIzq];  // arr aux
        Expedicion[] R = new Expedicion[eDer];  // arr aux

        for (int i = 0; i < eIzq; i++) {
            L[i] = arrExpedicion[izq + i];      // Copia los elem del subarray izquierdo a L
        }
        for (int j = 0; j < eDer; j++) {
            R[j] = arrExpedicion[mid + 1 + j];  // Copia los elem del subarray derecho a R
        }

        int i = 0, j = 0;       // Indices de lectura
        int k = izq;            // Indices de escritura

        while (i < eIzq && j < eDer) {
            if (comparar(L[i], R[j], criterio) <= 0) {  // Compara si L[i] debe ir antes que R[j] segun el criterio
                arrExpedicion[k] = L[i];                // Sobreescribe L[i] en arrExpedicion[k] 
                i++;                                    // y avanza en i
            } else {                                    // Sino
                arrExpedicion[k] = R[j];                // Sobreescribe R[j] en arrExpedicion[k] 
                j++;                                    // y avanza en j
            }
            k++;
        }

        // Si termino R y quedan elementos en L, se agregan en orden
        while (i < eIzq) {
            arrExpedicion[k] = L[i];
            i++;
            k++;
        }

        // Si termino L y quedan elementos en R, se agregan en orden
        while (j < eDer) {
            arrExpedicion[k] = R[j];
            j++;
            k++;
        }
    }

    public static void mostrarArreglo(Expedicion[] arrExpedicion) {
        for (int i = 0; i < arrExpedicion.length; i++) {
            System.out.println(arrExpedicion[i].toString());
        }
    }
}