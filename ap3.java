package defpackage;

import android.app.Application;
import android.util.Log;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ap3 {
    public static go3 a;
    public static Application b;
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static void a(Application application) {
        Task taskForException;
        yac yacVar;
        if (d.get()) {
            return;
        }
        Log.i("FirebaseInit", "开始构建 FirebaseOptions");
        vo3 vo3Var = new vo3(Preconditions.checkNotEmpty(AppConstants.APP_ID_RESOURCE_NAME, "ApplicationId must be set."), Preconditions.checkNotEmpty(AppConstants.API_KEY_RESOURCE_NAME, "ApiKey must be set."), null, null, AppConstants.GCM_SENDER_ID_RESOURCE_NAME, AppConstants.STORAGE_BUCKET_RESOURCE_NAME, AppConstants.PROJECT_ID_RESOURCE_NAME);
        Log.i("FirebaseInit", "FirebaseOptions 构建完成，开始初始化 FirebaseApp");
        a = go3.f(application, vo3Var);
        Log.i("FirebaseInit", "FirebaseApp 初始化返回，isNull=false");
        go3 go3Var = a;
        if (go3Var != null) {
            go3Var.a();
            if (go3Var.e.compareAndSet(false, true) && BackgroundDetector.getInstance().isInBackground()) {
                Iterator it = go3Var.f2876i.iterator();
                while (it.hasNext()) {
                    ((co3) it.next()).a(true);
                }
            }
        }
        Log.i("FirebaseInit", "FirebaseApp 自动资源管理设置完成");
        FirebaseCrashlytics firebaseCrashlyticsC = c();
        FirebaseMessaging firebaseMessagingD = d();
        FirebaseAnalytics firebaseAnalyticsB = b();
        Log.i("FirebaseInit", "Firebase 组件获取结果，crashlytics=" + (firebaseCrashlyticsC != null) + ", messaging=" + (firebaseMessagingD != null) + ", analytics=" + (firebaseAnalyticsB != null));
        if (firebaseCrashlyticsC != null) {
            l lVar = xxa.a;
            firebaseCrashlyticsC.setUserId(MBridgeConstans.ENDCARD_URL_TYPE_PL.equals(lVar.A()) ? gx.g() : lVar.A());
        }
        if (firebaseMessagingD != null) {
            go3 go3VarC = go3.c();
            go3VarC.a();
            go3VarC.a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", true).apply();
            rv.l0(firebaseMessagingD.b, firebaseMessagingD.c, firebaseMessagingD.f());
        }
        if (firebaseAnalyticsB != null) {
            try {
                synchronized (FirebaseAnalytics.class) {
                    try {
                        if (firebaseAnalyticsB.b == null) {
                            firebaseAnalyticsB.b = new yac(0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                        }
                        yacVar = firebaseAnalyticsB.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                taskForException = Tasks.call(yacVar, new p9c(firebaseAnalyticsB));
            } catch (RuntimeException e) {
                firebaseAnalyticsB.a.zza(5, "Failed to schedule task for getAppInstanceId", (Object) null, (Object) null, (Object) null);
                taskForException = Tasks.forException(e);
            }
            if (taskForException != null) {
                int i2 = 10;
                Task taskAddOnSuccessListener = taskForException.addOnSuccessListener(new l52(new b73(i2), 27));
                if (taskAddOnSuccessListener != null) {
                    taskAddOnSuccessListener.addOnFailureListener(new ho3(i2));
                }
            }
        }
        FirebaseCrashlytics firebaseCrashlyticsC2 = c();
        if (firebaseCrashlyticsC2 != null) {
            firebaseCrashlyticsC2.setCustomKey("playerVersion", "7.16.0-full-58043520_12181621");
        }
        AtomicBoolean atomicBoolean = d;
        atomicBoolean.set(a != null);
        Log.i("FirebaseInit", "Firebase 初始化流程结束，initialized=" + atomicBoolean.get());
    }

    public static FirebaseAnalytics b() {
        Application application;
        try {
            if (a != null && (application = b) != null) {
                return FirebaseAnalytics.getInstance(application);
            }
            return null;
        } catch (Exception e) {
            Log.e("FirebaseInit", "获取 FirebaseAnalytics 实例失败", e);
            return null;
        }
    }

    public static FirebaseCrashlytics c() {
        try {
            if (a == null) {
                return null;
            }
            return FirebaseCrashlytics.getInstance();
        } catch (Exception e) {
            Log.e("FirebaseInit", "获取 FirebaseCrashlytics 实例失败", e);
            return null;
        }
    }

    public static FirebaseMessaging d() {
        FirebaseMessaging firebaseMessaging;
        try {
            if (a == null) {
                return null;
            }
            synchronized (FirebaseMessaging.class) {
                firebaseMessaging = FirebaseMessaging.getInstance(go3.c());
            }
            return firebaseMessaging;
        } catch (Exception e) {
            Log.e("FirebaseInit", "获取 FirebaseMessaging 实例失败", e);
            return null;
        }
    }
}
