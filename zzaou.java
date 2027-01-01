package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaou {
    private final zzey zza = new zzey();
    private final int[] zzb = new int[256];
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    @Nullable
    public final zzcy zza() {
        int i2;
        if (this.zzd == 0 || this.zze == 0 || this.zzh == 0 || this.zzi == 0) {
            return null;
        }
        zzey zzeyVar = this.zza;
        if (zzeyVar.zze() == 0 || zzeyVar.zzg() != zzeyVar.zze() || !this.zzc) {
            return null;
        }
        zzeyVar.zzh(0);
        int i3 = this.zzh * this.zzi;
        int[] iArr = new int[i3];
        int i4 = 0;
        while (i4 < i3) {
            int iZzs = zzeyVar.zzs();
            if (iZzs != 0) {
                i2 = i4 + 1;
                iArr[i4] = this.zzb[iZzs];
            } else {
                int iZzs2 = zzeyVar.zzs();
                if (iZzs2 != 0) {
                    int iZzs3 = iZzs2 & 63;
                    if ((iZzs2 & 64) != 0) {
                        iZzs3 = (iZzs3 << 8) | zzeyVar.zzs();
                    }
                    int i5 = iZzs2 & 128;
                    int[] iArr2 = this.zzb;
                    i2 = iZzs3 + i4;
                    Arrays.fill(iArr, i4, i2, i5 == 0 ? iArr2[0] : iArr2[zzeyVar.zzs()]);
                }
            }
            i4 = i2;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, this.zzh, this.zzi, Bitmap.Config.ARGB_8888);
        zzcx zzcxVar = new zzcx();
        zzcxVar.zzc(bitmapCreateBitmap);
        zzcxVar.zzi(this.zzf / this.zzd);
        zzcxVar.zzj(0);
        zzcxVar.zzf(this.zzg / this.zze, 0);
        zzcxVar.zzg(0);
        zzcxVar.zzm(this.zzh / this.zzd);
        zzcxVar.zzn(this.zzi / this.zze);
        return zzcxVar.zzr();
    }

    public final void zzb() {
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zza.zza(0);
        this.zzc = false;
    }

    public final /* synthetic */ void zzc(zzey zzeyVar, int i2) {
        if (i2 % 5 != 2) {
            return;
        }
        zzeyVar.zzk(2);
        int[] iArr = this.zzb;
        Arrays.fill(iArr, 0);
        int i3 = 0;
        for (int i4 = i2 / 5; i3 < i4; i4 = i4) {
            int iZzs = zzeyVar.zzs();
            int iZzs2 = zzeyVar.zzs();
            int iZzs3 = zzeyVar.zzs();
            int iZzs4 = zzeyVar.zzs();
            double d = iZzs2;
            int iZzs5 = zzeyVar.zzs() << 24;
            String str = zzfq.zza;
            double d2 = iZzs3 - 128;
            double d3 = iZzs4 - 128;
            iArr[iZzs] = (Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)) << 16) | iZzs5 | (Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)) << 8) | Math.max(0, Math.min((int) ((d3 * 1.772d) + d), 255));
            i3++;
        }
        this.zzc = true;
    }

    public final /* synthetic */ void zzd(zzey zzeyVar, int i2) {
        int iZzx;
        if (i2 < 4) {
            return;
        }
        zzeyVar.zzk(3);
        int i3 = i2 - 4;
        if ((zzeyVar.zzs() & 128) != 0) {
            if (i3 < 7 || (iZzx = zzeyVar.zzx()) < 4) {
                return;
            }
            this.zzh = zzeyVar.zzt();
            this.zzi = zzeyVar.zzt();
            this.zza.zza(iZzx - 4);
            i3 = i2 - 11;
        }
        zzey zzeyVar2 = this.zza;
        int iZzg = zzeyVar2.zzg();
        int iZze = zzeyVar2.zze();
        if (iZzg >= iZze || i3 <= 0) {
            return;
        }
        int iMin = Math.min(i3, iZze - iZzg);
        zzeyVar.zzm(zzeyVar2.zzi(), iZzg, iMin);
        zzeyVar2.zzh(iZzg + iMin);
    }

    public final /* synthetic */ void zze(zzey zzeyVar, int i2) {
        if (i2 < 19) {
            return;
        }
        this.zzd = zzeyVar.zzt();
        this.zze = zzeyVar.zzt();
        zzeyVar.zzk(11);
        this.zzf = zzeyVar.zzt();
        this.zzg = zzeyVar.zzt();
    }
}
