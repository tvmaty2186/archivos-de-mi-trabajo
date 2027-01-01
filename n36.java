package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.ad.mapleAd.a;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.common.d;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.notification.PushManager$FROM;
import com.newleaf.app.android.victor.util.SBUtil;
import com.newleaf.app.android.victor.webReward.b;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n36 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ n36(MainActivity mainActivity, int i2) {
        this.a = i2;
        this.b = mainActivity;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0208  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objM806constructorimpl;
        Activity activityE;
        Object objH;
        int i2 = this.a;
        boolean z = false;
        boolean z2 = true;
        char c = 1;
        char c2 = 1;
        MainActivity mainActivity = this.b;
        switch (i2) {
            case 0:
                if (MainActivity.Q) {
                    return Unit.a;
                }
                if (Intrinsics.b(k.k.r().getDev_sp_work_switch(), Boolean.TRUE)) {
                    if (MainActivity.P) {
                        return Unit.a;
                    }
                    MainActivity.P = true;
                    try {
                        if (Build.VERSION.SDK_INT >= 28) {
                            Unsafe unsafe = xi4.a;
                            HashSet hashSet = ri4.a;
                            hashSet.addAll(Arrays.asList(""));
                            String[] strArr = new String[hashSet.size()];
                            hashSet.toArray(strArr);
                            xi4.b(strArr);
                        }
                        mainActivity.getClass();
                        my5 my5Var = new my5(4);
                        int i3 = mainActivity.getApplicationInfo().targetSdkVersion;
                        eg0 eg0Var = new eg0(my5Var, (byte) 0);
                        if (!eg0Var.a) {
                            try {
                                px8 px8Var = Result.Companion;
                                eg0Var.d();
                                eg0Var.a = true;
                                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                            } catch (Throwable th) {
                                px8 px8Var2 = Result.Companion;
                                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                            }
                            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
                            if (thM809exceptionOrNullimpl != null) {
                                ((my5) eg0Var.b).k(thM809exceptionOrNullimpl);
                            }
                        }
                        MainActivity.Q = true;
                        break;
                    } catch (Exception unused) {
                    }
                }
                return Unit.a;
            case 1:
                boolean z3 = MainActivity.P;
                if (!mainActivity.isDestroyed() && !mainActivity.isFinishing()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                boolean z4 = MainActivity.P;
                a aVar = a.a;
                a.l(mainActivity);
                return Unit.a;
            case 3:
                boolean z5 = MainActivity.P;
                Intent intent = mainActivity.getIntent();
                intent.getClass();
                if (MainActivity.D(intent) || !mainActivity.x) {
                    boolean z6 = d.a;
                    d.a = false;
                    if (d.c == null) {
                        d.c = new l67();
                        activityE = os6.a.e();
                        if (activityE instanceof AppCompatActivity) {
                            w supportFragmentManager = ((AppCompatActivity) activityE).getSupportFragmentManager();
                            l67 l67Var = d.c;
                            l67Var.getClass();
                            supportFragmentManager.U(l67Var, true);
                        }
                    }
                } else {
                    boolean z7 = d.a;
                    if (d.a) {
                        boolean z8 = d.a;
                        d.a = false;
                        if (d.c == null) {
                            d.c = new l67();
                            activityE = os6.a.e();
                            if (activityE instanceof AppCompatActivity) {
                                w supportFragmentManager2 = ((AppCompatActivity) activityE).getSupportFragmentManager();
                                l67 l67Var2 = d.c;
                                l67Var2.getClass();
                                supportFragmentManager2.U(l67Var2, true);
                            }
                        }
                    } else {
                        d.a(null);
                    }
                }
                return Unit.a;
            case 4:
                boolean z9 = MainActivity.P;
                CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
                PushManager$FROM pushManager$FROM = PushManager$FROM.LOGIN;
                pushManager$FROM.getClass();
                if (dd8.k(mainActivity)) {
                    id8.a(new qv7(11, mainActivity, pushManager$FROM));
                }
                return Unit.a;
            case 5:
                boolean z10 = MainActivity.P;
                Object obj = su9.a;
                boolean z11 = MainActivity.P;
                boolean zD = xj6.d();
                UserInfo userInfoB = xxa.a.B();
                Boolean boolValueOf = userInfoB != null ? Boolean.valueOf(userInfoB.getAdSdkSwitch()) : null;
                Lazy lazy = g.u;
                int i4 = n39.o().g;
                try {
                    px8 px8Var3 = Result.Companion;
                    objH = Result.m806constructorimpl(Boolean.valueOf(CmsAdSdk.INSTANCE.isInit()));
                    break;
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    objH = y02.h(th2);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m812isFailureimpl(objH)) {
                    objH = bool;
                }
                boolean zBooleanValue = ((Boolean) objH).booleanValue();
                boolean z12 = mainActivity.H;
                boolean z13 = mainActivity.I;
                boolean z14 = mainActivity.J;
                LinkedHashMap linkedHashMapC = su9.c(zD, "login_success", boolValueOf, i4, zBooleanValue);
                LinkedHashMap linkedHashMapB = su9.b("startup_p1_before_ad_p2");
                linkedHashMapB.putAll(linkedHashMapC);
                linkedHashMapB.put("startup_tasks_prepared", Boolean.valueOf(z12));
                linkedHashMapB.put("startup_tasks_started", Boolean.valueOf(z13));
                linkedHashMapB.put("startup_scene_ready", Boolean.valueOf(z14));
                Object obj2 = su9.a;
                su9.a(linkedHashMapB);
                su9.d("ad_delay_ab_perf", linkedHashMapB);
                return Unit.a;
            case 6:
                return Boolean.valueOf(mainActivity.D);
            case 7:
                if (mainActivity.E) {
                    Lazy lazy2 = b.d;
                    v57.p().d();
                }
                return Unit.a;
            case 8:
                boolean z15 = MainActivity.P;
                AdFromChannel adFromChannel = c.a;
                c.f(mainActivity);
                return Unit.a;
            case 9:
                boolean z16 = MainActivity.P;
                Lazy lazy3 = wo4.r;
                wo4.h(te6.h0(), mainActivity, null, null, 14);
                return Unit.a;
            case 10:
                boolean z17 = MainActivity.P;
                try {
                    Lazy lazy4 = b.d;
                    v57.p().p();
                    mainActivity.E = true;
                    return Unit.a;
                } finally {
                    mainActivity.D = true;
                }
            case 11:
                boolean z18 = MainActivity.P;
                mainActivity.getClass();
                if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(mainActivity) != 0) {
                    lt8.a.I("m_custom_event", "sys_gp_service_stat", jl5.o("_action", "close"));
                }
                return Unit.a;
            case 12:
                boolean z19 = MainActivity.P;
                AdFromChannel adFromChannel2 = c.a;
                c.f(mainActivity);
                return Unit.a;
            case 13:
                boolean z20 = MainActivity.P;
                Lazy lazy5 = gd8.a;
                jx5 jx5Var = new jx5(21);
                n36 n36Var = new n36(mainActivity, 17);
                mainActivity.getClass();
                gd8.a(n36Var, new qv7(12, mainActivity, jx5Var));
                return Unit.a;
            case 14:
                boolean z21 = MainActivity.P;
                if (!mainActivity.isDestroyed()) {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = dd8.a;
                    dd8.j(mainActivity);
                }
                return Unit.a;
            case 15:
                boolean z22 = MainActivity.P;
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                boolean zB = com.newleaf.app.android.victor.util.g.B();
                mainActivity.getClass();
                try {
                    String[] strArr2 = Build.SUPPORTED_32_BIT_ABIS;
                    strArr2.getClass();
                    if (strArr2.length != 0) {
                        SBUtil.setThreadStackShrinkEnabled(zB);
                        break;
                    }
                } catch (Throwable th3) {
                    rv.C("HomePage", "initNativeHookAsync error=" + th3);
                }
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.setCustomKey("hookOpen", zB);
                }
                return Unit.a;
            case 16:
                boolean z23 = MainActivity.P;
                com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
                boolean zB2 = com.newleaf.app.android.victor.util.g.B();
                mainActivity.getClass();
                try {
                    SBUtil.setLogHookLogEnabled(zB2);
                    break;
                } catch (Throwable th4) {
                    rv.C("HomePage", "initLogHookSync error=" + th4);
                }
                return Unit.a;
            case 17:
                boolean z24 = MainActivity.P;
                mainActivity.runOnUiThread(new m36(mainActivity, c == true ? 1 : 0));
                return Unit.a;
            default:
                boolean z25 = MainActivity.P;
                return new x36(new n36(mainActivity, c2 == true ? 1 : 0), new jx5(5));
        }
    }
}
