data Arbol a = Nodo (Arbol a) (Arbol a) | Hoja Int

p = Nodo (Nodo (Hoja 45) (Hoja 78)) (Nodo (Hoja 12) (Nodo (Hoja 23) (Hoja 13)))
k = Nodo (Nodo (Hoja 45) (Hoja 78)) (Nodo (Hoja 12) (Nodo (Nodo (Hoja 30) (Hoja 23)) (Hoja 13)))
cantidad :: Arbol a -> Int
cantidad (Hoja a) = 0
cantidad (Nodo a b) = 1 + cantidad a + cantidad b

altura :: Arbol a -> Int
altura (Hoja a ) = 1
altura (Nodo a b) = if((altura a) > (altura b))then (1+altura a) else (1 + altura b)