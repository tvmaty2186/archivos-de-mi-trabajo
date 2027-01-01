package defpackage;

import androidx.compose.runtime.AtomicInt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kv9 implements jv9 {
    public static final int $stable = 0;

    @NotNull
    private final AtomicInt readerKind = new AtomicInt(0);

    /* JADX INFO: renamed from: isReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final boolean m822isReadInh_f27i8$runtime_release(int i2) {
        return (this.readerKind.get() & i2) != 0;
    }

    /* JADX INFO: renamed from: recordReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final void m823recordReadInh_f27i8$runtime_release(int i2) {
        int i3;
        do {
            i3 = this.readerKind.get();
            if ((i3 & i2) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(i3, i3 | i2));
    }
}
