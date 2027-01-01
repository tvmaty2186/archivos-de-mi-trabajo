package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n10 extends p10 {
    public final long c;
    public final ArrayList d;
    public final ArrayList e;

    public n10(int i2, long j) {
        super(i2, 0);
        this.c = j;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final n10 g(int i2) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            n10 n10Var = (n10) arrayList.get(i3);
            if (n10Var.b == i2) {
                return n10Var;
            }
        }
        return null;
    }

    public final o10 h(int i2) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            o10 o10Var = (o10) arrayList.get(i3);
            if (o10Var.b == i2) {
                return o10Var;
            }
        }
        return null;
    }

    @Override // defpackage.p10
    public final String toString() {
        return p10.b(this.b) + " leaves: " + Arrays.toString(this.d.toArray()) + " containers: " + Arrays.toString(this.e.toArray());
    }
}
