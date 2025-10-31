package simplf;
 
import java.util.List;

class SimplfFunction implements SimplfCallable {

    Token name;
    List<Token> params;
    List<Stmt> body;
    Environment closure;

    SimplfFunction(Stmt.Function declaration, Environment closure) {
	this.name = declaration.name;
	this.params = declaration.params;
	this.body = declaration.body;
	this.closure = closure;
    }

    SimplfFunction(List<Token> params, Expr body, Environment closure) {
	this.params = params;
	int line = (! params.isEmpty()) ? params.get(0).line : -1;
	int col = (! params.isEmpty()) ? params.get(0).col : -1;
	this.name = new Token(TokenType.IDENTIFIER, "lambda", null, line, col);
	this.body = List.of(new Stmt.Expression(body));
	this.closure = closure;
    }

    public void setClosure(Environment environment) {
	environment = this.closure;
    }

    @Override
    public Object call(Interpreter interpreter, List<Object> args) {
	if (this.params.size() != args.size()) {
	    throw new RuntimeError(this.name,
				   "function "
				   + this.name.lexeme
				   + " passed invalid number of arguments");
	}
	Environment environment = new Environment(closure);
	for (int i = 0; i < args.size(); ++i) {
	    environment.define(this.params.get(i),
			       args.get(i));
	}
	return interpreter.interpret_with_env(this.body, environment);
    }

    @Override
    public String toString() {
        return "<fn >";
    }
}
