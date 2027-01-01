package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzadp implements zzaen {
    private static final zzadv zzb = new zzadn();
    private final zzadv zza;

    public zzadp() {
        zzacn zzacnVarZza = zzacn.zza();
        int i2 = zzabi.zza;
        zzado zzadoVar = new zzado(zzacnVarZza, zzb);
        byte[] bArr = zzadb.zzb;
        this.zza = zzadoVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaen
    public final zzaem zza(Class cls) {
        int i2 = zzaeo.zza;
        if (!zzacs.class.isAssignableFrom(cls)) {
            int i3 = zzabi.zza;
        }
        zzadu zzaduVarZzc = this.zza.zzc(cls);
        if (zzaduVarZzc.zza()) {
            int i4 = zzabi.zza;
            return zzaeb.zzh(zzaeo.zzB(), zzach.zza(), zzaduVarZzc.zzb());
        }
        int i5 = zzabi.zza;
        return zzaea.zzm(cls, zzaduVarZzc, zzaed.zza(), zzadl.zza(), zzaeo.zzB(), zzaduVarZzc.zzc() + (-1) != 1 ? zzach.zza() : null, zzadt.zza());
    }
}
