data Mov = N Int | S Int | E Int | O Int
data Paseo a = Pasos Mov (Paseo a) | Descansa a

p = Pasos (N 20) (Pasos (O 30) (Pasos (S 10) (Pasos (E 40) (Descansa 0))))

evaluar :: Mov ->Int
evaluar (N a) = a
evaluar (S a) = a
evaluar (E a) = a
evaluar (O a) = a

mostrar :: Paseo a->[Int]
mostrar (Descansa a) = [0]
mostrar (Pasos a b) = (evaluar a):(mostrar b)