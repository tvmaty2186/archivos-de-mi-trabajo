package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q2b extends q14 {
    public final Fragment h(int i2) {
        w wVar;
        if (i2 < 0) {
            return null;
        }
        try {
            if (i2 >= getItemCount()) {
                return null;
            }
            long itemId = getItemId(i2);
            Fragment fragment = (Fragment) this.k.b(itemId);
            if (fragment != null || (wVar = this.j) == null) {
                return fragment;
            }
            return wVar.D("f" + itemId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
