package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n31 extends on0 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(ll5.a);

    @Override // defpackage.on0
    public final Bitmap a(mn0 mn0Var, Bitmap bitmap, int i2, int i3) {
        Paint paint = xia.a;
        return (bitmap.getWidth() > i2 || bitmap.getHeight() > i3) ? xia.d(mn0Var, bitmap, i2, i3) : bitmap;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        return obj instanceof n31;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return -670243078;
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(b);
    }
}
