package defpackage;

import android.os.Looper;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z13 implements c23 {
    @Override // defpackage.c23
    public final gz6 a(v13 v13Var, ox3 ox3Var) {
        if (ox3Var.o == null) {
            return null;
        }
        return new gz6(new DrmSession$DrmSessionException(new UnsupportedDrmException(1), 6001), 21);
    }

    @Override // defpackage.c23
    public final int c(ox3 ox3Var) {
        return ox3Var.o != null ? 1 : 0;
    }

    @Override // defpackage.c23
    public final void b(Looper looper, ay7 ay7Var) {
    }
}
