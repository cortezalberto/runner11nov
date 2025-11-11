concatenar([],L,L).
concatenar([Ca|Co],L,[Ca|Co1]):-concatenar(Co,L,Co1).
cantidad([],0).
cantidad([_|Co],N):-cantidad(Co,S), N is S+1.
parejasX(X1,[X2|Y2],L):-Y2==[],L=[[X1,X2]].
parejasX(X1,[X2|Y2],L):-parejasX(X1,Y2,L2),concatenar(L2,[[X1,X2]],L).
parejasY([],_,[]).
parejasY([X1|Y1],[X2|Y2],L1):-
parejasX(X1,[X2|Y2],L2),parejasY(Y1,[X2|Y2],L3),concatenar(L2,L3,L1).
parejas(X,Y,L):-cantidad(X,M),cantidad(Y,N),N==M,parejasY(X,Y,L).