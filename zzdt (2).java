package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzdt extends zzdq {
    private final zzdv zza;

    public zzdt(zzdv zzdvVar, int i2) {
        super(zzdvVar.size(), i2);
        this.zza = zzdvVar;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdq
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
