package defpackage;

import android.os.Handler;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$Priority;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.util.g;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m36 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ m36(MainActivity mainActivity, int i2) {
        this.a = i2;
        this.b = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        int i3 = 11;
        MainActivity mainActivity = this.b;
        int i4 = 0;
        switch (i2) {
            case 0:
                boolean z = MainActivity.P;
                final MainActivity mainActivity2 = this.b;
                if (mainActivity2.isDestroyed() || mainActivity2.isFinishing()) {
                    return;
                }
                if (!xxa.a.b()) {
                    mainActivity2.getWindow().addFlags(8192);
                }
                mainActivity2.getWindow().addFlags(128);
                g gVar = g.a;
                if (g.R()) {
                    b bVar = b.I;
                    bVar.z = true;
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.g("first_launch", false);
                    g58 g58Var2 = g.b;
                    if (g58Var2 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var2.g("earn_reward_show_bonus_rename_tips", false);
                    g58 g58Var3 = g.b;
                    if (g58Var3 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var3.g("show_for_you_new_channel_red_point", false);
                    bVar.l(0);
                } else {
                    b bVar2 = b.I;
                    bVar2.z = false;
                    bVar2.l(1);
                }
                AppConfig appConfig = AppConfig.INSTANCE;
                appConfig.setInitApp(true);
                MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority = MainActivityStartupTaskOrchestrator$Priority.P1;
                int i5 = 14;
                MainActivity.C(mainActivity2, "NetWorkManager.init", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(i5), 28);
                MainActivity.C(mainActivity2, "RewardWebManager.init", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new n36(mainActivity2, 10), 28);
                int i6 = 15;
                MainActivity.C(mainActivity2, "CMSReactInit", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(i6), 28);
                MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority2 = MainActivityStartupTaskOrchestrator$Priority.P2;
                MainActivity.C(mainActivity2, "googleServerEnableReport", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity2, i3), 28);
                if (!mainActivity2.F) {
                    mainActivity2.F = true;
                    MainActivity.C(mainActivity2, "CmsApm.onStartupCompleted", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new jx5(17), 28);
                    MainActivity.C(mainActivity2, "SaveAppCurrentLanguage", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new n36(mainActivity2, 13), 28);
                    MainActivity.C(mainActivity2, "PushWorkManage.sendAlarm", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(18), 28);
                    MainActivity.C(mainActivity2, "InstallAppList.report", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new Function0() { // from class: com.newleaf.app.android.victor.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            boolean z2 = MainActivity.P;
                            Lazy lazy = c.a;
                            c.c(androidx.lifecycle.b.a(mainActivity2), null, null, new MainActivity$enqueueInitByDelayTasksOnce$4$1(null));
                            return Unit.a;
                        }
                    }, 28);
                    MainActivity.C(mainActivity2, "AdJoe.warmUp", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(19), 28);
                    MainActivity.C(mainActivity2, "initSLS", mainActivityStartupTaskOrchestrator$Priority2, null, null, null, new jx5(20), 28);
                    MainActivity.C(mainActivity2, "SharedPreferencesHook", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new n36(mainActivity2, i4), 28);
                    MainActivity.C(mainActivity2, "initPushChannel", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new n36(mainActivity2, i5), 28);
                    MainActivity.C(mainActivity2, "NativeHook.init", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new n36(mainActivity2, i6), 28);
                    MainActivity.C(mainActivity2, "LogHook.init", mainActivityStartupTaskOrchestrator$Priority, null, null, null, new n36(mainActivity2, 16), 28);
                }
                m36 m36Var = mainActivity2.N;
                if (mainActivity2.H || mainActivity2.isDestroyed() || mainActivity2.isFinishing()) {
                    return;
                }
                mainActivity2.H = true;
                g58 g58Var4 = g.b;
                if (g58Var4 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                long jIntValue = ((long) g58Var4.b(6, "ad_duration").intValue()) * 1000;
                Handler mainHandler = appConfig.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.removeCallbacks(m36Var);
                }
                Handler mainHandler2 = appConfig.getMainHandler();
                if (mainHandler2 != null) {
                    mainHandler2.postDelayed(m36Var, jIntValue);
                }
                mainActivity2.E();
                return;
            case 1:
                boolean z2 = MainActivity.P;
                tc8.d(mainActivity);
                return;
            default:
                boolean z3 = MainActivity.P;
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = "unknown";
                mainActivity.runOnUiThread(new u11(i4, ref$ObjectRef, mainActivity, i3));
                return;
        }
    }
}
