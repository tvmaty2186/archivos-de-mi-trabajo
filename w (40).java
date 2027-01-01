package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.p0;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import defpackage.dv9;
import defpackage.nz5;
import defpackage.y4;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w {
    public final Context a;
    public final x b;
    public final i0 c;
    public final com.vungle.ads.internal.platform.f d;
    public Long e;
    public a f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AlertDialog f2541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2542i;
    public final LinkedHashMap j;
    public final Map k;
    public final LinkedHashMap l;
    public final Map m;
    public com.vungle.ads.internal.omsdk.b n;
    public p0 o;

    public w(Context context, o1 o1Var, i0 i0Var, com.vungle.ads.internal.platform.f fVar) {
        context.getClass();
        o1Var.getClass();
        i0Var.getClass();
        fVar.getClass();
        this.a = context;
        this.b = o1Var;
        this.c = i0Var;
        this.d = fVar;
        this.g = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new v(context));
        this.f2542i = kotlin.a.b(new t(this));
        this.j = new LinkedHashMap();
        Boolean bool = Boolean.TRUE;
        this.k = kotlin.collections.b.h(new Pair("video.mute", bool), new Pair("video.unmute", bool));
        this.l = new LinkedHashMap();
        this.m = kotlin.collections.b.h(new Pair(8, bool), new Pair(9, bool), new Pair(10, bool));
        this.o = new p0(context, i0Var);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0107  */
    public final void a(String str, String str2, String str3) {
        List listB;
        a aVar;
        str.getClass();
        boolean z = com.vungle.ads.internal.util.u.a;
        StringBuilder sbO = dv9.o("processCommand: action=", str, " event=", str2, " value=");
        sbO.append(str3);
        com.vungle.ads.internal.util.t.a("NativeAdPresenter", sbO.toString());
        int iHashCode = str.hashCode();
        if (iHashCode != -511324706) {
            if (iHashCode != 3566511) {
                if (iHashCode == 1427818632 && str.equals("download")) {
                    a("tpat", "clickUrl", (String) null);
                    a("tpat", "cta_url", str3);
                    com.vungle.ads.internal.model.i iVarK = this.c.k();
                    String str4 = iVarK != null ? iVarK.f : null;
                    boolean zA = com.vungle.ads.internal.util.l.a(str4, str3, this.a, a(), new u(str4, this));
                    a aVar2 = this.f;
                    if (aVar2 != null) {
                        aVar2.a("open", "adClick", ((o1) this.b).r());
                    }
                    if (!zA || (aVar = this.f) == null) {
                        return;
                    }
                    aVar.a("open", "adLeftApplication", ((o1) this.b).r());
                    return;
                }
            } else if (str.equals("tpat")) {
                if (str2 == null || str2.length() == 0) {
                    new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key").setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                Object obj = this.k.get(str2);
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.b(obj, bool) && Intrinsics.b(this.j.get(str2), bool)) {
                    com.vungle.ads.internal.util.t.a("NativeAdPresenter", "Ignore this already fired TPAT: " + str2);
                    return;
                }
                this.j.put(str2, bool);
                int iHashCode2 = str2.hashCode();
                if (iHashCode2 != -2125915830) {
                    if (iHashCode2 != -747709511) {
                        if (iHashCode2 == 1082060480 && str2.equals("cta_url")) {
                            listB = str3 != null ? kotlin.collections.a.b(str3) : null;
                        } else {
                            listB = i0.a(this.c, str2, (String) null, 6);
                        }
                    } else if (str2.equals("video.length")) {
                        listB = i0.a(this.c, str2, str3, 4);
                    } else {
                        listB = i0.a(this.c, str2, (String) null, 6);
                    }
                } else if (str2.equals("checkpoint.0")) {
                    listB = this.c.b(str2, ((com.vungle.ads.internal.platform.c) this.d).e(), String.valueOf(((com.vungle.ads.internal.platform.c) this.d).k()));
                } else {
                    listB = i0.a(this.c, str2, (String) null, 6);
                }
                if (listB == null || listB.isEmpty()) {
                    new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, do3.j("Empty urls for tpat: ", str2, " value=", str3)).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                } else {
                    Iterator it = listB.iterator();
                    while (it.hasNext()) {
                        b().a(new com.vungle.ads.internal.network.p((String) it.next()).b(str2).a(a()).a(), false);
                    }
                }
                if (str2.equals("checkpoint.0")) {
                    AnalyticsClient.a(AnalyticsClient.INSTANCE, new k2(Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), a(), 4);
                    a aVar3 = this.f;
                    if (aVar3 != null) {
                        aVar3.a("adViewed", null, ((o1) this.b).r());
                        return;
                    }
                    return;
                }
                return;
            }
        } else if (str.equals("openPrivacy")) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, new k2(Sdk.SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), a(), 4);
            if (str3 != null) {
                if (!com.vungle.ads.internal.util.n.a(str3)) {
                    new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                if (!com.vungle.ads.internal.util.l.a(null, str3, this.a, a(), null)) {
                    new PrivacyUrlError(str3).setLogEntry$vungle_ads_release(a()).logErrorNoReturnValue$vungle_ads_release();
                    return;
                }
                a aVar4 = this.f;
                if (aVar4 != null) {
                    aVar4.a("open", "adLeftApplication", ((o1) this.b).r());
                    return;
                }
                return;
            }
            return;
        }
        com.vungle.ads.internal.util.t.c("NativeAdPresenter", "Unknown native ad action: ".concat(str));
    }

    public final com.vungle.ads.internal.network.r b() {
        return (com.vungle.ads.internal.network.r) this.g.getValue();
    }

    public final void c() {
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m()) {
            PrivacyManager.INSTANCE.getClass();
            if ("unknown".equals(PrivacyManager.b())) {
                d();
            }
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.a("start", null, ((o1) this.b).r());
        }
        this.e = Long.valueOf(System.currentTimeMillis());
    }

    public final void d() {
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.a("opted_out_by_timeout", "vungle_modal", null);
        if (!(this.a instanceof Activity)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("NativeAdPresenter", "We can not show GDPR dialog with application context.");
            return;
        }
        nz5 nz5Var = new nz5(this, 4);
        ConfigManager.INSTANCE.getClass();
        String strL = ConfigManager.l();
        String strK = ConfigManager.k();
        String strI = ConfigManager.i();
        String strJ = ConfigManager.j();
        Context context = this.a;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(context, ((Activity) context).getApplicationInfo().theme));
        if (strL != null && strL.length() != 0) {
            builder.setTitle(strL);
        }
        if (strK != null && strK.length() != 0) {
            builder.setMessage(strK);
        }
        builder.setPositiveButton(strI, nz5Var);
        builder.setNegativeButton(strJ, nz5Var);
        builder.setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnDismissListener(new y4(this, 21));
        this.f2541h = alertDialogCreate;
        alertDialogCreate.show();
    }

    public final void a(a aVar) {
        this.f = aVar;
    }

    public final com.vungle.ads.internal.util.s a() {
        return (com.vungle.ads.internal.util.s) this.f2542i.getValue();
    }

    public final void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("NativeAdPresenter", "user interaction on Native ad");
            this.o.a(motionEvent);
        }
    }

    public static final void a(w wVar, DialogInterface dialogInterface, int i2) {
        String value;
        wVar.getClass();
        if (i2 == -2) {
            value = PrivacyConsent.OPT_OUT.getValue();
        } else if (i2 != -1) {
            value = "opted_out_by_timeout";
        } else {
            value = PrivacyConsent.OPT_IN.getValue();
        }
        PrivacyManager.INSTANCE.getClass();
        PrivacyManager.a(value, "vungle_modal", null);
        wVar.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m() && "unknown".equals(PrivacyManager.b())) {
            wVar.d();
        }
    }

    public static final void a(w wVar, DialogInterface dialogInterface) {
        wVar.getClass();
        wVar.f2541h = null;
    }

    public final void a(View view, String str) {
        view.getClass();
        str.getClass();
        boolean zC = this.c.C();
        if (str.length() <= 0 || !zC) {
            return;
        }
        String strA = ((com.vungle.ads.internal.omsdk.c) kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new s(this.a)).getValue()).a();
        if (strA != null) {
            com.vungle.ads.internal.omsdk.b bVar = new com.vungle.ads.internal.omsdk.b(str, strA, ((o1) this.b).u());
            bVar.a(view);
            this.n = bVar;
        }
    }

    public final void a(int i2, Map map) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("NativeAdPresenter", "onOMEvent: event=" + i2 + " value=" + map);
        Object obj = this.m.get(Integer.valueOf(i2));
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.b(obj, bool) && Intrinsics.b(this.l.get(Integer.valueOf(i2)), bool)) {
            com.vungle.ads.internal.util.t.a("NativeAdPresenter", "Ignore this already fired om event: " + i2);
        }
        this.l.put(Integer.valueOf(i2), bool);
        switch (i2) {
            case 1:
                com.vungle.ads.internal.omsdk.b bVar = this.n;
                if (bVar != null) {
                    bVar.d();
                }
                break;
            case 2:
                com.vungle.ads.internal.omsdk.b bVar2 = this.n;
                if (bVar2 != null) {
                    bVar2.c();
                }
                break;
            case 3:
                com.vungle.ads.internal.omsdk.b bVar3 = this.n;
                if (bVar3 != null) {
                    bVar3.b();
                }
                break;
            case 4:
                Object obj2 = map != null ? map.get("OM_KEY_DURATION") : null;
                Number number = obj2 instanceof Number ? (Number) obj2 : null;
                float fFloatValue = number != null ? number.floatValue() : 0.0f;
                Object obj3 = map != null ? map.get("OM_KEY_VOLUME") : null;
                Number number2 = obj3 instanceof Number ? (Number) obj3 : null;
                float fFloatValue2 = number2 != null ? number2.floatValue() : 0.0f;
                com.vungle.ads.internal.omsdk.b bVar4 = this.n;
                if (bVar4 != null) {
                    bVar4.a(fFloatValue, fFloatValue2);
                }
                break;
            case 5:
            case 6:
            case 7:
                com.vungle.ads.internal.omsdk.b bVar5 = this.n;
                if (bVar5 != null) {
                    bVar5.a(i2);
                }
                break;
            case 8:
                com.vungle.ads.internal.omsdk.b bVar6 = this.n;
                if (bVar6 != null) {
                    bVar6.e();
                }
                break;
            case 9:
                com.vungle.ads.internal.omsdk.b bVar7 = this.n;
                if (bVar7 != null) {
                    bVar7.a(true);
                }
                break;
            case 10:
                com.vungle.ads.internal.omsdk.b bVar8 = this.n;
                if (bVar8 != null) {
                    bVar8.a(false);
                }
                break;
            case 11:
                com.vungle.ads.internal.omsdk.b bVar9 = this.n;
                if (bVar9 != null) {
                    bVar9.a();
                }
                break;
        }
    }
}
