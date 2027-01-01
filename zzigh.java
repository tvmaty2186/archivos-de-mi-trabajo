package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.yz0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzigh extends zzifo {
    Object zza;

    public /* synthetic */ zzigh(byte[] bArr) {
    }

    public static int zzE(int i2) {
        if (i2 > 4096) {
            return 4096;
        }
        return i2;
    }

    public static int zzF(zziii zziiiVar) {
        int iZzbr = zziiiVar.zzbr();
        return (yz0.a(iZzbr, 9, 352) >>> 6) + iZzbr;
    }

    public final void zzG() {
        if (zzy() > 0) {
            j2b.h("Did not write as much data as expected.");
        } else {
            if (zzy() >= 0) {
                return;
            }
            j2b.h("Wrote more data than expected.");
        }
    }

    public abstract void zzb(int i2, int i3) throws IOException;

    public abstract void zzc(int i2, int i3) throws IOException;

    public abstract void zzd(int i2, int i3) throws IOException;

    public abstract void zze(int i2, int i3) throws IOException;

    public abstract void zzf(int i2, long j) throws IOException;

    public abstract void zzg(int i2, long j) throws IOException;

    public abstract void zzh(int i2, boolean z) throws IOException;

    public abstract void zzi(int i2, String str) throws IOException;

    public abstract void zzj(int i2, zzifx zzifxVar) throws IOException;

    public abstract void zzk(zzifx zzifxVar) throws IOException;

    public abstract void zzl(byte[] bArr, int i2, int i3) throws IOException;

    public abstract void zzm(int i2, zziii zziiiVar) throws IOException;

    public abstract void zzn(int i2, zzifx zzifxVar) throws IOException;

    public abstract void zzo(zziii zziiiVar) throws IOException;

    public abstract void zzp(byte b) throws IOException;

    public abstract void zzq(int i2) throws IOException;

    public abstract void zzr(int i2) throws IOException;

    public abstract void zzs(int i2) throws IOException;

    public abstract void zzt(long j) throws IOException;

    public abstract void zzu(long j) throws IOException;

    public abstract void zzw(String str) throws IOException;

    public abstract void zzx() throws IOException;

    public abstract int zzy();

    private zzigh() {
        throw null;
    }
}
