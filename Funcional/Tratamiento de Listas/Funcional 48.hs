esta :: Eq a => a->[a]->Bool
esta a [] = False
esta a (c:q) = if a==c then True else esta a q

intersec :: Eq a =>[a]->[a]->[a]
intersec a [] = []
intersec [] l = []
intersec a l = if esta (head a) l then [head a] ++ intersec (tail a) l else intersec (tail a) l