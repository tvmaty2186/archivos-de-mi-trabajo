package com.google.android.gms.internal.ads;

import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaif implements zzago {
    private static final int[] zza = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] zzb = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private final byte[] zze;
    private final zzaia zzf;
    private boolean zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private zzagr zzn;
    private zzaia zzo;
    private zzaia zzp;
    private zzahr zzq;
    private long zzr;
    private boolean zzs;

    static {
        String str = zzfq.zza;
        Charset charset = StandardCharsets.UTF_8;
        zzc = "#!AMR\n".getBytes(charset);
        zzd = "#!AMR-WB\n".getBytes(charset);
    }

    public zzaif(int i2) {
        this.zze = new byte[1];
        this.zzk = -1;
        zzagl zzaglVar = new zzagl();
        this.zzf = zzaglVar;
        this.zzp = zzaglVar;
    }

    private final boolean zzh(zzagp zzagpVar) throws IOException {
        byte[] bArr = zzc;
        if (zzi(zzagpVar, bArr)) {
            this.zzg = false;
            zzagpVar.zzf(bArr.length);
            return true;
        }
        byte[] bArr2 = zzd;
        if (!zzi(zzagpVar, bArr2)) {
            return false;
        }
        this.zzg = true;
        zzagpVar.zzf(bArr2.length);
        return true;
    }

    private static boolean zzi(zzagp zzagpVar, byte[] bArr) throws IOException {
        zzagpVar.zzl();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        zzagpVar.zzi(bArr2, 0, length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    private final int zzj(zzagp zzagpVar) throws IOException {
        int i2 = this.zzj;
        if (i2 == 0) {
            try {
                zzagpVar.zzl();
                byte[] bArr = this.zze;
                zzagpVar.zzi(bArr, 0, 1);
                byte b = bArr[0];
                if ((b & 131) > 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf((int) b).length() + 38);
                    sb.append("Invalid padding bits for frame header ");
                    sb.append((int) b);
                    throw zzat.zzb(sb.toString(), null);
                }
                boolean z = this.zzg;
                int i3 = (b >> 3) & 15;
                if (!z) {
                    if (!z) {
                        if (i3 >= 12 && i3 <= 14) {
                        }
                    }
                    String str = true != z ? "NB" : "WB";
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 26);
                    sb2.append("Illegal AMR ");
                    sb2.append(str);
                    sb2.append(" frame type ");
                    sb2.append(i3);
                    throw zzat.zzb(sb2.toString(), null);
                }
                if (i3 >= 10 && i3 <= 13) {
                    if (!z) {
                        if (i3 >= 12) {
                        }
                    }
                    if (true != z) {
                    }
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i3).length() + 26);
                    sb3.append("Illegal AMR ");
                    sb3.append(str);
                    sb3.append(" frame type ");
                    sb3.append(i3);
                    throw zzat.zzb(sb3.toString(), null);
                }
                i2 = z ? zzb[i3] : zza[i3];
                this.zzi = i2;
                this.zzj = i2;
                int i4 = this.zzk;
                if (i4 == -1) {
                    this.zzk = i2;
                    i4 = i2;
                }
                if (i4 == i2) {
                    this.zzl++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iZza = this.zzp.zza(zzagpVar, i2, true);
        if (iZza == -1) {
            return -1;
        }
        int i5 = this.zzj - iZza;
        this.zzj = i5;
        if (i5 > 0) {
            return 0;
        }
        this.zzp.zze(this.zzh, 1, this.zzi, 0, null);
        this.zzh += Const.REPORT_TIME_INTERVAL;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        return zzh(zzagpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzn = zzagrVar;
        zzaia zzaiaVarZzt = zzagrVar.zzt(0, 1);
        this.zzo = zzaiaVarZzt;
        this.zzp = zzaiaVarZzt;
        zzagrVar.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        this.zzo.getClass();
        String str = zzfq.zza;
        if (zzagpVar.zzn() == 0 && !zzh(zzagpVar)) {
            throw zzat.zzb("Could not find AMR header.", null);
        }
        if (!this.zzs) {
            this.zzs = true;
            boolean z = this.zzg;
            String str2 = MimeTypes.AUDIO_AMR_WB;
            String str3 = true != z ? "audio/amr" : MimeTypes.AUDIO_AMR_WB;
            if (true != z) {
                str2 = MimeTypes.AUDIO_AMR_NB;
            }
            int i2 = true != z ? 8000 : 16000;
            int i3 = z ? zzb[8] : zza[7];
            zzaia zzaiaVar = this.zzo;
            zzt zztVar = new zzt();
            zztVar.zzn(str3);
            zztVar.zzo(str2);
            zztVar.zzp(i3);
            zztVar.zzH(1);
            zztVar.zzJ(i2);
            zzaiaVar.zzD(zztVar.zzQ());
        }
        int iZzj = zzj(zzagpVar);
        if (this.zzq == null) {
            zzahq zzahqVar = new zzahq(C.TIME_UNSET, 0L);
            this.zzq = zzahqVar;
            this.zzn.zzx(zzahqVar);
        }
        return iZzj == -1 ? -1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzh = 0L;
        this.zzi = 0;
        this.zzj = 0;
        this.zzr = j2;
        this.zzm = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public zzaif() {
        throw null;
    }
}
