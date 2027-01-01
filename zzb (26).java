package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
enum zzb {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);

    private static final zzbz zzp;
    private final int zzr;

    static {
        zzby zzbyVar = new zzby();
        for (zzb zzbVar : values()) {
            zzbyVar.zza(Integer.valueOf(zzbVar.zzr), zzbVar);
        }
        zzp = zzbyVar.zzb();
    }

    zzb(int i2) {
        this.zzr = i2;
    }

    public static zzb zza(int i2) {
        zzbz zzbzVar = zzp;
        Integer numValueOf = Integer.valueOf(i2);
        return !zzbzVar.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (zzb) zzbzVar.get(numValueOf);
    }
}
