package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.gf8;
import defpackage.iw6;
import defpackage.qx2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class NativeBlurFilter {
    static {
        iw6.H("native-filters");
    }

    public static void a(Bitmap bitmap, int i2, int i3) {
        gf8.h(Boolean.valueOf(i2 > 0));
        gf8.h(Boolean.valueOf(i3 > 0));
        nativeIterativeBoxBlur(bitmap, i2, i3);
    }

    @qx2
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i2, int i3);
}
