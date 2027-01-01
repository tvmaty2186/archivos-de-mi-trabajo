package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzamk {
    public final zzaia zza;
    public zzanh zzd;
    public zzame zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;

    @Nullable
    private zzv zzl;
    private zzv zzm;
    private boolean zzn;
    public final zzang zzb = new zzang();
    public final zzey zzc = new zzey();
    private final zzey zzj = new zzey(1);
    private final zzey zzk = new zzey();

    public zzamk(zzaia zzaiaVar, zzanh zzanhVar, zzame zzameVar, zzv zzvVar) {
        this.zza = zzaiaVar;
        this.zzd = zzanhVar;
        this.zze = zzameVar;
        this.zzm = zzvVar;
        if (zzagn.zza(zzvVar.zzp)) {
            this.zzl = zzvVar;
        }
        zza(zzanhVar, zzameVar);
    }

    public final void zza(zzanh zzanhVar, zzame zzameVar) {
        this.zzd = zzanhVar;
        this.zze = zzameVar;
        if (this.zzl == null) {
            this.zza.zzD(this.zzm);
        }
        zzc();
    }

    public final void zzb(zzq zzqVar) {
        zzane zzaneVar = this.zzd.zza;
        zzame zzameVar = this.zzb.zza;
        String str = zzfq.zza;
        zzanf zzanfVarZza = zzaneVar.zza(zzameVar.zza);
        zzq zzqVarZzb = zzqVar.zzb(zzanfVarZza != null ? zzanfVarZza.zzb : null);
        zzt zztVarZza = this.zzm.zza();
        zztVarZza.zzs(zzqVarZzb);
        zzv zzvVarZzQ = zztVarZza.zzQ();
        if (this.zzl != null) {
            this.zzl = zzvVarZzQ;
        } else {
            this.zza.zzD(zzvVarZzQ);
        }
    }

    public final void zzc() {
        zzang zzangVar = this.zzb;
        zzangVar.zzd = 0;
        zzangVar.zzp = 0L;
        zzangVar.zzq = false;
        zzangVar.zzk = false;
        zzangVar.zzo = false;
        zzangVar.zzm = null;
        this.zzf = 0;
        this.zzh = 0;
        this.zzg = 0;
        this.zzi = 0;
        this.zzn = false;
    }

    public final long zzd() {
        if (!this.zzn) {
            return this.zzd.zzf[this.zzf];
        }
        zzang zzangVar = this.zzb;
        return zzangVar.zzi[this.zzf];
    }

    public final long zze() {
        return !this.zzn ? this.zzd.zzc[this.zzf] : this.zzb.zzf[this.zzh];
    }

    public final int zzf() {
        return !this.zzn ? this.zzd.zzd[this.zzf] : this.zzb.zzh[this.zzf];
    }

    public final int zzg() {
        int i2;
        if (this.zzn) {
            i2 = this.zzb.zzj[this.zzf] ? 1 : 0;
        } else {
            i2 = this.zzd.zzg[this.zzf];
        }
        return zzj() != null ? 1073741824 | i2 : i2;
    }

    public final boolean zzh() {
        this.zzf++;
        if (!this.zzn) {
            return false;
        }
        int i2 = this.zzg + 1;
        this.zzg = i2;
        int[] iArr = this.zzb.zzg;
        int i3 = this.zzh;
        if (i2 != iArr[i3]) {
            return true;
        }
        this.zzh = i3 + 1;
        this.zzg = 0;
        return false;
    }

    public final int zzi(int i2, int i3) {
        zzey zzeyVar;
        zzanf zzanfVarZzj = zzj();
        if (zzanfVarZzj == null) {
            return 0;
        }
        int i4 = zzanfVarZzj.zzd;
        if (i4 != 0) {
            zzeyVar = this.zzb.zzn;
        } else {
            byte[] bArr = zzanfVarZzj.zze;
            String str = zzfq.zza;
            zzey zzeyVar2 = this.zzk;
            int length = bArr.length;
            zzeyVar2.zzb(bArr, length);
            zzeyVar = zzeyVar2;
            i4 = length;
        }
        zzang zzangVar = this.zzb;
        boolean zZzb = zzangVar.zzb(this.zzf);
        boolean z = zZzb || i3 != 0;
        zzey zzeyVar3 = this.zzj;
        zzeyVar3.zzi()[0] = (byte) ((true != z ? 0 : 128) | i4);
        zzeyVar3.zzh(0);
        zzaia zzaiaVar = this.zza;
        zzaiaVar.zzd(zzeyVar3, 1, 1);
        zzaiaVar.zzd(zzeyVar, i4, 1);
        if (!z) {
            return i4 + 1;
        }
        if (!zZzb) {
            zzey zzeyVar4 = this.zzc;
            zzeyVar4.zza(8);
            byte[] bArrZzi = zzeyVar4.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 1;
            bArrZzi[2] = 0;
            bArrZzi[3] = (byte) i3;
            bArrZzi[4] = (byte) ((i2 >> 24) & 255);
            bArrZzi[5] = (byte) ((i2 >> 16) & 255);
            bArrZzi[6] = (byte) ((i2 >> 8) & 255);
            bArrZzi[7] = (byte) (i2 & 255);
            zzaiaVar.zzd(zzeyVar4, 8, 1);
            return i4 + 9;
        }
        int i5 = i4 + 1;
        zzey zzeyVar5 = zzangVar.zzn;
        int iZzt = zzeyVar5.zzt();
        zzeyVar5.zzk(-2);
        int i6 = (iZzt * 6) + 2;
        if (i3 != 0) {
            zzey zzeyVar6 = this.zzc;
            zzeyVar6.zza(i6);
            byte[] bArrZzi2 = zzeyVar6.zzi();
            zzeyVar5.zzm(bArrZzi2, 0, i6);
            int i7 = (((bArrZzi2[2] & 255) << 8) | (bArrZzi2[3] & 255)) + i3;
            bArrZzi2[2] = (byte) ((i7 >> 8) & 255);
            bArrZzi2[3] = (byte) (i7 & 255);
            zzeyVar5 = zzeyVar6;
        }
        zzaiaVar.zzd(zzeyVar5, i6, 1);
        return i5 + i6;
    }

    @Nullable
    public final zzanf zzj() {
        if (!this.zzn) {
            return null;
        }
        zzang zzangVar = this.zzb;
        zzame zzameVar = zzangVar.zza;
        String str = zzfq.zza;
        int i2 = zzameVar.zza;
        zzanf zzanfVarZza = zzangVar.zzm;
        if (zzanfVarZza == null) {
            zzanfVarZza = this.zzd.zza.zza(i2);
        }
        if (zzanfVarZza == null || !zzanfVarZza.zza) {
            return null;
        }
        return zzanfVarZza;
    }

    public final /* synthetic */ zzv zzk() {
        return this.zzl;
    }

    public final /* synthetic */ void zzl(zzv zzvVar) {
        this.zzl = null;
    }

    public final /* synthetic */ zzv zzm() {
        return this.zzm;
    }

    public final /* synthetic */ void zzn(zzv zzvVar) {
        this.zzm = zzvVar;
    }

    public final /* synthetic */ boolean zzo() {
        return this.zzn;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzn = true;
    }
}
