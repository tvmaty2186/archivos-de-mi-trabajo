package com.google.android.gms.internal.play_billing;

import defpackage.j2b;
import defpackage.yz0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfc extends zzem {
    public static final /* synthetic */ int zzb = 0;
    private static final boolean zzc = zzii.zzx();
    Object zza;

    public /* synthetic */ zzfc(zzfb zzfbVar) {
    }

    public static int zzx(zzhb zzhbVar) {
        int iZzn = zzhbVar.zzn();
        return zzy(iZzn) + iZzn;
    }

    public static int zzy(int i2) {
        return yz0.a(i2, 9, 352) >>> 6;
    }

    public static int zzz(long j) {
        return yz0.b(9, 640, j) >>> 6;
    }

    public final void zzA() {
        if (zza() == 0) {
            return;
        }
        j2b.h("Did not write as much data as expected.");
    }

    public abstract int zza();

    public abstract void zzb(byte b) throws IOException;

    public abstract void zzd(int i2, boolean z) throws IOException;

    public abstract void zze(byte[] bArr, int i2, int i3) throws IOException;

    public abstract void zzf(int i2, zzev zzevVar) throws IOException;

    public abstract void zzg(zzev zzevVar) throws IOException;

    public abstract void zzh(int i2, int i3) throws IOException;

    public abstract void zzi(int i2) throws IOException;

    public abstract void zzj(int i2, long j) throws IOException;

    public abstract void zzk(long j) throws IOException;

    public abstract void zzl(int i2, int i3) throws IOException;

    public abstract void zzm(int i2) throws IOException;

    public abstract void zzn(zzhb zzhbVar) throws IOException;

    public abstract void zzo(int i2, zzhb zzhbVar) throws IOException;

    public abstract void zzp(int i2, zzev zzevVar) throws IOException;

    public abstract void zzq(int i2, String str) throws IOException;

    public abstract void zzr(String str) throws IOException;

    public abstract void zzs(int i2, int i3) throws IOException;

    public abstract void zzt(int i2, int i3) throws IOException;

    public abstract void zzu(int i2) throws IOException;

    public abstract void zzv(int i2, long j) throws IOException;

    public abstract void zzw(long j) throws IOException;

    private zzfc() {
        throw null;
    }
}
