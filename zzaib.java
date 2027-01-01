package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaib {
    private final byte[] zza = new byte[10];
    private boolean zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public final void zza() {
        this.zzb = false;
        this.zzc = 0;
    }

    public final void zzb(zzagp zzagpVar) throws IOException {
        if (this.zzb) {
            return;
        }
        byte[] bArr = this.zza;
        zzagpVar.zzi(bArr, 0, 10);
        zzagpVar.zzl();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.zzb = true;
        }
    }

    public final void zzc(zzaia zzaiaVar, long j, int i2, int i3, int i4, @Nullable zzahz zzahzVar) {
        zzgvz.zzi(this.zzg <= i3 + i4, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.zzb) {
            int i5 = this.zzc;
            int i6 = i5 + 1;
            this.zzc = i6;
            if (i5 == 0) {
                this.zzd = j;
                this.zze = i2;
                this.zzf = 0;
            }
            this.zzf += i3;
            this.zzg = i4;
            if (i6 >= 16) {
                zzd(zzaiaVar, zzahzVar);
            }
        }
    }

    public final void zzd(zzaia zzaiaVar, @Nullable zzahz zzahzVar) {
        if (this.zzc > 0) {
            zzaiaVar.zze(this.zzd, this.zze, this.zzf, this.zzg, zzahzVar);
            this.zzc = 0;
        }
    }
}
