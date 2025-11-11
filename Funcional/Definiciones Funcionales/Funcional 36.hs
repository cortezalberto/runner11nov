divisor :: Int->Int->Bool
divisor 0 b = False
divisor 1 b = True
divisor a 0 = True
divisor a b = if b>=a then divisor a (b-a) else False