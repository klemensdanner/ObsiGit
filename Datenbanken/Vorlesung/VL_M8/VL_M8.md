> [!PDF|yellow] [[ObsiGit/Datenbanken/Vorlesung/VL_M8/M8 Transaktionsverwaltung und Mehrbenutzersynchronisation.pdf#page=30&selection=96,0,98,1&color=yellow|M8 Transaktionsverwaltung und Mehrbenutzersynchronisation, p.30]]
> > Schedule 2
> 
> Ausgang von Schedule 2 ist semantisch gleich mit Schedule 1 (was seriell ist, also richtig ist.) Schedule 2 ist also serialisierbar und gültig. Schedule 3 ist nicht serialisierbar und ungültig, weil der Effekt ungleich ist


Eine Verzahnung kann abstrahiert werden.
Man schreibt auf r_1(A) usw.
dann sortiert man topologisch.
wenn man dadurch auf eine Serialität kommt, ist die erste Verzahnung eben "serialisierbar"

Das kann man in einem "Konfliktgraph" einzeichnen
![[ObsiGit/Datenbanken/Vorlesung/VL_M8/M8 Transaktionsverwaltung und Mehrbenutzersynchronisation.pdf#page=40&rect=5,4,711,535&color=note|M8 Transaktionsverwaltung und Mehrbenutzersynchronisation, p.40]]
-- hier sieht man: Zyklus tritt auf --> nicht serialisierbar!


### Fehlersicherheit

s = r1(x) w1(x) r2(x) a1 w2(x) c2

--> hier hat Transaktion 2 einen wert gelesen (r2(x)), der dann in a1 zurückgesetzt wird -- dirty read


Rücksetzbarkeit:
- Eine Transaktion darf erst dann einen COMMIT durchführen, wenn alle Transaktionen von denen sie gelesen hat, beendet sind.

Vermeidung kaskadierender Abbrüche:
Eine Transaktion darf nur Daten lesen, die zuletzt bereits abgeschlossenen Transaktion geschrieben wurde (Dirty read wird verhindert)

Probleme mit Before-Images, Striktheit:
- nicht ganz verstanden



Prinzipiell gehts um einen Tradeoff zwischen Durchsatz und Fehlersicherheit


![[ObsiGit/Datenbanken/Vorlesung/VL_M8/M8 Transaktionsverwaltung und Mehrbenutzersynchronisation.pdf#page=48&rect=36,98,656,509&color=yellow|M8 Transaktionsverwaltung und Mehrbenutzersynchronisation, p.48]]












