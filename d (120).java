package com.moloco.sdk.internal.publisher.nativead;

import android.content.Context;
import com.facebook.l;
import com.facebook.soloader.r;
import com.moloco.sdk.acm.i;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.e0;
import com.moloco.sdk.internal.f0;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.publisher.d0;
import com.moloco.sdk.internal.publisher.k0;
import com.moloco.sdk.internal.publisher.q;
import com.moloco.sdk.internal.services.g;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.MolocoAdError;
import defpackage.b46;
import defpackage.d33;
import defpackage.e62;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qub;
import defpackage.rv;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.DurationUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final Context a;
    public final String b;
    public final d0 c;
    public final e62 d;
    public final com.moloco.sdk.acm.recorder.b e;
    public final g f;
    public final AdFormatType g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f1675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f1676i;

    public d(Context context, String str, d0 d0Var, l lVar, e62 e62Var, com.moloco.sdk.acm.recorder.b bVar, g gVar) {
        str.getClass();
        bVar.getClass();
        this.a = context;
        this.b = str;
        this.c = d0Var;
        this.d = e62Var;
        this.e = bVar;
        this.f = gVar;
        AdFormatType adFormatType = AdFormatType.NATIVE;
        this.g = adFormatType;
        i iVarC = ((com.moloco.sdk.acm.recorder.c) bVar).c(com.moloco.sdk.internal.client_metrics_data.e.CreateToLoad.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        iVarC.a(strC, lowerCase);
        this.f1675h = iVarC;
        this.f1676i = new l(18);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object b(d dVar, com.moloco.sdk.internal.publisher.nativead.model.g gVar, long j, ContinuationImpl continuationImpl) {
        c.C0325c c0325c;
        i iVarC;
        String str;
        d dVar2 = dVar;
        com.moloco.sdk.acm.recorder.b bVar = dVar2.e;
        if (continuationImpl instanceof c.C0325c) {
            c0325c = (c.C0325c) continuationImpl;
            int i2 = c0325c.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0325c.f = i2 - Integer.MIN_VALUE;
            } else {
                c0325c = new c.C0325c(dVar2, continuationImpl);
            }
        } else {
            c0325c = new c.C0325c(dVar2, continuationImpl);
        }
        Object obj = c0325c.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c0325c.f;
        if (i3 == 0) {
            kotlin.b.b(obj);
            long jF = d33.f(j) - (System.currentTimeMillis() - System.currentTimeMillis());
            if (jF < 0) {
                jF = 0;
            }
            long jQ0 = rv.q0(jF, DurationUnit.MILLISECONDS);
            List list = gVar.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof com.moloco.sdk.internal.publisher.nativead.model.d) {
                    arrayList.add(obj2);
                }
            }
            String str2 = !arrayList.isEmpty() ? "video" : "image";
            com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
            iVarC = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.NativePrepareAd.c());
            com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.NativeAdLoadAdAttempted.c());
            String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            dVar3.a(strC, lowerCase);
            cVar.a(dVar3);
            List list2 = gVar.a;
            c0325c.a = dVar2;
            c0325c.b = str2;
            c0325c.c = iVarC;
            c0325c.f = 1;
            Object objF = dVar2.f(list2, jQ0, c0325c);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
            String str3 = str2;
            obj = objF;
            str = str3;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i iVar = (i) c0325c.c;
            str = (String) c0325c.b;
            d dVar4 = (d) c0325c.a;
            kotlin.b.b(obj);
            iVarC = iVar;
            dVar2 = dVar4;
        }
        n0 n0Var = (n0) obj;
        if (!(n0Var instanceof l0)) {
            if (!(n0Var instanceof m0)) {
                l2c.g();
                return null;
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdLoader", "NativeAd load successfully parsed and loaded all assets", null, false, 12, null);
            com.moloco.sdk.acm.recorder.b bVar2 = dVar2.e;
            com.moloco.sdk.acm.d dVar5 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.NativeLoadAd.c());
            com.moloco.sdk.internal.client_metrics_data.d dVar6 = com.moloco.sdk.internal.client_metrics_data.d.Result;
            dVar5.a(dVar6.c(), "success");
            com.moloco.sdk.internal.client_metrics_data.d dVar7 = com.moloco.sdk.internal.client_metrics_data.d.AdType;
            String strC2 = dVar7.c();
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            dVar5.a(strC2, lowerCase2);
            ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar5);
            com.moloco.sdk.acm.recorder.b bVar3 = dVar2.e;
            iVarC.a(dVar6.c(), "success");
            String strC3 = dVar7.c();
            String lowerCase3 = str.toLowerCase(locale);
            lowerCase3.getClass();
            iVarC.a(strC3, lowerCase3);
            ((com.moloco.sdk.acm.recorder.c) bVar3).b(iVarC);
            return new m0(((m0) n0Var).a);
        }
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("NativeAd load failed: ");
        com.moloco.sdk.internal.publisher.nativead.parser.b bVar4 = (com.moloco.sdk.internal.publisher.nativead.parser.b) ((l0) n0Var).a;
        sb.append(bVar4.b());
        MolocoLogger.info$default(molocoLogger, "NativeAdLoader", sb.toString(), null, false, 12, null);
        com.moloco.sdk.acm.recorder.b bVar5 = dVar2.e;
        com.moloco.sdk.acm.d dVar8 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.NativeLoadAd.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar9 = com.moloco.sdk.internal.client_metrics_data.d.Result;
        dVar8.a(dVar9.c(), "failure");
        com.moloco.sdk.internal.client_metrics_data.d dVar10 = com.moloco.sdk.internal.client_metrics_data.d.AdType;
        String strC4 = dVar10.c();
        Locale locale2 = Locale.ROOT;
        String lowerCase4 = str.toLowerCase(locale2);
        lowerCase4.getClass();
        dVar8.a(strC4, lowerCase4);
        com.moloco.sdk.internal.client_metrics_data.d dVar11 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
        dVar8.a(dVar11.c(), bVar4.b().a());
        dVar8.a("asset_id", String.valueOf(bVar4.a()));
        ((com.moloco.sdk.acm.recorder.c) bVar5).a(dVar8);
        com.moloco.sdk.acm.recorder.b bVar6 = dVar2.e;
        iVarC.a(dVar9.c(), "failure");
        String strC5 = dVar10.c();
        String lowerCase5 = str.toLowerCase(locale2);
        lowerCase5.getClass();
        iVarC.a(strC5, lowerCase5);
        iVarC.a(dVar11.c(), bVar4.b().a());
        iVarC.a("asset_id", String.valueOf(bVar4.a()));
        ((com.moloco.sdk.acm.recorder.c) bVar6).b(iVarC);
        return new l0(bVar4.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(d dVar, String str, i iVar, k0 k0Var, ContinuationImpl continuationImpl) throws Throwable {
        c.g gVar;
        n0 n0Var;
        dVar.getClass();
        if (continuationImpl instanceof c.g) {
            gVar = (c.g) continuationImpl;
            int i2 = gVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.f = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new c.g(dVar, continuationImpl);
            }
        } else {
            gVar = new c.g(dVar, continuationImpl);
        }
        Object objA = gVar.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = gVar.f;
        if (i3 == 0) {
            kotlin.b.b(objA);
            d0 d0Var = dVar.c;
            String str2 = dVar.b;
            gVar.a = dVar;
            gVar.b = iVar;
            gVar.c = k0Var;
            gVar.f = 1;
            objA = d0Var.a(str2, str, gVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            k0Var = (k0) gVar.c;
            iVar = (i) gVar.b;
            dVar = (d) gVar.a;
            kotlin.b.b(objA);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n0Var = (n0) gVar.a;
            kotlin.b.b(objA);
        }
        px8 px8Var = Result.Companion;
        return qub.d(new Exception(((e0) ((l0) n0Var).a).toString()));
        n0 n0Var2 = (n0) objA;
        if (!(n0Var2 instanceof l0)) {
            if (n0Var2 instanceof m0) {
                px8 px8Var2 = Result.Companion;
                return Result.m806constructorimpl(((m0) n0Var2).a);
            }
            l2c.g();
            return null;
        }
        com.moloco.sdk.acm.recorder.b bVar = dVar.e;
        AdFormatType adFormatType = dVar.g;
        iVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "failure");
        com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Reason;
        String strC = dVar2.c();
        MolocoAdError.ErrorType errorType = MolocoAdError.ErrorType.AD_BID_PARSE_ERROR;
        iVar.a(strC, String.valueOf(errorType.getErrorCode()));
        com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.AdType;
        String strC2 = dVar3.c();
        String strName = adFormatType.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        iVar.a(strC2, lowerCase);
        ((com.moloco.sdk.acm.recorder.c) bVar).b(iVar);
        com.moloco.sdk.acm.recorder.b bVar2 = dVar.e;
        com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.LoadAdFailed.c());
        dVar4.a(dVar2.c(), String.valueOf(errorType.getErrorCode()));
        String strC3 = dVar3.c();
        String lowerCase2 = adFormatType.name().toLowerCase(locale);
        lowerCase2.getClass();
        dVar4.a(strC3, lowerCase2);
        ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar4);
        e0 e0Var = (e0) ((l0) n0Var2).a;
        gVar.a = n0Var2;
        gVar.b = null;
        gVar.c = null;
        gVar.f = 2;
        if (dVar.e(k0Var, e0Var, null, gVar) != coroutine_suspended) {
            n0Var = n0Var2;
            px8 px8Var3 = Result.Companion;
            return qub.d(new Exception(((e0) ((l0) n0Var).a).toString()));
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object d(d dVar, String str, com.moloco.sdk.internal.ortb.model.i iVar, k0 k0Var, ContinuationImpl continuationImpl) {
        c.h hVar;
        Object objD;
        List list;
        List list2;
        dVar.getClass();
        if (continuationImpl instanceof c.h) {
            hVar = (c.h) continuationImpl;
            int i2 = hVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.e = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new c.h(dVar, continuationImpl);
            }
        } else {
            hVar = new c.h(dVar, continuationImpl);
        }
        Object obj = hVar.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = hVar.e;
        r rVar = null;
        if (i3 != 0) {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj2 = hVar.a;
            kotlin.b.b(obj);
            return obj2;
        }
        kotlin.b.b(obj);
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("native");
            if (jSONObjectOptJSONObject != null) {
                jSONObject = jSONObjectOptJSONObject;
            }
            px8 px8Var = Result.Companion;
            if (jSONObject.has("ver")) {
                jSONObject.getString("ver");
            }
            List listE = l.e(jSONObject.optJSONArray("assets"));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("link");
            if (jSONObjectOptJSONObject2 != null) {
                String string = jSONObjectOptJSONObject2.getString("url");
                if (jSONObjectOptJSONObject2.has("fallback")) {
                    jSONObjectOptJSONObject2.getString("fallback");
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("clicktrackers");
                if (jSONArrayOptJSONArray == null) {
                    list = EmptyList.INSTANCE;
                } else {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i4 = 0; i4 < length; i4++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i4));
                    }
                    list = arrayList;
                }
                string.getClass();
                rVar = new r(string, list, 1);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("imptrackers");
            if (jSONArrayOptJSONArray2 == null) {
                list2 = EmptyList.INSTANCE;
            } else {
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i5 = 0; i5 < length2; i5++) {
                    arrayList2.add(jSONArrayOptJSONArray2.getString(i5));
                }
                list2 = arrayList2;
            }
            List listK = l.k(jSONObject.optJSONArray("eventtrackers"));
            if (jSONObject.has("privacy")) {
                jSONObject.getString("privacy");
            }
            objD = Result.m806constructorimpl(new com.moloco.sdk.internal.publisher.nativead.model.g(listE, rVar, list2, listK));
        } catch (Exception e) {
            px8 px8Var2 = Result.Companion;
            objD = qub.d(e);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objD);
        if (thM809exceptionOrNullimpl != null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "NativeAdLoader", "handleOrtbParsing", thM809exceptionOrNullimpl, false, 8, null);
            e0 e0VarB = f0.b(dVar.b, MolocoAdError.ErrorType.AD_LOAD_FAILED, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_ORTB_RESPONSE_NULL_ERROR, kotlin.collections.b.d());
            hVar.a = objD;
            hVar.b = objD;
            hVar.e = 1;
            if (dVar.e(k0Var, e0VarB, iVar, hVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object a(com.moloco.sdk.internal.ortb.model.i iVar, com.moloco.sdk.internal.publisher.nativead.model.g gVar, k0 k0Var, long j, ContinuationImpl continuationImpl) {
        c.e eVar;
        com.moloco.sdk.internal.ortb.model.i iVar2;
        k0 k0Var2;
        e0 e0Var;
        e0 e0Var2;
        d dVar = this;
        if (continuationImpl instanceof c.e) {
            eVar = (c.e) continuationImpl;
            int i2 = eVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar.f = i2 - Integer.MIN_VALUE;
            } else {
                eVar = new c.e(dVar, continuationImpl);
            }
        } else {
            eVar = new c.e(dVar, continuationImpl);
        }
        c.e eVar2 = eVar;
        Object objL = eVar2.d;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = eVar2.f;
        if (i3 == 0) {
            kotlin.b.b(objL);
            long jA = dVar.d.a();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sbR = ij6.r(j, "Native ad load startTimestampMs=", ", remainingTimeoutMs=");
            sbR.append(d33.f(jA));
            MolocoLogger.info$default(molocoLogger, "NativeAdLoader", sbR.toString(), null, false, 12, null);
            c.f fVar = new c.f(dVar, gVar, jA, null);
            eVar2.a = dVar;
            iVar2 = iVar;
            eVar2.b = iVar2;
            k0Var2 = k0Var;
            eVar2.c = k0Var2;
            eVar2.f = 1;
            objL = kotlinx.coroutines.c.l(jA, fVar, eVar2);
            if (objL != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                e0Var2 = (e0) eVar2.a;
                kotlin.b.b(objL);
                px8 px8Var = Result.Companion;
                return qub.d(new Exception(e0Var2.toString()));
            }
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e0Var = (e0) eVar2.a;
            kotlin.b.b(objL);
            px8 px8Var2 = Result.Companion;
            return qub.d(new Exception(e0Var.toString()));
        }
        k0 k0Var3 = (k0) eVar2.c;
        iVar2 = (com.moloco.sdk.internal.ortb.model.i) eVar2.b;
        d dVar2 = (d) eVar2.a;
        kotlin.b.b(objL);
        k0Var2 = k0Var3;
        dVar = dVar2;
        n0 n0Var = (n0) objL;
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger2, "NativeAdLoader", "Handling native ad load result: " + n0Var, null, false, 12, null);
        if (n0Var == null) {
            MolocoLogger.warn$default(molocoLogger2, "NativeAdLoader", "Native ad load timeout", null, false, 12, null);
            e0 e0VarB = f0.b(dVar.b, MolocoAdError.ErrorType.AD_LOAD_TIMEOUT_ERROR, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.NATIVE_AD_LOAD_INTERNAL_TIMEOUT_ERROR, kotlin.collections.b.d());
            eVar2.a = e0VarB;
            eVar2.b = null;
            eVar2.c = null;
            eVar2.f = 2;
            if (dVar.e(k0Var2, e0VarB, iVar2, eVar2) != coroutine_suspended) {
                e0Var2 = e0VarB;
                px8 px8Var3 = Result.Companion;
                return qub.d(new Exception(e0Var2.toString()));
            }
        } else {
            if (!(n0Var instanceof l0)) {
                if (n0Var instanceof m0) {
                    px8 px8Var4 = Result.Companion;
                    return Result.m806constructorimpl(((m0) n0Var).a);
                }
                l2c.g();
                return null;
            }
            e0 e0VarB2 = f0.b(dVar.b, MolocoAdError.ErrorType.AD_LOAD_FAILED, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((l0) n0Var).a, kotlin.collections.b.d());
            eVar2.a = e0VarB2;
            eVar2.b = null;
            eVar2.c = null;
            eVar2.f = 3;
            if (dVar.e(k0Var2, e0VarB2, iVar2, eVar2) != coroutine_suspended) {
                e0Var = e0VarB2;
                px8 px8Var5 = Result.Companion;
                return qub.d(new Exception(e0Var.toString()));
            }
        }
        return coroutine_suspended;
    }

    public final Object e(k0 k0Var, e0 e0Var, com.moloco.sdk.internal.ortb.model.i iVar, ContinuationImpl continuationImpl) throws Throwable {
        this.f1676i.getClass();
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(b46.a, new c.d(k0Var, e0Var, iVar, null), continuationImpl);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(List list, long j, ContinuationImpl continuationImpl) {
        c.k kVar;
        if (continuationImpl instanceof c.k) {
            kVar = (c.k) continuationImpl;
            int i2 = kVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.c = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new c.k(this, continuationImpl);
            }
        } else {
            kVar = new c.k(this, continuationImpl);
        }
        Object objG = kVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = kVar.c;
        if (i3 == 0) {
            kotlin.b.b(objG);
            kVar.c = 1;
            objG = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.g(this.a, list, j, kVar);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objG);
        }
        n0 n0Var = (n0) objG;
        if (n0Var instanceof m0) {
            return new m0(((m0) n0Var).a);
        }
        if (!(n0Var instanceof l0)) {
            l2c.g();
            return null;
        }
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        Object obj = ((l0) n0Var).a;
        MolocoLogger.error$default(molocoLogger, "NativeAdLoader", "NativeAd prepareAssets failed", (Throwable) obj, false, 8, null);
        return new l0(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, i iVar, q qVar, ContinuationImpl continuationImpl) {
        c.i iVar2;
        if (continuationImpl instanceof c.i) {
            iVar2 = (c.i) continuationImpl;
            int i2 = iVar2.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar2.c = i2 - Integer.MIN_VALUE;
            } else {
                iVar2 = new c.i(this, continuationImpl);
            }
        } else {
            iVar2 = new c.i(this, continuationImpl);
        }
        Object objS = iVar2.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = iVar2.c;
        if (i3 == 0) {
            kotlin.b.b(objS);
            this.f1676i.getClass();
            pa2 pa2Var = ow2.a;
            c.j jVar = new c.j(this, iVar, str, qVar, null);
            iVar2.c = 1;
            objS = ki1.S(pa2Var, jVar, iVar2);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }
}
