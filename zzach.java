package com.google.android.gms.internal.pal;

import defpackage.j2b;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzach extends zzabo {
    private static final Logger zzb = Logger.getLogger(zzach.class.getName());
    private static final boolean zzc = zzafs.zzx();
    zzaci zza;

    private zzach() {
    }

    public static int zzA(int i2) {
        if ((i2 & (-128)) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzB(long j) {
        int i2;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (((-2097152) & j) != 0) {
            i2 += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i2 + 1 : i2;
    }

    public static zzach zzC(byte[] bArr) {
        return new zzace(bArr, 0, bArr.length);
    }

    public static int zzt(zzaby zzabyVar) {
        int iZzd = zzabyVar.zzd();
        return zzA(iZzd) + iZzd;
    }

    @Deprecated
    public static int zzu(int i2, zzaef zzaefVar, zzaer zzaerVar) {
        int iZzA = zzA(i2 << 3);
        int i3 = iZzA + iZzA;
        zzabi zzabiVar = (zzabi) zzaefVar;
        int iZzap = zzabiVar.zzap();
        if (iZzap == -1) {
            iZzap = zzaerVar.zza(zzabiVar);
            zzabiVar.zzar(iZzap);
        }
        return i3 + iZzap;
    }

    public static int zzv(int i2) {
        if (i2 >= 0) {
            return zzA(i2);
        }
        return 10;
    }

    public static int zzw(zzadl zzadlVar) {
        int iZza = zzadlVar.zza();
        return zzA(iZza) + iZza;
    }

    public static int zzx(zzaef zzaefVar, zzaer zzaerVar) {
        zzabi zzabiVar = (zzabi) zzaefVar;
        int iZzap = zzabiVar.zzap();
        if (iZzap == -1) {
            iZzap = zzaerVar.zza(zzabiVar);
            zzabiVar.zzar(iZzap);
        }
        return zzA(iZzap) + iZzap;
    }

    public static int zzy(String str) {
        int length;
        try {
            length = zzafx.zzc(str);
        } catch (zzafw unused) {
            length = str.getBytes(zzadg.zzb).length;
        }
        return zzA(length) + length;
    }

    public static int zzz(int i2) {
        return zzA(i2 << 3);
    }

    public final void zzD() {
        if (zza() == 0) {
            return;
        }
        j2b.h("Did not write as much data as expected.");
    }

    public final void zzE(String str, zzafw zzafwVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzafwVar);
        byte[] bytes = str.getBytes(zzadg.zzb);
        try {
            int length = bytes.length;
            zzq(length);
            zzl(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzacf(e);
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b) throws IOException;

    public abstract void zzd(int i2, boolean z) throws IOException;

    public abstract void zze(int i2, zzaby zzabyVar) throws IOException;

    public abstract void zzf(int i2, int i3) throws IOException;

    public abstract void zzg(int i2) throws IOException;

    public abstract void zzh(int i2, long j) throws IOException;

    public abstract void zzi(long j) throws IOException;

    public abstract void zzj(int i2, int i3) throws IOException;

    public abstract void zzk(int i2) throws IOException;

    public abstract void zzl(byte[] bArr, int i2, int i3) throws IOException;

    public abstract void zzm(int i2, String str) throws IOException;

    public abstract void zzo(int i2, int i3) throws IOException;

    public abstract void zzp(int i2, int i3) throws IOException;

    public abstract void zzq(int i2) throws IOException;

    public abstract void zzr(int i2, long j) throws IOException;

    public abstract void zzs(long j) throws IOException;

    public /* synthetic */ zzach(zzacg zzacgVar) {
    }
}
