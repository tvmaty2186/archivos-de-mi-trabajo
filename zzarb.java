package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzarb implements zzaqp {
    private final zzey zza;
    private final zzahl zzb;

    @Nullable
    private final String zzc;
    private final int zzd;
    private final String zze;
    private zzaia zzf;
    private String zzg;
    private int zzh = 0;
    private int zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzarb(@Nullable String str, int i2, String str2) {
        zzey zzeyVar = new zzey(4);
        this.zza = zzeyVar;
        zzeyVar.zzi()[0] = -1;
        this.zzb = new zzahl();
        this.zzn = C.TIME_UNSET;
        this.zzc = str;
        this.zzd = i2;
        this.zze = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzh = 0;
        this.zzi = 0;
        this.zzk = false;
        this.zzn = C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzg = zzasdVar.zzc();
        this.zzf = zzagrVar.zzt(zzasdVar.zzb(), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzn = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzf.getClass();
        while (zzeyVar.zzd() > 0) {
            int i2 = this.zzh;
            if (i2 == 0) {
                byte[] bArrZzi = zzeyVar.zzi();
                int iZzg = zzeyVar.zzg();
                int iZze = zzeyVar.zze();
                while (true) {
                    if (iZzg >= iZze) {
                        zzeyVar.zzh(iZze);
                        break;
                    }
                    int i3 = iZzg + 1;
                    byte b = bArrZzi[iZzg];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.zzk && (b & 224) == 224;
                    this.zzk = z;
                    if (z2) {
                        zzeyVar.zzh(i3);
                        this.zzk = false;
                        this.zza.zzi()[1] = bArrZzi[iZzg];
                        this.zzi = 2;
                        this.zzh = 1;
                        break;
                    }
                    iZzg = i3;
                }
            } else if (i2 != 1) {
                int iMin = Math.min(zzeyVar.zzd(), this.zzm - this.zzi);
                this.zzf.zzc(zzeyVar, iMin);
                int i4 = this.zzi + iMin;
                this.zzi = i4;
                if (i4 >= this.zzm) {
                    zzgvz.zzh(this.zzn != C.TIME_UNSET);
                    this.zzf.zze(this.zzn, 1, this.zzm, 0, null);
                    this.zzn += this.zzl;
                    this.zzi = 0;
                    this.zzh = 0;
                }
            } else {
                int iMin2 = Math.min(zzeyVar.zzd(), 4 - this.zzi);
                zzey zzeyVar2 = this.zza;
                zzeyVar.zzm(zzeyVar2.zzi(), this.zzi, iMin2);
                int i5 = this.zzi + iMin2;
                this.zzi = i5;
                if (i5 >= 4) {
                    zzeyVar2.zzh(0);
                    zzahl zzahlVar = this.zzb;
                    if (zzahlVar.zza(zzeyVar2.zzB())) {
                        this.zzm = zzahlVar.zzc;
                        if (!this.zzj) {
                            this.zzl = (((long) zzahlVar.zzg) * 1000000) / ((long) zzahlVar.zzd);
                            zzt zztVar = new zzt();
                            zztVar.zza(this.zzg);
                            zztVar.zzn(this.zze);
                            zztVar.zzo(zzahlVar.zzb);
                            zztVar.zzp(4096);
                            zztVar.zzH(zzahlVar.zze);
                            zztVar.zzJ(zzahlVar.zzd);
                            zztVar.zze(this.zzc);
                            zztVar.zzg(this.zzd);
                            this.zzf.zzD(zztVar.zzQ());
                            this.zzj = true;
                        }
                        zzeyVar2.zzh(0);
                        this.zzf.zzc(zzeyVar2, 4);
                        this.zzh = 2;
                    } else {
                        this.zzi = 0;
                        this.zzh = 1;
                    }
                }
            }
        }
    }
}
