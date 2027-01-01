package com.vungle.ads.internal.network;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h {
    public static final void a(Throwable th) throws Throwable {
        if ((th instanceof ThreadDeath) || (th instanceof LinkageError)) {
            throw th;
        }
    }
}
