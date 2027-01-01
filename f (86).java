package com.moloco.sdk.internal.ilrd.provider;

import android.content.Context;
import com.moloco.sdk.internal.ilrd.k;
import com.moloco.sdk.internal.ilrd.n;
import com.moloco.sdk.internal.ilrd.o;
import com.moloco.sdk.internal.ilrd.p;
import com.unity3d.mediation.LevelPlay;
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
public final class f implements k {
    public final Context a;
    public final Lazy c;
    public final Lazy d;
    public final com.moloco.sdk.internal.ilrd.model.a b = com.moloco.sdk.internal.ilrd.model.a.LEVELPLAY;
    public final f0 e = abc.d(p.a);
    public final b0 f = e94.d(0, 0, null, 7);

    public f(Context context, uq1 uq1Var) {
        this.a = context;
        final int i2 = 0;
        this.c = kotlin.a.b(new Function0(this) { // from class: com.moloco.sdk.internal.ilrd.provider.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        return new gn8(fVar.e);
                    default:
                        return new en8(fVar.f);
                }
            }
        });
        final int i3 = 1;
        this.d = kotlin.a.b(new Function0(this) { // from class: com.moloco.sdk.internal.ilrd.provider.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        return new gn8(fVar.e);
                    default:
                        return new en8(fVar.f);
                }
            }
        });
    }

    public static Object d() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            Class.forName("com.unity3d.mediation.LevelPlay");
            Class.forName("com.unity3d.mediation.impression.LevelPlayImpressionData");
            LevelPlay.addImpressionDataListener(new e());
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        return thM809exceptionOrNullimpl == null ? Result.m806constructorimpl(Unit.a) : y02.h(thM809exceptionOrNullimpl);
    }

    @Override // com.moloco.sdk.internal.ilrd.k
    public final com.moloco.sdk.internal.ilrd.model.a a() {
        return this.b;
    }

    @Override // com.moloco.sdk.internal.ilrd.k
    public final synchronized Object b() {
        Object objD;
        try {
            objD = d();
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objD);
            if (thM809exceptionOrNullimpl != null) {
                f0 f0Var = this.e;
                n nVar = new n(thM809exceptionOrNullimpl.toString());
                f0Var.getClass();
                f0Var.k(null, nVar);
            }
            if (Result.m813isSuccessimpl(objD)) {
                f0 f0Var2 = this.e;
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
        return (rj9) this.d.getValue();
    }

    @Override // com.moloco.sdk.internal.ilrd.k
    public final cv9 getState() {
        return (cv9) this.c.getValue();
    }
}
