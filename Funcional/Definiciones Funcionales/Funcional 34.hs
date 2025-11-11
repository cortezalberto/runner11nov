valAbsoluto :: Int->Int
valAbsoluto 0 = 0
valAbsoluto x = if x > 0 then x else (-x)