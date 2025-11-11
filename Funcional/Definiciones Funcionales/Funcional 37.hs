divisor :: Int->Int->Bool
divisor x y
	| x==0 = False
	| x==1 = True
	| y==0 = True
	| x>y = False
	| x<=y = divisor x (y-x)