package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.publisher.w;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q {
    public final com.facebook.l a;
    public final com.moloco.sdk.internal.services.g b;
    public j c = new j("", "", d.a);

    public q(com.facebook.l lVar, com.moloco.sdk.internal.services.g gVar) {
        this.a = lVar;
        this.b = gVar;
    }

    public static void c(String str) {
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "][sbt] " + str, false, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:34:0x0110  */
    /* JADX WARN: Code duplicated, block: B:35:0x0130  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x0110, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0130, please report this as an issue */
    public final Object a(j jVar, ContinuationImpl continuationImpl) throws Throwable {
        w$c w_c;
        q qVar;
        com.moloco.sdk.internal.bidtoken.a aVar;
        n0 n0Var;
        if (continuationImpl instanceof w$c) {
            w_c = (w$c) continuationImpl;
            int i2 = w_c.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w_c.f = i2 - Integer.MIN_VALUE;
            } else {
                w_c = new w$c(this, continuationImpl);
            }
        } else {
            w_c = new w$c(this, continuationImpl);
        }
        Object objS = w_c.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = w_c.f;
        if (i3 == 0) {
            kotlin.b.b(objS);
            c("[Thread: " + Thread.currentThread().getName() + "] Acquired lock, checking for new token expiry");
            if (Intrinsics.b(this.c.a, "")) {
                this.c = jVar;
                c("[Thread: " + Thread.currentThread().getName() + "] Updated cache with new bidToken as existing token was empty");
                return Unit.a;
            }
            String str = jVar.a;
            w_c.a = this;
            w_c.b = jVar;
            w_c.f = 1;
            objS = ki1.S(com.moloco.sdk.internal.bidtoken.b.a, new com.moloco.sdk.internal.bidtoken.c$a(str, null), w_c);
            if (objS != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            jVar = (j) w_c.b;
            this = (q) w_c.a;
            kotlin.b.b(objS);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar = (com.moloco.sdk.internal.bidtoken.a) w_c.c;
            jVar = (j) w_c.b;
            qVar = (q) w_c.a;
            kotlin.b.b(objS);
        }
        n0Var = (n0) objS;
        if (n0Var instanceof m0) {
            if (aVar.a > ((com.moloco.sdk.internal.bidtoken.a) ((m0) n0Var).a).a) {
                qVar.c = jVar;
                c("[Thread: " + Thread.currentThread().getName() + "] Updated cache with new bidToken");
            } else {
                String str2 = "[Thread: " + Thread.currentThread().getName() + "] New token's expiration is not greater than the existing token's expiration. Cache not updated.";
                qVar.getClass();
                c(str2);
            }
        } else {
            qVar.c = jVar;
            c("[Thread: " + Thread.currentThread().getName() + "] Current token parsing failed. Updated cache with new bidToken");
        }
        return Unit.a;
        n0 n0Var2 = (n0) objS;
        if (n0Var2 instanceof m0) {
            com.moloco.sdk.internal.bidtoken.a aVar2 = (com.moloco.sdk.internal.bidtoken.a) ((m0) n0Var2).a;
            com.facebook.l lVar = this.a;
            String str3 = this.c.a;
            w_c.a = this;
            w_c.b = jVar;
            w_c.c = aVar2;
            w_c.f = 2;
            Object objS2 = ki1.S(com.moloco.sdk.internal.bidtoken.b.a, new com.moloco.sdk.internal.bidtoken.c$a(str3, null), w_c);
            if (objS2 != coroutine_suspended) {
                qVar = this;
                aVar = aVar2;
                objS = objS2;
                n0Var = (n0) objS;
                if (n0Var instanceof m0) {
                    if (aVar.a > ((com.moloco.sdk.internal.bidtoken.a) ((m0) n0Var).a).a) {
                        qVar.c = jVar;
                        c("[Thread: " + Thread.currentThread().getName() + "] Updated cache with new bidToken");
                    } else {
                        String str4 = "[Thread: " + Thread.currentThread().getName() + "] New token's expiration is not greater than the existing token's expiration. Cache not updated.";
                        qVar.getClass();
                        c(str4);
                    }
                } else {
                    qVar.c = jVar;
                    c("[Thread: " + Thread.currentThread().getName() + "] Current token parsing failed. Updated cache with new bidToken");
                }
            }
            return coroutine_suspended;
        }
        String str5 = "[Thread: " + Thread.currentThread().getName() + "] New token parsing failed. Cache not updated.";
        this.getClass();
        c(str5);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        w$b w_b;
        if (continuationImpl instanceof w$b) {
            w_b = (w$b) continuationImpl;
            int i2 = w_b.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w_b.d = i2 - Integer.MIN_VALUE;
            } else {
                w_b = new w$b(this, continuationImpl);
            }
        } else {
            w_b = new w$b(this, continuationImpl);
        }
        Object objS = w_b.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = w_b.d;
        if (i3 == 0) {
            kotlin.b.b(objS);
            if (this.c.a.length() == 0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "] cached bidToken is empty, needs refresh", null, false, 12, null);
                return B.NEEDS_REFRESH;
            }
            String str = this.c.a;
            w_b.a = this;
            w_b.d = 1;
            objS = ki1.S(com.moloco.sdk.internal.bidtoken.b.a, new com.moloco.sdk.internal.bidtoken.c$a(str, null), w_b);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (q) w_b.a;
            kotlin.b.b(objS);
        }
        n0 n0Var = (n0) objS;
        if (n0Var instanceof l0) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "] Failed to parse cached token for expiration, needs refresh", null, false, 12, null);
            return B.NEEDS_REFRESH;
        }
        if (!(n0Var instanceof m0)) {
            l2c.g();
            return null;
        }
        com.moloco.sdk.internal.bidtoken.a aVar = (com.moloco.sdk.internal.bidtoken.a) ((m0) n0Var).a;
        com.moloco.sdk.internal.services.g gVar = this.b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (w.i(aVar, jCurrentTimeMillis)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "] Bid token expired, needs refresh", null, false, 12, null);
            return B.NEEDS_REFRESH;
        }
        long millis = TimeUnit.SECONDS.toMillis(aVar.a);
        boolean z = !w.i(aVar, jCurrentTimeMillis) && millis - jCurrentTimeMillis <= 900000;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sbR = ij6.r(jCurrentTimeMillis, "[sbt] currentTimeInMillis: ", ", expiryTimeMillis: ");
        sbR.append(millis);
        sbR.append(", nearExpiryThresholdMillis: 900000, expiring: ");
        sbR.append(z);
        MolocoLogger.debugBuildLog$default(molocoLogger, "ServerBidTokenCache", sbR.toString(), false, 4, null);
        if (z) {
            MolocoLogger.info$default(molocoLogger, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "] Bid token is near expiry. It will expire soon", null, false, 12, null);
            return B.EXPIRING;
        }
        MolocoLogger.info$default(molocoLogger, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "] Bid token has not expired", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "ServerBidTokenCache", "[Thread: " + Thread.currentThread().getName() + "] Bid token doesn't need refresh", null, false, 12, null);
        return B.NO_REFRESH_NEEDED;
    }
}
