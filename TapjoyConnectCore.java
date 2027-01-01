package com.tapjoy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.crazymaple.im.config.CmImConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.internal.b1;
import com.tapjoy.internal.e1;
import com.tapjoy.internal.g1;
import com.tapjoy.internal.h1;
import com.tapjoy.internal.i1;
import com.tapjoy.internal.t0;
import com.tapjoy.internal.u0;
import com.tapjoy.internal.v1;
import com.tapjoy.internal.w0;
import com.tapjoy.internal.y0;
import com.tapjoy.internal.z0;
import defpackage.da8;
import defpackage.o7a;
import defpackage.u11;
import java.lang.ref.WeakReference;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TapjoyConnectCore {
    public static TapjoyConnectCore j = new TapjoyConnectCore();
    public PackageManager f;
    public Context a = null;
    public TJConnectListener b = null;
    public boolean c = false;
    public String d = "";
    public String e = "";
    public Hashtable g = TapjoyConnectFlag.CONNECT_FLAG_DEFAULTS;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentLinkedQueue f2470h = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutorService f2471i = Executors.newSingleThreadExecutor();

    public static TapjoyConnectCore getInstance() {
        if (j == null) {
            j = new TapjoyConnectCore();
        }
        return j;
    }

    public final void a(Context context, String str) {
        this.a = context;
        this.f = context.getPackageManager();
        TJApiDecoded.INSTANCE.decode(str);
        TJTracking.INSTANCE.init();
        v1.c.a();
        TJPrivacyPolicy.getInstance().a(context);
        this.f2471i.submit(new o7a(this, 0));
        if (this.g == null) {
            this.g = new Hashtable();
        }
        try {
            PackageManager packageManager = this.f;
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.a.getPackageName(), 128);
                if (applicationInfo == null || applicationInfo.metaData == null) {
                    TapjoyLog.d("No metadata present.");
                } else {
                    for (String str2 : TapjoyConnectFlag.FLAG_ARRAY) {
                        String string = applicationInfo.metaData.getString("tapjoy." + str2);
                        if (string != null) {
                            TapjoyLog.d("Found manifest flag: " + str2 + ", " + string);
                            addConnectFlag(str2, string);
                        }
                    }
                    TapjoyLog.d("Metadata successfully loaded");
                }
            }
        } catch (Exception e) {
            TapjoyLog.e("Error reading manifest meta-data -- " + e);
        }
        int identifier = this.a.getResources().getIdentifier("raw/tapjoy_config", null, this.a.getPackageName());
        if (identifier != 0) {
            try {
                Properties properties = new Properties();
                properties.load(this.a.getResources().openRawResource(identifier));
                Enumeration enumerationKeys = properties.keys();
                while (enumerationKeys.hasMoreElements()) {
                    try {
                        String str3 = (String) enumerationKeys.nextElement();
                        addConnectFlag(str3, (String) properties.get(str3));
                    } catch (ClassCastException unused) {
                        TapjoyLog.e("Error parsing configuration properties in tapjoy_config.txt");
                    }
                }
            } catch (Exception unused2) {
            }
        }
        TJIntegrationCheck.INSTANCE.integrationCheck();
        this.e = TapjoyUtil.getRedirectDomain(getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL));
        if (this.g != null) {
            TapjoyLog.i("Connect Flags:");
            TapjoyLog.i("--------------------");
            for (Map.Entry entry : this.g.entrySet()) {
                TapjoyLog.i("key: " + ((String) entry.getKey()) + ", value: " + Uri.encode(entry.getValue().toString()));
            }
            TapjoyLog.i("hostURL: [" + getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL) + "]");
            TapjoyLog.i("redirectDomain: [" + this.e + "]");
            TapjoyLog.i("--------------------");
        }
        new TapjoyCache(context);
    }

    public void addConnectFlag(String str, String str2) {
        if ((str.equals(TapjoyConnectFlag.SERVICE_URL) || str.equals(TapjoyConnectFlag.PLACEMENT_URL)) && !str2.endsWith("/")) {
            str2 = str2.concat("/");
        }
        this.g.put(str, str2);
    }

    public final void b(int i2, String str) {
        TapjoyUtil.runOnMainThread(new u11(this, i2, str, 22));
    }

    public final /* synthetic */ void c() {
        new TJAppSetId().fetch(this.a, new da8(this, 26));
    }

    public final /* synthetic */ void d() {
        TJTracking.INSTANCE.fetchAdvertisingID(getContext());
    }

    public Map<String, String> getBaseURLParams() {
        String str;
        t0 t0Var = new t0();
        HashMap map = new HashMap();
        g1 g1Var = t0Var.f;
        g1Var.getClass();
        Boolean bool = g1Var.a;
        String str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        if (bool != null) {
            str = bool.booleanValue() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL;
        } else {
            str = null;
        }
        TapjoyUtil.safePut(map, TapjoyConstants.PREF_BELOW_CONSENT_AGE, str, true);
        Boolean bool2 = g1Var.b;
        if (bool2 == null) {
            str2 = null;
        } else if (bool2.booleanValue()) {
            str2 = "1";
        }
        TapjoyUtil.safePut(map, TapjoyConstants.PREF_SUBJECT_TO_GDPR, str2, true);
        TapjoyUtil.safePut(map, TapjoyConstants.PREF_USER_CONSENT, g1Var.c, true);
        TapjoyUtil.safePut(map, TapjoyConstants.PREF_US_PRIVACY, g1Var.d, true);
        t0Var.g.a(map);
        h1 h1Var = t0Var.c;
        if (h1Var != null) {
            TapjoyUtil.safePut(map, TJVerifierKt.TJC_VERIFIER, h1Var.a, true);
            Boolean bool3 = h1Var.b;
            TapjoyUtil.safePut(map, CmImConfig.ENV_DEBUG, bool3 != null ? bool3.toString() : null, true);
            TapjoyUtil.safePut(map, "test_id", h1Var.f, true);
            TapjoyUtil.safePut(map, "install_id", h1Var.g, true);
            TapjoyUtil.safePut(map, "plugin", h1Var.e, true);
            TapjoyUtil.safePut(map, "sdk_type", h1Var.c, true);
            TapjoyUtil.safePut(map, "library_version", h1Var.f2478h, true);
            TapjoyUtil.safePut(map, "library_revision", h1Var.f2479i, true);
            TapjoyUtil.safePut(map, "bridge_version", h1Var.j, true);
            TapjoyUtil.safePut(map, "installed", h1Var.d);
            i1 i1Var = h1Var.k;
            i1Var.getClass();
            TapjoyUtil.safePut(map, "session_id", i1Var.a, true);
            TapjoyUtil.safePut(map, "fq7", i1Var.g);
            TapjoyUtil.safePut(map, "fq30", i1Var.f2480h);
            TapjoyUtil.safePut(map, "session_total_count", i1Var.d);
            TapjoyUtil.safePut(map, "session_total_length", i1Var.e);
            TapjoyUtil.safePut(map, "session_last_at", i1Var.c);
            TapjoyUtil.safePut(map, "session_last_length", i1Var.b);
            TapjoyUtil.safePut(map, "session_duration", i1Var.f);
        }
        com.tapjoy.internal.p0 p0Var = t0Var.d;
        p0Var.getClass();
        TapjoyUtil.safePut(map, MBridgeConstans.APP_ID, p0Var.a, true);
        TapjoyUtil.safePut(map, "app_version", p0Var.d, true);
        TapjoyUtil.safePut(map, "app_group_id", p0Var.f2484h, true);
        TapjoyUtil.safePut(map, "pkg_ver", p0Var.f, true);
        TapjoyUtil.safePut(map, "pkg_rev", p0Var.g, true);
        TapjoyUtil.safePut(map, "pkg_id", p0Var.e, true);
        TapjoyUtil.safePut(map, "category", p0Var.f2485i, true);
        e1 e1Var = p0Var.j;
        e1Var.getClass();
        TapjoyUtil.safePut(map, "cp", e1Var.a, true);
        y0 y0Var = t0Var.e;
        y0Var.getClass();
        TapjoyUtil.safePut(map, "managed_device_id", y0Var.a, true);
        TapjoyUtil.safePut(map, "device_name", y0Var.e, true);
        TapjoyUtil.safePut(map, "device_type", y0Var.b, true);
        TapjoyUtil.safePut(map, "connection_type", y0Var.c, true);
        TapjoyUtil.safePut(map, "connection_subtype", y0Var.d, true);
        TapjoyUtil.safePut(map, "volume", y0Var.f);
        TapjoyUtil.safePut(map, "brightness", y0Var.f2493h);
        TapjoyUtil.safePut(map, "battery", y0Var.g);
        TapjoyUtil.safePut(map, "display_w", y0Var.f2494i);
        TapjoyUtil.safePut(map, "display_h", y0Var.j);
        TapjoyUtil.safePut(map, "display_d", y0Var.k);
        TapjoyUtil.safePut(map, "screen_density", y0Var.k);
        z0 z0Var = y0Var.l;
        z0Var.getClass();
        TapjoyUtil.safePut(map, "country_code", z0Var.a, true);
        b1 b1Var = y0Var.n;
        b1Var.getClass();
        TapjoyUtil.safePut(map, "advertising_id", b1Var.e, true);
        TapjoyUtil.safePut(map, "platform", b1Var.f, true);
        TapjoyUtil.safePut(map, "os_version", b1Var.g, true);
        TapjoyUtil.safePut(map, "language_code", b1Var.a, true);
        TapjoyUtil.safePut(map, "theme", b1Var.f2474i, true);
        TapjoyUtil.safePut(map, "timezone", b1Var.f2473h, true);
        TapjoyUtil.safePut(map, "store", b1Var.b, true);
        TapjoyUtil.safePut(map, "store_view", String.valueOf(b1Var.c), true);
        TapjoyUtil.safePut(map, "ad_tracking_enabled", String.valueOf(b1Var.d), true);
        com.tapjoy.internal.n0 n0Var = b1Var.j;
        n0Var.getClass();
        TapjoyUtil.safePut(map, "android_id", n0Var.d, true);
        TapjoyUtil.safePut(map, "device_manufacturer", n0Var.e, true);
        TapjoyUtil.safePut(map, "installer", n0Var.b, true);
        TapjoyUtil.safePut(map, "ad_id_check_disabled", String.valueOf(n0Var.f2483i), true);
        TapjoyUtil.safePut(map, "legacy_id_fallback_allowed", String.valueOf(n0Var.j), true);
        TapjoyUtil.safePut(map, "packaged_gps_version", n0Var.g, true);
        TapjoyUtil.safePut(map, "device_gps_version", n0Var.f, true);
        TapjoyUtil.safePut(map, "optout_adid", String.valueOf(n0Var.f2482h), true);
        TapjoyUtil.safePut(map, "app_set_id", n0Var.c, true);
        TapjoyUtil.safePut(map, "pkg_sign", n0Var.k, true);
        TapjoyUtil.safePut(map, "screen_layout_size", n0Var.a);
        TapjoyUtil.safePut(map, "avail_disk", n0Var.l);
        TapjoyUtil.safePut(map, "total_disk", n0Var.m);
        TapjoyUtil.safePut(map, "target_sdk", n0Var.q);
        TapjoyUtil.safePut(map, "min_sdk", n0Var.p);
        TapjoyUtil.safePut(map, "ad_unit_theme_changed", String.valueOf(n0Var.n), true);
        TapjoyUtil.safePut(map, "web_theme_changed", String.valueOf(n0Var.o), true);
        u0 u0Var = y0Var.m;
        u0Var.getClass();
        TapjoyUtil.safePut(map, "carrier_name", u0Var.a, true);
        TapjoyUtil.safePut(map, "carrier_country_code", u0Var.c, true);
        TapjoyUtil.safePut(map, "mobile_network_code", u0Var.e, true);
        TapjoyUtil.safePut(map, "mobile_country_code", u0Var.d, true);
        TapjoyUtil.safePut(map, "country_sim", u0Var.f, true);
        TapjoyUtil.safePut(map, "timestamp", Long.valueOf(t0Var.b));
        return map;
    }

    public String getConnectFlagValue(String str) {
        Hashtable hashtable = this.g;
        return (hashtable == null || hashtable.get(str) == null) ? "" : this.g.get(str).toString();
    }

    @Nullable
    public Context getContext() {
        if (this.a == null) {
            Context context = com.tapjoy.internal.h.a;
            if (context == null) {
                WeakReference weakReference = com.tapjoy.internal.h.c.a;
                context = (Context) (weakReference != null ? weakReference.get() : null);
            }
            this.a = context;
        }
        return this.a;
    }

    public String getCustomParameter() {
        return this.d;
    }

    public String getHostURL() {
        return getConnectFlagValue(TapjoyConnectFlag.SERVICE_URL);
    }

    public String getPlacementURL() {
        return getConnectFlagValue(TapjoyConnectFlag.PLACEMENT_URL);
    }

    public String getRedirectDomain() {
        return this.e;
    }

    public boolean isConnected() {
        return this.c;
    }

    public boolean isViewOpen() {
        TapjoyLog.d("isViewOpen: " + this.f2470h.size());
        return !this.f2470h.isEmpty();
    }

    public void release() {
        j = null;
        TapjoyLog.d("Releasing core static instance.");
    }

    public void requestTapjoyConnect(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) {
        if (hashtable != null) {
            this.g.putAll(hashtable);
            com.tapjoy.internal.h0 h0Var = v1.c.a;
            h0Var.getClass();
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : hashtable.entrySet()) {
                String key = (String) com.tapjoy.internal.h0.f.get(entry.getKey());
                if (key == null) {
                    key = entry.getKey();
                }
                h0Var.c.a.remove(key);
                map.put(key, entry.getValue());
            }
            h0Var.d.a = map;
            h0Var.setChanged();
        }
        this.b = tJConnectListener;
        try {
            a(context, str);
            a();
        } catch (TapjoyIntegrationException e) {
            TapjoyLog.e(e.getMessage());
            b(1, e.getMessage());
            com.tapjoy.internal.p.b.notifyObservers(Boolean.FALSE);
        } catch (TapjoyException e2) {
            TapjoyLog.e(e2.getMessage());
            b(2, e2.getMessage());
            com.tapjoy.internal.p.b.notifyObservers(Boolean.FALSE);
        }
    }

    public void setConnected(boolean z) {
        this.c = z;
    }

    public void setCustomParameter(String str) {
        this.d = str;
    }

    public void viewDidClose(String str) {
        TapjoyLog.d("viewDidClose: " + str);
        this.f2470h.remove(str);
        com.tapjoy.internal.p.d.notifyObservers();
    }

    public void viewWillOpen(String str) {
        TapjoyLog.d("viewWillOpen: " + str);
        this.f2470h.offer(str);
    }

    public final /* synthetic */ void b() {
        new w0().a(this.b);
    }

    public final void a() {
        this.f2471i.execute(new o7a(this, 1));
    }

    public final /* synthetic */ void a(String str) {
        TJTracking.INSTANCE.setAppSetID(str);
        this.f2471i.execute(new o7a(this, 2));
    }

    public final /* synthetic */ void a(int i2, String str) {
        TJConnectListener tJConnectListener = this.b;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure(i2, str);
        }
    }
}
