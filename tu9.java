package defpackage;

import com.newleaf.app.android.victor.launch.StartupState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tu9 {
    public final Object a = new Object();

    public tu9() {
        StartupState startupState = StartupState.IDLE;
    }

    public final void a(StartupState startupState) {
        startupState.getClass();
        synchronized (this.a) {
            Unit unit = Unit.a;
        }
    }
}
