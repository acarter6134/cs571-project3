package simplf;

public class AssocList {
    final String name;
    Object value;
    final AssocList next;

    AssocList(String nameIn, Object valueIn, AssocList nextIn) {
        name = nameIn;
        value = valueIn;
        next = nextIn;
    }

    void print() {
        System.out.print("(" + name + "=" + value.toString() + " ");
        if (this.next == null) {
            System.out.print("(<null>)");
        } else {
            this.next.print();
        }
        System.out.print(")");
    }

}

