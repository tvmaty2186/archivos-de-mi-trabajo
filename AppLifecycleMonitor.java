package com.cms.ad.sdk.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.services.core.fid.Constants;
import defpackage.be;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.yz0;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001@B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0004J\r\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010#J\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010#J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\b(\u0010!J\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010#J\u001f\u0010.\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/R\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0015018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00107R\u0016\u00108\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00100R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00100R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00100¨\u0006A"}, d2 = {"Lcom/cms/ad/sdk/lifecycle/AppLifecycleMonitor;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/LifecycleEventObserver;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "isMainActivity", "(Landroid/app/Activity;)Z", "", "notifyForeground", "notifyBackground", "getCurrentActivity", "()Landroid/app/Activity;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "", "mainActivitySimpleName", "init", "(Landroid/app/Application;Ljava/lang/String;)V", "Lcom/cms/ad/sdk/lifecycle/AppStateListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addListener", "(Lcom/cms/ad/sdk/lifecycle/AppStateListener;)V", "removeListener", "clearListeners", "isInForeground", "()Z", "isInBackground", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "Lds5;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Lds5;Landroidx/lifecycle/Lifecycle$Event;)V", "Z", "Ljava/util/concurrent/CopyOnWriteArrayList;", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/lang/ref/SoftReference;", "currentActivity", "Ljava/lang/ref/SoftReference;", "Ljava/lang/String;", "isMainActivityCreated", "shouldReportHotStart", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "initialized", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppLifecycleMonitor implements Application.ActivityLifecycleCallbacks, LifecycleEventObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile AppLifecycleMonitor INSTANCE = null;

    @NotNull
    private static final String TAG = "AppLifecycleMonitor";

    @Nullable
    private Application application;

    @Nullable
    private SoftReference<Activity> currentActivity;
    private volatile boolean initialized;
    private boolean isInForeground;
    private boolean isMainActivityCreated;

    @NotNull
    private final CopyOnWriteArrayList<AppStateListener> listeners;

    @Nullable
    private String mainActivitySimpleName;
    private boolean shouldReportHotStart;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle$Event.values().length];
            try {
                iArr[Lifecycle$Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle$Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AppLifecycleMonitor() {
        this.isInForeground = true;
        this.listeners = new CopyOnWriteArrayList<>();
    }

    public static /* synthetic */ void init$default(AppLifecycleMonitor appLifecycleMonitor, Application application, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        appLifecycleMonitor.init(application, str);
    }

    private final boolean isMainActivity(Activity activity) {
        String str = this.mainActivitySimpleName;
        return str != null && activity.getClass().getSimpleName().equals(str);
    }

    private final void notifyBackground() {
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "App entered BACKGROUND, notifying ", sb);
            sbK.append(this.listeners.size());
            sbK.append(" listeners");
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_AppLifecycleMonitor", sb.toString());
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                ((AppStateListener) it.next()).onAppBackground();
            } catch (Exception e) {
                Logger.Companion companion2 = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    StringBuilder sbK2 = yz0.k(' ', "Error notifying listener onAppBackground: ", sb2);
                    sbK2.append(e.getMessage());
                    sb2.append(sbK2.toString());
                    Log.e("CmsAdSdk_AppLifecycleMonitor", sb2.toString());
                }
            }
        }
    }

    private final void notifyForeground() {
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "App entered FOREGROUND, notifying ", sb);
            sbK.append(this.listeners.size());
            sbK.append(" listeners");
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_AppLifecycleMonitor", sb.toString());
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                ((AppStateListener) it.next()).onAppForeground();
            } catch (Exception e) {
                Logger.Companion companion2 = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    StringBuilder sbK2 = yz0.k(' ', "Error notifying listener onAppForeground: ", sb2);
                    sbK2.append(e.getMessage());
                    sb2.append(sbK2.toString());
                    Log.e("CmsAdSdk_AppLifecycleMonitor", sb2.toString());
                }
            }
        }
    }

    public final void addListener(@NotNull AppStateListener listener) {
        listener.getClass();
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + ' ' + "Listener added: ".concat(listener.getClass().getSimpleName()));
        }
    }

    public final void clearListeners() {
        this.listeners.clear();
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            dv9.w(new StringBuilder(" thread: "), " All listeners cleared", "CmsAdSdk_AppLifecycleMonitor");
        }
    }

    @Nullable
    public final Application getApplication() {
        return this.application;
    }

    @Nullable
    public final Activity getCurrentActivity() {
        SoftReference<Activity> softReference = this.currentActivity;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public final void init(@NotNull Application application, @Nullable String mainActivitySimpleName) {
        application.getClass();
        if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            new Handler(Looper.getMainLooper()).post(new be(this, 4, application, mainActivitySimpleName));
            return;
        }
        if (this.initialized) {
            return;
        }
        synchronized (this) {
            try {
                if (this.initialized) {
                    return;
                }
                this.application = application;
                if (mainActivitySimpleName == null || StringsKt.V(mainActivitySimpleName)) {
                    mainActivitySimpleName = null;
                }
                this.mainActivitySimpleName = mainActivitySimpleName;
                application.registerActivityLifecycleCallbacks(this);
                ProcessLifecycleOwner.Companion.getClass();
                ProcessLifecycleOwner.newInstance.getLifecycle().a(this);
                this.initialized = true;
                Logger.Companion companion = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + " AppLifecycleMonitor initialized");
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isInBackground() {
        return !this.isInForeground;
    }

    /* JADX INFO: renamed from: isInForeground, reason: from getter */
    public final boolean getIsInForeground() {
        return this.isInForeground;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        activity.getClass();
        this.currentActivity = new SoftReference<>(activity);
        if (isMainActivity(activity)) {
            this.isMainActivityCreated = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        activity.getClass();
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + ' ' + "onActivityDestroyed: ".concat(activity.getClass().getSimpleName()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        activity.getClass();
        SoftReference<Activity> softReference = this.currentActivity;
        if ((softReference != null ? softReference.get() : null) == activity) {
            this.currentActivity = null;
        }
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + ' ' + "onActivityPaused: ".concat(activity.getClass().getSimpleName()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        activity.getClass();
        this.currentActivity = new SoftReference<>(activity);
        if (this.shouldReportHotStart) {
            this.shouldReportHotStart = false;
            Logger.Companion companion = Logger.INSTANCE;
            if (AdSdkCoreKt.getDebugLog()) {
                Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + ' ' + "onActivityResumed: 热启动了 ".concat(activity.getClass().getSimpleName()));
            }
            AdSdkCore.INSTANCE.getAdInitLifecycle().appStart(Const.StartSdkType.HOT);
        }
        if (isMainActivity(activity)) {
            this.isMainActivityCreated = false;
        }
        Logger.Companion companion2 = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + ' ' + "onActivityResumed: ".concat(activity.getClass().getSimpleName()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        activity.getClass();
        outState.getClass();
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + ' ' + "onActivitySaveInstanceState: ".concat(activity.getClass().getSimpleName()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        activity.getClass();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull ds5 source, @NotNull Lifecycle$Event event) {
        source.getClass();
        event.getClass();
        int i2 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i2 == 1) {
            if (this.isInForeground) {
                return;
            }
            this.isInForeground = true;
            this.shouldReportHotStart = !this.isMainActivityCreated;
            notifyForeground();
            return;
        }
        if (i2 == 2 && this.isInForeground) {
            this.isInForeground = false;
            this.shouldReportHotStart = false;
            notifyBackground();
        }
    }

    public final void removeListener(@NotNull AppStateListener listener) {
        listener.getClass();
        this.listeners.remove(listener);
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i("CmsAdSdk_AppLifecycleMonitor", " thread: " + Thread.currentThread().getName() + ' ' + "Listener removed: ".concat(listener.getClass().getSimpleName()));
        }
    }

    public final void setApplication(@Nullable Application application) {
        this.application = application;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cms/ad/sdk/lifecycle/AppLifecycleMonitor$Companion;", "", "<init>", "()V", "TAG", "", "INSTANCE", "Lcom/cms/ad/sdk/lifecycle/AppLifecycleMonitor;", Constants.GET_INSTANCE, "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AppLifecycleMonitor getInstance() {
            AppLifecycleMonitor appLifecycleMonitor;
            AppLifecycleMonitor appLifecycleMonitor2 = AppLifecycleMonitor.INSTANCE;
            if (appLifecycleMonitor2 != null) {
                return appLifecycleMonitor2;
            }
            synchronized (this) {
                appLifecycleMonitor = AppLifecycleMonitor.INSTANCE;
                if (appLifecycleMonitor == null) {
                    appLifecycleMonitor = new AppLifecycleMonitor(null);
                    AppLifecycleMonitor.INSTANCE = appLifecycleMonitor;
                }
            }
            return appLifecycleMonitor;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AppLifecycleMonitor(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
