package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pf0 extends rf0 {
    public final HallBookBean a;

    public pf0(HallBookBean hallBookBean) {
        this.a = hallBookBean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pf0) && this.a.equals(((pf0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NewBookItemData(bookBean=" + this.a + ")";
    }
}
