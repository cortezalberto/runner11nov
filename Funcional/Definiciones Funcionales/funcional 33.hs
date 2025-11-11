potencia :: Int->Int->Int
potencia b 1 = b
potencia b e = b * potencia b (e-1)