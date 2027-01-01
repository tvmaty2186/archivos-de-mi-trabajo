package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Build;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zztp {
    private boolean zzA;
    private long zzB;
    private final zzto zza;
    private final zzdp zzb;
    private final long[] zzc;
    private final AudioTrack zzd;
    private final int zze;
    private final long zzf;
    private final boolean zzg;
    private final zzso zzh;
    private float zzi;
    private long zzj;
    private long zzk;
    private long zzl;

    @Nullable
    private Method zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private long zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public zztp(zzto zztoVar, zzdp zzdpVar, AudioTrack audioTrack, int i2, int i3, int i4) {
        this.zza = zztoVar;
        this.zzb = zzdpVar;
        this.zzd = audioTrack;
        try {
            this.zzm = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzc = new long[10];
        this.zzz = C.TIME_UNSET;
        this.zzy = C.TIME_UNSET;
        this.zzh = new zzso(audioTrack, zztoVar);
        int sampleRate = audioTrack.getSampleRate();
        this.zze = sampleRate;
        boolean zZzE = zzfq.zzE(i2);
        this.zzg = zZzE;
        this.zzf = zZzE ? zzfq.zzu(i4 / i3, sampleRate) : -9223372036854775807L;
        this.zzq = 0L;
        this.zzr = 0L;
        this.zzA = false;
        this.zzB = 0L;
        this.zzu = C.TIME_UNSET;
        this.zzv = C.TIME_UNSET;
        this.zzo = 0L;
        this.zzn = 0L;
        this.zzi = 1.0f;
        this.zzj = C.TIME_UNSET;
    }

    private final void zzg(long j) {
        long j2 = this.zzj;
        if (j2 == C.TIME_UNSET || j < j2) {
            return;
        }
        long jZzz = zzfq.zzz(j - j2, this.zzi);
        zzdp zzdpVar = this.zzb;
        long jZza = zzdpVar.zza() - zzfq.zzs(jZzz);
        this.zzj = C.TIME_UNSET;
        this.zza.zzb(jZza);
    }

    private final long zzh(long j) {
        long jZzy;
        if (this.zzt == 0) {
            jZzy = this.zzu != C.TIME_UNSET ? zzfq.zzu(zzl(), this.zze) : zzj();
        } else {
            jZzy = zzfq.zzy(j + this.zzk, this.zzi);
        }
        long jMax = Math.max(0L, jZzy - this.zzn);
        return this.zzu != C.TIME_UNSET ? Math.min(zzfq.zzu(this.zzx, this.zze), jMax) : jMax;
    }

    private final void zzi() {
        this.zzk = 0L;
        this.zzt = 0;
        this.zzs = 0;
        this.zzl = 0L;
        this.zzy = C.TIME_UNSET;
        this.zzz = C.TIME_UNSET;
    }

    private final long zzj() {
        return zzfq.zzu(zzk(), this.zze);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    private final long zzk() {
        if (this.zzu != C.TIME_UNSET) {
            return Math.min(this.zzx, zzl());
        }
        long jZzb = this.zzb.zzb();
        if (jZzb - this.zzp >= 5) {
            AudioTrack audioTrack = this.zzd;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (Build.VERSION.SDK_INT > 29) {
                    if (this.zzq > playbackHeadPosition) {
                        this.zzr++;
                    }
                    this.zzq = playbackHeadPosition;
                } else if (playbackHeadPosition != 0 || this.zzq <= 0 || playState != 3) {
                    this.zzv = C.TIME_UNSET;
                    if (this.zzq > playbackHeadPosition) {
                        this.zzr++;
                    }
                    this.zzq = playbackHeadPosition;
                } else if (this.zzv == C.TIME_UNSET) {
                    this.zzv = jZzb;
                }
            }
            this.zzp = jZzb;
        }
        return this.zzq + this.zzB + (this.zzr << 32);
    }

    private final long zzl() {
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.zzw;
        }
        return this.zzw + zzfq.zzv(zzfq.zzy(zzfq.zzt(this.zzb.zzb()) - this.zzu, this.zzi), this.zze);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002d  */
    public final long zza(long j) {
        long j2;
        Method method;
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        long j3 = 1000;
        if (audioTrack.getPlayState() == 3) {
            long jZzc = this.zzb.zzc() / 1000;
            if (jZzc - this.zzl >= 30000) {
                long jZzj = zzj();
                if (jZzj != 0) {
                    long[] jArr = this.zzc;
                    jArr[this.zzs] = zzfq.zzz(jZzj, this.zzi) - jZzc;
                    this.zzs = (this.zzs + 1) % 10;
                    int i2 = this.zzt;
                    if (i2 < 10) {
                        this.zzt = i2 + 1;
                    }
                    this.zzl = jZzc;
                    this.zzk = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.zzt;
                        if (i3 >= i4) {
                            break;
                        }
                        this.zzk = (jArr[i3] / ((long) i4)) + this.zzk;
                        i3++;
                        j3 = j3;
                    }
                } else {
                    j2 = 1000;
                }
            }
            j2 = j3;
            long j4 = this.zzn;
            if (this.zzg && (method = this.zzm) != null && jZzc - this.zzo >= 500000) {
                try {
                    Integer num = (Integer) method.invoke(audioTrack, null);
                    String str = zzfq.zza;
                    long jIntValue = (((long) num.intValue()) * j2) - this.zzf;
                    this.zzn = jIntValue;
                    long jMax = Math.max(jIntValue, 0L);
                    this.zzn = jMax;
                    if (jMax > 10000000) {
                        this.zza.zza(jMax);
                        this.zzn = 0L;
                    }
                } catch (Exception unused) {
                    this.zzm = null;
                }
                this.zzo = jZzc;
            }
            this.zzh.zza(jZzc, this.zzi, zzh(jZzc), j4 != this.zzn);
        } else {
            j2 = 1000;
        }
        long jZzc2 = this.zzb.zzc() / j2;
        zzso zzsoVar = this.zzh;
        boolean zZzb = zzsoVar.zzb();
        long jZze = zZzb ? zzsoVar.zze(jZzc2, this.zzi) : zzh(jZzc2);
        long jZzu = zzfq.zzu(j, this.zze);
        if (jZze >= jZzu) {
            zzi();
            zzsoVar.zzd();
            return jZzu;
        }
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (zZzb || !zzsoVar.zzc()) {
                zzg(jZze);
            }
            long j5 = this.zzz;
            if (j5 != C.TIME_UNSET) {
                long j6 = jZze - this.zzy;
                long jZzy = zzfq.zzy(jZzc2 - j5, this.zzi);
                long j7 = this.zzy + jZzy;
                long jAbs = Math.abs(j7 - jZze);
                if (j6 != 0 && jAbs < 1000000) {
                    long j8 = (jZzy * 10) / 100;
                    jZze = Math.max(j7 - j8, Math.min(jZze, j7 + j8));
                }
            }
            this.zzz = jZzc2;
            this.zzy = jZze;
        } else if (playState == 1) {
            zzg(jZze);
            return jZze;
        }
        return jZze;
    }

    public final void zzb() {
        if (this.zzu != C.TIME_UNSET) {
            this.zzu = zzfq.zzt(this.zzb.zzb());
        }
        this.zzj = zzj();
        this.zzh.zzd();
    }

    public final boolean zzc() {
        AudioTrack audioTrack = this.zzd;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public final boolean zzd(long j) {
        return this.zzv != C.TIME_UNSET && j > 0 && this.zzb.zzb() - this.zzv >= 200;
    }

    public final void zze(long j) {
        this.zzw = zzk();
        this.zzu = zzfq.zzt(this.zzb.zzb());
        this.zzx = j;
    }

    public final void zzf() {
        zzi();
        if (this.zzu == C.TIME_UNSET) {
            this.zzh.zzd();
        }
        this.zzw = zzk();
    }
}
