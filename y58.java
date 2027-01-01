package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y58 extends fz1 {
    public static final Handler e = new Handler(Looper.getMainLooper(), new ih0(1));
    public final mv8 d;

    public y58(mv8 mv8Var) {
        super(0);
        this.d = mv8Var;
    }

    @Override // defpackage.q7a
    public final void e(Object obj) {
        nu8 nu8Var = this.c;
        if (nu8Var == null || !nu8Var.e()) {
            return;
        }
        e.obtainMessage(1, this).sendToTarget();
    }

    @Override // defpackage.q7a
    public final void b(Drawable drawable) {
    }
}
