package com.appsflyer.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.AudioTrack;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import defpackage.j2b;
import java.lang.reflect.Constructor;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1eSDK implements AFc1dSDK {
    private static final int AFAdRevenueData = 30000;
    private AFc1vSDK AFInAppEventParameterName;
    private AFf1gSDK AFInAppEventType;
    private AFd1uSDK AFKeystoreWrapper;
    private AFj1sSDK AFLogger;
    private AFg1xSDK AFLoggerLogLevel;
    private AFa1aSDK afDebugLog;
    private AFa1gSDK afErrorLog;

    @Nullable
    private AFi1fSDK afErrorLogForExcManagerOnly;
    private AFg1vSDK afInfoLog;
    private AFg1bSDK afLogForce;
    private AFf1dSDK afVerboseLog;
    private AFe1uSDK afWarnLog;
    private AFf1oSDK areAllFieldsValid;
    private AFc1jSDK component1;
    private AFd1lSDK component2;
    private AFc1pSDK component3;
    private PurchaseHandler component4;
    private AFe1lSDK copy;
    private AFd1pSDK copydefault;
    private AFi1tSDK d;
    private AFi1lSDK e;
    private AFg1qSDK equals;
    private AFa1oSDK force;
    private ExecutorService getCurrencyIso4217Code;
    private ExecutorService getMediationNetwork;
    private ScheduledExecutorService getMonetizationNetwork;
    private AFj1lSDK hashCode;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AFb1bSDK f714i;
    private AFe1zSDK registerClient;
    private AFh1vSDK toString;
    private AFj1fSDK unregisterClient;
    private AFi1kSDK v;
    private AFc1kSDK valueOf;
    private AFh1uSDK values;
    private AFg1uSDK w;
    private String afRDLog = null;
    public final AFc1iSDK getRevenue = new AFc1iSDK();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class AFa1ySDK implements ThreadFactory {
        private static final AtomicInteger getMonetizationNetwork = new AtomicInteger();
        private final AtomicInteger getCurrencyIso4217Code = new AtomicInteger();

        public AFa1ySDK() {
            getMonetizationNetwork.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i2 = getMonetizationNetwork.get();
            int iIncrementAndGet = this.getCurrencyIso4217Code.incrementAndGet();
            StringBuilder sb = new StringBuilder("queue-");
            sb.append(i2);
            sb.append("-");
            sb.append(iIncrementAndGet);
            return new Thread(runnable, sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    /* JADX INFO: renamed from: AFLoggerLogLevel, reason: merged with bridge method [inline-methods] */
    public synchronized AFd1uSDK afRDLog() {
        try {
            if (this.AFKeystoreWrapper == null) {
                this.AFKeystoreWrapper = new AFd1uSDK(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFKeystoreWrapper;
    }

    @NonNull
    private String AFPurchaseDetails() {
        if (this.afRDLog == null) {
            this.afRDLog = new AFa1vSDK().getRevenue();
        }
        return this.afRDLog;
    }

    @NonNull
    private synchronized AFd1lSDK afLogForce() {
        try {
            if (this.component2 == null) {
                this.component2 = new AFd1lSDK(new AFd1jSDK(AFAdRevenueData), AFAdRevenueData());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.component2;
    }

    @NonNull
    private synchronized ExecutorService getLevel() {
        try {
            if (this.getMediationNetwork == null) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                executorServiceNewSingleThreadExecutor.getClass();
                this.getMediationNetwork = executorServiceNewSingleThreadExecutor;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.getMediationNetwork;
    }

    @NonNull
    private synchronized AFj1fSDK getPurchaseToken() {
        try {
            if (this.unregisterClient == null) {
                this.unregisterClient = new AFj1fSDK(getMonetizationNetwork());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.unregisterClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SharedPreferences o_() {
        Context context = this.getRevenue.getRevenue;
        if (context != null) {
            return AFa1tSDK.d_(context);
        }
        j2b.h("Context must be set via setContext method before calling this dependency.");
        return null;
    }

    @NonNull
    private synchronized AFg1xSDK valueOf() {
        try {
            if (this.AFLoggerLogLevel == null) {
                this.AFLoggerLogLevel = new AFg1xSDK(AFLogger(), getMonetizationNetwork());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFLoggerLogLevel;
    }

    @NonNull
    private synchronized ScheduledExecutorService values() {
        try {
            if (this.getMonetizationNetwork == null) {
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
                scheduledExecutorServiceNewSingleThreadScheduledExecutor.getClass();
                this.getMonetizationNetwork = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.getMonetizationNetwork;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized ExecutorService AFAdRevenueData() {
        try {
            if (this.getCurrencyIso4217Code == null) {
                this.getCurrencyIso4217Code = new AFc1oSDK(0, 5, 60L, TimeUnit.SECONDS, new SynchronousQueue(), null, 32, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.getCurrencyIso4217Code;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFf1gSDK AFInAppEventParameterName() {
        try {
            if (this.AFInAppEventType == null) {
                this.AFInAppEventType = new AFf1gSDK(AFLogger(), new AFf1eSDK());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFInAppEventType;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFc1vSDK AFInAppEventType() {
        try {
            if (this.AFInAppEventParameterName == null) {
                this.AFInAppEventParameterName = new AFc1tSDK(AFLogger(), component1());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFInAppEventParameterName;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFe1zSDK AFKeystoreWrapper() {
        try {
            if (this.registerClient == null) {
                this.registerClient = new AFe1zSDK(getMonetizationNetwork(), component1());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.registerClient;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFc1iSDK AFLogger() {
        return this.getRevenue;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFg1bSDK afDebugLog() {
        if (this.afLogForce == null) {
            this.afLogForce = new AFg1aSDK(this);
        }
        return this.afLogForce;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFc1kSDK afErrorLog() {
        if (this.valueOf == null) {
            this.valueOf = new AFc1kSDK();
        }
        return this.valueOf;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFa1gSDK afErrorLogForExcManagerOnly() {
        if (this.afErrorLog == null) {
            this.afErrorLog = new AFa1lSDK(component1());
        }
        return this.afErrorLog;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFb1bSDK afInfoLog() {
        if (this.f714i == null) {
            ScheduledExecutorService scheduledExecutorServiceValues = values();
            AFa1oSDK aFa1oSDKI = i();
            if (this.v == null) {
                this.v = new AFi1oSDK();
            }
            this.f714i = new AFb1aSDK(scheduledExecutorServiceValues, aFa1oSDKI, this.v);
        }
        return this.f714i;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @Nullable
    public final AFh1uSDK afVerboseLog() {
        if (AFh1sSDK.getMonetizationNetwork() && this.values == null) {
            this.values = new AFh1pSDK(getMonetizationNetwork(), registerClient());
        }
        return this.values;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFb1hSDK afWarnLog() {
        if (this.valueOf == null) {
            this.valueOf = new AFc1kSDK();
        }
        return new AFb1cSDK(this.valueOf, AFLogger(), AFInAppEventParameterName());
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFh1vSDK areAllFieldsValid() {
        try {
            if (this.toString == null) {
                this.toString = new AFh1vSDK(component1());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.toString;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFc1qSDK component1() {
        if (this.component1 == null) {
            this.component1 = new AFc1jSDK(new AFc1hSDK(new d(this, 1)));
        }
        return this.component1;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFg1qSDK component2() {
        if (this.equals == null) {
            String strAFPurchaseDetails = AFPurchaseDetails();
            Context context = this.getRevenue.getRevenue;
            if (context == null) {
                j2b.h("Context must be set via setContext method before calling this dependency.");
                return null;
            }
            if (this.e == null) {
                this.e = new AFi1mSDK();
            }
            AFi1lSDK aFi1lSDK = this.e;
            if (this.w == null) {
                this.w = new AFg1sSDK();
            }
            AFg1uSDK aFg1uSDK = this.w;
            if (this.hashCode == null) {
                Context context2 = this.getRevenue.getRevenue;
                if (context2 == null) {
                    j2b.h("Context must be set via setContext method before calling this dependency.");
                    return null;
                }
                this.hashCode = new AFj1nSDK(context2, getLevel());
            }
            AFj1lSDK aFj1lSDK = this.hashCode;
            if (this.afInfoLog == null) {
                this.afInfoLog = new AFg1tSDK();
            }
            AFg1vSDK aFg1vSDK = this.afInfoLog;
            AFh1vSDK aFh1vSDKAreAllFieldsValid = areAllFieldsValid();
            AFc1qSDK aFc1qSDKComponent1 = component1();
            AFc1pSDK monetizationNetwork = getMonetizationNetwork();
            if (this.d == null) {
                Context context3 = this.getRevenue.getRevenue;
                if (context3 == null) {
                    j2b.h("Context must be set via setContext method before calling this dependency.");
                    return null;
                }
                this.d = new AFi1tSDK(context3);
            }
            AFi1tSDK aFi1tSDK = this.d;
            AFf1gSDK aFf1gSDKAFInAppEventParameterName = AFInAppEventParameterName();
            AFc1iSDK aFc1iSDKAFLogger = AFLogger();
            AFg1xSDK aFg1xSDKValueOf = valueOf();
            if (this.valueOf == null) {
                this.valueOf = new AFc1kSDK();
            }
            this.equals = new AFg1oSDK(strAFPurchaseDetails, context, aFi1lSDK, aFg1uSDK, aFj1lSDK, aFg1vSDK, aFh1vSDKAreAllFieldsValid, aFc1qSDKComponent1, monetizationNetwork, aFi1tSDK, aFf1gSDKAFInAppEventParameterName, aFc1iSDKAFLogger, aFg1xSDKValueOf, this.valueOf);
        }
        return this.equals;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFf1oSDK component3() {
        try {
            if (this.areAllFieldsValid == null) {
                AFf1lSDK aFf1lSDK = new AFf1lSDK(component1());
                this.areAllFieldsValid = new AFf1oSDK(new AFf1pSDK(), getMonetizationNetwork(), AFInAppEventParameterName(), aFf1lSDK, new AFd1oSDK(afLogForce(), getMonetizationNetwork(), AppsFlyerProperties.getInstance(), AFKeystoreWrapper(), getPurchaseToken()), new AFf1iSDK(getMonetizationNetwork(), aFf1lSDK), equals());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.areAllFieldsValid;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized PurchaseHandler component4() {
        try {
            if (this.component4 == null) {
                this.component4 = new PurchaseHandler(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.component4;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFj1lSDK copy() {
        if (this.hashCode == null) {
            Context context = this.getRevenue.getRevenue;
            if (context == null) {
                j2b.h("Context must be set via setContext method before calling this dependency.");
                return null;
            }
            this.hashCode = new AFj1nSDK(context, getLevel());
        }
        return this.hashCode;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFd1pSDK copydefault() {
        try {
            if (this.copydefault == null) {
                this.copydefault = new AFd1kSDK(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.copydefault;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFi1lSDK d() {
        if (this.e == null) {
            this.e = new AFi1mSDK();
        }
        return this.e;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFi1kSDK e() {
        if (this.v == null) {
            this.v = new AFi1oSDK();
        }
        return this.v;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFe1lSDK equals() {
        try {
            if (this.copy == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 6, 300L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() { // from class: com.appsflyer.internal.AFc1eSDK.3
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
                    /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
                    public boolean offer(Runnable runnable) {
                        if (isEmpty()) {
                            return super.offer(runnable);
                        }
                        return false;
                    }
                }, new AFa1ySDK());
                threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.appsflyer.internal.g
                    @Override // java.util.concurrent.RejectedExecutionHandler
                    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                        AFc1eSDK.AFAdRevenueData(runnable, threadPoolExecutor2);
                    }
                });
                this.copy = new AFe1lSDK(threadPoolExecutor);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.copy;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFf1dSDK force() {
        if (this.afVerboseLog == null) {
            Context context = this.getRevenue.getRevenue;
            if (context == null) {
                j2b.h("Context must be set via setContext method before calling this dependency.");
                return null;
            }
            AFf1bSDK aFf1bSDK = new AFf1bSDK(context, AppsFlyerProperties.getInstance());
            if (this.valueOf == null) {
                this.valueOf = new AFc1kSDK();
            }
            this.afVerboseLog = new AFf1fSDK(aFf1bSDK, this.valueOf, AppsFlyerProperties.getInstance());
        }
        return this.afVerboseLog;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized ScheduledExecutorService getCurrencyIso4217Code() {
        try {
            if (this.getMonetizationNetwork == null) {
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                scheduledExecutorServiceNewScheduledThreadPool.getClass();
                this.getMonetizationNetwork = scheduledExecutorServiceNewScheduledThreadPool;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.getMonetizationNetwork;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFd1oSDK getMediationNetwork() {
        return new AFd1oSDK(afLogForce(), getMonetizationNetwork(), AppsFlyerProperties.getInstance(), AFKeystoreWrapper(), getPurchaseToken());
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFc1pSDK getMonetizationNetwork() {
        try {
            if (this.component3 == null) {
                AFc1iSDK aFc1iSDKAFLogger = AFLogger();
                AFc1qSDK aFc1qSDKComponent1 = component1();
                if (this.valueOf == null) {
                    this.valueOf = new AFc1kSDK();
                }
                this.component3 = new AFc1pSDK(aFc1iSDKAFLogger, aFc1qSDKComponent1, this.valueOf, AFAdRevenueData());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.component3;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFe1uSDK getRevenue() {
        if (this.afWarnLog == null) {
            this.afWarnLog = new AFe1uSDK(component1(), AFLogger(), getMonetizationNetwork(), AFAdRevenueData(), component2(), AFInAppEventParameterName(), equals());
        }
        return this.afWarnLog;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFa1oSDK i() {
        try {
            if (this.force == null) {
                this.force = new AFa1oSDK(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.force;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFj1sSDK registerClient() {
        try {
            if (this.AFLogger == null) {
                this.AFLogger = new AFj1sSDK(this);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.AFLogger;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final AFi1tSDK unregisterClient() {
        if (this.d == null) {
            Context context = this.getRevenue.getRevenue;
            if (context == null) {
                j2b.h("Context must be set via setContext method before calling this dependency.");
                return null;
            }
            this.d = new AFi1tSDK(context);
        }
        return this.d;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @Nullable
    public final AFi1fSDK v() {
        try {
            if (this.afErrorLogForExcManagerOnly == null) {
                try {
                    Object[] objArr = {getMonetizationNetwork(), AFLogger(), AFInAppEventParameterName()};
                    Map map = AFi1jSDK.unregisterClient;
                    Object declaredConstructor = map.get(-9506129);
                    if (declaredConstructor == null) {
                        declaredConstructor = ((Class) AFi1jSDK.getCurrencyIso4217Code((char) ((-16777216) - Color.rgb(0, 0, 0)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1, 37 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)))).getDeclaredConstructor(AFc1pSDK.class, AFc1iSDK.class, AFf1gSDK.class);
                        map.put(-9506129, declaredConstructor);
                    }
                    this.afErrorLogForExcManagerOnly = (AFi1fSDK) ((Constructor) declaredConstructor).newInstance(objArr);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            AFLogger.INSTANCE.e(AFg1cSDK.PLAY_INTEGRITY_API, th2.getMessage() != null ? th2.getMessage() : "", th2, false, false);
        }
        return this.afErrorLogForExcManagerOnly;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    @NonNull
    public final synchronized AFa1aSDK w() {
        try {
            if (this.afDebugLog == null) {
                this.afDebugLog = new AFa1bSDK(AFLogger());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.afDebugLog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void AFAdRevenueData(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e) {
            AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e);
            Thread.currentThread().interrupt();
        }
    }
}
