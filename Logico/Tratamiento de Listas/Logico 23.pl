eliminar([],_,[]).
eliminar([E|Q],E,K):-!,eliminar(Q,E,K).
eliminar([C|Q],E,L):-eliminar(Q,E,K), append([C],K,L).