package defpackage;

import android.os.Looper;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.drm.DrmSession$DrmSessionException;
import io.bidmachine.media3.exoplayer.drm.UnsupportedDrmException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class y13 implements b23 {
    @Override // defpackage.b23
    public final ab6 a(u13 u13Var, b bVar) {
        if (bVar.r == null) {
            return null;
        }
        return new ab6(new DrmSession$DrmSessionException(new UnsupportedDrmException(1), 6001), 23);
    }

    @Override // defpackage.b23
    public final int c(b bVar) {
        return bVar.r != null ? 1 : 0;
    }

    @Override // defpackage.b23
    public final void b(Looper looper, zx7 zx7Var) {
    }
}
