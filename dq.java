package defpackage;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dq implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gq b;

    public /* synthetic */ dq(gq gqVar, int i2) {
        this.a = i2;
        this.b = gqVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        gq gqVar = this.b;
        switch (i2) {
            case 0:
                return new jr(gqVar.a, gqVar.b);
            default:
                if (gqVar.k && !gqVar.j) {
                    try {
                        px8 px8Var = Result.Companion;
                        gqVar.f2881h.execute(new bq(gqVar, 3));
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    break;
                }
                return Unit.a;
        }
    }
}
