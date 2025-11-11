sacar :: Int->[a]->[a]
sacar 1 l = tail (l)
sacar n l = [head l] ++ sacar(n-1) (tail l)