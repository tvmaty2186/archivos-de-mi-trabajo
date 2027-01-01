package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaiw implements zzago {
    private final byte[] zza;
    private final zzey zzb;
    private final zzagv zzc;
    private zzagr zzd;
    private zzaia zze;
    private int zzf;

    @Nullable
    private zzap zzg;
    private zzahb zzh;
    private int zzi;
    private int zzj;
    private zzaiu zzk;
    private int zzl;
    private long zzm;

    public zzaiw(int i2) {
        this.zza = new byte[42];
        this.zzb = new zzey(new byte[32768], 0);
        this.zzc = new zzagv();
        this.zzf = 0;
    }

    private final long zzh(zzey zzeyVar, boolean z) {
        boolean zZza;
        this.zzh.getClass();
        int iZzg = zzeyVar.zzg();
        while (iZzg <= zzeyVar.zze() - 16) {
            zzeyVar.zzh(iZzg);
            zzahb zzahbVar = this.zzh;
            int i2 = this.zzj;
            zzagv zzagvVar = this.zzc;
            if (zzagw.zza(zzeyVar, zzahbVar, i2, zzagvVar)) {
                zzeyVar.zzh(iZzg);
                return zzagvVar.zza;
            }
            iZzg++;
        }
        if (!z) {
            zzeyVar.zzh(iZzg);
            return -1L;
        }
        while (iZzg <= zzeyVar.zze() - this.zzi) {
            zzeyVar.zzh(iZzg);
            try {
                zZza = zzagw.zza(zzeyVar, this.zzh, this.zzj, this.zzc);
            } catch (IndexOutOfBoundsException unused) {
                zZza = false;
            }
            if (zzeyVar.zzg() <= zzeyVar.zze() && zZza) {
                zzeyVar.zzh(iZzg);
                return this.zzc.zza;
            }
            iZzg++;
        }
        zzeyVar.zzh(zzeyVar.zze());
        return -1L;
    }

    private final void zzi() {
        long j = this.zzm * 1000000;
        zzahb zzahbVar = this.zzh;
        String str = zzfq.zza;
        this.zze.zze(j / ((long) zzahbVar.zze), 1, this.zzl, 0, null);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzagy.zza(zzagpVar, false, false);
        zzey zzeyVar = new zzey(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        return zzeyVar.zzz() == 1716281667;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzd = zzagrVar;
        this.zze = zzagrVar.zzt(0, 1);
        zzagrVar.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        boolean zZzb;
        zzahb zzahbVar;
        zzahr zzahqVar;
        boolean z;
        int i2 = this.zzf;
        if (i2 == 0) {
            zzagpVar.zzl();
            long jZzm = zzagpVar.zzm();
            zzap zzapVarZza = zzagy.zza(zzagpVar, true, false);
            zzagpVar.zzf((int) (zzagpVar.zzm() - jZzm));
            this.zzg = zzapVarZza;
            this.zzf = 1;
            return 0;
        }
        if (i2 == 1) {
            zzagpVar.zzi(this.zza, 0, 42);
            zzagpVar.zzl();
            this.zzf = 2;
            return 0;
        }
        if (i2 == 2) {
            zzey zzeyVar = new zzey(4);
            zzagpVar.zzc(zzeyVar.zzi(), 0, 4);
            if (zzeyVar.zzz() != 1716281667) {
                throw zzat.zzb("Failed to read FLAC stream marker.", null);
            }
            this.zzf = 3;
            return 0;
        }
        if (i2 == 3) {
            zzagx zzagxVar = new zzagx(this.zzh);
            do {
                zZzb = zzagy.zzb(zzagpVar, zzagxVar, false);
                zzahbVar = zzagxVar.zza;
                String str = zzfq.zza;
                this.zzh = zzahbVar;
            } while (!zZzb);
            zzahbVar.getClass();
            this.zzi = Math.max(zzahbVar.zzc, 6);
            zzv zzvVarZzc = this.zzh.zzc(this.zza, this.zzg);
            zzaia zzaiaVar = this.zze;
            zzt zztVarZza = zzvVarZzc.zza();
            zztVarZza.zzn(MimeTypes.AUDIO_FLAC);
            zzaiaVar.zzD(zztVarZza.zzQ());
            this.zze.zzU(this.zzh.zza());
            this.zzf = 4;
            return 0;
        }
        if (i2 == 4) {
            zzagpVar.zzl();
            zzey zzeyVar2 = new zzey(2);
            zzagpVar.zzi(zzeyVar2.zzi(), 0, 2);
            int iZzt = zzeyVar2.zzt();
            if ((iZzt >> 2) != 16382) {
                zzagpVar.zzl();
                throw zzat.zzb("First frame does not start with sync code.", null);
            }
            zzagpVar.zzl();
            this.zzj = iZzt;
            zzagr zzagrVar = this.zzd;
            String str2 = zzfq.zza;
            long jZzn = zzagpVar.zzn();
            long jZzo = zzagpVar.zzo();
            zzahb zzahbVar2 = this.zzh;
            zzahbVar2.getClass();
            zzaha zzahaVar = zzahbVar2.zzk;
            if (zzahaVar != null && zzahaVar.zza.length > 0) {
                zzahqVar = new zzagz(zzahbVar2, jZzn);
            } else if (jZzo == -1 || zzahbVar2.zzj <= 0) {
                zzahqVar = new zzahq(zzahbVar2.zza(), 0L);
            } else {
                zzaiu zzaiuVar = new zzaiu(zzahbVar2, this.zzj, jZzn, jZzo);
                this.zzk = zzaiuVar;
                zzahqVar = zzaiuVar.zza();
            }
            zzagrVar.zzx(zzahqVar);
            this.zzf = 5;
            return 0;
        }
        this.zze.getClass();
        zzahb zzahbVar3 = this.zzh;
        zzahbVar3.getClass();
        zzaiu zzaiuVar2 = this.zzk;
        if (zzaiuVar2 != null && zzaiuVar2.zzc()) {
            return zzaiuVar2.zzd(zzagpVar, zzahoVar);
        }
        if (this.zzm == -1) {
            this.zzm = zzagw.zzb(zzagpVar, zzahbVar3);
            return 0;
        }
        zzey zzeyVar3 = this.zzb;
        int iZze = zzeyVar3.zze();
        if (iZze < 32768) {
            int iZza = zzagpVar.zza(zzeyVar3.zzi(), iZze, 32768 - iZze);
            z = iZza == -1;
            if (!z) {
                zzeyVar3.zzf(iZze + iZza);
            } else if (zzeyVar3.zzd() == 0) {
                zzi();
                return -1;
            }
        } else {
            z = false;
        }
        int iZzg = zzeyVar3.zzg();
        int i3 = this.zzl;
        int i4 = this.zzi;
        if (i3 < i4) {
            zzeyVar3.zzk(Math.min(i4 - i3, zzeyVar3.zzd()));
        }
        long jZzh = zzh(zzeyVar3, z);
        int iZzg2 = zzeyVar3.zzg() - iZzg;
        zzeyVar3.zzh(iZzg);
        this.zze.zzc(zzeyVar3, iZzg2);
        this.zzl += iZzg2;
        if (jZzh != -1) {
            zzi();
            this.zzl = 0;
            this.zzm = jZzh;
        }
        int length = zzeyVar3.zzi().length - zzeyVar3.zze();
        if (zzeyVar3.zzd() >= 16 || length >= 16) {
            return 0;
        }
        int iZzd = zzeyVar3.zzd();
        System.arraycopy(zzeyVar3.zzi(), zzeyVar3.zzg(), zzeyVar3.zzi(), 0, iZzd);
        zzeyVar3.zzh(0);
        zzeyVar3.zzf(iZzd);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        if (j == 0) {
            this.zzf = 0;
        } else {
            zzaiu zzaiuVar = this.zzk;
            if (zzaiuVar != null) {
                zzaiuVar.zzb(j2);
            }
        }
        this.zzm = j2 != 0 ? -1L : 0L;
        this.zzl = 0;
        this.zzb.zza(0);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public zzaiw() {
        throw null;
    }
}
