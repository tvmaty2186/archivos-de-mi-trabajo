package com.google.ads.interactivemedia.v3.internal;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzoq {
    final /* synthetic */ zzor zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzoq(zzor zzorVar, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(zzorVar);
        this.zza = zzorVar;
        this.zzb = bArr;
    }

    public final synchronized void zza() {
        try {
            zzor zzorVar = this.zza;
            if (zzorVar.zzb) {
                zzou zzouVar = zzorVar.zza;
                zzouVar.zzg(this.zzb);
                zzouVar.zzh(this.zzc);
                zzouVar.zzi(this.zzd);
                zzouVar.zzf(null);
                zzouVar.zze();
            }
        } catch (RemoteException unused) {
        }
    }

    public final zzoq zzb(int i2) {
        this.zzc = i2;
        return this;
    }

    public final zzoq zzc(int i2) {
        this.zzd = i2;
        return this;
    }
}
