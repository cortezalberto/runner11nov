ultimo([],[]).
ultimo([C],C).
ultimo([_|Q],M):- ultimo(Q,M),!.