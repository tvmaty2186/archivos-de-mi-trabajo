package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbih extends PushbackInputStream {
    final /* synthetic */ zzbik zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbih(zzbik zzbikVar, InputStream inputStream, int i2) {
        super(inputStream, 1);
        Objects.requireNonNull(zzbikVar);
        this.zza = zzbikVar;
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.zza.zzc.zzb();
        super.close();
    }
}
