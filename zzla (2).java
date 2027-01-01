package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzla implements zzmh {
    private static final zzln zza = new zzld();
    private final zzln zzb;

    public zzla() {
        this(new zzlf(zzke.zza(), zza));
    }

    @Override // com.google.android.gms.internal.measurement.zzmh
    public final <T> zzme<T> zza(Class<T> cls) {
        zzmg.zza((Class<?>) cls);
        zzlk zzlkVarZza = this.zzb.zza(cls);
        if (zzlkVarZza.zzc()) {
            return zzls.zza(zzmg.zza(), zzjx.zza(), zzlkVarZza.zza());
        }
        return zzlq.zza(cls, zzlkVarZza, zzlw.zza(), zzky.zza(), zzmg.zza(), zzlc.zza[zzlkVarZza.zzb().ordinal()] != 1 ? zzjx.zza() : null, zzll.zza());
    }

    private zzla(zzln zzlnVar) {
        this.zzb = (zzln) zzkj.zza(zzlnVar, "messageInfoFactory");
    }
}
