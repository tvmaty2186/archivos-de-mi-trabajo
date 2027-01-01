package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzuw<T> extends zzyy<T> {
    private zzvp zza = null;

    private final zzvp zzc() {
        zzvp zzvpVar = this.zza;
        if (zzvpVar != null) {
            return zzvpVar;
        }
        j2b.h("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final T read(zzabb zzabbVar) throws IOException {
        return (T) zzc().read(zzabbVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, T t) throws IOException {
        zzc().write(zzabdVar, t);
    }

    public final void zza(zzvp zzvpVar) {
        if (this.zza == null) {
            this.zza = zzvpVar;
        } else {
            zg0.o("Delegate is already set");
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzyy
    public final zzvp zzb() {
        return zzc();
    }
}
