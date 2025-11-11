insertarEn :: Int->a->[a]->[a]
insertarEn 1 a l = [a] ++ l
insertarEn n a l = [head l] ++ insertarEn (n-1) a (tail l)