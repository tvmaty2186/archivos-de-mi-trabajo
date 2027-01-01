package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzacb implements zzabv {
    private int zza;
    private int zzb;
    private int zzc = 0;
    private zzabt[] zzd = new zzabt[100];

    public zzacb(boolean z, int i2, int i3) {
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized zzabt zza() {
        zzabt zzabtVar;
        try {
            this.zzb++;
            int i2 = this.zzc;
            if (i2 > 0) {
                zzabt[] zzabtVarArr = this.zzd;
                int i3 = i2 - 1;
                this.zzc = i3;
                zzabtVar = zzabtVarArr[i3];
                if (zzabtVar == null) {
                    throw null;
                }
                zzabtVarArr[i3] = null;
            } else {
                zzabtVar = new zzabt(new byte[65536], 0);
                int i4 = this.zzb;
                zzabt[] zzabtVarArr2 = this.zzd;
                int length = zzabtVarArr2.length;
                if (i4 > length) {
                    this.zzd = (zzabt[]) Arrays.copyOf(zzabtVarArr2, length + length);
                    return zzabtVar;
                }
            }
            return zzabtVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzb(zzabt zzabtVar) {
        zzabt[] zzabtVarArr = this.zzd;
        int i2 = this.zzc;
        this.zzc = i2 + 1;
        zzabtVarArr[i2] = zzabtVar;
        this.zzb--;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzc(@Nullable zzabu zzabuVar) {
        while (zzabuVar != null) {
            zzabt[] zzabtVarArr = this.zzd;
            int i2 = this.zzc;
            this.zzc = i2 + 1;
            zzabtVarArr[i2] = zzabuVar.zzd();
            this.zzb--;
            zzabuVar = zzabuVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final synchronized void zzd() {
        int i2 = this.zza;
        String str = zzfq.zza;
        int iMax = Math.max(0, ((i2 + 65535) / 65536) - this.zzb);
        int i3 = this.zzc;
        if (iMax >= i3) {
            return;
        }
        Arrays.fill(this.zzd, iMax, i3, (Object) null);
        this.zzc = iMax;
    }

    public final synchronized void zze() {
        zzf(0);
    }

    public final synchronized void zzf(int i2) {
        int i3 = this.zza;
        this.zza = i2;
        if (i2 < i3) {
            zzd();
        }
    }

    public final synchronized int zzg() {
        return this.zzb * 65536;
    }

    public final synchronized int zzh() {
        return this.zzc * 65536;
    }
}
