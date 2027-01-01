package io.adjoe.foundation;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: renamed from: io.adjoe.foundation.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class C3019g extends LruCache {
    public C3019g() {
        super(10485760);
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        ((String) obj).getClass();
        bitmap.getClass();
        return bitmap.getByteCount() / 1024;
    }
}
