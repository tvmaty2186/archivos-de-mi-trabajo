package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b68 {
    public static final b68 a = new b68();
    public static ArrayList b;
    public static ArrayList c;

    public final void a(@NotNull Layout layout, @NotNull Canvas canvas, @Nullable Path path, @Nullable Paint paint) {
        layout.getClass();
        canvas.getClass();
        if (path != null) {
            if (b == null) {
                b = new ArrayList();
            }
            if (c == null) {
                c = new ArrayList();
            }
        }
        layout.draw(canvas, b, c, path, paint, 0);
    }
}
