package defpackage;

import com.newleaf.app.android.victor.splash.SplashScreenManage$SplashAdAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gs9 implements jc7 {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ wdb d;

    public gs9(Ref$IntRef ref$IntRef, Function1 function1, String str, wdb wdbVar) {
        this.a = ref$IntRef;
        this.b = function1;
        this.c = str;
        this.d = wdbVar;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        bt1 bt1Var;
        ((Number) obj).intValue();
        Ref$IntRef ref$IntRef = this.a;
        int i2 = ref$IntRef.element;
        if (i2 <= 0) {
            this.b.invoke(SplashScreenManage$SplashAdAction.COMPLETE);
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            bt1Var.d(this);
        } else {
            this.d.r.setText(this.c + " | " + i2 + "s");
        }
        ref$IntRef.element--;
    }
}
