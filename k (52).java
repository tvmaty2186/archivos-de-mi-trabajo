package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MolocoAdError;
import defpackage.cv9;
import defpackage.d33;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import java.util.Locale;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k {
    public final cv9 a;
    public final com.moloco.sdk.internal.services.g b;
    public final m c;
    public final Function1 d;
    public final pa2 e;

    public k(cv9 cv9Var, com.moloco.sdk.internal.services.g gVar, m mVar, Function1 function1) {
        cv9Var.getClass();
        gVar.getClass();
        this.a = cv9Var;
        this.b = gVar;
        this.c = mVar;
        this.d = function1;
        this.e = ow2.a;
    }

    public static final MolocoAdError.AdCreateError a(k kVar, String str, String str2, com.moloco.sdk.acm.i iVar, t tVar, com.moloco.sdk.acm.recorder.b bVar) {
        kVar.getClass();
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.CreateAd.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
        dVar.a(dVar2.c(), "failure");
        dVar.a("initial_sdk_init_state", str2);
        dVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar.name());
        Initialization initialization = (Initialization) kVar.a.getValue();
        int i2 = initialization == null ? -1 : j.a[initialization.ordinal()];
        if (i2 == -1) {
            com.moloco.sdk.internal.error.b bVarB = com.moloco.sdk.service_locator.b.b();
            StringBuilder sb = new StringBuilder("CREATE_");
            String upperCase = tVar.name().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            sb.append(upperCase);
            sb.append("_AD_FAILED_SDK_INIT_NOT_COMPLETED");
            bVarB.a(sb.toString(), new com.moloco.sdk.internal.error.a(null));
            iVar.a(dVar2.c(), "failure");
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
            iVar.a(dVar3.c(), "sdk_init_not_completed");
            com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
            cVar.b(iVar);
            dVar.a(dVar3.c(), "sdk_init_not_completed");
            cVar.a(dVar);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", "Cannot retrieve AdFactory as SDK init was not called or not completed", null, false, 12, null);
            return MolocoAdError.AdCreateError.SDK_INIT_WAS_NOT_COMPLETED;
        }
        if (i2 == 1) {
            com.moloco.sdk.service_locator.b.b().a("UNABLE_TO_CREATE_AD", new com.moloco.sdk.internal.error.a(null));
            iVar.a(dVar2.c(), "failure");
            com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
            iVar.a(dVar4.c(), "unable_to_create_ad");
            com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar;
            cVar2.b(iVar);
            dVar.a(dVar4.c(), "unable_to_create_ad");
            cVar2.a(dVar);
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", jl5.h("Could not find the adUnitId that was requested for load: ", str), null, false, 12, null);
            return MolocoAdError.AdCreateError.UNABLE_TO_CREATE_AD;
        }
        if (i2 != 2) {
            l2c.g();
            return null;
        }
        com.moloco.sdk.internal.error.b bVarB2 = com.moloco.sdk.service_locator.b.b();
        StringBuilder sb2 = new StringBuilder("CREATE_");
        String upperCase2 = tVar.name().toUpperCase(Locale.ROOT);
        upperCase2.getClass();
        sb2.append(upperCase2);
        sb2.append("_AD_FAILED_SDK_INIT_FAILED");
        bVarB2.a(sb2.toString(), new com.moloco.sdk.internal.error.a(null));
        iVar.a(dVar2.c(), "failure");
        com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
        iVar.a(dVar5.c(), "sdk_init_failed");
        com.moloco.sdk.acm.recorder.c cVar3 = (com.moloco.sdk.acm.recorder.c) bVar;
        cVar3.b(iVar);
        dVar.a(dVar5.c(), "sdk_init_failed");
        cVar3.a(dVar);
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", "Cannot create AdFactory as SDK init was failure", null, false, 12, null);
        return MolocoAdError.AdCreateError.SDK_INIT_FAILED;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object b(k kVar, Function1 function1, t tVar, com.moloco.sdk.acm.recorder.b bVar, ContinuationImpl continuationImpl) {
        b.c cVar;
        com.moloco.sdk.acm.i iVar;
        com.moloco.sdk.acm.recorder.b bVar2;
        t tVar2 = tVar;
        m mVar = kVar.c;
        if (continuationImpl instanceof b.c) {
            cVar = (b.c) continuationImpl;
            int i2 = cVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new b.c(kVar, continuationImpl);
            }
        } else {
            cVar = new b.c(kVar, continuationImpl);
        }
        Object obj = cVar.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cVar.f;
        if (i3 == 0) {
            kotlin.b.b(obj);
            com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar;
            com.moloco.sdk.acm.i iVarC = cVar2.c(com.moloco.sdk.internal.client_metrics_data.e.CreateAdAwaitAdFactory.c());
            d33 d33Var = (d33) mVar.a.get(tVar2);
            long j = d33Var != null ? d33Var.a : mVar.b;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Waiting for AdFactory with timeout: " + ((Object) d33.l(j)), null, false, 12, null);
            b.d dVar = new b.d(function1, null);
            cVar.a = tVar2;
            cVar.b = cVar2;
            cVar.c = iVarC;
            cVar.f = 1;
            Object objL = kotlinx.coroutines.c.l(j, dVar, cVar);
            if (objL == coroutine_suspended) {
                return coroutine_suspended;
            }
            iVar = iVarC;
            obj = objL;
            bVar2 = cVar2;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) cVar.c;
            com.moloco.sdk.acm.recorder.b bVar3 = (com.moloco.sdk.acm.recorder.b) cVar.b;
            t tVar3 = (t) cVar.a;
            kotlin.b.b(obj);
            bVar2 = bVar3;
            iVar = iVar2;
            tVar2 = tVar3;
        }
        com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) obj;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("AdFactory received: ");
        sb.append(hVar != null);
        MolocoLogger.info$default(molocoLogger, "AdCreator", sb.toString(), null, false, 12, null);
        iVar.a(com.moloco.sdk.internal.client_metrics_data.d.AdType.c(), tVar2.name());
        iVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), hVar != null ? "success" : "failure");
        ((com.moloco.sdk.acm.recorder.c) bVar2).b(iVar);
        return obj;
    }

    public static final String c(k kVar) {
        String strName;
        Initialization initialization = (Initialization) kVar.a.getValue();
        if (initialization == null || (strName = initialization.name()) == null) {
            return "not_invoked_or_in_progress";
        }
        String lowerCase = strName.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }
}
