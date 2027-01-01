package com.bytedance.sdk.component.adexpress.dj;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    public static Drawable ycx(Context context, com.bytedance.sdk.component.adexpress.dynamic.dj.ul ulVar) {
        if (context == null || ulVar == null) {
            return null;
        }
        return ycx(context, (int) ul.ycx(context, ulVar.wie()), ulVar.dy(), ulVar.bhi());
    }

    public static Drawable ycx(Context context, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i2, i3);
        }
        gradientDrawable.setColor(i4);
        return gradientDrawable;
    }
}
