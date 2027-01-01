package com.newleaf.app.android.victor.cmsrn.bundle;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ez2;
import defpackage.fz2;
import defpackage.gz2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nl3;
import defpackage.u44;
import defpackage.zy5;
import defpackage.zz0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lgz2;", "req", "Lkotlin/Function2;", "", "", "onProgress", "Lnl3;", "<anonymous>", "(Lgz2;Lkotlin/jvm/functions/Function2;)Lnl3;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleDownloader$downloadStarter$1", f = "BundleDownloader.kt", i = {0, 0}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "invokeSuspend", n = {"req", "onProgress"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
final class BundleDownloader$downloadStarter$1 extends SuspendLambda implements u44 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public BundleDownloader$downloadStarter$1(Continuation<? super BundleDownloader$downloadStarter$1> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.u44
    public final Object invoke(gz2 gz2Var, Function2<? super Long, ? super Long, Unit> function2, Continuation<? super nl3> continuation) {
        BundleDownloader$downloadStarter$1 bundleDownloader$downloadStarter$1 = new BundleDownloader$downloadStarter$1(continuation);
        bundleDownloader$downloadStarter$1.L$0 = gz2Var;
        bundleDownloader$downloadStarter$1.L$1 = function2;
        return bundleDownloader$downloadStarter$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        gz2 gz2Var = (gz2) this.L$0;
        Function2 function2 = (Function2) this.L$1;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Lazy lazy = com.newleaf.app.android.victor.download.d.a;
        this.L$0 = SpillingKt.nullOutSpilledVariable(gz2Var);
        this.L$1 = SpillingKt.nullOutSpilledVariable(function2);
        this.label = 1;
        zy5 zy5Var = zy5.a;
        zy5Var.f("CMSRN-FileDownloader", "startNowSuspend ".concat(com.newleaf.app.android.victor.download.d.d(gz2Var)));
        com.newleaf.app.android.victor.download.c cVarC = com.newleaf.app.android.victor.download.d.c();
        cVarC.getClass();
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        zz0Var.v();
        zy5Var.f("CMSRN-DownloadController", "startNowSuspend wait ".concat(com.newleaf.app.android.victor.download.c.e(gz2Var)));
        fz2 fz2Var = new fz2(cVarC, zz0Var, function2);
        cVarC.l(gz2Var, fz2Var);
        zz0Var.y(new ez2(cVarC, 0, gz2Var, fz2Var));
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}
