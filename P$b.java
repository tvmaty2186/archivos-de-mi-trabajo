package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.os.StatFs;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c;
import defpackage.b46;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.t3b;
import defpackage.ws1;
import defpackage.zy9;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastFullscreenAdImpl$show$1", f = "VastFullscreenAd.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
public final class P$b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ p b;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t c;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, p.class, "onClose", "onClose()V", 0);
        }

        public final void a() {
            p pVar = (p) this.receiver;
            kotlinx.coroutines.flow.f0 f0Var = pVar.j;
            Boolean bool = Boolean.TRUE;
            f0Var.getClass();
            f0Var.k(null, bool);
            kotlinx.coroutines.flow.f0 f0Var2 = pVar.f1746h;
            Boolean bool2 = Boolean.FALSE;
            f0Var2.getClass();
            f0Var2.k(null, bool2);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P$b(p pVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t tVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u uVar, Continuation<? super P$b> continuation) {
        super(2, continuation);
        this.b = pVar;
        this.c = tVar;
        this.d = uVar;
    }

    public static final Unit a(p pVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t tVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar) {
        pVar.getClass();
        kotlinx.coroutines.flow.f0 f0Var = pVar.f1746h;
        eVar.getClass();
        if (eVar.equals(c.e)) {
            Boolean bool = Boolean.TRUE;
            f0Var.getClass();
            f0Var.k(null, bool);
        } else if (eVar.equals(c.a)) {
            Boolean bool2 = Boolean.TRUE;
            f0Var.getClass();
            f0Var.k(null, bool2);
        } else if (eVar.equals(c.c)) {
            Boolean bool3 = Boolean.TRUE;
            f0Var.getClass();
            f0Var.k(null, bool3);
        } else if (eVar.equals(c.g)) {
            if (tVar != null) {
                tVar.a(true);
            }
        } else if (eVar.equals(c.f1825h)) {
            if (tVar != null) {
                tVar.b();
            }
        } else if (eVar.equals(c.b)) {
            if (tVar != null) {
                tVar.a(false);
            }
        } else if (eVar.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b.a)) {
            if (tVar != null) {
                tVar.c();
            }
        } else if (eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d) {
            if (tVar != null) {
                tVar.a(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d) eVar).a);
            }
        } else if (!eVar.equals(c.f) && !eVar.equals(c.d)) {
            l2c.g();
            return null;
        }
        return Unit.a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new P$b(this.b, this.c, this.d, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:107:0x0202  */
    /* JADX WARN: Code duplicated, block: B:109:0x020f  */
    /* JADX WARN: Code duplicated, block: B:111:0x021c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0238  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0166  */
    /* JADX WARN: Code duplicated, block: B:81:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:0x016e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x0176  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.moloco.sdk.acm.d] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, com.moloco.sdk.acm.d] */
    /* JADX WARN: Type inference failed for: r2v29, types: [T, com.moloco.sdk.acm.d] */
    /* JADX WARN: Type inference failed for: r6v18, types: [T, com.moloco.sdk.acm.d] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        com.moloco.sdk.internal.utils.c cVar;
        String str;
        String absolutePath;
        String str2;
        String str3;
        boolean z2;
        Integer num;
        Integer numValueOf;
        String str4;
        boolean z3;
        p pVar;
        com.moloco.sdk.acm.i iVar;
        Ref$ObjectRef ref$ObjectRef;
        ?? dVar;
        String str5;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t tVar;
        int iIntValue;
        String str6;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                kotlin.b.b(obj);
                z = false;
                this.b.f1746h.j(Boxing.boxBoolean(z));
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                z = false;
                this.b.f1746h.j(Boxing.boxBoolean(z));
                throw th;
            }
        }
        kotlin.b.b(obj);
        com.moloco.sdk.internal.n0 n0Var = this.b.g.g;
        if (n0Var instanceof com.moloco.sdk.internal.l0) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((com.moloco.sdk.internal.l0) n0Var).a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t tVar2 = this.c;
            if (tVar2 != null) {
                tVar2.a(cVar2);
            }
            return Unit.a;
        }
        if (!(n0Var instanceof com.moloco.sdk.internal.m0)) {
            l2c.g();
            return null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((com.moloco.sdk.internal.m0) n0Var).a;
        if (aVar2.a.b.exists()) {
            z = false;
            try {
                kotlinx.coroutines.flow.b0 b0Var = VastActivity.A;
                Context context = this.b.a;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u uVar = this.d;
                a aVar3 = new a(this.b);
                p pVar2 = this.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar = pVar2.c;
                String str7 = pVar2.b.f;
                com.moloco.sdk.acm.recorder.b bVar2 = pVar2.d;
                t3b t3bVar = new t3b(8, pVar2, this.c);
                this.a = 1;
                VastActivity.G = bVar;
                VastActivity.E = aVar3;
                VastActivity.H = bVar2;
                pa2 pa2Var = ow2.a;
                Object objS = ki1.S(b46.a, new VastActivity$a$a(aVar2, uVar, t3bVar, context, str7, null), this);
                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.b.f1746h.j(Boxing.boxBoolean(z));
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                this.b.f1746h.j(Boxing.boxBoolean(z));
                throw th;
            }
        }
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "VastFullscreenAdImpl", "VAST ad media file does not exist", null, false, 12, null);
        File file = aVar2.a.b;
        File cacheDir = this.b.a.getCacheDir();
        cacheDir.getClass();
        try {
            String parent = cacheDir.getParent();
            if (parent == null) {
                parent = cacheDir.getAbsolutePath();
            }
            StatFs statFs = new StatFs(parent);
            cVar = new com.moloco.sdk.internal.utils.c(statFs.getAvailableBytes(), statFs.getTotalBytes());
        } catch (Exception unused) {
            cVar = null;
        }
        if (cVar != null) {
            long j = cVar.b;
            Integer numValueOf2 = j > 0 ? Integer.valueOf((int) (((j - cVar.a) * 100) / j)) : null;
            if (numValueOf2 != null) {
                int iIntValue2 = numValueOf2.intValue();
                if (iIntValue2 < 50) {
                    str = "low";
                } else {
                    str = iIntValue2 < 75 ? "medium" : "high";
                }
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        Context context2 = this.b.a;
        File externalCacheDir = context2.getExternalCacheDir();
        String absolutePath2 = file.getAbsolutePath();
        if (externalCacheDir != null) {
            absolutePath2.getClass();
            String absolutePath3 = externalCacheDir.getAbsolutePath();
            absolutePath3.getClass();
            if (kotlin.text.d.y(absolutePath2, absolutePath3, false)) {
                str3 = "external";
            } else {
                absolutePath2.getClass();
                absolutePath = context2.getCacheDir().getAbsolutePath();
                absolutePath.getClass();
                if (kotlin.text.d.y(absolutePath2, absolutePath, false)) {
                    str3 = "internal";
                } else {
                    str2 = null;
                }
            }
            str2 = str3;
        } else {
            absolutePath2.getClass();
            absolutePath = context2.getCacheDir().getAbsolutePath();
            absolutePath.getClass();
            if (kotlin.text.d.y(absolutePath2, absolutePath, false)) {
                str3 = "internal";
                str2 = str3;
            } else {
                str2 = null;
            }
        }
        File parentFile = file.getParentFile();
        n nVar = this.b.g;
        com.moloco.sdk.internal.n0 n0Var2 = nVar.g;
        com.moloco.sdk.internal.m0 m0Var = n0Var2 instanceof com.moloco.sdk.internal.m0 ? (com.moloco.sdk.internal.m0) n0Var2 : null;
        if (m0Var != null && (aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) m0Var.a) != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m mVar = nVar.c;
            String str8 = aVar.a.d;
            str8.getClass();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h hVarA = mVar.c.a(str8);
            if (hVarA instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d) {
                numValueOf = 100;
                z2 = false;
                num = null;
            } else if (hVarA instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.f) {
                g gVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.f) hVarA).b;
                z2 = false;
                num = null;
                long j2 = gVar.b;
                if (j2 > 0) {
                    numValueOf = Integer.valueOf((int) ((gVar.a * 100) / j2));
                }
            } else {
                z2 = false;
                num = null;
                if (!(hVarA instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e)) {
                    l2c.g();
                    return null;
                }
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
                if (iIntValue <= 33) {
                    str6 = "0-33";
                } else if (iIntValue <= 66) {
                    str6 = "34-66";
                } else if (iIntValue < 100) {
                    str6 = "67-99";
                } else {
                    str6 = StatisticData.ERROR_CODE_NOT_FOUND;
                }
                str4 = str6;
            } else {
                str4 = num;
            }
            StringBuilder sbO = js1.o("\n                    ACM Event: vast_show_file_not_exists\n                    - storage_bucket_at_show: ", str, "\n                    - storage_bucket_at_load: ");
            dv9.x(sbO, this.b.g.l, "\n                    - download_bucket_at_show: ", str4, "\n                    - cache_location_type: ");
            sbO.append(str2);
            sbO.append("\n                    - cache_dir_exists: ");
            if (parentFile == null && parentFile.exists()) {
                z3 = true;
            } else {
                z3 = z2;
            }
            sbO.append(z3);
            sbO.append("\n                ");
            MolocoLogger.info$default(molocoLogger, "VastFullscreenAdImpl", zy9.c(sbO.toString()), null, false, 12, null);
            pVar = this.b;
            iVar = pVar.g.k;
            if (iVar != null) {
                ((com.moloco.sdk.acm.recorder.c) pVar.d).b(iVar);
            }
            ref$ObjectRef = new Ref$ObjectRef();
            dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.VastShowFileNotExists.c());
            if (parentFile != null && parentFile.exists()) {
                z2 = true;
            }
            dVar.a("cache_dir_exists", String.valueOf(z2));
            ref$ObjectRef.element = dVar;
            if (str != null) {
                dVar.a("storage_bucket_at_show", str);
                ref$ObjectRef.element = dVar;
            }
            str5 = this.b.g.l;
            if (str5 != null) {
                ?? r2 = (com.moloco.sdk.acm.d) ref$ObjectRef.element;
                r2.a("storage_bucket_at_load", str5);
                ref$ObjectRef.element = r2;
            }
            if (str4 != 0) {
                ?? r0 = (com.moloco.sdk.acm.d) ref$ObjectRef.element;
                r0.a("download_bucket_at_show", str4);
                ref$ObjectRef.element = r0;
            }
            if (str2 != null) {
                ?? r1 = (com.moloco.sdk.acm.d) ref$ObjectRef.element;
                r1.a("cache_location_type", str2);
                ref$ObjectRef.element = r1;
            }
            ((com.moloco.sdk.acm.recorder.c) this.b.d).a((com.moloco.sdk.acm.d) ref$ObjectRef.element);
            tVar = this.c;
            if (tVar != null) {
                tVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.VAST_AD_EXOPLAYER_SET_MEDIA_FILE_NOT_EXISTS_ERROR);
            }
            return Unit.a;
        }
        z2 = false;
        num = null;
        numValueOf = num;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
            if (iIntValue <= 33) {
                str6 = "0-33";
            } else if (iIntValue <= 66) {
                str6 = "34-66";
            } else if (iIntValue < 100) {
                str6 = "67-99";
            } else {
                str6 = StatisticData.ERROR_CODE_NOT_FOUND;
            }
            str4 = str6;
        } else {
            str4 = num;
        }
        StringBuilder sbO2 = js1.o("\n                    ACM Event: vast_show_file_not_exists\n                    - storage_bucket_at_show: ", str, "\n                    - storage_bucket_at_load: ");
        dv9.x(sbO2, this.b.g.l, "\n                    - download_bucket_at_show: ", str4, "\n                    - cache_location_type: ");
        sbO2.append(str2);
        sbO2.append("\n                    - cache_dir_exists: ");
        if (parentFile == null) {
            z3 = z2;
        } else {
            z3 = z2;
        }
        sbO2.append(z3);
        sbO2.append("\n                ");
        MolocoLogger.info$default(molocoLogger, "VastFullscreenAdImpl", zy9.c(sbO2.toString()), null, false, 12, null);
        pVar = this.b;
        iVar = pVar.g.k;
        if (iVar != null) {
            ((com.moloco.sdk.acm.recorder.c) pVar.d).b(iVar);
        }
        ref$ObjectRef = new Ref$ObjectRef();
        dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.VastShowFileNotExists.c());
        if (parentFile != null) {
            z2 = true;
        }
        dVar.a("cache_dir_exists", String.valueOf(z2));
        ref$ObjectRef.element = dVar;
        if (str != null) {
            dVar.a("storage_bucket_at_show", str);
            ref$ObjectRef.element = dVar;
        }
        str5 = this.b.g.l;
        if (str5 != null) {
            ?? r3 = (com.moloco.sdk.acm.d) ref$ObjectRef.element;
            r3.a("storage_bucket_at_load", str5);
            ref$ObjectRef.element = r3;
        }
        if (str4 != 0) {
            ?? r4 = (com.moloco.sdk.acm.d) ref$ObjectRef.element;
            r4.a("download_bucket_at_show", str4);
            ref$ObjectRef.element = r4;
        }
        if (str2 != null) {
            ?? r5 = (com.moloco.sdk.acm.d) ref$ObjectRef.element;
            r5.a("cache_location_type", str2);
            ref$ObjectRef.element = r5;
        }
        ((com.moloco.sdk.acm.recorder.c) this.b.d).a((com.moloco.sdk.acm.d) ref$ObjectRef.element);
        tVar = this.c;
        if (tVar != null) {
            tVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.VAST_AD_EXOPLAYER_SET_MEDIA_FILE_NOT_EXISTS_ERROR);
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((P$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }
}
