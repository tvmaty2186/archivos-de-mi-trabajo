package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class et3 extends ft3 {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et3(Iterable iterable, Iterable iterable2) {
        super(iterable);
        this.c = iterable2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                return ((Iterable) obj).iterator();
            default:
                cz czVar = new cz(this, ((Iterable[]) obj).length, 1);
                ch5 ch5Var = new ch5();
                ch5Var.b = bh5.d;
                ch5Var.c = czVar;
                return ch5Var;
        }
    }

    public et3(Iterable[] iterableArr) {
        this.c = iterableArr;
    }
}
