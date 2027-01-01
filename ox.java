package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.deeplink.g;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ox implements DeepLinkListener, AppsFlyerConversionListener {
    public final b a;
    public s42 b;
    public final Lazy c;
    public final Lazy d;

    public ox(b bVar) {
        bVar.getClass();
        this.a = bVar;
        this.c = a.b(new qr(16));
        this.d = a.b(new qr(17));
    }

    public static void a(ox oxVar, s42 s42Var, String str) {
        c cVar = lt8.a;
        String strK = s42Var.k();
        String str2 = strK == null ? "" : strK;
        String strA = s42Var.a();
        String strM = s42Var.m();
        String str3 = strM == null ? "" : strM;
        String strI = s42Var.i();
        String str4 = strI == null ? "" : strI;
        String strL = s42Var.l();
        cVar.n(str, str2, strA, str3, str4, strL == null ? "" : strL, 0, s42Var.j(), -1, b.I.z);
    }

    public static void b(ox oxVar, String str, String str2, int i2, int i3) {
        String strL;
        String strI;
        String strM;
        String strK;
        String str3 = (i3 & 2) != 0 ? "" : str2;
        int i4 = (i3 & 4) != 0 ? -1 : i2;
        oxVar.getClass();
        c cVar = lt8.a;
        s42 s42Var = oxVar.b;
        String str4 = (s42Var == null || (strK = s42Var.k()) == null) ? str3 : strK;
        s42 s42Var2 = oxVar.b;
        String strA = s42Var2 != null ? s42Var2.a() : "";
        s42 s42Var3 = oxVar.b;
        String str5 = (s42Var3 == null || (strM = s42Var3.m()) == null) ? "" : strM;
        s42 s42Var4 = oxVar.b;
        String str6 = (s42Var4 == null || (strI = s42Var4.i()) == null) ? "" : strI;
        s42 s42Var5 = oxVar.b;
        c.o(cVar, str, str4, strA, str5, str6, (s42Var5 == null || (strL = s42Var5.l()) == null) ? "" : strL, 0L, i4, b.I.z, 128);
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onConversionDataFail(String str) {
        if (str != null) {
            lt8.a.m("failed", "", str);
        }
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onConversionDataSuccess(Map map) {
        String string;
        String string2;
        b bVar = this.a;
        if (map != null) {
            c cVar = lt8.a;
            String json = qc4.a.toJson(map);
            json.getClass();
            String str = "";
            cVar.m("success", json, "");
            if (map.containsKey("campaign") && !TextUtils.isEmpty(String.valueOf(map.get("campaign")))) {
                l lVar = xxa.a;
                if (lVar.W()) {
                    com.newleaf.app.android.victor.util.b.k(map.toString());
                } else {
                    String string3 = map.toString();
                    string3.getClass();
                    lVar.g = string3;
                }
            }
            try {
                if (Intrinsics.b(map.get("is_first_launch"), Boolean.TRUE) && map.containsKey("af_ad")) {
                    Object obj = map.get("af_ad");
                    String str2 = obj instanceof String ? (String) obj : null;
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    Matcher matcher = Pattern.compile("\\[\\[(.*?)\\]\\]").matcher(str2);
                    String strGroup = "";
                    while (matcher.find()) {
                        strGroup = matcher.group(1);
                        strGroup.getClass();
                    }
                    s42 s42Var = new s42(null, 0, null, 0, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 4194303);
                    if (TextUtils.isEmpty(strGroup)) {
                        return;
                    }
                    s42Var.w(SystemClock.elapsedRealtime() - b.I.B);
                    s42Var.v();
                    Object obj2 = map.get("media_source");
                    if (obj2 == null || (string = obj2.toString()) == null) {
                        string = "";
                    }
                    s42Var.x(string);
                    Object obj3 = map.get("media_source");
                    if (obj3 != null && (string2 = obj3.toString()) != null) {
                        str = string2;
                    }
                    s42Var.s(str);
                    s42Var.y(map.toString());
                    List listSplit$default = StringsKt__StringsKt.split$default(strGroup, new String[]{"-"}, false, 0, 6, null);
                    s42Var.A((String) listSplit$default.get(0));
                    s42Var.t(Integer.parseInt((String) listSplit$default.get(1)));
                    s42Var.z((String) listSplit$default.get(2));
                    s42Var.u((String) listSplit$default.get(3));
                    if (bVar.f1947i == null) {
                        bVar.f1947i = s42Var;
                        h.c();
                    }
                    a(this, s42Var, "invoke");
                    a(this, s42Var, "recive_data");
                    k.k.getClass();
                    if (k.k()) {
                        bVar.o();
                    }
                }
            } catch (Exception e) {
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.recordException(e);
                }
                b(this, "error", "applovin", 0, 4);
                lt8.a.m("failed", map.toString(), e.getMessage());
            }
        }
    }

    @Override // com.appsflyer.deeplink.DeepLinkListener
    public final void onDeepLinking(DeepLinkResult deepLinkResult) {
        String json;
        deepLinkResult.getClass();
        int i2 = nx.$EnumSwitchMapping$0[deepLinkResult.getStatus().ordinal()];
        String str = "";
        if (i2 != 1) {
            if (i2 != 2) {
                DeepLinkResult.Error error = deepLinkResult.getError();
                b(this, "error", "af", 0, 4);
                c cVar = lt8.a;
                DeepLink deepLink = deepLinkResult.getDeepLink();
                if (deepLink != null && (json = qc4.a.toJson(deepLink)) != null) {
                    str = json;
                }
                cVar.m("failed", str, error.name());
                return;
            }
            return;
        }
        DeepLink deepLink2 = deepLinkResult.getDeepLink();
        if (deepLink2 != null) {
            c cVar2 = lt8.a;
            String deepLinkValue = deepLink2.getDeepLinkValue();
            if (deepLinkValue == null) {
                deepLinkValue = "";
            }
            cVar2.m("success", deepLinkValue, "");
            String deepLinkValue2 = deepLink2.getDeepLinkValue();
            if (deepLinkValue2 != null) {
                Uri uri = Uri.parse(deepLinkValue2);
                boolean zB = Intrinsics.b(deepLink2.isDeferred(), Boolean.TRUE);
                b bVar = this.a;
                s42 s42VarZ = bVar.z(uri, "af", zB);
                if (s42VarZ != null) {
                    this.b = s42VarZ;
                    String strK = s42VarZ.k();
                    String str2 = s42VarZ.r() ? "deferred" : "normal";
                    String strM = s42VarZ.m();
                    String strI = s42VarZ.i();
                    String strL = s42VarZ.l();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    b bVar2 = b.I;
                    c.o(cVar2, "recive_data", strK, str2, strM, strI, strL, jElapsedRealtime - bVar2.B, 0, bVar2.z, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
                    if (s42VarZ.n().equals("1") && Intrinsics.b(s42VarZ.p(), "1001")) {
                        ((g) this.d.getValue()).b(s42VarZ.m(), s42VarZ, new b0(this, 17));
                    } else {
                        bVar.J(s42VarZ);
                        bVar.o();
                    }
                }
            }
        }
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onAppOpenAttribution(Map map) {
    }

    @Override // com.appsflyer.AppsFlyerConversionListener
    public final void onAttributionFailure(String str) {
    }
}
