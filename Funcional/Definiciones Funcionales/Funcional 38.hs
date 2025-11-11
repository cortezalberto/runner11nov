modulo::Int->Int->Int
modulo x y
	|x==y = 0
	|x<=y = x
	|x>y = modulo(x-y) y


mcd :: Int->Int->Int
mcd a b
	| b==0 = a
	| otherwise = mcd b (modulo a b)