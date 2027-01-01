package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ta3 {
    public final Rect a;
    public final Rect b;
    public final View c;

    public ta3(View view, Rect rect, Rect rect2) {
        this.a = rect;
        this.b = rect2;
        this.c = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ta3)) {
            return false;
        }
        ta3 ta3Var = (ta3) obj;
        return this.a.equals(ta3Var.a) && this.b.equals(ta3Var.b) && this.c.equals(ta3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DelegateTarget(bounds=" + this.a + ", slopBounds=" + this.b + ", delegateView=" + this.c + ")";
    }
}
