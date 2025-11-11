eliminar ::Eq a=> a->[a]->[a]
eliminar a [] = []
eliminar a (c:q) = if a/=c then [c] ++ eliminar a q else eliminar a q