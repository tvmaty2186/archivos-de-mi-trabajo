package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgbt {
    final /* synthetic */ zzgbu zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzgbt(zzgbu zzgbuVar, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(zzgbuVar);
        this.zza = zzgbuVar;
        this.zzb = bArr;
    }

    public final synchronized void zza() {
        try {
            zzgbu zzgbuVar = this.zza;
            if (zzgbuVar.zzb) {
                zzgbx zzgbxVar = zzgbuVar.zza;
                zzgbxVar.zzg(this.zzb);
                zzgbxVar.zzh(this.zzc);
                zzgbxVar.zzi(this.zzd);
                zzgbxVar.zzf(null);
                zzgbxVar.zze();
            }
        } catch (RemoteException unused) {
        }
    }

    public final zzgbt zzb(int i2) {
        this.zzc = i2;
        return this;
    }

    public final zzgbt zzc(int i2) {
        this.zzd = i2;
        return this;
    }
}
