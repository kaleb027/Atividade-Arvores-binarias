public class ArbA {
    private No raiz;

    public void insr(int valr) {
        raiz = insR(raiz, valr);
    }

    private No insR(No no, int valr) {
        if (no == null) return new No(valr);
        if (valr < no.valr) no.esq = insR(no.esq, valr);
        else if (valr > no.valr) no.dir = insR(no.dir, valr);
        else return no;

        no.altu = 1 + Math.max(alt(no.esq), alt(no.dir));
        int bal = baln(no);

        if (bal > 1 && valr < no.esq.valr) return rotD(no);
        if (bal < -1 && valr > no.dir.valr) return rotE(no);
        if (bal > 1 && valr > no.esq.valr) {
            no.esq = rotE(no.esq);
            return rotD(no);
        }
        if (bal < -1 && valr < no.dir.valr) {
            no.dir = rotD(no.dir);
            return rotE(no);
        }
        return no;
    }

    private int alt(No no) {
        return (no == null) ? 0 : no.altu;
    }

    private int baln(No no) {
        if (no == null) return 0;
        return alt(no.esq) - alt(no.dir);
    }

    private No rotD(No y) {
        No x = y.esq;
        No t = x.dir;
        x.dir = y;
        y.esq = t;
        y.altu = 1 + Math.max(alt(y.esq), alt(y.dir));
        x.altu = 1 + Math.max(alt(x.esq), alt(x.dir));
        return x;
    }

    private No rotE(No x) {
        No y = x.dir;
        No t = y.esq;
        y.esq = x;
        x.dir = t;
        x.altu = 1 + Math.max(alt(x.esq), alt(x.dir));
        y.altu = 1 + Math.max(alt(y.esq), alt(y.dir));
        return y;
    }

    public void emOr() {
        System.out.print("Em ordem: ");
        emO(raiz);
    }

    private void emO(No no) {
        if (no != null) {
            emO(no.esq);
            System.out.print(no.valr + " ");
            emO(no.dir);
        }
    }

    public int altu() {
        return alt(raiz);
    }
}