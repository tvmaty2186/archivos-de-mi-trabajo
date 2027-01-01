package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaqy implements zzaqp {
    private final zzars zza;
    private String zzb;
    private zzaia zzc;
    private zzaqx zzd;
    private boolean zze;
    private long zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzarg zzg = new zzarg(32, 128);
    private final zzarg zzh = new zzarg(33, 128);
    private final zzarg zzi = new zzarg(34, 128);
    private final zzarg zzj = new zzarg(39, 128);
    private final zzarg zzk = new zzarg(40, 128);
    private long zzm = C.TIME_UNSET;
    private final zzey zzn = new zzey();

    public zzaqy(zzars zzarsVar, String str) {
        this.zza = zzarsVar;
    }

    private final void zzg(long j, int i2, int i3, long j2) {
        this.zzd.zzb(j, i2, i3, j2, this.zze);
        if (!this.zze) {
            this.zzg.zzc(i3);
            this.zzh.zzc(i3);
            this.zzi.zzc(i3);
        }
        this.zzj.zzc(i3);
        this.zzk.zzc(i3);
    }

    private final void zzh(byte[] bArr, int i2, int i3) {
        this.zzd.zzc(bArr, i2, i3);
        if (!this.zze) {
            this.zzg.zzd(bArr, i2, i3);
            this.zzh.zzd(bArr, i2, i3);
            this.zzi.zzd(bArr, i2, i3);
        }
        this.zzj.zzd(bArr, i2, i3);
        this.zzk.zzd(bArr, i2, i3);
    }

    private final void zzi(long j, int i2, int i3, long j2) {
        this.zzd.zzd(j, i2, this.zze);
        if (!this.zze) {
            zzarg zzargVar = this.zzg;
            zzargVar.zze(i3);
            zzarg zzargVar2 = this.zzh;
            zzargVar2.zze(i3);
            zzarg zzargVar3 = this.zzi;
            zzargVar3.zze(i3);
            if (zzargVar.zzb() && zzargVar2.zzb() && zzargVar3.zzb()) {
                String str = this.zzb;
                int i4 = zzargVar.zzb;
                byte[] bArr = new byte[zzargVar2.zzb + i4 + zzargVar3.zzb];
                System.arraycopy(zzargVar.zza, 0, bArr, 0, i4);
                System.arraycopy(zzargVar2.zza, 0, bArr, zzargVar.zzb, zzargVar2.zzb);
                System.arraycopy(zzargVar3.zza, 0, bArr, zzargVar.zzb + zzargVar2.zzb, zzargVar3.zzb);
                String strZzc = null;
                zzgp zzgpVarZzg = zzgv.zzg(zzargVar2.zza, 3, zzargVar2.zzb, null);
                zzgk zzgkVar = zzgpVarZzg.zzb;
                if (zzgkVar != null) {
                    int i5 = zzgkVar.zzf;
                    int[] iArr = zzgkVar.zze;
                    int i6 = zzgkVar.zzd;
                    strZzc = zzdr.zzc(zzgkVar.zza, zzgkVar.zzb, zzgkVar.zzc, i6, iArr, i5);
                }
                zzt zztVar = new zzt();
                zztVar.zza(str);
                zztVar.zzn("video/mp2t");
                zztVar.zzo("video/hevc");
                zztVar.zzk(strZzc);
                zztVar.zzv(zzgpVarZzg.zze);
                zztVar.zzw(zzgpVarZzg.zzf);
                zztVar.zzx(zzgpVarZzg.zzg);
                zztVar.zzy(zzgpVarZzg.zzh);
                zzh zzhVar = new zzh();
                zzhVar.zza(zzgpVarZzg.zzk);
                zzhVar.zzb(zzgpVarZzg.zzl);
                zzhVar.zzc(zzgpVarZzg.zzm);
                zzhVar.zze(zzgpVarZzg.zzc + 8);
                zzhVar.zzf(zzgpVarZzg.zzd + 8);
                zztVar.zzF(zzhVar.zzg());
                zztVar.zzC(zzgpVarZzg.zzi);
                zztVar.zzq(zzgpVarZzg.zzj);
                zztVar.zzG(zzgpVarZzg.zza + 1);
                zztVar.zzr(Collections.singletonList(bArr));
                zzv zzvVarZzQ = zztVar.zzQ();
                this.zzc.zzD(zzvVarZzQ);
                int i7 = zzvVarZzQ.zzr;
                zzgvz.zzh(i7 != -1);
                this.zza.zzb(i7);
                this.zze = true;
            }
        }
        zzarg zzargVar4 = this.zzj;
        if (zzargVar4.zze(i3)) {
            int iZza = zzgv.zza(zzargVar4.zza, zzargVar4.zzb);
            zzey zzeyVar = this.zzn;
            zzeyVar.zzb(zzargVar4.zza, iZza);
            zzeyVar.zzk(5);
            this.zza.zzc(j2, zzeyVar);
        }
        zzarg zzargVar5 = this.zzk;
        if (zzargVar5.zze(i3)) {
            int iZza2 = zzgv.zza(zzargVar5.zza, zzargVar5.zzb);
            zzey zzeyVar2 = this.zzn;
            zzeyVar2.zzb(zzargVar5.zza, iZza2);
            zzeyVar2.zzk(5);
            this.zza.zzc(j2, zzeyVar2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zza() {
        this.zzl = 0L;
        this.zzm = C.TIME_UNSET;
        zzgv.zzj(this.zzf);
        this.zzg.zza();
        this.zzh.zza();
        this.zzi.zza();
        this.zzj.zza();
        this.zzk.zza();
        this.zza.zze();
        zzaqx zzaqxVar = this.zzd;
        if (zzaqxVar != null) {
            zzaqxVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzb(zzagr zzagrVar, zzasd zzasdVar) {
        zzasdVar.zza();
        this.zzb = zzasdVar.zzc();
        zzaia zzaiaVarZzt = zzagrVar.zzt(zzasdVar.zzb(), 2);
        this.zzc = zzaiaVarZzt;
        this.zzd = new zzaqx(zzaiaVarZzt);
        this.zza.zza(zzagrVar, zzasdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzc(long j, int i2) {
        this.zzm = j;
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzd(zzey zzeyVar) {
        this.zzc.getClass();
        String str = zzfq.zza;
        while (zzeyVar.zzd() > 0) {
            int iZzg = zzeyVar.zzg();
            int iZze = zzeyVar.zze();
            byte[] bArrZzi = zzeyVar.zzi();
            this.zzl += (long) zzeyVar.zzd();
            this.zzc.zzc(zzeyVar, zzeyVar.zzd());
            while (iZzg < iZze) {
                int iZzi = zzgv.zzi(bArrZzi, iZzg, iZze, this.zzf);
                if (iZzi == iZze) {
                    zzh(bArrZzi, iZzg, iZze);
                    return;
                }
                int i2 = bArrZzi[iZzi + 3] & 126;
                int i3 = 3;
                if (iZzi > 0) {
                    int i4 = iZzi - 1;
                    if (bArrZzi[i4] == 0) {
                        i3 = 4;
                        iZzi = i4;
                    }
                }
                int i5 = iZzi - iZzg;
                if (i5 > 0) {
                    zzh(bArrZzi, iZzg, iZzi);
                }
                int i6 = iZze - iZzi;
                long j = this.zzl - ((long) i6);
                zzi(j, i6, i5 < 0 ? -i5 : 0, this.zzm);
                zzg(j, i6, i2 >> 1, this.zzm);
                iZzg = iZzi + i3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqp
    public final void zzm() {
        this.zzc.getClass();
        String str = zzfq.zza;
        this.zza.zzd();
        zzi(this.zzl, 0, 0, this.zzm);
        zzg(this.zzl, 0, 48, this.zzm);
    }
}
