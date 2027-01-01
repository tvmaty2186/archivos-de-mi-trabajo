package com.vungle.ads.internal;

import android.content.Context;
import android.os.Handler;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.dd1;
import defpackage.fj5;
import defpackage.js1;
import defpackage.p6c;
import defpackage.pq1;
import defpackage.q4c;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v2 {
    public AtomicBoolean a = new AtomicBoolean(false);
    public AtomicBoolean b = new AtomicBoolean(false);
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final l2 d = new l2(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v9, types: [kotlin.collections.EmptyList] */
    public static final void a(v2 v2Var, Context context, String str, Lazy lazy) {
        boolean z;
        ?? arrayList;
        v2Var.getClass();
        context.getClass();
        str.getClass();
        lazy.getClass();
        v2Var.getClass();
        int i2 = 0;
        boolean z2 = pq1.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        boolean z3 = pq1.checkSelfPermission(context, "android.permission.INTERNET") == 0;
        if (!z2 || !z3) {
            boolean z4 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("VungleInitializer", "Network permissions not granted");
            Handler handler = com.vungle.ads.internal.util.y.a;
            com.vungle.ads.internal.util.y.a(new s2(v2Var));
            return;
        }
        PrivacyManager.INSTANCE.a(context);
        ((VungleApiClient) lazy.getValue()).c(str);
        try {
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            Lazy lazyA = kotlin.a.a(lazyThreadSafetyMode, new m2(context));
            ConfigManager configManager = ConfigManager.INSTANCE;
            FilePreferences filePreferences = (FilePreferences) lazyA.getValue();
            configManager.getClass();
            com.vungle.ads.internal.model.w2 w2VarA = ConfigManager.a(filePreferences, str);
            if (w2VarA != null) {
                configManager.a(context, w2VarA, q0.INIT_CACHED, null);
                ConfigManager.c();
                z = true;
            } else {
                z = false;
            }
            File[] fileArrListFiles = ((PathProvider) kotlin.a.a(lazyThreadSafetyMode, new n2(context)).getValue()).getVmDir().listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList2 = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        arrayList2.add(file);
                    }
                }
                arrayList = new ArrayList(dd1.o(arrayList2, 10));
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    arrayList.add(((File) obj).getName());
                }
            } else {
                arrayList = EmptyList.INSTANCE;
            }
            Lazy lazyA2 = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new o2(context));
            boolean z5 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleInitializer", "Running cleanup jobs.");
            ((com.vungle.ads.internal.task.r) ((com.vungle.ads.internal.task.g) lazyA2.getValue())).a(com.vungle.ads.internal.task.a.a(null, arrayList, 1));
            v2Var.a.set(true);
            v2Var.b();
            a(context);
            if (z) {
                return;
            }
            ConfigManager configManager2 = ConfigManager.INSTANCE;
            p2 p2Var = new p2(v2Var, context);
            configManager2.getClass();
            ConfigManager.a(context, p2Var);
        } catch (Throwable th) {
            boolean z6 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleInitializer", "Cannot get config", th);
        }
    }

    public final void b() throws Throwable {
        this.b.set(false);
        this.d.a(Sdk.SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);
        this.d.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.d, (com.vungle.ads.internal.util.s) null, 6);
        boolean z = com.vungle.ads.internal.util.u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onSuccess ");
        sbA.append(Thread.currentThread().getId());
        com.vungle.ads.internal.util.t.a("VungleInitializer", sbA.toString());
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new u2(this));
    }

    public final void a(Context context, String str, InitializationListener initializationListener) {
        str.getClass();
        context.getClass();
        initializationListener.getClass();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, new k2(Sdk.SDKMetric.SDKMetricType.SDK_INIT_API), (com.vungle.ads.internal.util.s) null, 6);
        this.d.e();
        this.c.add(initializationListener);
        if (!StringsKt.V(str)) {
            int i2 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '.') {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    if (com.vungle.ads.internal.util.z.a()) {
                        boolean z = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.b("VungleInitializer", "Init: SDK is supported only for API versions 25 and above.");
                        a(new SdkVersionTooLow("Init: SDK is supported only for API versions 25 and above.").logError$vungle_ads_release());
                        return;
                    }
                    ConfigManager.INSTANCE.getClass();
                    ConfigManager.b(str);
                    if (this.a.get()) {
                        boolean z2 = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.a("VungleInitializer", "init already complete");
                        b();
                        return;
                    } else if (this.b.getAndSet(true)) {
                        boolean z3 = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.a("VungleInitializer", "init already in progress");
                        return;
                    } else {
                        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
                        ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) kotlin.a.a(lazyThreadSafetyMode, new q2(context)).getValue())).b().a(new q4c(this, context, str, kotlin.a.a(lazyThreadSafetyMode, new r2(context)), 7), new p6c(this, 3));
                        return;
                    }
                }
            }
        }
        StringBuilder sbO = js1.o("App id invalid: ", str, ", package name: ");
        sbO.append(context.getPackageName());
        a(new InvalidAppId(sbO.toString()).logError$vungle_ads_release());
    }

    public static final void a(v2 v2Var) {
        v2Var.getClass();
        v2Var.a(new OutOfMemory("Config: Out of Memory").logError$vungle_ads_release());
    }

    public final void a(VungleError vungleError) {
        this.b.set(false);
        String localizedMessage = vungleError.getLocalizedMessage();
        if (localizedMessage == null) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception code is ");
            sbA.append(vungleError.getCode());
            localizedMessage = sbA.toString();
        }
        this.d.a(Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS);
        this.d.d();
        AnalyticsClient.INSTANCE.a(this.d, (com.vungle.ads.internal.util.s) null, localizedMessage);
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new t2(this, vungleError));
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleInitializer", localizedMessage);
    }

    public final void a() {
        s1 s1Var = ServiceLocator.d;
        ServiceLocator serviceLocator = ServiceLocator.INSTANCE;
        if (serviceLocator != null && serviceLocator.c()) {
            ((com.vungle.ads.internal.downloader.t) serviceLocator.getService(com.vungle.ads.internal.downloader.t.class)).a();
        }
        synchronized (s1Var) {
            ServiceLocator.INSTANCE = null;
        }
        fj5 fj5Var = VungleApiClient.n;
        com.vungle.ads.internal.network.f0.a = com.vungle.ads.internal.network.f0.a();
        com.vungle.ads.internal.presenter.f0.c.set(false);
        ConfigManager.INSTANCE.a();
        this.a.set(false);
        this.b.set(false);
        this.c.clear();
    }

    public static void a(Context context) {
        context.getClass();
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.q()) {
            com.vungle.ads.internal.presenter.f0.a(context);
        }
    }

    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (StringsKt.V(str)) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.b("VungleInitializer", "integrationName is empty");
            return;
        }
        String strD = com.vungle.ads.internal.network.f0.d();
        String strA = com.iab.omid.library.vungle.d.a(str, !StringsKt.V(str2) ? "/".concat(str2) : "");
        if (StringsKt.M(strD, strA, false)) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("VungleInitializer", "Wrapper info already set");
            return;
        }
        com.vungle.ads.internal.network.f0.c(strD + ';' + strA);
        if (this.a.get()) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("VungleInitializer", "VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
        }
    }
}
