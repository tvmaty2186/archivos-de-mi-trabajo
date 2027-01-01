package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import defpackage.yz0;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzabz extends zzabm {
    public static final /* synthetic */ int zzb = 0;
    private static final Logger zzc = Logger.getLogger(zzabz.class.getName());
    private static final boolean zzd = zzafe.zza();
    Object zza;

    public /* synthetic */ zzabz(byte[] bArr) {
    }

    public static int zzv(int i2) {
        return yz0.a(i2, 9, 352) >>> 6;
    }

    public static int zzw(long j) {
        return yz0.b(9, 640, j) >>> 6;
    }

    public static int zzx(String str) {
        int length;
        try {
            length = zzafh.zzb(str);
        } catch (zzafg unused) {
            length = str.getBytes(zzadb.zza).length;
        }
        return zzv(length) + length;
    }

    public abstract void zza(int i2, int i3) throws IOException;

    public abstract void zzb(int i2, int i3) throws IOException;

    public abstract void zzc(int i2, int i3) throws IOException;

    public abstract void zzd(int i2, int i3) throws IOException;

    public abstract void zze(int i2, long j) throws IOException;

    public abstract void zzf(int i2, long j) throws IOException;

    public abstract void zzg(int i2, boolean z) throws IOException;

    public abstract void zzh(int i2, String str) throws IOException;

    public abstract void zzi(int i2, zzabt zzabtVar) throws IOException;

    public abstract void zzj(int i2, zzadx zzadxVar) throws IOException;

    public abstract void zzk(int i2, zzabt zzabtVar) throws IOException;

    public abstract void zzl(byte b) throws IOException;

    public abstract void zzm(int i2) throws IOException;

    public abstract void zzn(int i2) throws IOException;

    public abstract void zzo(int i2) throws IOException;

    public abstract void zzp(long j) throws IOException;

    public abstract void zzq(long j) throws IOException;

    public abstract void zzs(byte[] bArr, int i2, int i3) throws IOException;

    public abstract int zzu();

    public final void zzy() {
        if (zzu() == 0) {
            return;
        }
        j2b.h("Did not write as much data as expected.");
    }

    public final void zzz(String str, zzafg zzafgVar) throws IOException {
        zzc.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzafgVar);
        byte[] bytes = str.getBytes(zzadb.zza);
        try {
            int length = bytes.length;
            zzn(length);
            zzs(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzaby(e);
        }
    }

    private zzabz() {
        throw null;
    }
}
