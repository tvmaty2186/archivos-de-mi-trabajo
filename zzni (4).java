package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzni extends zznd {
    String zzV();

    default long zzW(long j, long j2) {
        if (zze() == 1) {
            return (zzab() || zzac()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    default boolean zzX(long j) {
        return false;
    }

    int zza();

    void zzaa(long j, long j2) throws zzjr;

    boolean zzab();

    boolean zzac();

    zznk zzb();

    void zzc(int i2, zzqn zzqnVar, zzdp zzdpVar);

    void zzcU() throws zzjr;

    void zzcV(zzv[] zzvVarArr, zzzm zzzmVar, long j, long j2, zzxt zzxtVar) throws zzjr;

    @Nullable
    zzzm zzcW();

    boolean zzcX();

    @Nullable
    zzmj zzd();

    int zze();

    void zzf(zznl zznlVar, zzv[] zzvVarArr, zzzm zzzmVar, long j, boolean z, boolean z2, long j2, long j3, zzxt zzxtVar) throws zzjr;

    long zzk();

    void zzl();

    boolean zzm();

    void zzn() throws IOException;

    void zzo(zzbf zzbfVar);

    void zzp(long j, boolean z) throws zzjr;

    void zzq();

    void zzr();

    void zzs();

    default void zzZ() {
    }

    default void zzt() {
    }

    default void zzY(float f, float f2) throws zzjr {
    }
}
