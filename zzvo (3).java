package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzvo extends zzvp {
    final /* synthetic */ zzvp zza;

    public /* synthetic */ zzvo(zzvp zzvpVar, byte[] bArr) {
        Objects.requireNonNull(zzvpVar);
        this.zza = zzvpVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() != 9) {
            return this.zza.read(zzabbVar);
        }
        zzabbVar.zzi();
        return null;
    }

    public final String toString() {
        String string = this.zza.toString();
        return ij6.q(new StringBuilder(string.length() + 21), "NullSafeTypeAdapter[", string, "]");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, Object obj) throws IOException {
        if (obj == null) {
            zzabdVar.zzm();
        } else {
            this.zza.write(zzabdVar, obj);
        }
    }
}
