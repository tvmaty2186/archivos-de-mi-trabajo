package com.vungle.ads.internal.network;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.URLUtil;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.l2;
import com.vungle.ads.internal.model.a1;
import com.vungle.ads.internal.model.b3;
import com.vungle.ads.internal.model.c3;
import com.vungle.ads.internal.model.d1;
import com.vungle.ads.internal.model.d3;
import com.vungle.ads.internal.model.h1;
import com.vungle.ads.internal.model.j0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.model.k1;
import com.vungle.ads.internal.model.m0;
import com.vungle.ads.internal.model.n1;
import com.vungle.ads.internal.model.q1;
import com.vungle.ads.internal.model.t1;
import com.vungle.ads.internal.model.u0;
import com.vungle.ads.internal.model.u1;
import com.vungle.ads.internal.model.x0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bt0;
import defpackage.cd1;
import defpackage.cg6;
import defpackage.f94;
import defpackage.fj5;
import defpackage.fx8;
import defpackage.id7;
import defpackage.ix8;
import defpackage.jd7;
import defpackage.jx8;
import defpackage.kx8;
import defpackage.mq5;
import defpackage.n35;
import defpackage.ou8;
import defpackage.pq1;
import defpackage.r35;
import defpackage.rj5;
import defpackage.ru8;
import defpackage.su8;
import defpackage.tu8;
import defpackage.wq8;
import defpackage.xz8;
import defpackage.zh4;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/vungle/ads/internal/network/VungleApiClient;", "", "com/vungle/ads/internal/network/u", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class VungleApiClient {

    @Keep
    @NotNull
    private static final String BASE_URL = "https://config.ads.vungle.com/";

    @Keep
    private static final boolean interceptorEnabled = false;
    public final Context a;
    public final com.vungle.ads.internal.platform.f b;
    public final FilePreferences c;
    public e0 d;
    public e0 e;
    public c3 f;
    public j0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m0 f2528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2529i;
    public Boolean j;
    public final Lazy k;
    public ConcurrentHashMap l;
    public r35 m;

    @Keep
    @NotNull
    private static final Set<r35> networkInterceptors = new HashSet();

    @Keep
    @NotNull
    private static final Set<r35> logInterceptors = new HashSet();
    public static final fj5 n = mq5.a(s.a);

    public VungleApiClient(Context context, com.vungle.ads.internal.platform.f fVar, FilePreferences filePreferences) {
        context.getClass();
        fVar.getClass();
        filePreferences.getClass();
        this.a = context;
        this.b = fVar;
        this.c = filePreferences;
        this.f2529i = System.getProperty("http.agent");
        this.k = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new a0(context));
        this.l = new ConcurrentHashMap();
        this.m = new r35() { // from class: jkb
            @Override // defpackage.r35
            public final fx8 intercept(n35 n35Var) {
                return VungleApiClient.a(this.a, n35Var);
            }
        };
        id7 id7Var = new id7();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        id7Var.d(60L, timeUnit);
        id7Var.a(60L, timeUnit);
        r35 r35Var = this.m;
        r35Var.getClass();
        ArrayList arrayList = id7Var.c;
        arrayList.add(r35Var);
        v vVar = new v();
        if (vVar != id7Var.n) {
            id7Var.C = null;
        }
        id7Var.n = vVar;
        if (interceptorEnabled) {
            for (r35 r35Var2 : logInterceptors) {
                r35Var2.getClass();
                arrayList.add(r35Var2);
            }
            for (r35 r35Var3 : networkInterceptors) {
                r35Var3.getClass();
                id7Var.d.add(r35Var3);
            }
        }
        jd7 jd7Var = new jd7(id7Var);
        arrayList.add(new u());
        jd7 jd7Var2 = new jd7(id7Var);
        this.e = new e0(jd7Var);
        this.d = new e0(jd7Var2);
    }

    public static t1 c(boolean z) {
        String value;
        t1 t1Var = new t1(null, null, null, null, null);
        PrivacyManager.INSTANCE.getClass();
        String strB = PrivacyManager.b();
        String str = PrivacyManager.e;
        if (str == null) {
            str = "no_interaction";
        }
        String str2 = str;
        String str3 = PrivacyManager.f;
        String str4 = str3 == null ? "" : str3;
        Long l = PrivacyManager.g;
        t1Var.a = new h1(l != null ? l.longValue() : 0L, strB, str2, str4);
        PrivacyConsent privacyConsent = PrivacyManager.f2543h;
        if (privacyConsent == null || (value = privacyConsent.getValue()) == null) {
            value = PrivacyConsent.UNKNOWN.getValue();
        }
        t1Var.b = new x0(value);
        if (PrivacyManager.c() != COPPA.COPPA_NOTSET) {
            t1Var.c = new a1(PrivacyManager.c().getValue());
        }
        if (PrivacyManager.f()) {
            SharedPreferences sharedPreferences = PrivacyManager.j;
            String string = sharedPreferences != null ? sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "") : null;
            t1Var.e = new k1(string != null ? string : "");
        }
        if (z) {
            t1Var.d = VungleAds.firstPartyData;
        }
        return t1Var;
    }

    public final synchronized c3 a(boolean z) {
        c3 c3VarA;
        String str;
        try {
            c3 c3VarA2 = this.f;
            if (c3VarA2 == null) {
                c3VarA2 = a(this.a);
                this.f = c3VarA2;
            }
            c3VarA = c3.a(c3VarA2);
            b3 b3Var = new b3();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = this.a.getSystemService("window");
            systemService.getClass();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            c3VarA.a(displayMetrics.heightPixels);
            c3VarA.b(displayMetrics.widthPixels);
            j0 j0VarA = this.g;
            if (j0VarA == null) {
                j0VarA = ((com.vungle.ads.internal.platform.c) this.b).a();
            }
            this.g = j0VarA;
            String strA = j0VarA.a();
            j0 j0Var = this.g;
            Boolean boolValueOf = j0Var != null ? Boolean.valueOf(j0Var.b()) : null;
            PrivacyManager.INSTANCE.getClass();
            if (PrivacyManager.e()) {
                if (strA != null) {
                    if ("Amazon".equals(Build.MANUFACTURER)) {
                        b3Var.a(strA);
                    } else {
                        b3Var.f(strA);
                    }
                    c3VarA.a(strA);
                } else {
                    c3VarA.a("");
                }
            }
            if (z || !PrivacyManager.e()) {
                c3VarA.a((String) null);
                b3Var.f(null);
                b3Var.a((String) null);
            }
            boolean zHasSystemFeature = false;
            c3VarA.a(Intrinsics.b(boolValueOf, Boolean.TRUE) ? 1 : 0);
            if (this.j == null) {
                this.j = this.c.a("isPlaySvcAvailable");
            }
            if (this.j == null) {
                this.j = d();
            }
            Boolean bool = this.j;
            b3Var.a(bool != null ? bool.booleanValue() : false);
            if (PrivacyManager.a() != 2) {
                String strB = ((com.vungle.ads.internal.platform.c) this.b).b();
                if (strB != null) {
                    b3Var.b(strB);
                }
                Integer numC = ((com.vungle.ads.internal.platform.c) this.b).c();
                if (numC != null) {
                    b3Var.a(Integer.valueOf(numC.intValue()));
                }
            }
            Intent intentRegisterReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
                int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra > 0 && intExtra2 > 0) {
                    b3Var.a(intExtra / intExtra2);
                }
                int intExtra3 = intentRegisterReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
                if (intExtra3 == -1) {
                    str = "UNKNOWN";
                } else if (intExtra3 == 2 || intExtra3 == 5) {
                    int intExtra4 = intentRegisterReceiver.getIntExtra("plugged", -1);
                    if (intExtra4 == 1) {
                        str = "BATTERY_PLUGGED_AC";
                    } else if (intExtra4 != 2) {
                        str = intExtra4 != 4 ? "BATTERY_PLUGGED_OTHERS" : "BATTERY_PLUGGED_WIRELESS";
                    } else {
                        str = "BATTERY_PLUGGED_USB";
                    }
                } else {
                    str = "NOT_CHARGING";
                }
            } else {
                str = "UNKNOWN";
            }
            b3Var.c(str);
            b3Var.a(((com.vungle.ads.internal.platform.c) this.b).l() ? 1 : 0);
            String strB2 = b();
            if (strB2 != null) {
                b3Var.d(strB2);
            }
            String strC = c();
            if (strC != null) {
                b3Var.e(strC);
            }
            b3Var.i(Locale.getDefault().toString());
            b3Var.h(Locale.getDefault().getLanguage());
            b3Var.j(TimeZone.getDefault().getID());
            b3Var.b(((com.vungle.ads.internal.platform.c) this.b).k());
            b3Var.c(((com.vungle.ads.internal.platform.c) this.b).o() ? 1 : 0);
            boolean zEquals = "Amazon".equals(Build.MANUFACTURER);
            Context context = this.a;
            if (zEquals) {
                zHasSystemFeature = context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
            } else {
                Object systemService2 = context.getSystemService("uimode");
                systemService2.getClass();
                if (((UiModeManager) systemService2).getCurrentModeType() == 4) {
                    zHasSystemFeature = true;
                }
            }
            b3Var.b(zHasSystemFeature);
            this.b.getClass();
            b3Var.a();
            b3Var.b(((com.vungle.ads.internal.platform.c) this.b).m() ? 1 : 0);
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.r()) {
                b3Var.d(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).i()));
                b3Var.b(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).h()));
                b3Var.c(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).g()));
                b3Var.a(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).d()));
            }
            b3Var.g(((com.vungle.ads.internal.platform.c) this.b).f());
            c3VarA.b(this.f2529i);
            c3VarA.a(b3Var);
        } catch (Throwable th) {
            throw th;
        }
        return c3VarA;
    }

    public final n1 b(boolean z) {
        String strA;
        String configExtension = ConfigManager.INSTANCE.getConfigExtension();
        if (configExtension != null && configExtension.length() == 0) {
            configExtension = this.c.getString("config_extension");
        }
        if (z) {
            try {
                strA = ((com.vungle.ads.internal.signals.j) this.k.getValue()).a();
            } catch (Exception e) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Couldn't convert signals for sending. Error: ");
                sbA.append(e.getMessage());
                com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
                strA = null;
            }
        } else {
            strA = null;
        }
        if ((configExtension == null || configExtension.length() == 0) && (strA == null || strA.length() == 0)) {
            return null;
        }
        ConfigManager.INSTANCE.getClass();
        return new n1(configExtension, strA, Long.valueOf(ConfigManager.b()));
    }

    public final Boolean d() {
        Boolean boolValueOf;
        try {
            try {
                GoogleApiAvailabilityLight googleApiAvailabilityLight = GoogleApiAvailabilityLight.getInstance();
                googleApiAvailabilityLight.getClass();
                boolean z = googleApiAvailabilityLight.isGooglePlayServicesAvailable(this.a) == 0;
                boolValueOf = Boolean.valueOf(z);
                try {
                    this.c.a(z, "isPlaySvcAvailable").b();
                    return boolValueOf;
                } catch (Exception unused) {
                    boolean z2 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("VungleApiClient", "Unexpected exception from Play services lib.");
                    return boolValueOf;
                }
            } catch (NoClassDefFoundError unused2) {
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("VungleApiClient", "Play services Not available");
                boolValueOf = Boolean.FALSE;
                try {
                    this.c.a(false, "isPlaySvcAvailable").b();
                } catch (Exception unused3) {
                    boolean z4 = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("VungleApiClient", "Failure to write GPS availability to DB");
                }
                return boolValueOf;
            }
        } catch (Exception unused4) {
            boolValueOf = null;
        }
    }

    public final void d(String str) {
        cg6 cg6VarE;
        str.getClass();
        e0 e0Var = this.e;
        su8 su8Var = tu8.Companion;
        Pattern pattern = cg6.e;
        try {
            cg6VarE = xz8.E(ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        } catch (IllegalArgumentException unused) {
            cg6VarE = null;
        }
        su8Var.getClass();
        e0Var.a(su8.b(str, cg6VarE)).a(new z());
    }

    public final long b(String str) {
        str.getClass();
        Long l = (Long) this.l.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final String b() {
        if (pq1.checkSelfPermission(this.a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.a.getSystemService("connectivity");
        systemService.getClass();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                return "MOBILE";
            }
            if (type == 1 || type == 6) {
                return "WIFI";
            }
            if (type == 7) {
                return "BLUETOOTH";
            }
            if (type != 9) {
                return "UNKNOWN";
            }
            return "ETHERNET";
        }
        return "NONE";
    }

    public final synchronized void c(String str) {
        PackageInfo packageInfo;
        try {
            str.getClass();
            f0.a(str);
            String str2 = "1.0";
            try {
                int i2 = Build.VERSION.SDK_INT;
                Context context = this.a;
                if (i2 >= 33) {
                    packageInfo = context.getPackageManager().getPackageInfo(this.a.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
                    packageInfo.getClass();
                } else {
                    packageInfo = context.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
                    packageInfo.getClass();
                }
                String str3 = packageInfo.versionName;
                str3.getClass();
                str2 = str3;
            } catch (Exception unused) {
            }
            f0.b(str2);
            this.f = a(this.a);
            String packageName = this.a.getPackageName();
            packageName.getClass();
            this.f2528h = new m0(packageName, str2, str);
            this.j = d();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String c() {
        if (pq1.checkSelfPermission(this.a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.a.getSystemService("connectivity");
        systemService.getClass();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        int subtype = activeNetworkInfo.getSubtype();
        if (subtype == 1) {
            return "gprs";
        }
        if (subtype == 2) {
            return "edge";
        }
        if (subtype != 20) {
            switch (subtype) {
                case 4:
                    return "wcdma";
                case 5:
                    return "cdma_evdo_0";
                case 6:
                    return "cdma_evdo_a";
                case 7:
                    return "cdma_1xrtt";
                case 8:
                    return "hsdpa";
                case 9:
                    return "hsupa";
                default:
                    switch (subtype) {
                        case 12:
                            return "cdma_evdo_b";
                        case 13:
                            return "lte";
                        case 14:
                            return "hrpd";
                        default:
                            return "unknown";
                    }
            }
        }
        return "5g";
    }

    public static String a(tu8 tu8Var) {
        String utf8;
        List listA;
        String str;
        try {
            fj5 fj5Var = n;
            try {
                bt0 bt0Var = new bt0();
                if (tu8Var != null) {
                    tu8Var.writeTo(bt0Var);
                    utf8 = bt0Var.readUtf8();
                } else {
                    utf8 = "";
                }
            } catch (Exception unused) {
            }
            q1 q1VarC = ((u1) fj5Var.a(utf8, f94.H(fj5Var.b, wq8.c(u1.class)))).c();
            return (q1VarC == null || (listA = q1VarC.a()) == null || (str = (String) listA.get(0)) == null) ? "" : str;
        } catch (Exception unused2) {
            return "";
        }
    }

    public final boolean a(String str) {
        str.getClass();
        Long l = (Long) this.l.get(str);
        if ((l != null ? l.longValue() : 0L) > System.currentTimeMillis()) {
            return true;
        }
        this.l.remove(str);
        return false;
    }

    public final m a() {
        m0 m0Var = this.f2528h;
        if (m0Var == null) {
            return null;
        }
        u1 u1Var = new u1(a(true), m0Var, c(false));
        n1 n1VarB = b(false);
        if (n1VarB != null) {
            u1Var.a(n1VarB);
        }
        com.vungle.ads.internal.util.m mVar = com.vungle.ads.internal.util.n.a;
        String strConcat = BASE_URL;
        if (!com.vungle.ads.internal.util.n.a(strConcat)) {
            strConcat = "https://config.ads.vungle.com/";
        }
        if (!kotlin.text.d.o(strConcat, "/", false)) {
            strConcat = strConcat.concat("/");
        }
        return this.e.b(f0.d(), strConcat.concat("config"), u1Var);
    }

    public final m a(String str, VungleAdSize vungleAdSize) {
        str.getClass();
        String adsEndpoint = ConfigManager.INSTANCE.getAdsEndpoint();
        u1 u1VarA = a(!ConfigManager.t(), ConfigManager.d());
        q1 q1Var = new q1(kotlin.collections.a.b(str), (Long) null, (String) null, (String) null, (String) null, (d1) null, 126);
        if (vungleAdSize != null) {
            q1Var.a(new u0(vungleAdSize.getCom.tapjoy.TJAdUnitConstants.String.WIDTH java.lang.String(), vungleAdSize.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String()));
        }
        u1VarA.a(q1Var);
        return this.d.a(f0.d(), adsEndpoint, u1VarA);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069  */
    public final m a(String str, VungleAdSize vungleAdSize, VungleCSBData vungleCSBData) {
        d1 d1Var;
        kotlinx.serialization.json.c cVar;
        str.getClass();
        ConfigManager.INSTANCE.getClass();
        String strE = ConfigManager.e();
        u1 u1VarA = a(!ConfigManager.t(), ConfigManager.d());
        if (vungleCSBData != null) {
            Map<String, String> extras = vungleCSBData.getExtras();
            if (extras == null) {
                cVar = null;
            } else {
                if (extras.isEmpty()) {
                    extras = null;
                }
                if (extras != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : extras.entrySet()) {
                        String key = entry.getKey();
                        kotlinx.serialization.json.d dVarC = rj5.c(entry.getValue());
                        key.getClass();
                        dVarC.getClass();
                    }
                    cVar = new kotlinx.serialization.json.c(linkedHashMap);
                } else {
                    cVar = null;
                }
            }
            d1Var = new d1(vungleCSBData.getBidFloor(), vungleCSBData.getPhase(), vungleCSBData.getIsVXWinner(), vungleCSBData.getAuctionId(), vungleCSBData.getCreativeId(), vungleCSBData.getAdUnitId(), cVar != null ? cVar.toString() : null);
        } else {
            d1Var = null;
        }
        q1 q1Var = new q1(kotlin.collections.a.b(str), (Long) null, (String) null, (String) null, (String) null, d1Var, 62);
        if (vungleAdSize != null) {
            q1Var.a(new u0(vungleAdSize.getCom.tapjoy.TJAdUnitConstants.String.WIDTH java.lang.String(), vungleAdSize.getCom.tapjoy.TJAdUnitConstants.String.HEIGHT java.lang.String()));
        }
        u1VarA.a(q1Var);
        return this.d.a(f0.d(), strE, u1VarA);
    }

    public final m a(q1 q1Var) {
        m0 m0Var;
        q1Var.getClass();
        ConfigManager.INSTANCE.getClass();
        String strO = ConfigManager.o();
        if (strO == null || strO.length() == 0 || (m0Var = this.f2528h) == null) {
            return null;
        }
        u1 u1Var = new u1(a(false), m0Var, c(false));
        u1Var.a(q1Var);
        n1 n1VarB = b(false);
        if (n1VarB != null) {
            u1Var.a(n1VarB);
        }
        return this.e.c(f0.d(), strO, u1Var);
    }

    public final d3 a(String str, Map map, String str2, g gVar, com.vungle.ads.internal.util.s sVar) {
        ru8 ru8VarB;
        fx8 fx8VarE;
        cg6 cg6VarE;
        str.getClass();
        gVar.getClass();
        if (!com.vungle.ads.internal.util.n.a(str)) {
            return new d3("Invalid URL", true, false, 4);
        }
        try {
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(new URL(str).getHost()) && URLUtil.isHttpUrl(str)) {
                return new d3("Clear Text Traffic is blocked", false, false, 6);
            }
            try {
                String str3 = this.f2529i;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str3;
                if (str2 != null) {
                    su8 su8Var = tu8.Companion;
                    Pattern pattern = cg6.e;
                    try {
                        cg6VarE = xz8.E(ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
                    } catch (IllegalArgumentException unused) {
                        cg6VarE = null;
                    }
                    su8Var.getClass();
                    ru8VarB = su8.b(str2, cg6VarE);
                } else {
                    ru8VarB = null;
                }
                o oVarA = this.e.a(str4, str, gVar, map, ru8VarB).a();
                if (oVarA == null || !oVarA.c()) {
                    Integer numValueOf = (oVarA == null || (fx8VarE = oVarA.e()) == null) ? null : Integer.valueOf(fx8VarE.d);
                    if (CollectionsKt.H(cd1.i(Integer.valueOf(Sdk.SDKError.Reason.MRAID_ERROR_VALUE), Integer.valueOf(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE), 307, 308), numValueOf)) {
                        AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.NOTIFICATION_REDIRECT, 0L, sVar, str, 2);
                    } else {
                        boolean z = numValueOf != null && new IntRange(500, CommonGatewayClient.CODE_599, 1).h(numValueOf.intValue());
                        StringBuilder sb = new StringBuilder("unsuccessful response, error code: ");
                        sb.append(numValueOf);
                        sb.append(", message: ");
                        sb.append(oVarA != null ? oVarA.d() : null);
                        return new d3(sb.toString(), false, z, 2);
                    }
                }
                return null;
            } catch (Throwable th) {
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "IOException";
                }
                return new d3(localizedMessage, false, true, 2);
            }
        } catch (MalformedURLException e) {
            String localizedMessage2 = e.getLocalizedMessage();
            if (localizedMessage2 == null) {
                localizedMessage2 = "MalformedURLException";
            }
            return new d3(localizedMessage2, true, false, 4);
        }
    }

    public final void a(LinkedBlockingQueue linkedBlockingQueue, com.vungle.ads.internal.y yVar) {
        cg6 cg6VarE;
        linkedBlockingQueue.getClass();
        yVar.getClass();
        ConfigManager.INSTANCE.getClass();
        String strN = ConfigManager.n();
        if (strN.length() == 0) {
            yVar.a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKMetric.Builder builder = (Sdk.SDKMetric.Builder) it.next();
            builder.setSessionId(((com.vungle.ads.internal.signals.j) this.k.getValue()).d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            j3 j3VarA = ConfigManager.a(placementReferenceId);
            if (j3VarA != null) {
                String strC = j3VarA.c();
                if (strC == null) {
                    strC = "";
                }
                builder.setPlacementType(strC);
            }
            String strB = b();
            if (strB != null) {
                builder.setConnectionType(strB);
            }
            String strC2 = c();
            if (strC2 != null) {
                builder.setConnectionTypeDetail(strC2);
            }
            Sdk.SDKMetric sDKMetricBuild = builder.build();
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending Metric: ");
            sbA.append(sDKMetricBuild.getType());
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
            linkedBlockingQueue2.add(sDKMetricBuild);
        }
        Sdk.MetricBatch metricBatchBuild = Sdk.MetricBatch.newBuilder().addAllMetrics(linkedBlockingQueue2).build();
        su8 su8Var = tu8.Companion;
        Pattern pattern = cg6.e;
        try {
            cg6VarE = xz8.E(CommonGatewayClient.HEADER_PROTOBUF);
        } catch (IllegalArgumentException unused) {
            cg6VarE = null;
        }
        byte[] byteArray = metricBatchBuild.toByteArray();
        byteArray.getClass();
        this.e.b(f0.d(), strN, su8.c(su8Var, cg6VarE, byteArray, 0, 12)).a(new y(yVar));
    }

    public final void a(LinkedBlockingQueue linkedBlockingQueue, com.vungle.ads.internal.x xVar) {
        cg6 cg6VarE;
        linkedBlockingQueue.getClass();
        xVar.getClass();
        ConfigManager.INSTANCE.getClass();
        String strH = ConfigManager.h();
        if (strH.length() == 0) {
            xVar.a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKError.Builder builder = (Sdk.SDKError.Builder) it.next();
            builder.setSessionId(((com.vungle.ads.internal.signals.j) this.k.getValue()).d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            j3 j3VarA = ConfigManager.a(placementReferenceId);
            if (j3VarA != null) {
                String strC = j3VarA.c();
                if (strC == null) {
                    strC = "";
                }
                builder.setPlacementType(strC);
            }
            String strB = b();
            if (strB != null) {
                builder.setConnectionType(strB);
            }
            String strC2 = c();
            if (strC2 != null) {
                builder.setConnectionTypeDetail(strC2);
            }
            Sdk.SDKError sDKErrorBuild = builder.build();
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending Error: ");
            sbA.append(sDKErrorBuild.getReason());
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
            linkedBlockingQueue2.add(sDKErrorBuild);
        }
        Sdk.SDKErrorBatch sDKErrorBatchBuild = Sdk.SDKErrorBatch.newBuilder().addAllErrors(linkedBlockingQueue2).build();
        su8 su8Var = tu8.Companion;
        byte[] byteArray = sDKErrorBatchBuild.toByteArray();
        byteArray.getClass();
        Pattern pattern = cg6.e;
        try {
            cg6VarE = xz8.E(CommonGatewayClient.HEADER_PROTOBUF);
        } catch (IllegalArgumentException unused) {
            cg6VarE = null;
        }
        int length = sDKErrorBatchBuild.toByteArray().length;
        su8Var.getClass();
        this.e.a(f0.d(), strH, su8.a(cg6VarE, byteArray, 0, length)).a(new x(xVar));
    }

    public final c3 a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.MODEL;
        str2.getClass();
        String str3 = Build.VERSION.RELEASE;
        str3.getClass();
        c3 c3Var = new c3(str, str2, str3, com.vungle.ads.internal.platform.a.a(context), "Amazon".equals(str) ? "amazon" : "android", displayMetrics.widthPixels, displayMetrics.heightPixels, this.f2529i);
        try {
            String strJ = ((com.vungle.ads.internal.platform.c) this.b).j();
            this.f2529i = strJ;
            c3Var.b(strJ);
            l2 l2Var = new l2(Sdk.SDKMetric.SDKMetricType.USER_AGENT_LOAD_DURATION_MS);
            l2Var.e();
            ((com.vungle.ads.internal.platform.c) this.b).a(new w(this, l2Var));
            j0 j0VarA = this.g;
            if (j0VarA == null) {
                j0VarA = ((com.vungle.ads.internal.platform.c) this.b).a();
            }
            this.g = j0VarA;
            return c3Var;
        } catch (Exception e) {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Cannot Get UserAgent. Setting Default Device UserAgent.");
            sbA.append(e.getLocalizedMessage());
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
            return c3Var;
        }
    }

    public final u1 a(boolean z, boolean z2) {
        u1 u1Var = new u1(a(false), this.f2528h, c(z2), null, null);
        n1 n1VarB = b(z);
        if (n1VarB != null) {
            u1Var.d = n1VarB;
        }
        return u1Var;
    }

    public static final fx8 a(VungleApiClient vungleApiClient, n35 n35Var) {
        fx8 fx8Var;
        vungleApiClient.getClass();
        n35Var.getClass();
        ou8 ou8VarRequest = n35Var.request();
        cg6 cg6VarE = null;
        try {
            try {
                fx8 fx8VarProceed = n35Var.proceed(ou8VarRequest);
                String strC = fx8VarProceed.f.c(CommonGatewayClient.HEADER_RETRY_AFTER);
                if (strC != null && strC.length() != 0) {
                    try {
                        long j = Long.parseLong(strC);
                        if (j > 0) {
                            String strB = ou8VarRequest.a.b();
                            long jCurrentTimeMillis = (j * 1000) + System.currentTimeMillis();
                            if (kotlin.text.d.o(strB, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, false)) {
                                String strA = a(ou8VarRequest.d);
                                if (strA.length() > 0) {
                                    vungleApiClient.l.put(strA, Long.valueOf(jCurrentTimeMillis));
                                }
                            }
                        }
                    } catch (Exception unused) {
                        boolean z = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.a("VungleApiClient", "Retry-After value is not an valid value");
                    }
                }
                return fx8VarProceed;
            } catch (Exception e) {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception: ");
                sbA.append(e.getMessage());
                sbA.append(" for ");
                sbA.append(ou8VarRequest.a);
                com.vungle.ads.internal.util.t.b("VungleApiClient", sbA.toString());
                ArrayList arrayList = new ArrayList(20);
                Protocol protocol = Protocol.HTTP_1_1;
                protocol.getClass();
                jx8 jx8Var = kx8.Companion;
                Pattern pattern = cg6.e;
                try {
                    cg6VarE = xz8.E(ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
                } catch (IllegalArgumentException unused2) {
                }
                jx8Var.getClass();
                fx8Var = new fx8(ou8VarRequest, protocol, "Server is busy", 500, null, new zh4((String[]) arrayList.toArray(new String[0])), jx8.a("{\"Error\":\"Server is busy\"}", cg6VarE), null, null, null, 0L, 0L, null);
                return fx8Var;
            }
        } catch (OutOfMemoryError unused3) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("OOM for ");
            sbA2.append(ou8VarRequest.a);
            com.vungle.ads.internal.util.t.b("VungleApiClient", sbA2.toString());
            kx8.Companion.getClass();
            ix8 ix8VarB = jx8.b(new byte[0], null);
            ArrayList arrayList2 = new ArrayList(20);
            Protocol protocol2 = Protocol.HTTP_1_1;
            protocol2.getClass();
            fx8Var = new fx8(ou8VarRequest, protocol2, "OOM", 500, null, new zh4((String[]) arrayList2.toArray(new String[0])), ix8VarB, null, null, null, 0L, 0L, null);
            return fx8Var;
        }
    }
}
