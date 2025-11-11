inversa :: [a]->[a]
inversa [] = []
inversa (c:q) =inversa q ++ [c]