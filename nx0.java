package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nx0 implements xe2 {
    public qt0 a;
    public g03 b;

    public final g03 a(Function1 function1) {
        function1.getClass();
        g03 g03Var = new g03();
        g03Var.a = function1;
        this.b = g03Var;
        return g03Var;
    }

    @Override // defpackage.xe2
    public final float getDensity() {
        return this.a.getDensity().getDensity();
    }

    @Override // defpackage.xe2
    public final float getFontScale() {
        return this.a.getDensity().getFontScale();
    }
}
