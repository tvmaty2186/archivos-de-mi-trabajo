package defpackage;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class il9 implements f79 {
    public PointF a;
    public f79 b;
    public boolean c;

    @Override // defpackage.f79
    public final boolean D(View view) {
        f79 f79Var = this.b;
        return f79Var != null ? f79Var.D(view) : ko9.b(view, this.a);
    }

    @Override // defpackage.f79
    public final boolean p(View view) {
        f79 f79Var = this.b;
        return f79Var != null ? f79Var.p(view) : ko9.a(view, this.a, this.c);
    }
}
