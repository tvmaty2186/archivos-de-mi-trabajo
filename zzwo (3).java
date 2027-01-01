package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzwo extends zzvp {
    final /* synthetic */ boolean zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzux zzc;
    final /* synthetic */ zzaaz zzd;
    final /* synthetic */ zzwp zze;
    private volatile zzvp zzf;

    public zzwo(zzwp zzwpVar, boolean z, boolean z2, zzux zzuxVar, zzaaz zzaazVar) {
        this.zza = z;
        this.zzb = z2;
        this.zzc = zzuxVar;
        this.zzd = zzaazVar;
        Objects.requireNonNull(zzwpVar);
        this.zze = zzwpVar;
    }

    private final zzvp zza() {
        zzvp zzvpVar = this.zzf;
        if (zzvpVar != null) {
            return zzvpVar;
        }
        zzvp zzvpVarZzc = this.zzc.zzc(this.zze, this.zzd);
        this.zzf = zzvpVarZzc;
        return zzvpVarZzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final Object read(zzabb zzabbVar) throws IOException {
        if (!this.zza) {
            return zza().read(zzabbVar);
        }
        zzabbVar.zzn();
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final void write(zzabd zzabdVar, Object obj) throws IOException {
        if (this.zzb) {
            zzabdVar.zzm();
        } else {
            zza().write(zzabdVar, obj);
        }
    }
}
