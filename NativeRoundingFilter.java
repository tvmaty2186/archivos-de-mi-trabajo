package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.iw6;
import defpackage.qx2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class NativeRoundingFilter {
    static {
        iw6.H("native-filters");
    }

    @qx2
    private static native void nativeAddRoundedCornersFilter(Bitmap bitmap, int i2, int i3, int i4, int i5);

    @qx2
    private static native void nativeToCircleFastFilter(Bitmap bitmap, boolean z);

    @qx2
    private static native void nativeToCircleFilter(Bitmap bitmap, boolean z);

    @qx2
    private static native void nativeToCircleWithBorderFilter(Bitmap bitmap, int i2, int i3, boolean z);

    @qx2
    public static void toCircle(Bitmap bitmap, boolean z) {
        bitmap.getClass();
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFilter(bitmap, z);
    }

    @qx2
    public static void toCircleFast(Bitmap bitmap, boolean z) {
        bitmap.getClass();
        if (bitmap.getWidth() < 3 || bitmap.getHeight() < 3) {
            return;
        }
        nativeToCircleFastFilter(bitmap, z);
    }
}
