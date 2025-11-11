suma :: Num a => [a]->a
suma [] = 0
suma (c:q) = c + suma q