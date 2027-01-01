package androidx.recyclerview.widget;

import defpackage.gb6;
import defpackage.lp8;
import defpackage.mp8;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public lp8 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(c0 c0Var) {
        int i2 = c0Var.mFlags;
        if (!c0Var.isInvalid() && (i2 & 4) == 0) {
            c0Var.getOldPosition();
            c0Var.getAbsoluteAdapterPosition();
        }
    }

    public abstract boolean a(c0 c0Var, c0 c0Var2, mp8 mp8Var, mp8 mp8Var2);

    public final void c(c0 c0Var) {
        lp8 lp8Var = this.a;
        if (lp8Var != null) {
            RecyclerView recyclerView = (RecyclerView) ((gb6) lp8Var).a;
            c0Var.setIsRecyclable(true);
            if (c0Var.mShadowedHolder != null && c0Var.mShadowingHolder == null) {
                c0Var.mShadowedHolder = null;
            }
            c0Var.mShadowingHolder = null;
            if (c0Var.shouldBeKeptAsChild() || recyclerView.removeAnimatingView(c0Var.itemView) || !c0Var.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(c0Var.itemView, false);
        }
    }

    public abstract void d(c0 c0Var);

    public abstract void e();

    public abstract boolean f();
}
