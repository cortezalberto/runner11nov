predecesor([],[]).
predecesor([C|Q],L):- evaluarLista([C|Q],L2), append([C],L2,L).

evaluarLista([_],[]).
evaluarLista([C|[H|Q]],L):- H>=C, evaluarLista([H|Q],L2),!, append([H],L2,L).
evaluarLista([_|[H|Q]],L):- evaluarLista([H|Q],L).