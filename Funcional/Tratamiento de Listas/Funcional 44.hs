ultimo ::Eq a => [a]->a
ultimo u
	| tail (u) == [] = head (u)
	| otherwise = ultimo (tail (u))