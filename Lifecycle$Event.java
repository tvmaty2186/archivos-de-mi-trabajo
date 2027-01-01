package androidx.lifecycle;

import defpackage.l2c;
import defpackage.mr5;
import defpackage.nr5;
import defpackage.or5;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"androidx/lifecycle/Lifecycle$Event", "", "Landroidx/lifecycle/Lifecycle$Event;", "<init>", "(Ljava/lang/String;I)V", "Landroidx/lifecycle/Lifecycle$State;", "getTargetState", "()Landroidx/lifecycle/Lifecycle$State;", "targetState", "Companion", "nr5", "ON_CREATE", "ON_START", "ON_RESUME", "ON_PAUSE", "ON_STOP", "ON_DESTROY", "ON_ANY", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum Lifecycle$Event {
    ON_CREATE,
    ON_START,
    ON_RESUME,
    ON_PAUSE,
    ON_STOP,
    ON_DESTROY,
    ON_ANY;

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static final nr5 Companion = new nr5();

    @Nullable
    public static final Lifecycle$Event downFrom(@NotNull Lifecycle$State lifecycle$State) {
        Companion.getClass();
        return nr5.a(lifecycle$State);
    }

    @Nullable
    public static final Lifecycle$Event downTo(@NotNull Lifecycle$State lifecycle$State) {
        Companion.getClass();
        lifecycle$State.getClass();
        int i2 = mr5.$EnumSwitchMapping$0[lifecycle$State.ordinal()];
        if (i2 == 1) {
            return ON_STOP;
        }
        if (i2 == 2) {
            return ON_PAUSE;
        }
        if (i2 != 4) {
            return null;
        }
        return ON_DESTROY;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @Nullable
    public static final Lifecycle$Event upFrom(@NotNull Lifecycle$State lifecycle$State) {
        Companion.getClass();
        return nr5.b(lifecycle$State);
    }

    @Nullable
    public static final Lifecycle$Event upTo(@NotNull Lifecycle$State lifecycle$State) {
        Companion.getClass();
        return nr5.c(lifecycle$State);
    }

    @NotNull
    public final Lifecycle$State getTargetState() {
        switch (or5.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
                return Lifecycle$State.CREATED;
            case 3:
            case 4:
                return Lifecycle$State.STARTED;
            case 5:
                return Lifecycle$State.RESUMED;
            case 6:
                return Lifecycle$State.DESTROYED;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                l2c.g();
                return null;
        }
    }
}
