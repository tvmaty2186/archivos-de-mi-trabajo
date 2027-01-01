package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"androidx/lifecycle/Lifecycle$State", "", "Landroidx/lifecycle/Lifecycle$State;", "<init>", "(Ljava/lang/String;I)V", "state", "", "isAtLeast", "(Landroidx/lifecycle/Lifecycle$State;)Z", "DESTROYED", "INITIALIZED", "CREATED", "STARTED", "RESUMED", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum Lifecycle$State {
    DESTROYED,
    INITIALIZED,
    CREATED,
    STARTED,
    RESUMED;

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final boolean isAtLeast(@NotNull Lifecycle$State state) {
        state.getClass();
        return compareTo(state) >= 0;
    }
}
