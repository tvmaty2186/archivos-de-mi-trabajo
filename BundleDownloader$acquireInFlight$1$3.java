package com.newleaf.app.android.victor.cmsrn.bundle;

import android.os.SystemClock;
import defpackage.au0;
import defpackage.j2b;
import defpackage.jz2;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xt0;
import defpackage.ya;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Ljz2;", "<anonymous>", "(Lws1;)Ljz2;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleDownloader$acquireInFlight$1$3", f = "BundleDownloader.kt", i = {0}, l = {228}, m = "invokeSuspend", n = {"start"}, nl = {231}, s = {"J$0"}, v = 2)
final class BundleDownloader$acquireInFlight$1$3 extends SuspendLambda implements Function2<ws1, Continuation<? super jz2>, Object> {
    final /* synthetic */ String $expectedZipMd5;
    final /* synthetic */ xt0 $holder;
    final /* synthetic */ au0 $key;
    final /* synthetic */ String $url;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleDownloader$acquireInFlight$1$3(au0 au0Var, String str, String str2, xt0 xt0Var, Continuation<? super BundleDownloader$acquireInFlight$1$3> continuation) {
        super(2, continuation);
        this.$key = au0Var;
        this.$url = str;
        this.$expectedZipMd5 = str2;
        this.$holder = xt0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BundleDownloader$acquireInFlight$1$3(this.$key, this.$url, this.$expectedZipMd5, this.$holder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super jz2> continuation) {
        return ((BundleDownloader$acquireInFlight$1$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BundleDownloader$acquireInFlight$1$3 bundleDownloader$acquireInFlight$1$3;
        long j;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c cVar = c.a;
            c.k(this.$key, "foreground");
            au0 au0Var = this.$key;
            String str = this.$url;
            String str2 = this.$expectedZipMd5;
            ya yaVar = new ya(this.$holder, 2);
            this.J$0 = jElapsedRealtime;
            this.label = 1;
            bundleDownloader$acquireInFlight$1$3 = this;
            obj = c.b(cVar, au0Var, str, str2, yaVar, bundleDownloader$acquireInFlight$1$3);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jElapsedRealtime;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.J$0;
            kotlin.b.b(obj);
            bundleDownloader$acquireInFlight$1$3 = this;
        }
        jz2 jz2Var = (jz2) obj;
        c cVar2 = c.a;
        c.l(bundleDownloader$acquireInFlight$1$3.$key, jz2Var, SystemClock.elapsedRealtime() - j, "foreground");
        return jz2Var;
    }
}
