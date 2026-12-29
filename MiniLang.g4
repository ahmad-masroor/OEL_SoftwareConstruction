grammar MiniLang;
 
// ---------- Parser rules (start with lowercase) ----------
program : statement+ EOF ;
 
statement
    : ID '=' expr ';'            # assign
    | 'print' expr ';'           # printStmt
    ;
 
// Alternatives listed first bind tighter (operator precedence)
expr
    : <assoc=right> expr '^' expr    # power
    | expr op=('*' | '/') expr       # mulDiv
    | expr op=('+' | '-') expr       # addSub
    | INT                            # number
    | ID                             # variable
    | '(' expr ')'                   # parens
    ;
 
// ---------- Lexer rules (start with uppercase) ----------
ID      : [a-zA-Z_] [a-zA-Z_0-9]* ;
INT     : [0-9]+ ;
COMMENT : '//' ~[\r\n]* -> skip ;
WS      : [ \t\r\n]+ -> skip ;
