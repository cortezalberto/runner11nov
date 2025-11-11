ultimo :: Eq a => [a]->a
ultimo [c] = c
ultimo (_:q) = ultimo q