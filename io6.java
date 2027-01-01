package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class io6 extends p10 {
    public final long c;
    public final ArrayList d;
    public final ArrayList e;

    public io6(int i2, long j) {
        super(i2, 3);
        this.c = j;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public final io6 g(int i2) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            io6 io6Var = (io6) arrayList.get(i3);
            if (io6Var.b == i2) {
                return io6Var;
            }
        }
        return null;
    }

    public final jo6 h(int i2) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            jo6 jo6Var = (jo6) arrayList.get(i3);
            if (jo6Var.b == i2) {
                return jo6Var;
            }
        }
        return null;
    }

    @Override // defpackage.p10
    public final String toString() {
        return p10.d(this.b) + " leaves: " + Arrays.toString(this.d.toArray()) + " containers: " + Arrays.toString(this.e.toArray());
    }
}
