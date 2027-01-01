package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gm9 implements ln1 {
    public final /* synthetic */ hm9 a;

    public gm9(hm9 hm9Var) {
        this.a = hm9Var;
    }

    @Override // defpackage.ln1
    public final void a(boolean z) {
        ArrayList arrayList;
        hya.k();
        synchronized (this.a) {
            arrayList = new ArrayList((HashSet) this.a.d);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ln1) obj).a(z);
        }
    }
}
