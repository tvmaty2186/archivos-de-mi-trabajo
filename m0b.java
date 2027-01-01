package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m0b extends i0 {
    public static dc4 k(cza czaVar) {
        if (czaVar instanceof dc4) {
            return (dc4) czaVar;
        }
        j2b.h("Cannot only insert VNode into Group");
        return null;
    }

    @Override // defpackage.i0
    public final void d(int i2, Object obj) {
        ((cza) obj).getClass();
    }

    @Override // defpackage.i0
    public final void e(int i2, Object obj) {
        cza czaVar = (cza) obj;
        czaVar.getClass();
        dc4 dc4VarK = k((cza) this.c);
        ArrayList arrayList = dc4VarK.c;
        if (i2 < arrayList.size()) {
            arrayList.set(i2, czaVar);
        } else {
            arrayList.add(czaVar);
        }
        czaVar.d(dc4VarK.f2610h);
        dc4VarK.c();
    }

    @Override // defpackage.i0
    public final void f(int i2, int i3, int i4) {
        dc4 dc4VarK = k((cza) this.c);
        ArrayList arrayList = dc4VarK.c;
        int i5 = 0;
        if (i2 > i3) {
            while (i5 < i4) {
                cza czaVar = (cza) arrayList.get(i2);
                arrayList.remove(i2);
                arrayList.add(i3, czaVar);
                i3++;
                i5++;
            }
        } else {
            while (i5 < i4) {
                cza czaVar2 = (cza) arrayList.get(i2);
                arrayList.remove(i2);
                arrayList.add(i3 - 1, czaVar2);
                i5++;
            }
        }
        dc4VarK.c();
    }

    @Override // defpackage.i0
    public final void g() {
        dc4 dc4VarK = k((cza) this.b);
        dc4VarK.e(0, dc4VarK.c.size());
    }

    @Override // defpackage.i0
    public final void i(int i2, int i3) {
        k((cza) this.c).e(i2, i3);
    }
}
