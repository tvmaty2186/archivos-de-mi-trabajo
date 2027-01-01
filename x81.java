package defpackage;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class x81 extends r3 {
    public final f4 d;

    public x81(Context context, int i2) {
        this.d = new f4(16, context.getString(i2));
    }

    @Override // defpackage.r3
    public void e(View view, l4 l4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, l4Var.a);
        l4Var.b(this.d);
    }
}
