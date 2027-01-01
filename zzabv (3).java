package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzabv {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb = zze;
    Object zzc;

    private zzabv() {
    }

    public static zzabv zzC(byte[] bArr, int i2, int i3, boolean z) {
        zzabu zzabuVar = new zzabu(bArr, i2, i3, z, null);
        try {
            zzabuVar.zzy(i3);
            return zzabuVar;
        } catch (zzadd e) {
            zg0.t(e);
            return null;
        }
    }

    public static int zzD(int i2) {
        return (i2 >>> 1) ^ (-(i2 & 1));
    }

    public static long zzE(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public abstract boolean zzA() throws IOException;

    public abstract int zzB();

    public abstract int zza() throws IOException;

    public abstract void zzb(int i2) throws zzadd;

    public abstract double zzc() throws IOException;

    public abstract float zzd() throws IOException;

    public abstract long zze() throws IOException;

    public abstract long zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract long zzh() throws IOException;

    public abstract int zzi() throws IOException;

    public abstract boolean zzj() throws IOException;

    public abstract String zzk() throws IOException;

    public abstract String zzl() throws IOException;

    public abstract zzabt zzm() throws IOException;

    public abstract int zzn() throws IOException;

    public abstract int zzo() throws IOException;

    public abstract int zzp() throws IOException;

    public abstract long zzq() throws IOException;

    public abstract int zzr() throws IOException;

    public abstract long zzs() throws IOException;

    public abstract int zzy(int i2) throws zzadd;

    public abstract void zzz(int i2);

    public /* synthetic */ zzabv(byte[] bArr) {
    }
}
