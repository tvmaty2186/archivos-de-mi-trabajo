package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nn9 implements Iterable, bl5 {
    public final mn9 a;
    public final int b;
    public final int c;

    public nn9(mn9 mn9Var, int i2, int i3) {
        this.a = mn9Var;
        this.b = i2;
        this.c = i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i2;
        ArrayList arrayList;
        int iR;
        mn9 mn9Var = this.a;
        ek ekVar = null;
        if (mn9Var.g != this.c) {
            cp.m();
            return null;
        }
        HashMap map = mn9Var.f3658i;
        int i3 = this.b;
        if (map != null) {
            if (mn9Var.f) {
                iw6.o("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i3 >= 0 && i3 < (i2 = mn9Var.b) && (iR = qhc.R((arrayList = mn9Var.f3657h), i3, i2)) >= 0) {
                ekVar = (ek) arrayList.get(iR);
            }
            if (ekVar != null) {
            }
        }
        return new fc4(mn9Var, i3 + 1, mn9Var.a[(i3 * 5) + 3] + i3);
    }
}
