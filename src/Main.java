import conjuntos.Conjuntos;

void main() {
    int total = 0;

    Conjuntos<Integer> A = new Conjuntos<>(7);  // Español
    Conjuntos<Integer> B = new Conjuntos<>(7);  // Alemán
    Conjuntos<Integer> C = new Conjuntos<>(7);  // Francés

    A.agregar(13); // solo español
    A.agregar(5);  // español ∩ alemán
    A.agregar(3);  // los tres
    A.agregar(7);  // español ∩ francés

    B.agregar(20); // solo alemán
    B.agregar(5);  // español ∩ alemán
    B.agregar(3);  // los tres
    B.agregar(2);  // alemán ∩ francés

    C.agregar(30); // solo francés
    C.agregar(7);  // español ∩ francés
    C.agregar(3);  // los tres
    C.agregar(2);  // alemán ∩ francés

    // a) Alumnos SIN idioma = 100 - |A ∪ B ∪ C|
    Conjuntos<Integer> unionTotal = A.union(B).union(C);
    System.out.println("Union total: " + unionTotal);
    IO.println(unionTotal);



    for (int i = 0; i < unionTotal.getnElem(); i++) {
        total += (Integer) unionTotal.next();
    }

    IO.println("Estudiantes que nontoman ningun idioma " + (100-total) );

    // b) Solo francés = C - (A ∪ B)
    Conjuntos<Integer> soloFrances = C.diferencia(A.union(B));
    System.out.println("Solo frances: " + soloFrances);
    System.out.println("b) Solo frances: " + soloFrances.getnElem());

    System.out.println("A: " + A);
    System.out.println("B: " + B);
    
}