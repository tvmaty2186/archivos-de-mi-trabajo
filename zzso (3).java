package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.ij6;
import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzso {
    private final zzsn zza;
    private final int zzb;
    private final zzto zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;

    public zzso(AudioTrack audioTrack, zzto zztoVar) {
        this.zza = new zzsn(audioTrack);
        this.zzb = audioTrack.getSampleRate();
        this.zzc = zztoVar;
        zzf(0);
    }

    private final void zzf(int i2) {
        this.zzd = i2;
        long j = 10000;
        if (i2 == 0) {
            this.zzg = 0L;
            this.zzh = -1L;
            this.zzi = C.TIME_UNSET;
            this.zze = System.nanoTime() / 1000;
        } else {
            if (i2 == 1) {
                this.zzf = 10000L;
                return;
            }
            j = (i2 == 2 || i2 == 3) ? 10000000L : 500000L;
        }
        this.zzf = j;
    }

    private final long zzg(long j, float f) {
        zzsn zzsnVar = this.zza;
        return zzh(zzsnVar.zzc(), zzsnVar.zzb(), j, f);
    }

    private final long zzh(long j, long j2, long j3, float f) {
        return zzfq.zzy(j3 - j2, f) + zzfq.zzu(j, this.zzb);
    }

    public final void zza(long j, float f, long j2, boolean z) {
        boolean z2;
        int i2;
        if (z || j - this.zzg >= this.zzf) {
            this.zzg = j;
            zzsn zzsnVar = this.zza;
            boolean zZza = zzsnVar.zza();
            if (zZza) {
                long jZzb = zzsnVar.zzb();
                long jZzg = zzg(j, f);
                i2 = 2;
                if (Math.abs(jZzb - j) > 5000000) {
                    zzto zztoVar = this.zzc;
                    long jZzc = zzsnVar.zzc();
                    long jZzt = ((zzta) zztoVar).zza.zzt();
                    int length = String.valueOf(jZzc).length();
                    int length2 = String.valueOf(jZzb).length();
                    int length3 = String.valueOf(j).length();
                    StringBuilder sb = new StringBuilder(length + 52 + length2 + 2 + length3 + 2 + String.valueOf(j2).length() + 2 + String.valueOf(jZzt).length());
                    ij6.y(sb, jZzc, "Spurious audio timestamp (system clock mismatch): ", ", ");
                    sb.append(jZzb);
                    ij6.y(sb, j, ", ", ", ");
                    sb.append(j2);
                    String strI = k5c.i(jZzt, ", ", sb);
                    int i3 = zzal.zza;
                    zzeh.zzc("AudioTrackAudioOutput", strI);
                    zzf(4);
                    z2 = zZza;
                } else if (Math.abs(jZzg - j2) > 5000000) {
                    zzto zztoVar2 = this.zzc;
                    long jZzc2 = zzsnVar.zzc();
                    long jZzt2 = ((zzta) zztoVar2).zza.zzt();
                    int length4 = String.valueOf(jZzc2).length();
                    int length5 = String.valueOf(jZzb).length();
                    int length6 = String.valueOf(j).length();
                    int length7 = length4 + 54 + length5 + 2 + length6 + 2 + String.valueOf(j2).length() + 2;
                    z2 = zZza;
                    StringBuilder sb2 = new StringBuilder(length7 + String.valueOf(jZzt2).length());
                    ij6.y(sb2, jZzc2, "Spurious audio timestamp (frame position mismatch): ", ", ");
                    sb2.append(jZzb);
                    ij6.y(sb2, j, ", ", ", ");
                    sb2.append(j2);
                    String strI2 = k5c.i(jZzt2, ", ", sb2);
                    int i4 = zzal.zza;
                    zzeh.zzc("AudioTrackAudioOutput", strI2);
                    zzf(4);
                } else {
                    z2 = zZza;
                    if (this.zzd == 4) {
                        zzf(0);
                    }
                }
            } else {
                z2 = zZza;
                i2 = 2;
            }
            int i5 = this.zzd;
            if (i5 == 0) {
                if (!z2) {
                    if (j - this.zze > 500000) {
                        zzf(3);
                        return;
                    }
                    return;
                } else {
                    if (zzsnVar.zzb() >= this.zze) {
                        this.zzh = zzsnVar.zzc();
                        this.zzi = zzsnVar.zzb();
                        zzf(1);
                        return;
                    }
                    return;
                }
            }
            if (i5 != 1) {
                if (i5 == i2) {
                    if (z2) {
                        return;
                    }
                    zzf(0);
                    return;
                } else {
                    if (i5 == 3 && z2) {
                        zzf(0);
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                zzf(0);
                return;
            }
            long jZzc3 = zzsnVar.zzc();
            long j3 = this.zzh;
            if (jZzc3 > j3) {
                if (Math.abs(zzg(j, f) - zzh(j3, this.zzi, j, f)) < 1000) {
                    zzf(2);
                    return;
                }
            }
            if (j - this.zze > 2000000) {
                zzf(3);
            } else {
                this.zzh = zzsnVar.zzc();
                this.zzi = zzsnVar.zzb();
            }
        }
    }

    public final boolean zzb() {
        return this.zzd == 2;
    }

    public final boolean zzc() {
        int i2 = this.zzd;
        return i2 == 0 || i2 == 1;
    }

    public final void zzd() {
        zzf(0);
    }

    public final long zze(long j, float f) {
        return zzg(j, f);
    }
}
