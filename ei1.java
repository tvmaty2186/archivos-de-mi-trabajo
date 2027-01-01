package defpackage;

import android.app.Application;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayerGlobalSettings;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ei1 {
    public final LinkedHashMap a;
    public final LinkedHashMap b;
    public final Controller c;

    public ei1(Controller controller) {
        controller.getClass();
        this.a = new LinkedHashMap(3, 0.75f, true);
        this.b = new LinkedHashMap(6, 0.75f, true);
        this.c = Controller.UNKNOWN;
        Application application = AppConfig.INSTANCE.getApplication();
        application.getClass();
        if (bxb.e == null) {
            bxb.e = new WeakReference(application.getApplicationContext());
            if (bxb.d == null) {
                bxb.d = Executors.newSingleThreadExecutor(new fj());
            }
            rv.S("PlayerCore", "[Pool_Ali] AliPlayerPool init true");
        }
        AliPlayerGlobalSettings.setUseHttp2(true);
        this.c = controller;
        rv.S("PlayerCore", "[Pool_Common] setCurrentController=" + controller);
        if (controller == Controller.COMMON || controller == Controller.COMMON_FORWARD) {
            LiveEventBus.get(EventBusConfigKt.EVENT_PLAYER_ACTIVITY).post(Integer.valueOf(!r32.z().booleanValue() ? 1 : 0));
        }
    }

    public final void a() {
        synchronized (this.a) {
            try {
                for (Object obj : this.a.values()) {
                    obj.getClass();
                    AliPlayer aliPlayer = (AliPlayer) obj;
                    String str = "RELEASE";
                    mi miVar = (mi) this.b.remove(Integer.valueOf(aliPlayer.hashCode()));
                    if (miVar != null) {
                        miVar.a(aliPlayer.hashCode());
                    }
                    bxb.g--;
                    ExecutorService executorService = bxb.d;
                    if (executorService != null) {
                        executorService.execute(new z4(aliPlayer, str));
                    }
                }
                this.a.clear();
                this.b.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
