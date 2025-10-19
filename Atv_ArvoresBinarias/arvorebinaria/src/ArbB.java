public class ArbB {
    private No raiz;

    public void insr(int valr) {
        raiz = insR(raiz, valr);
    }

    private No insR(No atu, int valr) {
        if (atu == null) return new No(valr);
        if (valr < atu.valr) atu.esq = insR(atu.esq, valr);
        else if (valr > atu.valr) atu.dir = insR(atu.dir, valr);
        return atu;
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
        return altR(raiz);
    }

    private int altR(No no) {
        if (no == null) return 0;
        return 1 + Math.max(altR(no.esq), altR(no.dir));
    }
}