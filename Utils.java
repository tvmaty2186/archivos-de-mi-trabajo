package jp.wasabeef.glide.transformations.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Utils {
    private Utils() {
    }

    public static Drawable getMaskDrawable(Context context, int i2) {
        Drawable drawable = context.getDrawable(i2);
        if (drawable != null) {
            return drawable;
        }
        zg0.p("maskId is invalid");
        return null;
    }

    public static int toDp(int i2) {
        return i2 * ((int) Resources.getSystem().getDisplayMetrics().density);
    }
}
