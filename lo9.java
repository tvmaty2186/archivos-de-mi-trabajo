package defpackage;

import android.util.DisplayMetrics;
import androidx.recyclerview.widget.l;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class lo9 extends l {
    @Override // androidx.recyclerview.widget.l
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
