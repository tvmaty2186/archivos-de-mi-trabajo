package com.facebook;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.webkit.ValueCallback;
import androidx.fragment.app.Fragment;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import com.facebook.internal.f1;
import com.moloco.sdk.acm.eventprocessing.DBRequestWorker;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c.d;
import defpackage.abc;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.dk9;
import defpackage.evb;
import defpackage.gn8;
import defpackage.hf7;
import defpackage.if7;
import defpackage.jl5;
import defpackage.k07;
import defpackage.ki1;
import defpackage.l02;
import defpackage.l2c;
import defpackage.oo1;
import defpackage.rv;
import defpackage.uq1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements f1, com.facebook.login.n0, com.moloco.sdk.internal.publisher.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public d(BannerAdShowListener bannerAdShowListener, com.moloco.sdk.internal.services.p pVar, com.moloco.sdk.internal.services.events.a aVar, com.moloco.sdk.internal.publisher.z zVar, com.moloco.sdk.internal.publisher.z zVar2, AdFormatType adFormatType, com.moloco.sdk.acm.recorder.b bVar, com.moloco.sdk.internal.publisher.z zVar3) {
        this.a = 10;
        pVar.getClass();
        aVar.getClass();
        adFormatType.getClass();
        bVar.getClass();
        this.b = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.d(bannerAdShowListener, pVar, aVar, zVar, zVar2, adFormatType, bVar, zVar3, EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE);
        this.c = bannerAdShowListener;
    }

    @Override // com.moloco.sdk.internal.publisher.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g
    public void a() {
        androidx.work.a aVarA = null;
        switch (this.a) {
            case 4:
                NetworkType networkType = NetworkType.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                NetworkType networkType2 = NetworkType.CONNECTED;
                networkType2.getClass();
                oo1 oo1Var = new oo1(new k07(null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.t0(linkedHashSet));
                com.moloco.sdk.acm.k kVar = (com.moloco.sdk.acm.k) this.b;
                Pair pair = new Pair("url", kVar.b);
                Map map = kVar.d;
                Map mapH = kotlin.collections.b.h(pair, new Pair("AppKey", map.get("AppKey")), new Pair("AppBundle", map.get("AppBundle")), new Pair("AppVersion", map.get("AppVersion")), new Pair("OS", map.get("OS")), new Pair("osv", map.get("osv")), new Pair("SdkVersion", map.get("SdkVersion")), new Pair("Mediator", map.get("Mediator")));
                try {
                    ArrayList arrayList = new ArrayList(mapH.size());
                    for (Map.Entry entry : mapH.entrySet()) {
                        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                    }
                    Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                    Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                    l02 l02Var = new l02(0);
                    for (Pair pair2 : pairArr2) {
                        l02Var.b((String) pair2.getFirst(), pair2.getSecond());
                    }
                    aVarA = l02Var.a();
                } catch (Exception e) {
                    Log.e("DBPeriodicRequest", e.getMessage() + ". Data: " + mapH);
                }
                if (aVarA != null) {
                    hf7 hf7Var = new hf7(DBRequestWorker.class);
                    ((evb) hf7Var.c).j = oo1Var;
                    if7 if7Var = (if7) ((hf7) ((hf7) hf7Var.k(aVarA)).i(BackoffPolicy.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS)).c();
                    Context context = (Context) this.c;
                    context.getClass();
                    androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
                    aVarB.getClass();
                    aVarB.a(if7Var);
                    break;
                }
                break;
            case 10:
                ((com.moloco.sdk.internal.publisher.b) this.b).getClass();
                break;
            case 11:
                ((com.moloco.sdk.internal.publisher.b) this.b).getClass();
                break;
            case 12:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.b;
                if (gVar != null) {
                    gVar.a();
                }
                break;
            case 13:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.b;
                if (gVar2 != null) {
                    gVar2.a();
                }
                break;
            default:
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebviewAd", "Ad load successful, start collecting playlist item displaying events", null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a) this.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c cVar = aVar.d;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b bVar = aVar.c;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar2 = aVar.a;
                cVar.getClass();
                bVar.getClass();
                ki1.C(cVar.d, null, null, cVar.new d(bVar, aVar2, null), 3);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.c;
                if (gVar3 != null) {
                    gVar3.a();
                }
                break;
        }
    }

    @Override // com.facebook.internal.f1
    public void b(JSONObject jSONObject) {
        String string;
        Bundle bundle = (Bundle) this.b;
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("id");
            } catch (Exception unused) {
                new FacebookException("Unable to generate access token due to missing user id");
                throw null;
            }
        } else {
            string = null;
        }
        if (string == null) {
            throw new IllegalStateException("Required value was null.");
        }
        bundle.putString(AccessToken.USER_ID_KEY, string);
        e eVar = AccessToken.Companion;
        AccessTokenSource accessTokenSource = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
        Date date = new Date();
        String str = (String) this.c;
        eVar.getClass();
        e.a(bundle, accessTokenSource, date, str);
        throw null;
    }

    @Override // com.facebook.login.n0
    public Activity c() {
        return (Activity) this.c;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g
    public void d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar) {
        switch (this.a) {
            case 12:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.b;
                aVar.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b) this.c;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j creativeType = bVar.getCreativeType();
                switch (creativeType != null ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.x.a[creativeType.ordinal()] : -1) {
                    case -1:
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, bVar.q, "creativeType is null", new Throwable(), false, 8, null);
                        break;
                    case 0:
                    default:
                        l2c.g();
                        break;
                    case 1:
                        if (gVar != null) {
                            gVar.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.VAST_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        }
                        break;
                    case 2:
                        if (gVar != null) {
                            gVar.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.MRAID_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        }
                        break;
                    case 3:
                        if (gVar != null) {
                            gVar.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.STATIC_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, bVar.q, "Template creative types should not be used with AggregatedBanner. Use TemplateBannerView instead.", null, false, 12, null);
                        break;
                    case 7:
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, bVar.q, "Unknown creative type for timeout error", null, false, 12, null);
                        break;
                }
                break;
            case 13:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.b;
                aVar.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0) this.c).g;
                switch (jVar != null ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b0.a[jVar.ordinal()] : -1) {
                    case -1:
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "AggregatedFullscreenAd", "creativeType is null", null, false, 12, null);
                        break;
                    case 0:
                    default:
                        l2c.g();
                        break;
                    case 1:
                        if (gVar2 != null) {
                            gVar2.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.VAST_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        }
                        break;
                    case 2:
                        if (gVar2 != null) {
                            gVar2.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.MRAID_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        }
                        break;
                    case 3:
                        if (gVar2 != null) {
                            gVar2.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a.STATIC_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "AggregatedFullscreenAd", "Template creative types should not be used with AggregatedFullscreenAd. Use TemplateFullscreenAd instead.", null, false, 12, null);
                        break;
                    case 7:
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "AggregatedFullscreenAd", "Failed to resolve creative type for the ad. Please check the ad markup and ensure it follows the expected format.", null, false, 12, null);
                        break;
                }
                break;
            default:
                aVar.getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.c;
                if (gVar3 != null) {
                    gVar3.d(aVar);
                }
                break;
        }
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public void e(MolocoAd molocoAd, String str) {
        switch (this.a) {
            case 10:
                molocoAd.getClass();
                ((com.moloco.sdk.internal.publisher.b) this.b).e(molocoAd, str);
                break;
            default:
                molocoAd.getClass();
                ((com.moloco.sdk.internal.publisher.b) this.b).e(molocoAd, null);
                break;
        }
    }

    public void f(final boolean z) {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateBridgeImpl", "viewVisible: " + z + " called, invoking setIsViewable in WebView", null, false, 12, null);
        com.moloco.sdk.acm.recorder.b bVar = (com.moloco.sdk.acm.recorder.b) this.c;
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.TemplateBridgeViewVisibleInvoked.c());
        dVar.a("viewable", String.valueOf(z));
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c) this.b;
        dVar.a("attached", String.valueOf(cVar.isAttachedToWindow()));
        ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
        cVar.evaluateJavascript("setIsViewable(" + z + ')', new ValueCallback() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                com.facebook.d dVar2 = this.a;
                com.moloco.sdk.acm.recorder.b bVar2 = (com.moloco.sdk.acm.recorder.b) dVar2.c;
                com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.TemplateBridgeViewVisibleCompleted.c());
                dVar3.a("viewable", String.valueOf(z));
                dVar3.a("attached", String.valueOf(((c) dVar2.b).isAttachedToWindow()));
                ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar3);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateBridgeImpl", jl5.h("setIsViewable call completed, result: ", (String) obj), null, false, 12, null);
            }
        });
    }

    @Override // com.facebook.internal.f1
    public void g(FacebookException facebookException) {
        throw null;
    }

    public void h(String str, String str2) {
        ((ArrayList) this.b).add(str + ": " + str2);
    }

    public d i(Object obj, String str) {
        obj.getClass();
        h(str, obj.toString());
        return this;
    }

    public void j() {
        Trace.beginSection(rv.r0(((String) this.c).concat("")));
    }

    public Activity k() {
        Fragment fragment = (Fragment) this.b;
        if (fragment != null) {
            if (fragment != null) {
                return fragment.getActivity();
            }
            return null;
        }
        android.app.Fragment fragment2 = (android.app.Fragment) this.c;
        if (fragment2 != null) {
            return fragment2.getActivity();
        }
        return null;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public cv9 l() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.y yVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.y) ((kotlinx.coroutines.flow.f0) this.b).getValue();
        if (yVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.u) {
            return (gn8) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.u) yVar).a.f1828h.d;
        }
        if (yVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.v) {
            return (gn8) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.v) yVar).a.d.d;
        }
        if (yVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.w) {
            return ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.w) yVar).a.E.f;
        }
        if (yVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.x) {
            return ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.x) yVar).a.l();
        }
        if (yVar == null) {
            return (kotlinx.coroutines.flow.f0) this.c;
        }
        l2c.g();
        return null;
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public void onAdClicked(MolocoAd molocoAd) {
        switch (this.a) {
            case 10:
                molocoAd.getClass();
                ((com.moloco.sdk.internal.publisher.b) this.b).onAdClicked(molocoAd);
                break;
            default:
                molocoAd.getClass();
                ((com.moloco.sdk.internal.publisher.b) this.b).onAdClicked(molocoAd);
                break;
        }
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public void onAdHidden(MolocoAd molocoAd) {
        switch (this.a) {
            case 10:
                molocoAd.getClass();
                ((com.moloco.sdk.internal.publisher.b) this.b).onAdHidden(molocoAd);
                break;
            default:
                molocoAd.getClass();
                ((com.moloco.sdk.internal.publisher.b) this.b).onAdHidden(molocoAd);
                break;
        }
    }

    @Override // com.facebook.login.n0
    public void startActivityForResult(Intent intent, int i2) {
        d dVar = (d) this.b;
        Fragment fragment = (Fragment) dVar.b;
        if (fragment != null) {
            fragment.startActivityForResult(intent, i2);
            return;
        }
        android.app.Fragment fragment2 = (android.app.Fragment) dVar.c;
        if (fragment2 != null) {
            fragment2.startActivityForResult(intent, i2);
        }
    }

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public d(Context context) {
        this.a = 6;
        context.getClass();
        this.b = context;
        this.c = kotlin.a.b(new com.moloco.sdk.acm.services.d(this, 0));
    }

    public d(com.moloco.sdk.acm.k kVar, Context context) {
        this.a = 4;
        context.getClass();
        this.b = kVar;
        this.c = context;
    }

    public d(com.moloco.sdk.acm.recorder.b bVar) {
        this.a = 7;
        bVar.getClass();
        this.b = bVar;
        this.c = new AtomicBoolean(false);
    }

    public d(com.moloco.sdk.internal.services.g gVar, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a aVar) {
        this.a = 8;
        gVar.getClass();
        aVar.getClass();
        this.b = gVar;
        this.c = aVar;
    }

    public d(AdShowListener adShowListener, com.moloco.sdk.internal.services.p pVar, com.moloco.sdk.internal.services.events.a aVar, com.moloco.sdk.internal.publisher.f0 f0Var, com.moloco.sdk.internal.publisher.f0 f0Var2, AdFormatType adFormatType, com.moloco.sdk.acm.recorder.b bVar, com.moloco.sdk.internal.publisher.f0 f0Var3) {
        this.a = 11;
        adShowListener.getClass();
        adFormatType.getClass();
        bVar.getClass();
        this.b = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.d(adShowListener, pVar, aVar, f0Var, f0Var2, adFormatType, bVar, f0Var3, EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE);
        this.c = adShowListener;
    }

    public /* synthetic */ d() {
        this.a = 1;
    }

    public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c cVar, com.moloco.sdk.acm.recorder.b bVar) {
        this.a = 15;
        bVar.getClass();
        this.b = cVar;
        this.c = bVar;
    }

    public d(List list, d dVar, com.moloco.sdk.acm.recorder.c cVar) {
        this.a = 9;
        list.getClass();
        this.b = list;
        this.c = cVar;
    }

    @Override // com.moloco.sdk.internal.publisher.a
    public void b() {
        switch (this.a) {
            case 10:
                ((com.moloco.sdk.internal.publisher.b) this.b).b();
                break;
            default:
                ((com.moloco.sdk.internal.publisher.b) this.b).b();
                break;
        }
    }

    public d(kotlinx.coroutines.flow.f0 f0Var, uq1 uq1Var) {
        this.a = 16;
        this.b = f0Var;
        kotlinx.coroutines.flow.e.u(new bs3(f0Var, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d.a(null), 1), uq1Var, dk9.a, null);
        this.c = abc.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e.a);
    }

    public d(String str) {
        this.a = 3;
        this.c = str;
        this.b = new ArrayList();
    }

    public d(Fragment fragment) {
        this.a = 1;
        fragment.getClass();
        this.b = fragment;
    }

    public d(android.app.Fragment fragment) {
        this.a = 1;
        fragment.getClass();
        this.c = fragment;
    }

    public d(d dVar) {
        this.a = 2;
        this.b = dVar;
        this.c = dVar.k();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g
    public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        int i2 = this.a;
        cVar.getClass();
        switch (i2) {
            case 12:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.b;
                if (gVar != null) {
                    gVar.a(cVar);
                }
                break;
            case 13:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.b;
                if (gVar2 != null) {
                    gVar2.a(cVar);
                }
                break;
            default:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g gVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g) this.c;
                if (gVar3 != null) {
                    gVar3.a(cVar);
                }
                break;
        }
    }
}
