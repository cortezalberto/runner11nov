parejas :: Num a=>[a]->[a]->[(a,a)]
parejas [] [] = []
parejas (c1:q1) (c2:q2) = (c1,c2):parejas q1 q2