package com.google.android.gms.internal.ads;

import defpackage.k5c;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzavj extends zzioq implements Closeable {
    static {
        zziox.zzb(zzavj.class);
    }

    public zzavj(zzior zziorVar, zzavi zzaviVar) throws IOException {
        zzd(zziorVar, zziorVar.zzb(), zzaviVar);
    }

    @Override // com.google.android.gms.internal.ads.zzioq
    public final String toString() {
        String string = this.zzc.toString();
        StringBuilder sb = new StringBuilder(k5c.d(7, string));
        sb.append("model(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzioq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }
}
