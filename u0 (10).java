package com.facebook;

import com.facebook.internal.g1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 {
    public static void a() {
        AccessToken.Companion.getClass();
        AccessToken accessTokenD = e.d();
        if (accessTokenD == null) {
            return;
        }
        if (!e.f()) {
            v0.d.k().a(null, true);
        } else {
            g1.p(new l(3), accessTokenD.getToken());
        }
    }

    public static Profile b() {
        return v0.d.k().c;
    }
}
