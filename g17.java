package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g17 implements r35 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ReactApplicationContext b;
    public final /* synthetic */ int c;

    public g17(String str, ReactApplicationContext reactApplicationContext, int i2) {
        this.a = str;
        this.b = reactApplicationContext;
        this.c = i2;
    }

    @Override // defpackage.r35
    public final fx8 intercept(n35 n35Var) {
        n35Var.getClass();
        fx8 fx8VarProceed = n35Var.proceed(n35Var.request());
        kx8 kx8Var = fx8VarProceed.g;
        if (kx8Var == null) {
            j2b.h("Required value was null.");
            return null;
        }
        o98 o98Var = new o98(kx8Var, new hv2(this.a, this.b, this.c));
        ex8 ex8VarY = fx8VarProceed.Y();
        ex8VarY.g = o98Var;
        return ex8VarY.c();
    }
}
