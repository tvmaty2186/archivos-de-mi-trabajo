package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqw implements zzaqp {
    private final zzars zza;
    private long zzf;
    private String zzh;
    private zzaia zzi;
    private zzaqv zzj;
    private boolean zzk;
    private boolean zzm;
    private final String zzb = "video/mp2t";
    private final boolean[] zzg = new boolean[3];
    private final zzarg zzc = new zzarg(7, 128);
    private final zzarg zzd = new zzarg(8, 128);
    private final zzarg zze = new zzarg(6, 128);
    private long zzl = C.TIME_UNSET;
    private final zzey zzn = new zzey();

    public zzaqw(zzars zzarsVar, boolean z, boolean z2, String str) {
        this.zza = zzarsVar;
    }

    private final void zzg(long j, int i2, long j2) {
        if (!this.zzk) {
            this.zzc.zzc(i2);
            this.zzd.zzc(i2);
        }
        this.zze.zzc(i2);
        this.zzj.zzd(j, i2, j2, this.zzm);
    }

    private final void zzh(byte[] bArr, int i2, int i3) {
        if (!this.zzk) {
            this.zzc.zzd(bArr, i2, i3);
            this.zzd.zzd(bArr, i2, i3);
        }
        this.zze.zzd(bArr, i2, i3);
    }

    private final void zzi(long j, int i2, int i3, long j2) {
        if (!this.zzk) {
            zzarg zzargVar = this.zzc;
            zzargVar.zze(i3);
            zzarg zzargVar2 = this.zzd;
            zzargVar2.zze(i3);
            if (this.zzk) {
                if (zzargVar.zzb()) {
                    zzgu zzguVarZze = zzgv.zze(zzargVar.zza, 4, zzargVar.zzb);
                    this.zza.zzb(zzguVarZze.zzm);
                    this.zzj.zza(zzguVarZze);
                    zzargVar.zza();
                } else if (zzargVar2.zzb()) {
                    this.zzj.zzb(zzgv.zzh(zzargVar2.zza, 4, zzargVar2.zzb));
                    zzargVar2.zza();
                }
            } else if (zzargVar.zzb() && zzargVar2.zzb()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(zzargVar.zza, zzargVar.zzb));
                arrayList.add(Arrays.copyOf(zzargVar2.zza, zzargVar2.zzb));
                zzgu zzguVarZze2 = zzgv.zze(zzargVar.zza, 4, zzargVar.zzb);
                zzgt zzgtVarZzh = zzgv.zzh(zzargVar2.zza, 4, zzargVar2.zzb);
                String strZzb = zzdr.zzb(zzguVarZze2.zza, zzguVarZze2.zzb, zzguVarZze2.zzc);
                zzaia zzaiaVar = this.zzi;
                zzt zztVar = new zzt();
                zztVar.zza(this.zzh);
                zztVar.zzn(this.zzb);
                zztVar.zzo("video/avc");
                zztVar.zzk(strZzb);
                zztVar.zzv(zzguVarZze2.zze);
                zztVar.zzw(zzguVarZze2.zzf);
                zzh zzhVar = new zzh();
                zzhVar.zza(zzguVarZze2.zzj);
                zzhVar.zzb(zzguVarZze2.zzk);
                zzhVar.zzc(zzguVarZze2.zzl);
                zzhVar.zze(zzguVarZze2.zzh + 8);
                zzhVar.zzf(zzguVarZze2.zzi + 8);
                zztVar.zzF(zzhVar.zzg());
                zztVar.zzC(zzguVarZze2.zzg);
                zztVar.zzr(arrayList);
                int i4 = zzguVarZze2.zzm;
                zztVar.zzq(i4);
                zzaiaVar.zzD(zztVar.zzQ());
                this.zzk = true;
                this.zza.zzb(i4);
                this.zzj.zza(zzguVarZze2);
                this.zzj.zzb(zzgtVarZzh);
                zzargVar.zza();
                zzargVar2.zza();
            }
        }
        zzarg zzargVar3 = this.zze;
        if (zzargVar3.zze(i3)) {
            int iZza = zzgv.zza(zzargVar3.zza, zzargVar3.zzb);
            zzey zzeyVar = this.zzn;
            zzeyVar.zzb(zzargVar3.zza, iZza);
            zzeyVar.zzh(4);
            this.zza.zzc(j2, zzeyVar);
        }
        if (this.zzj.zze(j, i2, this.zzk)) {
            this.zzm = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzf = 0L;
        this.zzm = false;
        this.zzl = C.TIME_UNSET;
        zzgv.zzj(this.zzg);
        this.zzc.zza();
        this.zzd.zza();
        this.zze.zza();
        this.zza.zze();
        zzaqv zzaqvVar = this.zzj;
        if (zzaqvVar != null) {
            zzaqvVar.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzh = zzasdVar.zzc();
        zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 2);
        this.zzi = zzaiaVarZzt;
        this.zzj = new zzaqv(zzaiaVarZzt, false, false);
        this.zza.zza(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzl = j;
        int i3 = i2 & 2;
        this.zzm = (i3 != 0) | this.zzm;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041  */
    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        int i2;
        int i3;
        this.zzi.getClass();
        String str = zzfq.zza;
        int iZzg = zzeyVar.zzg();
        int iZze = zzeyVar.zze();
        byte[] bArrZzi = zzeyVar.zzi();
        this.zzf += (long) zzeyVar.zzd();
        this.zzi.zzc(zzeyVar, zzeyVar.zzd());
        while (true) {
            int iZzi = zzgv.zzi(bArrZzi, iZzg, iZze, this.zzg);
            if (iZzi == iZze) {
                zzh(bArrZzi, iZzg, iZze);
                return;
            }
            int i4 = bArrZzi[iZzi + 3] & 31;
            if (iZzi > 0) {
                int i5 = iZzi - 1;
                if (bArrZzi[i5] == 0) {
                    i3 = 4;
                    i2 = i5;
                } else {
                    i2 = iZzi;
                    i3 = 3;
                }
            } else {
                i2 = iZzi;
                i3 = 3;
            }
            int i6 = i2 - iZzg;
            if (i6 > 0) {
                zzh(bArrZzi, iZzg, i2);
            }
            int i7 = iZze - i2;
            long j = this.zzf - ((long) i7);
            zzi(j, i7, i6 < 0 ? -i6 : 0, this.zzl);
            zzg(j, i4, this.zzl);
            iZzg = i2 + i3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        this.zzi.getClass();
        String str = zzfq.zza;
        this.zza.zzd();
        zzi(this.zzf, 0, 0, this.zzl);
        zzg(this.zzf, 9, this.zzl);
        zzi(this.zzf, 0, 0, this.zzl);
    }
}
