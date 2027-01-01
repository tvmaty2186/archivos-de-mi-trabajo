package defpackage;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ks implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ os b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ ks(os osVar, Function1 function1, int i2) {
        this.a = i2;
        this.b = osVar;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                os osVar = this.b;
                Function1 function1 = this.c;
                osVar.e.addIfAbsent(function1);
                try {
                    px8 px8Var = Result.Companion;
                    function1.invoke(osVar.b);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
                break;
            default:
                os osVar2 = this.b;
                osVar2.e.remove(this.c);
                break;
        }
        return Unit.a;
    }
}
