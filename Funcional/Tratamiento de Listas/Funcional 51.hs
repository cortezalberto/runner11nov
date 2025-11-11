insertOrd :: Ord a => a->[a]->[a]
insertOrd x l
	| x > head l = [head l] ++ insertOrd x (tail l)
	| x <= head l = [x] ++ l