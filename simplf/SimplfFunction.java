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
	this.name = new Token(TokenType.IDENTIFIER, "lambda", null, -1, -1);
	this.params = params;
	this.body = List.of(new Stmt.Expression(body));
	this.closure = closure;
    }

    public void setClosure(Environment environment) {
	environment = this.closure;
    }

    @Override
    public Object call(Interpreter interpreter, List<Object> args) {
	if (this.params.size() != args.size()) {
	    throw new UnsupportedOperationException("function "
						    + this.name.lexeme
						    + "() passed "
						    + String.valueOf(args.size())
						    + " arguments instead of "
						    + String.valueOf(this.params.size()));
	}
	Environment environment = new Environment(closure);
	for (int i = 0; i < args.size(); ++i) {
	    environment.define(this.params.get(i),
			       this.params.get(i).lexeme,
			       args.get(i));
	}
	return interpreter.interpret_with_env(this.body, environment);
    }

    @Override
    public String toString() {
        return "<fn >";
    }
}
