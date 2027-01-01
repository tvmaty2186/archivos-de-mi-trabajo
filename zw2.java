package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zw2 implements sr8 {
    public final Function1 a;
    public ax2 b;

    public zw2(Function1 function1) {
        this.a = function1;
    }

    @Override // defpackage.sr8
    public final void a() {
        this.b = (ax2) this.a.invoke(hya.f);
    }

    @Override // defpackage.sr8
    public final void d() {
        ax2 ax2Var = this.b;
        if (ax2Var != null) {
            ax2Var.dispose();
        }
        this.b = null;
    }

    @Override // defpackage.sr8
    public final void c() {
    }
}
