package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class nr5 {
    public static Lifecycle$Event a(Lifecycle$State lifecycle$State) {
        lifecycle$State.getClass();
        int i2 = mr5.$EnumSwitchMapping$0[lifecycle$State.ordinal()];
        if (i2 == 1) {
            return Lifecycle$Event.ON_DESTROY;
        }
        if (i2 == 2) {
            return Lifecycle$Event.ON_STOP;
        }
        if (i2 != 3) {
            return null;
        }
        return Lifecycle$Event.ON_PAUSE;
    }

    public static Lifecycle$Event b(Lifecycle$State lifecycle$State) {
        lifecycle$State.getClass();
        int i2 = mr5.$EnumSwitchMapping$0[lifecycle$State.ordinal()];
        if (i2 == 1) {
            return Lifecycle$Event.ON_START;
        }
        if (i2 == 2) {
            return Lifecycle$Event.ON_RESUME;
        }
        if (i2 != 5) {
            return null;
        }
        return Lifecycle$Event.ON_CREATE;
    }

    public static Lifecycle$Event c(Lifecycle$State lifecycle$State) {
        lifecycle$State.getClass();
        int i2 = mr5.$EnumSwitchMapping$0[lifecycle$State.ordinal()];
        if (i2 == 1) {
            return Lifecycle$Event.ON_CREATE;
        }
        if (i2 == 2) {
            return Lifecycle$Event.ON_START;
        }
        if (i2 != 3) {
            return null;
        }
        return Lifecycle$Event.ON_RESUME;
    }
}
