ruta(sanjuan,cordoba,480).
ruta(cordoba,sanluis,350).
ruta(sanluis,bsas,710).
ruta(cordoba,santafe,280).
ruta(cordoba,misiones,950).
ruta(cordoba,bsas,540).
ruta(misiones,santafe,570).
ruta(mendoza,sanjuan,160).
ruta(mendoza,sanluis,280).
camino(X,Y):-ruta(X,Y,_).
camino(X,Y):-ruta(X,Z,_),camino(Z,Y).
distancia(X,Y,D):-ruta(X,Y,D).
distancia(X,Y,D):-ruta(X,Z,D1),distancia(Z,Y,D2),D is D1+D2.
mostrarCiudad(X,Y):-ruta(X,Y,_).
mostrarCiudad(X,Y):-ruta(X,Z,_),mostrarCiudad(Z,Y),write(Z),write('').