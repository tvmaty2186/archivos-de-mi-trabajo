package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import defpackage.bq3;
import defpackage.gf8;
import defpackage.qx2;
import defpackage.u62;
import defpackage.zg6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
@TargetApi(19)
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {
    @qx2
    public KitKatPurgeableDecoder(bq3 bq3Var) {
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap c(u62 u62Var, BitmapFactory.Options options) {
        ((zg6) u62Var.r()).k();
        throw null;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public final Bitmap d(u62 u62Var, int i2, BitmapFactory.Options options) {
        DalvikPurgeableDecoder.e(u62Var, i2);
        gf8.h(Boolean.valueOf(i2 <= ((zg6) u62Var.r()).k()));
        throw null;
    }
}
