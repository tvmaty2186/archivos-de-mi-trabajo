package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.ij6;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzasm implements zzago {
    private zzagr zza;
    private zzaia zzb;
    private zzasj zze;
    private int zzc = 0;
    private long zzd = -1;
    private int zzf = -1;
    private long zzg = -1;

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        return zzasp.zza(zzagpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zza = zzagrVar;
        this.zzb = zzagrVar.zzt(0, 1);
        zzagrVar.zzw();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        int iZzC;
        int i2;
        this.zzb.getClass();
        String str = zzfq.zza;
        int i3 = this.zzc;
        if (i3 == 0) {
            zzgvz.zzh(zzagpVar.zzn() == 0);
            int i4 = this.zzf;
            if (i4 != -1) {
                zzagpVar.zzf(i4);
                this.zzc = 4;
                return 0;
            }
            if (!zzasp.zza(zzagpVar)) {
                throw zzat.zzb("Unsupported or unrecognized wav file type.", null);
            }
            zzagpVar.zzf((int) (zzagpVar.zzm() - zzagpVar.zzn()));
            this.zzc = 1;
            return 0;
        }
        long jZzE = -1;
        if (i3 == 1) {
            zzey zzeyVar = new zzey(8);
            zzaso zzasoVarZza = zzaso.zza(zzagpVar, zzeyVar);
            if (zzasoVarZza.zza != 1685272116) {
                zzagpVar.zzl();
            } else {
                zzagpVar.zzk(8);
                zzeyVar.zzh(0);
                zzagpVar.zzi(zzeyVar.zzi(), 0, 8);
                jZzE = zzeyVar.zzE();
                zzagpVar.zzf(((int) zzasoVarZza.zzb) + 8);
            }
            this.zzd = jZzE;
            this.zzc = 2;
            return 0;
        }
        if (i3 == 2) {
            zzasn zzasnVarZzb = zzasp.zzb(zzagpVar);
            int i5 = zzasnVarZzb.zza;
            if (i5 == 17) {
                this.zze = new zzasi(this.zza, this.zzb, zzasnVarZzb);
            } else if (i5 == 6) {
                this.zze = new zzask(this.zza, this.zzb, zzasnVarZzb, MimeTypes.AUDIO_ALAW, -1);
            } else if (i5 == 7) {
                this.zze = new zzask(this.zza, this.zzb, zzasnVarZzb, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int i6 = zzasnVarZzb.zze;
                if (i5 == 1) {
                    iZzC = zzfq.zzC(i6, ByteOrder.LITTLE_ENDIAN);
                    i2 = iZzC;
                } else if (i5 == 3) {
                    iZzC = zzfq.zzD(i6, ByteOrder.LITTLE_ENDIAN);
                    i2 = iZzC;
                } else if (i5 != 65534) {
                    i2 = 0;
                } else {
                    iZzC = zzfq.zzC(i6, ByteOrder.LITTLE_ENDIAN);
                    i2 = iZzC;
                }
                if (i2 == 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 29);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i5);
                    throw zzat.zzc(sb.toString());
                }
                this.zze = new zzask(this.zza, this.zzb, zzasnVarZzb, MimeTypes.AUDIO_RAW, i2);
            }
            this.zzc = 3;
            return 0;
        }
        if (i3 != 3) {
            zzgvz.zzh(this.zzg != -1);
            long jZzn = this.zzg - zzagpVar.zzn();
            zzasj zzasjVar = this.zze;
            zzasjVar.getClass();
            return zzasjVar.zzc(zzagpVar, jZzn) ? -1 : 0;
        }
        Pair pairZzc = zzasp.zzc(zzagpVar);
        this.zzf = ((Long) pairZzc.first).intValue();
        long jLongValue = ((Long) pairZzc.second).longValue();
        long j = this.zzd;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        long j2 = ((long) this.zzf) + jLongValue;
        this.zzg = j2;
        long jZzo = zzagpVar.zzo();
        if (jZzo != -1 && j2 > jZzo) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j2).length() + 29 + String.valueOf(jZzo).length());
            ij6.y(sb2, j2, "Data exceeds input length: ", ", ");
            sb2.append(jZzo);
            zzeh.zzc("WavExtractor", sb2.toString());
            this.zzg = jZzo;
            j2 = jZzo;
        }
        zzasj zzasjVar2 = this.zze;
        zzasjVar2.getClass();
        zzasjVar2.zzb(this.zzf, j2);
        this.zzc = 4;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzc = j == 0 ? 0 : 4;
        zzasj zzasjVar = this.zze;
        if (zzasjVar != null) {
            zzasjVar.zza(j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
