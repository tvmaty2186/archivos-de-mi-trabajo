package com.moloco.sdk.internal.services.bidtoken;

import android.util.Base64;
import com.google.protobuf.ByteString;
import com.moloco.sdk.c3;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.p1;
import com.moloco.sdk.q1;
import com.tapjoy.TJAdUnitConstants;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o {
    public final com.moloco.sdk.internal.services.g a;
    public final n b;
    public final com.moloco.sdk.internal.publisher.nativead.f c;
    public final com.moloco.sdk.internal.services.bidtoken.providers.l d;
    public String e;
    public String f;
    public e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.sync.a f1690h;

    public o(com.moloco.sdk.internal.services.g gVar, n nVar, com.moloco.sdk.internal.publisher.nativead.f fVar, com.moloco.sdk.internal.services.bidtoken.providers.l lVar) {
        gVar.getClass();
        this.a = gVar;
        this.b = nVar;
        this.c = fVar;
        this.d = lVar;
        this.e = "";
        this.f = "";
        this.g = d.a;
        this.f1690h = rv.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(com.moloco.sdk.acm.recorder.b bVar, String str, e eVar, ContinuationImpl continuationImpl) {
        r.a aVar;
        Mutex mutex;
        if (continuationImpl instanceof r.a) {
            aVar = (r.a) continuationImpl;
            int i2 = aVar.f1694h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.f1694h = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new r.a(this, continuationImpl);
            }
        } else {
            aVar = new r.a(this, continuationImpl);
        }
        Object obj = aVar.f;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.f1694h;
        if (i3 == 0) {
            kotlin.b.b(obj);
            aVar.a = this;
            aVar.b = bVar;
            aVar.c = str;
            aVar.d = eVar;
            mutex = this.f1690h;
            aVar.e = mutex;
            aVar.f1694h = 1;
            if (mutex.a(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) aVar.e;
            eVar = (e) aVar.d;
            str = (String) aVar.c;
            bVar = (com.moloco.sdk.acm.recorder.b) aVar.b;
            o oVar = (o) aVar.a;
            kotlin.b.b(obj);
            mutex = mutex2;
            this = oVar;
        }
        try {
            if (this.c(str, eVar)) {
                MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "ClientBidTokenServiceImpl", "Bid token needs refresh, fetching new bid token", false, 4, null);
                this.e = str;
                this.g = eVar;
                com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ClientBidTokenCached.c());
                dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), TJAdUnitConstants.String.FALSE);
                com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
                cVar.a(dVar);
                this.f = this.b(str, cVar);
            } else {
                com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ClientBidTokenCached.c());
                dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "true");
                ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar2);
            }
            if (this.f.length() == 0) {
                px8 px8Var = Result.Companion;
                return Result.m806constructorimpl(new Result.Failure(new Exception("Client bid token is empty")));
            }
            px8 px8Var2 = Result.Companion;
            return Result.m806constructorimpl(this.f);
        } finally {
            mutex.b(null);
        }
    }

    public final String b(String str, com.moloco.sdk.acm.recorder.c cVar) {
        Exception exc;
        String str2;
        n nVar = this.b;
        com.moloco.sdk.internal.services.bidtoken.providers.l lVar = this.d;
        com.moloco.sdk.internal.publisher.nativead.f fVar = this.c;
        com.moloco.sdk.internal.services.g gVar = this.a;
        if (str.length() == 0) {
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ClientBidTokenBuild.c());
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), "empty_public_key");
            cVar.a(dVar);
            return "";
        }
        com.moloco.sdk.acm.i iVarC = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.ClientBidTokenBuild.c());
        try {
            gVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                byte[] bArrA = fVar.a(str);
                str2 = "update_signal_state";
                try {
                    lVar.a();
                    str2 = "provide_signal";
                    c3 c3VarA = nVar.a((com.moloco.sdk.internal.services.bidtoken.providers.k) lVar.d(), this.g);
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.debugBuildLog$default(molocoLogger, "ClientBidTokenServiceImpl", "BidToken Component: " + c3VarA, false, 4, null);
                    byte[] bArrEncode = Base64.encode(c3VarA.toByteArray(), 0);
                    try {
                        bArrEncode.getClass();
                        Cipher cipher = Cipher.getInstance((String) ((Lazy) fVar.d).getValue());
                        try {
                            cipher.init(1, (SecretKeySpec) fVar.e, (IvParameterSpec) ((Lazy) fVar.f).getValue());
                            byte[] bArrDoFinal = cipher.doFinal(bArrEncode);
                            bArrDoFinal.getClass();
                            byte[] bArrEncode2 = Base64.encode(bArrDoFinal, 0);
                            bArrEncode2.getClass();
                            p1 p1VarD = q1.d();
                            p1VarD.a(ByteString.copyFrom(bArrA));
                            p1VarD.b(ByteString.copyFrom(bArrEncode2));
                            byte[] byteArray = ((q1) p1VarD.build()).toByteArray();
                            byteArray.getClass();
                            String strEncodeToString = Base64.encodeToString(byteArray, 0);
                            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                            iVarC.a(dVar2.c(), "success");
                            cVar.b(iVarC);
                            com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ClientBidTokenBuild.c());
                            dVar3.a(dVar2.c(), "success");
                            cVar.a(dVar3);
                            MolocoLogger.info$default(molocoLogger, "ClientBidTokenServiceImpl", "Client bid token build time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", null, false, 12, null);
                            return "v2:" + strEncodeToString;
                        } catch (Exception e) {
                            e = e;
                            str2 = "aes";
                            exc = e;
                            String simpleName = exc.getClass().getSimpleName();
                            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                            MolocoLogger.warn$default(molocoLogger2, "ClientBidTokenServiceImpl", "Client bid token build failed: ".concat(simpleName), exc, false, 8, null);
                            com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ClientBidTokenBuild.c());
                            com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                            dVar4.a(dVar5.c(), "failure");
                            com.moloco.sdk.internal.client_metrics_data.d dVar6 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                            dVar4.a(dVar6.c(), simpleName);
                            if (str2.length() > 0) {
                                dVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Step.c(), str2);
                            }
                            MolocoLogger.debugBuildLog$default(molocoLogger2, "ClientBidTokenServiceImpl", "Recording metric failure: " + dVar4.b + ", tags: " + CollectionsKt.U(dVar4.a, ",", null, null, null, 62), false, 4, null);
                            cVar.a(dVar4);
                            iVarC.a(dVar5.c(), "failure");
                            iVarC.a(dVar6.c(), simpleName);
                            cVar.b(iVarC);
                            return "";
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                exc = e4;
                str2 = "rsa";
            }
        } catch (Exception e5) {
            exc = e5;
            str2 = "";
        }
    }

    public final boolean c(String str, e eVar) {
        if (!Intrinsics.b(this.e, str)) {
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "ClientBidTokenServiceImpl", "rp changed, needs refresh", false, 4, null);
            return true;
        }
        e eVar2 = this.g;
        this.g = eVar;
        boolean zB = Intrinsics.b(eVar2, eVar);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debugBuildLog$default(molocoLogger, "ClientBidTokenServiceImpl", !zB ? "config updated" : "config didn't change", false, 4, null);
        if (!zB) {
            MolocoLogger.debugBuildLog$default(molocoLogger, "ClientBidTokenServiceImpl", "config changed, needs refresh", false, 4, null);
            return true;
        }
        if (this.f.length() == 0) {
            MolocoLogger.debugBuildLog$default(molocoLogger, "ClientBidTokenServiceImpl", "cached bidToken is empty, needs refresh", false, 4, null);
            return true;
        }
        if (this.d.b()) {
            MolocoLogger.debugBuildLog$default(molocoLogger, "ClientBidTokenServiceImpl", "signal provider updated, needs refresh", false, 4, null);
            return true;
        }
        MolocoLogger.debugBuildLog$default(molocoLogger, "ClientBidTokenServiceImpl", "Bid token doesn't need refresh", false, 4, null);
        return false;
    }
}
