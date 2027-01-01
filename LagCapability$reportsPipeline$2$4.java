package com.crazymaple.apm.runtime.capability;

import android.os.SystemClock;
import defpackage.cn5;
import defpackage.dn5;
import defpackage.en5;
import defpackage.kr;
import defpackage.px8;
import defpackage.sj;
import defpackage.y02;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LagCapability$reportsPipeline$2$4 extends FunctionReferenceImpl implements Function1<en5, Unit> {
    public LagCapability$reportsPipeline$2$4(Object obj) {
        super(1, obj, cn5.class, "requestIncidentPss", "requestIncidentPss(Lcom/crazymaple/apm/stability/LagEvidence;)V", 0);
    }

    public final void invoke(en5 en5Var) {
        Object objH;
        en5Var.getClass();
        cn5 cn5Var = (cn5) this.receiver;
        AtomicBoolean atomicBoolean = cn5Var.o;
        long jE = en5Var.e();
        dn5 dn5VarA = en5Var.a();
        if (cn5Var.p || en5Var.g() || !cn5.g(cn5Var, jE, dn5VarA) || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        cn5Var.p = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            px8 px8Var = Result.Companion;
            kr.a().execute(new sj(cn5Var, cn5Var, jE, dn5VarA, jElapsedRealtime));
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            atomicBoolean.set(false);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((en5) obj);
        return Unit.a;
    }
}
