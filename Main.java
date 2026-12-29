import java.io.IOException;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
 
public class Main {
    public static void main(String[] args) throws IOException {
        SyntaxErrorListener listener = new SyntaxErrorListener();
 
        MiniLangLexer lexer = new MiniLangLexer(CharStreams.fromFileName(args[0]));
        lexer.removeErrorListeners();
        lexer.addErrorListener(listener);
 
        MiniLangParser parser = new MiniLangParser(new CommonTokenStream(lexer));
        parser.removeErrorListeners();
        parser.addErrorListener(listener);
 
        ParseTree tree = parser.program();
        if (!listener.errors().isEmpty()) {
            listener.errors().forEach(System.out::println);
            return;
        }
        System.out.println("Parse tree: " + tree.toStringTree(parser));
        try {
            new EvalVisitor().visit(tree);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
