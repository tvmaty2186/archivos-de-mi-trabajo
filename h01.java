package defpackage;

import android.graphics.Canvas;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h01 {
    public static final h01 a = new h01();

    public final void a(@NotNull Canvas canvas, boolean z) {
        canvas.getClass();
        if (z) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
