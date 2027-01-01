package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ym implements fn {
    public final ArrayList a;

    public ym() {
        this.a = new ArrayList();
    }

    public synchronized mw8 a(Class cls) {
        int size = this.a.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                return null;
            }
            nw8 nw8Var = (nw8) this.a.get(i2);
            if (nw8Var.a.isAssignableFrom(cls)) {
                return nw8Var.b;
            }
            i2++;
        }
    }

    @Override // defpackage.fn
    public re0 c() {
        ArrayList arrayList = this.a;
        return ((hm5) arrayList.get(0)).c() ? new bb4(arrayList, 1) : new bm7(arrayList);
    }

    @Override // defpackage.fn
    public List i() {
        return this.a;
    }

    @Override // defpackage.fn
    public boolean k() {
        ArrayList arrayList = this.a;
        return arrayList.size() == 1 && ((hm5) arrayList.get(0)).c();
    }

    public ym(ArrayList arrayList) {
        this.a = arrayList;
    }
}
