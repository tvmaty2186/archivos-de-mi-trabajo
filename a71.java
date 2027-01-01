package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a71 extends on0 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(ll5.a);

    @Override // defpackage.on0
    public final Bitmap a(mn0 mn0Var, Bitmap bitmap, int i2, int i3) {
        return xia.c(mn0Var, bitmap, i2, i3);
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        return obj instanceof a71;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return 1101716364;
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(b);
    }
}
