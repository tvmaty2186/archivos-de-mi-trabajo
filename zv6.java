package defpackage;

import com.newleaf.app.android.victor.cmsrn.bridge.appstate.NativeAppStateController$AppState;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zv6 {
    public final Function1 a;
    public final Function1 b;
    public NativeAppStateController$AppState c;

    public zv6(NativeAppStateController$AppState nativeAppStateController$AppState, Function1 function1, Function1 function2) {
        nativeAppStateController$AppState.getClass();
        this.a = function1;
        this.b = function2;
        this.c = nativeAppStateController$AppState;
    }

    public final void a(NativeAppStateController$AppState nativeAppStateController$AppState) {
        if (this.c == nativeAppStateController$AppState) {
            return;
        }
        this.c = nativeAppStateController$AppState;
        int i2 = yv6.$EnumSwitchMapping$0[nativeAppStateController$AppState.ordinal()];
        if (i2 == 1) {
            this.a.invoke(nativeAppStateController$AppState.getValue());
        } else if (i2 == 2) {
            this.b.invoke(nativeAppStateController$AppState.getValue());
        } else {
            if (i2 == 3) {
                return;
            }
            l2c.g();
        }
    }
}
