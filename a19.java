package defpackage;

import com.airbnb.lottie.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a19 implements ne0, fp1 {
    public final b a;
    public final re0 b;
    public eh9 c;

    public a19(b bVar, ue0 ue0Var, z09 z09Var) {
        this.a = bVar;
        re0 re0VarC = z09Var.a.c();
        this.b = re0VarC;
        ue0Var.d(re0VarC);
        re0VarC.a(this);
    }

    public static int a(int i2, int i3) {
        int i4 = i2 / i3;
        if ((i2 ^ i3) < 0 && i4 * i3 != i2) {
            i4--;
        }
        return i2 - (i4 * i3);
    }

    @Override // defpackage.ne0
    public final void f() {
        this.a.invalidateSelf();
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
    }
}
