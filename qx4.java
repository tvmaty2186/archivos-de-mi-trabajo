package defpackage;

import android.app.Application;
import android.os.Process;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.task.main.InitPlayAndSvgaTask$execute$$inlined$runOnMain$1;
import com.newleaf.app.android.victor.util.g;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qx4 {
    public final Application a;

    public qx4(Application application) {
        application.getClass();
        this.a = application;
    }

    public final Object a(Continuation continuation) throws Throwable {
        try {
            if (AppConfig.INSTANCE.getInitAliPlayerSDK() == 0) {
                Application application = this.a;
                VictorApplication victorApplication = application instanceof VictorApplication ? (VictorApplication) application : null;
                if (victorApplication != null) {
                    victorApplication.a();
                }
            } else {
                ox7.b = 0;
                if (g.T()) {
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var.h(0, "player_oom_count_");
                }
                rv.S("PlayerDeviceBlacklist", "resetProcessOOMCount");
                ox7.e();
            }
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            int iIntValue = g58Var2.b(0, "happened_active_kill_app").intValue();
            if (iIntValue != 0) {
                g58 g58Var3 = g.b;
                if (g58Var3 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var3.h(0, "happened_active_kill_app");
            }
            if (iIntValue != 0) {
                zy5.a.f("PlayerCore", "********** active pull app ******************");
                aa4 aa4Var = tt8.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("reason", Boxing.boxInt(iIntValue));
                linkedHashMap.put(TrackingParamKeys.APP_PROCESS_ID, Boxing.boxInt(Process.myPid()));
                is5 is5Var = js5.b;
                linkedHashMap.put("m_java", Boxing.boxInt((int) Math.rint(is5Var.b * 9.5367431640625E-7d)));
                linkedHashMap.put("m_native", Boxing.boxInt((int) Math.rint(is5Var.d * 9.5367431640625E-7d)));
                if (r32.z().booleanValue()) {
                    linkedHashMap.put("total_pss_mb", Boxing.boxInt((int) Math.rint(((double) is5Var.e) * 9.765625E-4d)));
                    linkedHashMap.put("summary_graphics_mb", Boxing.boxInt((int) Math.rint(is5Var.f * 9.765625E-4d)));
                    linkedHashMap.put("summary_java_heap_mb", Boxing.boxInt((int) Math.rint(is5Var.g * 9.765625E-4d)));
                    linkedHashMap.put("summary_native_heap_mb", Boxing.boxInt((int) Math.rint(is5Var.f3320h * 9.765625E-4d)));
                    linkedHashMap.put("system_low_memory", Boxing.boxInt(is5Var.a ? 1 : 0));
                    linkedHashMap.put("avail_mem_mb", Boxing.boxInt((int) Math.rint(is5Var.f3321i * 9.5367431640625E-7d)));
                }
                linkedHashMap.put("time", Boxing.boxLong(System.currentTimeMillis()));
                Unit unit = Unit.a;
                aa4Var.m("m_performance_event", "process_kill", linkedHashMap);
            }
            return Unit.a;
        } catch (Exception e) {
            pa2 pa2Var = ow2.a;
            Object objS = ki1.S(b46.a, new InitPlayAndSvgaTask$execute$$inlined$runOnMain$1(null, e), continuation);
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                return objS;
            }
        }
    }
}
