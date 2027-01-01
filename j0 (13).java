package com.moloco.sdk.internal.publisher;

import android.net.Uri;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.c5;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.t5;
import com.moloco.sdk.u5;
import com.moloco.sdk.v5;
import defpackage.abc;
import defpackage.gn8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import io.ktor.http.ContentType;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j0 {
    public static final MolocoInitStatus f;
    public static final MolocoInitStatus g;
    public final com.moloco.sdk.internal.services.g a;
    public final kotlinx.coroutines.flow.f0 b;
    public final gn8 c;
    public c5 d;
    public final kotlinx.coroutines.flow.f0 e;

    static {
        Initialization initialization = Initialization.SUCCESS;
        f = new MolocoInitStatus(initialization, "Already Initialized");
        g = new MolocoInitStatus(initialization, "Initialized");
    }

    public j0(com.moloco.sdk.internal.services.g gVar) {
        gVar.getClass();
        this.a = gVar;
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(null);
        this.b = f0VarD;
        this.c = new gn8(f0VarD);
        this.e = abc.d(null);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0109  */
    /* JADX WARN: Code duplicated, block: B:34:0x0116  */
    /* JADX WARN: Code duplicated, block: B:35:0x0154  */
    /* JADX WARN: Code duplicated, block: B:37:0x0158  */
    /* JADX WARN: Code duplicated, block: B:38:0x0196  */
    /* JADX WARN: Code duplicated, block: B:54:0x026a  */
    /* JADX WARN: Code duplicated, block: B:57:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x02b7 A[Catch: all -> 0x02d0, TRY_LEAVE, TryCatch #0 {, blocks: (B:58:0x02b3, B:60:0x02b7), top: B:75:0x02b3 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final Object a(j0 j0Var, n0 n0Var, long j, com.moloco.sdk.internal.services.init.k kVar, com.moloco.sdk.acm.recorder.b bVar, com.moloco.sdk.acm.i iVar, ContinuationImpl continuationImpl) {
        x.d dVar;
        j0 j0Var2;
        c5 c5Var;
        long j2;
        com.moloco.sdk.acm.i iVar2;
        com.moloco.sdk.internal.services.init.i iVar3;
        n0 n0Var2;
        com.moloco.sdk.acm.recorder.b bVar2;
        com.moloco.sdk.acm.i iVar4;
        com.moloco.sdk.internal.services.init.i iVar5;
        c5 c5Var2;
        com.moloco.sdk.acm.i iVar6;
        com.moloco.sdk.acm.recorder.b bVar3;
        j0 j0Var3;
        com.moloco.sdk.service_locator.f fVar;
        com.moloco.sdk.internal.i iVar7;
        n0 n0Var3 = n0Var;
        long j3 = j;
        com.moloco.sdk.internal.services.init.k kVar2 = kVar;
        com.moloco.sdk.acm.recorder.b bVar4 = bVar;
        com.moloco.sdk.acm.i iVar8 = iVar;
        j0Var.getClass();
        if (continuationImpl instanceof x.d) {
            dVar = (x.d) continuationImpl;
            int i2 = dVar.f1683i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.f1683i = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new x.d(j0Var, continuationImpl);
            }
        } else {
            dVar = new x.d(j0Var, continuationImpl);
        }
        Object obj = dVar.g;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dVar.f1683i;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (n0Var3 instanceof l0) {
                kotlinx.coroutines.flow.f0 f0Var = j0Var.b;
                Initialization initialization = Initialization.FAILURE;
                dVar.a = n0Var3;
                dVar.b = kVar2;
                dVar.c = bVar4;
                dVar.d = iVar8;
                dVar.f = j3;
                dVar.f1683i = 1;
                f0Var.j(initialization);
                if (Unit.a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "sdk init failed", null, false, 12, null);
                iVar3 = (com.moloco.sdk.internal.services.init.i) ((l0) n0Var3).a;
                dVar.a = n0Var3;
                dVar.b = bVar4;
                dVar.c = iVar8;
                dVar.d = null;
                dVar.f1683i = 2;
                if (((com.moloco.sdk.internal.services.init.m) kVar2).a(iVar3, j3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                n0Var2 = n0Var3;
                bVar2 = bVar4;
                iVar4 = iVar8;
                iVar5 = (com.moloco.sdk.internal.services.init.i) ((l0) n0Var2).a;
                if (iVar5 instanceof com.moloco.sdk.internal.services.init.g) {
                    com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                    com.moloco.sdk.internal.services.init.g gVar = (com.moloco.sdk.internal.services.init.g) iVar5;
                    dVar2.a(dVar3.c(), gVar.a.name());
                    com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar2;
                    cVar.a(dVar2);
                    iVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                    iVar4.a(dVar3.c(), gVar.a.name());
                    cVar.b(iVar4);
                } else {
                    if (!(iVar5 instanceof com.moloco.sdk.internal.services.init.h)) {
                        l2c.g();
                        return null;
                    }
                    com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar5 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                    com.moloco.sdk.internal.services.init.h hVar = (com.moloco.sdk.internal.services.init.h) iVar5;
                    dVar4.a(dVar5.c(), String.valueOf(hVar.a));
                    com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) bVar2;
                    cVar2.a(dVar4);
                    iVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                    iVar4.a(dVar5.c(), String.valueOf(hVar.a));
                    cVar2.b(iVar4);
                }
            } else {
                if (!(n0Var3 instanceof m0)) {
                    l2c.g();
                    return null;
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "sdk init success", null, false, 12, null);
                c5 c5Var3 = (c5) ((m0) n0Var3).a;
                j0Var.d = c5Var3;
                kotlinx.coroutines.flow.f0 f0Var2 = j0Var.b;
                Initialization initialization2 = Initialization.SUCCESS;
                dVar.a = j0Var;
                dVar.b = kVar2;
                dVar.c = bVar4;
                dVar.d = iVar8;
                dVar.e = c5Var3;
                dVar.f = j3;
                dVar.f1683i = 3;
                f0Var2.j(initialization2);
                if (Unit.a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j0Var2 = j0Var;
                c5Var = c5Var3;
                j2 = j3;
                iVar2 = iVar8;
                dVar.a = j0Var2;
                dVar.b = bVar4;
                dVar.c = iVar2;
                dVar.d = c5Var;
                dVar.e = null;
                dVar.f1683i = 4;
                com.moloco.sdk.internal.services.init.m mVar = (com.moloco.sdk.internal.services.init.m) kVar2;
                mVar.getClass();
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Reporting InitTracking success", false, 4, null);
                Uri uriBuild = Uri.parse(BuildConfig.MOLOCO_ENDPOINT_INIT_TRACKING).buildUpon().build();
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c cVar3 = mVar.a;
                String string = uriBuild.toString();
                string.getClass();
                u5 u5VarE = v5.e();
                u5VarE.b(j2);
                u5VarE.c((t5) t5.b().build());
                byte[] byteArray = ((v5) u5VarE.build()).toByteArray();
                byteArray.getClass();
                ContentType.Application.a.getClass();
                cVar3.a(string, byteArray, ContentType.Application.d, null);
                if (Unit.a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c5Var2 = c5Var;
                iVar6 = iVar2;
                bVar3 = bVar4;
                j0Var3 = j0Var2;
                com.moloco.sdk.acm.d dVar6 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitSuccess.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar7 = com.moloco.sdk.internal.client_metrics_data.d.Country;
                String strC = dVar7.c();
                String strC2 = c5Var2.c();
                strC2.getClass();
                dVar6.a(strC, strC2);
                com.moloco.sdk.acm.recorder.c cVar4 = (com.moloco.sdk.acm.recorder.c) bVar3;
                cVar4.a(dVar6);
                iVar6.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "success");
                String strC3 = dVar7.c();
                String strC4 = c5Var2.c();
                strC4.getClass();
                iVar6.a(strC3, strC4);
                cVar4.b(iVar6);
                kotlinx.coroutines.flow.f0 f0Var3 = j0Var3.e;
                fVar = com.moloco.sdk.service_locator.f.a;
                iVar7 = com.moloco.sdk.service_locator.f.b;
                if (iVar7 == null) {
                    synchronized (fVar) {
                        iVar7 = com.moloco.sdk.service_locator.f.b;
                        if (iVar7 == null) {
                            iVar7 = new com.moloco.sdk.internal.i(c5Var2, com.moloco.sdk.service_locator.l.a(), new com.moloco.sdk.internal.services.x(com.moloco.sdk.service_locator.h.a(), com.moloco.sdk.service_locator.l.a()));
                            com.moloco.sdk.service_locator.f.b = iVar7;
                        }
                    }
                }
                dVar.a = null;
                dVar.b = null;
                dVar.c = null;
                dVar.d = null;
                dVar.f1683i = 5;
                f0Var3.getClass();
                f0Var3.k(null, iVar7);
                if (Unit.a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i3 == 1) {
            long j4 = dVar.f;
            com.moloco.sdk.acm.i iVar9 = (com.moloco.sdk.acm.i) dVar.d;
            com.moloco.sdk.acm.recorder.b bVar5 = (com.moloco.sdk.acm.recorder.b) dVar.c;
            kVar2 = (com.moloco.sdk.internal.services.init.k) dVar.b;
            n0 n0Var4 = (n0) dVar.a;
            kotlin.b.b(obj);
            iVar8 = iVar9;
            bVar4 = bVar5;
            j3 = j4;
            n0Var3 = n0Var4;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "sdk init failed", null, false, 12, null);
            iVar3 = (com.moloco.sdk.internal.services.init.i) ((l0) n0Var3).a;
            dVar.a = n0Var3;
            dVar.b = bVar4;
            dVar.c = iVar8;
            dVar.d = null;
            dVar.f1683i = 2;
            if (((com.moloco.sdk.internal.services.init.m) kVar2).a(iVar3, j3) == coroutine_suspended) {
                return coroutine_suspended;
            }
            n0Var2 = n0Var3;
            bVar2 = bVar4;
            iVar4 = iVar8;
            iVar5 = (com.moloco.sdk.internal.services.init.i) ((l0) n0Var2).a;
            if (iVar5 instanceof com.moloco.sdk.internal.services.init.g) {
                com.moloco.sdk.acm.d dVar8 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar9 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                com.moloco.sdk.internal.services.init.g gVar2 = (com.moloco.sdk.internal.services.init.g) iVar5;
                dVar8.a(dVar9.c(), gVar2.a.name());
                com.moloco.sdk.acm.recorder.c cVar5 = (com.moloco.sdk.acm.recorder.c) bVar2;
                cVar5.a(dVar8);
                iVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                iVar4.a(dVar9.c(), gVar2.a.name());
                cVar5.b(iVar4);
            } else {
                if (!(iVar5 instanceof com.moloco.sdk.internal.services.init.h)) {
                    l2c.g();
                    return null;
                }
                com.moloco.sdk.acm.d dVar10 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar11 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                com.moloco.sdk.internal.services.init.h hVar2 = (com.moloco.sdk.internal.services.init.h) iVar5;
                dVar10.a(dVar11.c(), String.valueOf(hVar2.a));
                com.moloco.sdk.acm.recorder.c cVar6 = (com.moloco.sdk.acm.recorder.c) bVar2;
                cVar6.a(dVar10);
                iVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                iVar4.a(dVar11.c(), String.valueOf(hVar2.a));
                cVar6.b(iVar4);
            }
        } else if (i3 == 2) {
            iVar4 = (com.moloco.sdk.acm.i) dVar.c;
            bVar2 = (com.moloco.sdk.acm.recorder.b) dVar.b;
            n0Var2 = (n0) dVar.a;
            kotlin.b.b(obj);
            iVar5 = (com.moloco.sdk.internal.services.init.i) ((l0) n0Var2).a;
            if (iVar5 instanceof com.moloco.sdk.internal.services.init.g) {
                com.moloco.sdk.acm.d dVar12 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar13 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                com.moloco.sdk.internal.services.init.g gVar3 = (com.moloco.sdk.internal.services.init.g) iVar5;
                dVar12.a(dVar13.c(), gVar3.a.name());
                com.moloco.sdk.acm.recorder.c cVar7 = (com.moloco.sdk.acm.recorder.c) bVar2;
                cVar7.a(dVar12);
                iVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                iVar4.a(dVar13.c(), gVar3.a.name());
                cVar7.b(iVar4);
            } else {
                if (!(iVar5 instanceof com.moloco.sdk.internal.services.init.h)) {
                    l2c.g();
                    return null;
                }
                com.moloco.sdk.acm.d dVar14 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar15 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
                com.moloco.sdk.internal.services.init.h hVar3 = (com.moloco.sdk.internal.services.init.h) iVar5;
                dVar14.a(dVar15.c(), String.valueOf(hVar3.a));
                com.moloco.sdk.acm.recorder.c cVar8 = (com.moloco.sdk.acm.recorder.c) bVar2;
                cVar8.a(dVar14);
                iVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
                iVar4.a(dVar15.c(), String.valueOf(hVar3.a));
                cVar8.b(iVar4);
            }
        } else if (i3 == 3) {
            j2 = dVar.f;
            c5Var = (c5) dVar.e;
            iVar2 = (com.moloco.sdk.acm.i) dVar.d;
            com.moloco.sdk.acm.recorder.b bVar6 = (com.moloco.sdk.acm.recorder.b) dVar.c;
            com.moloco.sdk.internal.services.init.k kVar3 = (com.moloco.sdk.internal.services.init.k) dVar.b;
            j0Var2 = (j0) dVar.a;
            kotlin.b.b(obj);
            bVar4 = bVar6;
            kVar2 = kVar3;
            dVar.a = j0Var2;
            dVar.b = bVar4;
            dVar.c = iVar2;
            dVar.d = c5Var;
            dVar.e = null;
            dVar.f1683i = 4;
            com.moloco.sdk.internal.services.init.m mVar2 = (com.moloco.sdk.internal.services.init.m) kVar2;
            mVar2.getClass();
            try {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Reporting InitTracking success", false, 4, null);
                Uri uriBuild2 = Uri.parse(BuildConfig.MOLOCO_ENDPOINT_INIT_TRACKING).buildUpon().build();
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.c cVar9 = mVar2.a;
                String string2 = uriBuild2.toString();
                string2.getClass();
                u5 u5VarE2 = v5.e();
                u5VarE2.b(j2);
                u5VarE2.c((t5) t5.b().build());
                byte[] byteArray2 = ((v5) u5VarE2.build()).toByteArray();
                byteArray2.getClass();
                ContentType.Application.a.getClass();
                cVar9.a(string2, byteArray2, ContentType.Application.d, null);
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "InitTrackingApi", "Failed to send notifySuccess post request", e, false, 8, null);
            }
            if (Unit.a == coroutine_suspended) {
                return coroutine_suspended;
            }
            c5Var2 = c5Var;
            iVar6 = iVar2;
            bVar3 = bVar4;
            j0Var3 = j0Var2;
            com.moloco.sdk.acm.d dVar16 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitSuccess.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar17 = com.moloco.sdk.internal.client_metrics_data.d.Country;
            String strC5 = dVar17.c();
            String strC6 = c5Var2.c();
            strC6.getClass();
            dVar16.a(strC5, strC6);
            com.moloco.sdk.acm.recorder.c cVar10 = (com.moloco.sdk.acm.recorder.c) bVar3;
            cVar10.a(dVar16);
            iVar6.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "success");
            String strC7 = dVar17.c();
            String strC8 = c5Var2.c();
            strC8.getClass();
            iVar6.a(strC7, strC8);
            cVar10.b(iVar6);
            kotlinx.coroutines.flow.f0 f0Var4 = j0Var3.e;
            fVar = com.moloco.sdk.service_locator.f.a;
            iVar7 = com.moloco.sdk.service_locator.f.b;
            if (iVar7 == null) {
                synchronized (fVar) {
                    iVar7 = com.moloco.sdk.service_locator.f.b;
                    if (iVar7 == null) {
                        iVar7 = new com.moloco.sdk.internal.i(c5Var2, com.moloco.sdk.service_locator.l.a(), new com.moloco.sdk.internal.services.x(com.moloco.sdk.service_locator.h.a(), com.moloco.sdk.service_locator.l.a()));
                        com.moloco.sdk.service_locator.f.b = iVar7;
                    }
                }
            }
            dVar.a = null;
            dVar.b = null;
            dVar.c = null;
            dVar.d = null;
            dVar.f1683i = 5;
            f0Var4.getClass();
            f0Var4.k(null, iVar7);
            if (Unit.a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i3 == 4) {
            c5Var2 = (c5) dVar.d;
            iVar6 = (com.moloco.sdk.acm.i) dVar.c;
            bVar3 = (com.moloco.sdk.acm.recorder.b) dVar.b;
            j0Var3 = (j0) dVar.a;
            kotlin.b.b(obj);
            com.moloco.sdk.acm.d dVar18 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitSuccess.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar19 = com.moloco.sdk.internal.client_metrics_data.d.Country;
            String strC9 = dVar19.c();
            String strC10 = c5Var2.c();
            strC10.getClass();
            dVar18.a(strC9, strC10);
            com.moloco.sdk.acm.recorder.c cVar11 = (com.moloco.sdk.acm.recorder.c) bVar3;
            cVar11.a(dVar18);
            iVar6.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "success");
            String strC11 = dVar19.c();
            String strC12 = c5Var2.c();
            strC12.getClass();
            iVar6.a(strC11, strC12);
            cVar11.b(iVar6);
            kotlinx.coroutines.flow.f0 f0Var5 = j0Var3.e;
            fVar = com.moloco.sdk.service_locator.f.a;
            iVar7 = com.moloco.sdk.service_locator.f.b;
            if (iVar7 == null) {
                synchronized (fVar) {
                    iVar7 = com.moloco.sdk.service_locator.f.b;
                    if (iVar7 == null) {
                        iVar7 = new com.moloco.sdk.internal.i(c5Var2, com.moloco.sdk.service_locator.l.a(), new com.moloco.sdk.internal.services.x(com.moloco.sdk.service_locator.h.a(), com.moloco.sdk.service_locator.l.a()));
                        com.moloco.sdk.service_locator.f.b = iVar7;
                    }
                }
            }
            dVar.a = null;
            dVar.b = null;
            dVar.c = null;
            dVar.d = null;
            dVar.f1683i = 5;
            f0Var5.getClass();
            f0Var5.k(null, iVar7);
            if (Unit.a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 5) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object b(String str, MediationInfo mediationInfo, com.moloco.sdk.internal.services.init.k kVar, com.moloco.sdk.acm.recorder.c cVar, ContinuationImpl continuationImpl) {
        x.e eVar;
        com.moloco.sdk.internal.services.init.g gVar;
        com.moloco.sdk.acm.recorder.b bVar;
        com.moloco.sdk.internal.services.init.g gVar2;
        j0 j0Var = this;
        com.moloco.sdk.acm.recorder.c cVar2 = cVar;
        if (continuationImpl instanceof x.e) {
            eVar = (x.e) continuationImpl;
            int i2 = eVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.f = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new x.e(j0Var, continuationImpl);
            }
        } else {
            eVar = new x.e(j0Var, continuationImpl);
        }
        x.e eVar2 = eVar;
        Object obj = eVar2.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = eVar2.f;
        if (i3 != 0) {
            if (i3 == 1) {
                com.moloco.sdk.internal.services.init.g gVar3 = (com.moloco.sdk.internal.services.init.g) eVar2.c;
                com.moloco.sdk.acm.recorder.b bVar2 = (com.moloco.sdk.acm.recorder.b) eVar2.b;
                j0 j0Var2 = (j0) eVar2.a;
                kotlin.b.b(obj);
                gVar = gVar3;
                bVar = bVar2;
                j0Var = j0Var2;
            } else {
                if (i3 != 2) {
                    if (i3 == 3) {
                        kotlin.b.b(obj);
                        return obj;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gVar2 = (com.moloco.sdk.internal.services.init.g) eVar2.a;
                kotlin.b.b(obj);
            }
            return new l0(gVar2);
        }
        kotlin.b.b(obj);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "InitializationHandler", "initialize()", null, false, 12, null);
        cVar2.a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitAttempt.c()));
        try {
            com.moloco.sdk.service_locator.j.b();
            eVar2.f = 3;
            pa2 pa2Var = ow2.a;
            Object objS = ki1.S(u82.b, new x.f(cVar2, j0Var, str, mediationInfo, kVar, null), eVar2);
            return objS == coroutine_suspended ? coroutine_suspended : objS;
        } catch (IllegalStateException unused) {
            MolocoLogger.error$default(molocoLogger, "InitializationHandler", "PersistentHttpRequest is not available, failing to initialize", null, false, 12, null);
            gVar = new com.moloco.sdk.internal.services.init.g(com.moloco.sdk.internal.services.init.b.PersistentHttpUnavailableError);
            eVar2.a = j0Var;
            eVar2.b = cVar2;
            eVar2.c = gVar;
            eVar2.f = 1;
            bVar = cVar2;
            if (((com.moloco.sdk.internal.services.init.m) kVar).a(gVar, 0L) != coroutine_suspended) {
                com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
                dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), gVar.a.name());
                ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                kotlinx.coroutines.flow.f0 f0Var = j0Var.b;
                Initialization initialization = Initialization.FAILURE;
                eVar2.a = gVar;
                eVar2.b = null;
                eVar2.c = null;
                eVar2.f = 2;
                f0Var.j(initialization);
                if (Unit.a != coroutine_suspended) {
                    gVar2 = gVar;
                    return new l0(gVar2);
                }
            }
        }
        com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.SDKInitFailure.c());
        dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Reason.c(), gVar.a.name());
        ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar2);
        kotlinx.coroutines.flow.f0 f0Var2 = j0Var.b;
        Initialization initialization2 = Initialization.FAILURE;
        eVar2.a = gVar;
        eVar2.b = null;
        eVar2.c = null;
        eVar2.f = 2;
        f0Var2.j(initialization2);
        if (Unit.a != coroutine_suspended) {
            gVar2 = gVar;
            return new l0(gVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        x.b bVar;
        if (continuationImpl instanceof x.b) {
            bVar = (x.b) continuationImpl;
            int i2 = bVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new x.b(this, continuationImpl);
            }
        } else {
            bVar = new x.b(this, continuationImpl);
        }
        Object objK = bVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = bVar.c;
        if (i3 == 0) {
            kotlin.b.b(objK);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "Moloco SDK awaiting init to receive AdFactory", null, false, 12, null);
            x.c cVar = new x.c(null);
            bVar.c = 1;
            objK = kotlinx.coroutines.flow.e.k(this.e, cVar, bVar);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objK);
        }
        objK.getClass();
        com.moloco.sdk.internal.h hVar = (com.moloco.sdk.internal.h) objK;
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "InitializationHandler", "Moloco SDK init completed, AdFactory received", null, false, 12, null);
        return hVar;
    }
}
