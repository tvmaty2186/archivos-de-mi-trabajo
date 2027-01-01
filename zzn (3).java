package com.google.android.gms.auth;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzn {
    public static final /* synthetic */ zzn[] a;
    public static final zzn zza;
    public static final zzn zzb;
    public static final zzn zzc;

    static {
        zzn zznVar = new zzn("LEGACY", 0);
        zza = zznVar;
        zzn zznVar2 = new zzn("AUTH_INSTANTIATION", 1);
        zzb = zznVar2;
        zzn zznVar3 = new zzn("CALLER_INSTANTIATION", 2);
        zzc = zznVar3;
        a = new zzn[]{zznVar, zznVar2, zznVar3};
    }

    public static zzn[] values() {
        return (zzn[]) a.clone();
    }
}
