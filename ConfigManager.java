package com.vungle.ads.internal;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import defpackage.f94;
import defpackage.fj5;
import defpackage.rm1;
import defpackage.wq8;
import defpackage.yz0;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/vungle/ads/internal/ConfigManager;", "", "", "getAdsEndpoint", "getConfigExtension", "<init>", "()V", "com/vungle/ads/internal/q0", "Lcom/vungle/ads/internal/network/VungleApiClient;", "vungleApiClient", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class ConfigManager {
    public static volatile com.vungle.ads.internal.model.w2 a;
    public static volatile Map b;
    public static volatile com.vungle.ads.internal.model.i2 c;
    public static volatile List d;
    public static volatile String e;
    public static Map f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f2505h;

    @NotNull
    public static final ConfigManager INSTANCE = new ConfigManager();
    public static final Lazy g = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, u0.a);

    private ConfigManager() {
    }

    public static Map a(Context context, com.vungle.ads.internal.model.w2 w2Var, q0 q0Var, k2 k2Var, ServiceLocator serviceLocator, FilePreferences filePreferences) throws Throwable {
        Boolean bool;
        FilePreferences filePreferences2;
        com.vungle.ads.internal.model.s2 s2Var;
        Boolean bool2;
        com.vungle.ads.internal.model.s2 s2Var2;
        Integer num;
        a = w2Var;
        if (q0Var != q0.AD_RESPONSE) {
            b = w2Var != null ? w2Var.e() : null;
        }
        c = w2Var != null ? w2Var.c() : null;
        d = w2Var != null ? w2Var.d() : null;
        VungleApiClient vungleApiClient = (VungleApiClient) serviceLocator.getService(VungleApiClient.class);
        com.vungle.ads.internal.executor.a aVar = (com.vungle.ads.internal.executor.a) serviceLocator.getService(com.vungle.ads.internal.executor.a.class);
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        com.vungle.ads.internal.executor.j jVarE = ((com.vungle.ads.internal.executor.d) aVar).e();
        com.vungle.ads.internal.model.w2 w2Var2 = a;
        boolean zBooleanValue = true;
        int iIntValue = (w2Var2 == null || (s2Var2 = w2Var2.d) == null || (num = s2Var2.a) == null) ? 1 : num.intValue();
        com.vungle.ads.internal.model.w2 w2Var3 = a;
        analyticsClient.a(vungleApiClient, jVarE, iIntValue, (w2Var3 == null || (s2Var = w2Var3.d) == null || (bool2 = s2Var.b) == null) ? false : bool2.booleanValue());
        if (q0Var != q0.INIT_CACHED && w2Var != null) {
            a(w2Var, filePreferences);
            String strA = w2Var.a();
            if (strA != null) {
                ConfigManager configManager = INSTANCE;
                configManager.getClass();
                context.getClass();
                synchronized (configManager) {
                    e = strA;
                    Unit unit = Unit.a;
                }
                ServiceLocator serviceLocatorA = s1.a();
                if (serviceLocatorA != null && (filePreferences2 = (FilePreferences) serviceLocatorA.getService(FilePreferences.class)) != null) {
                    filePreferences2.a("config_extension", strA).b();
                }
            }
        }
        if (k2Var != null) {
            AnalyticsClient.a(analyticsClient, k2Var, (com.vungle.ads.internal.util.s) null, 6);
        }
        PrivacyManager privacyManager = PrivacyManager.INSTANCE;
        com.vungle.ads.internal.model.w2 w2Var4 = a;
        if (w2Var4 != null && (bool = w2Var4.f2526h) != null) {
            zBooleanValue = bool.booleanValue();
        }
        privacyManager.getClass();
        PrivacyManager.a(zBooleanValue);
        Map mapE = w2Var != null ? w2Var.e() : null;
        if (mapE == null || mapE.isEmpty() || Intrinsics.b(mapE, f)) {
            return null;
        }
        f = mapE;
        return mapE;
    }

    public static long b() {
        Long l;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (l = w2Var.p) == null) {
            return -1L;
        }
        return l.longValue();
    }

    public static void c() {
        ServiceLocator serviceLocator;
        Map map = b;
        if (map == null || map.isEmpty() || (serviceLocator = ServiceLocator.INSTANCE) == null) {
            return;
        }
        ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) serviceLocator.getService(com.vungle.ads.internal.executor.a.class))).a.execute(new rm1(map, (com.vungle.ads.internal.downloader.t) serviceLocator.getService(com.vungle.ads.internal.downloader.t.class)));
    }

    public static boolean d() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.n) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static String e() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.e : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.a : str;
    }

    public static int f() {
        com.vungle.ads.internal.model.b2 b2Var;
        Integer num;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (b2Var = w2Var.a) == null || (num = b2Var.b) == null) {
            return 3;
        }
        return num.intValue();
    }

    public static long g() {
        com.vungle.ads.internal.model.b2 b2Var;
        Long l;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (b2Var = w2Var.a) == null || (l = b2Var.a) == null) {
            return 1048576000L;
        }
        return l.longValue() * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    public static String h() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.c : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.b : str;
    }

    public static String i() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.e;
    }

    public static String j() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.f;
    }

    public static String k() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.c;
    }

    public static String l() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.b;
    }

    public static boolean m() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null || (bool = l2Var.a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static String n() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.d : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.c : str;
    }

    public static String o() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        if (i2Var != null) {
            return i2Var.b;
        }
        return null;
    }

    public static com.vungle.ads.internal.model.o2 p() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.p2 p2Var;
        LinkedHashMap linkedHashMap = com.vungle.ads.internal.model.o2.b;
        com.vungle.ads.internal.model.w2 w2Var = a;
        return (com.vungle.ads.internal.model.o2) com.vungle.ads.internal.model.o2.b.get((w2Var == null || (v2Var = w2Var.f) == null || (p2Var = v2Var.b) == null) ? null : p2Var.a);
    }

    public static boolean q() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.s) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean r() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static boolean s() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.o) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean t() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.m) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @NotNull
    public final String getAdsEndpoint() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.a : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.DEFAULT_ADS_ENDPOINT : str;
    }

    @NotNull
    public final String getConfigExtension() {
        String str = e;
        return str == null ? "" : str;
    }

    public static void b(String str) {
        str.getClass();
        f2505h = str;
    }

    public final void a(Context context, com.vungle.ads.internal.model.w2 w2Var, q0 q0Var, k2 k2Var) {
        Long l;
        char c2;
        context.getClass();
        q0Var.getClass();
        try {
            synchronized (this) {
                try {
                    ServiceLocator serviceLocatorA = s1.a();
                    if (serviceLocatorA == null) {
                        return;
                    }
                    FilePreferences filePreferences = (FilePreferences) serviceLocatorA.getService(FilePreferences.class);
                    INSTANCE.getClass();
                    if (w2Var == null || (l = w2Var.p) == null || l.longValue() == -1) {
                        c2 = 0;
                    } else {
                        c2 = w2Var.c == null ? (char) 1 : (char) 2;
                    }
                    if (c2 == 0) {
                        boolean z = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.b("ConfigManager", "Config is not available.");
                        return;
                    }
                    if (c2 != 1) {
                        Map mapA = a(context, w2Var, q0Var, k2Var, serviceLocatorA, filePreferences);
                        Unit unit = Unit.a;
                        if (mapA != null) {
                            a(mapA);
                            return;
                        }
                        return;
                    }
                    if (q0Var != q0.INIT_CACHED && w2Var != null) {
                        Long l2 = w2Var.p;
                        long jLongValue = l2 != null ? l2.longValue() : -1L;
                        com.vungle.ads.internal.model.w2 w2Var2 = a;
                        if (w2Var2 != null) {
                            w2Var2.p = Long.valueOf(jLongValue);
                        }
                        com.vungle.ads.internal.model.w2 w2Var3 = a;
                        if (w2Var3 != null) {
                            a(w2Var3, filePreferences);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while validating config: ");
            sbA.append(e2.getMessage());
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
        }
    }

    public static void a(Map map) {
        ServiceLocator serviceLocator = ServiceLocator.INSTANCE;
        if (serviceLocator == null) {
            return;
        }
        ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) serviceLocator.getService(com.vungle.ads.internal.executor.a.class))).a.execute(new rm1((com.vungle.ads.internal.downloader.t) serviceLocator.getService(com.vungle.ads.internal.downloader.t.class), map));
    }

    public static final void a(Map map, com.vungle.ads.internal.downloader.t tVar) {
        tVar.getClass();
        Set<String> setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : setKeySet) {
            tVar.getClass();
            String strA = com.vungle.ads.internal.downloader.t.a(str);
            if (strA != null) {
                arrayList.add(strA);
            }
        }
        tVar.a(CollectionsKt.t0(arrayList));
        tVar.a(map);
    }

    public static final void a(com.vungle.ads.internal.downloader.t tVar, Map map) {
        tVar.getClass();
        map.getClass();
        tVar.b(map);
    }

    public static j3 a(String str) {
        List list = d;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.b(((j3) obj2).b(), str)) {
                obj = obj2;
                break;
            }
        }
        return (j3) obj;
    }

    public static com.vungle.ads.internal.model.w2 a(FilePreferences filePreferences, String str) {
        Long lA;
        filePreferences.getClass();
        str.getClass();
        try {
            String string = filePreferences.getString("config_app_id");
            if (string != null && string.length() != 0 && string.equalsIgnoreCase(str)) {
                String string2 = filePreferences.getString("config_response");
                if (string2 == null) {
                    return null;
                }
                long jA = filePreferences.a("config_update_time", 0L);
                INSTANCE.getClass();
                fj5 fj5Var = (fj5) g.getValue();
                com.vungle.ads.internal.model.w2 w2Var = (com.vungle.ads.internal.model.w2) fj5Var.a(string2, f94.H(fj5Var.b, wq8.c(com.vungle.ads.internal.model.w2.class)));
                com.vungle.ads.internal.model.f2 f2VarB = w2Var.b();
                if (((f2VarB == null || (lA = f2VarB.a()) == null) ? -1L : lA.longValue()) + jA < System.currentTimeMillis()) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("ConfigManager", "cache config expired. re-config");
                    return null;
                }
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("ConfigManager", "use cache config.");
                return w2Var;
            }
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("ConfigManager", "app id mismatch, re-config");
            return null;
        } catch (Exception e2) {
            boolean z4 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while parsing cached config: ");
            sbA.append(e2.getMessage());
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
            return null;
        }
    }

    public static void a(com.vungle.ads.internal.model.w2 w2Var, FilePreferences filePreferences) {
        w2Var.getClass();
        filePreferences.getClass();
        try {
            String str = f2505h;
            if (str != null) {
                filePreferences.a("config_app_id", str);
                filePreferences.b("config_update_time", System.currentTimeMillis());
                fj5 fj5Var = (fj5) g.getValue();
                filePreferences.a("config_response", fj5Var.b(f94.H(fj5Var.b, wq8.c(com.vungle.ads.internal.model.w2.class)), w2Var));
                filePreferences.b();
                return;
            }
            Intrinsics.h("applicationId");
            throw null;
        } catch (Exception e2) {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception: ");
            sbA.append(e2.getMessage());
            sbA.append(" for updating cached config");
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
        }
    }

    public final void a() {
        synchronized (this) {
            c = null;
            d = null;
            a = null;
            b = null;
            e = null;
            f = null;
            Unit unit = Unit.a;
        }
    }

    public static void a(Context context, p2 p2Var) {
        context.getClass();
        p2Var.getClass();
        try {
            com.vungle.ads.internal.network.m mVarA = ((VungleApiClient) kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new r0(context)).getValue()).a();
            if (mVarA != null) {
                mVarA.a(new s0(context, p2Var));
            }
        } catch (Throwable th) {
            if (th instanceof UnknownHostException ? true : th instanceof SecurityException) {
                new NetworkUnreachable(yz0.i(th, com.iab.omid.library.vungle.internal.l.a("Config unknown: "))).logErrorNoReturnValue$vungle_ads_release();
            } else {
                new NetworkUnreachable(yz0.i(th, com.iab.omid.library.vungle.internal.l.a("Config: "))).logErrorNoReturnValue$vungle_ads_release();
            }
            p2Var.invoke(Boolean.FALSE);
        }
    }
}
