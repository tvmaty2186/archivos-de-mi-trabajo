package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.c5;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.publisher.MediationInfo;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.uq1;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j {
    public final d a;
    public final f b;
    public final uq1 c;
    public c5 d;

    public j(d dVar, f fVar, uq1 uq1Var) {
        dVar.getClass();
        this.a = dVar;
        this.b = fVar;
        this.c = uq1Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00df  */
    /* JADX WARN: Code duplicated, block: B:27:0x0101  */
    /* JADX WARN: Code duplicated, block: B:30:0x0111  */
    /* JADX WARN: Code duplicated, block: B:48:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x0206  */
    /* JADX WARN: Code duplicated, block: B:53:0x020b  */
    /* JADX WARN: Code duplicated, block: B:55:0x020f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0282  */
    /* JADX WARN: Code duplicated, block: B:60:0x0291  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x0310  */
    /* JADX WARN: Code duplicated, block: B:85:0x0325  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0310 -> B:84:0x0317). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.lang.String r31, com.moloco.sdk.publisher.MediationInfo r32, com.moloco.sdk.acm.recorder.b r33, boolean r34, kotlin.coroutines.jvm.internal.ContinuationImpl r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 878
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.init.j.a(java.lang.String, com.moloco.sdk.publisher.MediationInfo, com.moloco.sdk.acm.recorder.b, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0105  */
    /* JADX WARN: Code duplicated, block: B:36:0x010f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0113  */
    /* JADX WARN: Code duplicated, block: B:41:0x0129  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object b(String str, MediationInfo mediationInfo, com.moloco.sdk.acm.recorder.c cVar, ContinuationImpl continuationImpl) throws Throwable {
        l.a aVar;
        j jVar;
        String str2;
        com.moloco.sdk.acm.recorder.b bVar;
        MediationInfo mediationInfo2;
        j jVar2;
        n0 n0Var;
        if (continuationImpl instanceof l.a) {
            aVar = (l.a) continuationImpl;
            int i2 = aVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.g = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new l.a(this, continuationImpl);
            }
        } else {
            aVar = new l.a(this, continuationImpl);
        }
        l.a aVar2 = aVar;
        Object objS = aVar2.e;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar2.g;
        if (i3 == 0) {
            kotlin.b.b(objS);
            c5 c5Var = this.d;
            if (c5Var != null) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitService", "Returning current session init response", null, false, 12, null);
                return new c(new m0(c5Var), "in_memory");
            }
            a aVar3 = new a(str);
            aVar2.a = this;
            aVar2.b = str;
            aVar2.c = mediationInfo;
            aVar2.d = cVar;
            aVar2.g = 1;
            f fVar = this.b;
            objS = ki1.S(fVar.b, new h.d(cVar, aVar3, fVar, null), aVar2);
            if (objS != coroutine_suspended) {
                jVar = this;
                str2 = str;
                bVar = cVar;
                mediationInfo2 = mediationInfo;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            com.moloco.sdk.acm.recorder.b bVar2 = (com.moloco.sdk.acm.recorder.b) aVar2.d;
            MediationInfo mediationInfo3 = (MediationInfo) aVar2.c;
            String str3 = (String) aVar2.b;
            j jVar3 = (j) aVar2.a;
            kotlin.b.b(objS);
            bVar = bVar2;
            mediationInfo2 = mediationInfo3;
            str2 = str3;
            jVar = jVar3;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jVar2 = (j) aVar2.a;
            kotlin.b.b(objS);
        }
        n0Var = (n0) objS;
        if (n0Var instanceof m0) {
            jVar2.d = (c5) ((m0) n0Var).a;
        } else {
            if (n0Var instanceof l0) {
                l2c.g();
                return null;
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitService", "Fetching init response failed", null, false, 12, null);
        }
        return new c(n0Var, "network");
        c5 c5Var2 = (c5) objS;
        if (c5Var2 != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitService", "Returning cached init response", null, false, 12, null);
            jVar.d = c5Var2;
            ki1.C(jVar.c, null, null, new l.b(jVar, str2, mediationInfo2, bVar, null), 3);
            return new c(new m0(c5Var2), "cache");
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitService", "No cached response, fetching from server", null, false, 12, null);
        aVar2.a = jVar;
        aVar2.b = null;
        aVar2.c = null;
        aVar2.d = null;
        aVar2.g = 2;
        objS = jVar.a(str2, mediationInfo2, bVar, false, aVar2);
        if (objS != coroutine_suspended) {
            jVar2 = jVar;
            n0Var = (n0) objS;
            if (n0Var instanceof m0) {
                jVar2.d = (c5) ((m0) n0Var).a;
            } else {
                if (n0Var instanceof l0) {
                    l2c.g();
                    return null;
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitService", "Fetching init response failed", null, false, 12, null);
            }
            return new c(n0Var, "network");
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, MediationInfo mediationInfo, ContinuationImpl continuationImpl) throws Throwable {
        l.d dVar;
        com.moloco.sdk.acm.recorder.b bVar;
        com.moloco.sdk.acm.i iVar;
        if (continuationImpl instanceof l.d) {
            dVar = (l.d) continuationImpl;
            int i2 = dVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new l.d(this, continuationImpl);
            }
        } else {
            dVar = new l.d(this, continuationImpl);
        }
        Object obj = dVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dVar.e;
        if (i3 == 0) {
            kotlin.b.b(obj);
            com.moloco.sdk.acm.recorder.a aVar = com.moloco.sdk.acm.recorder.b.Companion;
            String name = mediationInfo.getName();
            aVar.getClass();
            com.moloco.sdk.acm.recorder.c cVarA = com.moloco.sdk.acm.recorder.a.a(name);
            com.moloco.sdk.acm.i iVarC = cVarA.c(com.moloco.sdk.internal.client_metrics_data.e.SDKPerformInitAttempt.c());
            dVar.a = cVarA;
            dVar.b = iVarC;
            dVar.e = 1;
            Object objB = b(str, mediationInfo, cVarA, dVar);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            bVar = cVarA;
            obj = objB;
            iVar = iVarC;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iVar = (com.moloco.sdk.acm.i) dVar.b;
            bVar = (com.moloco.sdk.acm.recorder.b) dVar.a;
            kotlin.b.b(obj);
        }
        c cVar = (c) obj;
        n0 n0Var = cVar.a;
        String str2 = cVar.b;
        if (n0Var instanceof l0) {
            com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKPerformInitAttempt.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar2.a(dVar3.c(), "failure");
            dVar2.a("state", str2);
            com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar;
            cVar2.a(dVar2);
            iVar.a(dVar3.c(), "failure");
            iVar.a("state", str2);
            cVar2.b(iVar);
        } else {
            if (!(n0Var instanceof m0)) {
                l2c.g();
                return null;
            }
            com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKPerformInitAttempt.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar4.a(dVar5.c(), "success");
            dVar4.a("state", str2);
            com.moloco.sdk.acm.recorder.c cVar3 = (com.moloco.sdk.acm.recorder.c) bVar;
            cVar3.a(dVar4);
            iVar.a(dVar5.c(), "success");
            iVar.a("state", str2);
            cVar3.b(iVar);
        }
        return cVar.a;
    }
}
