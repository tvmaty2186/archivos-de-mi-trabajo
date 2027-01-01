package defpackage;

import android.animation.TypeEvaluator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class p71 implements TypeEvaluator {
    public static final p71 b = new p71();
    public final s71 a = new s71();

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        s71 s71Var = (s71) obj;
        s71 s71Var2 = (s71) obj2;
        float fH = sa2.H(s71Var.a, s71Var2.a, f);
        float fH2 = sa2.H(s71Var.b, s71Var2.b, f);
        float fH3 = sa2.H(s71Var.c, s71Var2.c, f);
        s71 s71Var3 = this.a;
        s71Var3.a = fH;
        s71Var3.b = fH2;
        s71Var3.c = fH3;
        return s71Var3;
    }
}
