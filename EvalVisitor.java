import java.util.HashMap;
import java.util.Map;
 
/** Walks the parse tree and evaluates it (the semantic analysis phase). */
public class EvalVisitor extends MiniLangBaseVisitor<Integer> {
    private final Map<String, Integer> symbols = new HashMap<>();
 
    @Override public Integer visitAssign(MiniLangParser.AssignContext ctx) {
        int value = visit(ctx.expr());
        symbols.put(ctx.ID().getText(), value);
        return value;
    }
 
    @Override public Integer visitPrintStmt(MiniLangParser.PrintStmtContext ctx) {
        int value = visit(ctx.expr());
        System.out.println(value);
        return value;
    }
 
    @Override public Integer visitPower(MiniLangParser.PowerContext ctx) {
        return (int) Math.pow(visit(ctx.expr(0)), visit(ctx.expr(1)));
    }
 
    @Override public Integer visitMulDiv(MiniLangParser.MulDivContext ctx) {
        int left = visit(ctx.expr(0));
        int right = visit(ctx.expr(1));
        if (ctx.op.getText().equals("*")) return left * right;
        if (right == 0) throw error(ctx.op.getLine(), "division by zero");
        return left / right;
    }
 
    @Override public Integer visitAddSub(MiniLangParser.AddSubContext ctx) {
        int left = visit(ctx.expr(0));
        int right = visit(ctx.expr(1));
        return ctx.op.getText().equals("+") ? left + right : left - right;
    }
 
    @Override public Integer visitNumber(MiniLangParser.NumberContext ctx) {
        return Integer.parseInt(ctx.INT().getText());
    }
 
    @Override public Integer visitVariable(MiniLangParser.VariableContext ctx) {
        String name = ctx.ID().getText();
        Integer value = symbols.get(name);
        if (value == null) {
            throw error(ctx.getStart().getLine(), "undefined variable '" + name + "'");
        }
        return value;
    }
 
    @Override public Integer visitParens(MiniLangParser.ParensContext ctx) {
        return visit(ctx.expr());
    }
 
    private static RuntimeException error(int line, String message) {
        return new RuntimeException("Semantic error at line " + line + ": " + message);
    }
}
