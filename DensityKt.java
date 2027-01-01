package io.adjoe.utils;

import android.content.res.Resources;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDp", "", "", "foundation_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DensityKt {
    public static final float toDp(int i2) {
        return i2 * Resources.getSystem().getDisplayMetrics().density;
    }

    public static final float toDp(float f) {
        return f * Resources.getSystem().getDisplayMetrics().density;
    }
}
