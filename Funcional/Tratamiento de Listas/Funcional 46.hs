sacar ::Int->[a]->[a]
sacar n l
	| n==1 = tail (l)
	| otherwise = [head l] ++ sacar(n-1) (tail l)