package com.newleaf.app.android.victor.ad;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ai3;
import defpackage.geb;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.n39;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xc;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.ExtraAdHelper$startAd$1", f = "ExtraAdHelper.kt", i = {1, 1}, l = {Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 127}, m = "invokeSuspend", n = {"it", "$i$a$-let-ExtraAdHelper$startAd$1$1"}, nl = {Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 128}, s = {"L$1", "I$0"}, v = 2)
final class ExtraAdHelper$startAd$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdReportInfo $adReportInfo;
    final /* synthetic */ boolean $needReportInvoke;
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraAdHelper$startAd$1(h hVar, boolean z, AdReportInfo adReportInfo, Continuation<? super ExtraAdHelper$startAd$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$needReportInvoke = z;
        this.$adReportInfo = adReportInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExtraAdHelper$startAd$1(this.this$0, this.$needReportInvoke, this.$adReportInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ExtraAdHelper$startAd$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:33:0x0115  */
    /* JADX WARN: Code duplicated, block: B:34:0x011f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0148  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        h hVar;
        Object objQ;
        boolean z;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
            this.label = 1;
            objJ = com.newleaf.app.android.victor.ad.mapleAd.a.j(null, this, 3);
            if (objJ != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.b.b(obj);
            objJ = obj;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.Z$0;
            hVar = (h) this.L$0;
            kotlin.b.b(obj);
            objQ = obj;
        }
        if (((Boolean) objQ).booleanValue()) {
            if (z) {
                com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "invoke", null, Boxing.boxInt(hVar.b), null, null, null, null, null, null, null, null, null, "rs_ad", null, 0, null, null, null, null, null, null, null, null, null, null, null, 67104762);
            }
            return Unit.a;
        }
        com.newleaf.app.android.victor.ad.mapleAd.a aVar2 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
        com.newleaf.app.android.victor.ad.mapleAd.a.n();
        if (this.this$0.d.compareAndSet(false, true)) {
            Lazy lazy = g.u;
            n39.o().o(this.this$0);
            if (this.$needReportInvoke) {
                com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "invoke", null, Boxing.boxInt(this.this$0.b), null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108858);
            }
            if (n39.o().i()) {
                n39.o().r(this.$adReportInfo, false);
            } else {
                geb gebVar = this.this$0.e;
                n39.o().n(true);
                xc xcVar = (xc) this.this$0.k.getValue();
                AdReportInfo adReportInfo = this.$adReportInfo;
                h hVar2 = this.this$0;
                xcVar.b(adReportInfo, new ai3(hVar2, 1), new ai3(hVar2, 2), hVar2.g);
            }
        } else {
            rv.r(this.this$0.f, "ExtraAdHelper:ad is loading...");
        }
        return Unit.a;
        if (((Boolean) objJ).booleanValue()) {
            hVar = this.this$0;
            Context context = hVar.a;
            AdReportInfo adReportInfo2 = this.$adReportInfo;
            boolean z2 = this.$needReportInvoke;
            com.newleaf.app.android.victor.ad.mapleAd.a aVar3 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
            com.newleaf.app.android.victor.ad.mapleAd.a.o(hVar);
            this.L$0 = hVar;
            this.L$1 = SpillingKt.nullOutSpilledVariable(context);
            this.Z$0 = z2;
            this.I$0 = 0;
            this.label = 2;
            objQ = com.newleaf.app.android.victor.ad.mapleAd.a.q(context, null, adReportInfo2, this, 10);
            if (objQ != coroutine_suspended) {
                z = z2;
                if (((Boolean) objQ).booleanValue()) {
                    if (z) {
                        com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "invoke", null, Boxing.boxInt(hVar.b), null, null, null, null, null, null, null, null, null, "rs_ad", null, 0, null, null, null, null, null, null, null, null, null, null, null, 67104762);
                    }
                    return Unit.a;
                }
                com.newleaf.app.android.victor.ad.mapleAd.a aVar4 = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                com.newleaf.app.android.victor.ad.mapleAd.a.n();
            }
            return coroutine_suspended;
        }
        if (this.this$0.d.compareAndSet(false, true)) {
            Lazy lazy2 = g.u;
            n39.o().o(this.this$0);
            if (this.$needReportInvoke) {
                com.newleaf.app.android.victor.report.kissreport.c.n1(lt8.a, "invoke", null, Boxing.boxInt(this.this$0.b), null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 67108858);
            }
            if (n39.o().i()) {
                n39.o().r(this.$adReportInfo, false);
            } else {
                geb gebVar2 = this.this$0.e;
                n39.o().n(true);
                xc xcVar2 = (xc) this.this$0.k.getValue();
                AdReportInfo adReportInfo3 = this.$adReportInfo;
                h hVar3 = this.this$0;
                xcVar2.b(adReportInfo3, new ai3(hVar3, 1), new ai3(hVar3, 2), hVar3.g);
            }
        } else {
            rv.r(this.this$0.f, "ExtraAdHelper:ad is loading...");
        }
        return Unit.a;
    }
}
