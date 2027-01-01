package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class y1 extends m76 {
    public final /* synthetic */ int c;
    public final /* synthetic */ xq6 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1(xq6 xq6Var, int i2) {
        super(2);
        this.c = i2;
        this.d = xq6Var;
    }

    @Override // defpackage.m76
    public xq6 c() {
        int i2 = this.c;
        xq6 xq6Var = this.d;
        switch (i2) {
            case 0:
                return (z1) xq6Var;
            default:
                return (c3) xq6Var;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.c;
        xq6 xq6Var = this.d;
        switch (i2) {
            case 0:
                return ((z1) xq6Var).entryIterator();
            default:
                return ((c3) xq6Var).d.descendingEntryIterator();
        }
    }

    @Override // defpackage.m76, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.c;
        xq6 xq6Var = this.d;
        switch (i2) {
            case 0:
                return ((z1) xq6Var).distinctElements();
            default:
                return ((c3) xq6Var).d.entrySet().size();
        }
    }
}
