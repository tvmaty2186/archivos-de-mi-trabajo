package com.google.android.gms.internal.measurement;

import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzjk {
    private static volatile int zzd = 100;
    int zza;
    int zzb;
    zzjl zzc;
    private int zze;

    private zzjk() {
        this.zze = zzd;
    }

    public static zzjk zza(byte[] bArr, int i2, int i3, boolean z) {
        zzjj zzjjVar = new zzjj(bArr, i3);
        try {
            zzjjVar.zza(i3);
            return zzjjVar;
        } catch (zzkp e) {
            zg0.t(e);
            return null;
        }
    }

    public static int zze(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public abstract double zza() throws IOException;

    public abstract int zza(int i2) throws zzkp;

    public abstract float zzb() throws IOException;

    public abstract void zzb(int i2) throws zzkp;

    public abstract int zzc();

    public abstract void zzc(int i2);

    public abstract int zzd() throws IOException;

    public abstract boolean zzd(int i2) throws IOException;

    public abstract int zze() throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract long zzk() throws IOException;

    public abstract long zzl() throws IOException;

    public abstract long zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract zziy zzq() throws IOException;

    public abstract String zzr() throws IOException;

    public abstract String zzs() throws IOException;

    public abstract boolean zzt() throws IOException;

    public abstract boolean zzu() throws IOException;

    public final void zzv() throws zzkp {
        if (this.zza + this.zzb >= this.zze) {
            throw zzkp.zzh();
        }
    }

    public static long zza(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }
}
