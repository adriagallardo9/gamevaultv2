# GameVault · PR2 · El DAO de ressenyes

Nom i cognoms: Adrià Gallardo

## Com s'executa

1. Tingues MariaDB en marxa amb la base de dades `gamevault_proves`.
   Si l'has tocat, torna a executar `sql/01_gamevault_proves.sql` i
   `sql/03_procediments_gamevault.sql` (amb DBeaver o amb la consola).
2. Obre el projecte amb IntelliJ (és un projecte Maven).
3. Executa `cat.pratfp.gamevault.ressenyes.ProvaRessenyes`.

## FORAT 10 · Preguntes (respon amb 2-4 línies cadascuna)

**1. Connectors (CA 2.1).** Digues un avantatge i un inconvenient de
fer servir un connector JDBC com el de MariaDB.

> Resposta: L'avantatge és que amb JDBC treballo sempre igual
> (Connection, PreparedStatement...) i, si canviés de base de dades,
> només hauria de tocar el driver i la URL. L'inconvenient és que depenc
> d'una llibreria externa i d'algun SQL que només entén MariaDB.

**2. Encastat o independent (CA 2.2).** MariaDB és un gestor
independent i SQLite és encastat. Quina diferència hi ha? Per a què
faries servir cadascun a GameVault?

> Resposta: MariaDB és un servidor a part on s'hi connecten molts
> usuaris alhora; SQLite va dins del programa i ho guarda tot en un
> fitxer. Per a GameVault faria servir MariaDB per a les dades de tothom
> (jocs, compres, ressenyes) i SQLite per guardar coses locals d'un usuari.

**3. L'estructura de la taula (CA 2.5).** Mira el `CREATE TABLE
ressenya` de `sql/01_gamevault_proves.sql`. Quina restricció impedeix
que un jugador escrigui dues ressenyes del mateix joc? I quina fa
fallar la ressenya «dolenta» de l'apartat C?

> Resposta: La que no deixa repetir ressenya és `uq_ressenya`, el
> UNIQUE de (joc_id, jugador_id). La «dolenta» falla per la clau forana
> `fk_res_jugador`, perquè el jugador 99 no existeix; com que va dins la
> transacció, es fa rollback i tampoc es desa la «bona».

## Declaració d'ús d'IA

Si has fet servir alguna eina d'IA, digues quina i per a què.

> Resposta: He fet servir Claude (Anthropic) per omplir els forats del
> codi i redactar les respostes d'aquest README. Després ho he revisat i
> he provat el programa amb ProvaRessenyes.
