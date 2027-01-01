package com.google.android.gms.internal.pal;

import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzacc {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb = zze;
    zzacd zzc;

    public /* synthetic */ zzacc(zzacb zzacbVar) {
    }

    public static int zzs(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public static long zzt(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static zzacc zzu(byte[] bArr, int i2, int i3, boolean z) {
        zzaca zzacaVar = new zzaca(bArr, 0, i3, z, null);
        try {
            zzacaVar.zzc(i3);
            return zzacaVar;
        } catch (zzadi e) {
            zg0.t(e);
            return null;
        }
    }

    public abstract int zzb();

    public abstract int zzc(int i2) throws zzadi;

    public abstract int zzf() throws IOException;

    public abstract zzaby zzj() throws IOException;

    public abstract String zzk() throws IOException;

    public abstract String zzl() throws IOException;

    public abstract void zzm(int i2) throws zzadi;

    public abstract void zzn(int i2);

    public abstract boolean zzp() throws IOException;

    public abstract boolean zzq() throws IOException;

    public abstract boolean zzr(int i2) throws IOException;
}
