package defpackage;

import com.newleaf.app.android.victor.player.bean.ButtonBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f15 {
    public final ButtonBean a;

    public f15(ButtonBean buttonBean) {
        this.a = buttonBean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f15) && this.a.equals(((f15) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BufferButton(button=" + this.a + ")";
    }
}
