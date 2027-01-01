package com.moloco.sdk.internal.ilrd.provider;

import android.content.Context;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.moloco.sdk.internal.ilrd.k;
import com.moloco.sdk.internal.ilrd.n;
import com.moloco.sdk.internal.ilrd.o;
import com.moloco.sdk.internal.ilrd.p;
import defpackage.abc;
import defpackage.cv9;
import defpackage.e94;
import defpackage.en8;
import defpackage.gn8;
import defpackage.px8;
import defpackage.rj9;
import defpackage.uq1;
import defpackage.y02;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements k {
    public final Context a;
    public final uq1 b;
    public final Lazy d;
    public final Lazy e;
    public final com.moloco.sdk.internal.ilrd.model.a c = com.moloco.sdk.internal.ilrd.model.a.MAX;
    public final f0 f = abc.d(p.a);
    public final b0 g = e94.d(0, 0, null, 7);

    public c(Context context, uq1 uq1Var) {
        this.a = context;
        this.b = uq1Var;
        final int i2 = 0;
        this.d = kotlin.a.b(new Function0(this) { // from class: com.moloco.sdk.internal.ilrd.provider.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        return new gn8(cVar.f);
                    default:
                        return new en8(cVar.g);
                }
            }
        });
        final int i3 = 1;
        this.e = kotlin.a.b(new Function0(this) { // from class: com.moloco.sdk.internal.ilrd.provider.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        return new gn8(cVar.f);
                    default:
                        return new en8(cVar.g);
                }
            }
        });
    }

    @Override // com.moloco.sdk.internal.ilrd.k
    public final com.moloco.sdk.internal.ilrd.model.a a() {
        return this.c;
    }

    @Override // com.moloco.sdk.internal.ilrd.k
    public final synchronized Object b() {
        Object objD;
        try {
            objD = d();
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objD);
            if (thM809exceptionOrNullimpl != null) {
                f0 f0Var = this.f;
                n nVar = new n(thM809exceptionOrNullimpl.toString());
                f0Var.getClass();
                f0Var.k(null, nVar);
            }
            if (Result.m813isSuccessimpl(objD)) {
                f0 f0Var2 = this.f;
                o oVar = o.a;
                f0Var2.getClass();
                f0Var2.k(null, oVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objD;
    }

    @Override // com.moloco.sdk.internal.ilrd.k
    public final rj9 c() {
        return (rj9) this.e.getValue();
    }

    public final Object d() {
        Object objH;
        AppLovinCommunicator appLovinCommunicator;
        try {
            px8 px8Var = Result.Companion;
            int i2 = AppLovinCommunicatorMessage.b;
            try {
                appLovinCommunicator = AppLovinCommunicator.getInstance();
            } catch (Throwable unused) {
                appLovinCommunicator = AppLovinCommunicator.getInstance(this.a);
            }
            objH = Result.m806constructorimpl(appLovinCommunicator);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            return y02.h(thM809exceptionOrNullimpl);
        }
        ((AppLovinCommunicator) objH).subscribe(new b(this), "max_revenue_events");
        return Result.m806constructorimpl(Unit.a);
    }

    @Override // com.moloco.sdk.internal.ilrd.k
    public final cv9 getState() {
        return (cv9) this.d.getValue();
    }
}
