rotarIzq :: Int->[a]->[a]
rotarIzq 0 l = l
rotarIzq n (c:q) = rotarIzq (n-1) q ++ [c]