package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.publisher.MolocoAdError;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qub;
import defpackage.u82;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d0 {
    public final com.moloco.sdk.internal.ortb.d a;
    public final c0 b;

    public d0(com.moloco.sdk.internal.ortb.d dVar, c0 c0Var) {
        dVar.getClass();
        this.a = dVar;
        this.b = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        p.b bVar;
        if (continuationImpl instanceof p.b) {
            bVar = (p.b) continuationImpl;
            int i2 = bVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new p.b(this, continuationImpl);
            }
        } else {
            bVar = new p.b(this, continuationImpl);
        }
        Object objB = bVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bVar.e;
        if (i3 == 0) {
            kotlin.b.b(objB);
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BidLoader", jl5.h("parse() called with bidResponseJson: ", str2), false, 4, null);
            bVar.a = this;
            bVar.b = str;
            bVar.e = 1;
            objB = b(str2, bVar);
            if (objB != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.b.b(objB);
                return objB;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = (String) bVar.b;
        this = (d0) bVar.a;
        kotlin.b.b(objB);
        String str3 = (String) objB;
        if (str3 == null) {
            return new l0(com.moloco.sdk.internal.f0.b(str, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR, com.moloco.sdk.internal.o.BID_LOAD_ERROR_CANNOT_PROCESS_BID_RESPONSE, kotlin.collections.b.d()));
        }
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "BidLoader", "Processed the bidResponse, proceeding with parsing it.", null, false, 12, null);
        bVar.a = null;
        bVar.b = null;
        bVar.e = 2;
        Object objC = this.c(str3, str, bVar);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ContinuationImpl continuationImpl) throws Throwable {
        p.d dVar;
        if (continuationImpl instanceof p.d) {
            dVar = (p.d) continuationImpl;
            int i2 = dVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.d = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new p.d(this, continuationImpl);
            }
        } else {
            dVar = new p.d(this, continuationImpl);
        }
        Object objS = dVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dVar.d;
        if (i3 == 0) {
            kotlin.b.b(objS);
            dVar.a = str;
            dVar.d = 1;
            objS = ki1.S(ow2.a, new o.b(this.b, str, null), dVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) dVar.a;
            kotlin.b.b(objS);
        }
        String str2 = (String) objS;
        if (str2 == null) {
            return str;
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "BidLoader", "Found no pre-preprocessor for the current mediation. Returning the original bid response.", null, false, 12, null);
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        p.c cVar;
        String str3;
        Object objS;
        com.moloco.sdk.internal.o oVar;
        String strU;
        Map mapD;
        d0 d0Var = this;
        if (continuationImpl instanceof p.c) {
            cVar = (p.c) continuationImpl;
            int i2 = cVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.e = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new p.c(d0Var, continuationImpl);
            }
        } else {
            cVar = new p.c(d0Var, continuationImpl);
        }
        Object obj = cVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cVar.e;
        if (i3 == 0) {
            kotlin.b.b(obj);
            cVar.a = d0Var;
            str3 = str2;
            cVar.b = str3;
            cVar.e = 1;
            com.moloco.sdk.internal.ortb.d dVar = d0Var.a;
            dVar.getClass();
            pa2 pa2Var = ow2.a;
            objS = ki1.S(u82.b, new com.moloco.sdk.internal.ortb.c.a(dVar, str, null), cVar);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str4 = (String) cVar.b;
            d0 d0Var2 = (d0) cVar.a;
            kotlin.b.b(obj);
            str3 = str4;
            d0Var = d0Var2;
            objS = obj;
        }
        n0 n0Var = (n0) objS;
        if (!(n0Var instanceof l0)) {
            if (n0Var instanceof m0) {
                return new m0(((com.moloco.sdk.internal.ortb.model.k) ((com.moloco.sdk.internal.ortb.model.d0) ((m0) n0Var).a).a.get(0)).a.get(0));
            }
            l2c.g();
            return null;
        }
        Object obj2 = ((l0) n0Var).a;
        com.moloco.sdk.internal.ortb.c cVar2 = (com.moloco.sdk.internal.ortb.c) obj2;
        d0Var.getClass();
        if (cVar2 instanceof com.moloco.sdk.internal.ortb.a) {
            oVar = com.moloco.sdk.internal.o.BID_LOAD_ERROR_PARSE_INVALID_JSON;
        } else {
            if (!(cVar2 instanceof com.moloco.sdk.internal.ortb.b)) {
                l2c.g();
                return null;
            }
            oVar = com.moloco.sdk.internal.o.BID_LOAD_ERROR_PARSE_MISSING_REQUIRED_FIELD;
        }
        com.moloco.sdk.internal.ortb.a aVar = obj2 instanceof com.moloco.sdk.internal.ortb.a ? (com.moloco.sdk.internal.ortb.a) obj2 : null;
        Exception exc = aVar != null ? aVar.a : null;
        com.moloco.sdk.internal.ortb.b bVar = obj2 instanceof com.moloco.sdk.internal.ortb.b ? (com.moloco.sdk.internal.ortb.b) obj2 : null;
        List list = bVar != null ? bVar.a : null;
        if (list == null) {
            strU = "";
        } else {
            List list2 = !list.isEmpty() ? list : null;
            if (list2 != null) {
                strU = CollectionsKt.U(list2, ",", " missingFields=", null, null, 60);
            } else {
                strU = "";
            }
        }
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "BidLoader", "parseBidResponse failed to parse BID json string. subType=" + oVar + strU, exc, false, 8, null);
        MolocoAdError.ErrorType errorType = MolocoAdError.ErrorType.AD_BID_PARSE_ERROR;
        if (list == null) {
            mapD = kotlin.collections.b.d();
        } else {
            List list3 = !list.isEmpty() ? list : null;
            if (list3 == null || (mapD = qub.n("missing_fields", CollectionsKt.U(list3, ",", null, null, null, 62))) == null) {
                mapD = kotlin.collections.b.d();
            }
        }
        return new l0(com.moloco.sdk.internal.f0.b(str3, errorType, oVar, mapD));
    }
}
