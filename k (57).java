package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k {
    public final r a;
    public final o b;
    public final kotlinx.coroutines.sync.a c;

    public k(r rVar, o oVar) {
        rVar.getClass();
        this.a = rVar;
        this.b = oVar;
        this.c = rv.a();
    }

    public static void b(com.moloco.sdk.acm.i iVar, com.moloco.sdk.acm.recorder.b bVar, String str) {
        if (str == null) {
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenFetch.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar.a(dVar2.c(), "success");
            com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
            cVar.a(dVar);
            iVar.a(dVar2.c(), "success");
            cVar.b(iVar);
            return;
        }
        com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BidTokenFetch.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.Result;
        dVar3.a(dVar4.c(), "failure");
        com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
        dVar3.a(dVar5.c(), str);
        com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar;
        cVar2.a(dVar3);
        iVar.a(dVar4.c(), "failure");
        iVar.a(dVar5.c(), str);
        cVar2.b(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ca A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:14:0x0046, B:37:0x00e7, B:40:0x00ee, B:42:0x00f6, B:46:0x0127, B:43:0x010b, B:19:0x0067, B:31:0x00c0, B:33:0x00ca, B:27:0x009c), top: B:51:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:14:0x0046, B:37:0x00e7, B:40:0x00ee, B:42:0x00f6, B:46:0x0127, B:43:0x010b, B:19:0x0067, B:31:0x00c0, B:33:0x00ca, B:27:0x009c), top: B:51:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x010b A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:14:0x0046, B:37:0x00e7, B:40:0x00ee, B:42:0x00f6, B:46:0x0127, B:43:0x010b, B:19:0x0067, B:31:0x00c0, B:33:0x00ca, B:27:0x009c), top: B:51:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x010b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlinx.coroutines.sync.Mutex] */
    public final Object a(com.moloco.sdk.acm.recorder.b bVar, ContinuationImpl continuationImpl) {
        m.a aVar;
        com.moloco.sdk.acm.recorder.b bVar2;
        kotlinx.coroutines.sync.a aVar2;
        Mutex mutex;
        com.moloco.sdk.acm.i iVarC;
        com.moloco.sdk.acm.recorder.b bVar3;
        Mutex mutex2;
        j jVar;
        String str;
        String str2;
        Object objA;
        k kVar;
        com.moloco.sdk.acm.recorder.b bVar4;
        com.moloco.sdk.acm.i iVar;
        String str3;
        Mutex mutex3;
        String str4;
        String str5;
        k kVar2 = this;
        if (continuationImpl instanceof m.a) {
            aVar = (m.a) continuationImpl;
            int i2 = aVar.f1689h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.f1689h = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new m.a(kVar2, continuationImpl);
            }
        } else {
            aVar = new m.a(kVar2, continuationImpl);
        }
        Object obj = aVar.f;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r4 = aVar.f1689h;
        String str6 = "";
        try {
            if (r4 == 0) {
                kotlin.b.b(obj);
                aVar.a = kVar2;
                bVar2 = bVar;
                aVar.b = bVar2;
                aVar2 = kVar2.c;
                aVar.c = aVar2;
                aVar.f1689h = 1;
                if (aVar2.a(aVar) != coroutine_suspended) {
                }
                mutex = aVar2;
                return coroutine_suspended;
            }
            if (r4 == 1) {
                Mutex mutex4 = (Mutex) aVar.c;
                com.moloco.sdk.acm.recorder.b bVar5 = (com.moloco.sdk.acm.recorder.b) aVar.b;
                k kVar3 = (k) aVar.a;
                kotlin.b.b(obj);
                bVar2 = bVar5;
                mutex = mutex4;
                kVar2 = kVar3;
            } else {
                if (r4 == 2) {
                    com.moloco.sdk.acm.i iVar2 = (com.moloco.sdk.acm.i) aVar.d;
                    Mutex mutex5 = (Mutex) aVar.c;
                    bVar3 = (com.moloco.sdk.acm.recorder.b) aVar.b;
                    k kVar4 = (k) aVar.a;
                    kotlin.b.b(obj);
                    iVarC = iVar2;
                    kVar2 = kVar4;
                    mutex2 = mutex5;
                    jVar = (j) obj;
                    str = jVar.a;
                    if (str.length() > 0) {
                        String str7 = jVar.b;
                        e eVar = jVar.c;
                        o oVar = kVar2.b;
                        aVar.a = kVar2;
                        aVar.b = bVar3;
                        aVar.c = mutex2;
                        aVar.d = iVarC;
                        aVar.e = str;
                        aVar.f1689h = 3;
                        objA = oVar.a(bVar3, str7, eVar, aVar);
                        if (objA != coroutine_suspended) {
                            kVar = kVar2;
                            bVar4 = bVar3;
                            iVar = iVarC;
                            str3 = str;
                            mutex3 = mutex2;
                        }
                        mutex = aVar2;
                        return coroutine_suspended;
                    }
                    str2 = "server";
                    r4 = mutex2;
                    kVar2.getClass();
                    b(iVarC, bVar3, str2);
                    r4.b(null);
                    return str6;
                }
                if (r4 != 3) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str3 = (String) aVar.e;
                iVar = (com.moloco.sdk.acm.i) aVar.d;
                Mutex mutex6 = (Mutex) aVar.c;
                bVar4 = (com.moloco.sdk.acm.recorder.b) aVar.b;
                kVar = (k) aVar.a;
                kotlin.b.b(obj);
                objA = ((Result) obj).getValue();
                mutex3 = mutex6;
            }
            if (Result.m812isFailureimpl(objA)) {
                objA = "";
            }
            str4 = (String) objA;
            if (str4.length() == 0) {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                kVar.getClass();
                MolocoLogger.error$default(molocoLogger, "BidTokenServiceImpl", "CBT has error", null, false, 12, null);
                str5 = "client";
            } else {
                str6 = str3 + ':' + str4;
                str5 = null;
            }
            str2 = str5;
            kVar2 = kVar;
            iVarC = iVar;
            bVar3 = bVar4;
            r4 = mutex3;
            kVar2.getClass();
            b(iVarC, bVar3, str2);
            r4.b(null);
            return str6;
            mutex = aVar2;
            com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar2;
            iVarC = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.BidTokenFetch.c());
            r rVar = kVar2.a;
            aVar.a = kVar2;
            aVar.b = cVar;
            aVar.c = mutex;
            aVar.d = iVarC;
            aVar.f1689h = 2;
            Object objB = rVar.b(cVar, aVar);
            if (objB != coroutine_suspended) {
                bVar3 = cVar;
                obj = objB;
                mutex2 = mutex;
                jVar = (j) obj;
                str = jVar.a;
                if (str.length() > 0) {
                    String str8 = jVar.b;
                    e eVar2 = jVar.c;
                    o oVar2 = kVar2.b;
                    aVar.a = kVar2;
                    aVar.b = bVar3;
                    aVar.c = mutex2;
                    aVar.d = iVarC;
                    aVar.e = str;
                    aVar.f1689h = 3;
                    objA = oVar2.a(bVar3, str8, eVar2, aVar);
                    if (objA != coroutine_suspended) {
                        kVar = kVar2;
                        bVar4 = bVar3;
                        iVar = iVarC;
                        str3 = str;
                        mutex3 = mutex2;
                        if (Result.m812isFailureimpl(objA)) {
                            objA = "";
                        }
                        str4 = (String) objA;
                        if (str4.length() == 0) {
                            MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                            kVar.getClass();
                            MolocoLogger.error$default(molocoLogger2, "BidTokenServiceImpl", "CBT has error", null, false, 12, null);
                            str5 = "client";
                        } else {
                            str6 = str3 + ':' + str4;
                            str5 = null;
                        }
                        str2 = str5;
                        kVar2 = kVar;
                        iVarC = iVar;
                        bVar3 = bVar4;
                        r4 = mutex3;
                    }
                } else {
                    str2 = "server";
                    r4 = mutex2;
                }
                kVar2.getClass();
                b(iVarC, bVar3, str2);
                r4.b(null);
                return str6;
            }
            mutex = aVar2;
            return coroutine_suspended;
        } catch (Throwable th) {
            r4.b(null);
            throw th;
        }
    }
}
