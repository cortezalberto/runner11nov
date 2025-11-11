cantidad ::[a]->Int
cantidad [] = 0
cantidad (c:q) = 1 + cantidad q