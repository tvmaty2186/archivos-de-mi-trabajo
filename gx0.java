package defpackage;

import java.util.regex.Pattern;
import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class gx0 extends kx8 {
    public final DiskLruCache.Snapshot d;
    public final String e;
    public final String f;
    public final in8 g;

    public gx0(DiskLruCache.Snapshot snapshot, String str, String str2) {
        this.d = snapshot;
        this.e = str;
        this.f = str2;
        this.g = new in8(new fx0(snapshot.getSource(1), this));
    }

    @Override // defpackage.kx8
    public final long contentLength() {
        String str = this.f;
        if (str != null) {
            return Util.toLongOrDefault(str, -1L);
        }
        return -1L;
    }

    @Override // defpackage.kx8
    public final cg6 contentType() {
        String str = this.e;
        if (str != null) {
            Pattern pattern = cg6.e;
            try {
                return xz8.E(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.kx8
    public final lt0 source() {
        return this.g;
    }
}
