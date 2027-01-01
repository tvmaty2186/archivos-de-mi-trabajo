package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzix extends zzit {
    private final zziz zza;

    public zzix(zziz zzizVar, int i2) {
        super(zzizVar.size(), i2);
        this.zza = zzizVar;
    }

    @Override // com.google.android.gms.internal.pal.zzit
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
