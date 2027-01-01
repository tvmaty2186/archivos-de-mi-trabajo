package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class h1 extends i1 implements RandomAccess {
    public final /* synthetic */ int a = 0;
    public int b;
    public int c;
    public final List d;

    public h1(i1 i1Var, int i2, int i3) {
        this.d = i1Var;
        this.b = i2;
        e1 e1Var = i1.Companion;
        int size = i1Var.size();
        e1Var.getClass();
        e1.d(i2, i3, size);
        this.c = i3 - i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.a;
        List list = this.d;
        switch (i3) {
            case 0:
                e1 e1Var = i1.Companion;
                int i4 = this.c;
                e1Var.getClass();
                e1.b(i2, i4);
                return ((i1) list).get(this.b + i2);
            default:
                e1 e1Var2 = i1.Companion;
                int i5 = this.c;
                e1Var2.getClass();
                e1.b(i2, i5);
                return ((ArrayList) list).get(this.b + i2);
        }
    }

    @Override // defpackage.j0
    public final int getSize() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // defpackage.i1, java.util.List
    public List subList(int i2, int i3) {
        switch (this.a) {
            case 0:
                e1 e1Var = i1.Companion;
                int i4 = this.c;
                e1Var.getClass();
                e1.d(i2, i3, i4);
                i1 i1Var = (i1) this.d;
                int i5 = this.b;
                return new h1(i1Var, i2 + i5, i5 + i3);
            default:
                return super.subList(i2, i3);
        }
    }

    public h1(ArrayList arrayList) {
        this.d = arrayList;
    }
}
