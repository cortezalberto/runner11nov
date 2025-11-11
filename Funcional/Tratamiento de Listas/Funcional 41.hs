-- La cabecera es
q1 :: [a]->[[a]]
-- La funcion toma una lista que se pasa como argumento y hace variala, genera las cobinaciones entre los elementos.
--por ejemplo q1 [1,2,3] -> [[1,2,3],[1,2],[1,3],[1],[2,3],[2],[3],[]]
q1[] = [[]]
q1(x:xs) = [x:ys | ys<-sub] ++ sub
	where sub = q1 xs