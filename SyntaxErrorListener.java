import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
 
/** Collects syntax errors in a readable form instead of printing the default ones. */
public class SyntaxErrorListener extends BaseErrorListener {
    private final List<String> errors = new ArrayList<>();
 
    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
            int line, int column, String msg, RecognitionException e) {
        errors.add("Syntax error at line " + line + ", column " + column + ": " + msg);
    }
 
    public List<String> errors() {
        return errors;
    }
}
