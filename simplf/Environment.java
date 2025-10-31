package simplf;

class Environment {
    AssocList env;

    Environment() { }

    Environment(Environment enclosing) {
        env = enclosing.env;
    }

    void define(Token varToken, String name, Object value) {
        // HACK: I have no clue why a Token and a String are
        // passed. I'm just going to ignore one.
        env = new AssocList(name, value, env);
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

