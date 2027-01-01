package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l79 implements ni7 {
    public final int a;
    public final List b;

    public l79(int i2, ArrayList arrayList) {
        arrayList.getClass();
        this.a = i2;
        this.b = arrayList;
    }

    @Override // defpackage.ni7
    public final boolean isValid() {
        return this.b.contains(this);
    }
}
