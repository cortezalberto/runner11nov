sumatoria :: Int->Int
sumatoria 0 = 0
sumatoria x = if x < 0 then error "negativo" else x+ sumatoria(x-1)