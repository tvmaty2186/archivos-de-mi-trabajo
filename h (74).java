package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.j0;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoBidTokenListener;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h implements g {
    public final k a;
    public final j0 b;
    public final com.moloco.sdk.internal.services.g c;

    public h(k kVar, j0 j0Var, com.moloco.sdk.internal.services.g gVar) {
        kVar.getClass();
        j0Var.getClass();
        gVar.getClass();
        this.a = kVar;
        this.b = j0Var;
        this.c = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object a(com.moloco.sdk.acm.recorder.b bVar, MediationInfo mediationInfo, MolocoBidTokenListener molocoBidTokenListener, ContinuationImpl continuationImpl) {
        i.a aVar;
        long jCurrentTimeMillis;
        Object objA;
        com.moloco.sdk.acm.recorder.b bVar2;
        h hVar = this;
        MolocoBidTokenListener molocoBidTokenListener2 = molocoBidTokenListener;
        if (continuationImpl instanceof i.a) {
            aVar = (i.a) continuationImpl;
            int i2 = aVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.g = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new i.a(hVar, continuationImpl);
            }
        } else {
            aVar = new i.a(hVar, continuationImpl);
        }
        Object obj = aVar.e;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.g;
        MolocoAdError.ErrorType errorType = null;
        if (i3 == 0) {
            kotlin.b.b(obj);
            com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
            cVar.a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenGetRequest.c()));
            j0 j0Var = hVar.b;
            j0Var.getClass();
            try {
                com.moloco.sdk.service_locator.j.b();
                if (j0Var.c.a.getValue() == Initialization.FAILURE || Moloco.INSTANCE.getFailedMediations$moloco_sdk_release().contains(mediationInfo.getName())) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "BidTokenHandlerImpl", "Bid token cannot be fetched because SDK initialization has failed", null, false, 12, null);
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenGetResponse.c());
                    dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                    dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), "sdk_init_failed");
                    cVar.a(dVar);
                    molocoBidTokenListener2.onBidTokenResult("", MolocoAdError.ErrorType.SDK_INIT_ERROR);
                    return Unit.a;
                }
                hVar.c.getClass();
                jCurrentTimeMillis = System.currentTimeMillis();
                aVar.a = hVar;
                aVar.b = cVar;
                aVar.c = molocoBidTokenListener2;
                aVar.d = jCurrentTimeMillis;
                aVar.g = 1;
                objA = hVar.a.a(cVar, aVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar2 = cVar;
            } catch (IllegalStateException unused) {
                MolocoAdError.ErrorType errorType2 = MolocoAdError.ErrorType.SDK_PERSISTENT_HTTP_REQUEST_FAILED_TO_INIT;
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "BidTokenHandlerImpl", "Bid token cannot be fetched because SDK initialization cannot happen due to WM issue", null, false, 12, null);
                com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenGetResponse.c());
                dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), "sdk_cannot_initialize");
                cVar.a(dVar2);
                molocoBidTokenListener2.onBidTokenResult("", errorType2);
                return Unit.a;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j = aVar.d;
            MolocoBidTokenListener molocoBidTokenListener3 = (MolocoBidTokenListener) aVar.c;
            bVar2 = (com.moloco.sdk.acm.recorder.b) aVar.b;
            h hVar2 = (h) aVar.a;
            kotlin.b.b(obj);
            objA = obj;
            molocoBidTokenListener2 = molocoBidTokenListener3;
            jCurrentTimeMillis = j;
            hVar = hVar2;
        }
        String str = (String) objA;
        hVar.c.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "BidTokenHandlerImpl", ij6.l(jCurrentTimeMillis2, "Bid token fetched in ", " ms"), null, false, 12, null);
        if (str.length() == 0) {
            com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenGetResponse.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar3.a(dVar4.c(), "failure");
            com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
            dVar3.a(dVar5.c(), "bid_token_fetch_failed");
            com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar2;
            cVar2.a(dVar3);
            if (jCurrentTimeMillis2 >= 1000) {
                com.moloco.sdk.acm.d dVar6 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenDurationTimeoutOneSecond.c());
                dVar6.a(dVar4.c(), "failure");
                dVar6.a(dVar5.c(), "bid_token_fetch_failed");
                cVar2.a(dVar6);
            }
            if (jCurrentTimeMillis2 >= 3000) {
                com.moloco.sdk.acm.d dVar7 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenDurationTimeoutThreeSecond.c());
                dVar7.a(dVar4.c(), "failure");
                dVar7.a(dVar5.c(), "bid_token_fetch_failed");
                cVar2.a(dVar7);
            }
            errorType = MolocoAdError.ErrorType.AD_SIGNAL_COLLECTION_FAILED;
        } else {
            com.moloco.sdk.acm.d dVar8 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenGetResponse.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar9 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar8.a(dVar9.c(), "success");
            com.moloco.sdk.acm.recorder.c cVar3 = (com.moloco.sdk.acm.recorder.c) bVar2;
            cVar3.a(dVar8);
            if (jCurrentTimeMillis2 >= 1000) {
                com.moloco.sdk.acm.d dVar10 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenDurationTimeoutOneSecond.c());
                dVar10.a(dVar9.c(), "success");
                cVar3.a(dVar10);
            }
            if (jCurrentTimeMillis2 >= 3000) {
                com.moloco.sdk.acm.d dVar11 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenDurationTimeoutThreeSecond.c());
                dVar11.a(dVar9.c(), "success");
                cVar3.a(dVar11);
            }
        }
        StringBuilder sb = new StringBuilder("Returning bid token result, hasError: ");
        sb.append(errorType != null);
        sb.append(", SDK init complete: ");
        sb.append(Moloco.isInitialized());
        MolocoLogger.info$default(molocoLogger, "BidTokenHandlerImpl", sb.toString(), null, false, 12, null);
        molocoBidTokenListener2.onBidTokenResult(str, errorType);
        return Unit.a;
    }
}
