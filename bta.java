package defpackage;

import com.newleaf.app.android.victor.player.bean.UnlockPanelBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bta {
    public final UnlockPanelBean a;

    public bta(UnlockPanelBean unlockPanelBean) {
        unlockPanelBean.getClass();
        this.a = unlockPanelBean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bta) && Intrinsics.b(this.a, ((bta) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "UnlockButtonBean(unlockPanel=" + this.a + ")";
    }
}
