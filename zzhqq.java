package com.google.android.gms.internal.ads;

import android.os.Build;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhqq {
    public static final /* synthetic */ int zza = 0;

    static {
        Charset.forName(C.UTF8_NAME);
    }

    public static boolean zza() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    public static Integer zzb() {
        if (zza()) {
            return Integer.valueOf(Build.VERSION.SDK_INT);
        }
        return null;
    }

    public static boolean zzc(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            if (bArr2[i2] != bArr[i2]) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzd(zzhgo zzhgoVar) {
        for (int i2 = 0; i2 < zzhgoVar.zzd(); i2++) {
            zzhgl zzhglVarZze = ((zzhgn) zzhgoVar).zze(i2);
            if (zzhglVarZze.zzd() && zzhglVarZze.zzb().equals(zzhge.zza)) {
                return true;
            }
        }
        return false;
    }
}
