package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oq9 implements Iterable, bl5 {
    public final mn9 a;
    public final int b;
    public final fk c;

    public oq9(mn9 mn9Var, int i2, gc4 gc4Var, fk fkVar) {
        this.a = mn9Var;
        this.b = i2;
        this.c = fkVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fc4(this.a, this.b, null, this.c);
    }
}
