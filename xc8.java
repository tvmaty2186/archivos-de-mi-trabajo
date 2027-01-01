package defpackage;

import com.newleaf.app.android.victor.database.PushConfigEntity;
import com.newleaf.app.android.victor.notification.PushItemBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xc8 {
    public final PushConfigEntity a;
    public final PushItemBean b;

    public xc8(PushConfigEntity pushConfigEntity, PushItemBean pushItemBean) {
        this.a = pushConfigEntity;
        this.b = pushItemBean;
    }

    public static xc8 a(xc8 xc8Var, PushItemBean pushItemBean) {
        PushConfigEntity pushConfigEntity = xc8Var.a;
        pushItemBean.getClass();
        return new xc8(pushConfigEntity, pushItemBean);
    }

    public final PushItemBean b() {
        return this.b;
    }

    public final PushConfigEntity c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc8)) {
            return false;
        }
        xc8 xc8Var = (xc8) obj;
        return this.a.equals(xc8Var.a) && this.b.equals(xc8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PushData(db=" + this.a + ", data=" + this.b + ")";
    }
}
