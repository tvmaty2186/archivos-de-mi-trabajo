package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import defpackage.gf8;
import defpackage.iw6;
import defpackage.mt4;
import defpackage.qx2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class Bitmaps {
    public static final /* synthetic */ int a = 0;

    static {
        List list = mt4.a;
        iw6.H("imagepipeline");
    }

    @qx2
    public static void copyBitmap(Bitmap bitmap, Bitmap bitmap2) {
        gf8.h(Boolean.valueOf(bitmap2.getConfig() == bitmap.getConfig()));
        gf8.h(Boolean.valueOf(bitmap.isMutable()));
        gf8.h(Boolean.valueOf(bitmap.getWidth() == bitmap2.getWidth()));
        gf8.h(Boolean.valueOf(bitmap.getHeight() == bitmap2.getHeight()));
        nativeCopyBitmap(bitmap, bitmap.getRowBytes(), bitmap2, bitmap2.getRowBytes(), bitmap.getHeight());
    }

    @qx2
    private static native void nativeCopyBitmap(Bitmap bitmap, int i2, Bitmap bitmap2, int i3, int i4);
}
