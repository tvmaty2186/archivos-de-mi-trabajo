package com.facebook;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.appevents.FlushReason;
import com.facebook.internal.BoltsMeasurementEventListener;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.g1;
import com.facebook.internal.z0;
import defpackage.a2c;
import defpackage.cg9;
import defpackage.j2b;
import defpackage.j8;
import defpackage.ll;
import defpackage.sf9;
import defpackage.st1;
import defpackage.vz5;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public static final j0 a = new j0();
    public static final HashSet b = cg9.b(LoggingBehavior.DEVELOPER_ERRORS);
    public static Executor c;
    public static volatile String d;
    public static volatile String e;
    public static volatile String f;
    public static volatile Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static com.facebook.internal.s0 f920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Context f921i;
    public static int j;
    public static final ReentrantLock k;
    public static final String l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static final AtomicBoolean p;
    public static volatile String q;
    public static volatile String r;
    public static final g0 s;
    public static boolean t;

    static {
        new AtomicLong(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH);
        j = 64206;
        k = new ReentrantLock();
        l = "v16.0";
        p = new AtomicBoolean(false);
        q = "instagram.com";
        r = "facebook.com";
        s = new g0(1);
    }

    public static final Context a() {
        com.facebook.appevents.g.r();
        Context context = f921i;
        if (context != null) {
            return context;
        }
        Intrinsics.h("applicationContext");
        throw null;
    }

    public static final String b() {
        com.facebook.appevents.g.r();
        String str = d;
        if (str != null) {
            return str;
        }
        g0.f("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        return null;
    }

    public static final String c() {
        com.facebook.appevents.g.r();
        String str = f;
        if (str != null) {
            return str;
        }
        g0.f("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        return null;
    }

    public static final Executor d() {
        ReentrantLock reentrantLock = k;
        reentrantLock.lock();
        try {
            if (c == null) {
                c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            Executor executor = c;
            if (executor != null) {
                return executor;
            }
            j2b.h("Required value was null.");
            return null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String e() {
        String str = l;
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str}, 1));
        return str;
    }

    public static final String f() {
        AccessToken.Companion.getClass();
        AccessToken accessTokenD = e.d();
        String graphDomain = accessTokenD != null ? accessTokenD.getGraphDomain() : null;
        String str = r;
        if (graphDomain != null) {
            if (graphDomain.equals("gaming")) {
                return kotlin.text.d.u(str, "facebook.com", "fb.gg", false);
            }
            if (graphDomain.equals("instagram")) {
                return kotlin.text.d.u(str, "facebook.com", "instagram.com", false);
            }
        }
        return str;
    }

    public static final boolean g(Context context) {
        context.getClass();
        com.facebook.appevents.g.r();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean h() {
        return t;
    }

    public static final void i(LoggingBehavior loggingBehavior) {
        loggingBehavior.getClass();
        synchronized (b) {
        }
    }

    public static final void j(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            applicationInfo.getClass();
            if (applicationInfo.metaData == null) {
                return;
            }
            if (d == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String lowerCase = str.toLowerCase(locale);
                    lowerCase.getClass();
                    if (kotlin.text.d.y(lowerCase, "fb", false)) {
                        d = str.substring(2);
                    } else {
                        d = str;
                    }
                } else if (obj instanceof Number) {
                    g0.f("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                    return;
                }
            }
            if (e == null) {
                e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f == null) {
                f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (j == 64206) {
                j = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (g == null) {
                g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final synchronized void k(Context context) {
        context.getClass();
        l(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006d A[Catch: all -> 0x0014, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073 A[Catch: all -> 0x0014, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x008f A[Catch: all -> 0x0014, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009b A[Catch: all -> 0x0014, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x009f A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 A[Catch: all -> 0x0014, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x013c A[Catch: all -> 0x0014, TRY_ENTER, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0142 A[Catch: all -> 0x0014, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x0010, B:14:0x001a, B:16:0x0033, B:18:0x003a, B:20:0x0040, B:22:0x0044, B:24:0x004a, B:32:0x006d, B:33:0x006f, B:35:0x0073, B:37:0x0077, B:39:0x007d, B:41:0x0081, B:45:0x0092, B:47:0x009b, B:49:0x009f, B:55:0x00b4, B:56:0x00b8, B:57:0x00bd, B:58:0x00be, B:60:0x00ca, B:63:0x013c, B:64:0x0141, B:42:0x0089, B:43:0x008e, B:44:0x008f, B:65:0x0142, B:66:0x0147, B:30:0x0068, B:67:0x0148, B:68:0x014f, B:69:0x0150, B:70:0x0157, B:71:0x0158, B:72:0x015d, B:52:0x00aa, B:27:0x005b), top: B:77:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final synchronized void l(Context context, final vz5 vz5Var) {
        Context context2;
        com.facebook.appevents.internal.a aVarU;
        int i2;
        Context context3;
        Context context4;
        Application application;
        context.getClass();
        AtomicBoolean atomicBoolean = p;
        if (atomicBoolean.get()) {
            if (vz5Var != null) {
                vz5Var.b();
            }
            return;
        }
        boolean zA = false;
        com.facebook.appevents.g.j(context, false);
        context.checkCallingOrSelfPermission("android.permission.INTERNET");
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        f921i = applicationContext;
        com.facebook.appevents.g.d(context);
        Context context5 = f921i;
        if (context5 == null) {
            Intrinsics.h("applicationContext");
            throw null;
        }
        j(context5);
        String str = d;
        if (str == null || str.length() == 0) {
            throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = f;
        if (str2 == null || str2.length() == 0) {
            throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        atomicBoolean.set(true);
        y0 y0Var = y0.a;
        if (!st1.a.contains(y0.class)) {
            try {
                y0.a.e();
                zA = y0.d.a();
            } catch (Throwable th) {
                st1.a(y0.class, th);
            }
            if (zA) {
                t = true;
            }
            context2 = f921i;
            if (context2 != null) {
                Intrinsics.h("applicationContext");
                throw null;
            }
            if (context2 instanceof Application) {
                com.facebook.appevents.iap.g.g();
            } else {
                com.facebook.appevents.iap.g.g();
            }
            aVarU = com.facebook.appevents.internal.a.b.u();
            i2 = 2;
            if (aVarU != null) {
                context4 = f921i;
                if (context4 != null) {
                    Intrinsics.h("applicationContext");
                    throw null;
                }
                application = (Application) context4;
                if (!st1.a.contains(aVarU)) {
                    application.registerActivityLifecycleCallbacks(new sf9(i2));
                }
            }
            com.facebook.internal.c0.d();
            z0.r();
            BoltsMeasurementEventListener boltsMeasurementEventListener = BoltsMeasurementEventListener.b;
            context3 = f921i;
            if (context3 != null) {
                Intrinsics.h("applicationContext");
                throw null;
            }
            com.facebook.appevents.g.h(context3);
            h0 h0Var = new h0();
            com.facebook.internal.s0 s0Var = new com.facebook.internal.s0();
            s0Var.b = new CountDownLatch(1);
            d().execute(new FutureTask(new ll(10, s0Var, h0Var)));
            f920h = s0Var;
            com.facebook.internal.w.a(new g0(i2), FeatureManager$Feature.Instrument);
            com.facebook.internal.w.a(new g0(3), FeatureManager$Feature.AppEvents);
            com.facebook.internal.w.a(new g0(4), FeatureManager$Feature.ChromeCustomTabsPrefetching);
            com.facebook.internal.w.a(new g0(5), FeatureManager$Feature.IgnoreAppSwitchToLoggedOut);
            com.facebook.internal.w.a(new g0(6), FeatureManager$Feature.BypassAppSwitch);
            d().execute(new FutureTask(new Callable() { // from class: com.facebook.i0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AccessToken accessTokenB;
                    Profile profile;
                    String string;
                    vz5 vz5Var2 = vz5Var;
                    j0 j0Var = j0.a;
                    m mVarJ = m.f.j();
                    SharedPreferences sharedPreferences = (SharedPreferences) mVarJ.b.a;
                    if (!sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") || (string = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) == null) {
                        accessTokenB = null;
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            AccessToken.Companion.getClass();
                            accessTokenB = e.b(jSONObject);
                        } catch (JSONException unused) {
                            accessTokenB = null;
                        }
                    }
                    if (accessTokenB != null) {
                        mVarJ.d(accessTokenB, false);
                    }
                    v0 v0VarK = v0.d.k();
                    String string2 = ((SharedPreferences) v0VarK.b.a).getString("com.facebook.ProfileManager.CachedProfile", null);
                    if (string2 != null) {
                        try {
                            profile = new Profile(new JSONObject(string2));
                        } catch (JSONException unused2) {
                            profile = null;
                        }
                    } else {
                        profile = null;
                    }
                    if (profile != null) {
                        v0VarK.a(profile, false);
                    }
                    AccessToken.Companion.getClass();
                    if (e.f()) {
                        Profile.Companion.getClass();
                        if (u0.b() == null) {
                            u0.a();
                        }
                    }
                    if (vz5Var2 != null) {
                        vz5Var2.b();
                    }
                    Context contextA = j0.a();
                    String str3 = j0.d;
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = com.facebook.appevents.k.c;
                    if (y0.c()) {
                        com.facebook.appevents.k kVar = new com.facebook.appevents.k(contextA, str3);
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.k.b();
                        if (scheduledThreadPoolExecutorB == null) {
                            j2b.h("Required value was null.");
                            return null;
                        }
                        scheduledThreadPoolExecutorB.execute(new a2c(6, contextA, kVar));
                    }
                    if (!st1.a.contains(y0.class)) {
                        try {
                            Context contextA2 = j0.a();
                            ApplicationInfo applicationInfo = contextA2.getPackageManager().getApplicationInfo(contextA2.getPackageName(), 128);
                            applicationInfo.getClass();
                            Bundle bundle = applicationInfo.metaData;
                            if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                                com.facebook.appevents.k kVar2 = new com.facebook.appevents.k(contextA2, (String) null);
                                Bundle bundle2 = new Bundle();
                                if (!g1.u()) {
                                    bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                }
                                if (y0.c()) {
                                    kVar2.d(bundle2, "fb_auto_applink");
                                }
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                        } catch (Throwable th2) {
                            st1.a(y0.class, th2);
                        }
                    }
                    Context applicationContext2 = j0.a().getApplicationContext();
                    applicationContext2.getClass();
                    com.facebook.appevents.k kVar3 = new com.facebook.appevents.k(applicationContext2, (String) null);
                    if (!st1.a.contains(kVar3)) {
                        try {
                            com.facebook.appevents.h.c(FlushReason.EXPLICIT);
                        } catch (Throwable th3) {
                            st1.a(kVar3, th3);
                        }
                    }
                    return null;
                }
            }));
            return;
        }
        if (zA) {
            t = true;
        }
        context2 = f921i;
        if (context2 != null) {
            Intrinsics.h("applicationContext");
            throw null;
        }
        if ((context2 instanceof Application) || !y0.c()) {
            com.facebook.appevents.iap.g.g();
        } else {
            Context context6 = f921i;
            if (context6 == null) {
                Intrinsics.h("applicationContext");
                throw null;
            }
            j8.c((Application) context6, d);
        }
        aVarU = com.facebook.appevents.internal.a.b.u();
        i2 = 2;
        if (aVarU != null) {
            context4 = f921i;
            if (context4 != null) {
                Intrinsics.h("applicationContext");
                throw null;
            }
            application = (Application) context4;
            if (!st1.a.contains(aVarU)) {
                try {
                    application.registerActivityLifecycleCallbacks(new sf9(i2));
                } catch (Throwable th2) {
                    st1.a(aVarU, th2);
                }
            }
        }
        com.facebook.internal.c0.d();
        z0.r();
        BoltsMeasurementEventListener boltsMeasurementEventListener2 = BoltsMeasurementEventListener.b;
        context3 = f921i;
        if (context3 != null) {
            Intrinsics.h("applicationContext");
            throw null;
        }
        com.facebook.appevents.g.h(context3);
        h0 h0Var2 = new h0();
        com.facebook.internal.s0 s0Var2 = new com.facebook.internal.s0();
        s0Var2.b = new CountDownLatch(1);
        d().execute(new FutureTask(new ll(10, s0Var2, h0Var2)));
        f920h = s0Var2;
        com.facebook.internal.w.a(new g0(i2), FeatureManager$Feature.Instrument);
        com.facebook.internal.w.a(new g0(3), FeatureManager$Feature.AppEvents);
        com.facebook.internal.w.a(new g0(4), FeatureManager$Feature.ChromeCustomTabsPrefetching);
        com.facebook.internal.w.a(new g0(5), FeatureManager$Feature.IgnoreAppSwitchToLoggedOut);
        com.facebook.internal.w.a(new g0(6), FeatureManager$Feature.BypassAppSwitch);
        d().execute(new FutureTask(new Callable() { // from class: com.facebook.i0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AccessToken accessTokenB;
                Profile profile;
                String string;
                vz5 vz5Var2 = vz5Var;
                j0 j0Var = j0.a;
                m mVarJ = m.f.j();
                SharedPreferences sharedPreferences = (SharedPreferences) mVarJ.b.a;
                if (!sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") || (string = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) == null) {
                    accessTokenB = null;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        AccessToken.Companion.getClass();
                        accessTokenB = e.b(jSONObject);
                    } catch (JSONException unused) {
                        accessTokenB = null;
                    }
                }
                if (accessTokenB != null) {
                    mVarJ.d(accessTokenB, false);
                }
                v0 v0VarK = v0.d.k();
                String string2 = ((SharedPreferences) v0VarK.b.a).getString("com.facebook.ProfileManager.CachedProfile", null);
                if (string2 != null) {
                    try {
                        profile = new Profile(new JSONObject(string2));
                    } catch (JSONException unused2) {
                        profile = null;
                    }
                } else {
                    profile = null;
                }
                if (profile != null) {
                    v0VarK.a(profile, false);
                }
                AccessToken.Companion.getClass();
                if (e.f()) {
                    Profile.Companion.getClass();
                    if (u0.b() == null) {
                        u0.a();
                    }
                }
                if (vz5Var2 != null) {
                    vz5Var2.b();
                }
                Context contextA = j0.a();
                String str3 = j0.d;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = com.facebook.appevents.k.c;
                if (y0.c()) {
                    com.facebook.appevents.k kVar = new com.facebook.appevents.k(contextA, str3);
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = com.facebook.appevents.k.b();
                    if (scheduledThreadPoolExecutorB == null) {
                        j2b.h("Required value was null.");
                        return null;
                    }
                    scheduledThreadPoolExecutorB.execute(new a2c(6, contextA, kVar));
                }
                if (!st1.a.contains(y0.class)) {
                    try {
                        Context contextA2 = j0.a();
                        ApplicationInfo applicationInfo = contextA2.getPackageManager().getApplicationInfo(contextA2.getPackageName(), 128);
                        applicationInfo.getClass();
                        Bundle bundle = applicationInfo.metaData;
                        if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                            com.facebook.appevents.k kVar2 = new com.facebook.appevents.k(contextA2, (String) null);
                            Bundle bundle2 = new Bundle();
                            if (!g1.u()) {
                                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                            }
                            if (y0.c()) {
                                kVar2.d(bundle2, "fb_auto_applink");
                            }
                        }
                    } catch (PackageManager.NameNotFoundException unused3) {
                    } catch (Throwable th3) {
                        st1.a(y0.class, th3);
                    }
                }
                Context applicationContext2 = j0.a().getApplicationContext();
                applicationContext2.getClass();
                com.facebook.appevents.k kVar3 = new com.facebook.appevents.k(applicationContext2, (String) null);
                if (!st1.a.contains(kVar3)) {
                    try {
                        com.facebook.appevents.h.c(FlushReason.EXPLICIT);
                    } catch (Throwable th4) {
                        st1.a(kVar3, th4);
                    }
                }
                return null;
            }
        }));
        return;
        throw th;
    }
}
