package com.moloco.sdk.internal.ilrd;

import android.util.Base64;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.D$f;
import com.moloco.sdk.p3;
import com.moloco.sdk.q3;
import com.moloco.sdk.r3;
import com.moloco.sdk.s3;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import defpackage.b46;
import defpackage.c33;
import defpackage.d33;
import defpackage.ds5;
import defpackage.e92;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.rv;
import defpackage.u82;
import defpackage.uq1;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements e92 {
    public final uq1 a;
    public final String b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f c;
    public final long d;
    public final int e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.g f1625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.n f1626i;
    public final String j;
    public final String k;
    public final com.moloco.sdk.internal.services.d l;
    public final l m;
    public final l n;
    public final l o;
    public final kotlinx.coroutines.sync.a p;
    public f q;
    public final ArrayList r;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return com.moloco.sdk.internal.ilrd.b.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.a$c$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class C2839b {
        @NotNull
        public final KSerializer serializer() {
            return d.a;
        }
    }

    public a(uq1 uq1Var, String str, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar, long j, int i2, long j2, long j3, com.moloco.sdk.internal.services.g gVar, qr5 qr5Var, com.moloco.sdk.internal.services.n nVar, String str2, String str3, com.moloco.sdk.internal.services.d dVar) {
        l lVar = new l(uq1Var, gVar, "SessionInactiveScheduler");
        l lVar2 = new l(uq1Var, gVar, "SessionMaxLengthScheduler");
        l lVar3 = new l(uq1Var, gVar, "UploadIntervalScheduler");
        str.getClass();
        fVar.getClass();
        gVar.getClass();
        qr5Var.getClass();
        nVar.getClass();
        str2.getClass();
        str3.getClass();
        dVar.getClass();
        this.a = uq1Var;
        this.b = str;
        this.c = fVar;
        this.d = j;
        this.e = i2;
        this.f = j2;
        this.g = j3;
        this.f1625h = gVar;
        this.f1626i = nVar;
        this.j = str2;
        this.k = str3;
        this.l = dVar;
        this.m = lVar;
        this.n = lVar2;
        this.o = lVar3;
        this.p = rv.a();
        this.r = new ArrayList();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sbO = js1.o("ILRD repository initialized - url=", str, ", uploadInterval=");
        sbO.append((Object) d33.l(j2));
        sbO.append(", maxBatchSize=");
        sbO.append(i2);
        sbO.append(", sessionExpiry=");
        sbO.append((Object) d33.l(j));
        sbO.append(", maxSessionLength=");
        sbO.append((Object) d33.l(j3));
        MolocoLogger.info$default(molocoLogger, "IlrdEventsRepository", sbO.toString(), null, false, 12, null);
        pa2 pa2Var = ow2.a;
        ki1.C(uq1Var, b46.a.e, null, new IlrdEventsRepository$a(qr5Var, this, null), 2);
        ki1.C(uq1Var, null, null, new IlrdEventsRepository$b(this, null), 3);
    }

    public static final q3 a(a aVar, j jVar) {
        aVar.getClass();
        p3 p3VarE = q3.e();
        p3VarE.a(UUID.randomUUID().toString());
        f fVar = aVar.q;
        if (fVar != null) {
            p3VarE.c(fVar.c());
            c33 c33Var = d33.b;
            aVar.f1625h.getClass();
            long jQ0 = rv.q0(System.currentTimeMillis() - fVar.d, DurationUnit.MILLISECONDS);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Event created: sessionId=" + fVar.c() + ", sessionAge=" + ((Object) d33.l(jQ0)), null, false, 12, null);
        }
        if (jVar instanceof i) {
            p3VarE.b(((i) jVar).a);
            return (q3) p3VarE.build();
        }
        l2c.g();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x0103  */
    /* JADX WARN: Code duplicated, block: B:44:0x0124  */
    /* JADX WARN: Code duplicated, block: B:46:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x015a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x01da  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0203 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x003f, B:61:0x01e5, B:62:0x01fd, B:64:0x0203, B:66:0x0218, B:67:0x021c, B:69:0x0222, B:70:0x0255), top: B:78:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0222 A[Catch: Exception -> 0x0044, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x003f, B:61:0x01e5, B:62:0x01fd, B:64:0x0203, B:66:0x0218, B:67:0x021c, B:69:0x0222, B:70:0x0255), top: B:78:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0255 A[Catch: Exception -> 0x0044, TRY_LEAVE, TryCatch #0 {Exception -> 0x0044, blocks: (B:14:0x003f, B:61:0x01e5, B:62:0x01fd, B:64:0x0203, B:66:0x0218, B:67:0x021c, B:69:0x0222, B:70:0x0255), top: B:78:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0222, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0255, please report this as an issue */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.moloco.sdk.internal.ilrd.a, int] */
    public static final Object b(a aVar, ContinuationImpl continuationImpl) throws Throwable {
        IlrdEventsRepository$e ilrdEventsRepository$e;
        String str;
        com.moloco.sdk.internal.services.d dVar;
        f fVar;
        long j;
        com.moloco.sdk.internal.services.d dVar2;
        long jCurrentTimeMillis;
        DurationUnit durationUnit;
        long jQ0;
        long j2;
        Object objS;
        a aVar2;
        f fVar2;
        String str2;
        ArrayList arrayList;
        com.moloco.sdk.internal.services.d dVar3;
        a aVar3 = aVar;
        aVar3.getClass();
        if (continuationImpl instanceof IlrdEventsRepository$e) {
            ilrdEventsRepository$e = (IlrdEventsRepository$e) continuationImpl;
            int i2 = ilrdEventsRepository$e.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ilrdEventsRepository$e.e = i2 - Integer.MIN_VALUE;
            } else {
                ilrdEventsRepository$e = new IlrdEventsRepository$e(aVar3, continuationImpl);
            }
        } else {
            ilrdEventsRepository$e = new IlrdEventsRepository$e(aVar3, continuationImpl);
        }
        Object objS2 = ilrdEventsRepository$e.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        ?? r4 = ilrdEventsRepository$e.e;
        try {
            switch (r4) {
                case 0:
                    kotlin.b.b(objS2);
                    com.moloco.sdk.internal.services.d dVar4 = aVar3.l;
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.e = 1;
                    dVar4.getClass();
                    pa2 pa2Var = ow2.a;
                    objS2 = ki1.S(u82.b, new D$f(dVar4, "ilrd_session_store", null), ilrdEventsRepository$e);
                    if (objS2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) objS2;
                    if (str == null) {
                        return Unit.a;
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Existing session found: ".concat(str), null, false, 12, null);
                    dVar = aVar3.l;
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = str;
                    ilrdEventsRepository$e.e = 2;
                    if (dVar.b("ilrd_session_store", ilrdEventsRepository$e) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pa2 pa2Var2 = ow2.a;
                    IlrdEventsRepository$f ilrdEventsRepository$f = new IlrdEventsRepository$f(aVar3, str, null);
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = null;
                    ilrdEventsRepository$e.e = 3;
                    objS2 = ki1.S(pa2Var2, ilrdEventsRepository$f, ilrdEventsRepository$e);
                    if (objS2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fVar = (f) objS2;
                    com.moloco.sdk.internal.services.g gVar = aVar3.f1625h;
                    j = aVar3.g;
                    dVar2 = aVar3.l;
                    gVar.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    c33 c33Var = d33.b;
                    long j3 = jCurrentTimeMillis - fVar.d;
                    durationUnit = DurationUnit.MILLISECONDS;
                    jQ0 = rv.q0(j3, durationUnit);
                    j2 = fVar.b().a;
                    if (d33.d(jQ0, j) > 0) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded maximum length.", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 4;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    if (j2 > 0 && jCurrentTimeMillis - j2 > d33.f(aVar3.d)) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded inactivity timeout", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 5;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    long jQ1 = rv.q0(jCurrentTimeMillis - fVar.d, durationUnit);
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "ILRD session restored successfully - sessionId=" + fVar.c() + ", age=" + ((Object) d33.l(jQ1)) + ", impressions=" + fVar.b(), null, false, 12, null);
                    aVar3.q = fVar;
                    aVar3.o.a(aVar3.f, new IlrdEventsRepository$i(aVar3, null));
                    aVar3.n.a(d33.i(j, d33.m(jQ0)), new IlrdEventsRepository$h(aVar3, null));
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = fVar;
                    ilrdEventsRepository$e.e = 6;
                    dVar2.getClass();
                    pa2 pa2Var3 = ow2.a;
                    objS = ki1.S(u82.b, new D$f(dVar2, "ilrd_events_store", null), ilrdEventsRepository$e);
                    if (objS == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aVar2 = aVar3;
                    fVar2 = fVar;
                    objS2 = objS;
                    str2 = (String) objS2;
                    if (str2 != null) {
                        List eventsList = s3.h(Base64.decode(str2, 0)).getEventsList();
                        eventsList.getClass();
                        arrayList = new ArrayList();
                        for (Object obj : eventsList) {
                            if (Intrinsics.b(((q3) obj).getSessionId(), fVar2.c())) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "No pending ILRD events matched restored sessionId=" + fVar2.c() + "; clearing persisted events", null, false, 12, null);
                            dVar3 = aVar2.l;
                            ilrdEventsRepository$e.a = aVar2;
                            ilrdEventsRepository$e.b = null;
                            ilrdEventsRepository$e.e = 7;
                            if (dVar3.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            aVar2.r.addAll(arrayList);
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Restored " + arrayList.size() + " pending ILRD events for sessionId=" + fVar2.c(), null, false, 12, null);
                        }
                    }
                    return Unit.a;
                case 1:
                    aVar3 = (a) ilrdEventsRepository$e.a;
                    kotlin.b.b(objS2);
                    str = (String) objS2;
                    if (str == null) {
                        return Unit.a;
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Existing session found: ".concat(str), null, false, 12, null);
                    dVar = aVar3.l;
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = str;
                    ilrdEventsRepository$e.e = 2;
                    if (dVar.b("ilrd_session_store", ilrdEventsRepository$e) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pa2 pa2Var4 = ow2.a;
                    IlrdEventsRepository$f ilrdEventsRepository$f2 = new IlrdEventsRepository$f(aVar3, str, null);
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = null;
                    ilrdEventsRepository$e.e = 3;
                    objS2 = ki1.S(pa2Var4, ilrdEventsRepository$f2, ilrdEventsRepository$e);
                    if (objS2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fVar = (f) objS2;
                    com.moloco.sdk.internal.services.g gVar2 = aVar3.f1625h;
                    j = aVar3.g;
                    dVar2 = aVar3.l;
                    gVar2.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    c33 c33Var2 = d33.b;
                    long j4 = jCurrentTimeMillis - fVar.d;
                    durationUnit = DurationUnit.MILLISECONDS;
                    jQ0 = rv.q0(j4, durationUnit);
                    j2 = fVar.b().a;
                    if (d33.d(jQ0, j) > 0) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded maximum length.", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 4;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    if (j2 > 0) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded inactivity timeout", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 5;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    long jQ2 = rv.q0(jCurrentTimeMillis - fVar.d, durationUnit);
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "ILRD session restored successfully - sessionId=" + fVar.c() + ", age=" + ((Object) d33.l(jQ2)) + ", impressions=" + fVar.b(), null, false, 12, null);
                    aVar3.q = fVar;
                    aVar3.o.a(aVar3.f, new IlrdEventsRepository$i(aVar3, null));
                    aVar3.n.a(d33.i(j, d33.m(jQ0)), new IlrdEventsRepository$h(aVar3, null));
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = fVar;
                    ilrdEventsRepository$e.e = 6;
                    dVar2.getClass();
                    pa2 pa2Var5 = ow2.a;
                    objS = ki1.S(u82.b, new D$f(dVar2, "ilrd_events_store", null), ilrdEventsRepository$e);
                    if (objS == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aVar2 = aVar3;
                    fVar2 = fVar;
                    objS2 = objS;
                    str2 = (String) objS2;
                    if (str2 != null) {
                        List eventsList2 = s3.h(Base64.decode(str2, 0)).getEventsList();
                        eventsList2.getClass();
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (Intrinsics.b(((q3) obj).getSessionId(), fVar2.c())) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            aVar2.r.addAll(arrayList);
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Restored " + arrayList.size() + " pending ILRD events for sessionId=" + fVar2.c(), null, false, 12, null);
                        } else {
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "No pending ILRD events matched restored sessionId=" + fVar2.c() + "; clearing persisted events", null, false, 12, null);
                            dVar3 = aVar2.l;
                            ilrdEventsRepository$e.a = aVar2;
                            ilrdEventsRepository$e.b = null;
                            ilrdEventsRepository$e.e = 7;
                            if (dVar3.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.a;
                case 2:
                    String str3 = (String) ilrdEventsRepository$e.b;
                    a aVar4 = (a) ilrdEventsRepository$e.a;
                    kotlin.b.b(objS2);
                    str = str3;
                    aVar3 = aVar4;
                    pa2 pa2Var6 = ow2.a;
                    IlrdEventsRepository$f ilrdEventsRepository$f3 = new IlrdEventsRepository$f(aVar3, str, null);
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = null;
                    ilrdEventsRepository$e.e = 3;
                    objS2 = ki1.S(pa2Var6, ilrdEventsRepository$f3, ilrdEventsRepository$e);
                    if (objS2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fVar = (f) objS2;
                    com.moloco.sdk.internal.services.g gVar3 = aVar3.f1625h;
                    j = aVar3.g;
                    dVar2 = aVar3.l;
                    gVar3.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    c33 c33Var3 = d33.b;
                    long j5 = jCurrentTimeMillis - fVar.d;
                    durationUnit = DurationUnit.MILLISECONDS;
                    jQ0 = rv.q0(j5, durationUnit);
                    j2 = fVar.b().a;
                    if (d33.d(jQ0, j) > 0) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded maximum length.", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 4;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    if (j2 > 0) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded inactivity timeout", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 5;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    long jQ3 = rv.q0(jCurrentTimeMillis - fVar.d, durationUnit);
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "ILRD session restored successfully - sessionId=" + fVar.c() + ", age=" + ((Object) d33.l(jQ3)) + ", impressions=" + fVar.b(), null, false, 12, null);
                    aVar3.q = fVar;
                    aVar3.o.a(aVar3.f, new IlrdEventsRepository$i(aVar3, null));
                    aVar3.n.a(d33.i(j, d33.m(jQ0)), new IlrdEventsRepository$h(aVar3, null));
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = fVar;
                    ilrdEventsRepository$e.e = 6;
                    dVar2.getClass();
                    pa2 pa2Var7 = ow2.a;
                    objS = ki1.S(u82.b, new D$f(dVar2, "ilrd_events_store", null), ilrdEventsRepository$e);
                    if (objS == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aVar2 = aVar3;
                    fVar2 = fVar;
                    objS2 = objS;
                    str2 = (String) objS2;
                    if (str2 != null) {
                        List eventsList3 = s3.h(Base64.decode(str2, 0)).getEventsList();
                        eventsList3.getClass();
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (Intrinsics.b(((q3) obj).getSessionId(), fVar2.c())) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            aVar2.r.addAll(arrayList);
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Restored " + arrayList.size() + " pending ILRD events for sessionId=" + fVar2.c(), null, false, 12, null);
                        } else {
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "No pending ILRD events matched restored sessionId=" + fVar2.c() + "; clearing persisted events", null, false, 12, null);
                            dVar3 = aVar2.l;
                            ilrdEventsRepository$e.a = aVar2;
                            ilrdEventsRepository$e.b = null;
                            ilrdEventsRepository$e.e = 7;
                            if (dVar3.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.a;
                case 3:
                    aVar3 = (a) ilrdEventsRepository$e.a;
                    kotlin.b.b(objS2);
                    fVar = (f) objS2;
                    com.moloco.sdk.internal.services.g gVar4 = aVar3.f1625h;
                    j = aVar3.g;
                    dVar2 = aVar3.l;
                    gVar4.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    c33 c33Var4 = d33.b;
                    long j6 = jCurrentTimeMillis - fVar.d;
                    durationUnit = DurationUnit.MILLISECONDS;
                    jQ0 = rv.q0(j6, durationUnit);
                    j2 = fVar.b().a;
                    if (d33.d(jQ0, j) > 0) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded maximum length.", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 4;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    if (j2 > 0) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Discarding restored session - exceeded inactivity timeout", null, false, 12, null);
                        ilrdEventsRepository$e.a = null;
                        ilrdEventsRepository$e.e = 5;
                        if (dVar2.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    long jQ4 = rv.q0(jCurrentTimeMillis - fVar.d, durationUnit);
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "ILRD session restored successfully - sessionId=" + fVar.c() + ", age=" + ((Object) d33.l(jQ4)) + ", impressions=" + fVar.b(), null, false, 12, null);
                    aVar3.q = fVar;
                    aVar3.o.a(aVar3.f, new IlrdEventsRepository$i(aVar3, null));
                    aVar3.n.a(d33.i(j, d33.m(jQ0)), new IlrdEventsRepository$h(aVar3, null));
                    ilrdEventsRepository$e.a = aVar3;
                    ilrdEventsRepository$e.b = fVar;
                    ilrdEventsRepository$e.e = 6;
                    dVar2.getClass();
                    pa2 pa2Var8 = ow2.a;
                    objS = ki1.S(u82.b, new D$f(dVar2, "ilrd_events_store", null), ilrdEventsRepository$e);
                    if (objS == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aVar2 = aVar3;
                    fVar2 = fVar;
                    objS2 = objS;
                    str2 = (String) objS2;
                    if (str2 != null) {
                        List eventsList4 = s3.h(Base64.decode(str2, 0)).getEventsList();
                        eventsList4.getClass();
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (Intrinsics.b(((q3) obj).getSessionId(), fVar2.c())) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            aVar2.r.addAll(arrayList);
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Restored " + arrayList.size() + " pending ILRD events for sessionId=" + fVar2.c(), null, false, 12, null);
                        } else {
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "No pending ILRD events matched restored sessionId=" + fVar2.c() + "; clearing persisted events", null, false, 12, null);
                            dVar3 = aVar2.l;
                            ilrdEventsRepository$e.a = aVar2;
                            ilrdEventsRepository$e.b = null;
                            ilrdEventsRepository$e.e = 7;
                            if (dVar3.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.a;
                case 4:
                    kotlin.b.b(objS2);
                    return Unit.a;
                case 5:
                    kotlin.b.b(objS2);
                    return Unit.a;
                case 6:
                    fVar2 = (f) ilrdEventsRepository$e.b;
                    aVar2 = (a) ilrdEventsRepository$e.a;
                    kotlin.b.b(objS2);
                    str2 = (String) objS2;
                    if (str2 != null) {
                        List eventsList5 = s3.h(Base64.decode(str2, 0)).getEventsList();
                        eventsList5.getClass();
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (Intrinsics.b(((q3) obj).getSessionId(), fVar2.c())) {
                                arrayList.add(obj);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            aVar2.r.addAll(arrayList);
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Restored " + arrayList.size() + " pending ILRD events for sessionId=" + fVar2.c(), null, false, 12, null);
                        } else {
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "No pending ILRD events matched restored sessionId=" + fVar2.c() + "; clearing persisted events", null, false, 12, null);
                            dVar3 = aVar2.l;
                            ilrdEventsRepository$e.a = aVar2;
                            ilrdEventsRepository$e.b = null;
                            ilrdEventsRepository$e.e = 7;
                            if (dVar3.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.a;
                case 7:
                    kotlin.b.b(objS2);
                    return Unit.a;
                case 8:
                    kotlin.b.b(objS2);
                    return Unit.a;
                default:
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Failed to restore persisted ILRD events", e, false, 8, null);
            com.moloco.sdk.internal.services.d dVar5 = r4.l;
            ilrdEventsRepository$e.a = null;
            ilrdEventsRepository$e.b = null;
            ilrdEventsRepository$e.e = 8;
            if (dVar5.b("ilrd_events_store", ilrdEventsRepository$e) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object d(a aVar, ContinuationImpl continuationImpl) throws Throwable {
        IlrdEventsRepository$k ilrdEventsRepository$k;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        a aVar2;
        byte[] bArr;
        aVar.getClass();
        if (continuationImpl instanceof IlrdEventsRepository$k) {
            ilrdEventsRepository$k = (IlrdEventsRepository$k) continuationImpl;
            int i2 = ilrdEventsRepository$k.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ilrdEventsRepository$k.f = i2 - Integer.MIN_VALUE;
            } else {
                ilrdEventsRepository$k = new IlrdEventsRepository$k(aVar, continuationImpl);
            }
        } else {
            ilrdEventsRepository$k = new IlrdEventsRepository$k(aVar, continuationImpl);
        }
        Object obj = ilrdEventsRepository$k.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = ilrdEventsRepository$k.f;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                aVar.o.a(aVar.f, new IlrdEventsRepository$i(aVar, null));
                mutex = aVar.p;
                ilrdEventsRepository$k.a = aVar;
                ilrdEventsRepository$k.b = mutex;
                ilrdEventsRepository$k.f = 1;
                if (mutex.a(ilrdEventsRepository$k) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bArr = (byte[]) ilrdEventsRepository$k.c;
                mutex2 = (Mutex) ilrdEventsRepository$k.b;
                aVar2 = (a) ilrdEventsRepository$k.a;
                try {
                    kotlin.b.b(obj);
                    mutex2.b(null);
                    if (bArr != null) {
                        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar = aVar2.c;
                        String str = aVar2.b;
                        ContentType.Application.a.getClass();
                        fVar.a(str, bArr, ContentType.Application.d, "gzip");
                    }
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.b(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) ilrdEventsRepository$k.b;
            a aVar3 = (a) ilrdEventsRepository$k.a;
            kotlin.b.b(obj);
            mutex = mutex3;
            aVar = aVar3;
            ArrayList arrayList = aVar.r;
            if (!arrayList.isEmpty()) {
                r3 r3VarG = s3.g();
                r3VarG.c();
                r3VarG.e(aVar.j);
                r3VarG.d(aVar.k);
                c0 c0VarA = ((com.moloco.sdk.internal.services.o) aVar.f1626i).a();
                com.moloco.sdk.internal.services.l lVar = c0VarA instanceof com.moloco.sdk.internal.services.l ? (com.moloco.sdk.internal.services.l) c0VarA : null;
                if (lVar != null) {
                    r3VarG.b(lVar.a);
                }
                r3VarG.a(arrayList);
                s3 s3Var = (s3) r3VarG.build();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Ilrd request created now sending it with " + s3Var.getEventsList().size() + " events", null, false, 12, null);
                byte[] byteArray = s3Var.toByteArray();
                byteArray.getClass();
                byte[] bArrH = com.facebook.l.h(byteArray);
                arrayList.clear();
                com.moloco.sdk.internal.services.d dVar = aVar.l;
                ilrdEventsRepository$k.a = aVar;
                ilrdEventsRepository$k.b = mutex;
                ilrdEventsRepository$k.c = bArrH;
                ilrdEventsRepository$k.f = 2;
                if (dVar.b("ilrd_events_store", ilrdEventsRepository$k) != coroutine_suspended) {
                    aVar2 = aVar;
                    bArr = bArrH;
                    mutex2 = mutex;
                }
                return coroutine_suspended;
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Request for sendEvent came, but event list is empty. Returning", null, false, 12, null);
            aVar2 = aVar;
            mutex2 = mutex;
            bArr = null;
            mutex2.b(null);
            if (bArr != null) {
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar2 = aVar2.c;
                String str2 = aVar2.b;
                ContentType.Application.a.getClass();
                fVar2.a(str2, bArr, ContentType.Application.d, "gzip");
            }
            return Unit.a;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.b(null);
            throw th;
        }
    }

    public final void c() {
        f fVar = this.q;
        long j = this.g;
        com.moloco.sdk.internal.services.g gVar = this.f1625h;
        if (fVar != null && !fVar.f) {
            c33 c33Var = d33.b;
            gVar.getClass();
            long jQ0 = rv.q0(System.currentTimeMillis() - fVar.d, DurationUnit.MILLISECONDS);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "Session validation - age: " + ((Object) d33.l(jQ0)) + ", limit: " + ((Object) d33.l(j)), null, false, 12, null);
            return;
        }
        f fVar2 = new f(gVar, null);
        this.q = fVar2;
        this.n.a(j, new IlrdEventsRepository$h(this, null));
        IlrdEventsRepository$i ilrdEventsRepository$i = new IlrdEventsRepository$i(this, null);
        l lVar = this.o;
        long j2 = this.f;
        lVar.a(j2, ilrdEventsRepository$i);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "New session started: sessionId=" + fVar2.c() + ", maxBatch=" + this.e + ", uploadInterval=" + ((Object) d33.l(j2)) + ", sessionExp=" + ((Object) d33.l(this.d)) + ", maxLength=" + ((Object) d33.l(j)), null, false, 12, null);
    }

    @Override // defpackage.e92
    public final void onPause(ds5 ds5Var) {
        ds5Var.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdEventsRepository", "onPause called, sending events", null, false, 12, null);
        ki1.C(this.a, null, null, new IlrdEventsRepository$j(this, null), 3);
    }
}
