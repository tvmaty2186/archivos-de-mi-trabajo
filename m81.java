package defpackage;

import com.newleaf.app.android.victor.lottery.a;
import com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires;
import io.ktor.client.plugins.HttpTimeoutKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m81 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yt9 b;

    public /* synthetic */ m81(yt9 yt9Var, int i2) {
        this.a = i2;
        this.b = yt9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        yt9 yt9Var = this.b;
        Throwable th = (Throwable) obj;
        switch (i2) {
            case 0:
                return CleanUpWhenOpportunityExpires.invoke$lambda$2(yt9Var, th);
            case 1:
                cz5 cz5Var = HttpTimeoutKt.a;
                yt9Var.h(null);
                return Unit.a;
            case 2:
                if (a.j == yt9Var) {
                    a.j = null;
                }
                return Unit.a;
            default:
                if (a.j == yt9Var) {
                    a.j = null;
                }
                return Unit.a;
        }
    }
}
