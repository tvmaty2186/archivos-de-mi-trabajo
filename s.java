package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.view.Choreographer;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.crazymaple.common.base.AppConfig;
import com.facebook.appevents.g;
import com.facebook.appevents.iap.a;
import com.facebook.appevents.iap.i;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.internal.d;
import com.facebook.internal.w;
import com.facebook.internal.y;
import com.facebook.j0;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.newleaf.app.android.victor.bean.CdnInfo;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.vungle.ads.internal.AnalyticsClient;
import io.bidmachine.AdRequest;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ s(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00c4 A[Catch: all -> 0x008e, Exception -> 0x00ec, TryCatch #20 {Exception -> 0x00ec, all -> 0x008e, blocks: (B:36:0x0071, B:38:0x0081, B:41:0x0088, B:45:0x0095, B:47:0x00a1, B:49:0x00a7, B:65:0x00e2, B:60:0x00c1, B:61:0x00c4, B:64:0x00cb, B:44:0x0090), top: B:275:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb A[Catch: all -> 0x008e, Exception -> 0x00ec, TryCatch #20 {Exception -> 0x00ec, all -> 0x008e, blocks: (B:36:0x0071, B:38:0x0081, B:41:0x0088, B:45:0x0095, B:47:0x00a1, B:49:0x00a7, B:65:0x00e2, B:60:0x00c1, B:61:0x00c4, B:64:0x00cb, B:44:0x0090), top: B:275:0x0071 }] */
    @Override // java.lang.Runnable
    public final void run() {
        ew4 ew4Var;
        Class clsB;
        String str;
        jf9 jf9Var = null;
        arrayListA = null;
        arrayListA = null;
        ArrayList arrayListA = null;
        ArrayList arrayListA2 = null;
        jf9Var = null;
        jf9Var = null;
        switch (this.a) {
            case 0:
                if (st1.a.contains(t.class)) {
                    return;
                }
                try {
                    Object systemService = j0.a().getSystemService("activity");
                    systemService.getClass();
                    t.a((ActivityManager) systemService);
                    return;
                } catch (Exception unused) {
                    return;
                } catch (Throwable th) {
                    st1.a(t.class, th);
                    return;
                }
            case 1:
                i.d();
                return;
            case 2:
                if (j8.g == null) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(j0.a());
                    long j = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
                    long j2 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
                    String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
                    if (j != 0 && j2 != 0 && string != null) {
                        jf9 jf9Var2 = new jf9(Long.valueOf(j), Long.valueOf(j2));
                        jf9Var2.d = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
                        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(j0.a());
                        jf9Var2.f = defaultSharedPreferences2.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage") ? new hq9(defaultSharedPreferences2.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences2.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false)) : null;
                        jf9Var2.e = Long.valueOf(System.currentTimeMillis());
                        UUID uuidFromString = UUID.fromString(string);
                        uuidFromString.getClass();
                        jf9Var2.c = uuidFromString;
                        jf9Var = jf9Var2;
                    }
                    j8.g = jf9Var;
                    return;
                }
                return;
            case 3:
                AdRequest.lambda$build$1();
                return;
            case 4:
                AdRequest.lambda$build$4();
                return;
            case 5:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 6:
                AnalyticsClient.a();
                return;
            case 7:
                ps6 ps6Var = os6.a;
                if (ps6Var.g()) {
                    ps6Var.j();
                    Process.killProcess(Process.myPid());
                    return;
                }
                return;
            case 8:
                p21 p21Var = q21.g;
                synchronized (p21Var) {
                    p21Var.a = true;
                    Unit unit = Unit.a;
                }
                return;
            case 9:
                try {
                    SystemClock.elapsedRealtime();
                    List<CdnInfo> list = q21.b;
                    if (list != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = q21.d;
                        copyOnWriteArrayList.clear();
                        copyOnWriteArrayList.addAll(list);
                        for (CdnInfo cdnInfo : list) {
                            p21 p21Var2 = q21.g;
                            if (p21Var2.a) {
                                synchronized (p21Var2) {
                                    try {
                                        p21Var2.wait();
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                    Unit unit2 = Unit.a;
                                    break;
                                }
                            }
                            q21.a.a(cdnInfo);
                        }
                        List<CdnInfo> listI0 = CollectionsKt.i0(list, new se7(8));
                        q21.c.clear();
                        for (CdnInfo cdnInfo2 : listI0) {
                            if (cdnInfo2.getEnable() && cdnInfo2.getType() == 1) {
                                q21.c.add(cdnInfo2);
                            }
                        }
                    }
                    q21.e = false;
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 10:
                p21 p21Var3 = q21.g;
                synchronized (p21Var3) {
                    p21Var3.a = false;
                    try {
                        p21Var3.notifyAll();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    Unit unit3 = Unit.a;
                    break;
                }
                return;
            case 11:
                throw null;
            case 12:
                String strH = b.h();
                String str2 = ex0.a;
                File file = new File(strH);
                if (file.exists()) {
                    if (file.isFile()) {
                        ex0.c(strH);
                        return;
                    } else {
                        ex0.b(strH);
                        return;
                    }
                }
                return;
            case 13:
                File[] fileArrListFiles = new File(do3.i(AppConfig.INSTANCE.getApplication().getCacheDir().getAbsolutePath(), "/report_dialog/")).listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        String strH2 = ex0.h(file2.getAbsolutePath());
                        c cVar = lt8.a;
                        ReportParams reportParams = new ReportParams();
                        reportParams.reportParams = strH2;
                        ((com.newleaf.app.android.victor.report.kissreport.b) cVar.j.getValue()).getClass();
                        com.newleaf.app.android.victor.report.kissreport.b.f(reportParams);
                        file2.delete();
                    }
                    return;
                }
                return;
            case 14:
                ss2.a().clear();
                return;
            case 15:
                Choreographer.getInstance();
                throw null;
            case 16:
                Choreographer.getInstance();
                throw null;
            case 17:
                Context contextA = j0.a();
                ArrayList arrayListF = ew4.f(contextA, a.g);
                if (arrayListF.isEmpty()) {
                    Object obj = a.g;
                    if (!st1.a.contains(ew4.class)) {
                        try {
                            arrayListA2 = (obj != null && (clsB = (ew4Var = ew4.a).b(contextA, "com.android.vending.billing.IInAppBillingService")) != null && ew4Var.c(clsB, "getPurchaseHistory") != null) ? ew4Var.a(ew4Var.d(contextA, obj)) : new ArrayList();
                        } catch (Throwable th2) {
                            st1.a(ew4.class, th2);
                        }
                    }
                    arrayListF = arrayListA2;
                    break;
                }
                AtomicBoolean atomicBoolean = a.a;
                a.a(contextA, arrayListF, false);
                return;
            case 18:
                Context contextA2 = j0.a();
                ArrayList arrayListF2 = ew4.f(contextA2, a.g);
                AtomicBoolean atomicBoolean2 = a.a;
                a.a(contextA2, arrayListF2, false);
                Object obj2 = a.g;
                if (!st1.a.contains(ew4.class)) {
                    try {
                        ew4 ew4Var2 = ew4.a;
                        arrayListA = ew4Var2.a(ew4Var2.e(contextA2, obj2, "subs"));
                    } catch (Throwable th3) {
                        st1.a(ew4.class, th3);
                    }
                    break;
                }
                AtomicBoolean atomicBoolean3 = a.a;
                a.a(contextA2, arrayListA, true);
                return;
            case 19:
                try {
                    px8 px8Var = Result.Companion;
                    ProcessLifecycleOwner.Companion.getClass();
                    ProcessLifecycleOwner.newInstance.getLifecycle().a(new dj5());
                    Result.m806constructorimpl(Unit.a);
                    return;
                } catch (Throwable th4) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th4);
                    return;
                }
            case 20:
                Set set = st1.a;
                if (set.contains(xj6.class)) {
                    return;
                }
                try {
                    d dVarE = g.e(j0.a());
                    if (dVarE == null || !dVarE.e) {
                        xj6 xj6Var = xj6.b;
                        if (!set.contains(xj6Var)) {
                            try {
                                a0 a0VarK = c0.k(j0.b(), false);
                                if (a0VarK != null && (str = a0VarK.m) != null) {
                                    try {
                                        fk6.a().clear();
                                        abc.u(new JSONObject(str));
                                        break;
                                    } catch (JSONException unused2) {
                                    }
                                }
                            } catch (Throwable th5) {
                                st1.a(xj6Var, th5);
                            }
                        }
                        xj6.c = true;
                        return;
                    }
                    return;
                } catch (Throwable th6) {
                    st1.a(xj6.class, th6);
                    return;
                }
            case 21:
                wl6 wl6Var = wl6.a;
                Set set2 = st1.a;
                if (set2.contains(wl6.class)) {
                    return;
                }
                try {
                    SharedPreferences sharedPreferences = j0.a().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
                    String string2 = sharedPreferences.getString("models", null);
                    JSONObject jSONObject = (string2 == null || string2.length() == 0) ? new JSONObject() : new JSONObject(string2);
                    long j3 = sharedPreferences.getLong("model_request_timestamp", 0L);
                    if (!w.b(FeatureManager$Feature.ModelRequest) || jSONObject.length() == 0 || set2.contains(wl6Var) || j3 == 0) {
                        jSONObject = wl6Var.c();
                        if (jSONObject == null) {
                            return;
                        } else {
                            sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                        }
                    } else {
                        try {
                            if (System.currentTimeMillis() - j3 >= 259200000) {
                                jSONObject = wl6Var.c();
                                if (jSONObject == null) {
                                    return;
                                } else {
                                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                                }
                            }
                        } catch (Throwable th7) {
                            st1.a(wl6Var, th7);
                        }
                    }
                    wl6Var.a(jSONObject);
                    wl6Var.b();
                    return;
                } catch (Exception unused3) {
                    return;
                } catch (Throwable th8) {
                    st1.a(wl6.class, th8);
                    return;
                }
            case 22:
                if (st1.a.contains(wl6.class)) {
                    return;
                }
                try {
                    f2a.a();
                    return;
                } catch (Throwable th9) {
                    st1.a(wl6.class, th9);
                    return;
                }
            case 23:
                Set set3 = st1.a;
                if (set3.contains(wl6.class)) {
                    return;
                }
                try {
                    if (set3.contains(k05.class)) {
                        return;
                    }
                    try {
                        k05.c = true;
                        k05.d = y.b("FBSDKFeatureIntegritySample", j0.b(), false);
                        return;
                    } catch (Throwable th10) {
                        st1.a(k05.class, th10);
                        return;
                    }
                } catch (Throwable th11) {
                    st1.a(wl6.class, th11);
                    return;
                }
            case 24:
                t07.b.set(false);
                t07.g();
                return;
            case 25:
                t07.j();
                return;
            case 26:
                boolean z = com.newleaf.app.android.victor.common.d.a;
                com.newleaf.app.android.victor.common.d.a(null);
                return;
            case 27:
            case 28:
            default:
                return;
        }
    }

    public /* synthetic */ s(Object obj, int i2) {
        this.a = i2;
    }

    private final void a() {
    }

    private final void c() {
    }
}
