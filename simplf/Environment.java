package simplf;

class Environment {
    AssocList env;

    Environment() { }

    Environment(Environment enclosing) {
        env = enclosing.env;
    }

    void define(Token name, Object value) {
        env = new AssocList(name.lexeme, value, env);
    }

    void assign(Token name, Object value) {
        if (name.type != TokenType.IDENTIFIER) {
            throw new UnsupportedOperationException("attempting to assign to non-identifier");
        }

        for (AssocList curr = env; curr != null ; curr = curr.next) {
            if (curr.name.equals(name.lexeme)) {
                curr.value = value;
                return;
            }
        }
        throw new UnsupportedOperationException("attempting to assign to undefined variable \"" + name.lexeme + "\"");
    }

    Object get(Token name) {
        if (name.type != TokenType.IDENTIFIER) {
            throw new UnsupportedOperationException("attempting to fetch value of non-identifier");
        }

        for (AssocList curr = env; curr != null ; curr = curr.next) {
            if (curr.name.equals(name.lexeme)) {
                return curr.value;
            }
        }
        throw new UnsupportedOperationException("variable \"" + name.lexeme + "\" is not defined");
    }

    void dump() {
        if (env != null) {
            env.print();
        } else {
            System.out.print("<null>");
        }
        System.out.println("");
    }
}

