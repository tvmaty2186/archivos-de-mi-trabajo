package defpackage;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ck9 {
    public final HashMap a;

    public ck9() {
        new SparseIntArray();
        this.a = new HashMap();
    }

    public final void a(int i2, bk9 bk9Var) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.a;
        HashSet hashSet = (HashSet) map.get(numValueOf);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(Integer.valueOf(i2), hashSet);
        }
        hashSet.add(new WeakReference(bk9Var));
    }
}
