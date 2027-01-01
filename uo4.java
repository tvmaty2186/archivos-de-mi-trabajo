package defpackage;

import android.os.Debug;
import android.os.Process;
import androidx.room.b;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import io.ktor.util.debug.IntellijIdeaDebugDetector;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class uo4 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ uo4(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new wo4();
            case 1:
                return new kl3();
            case 2:
                return Boolean.valueOf(IntellijIdeaDebugDetector.a());
            case 3:
                return Unit.a;
            case 4:
                LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_RESUME, Boolean.TYPE).post(Boolean.FALSE);
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                int i2 = InteractNewPlayerPanelView.k;
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return new rl9(0, 0, z69.a(24.0f), true);
            case 10:
                return new rl9(0, 0, z69.a(12.0f), true);
            case 11:
                return Unit.a;
            case 12:
                LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_REPLAY, String.class).post("");
                return Unit.a;
            case 13:
                LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_OPTIONS_AUTO_JUMP_NEXT, String.class).post("");
                return Unit.a;
            case 14:
                int i3 = InteractPlayerOptionsView.D;
                LiveEventBus.get("interact_options_panel_from_user_touch").post("");
                return Unit.a;
            case 15:
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                return Unit.a;
            case 16:
                return (n3b) fy8.j.e().create(n3b.class);
            case 17:
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                Process.killProcess(Process.myPid());
                System.exit(10);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            case 20:
                CopyOnWriteArrayList copyOnWriteArrayList = xi5.a;
                return "handleJsCommand not found";
            case 21:
                return mk5.b;
            case 22:
                return ck5.b;
            case 23:
                return ak5.b;
            case 24:
                return fk5.b;
            case 25:
                return hj5.b;
            case 26:
                int i4 = KoLevelTagView.u;
                return Unit.a;
            case 27:
                int i5 = KoLevelTagView.u;
                return Unit.a;
            case 28:
                return new s78();
            default:
                return Double.valueOf(Debug.getPss() / 1024.0d);
        }
    }

    public /* synthetic */ uo4(b bVar, int i2) {
        this.a = i2;
    }
}
