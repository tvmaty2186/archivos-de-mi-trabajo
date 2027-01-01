package com.google.android.gms.internal.pal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.j2b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzlh {
    public static final Charset zza = Charset.forName(C.UTF8_NAME);

    public static zzwg zza(zzwb zzwbVar) {
        zzwd zzwdVarZza = zzwg.zza();
        zzwdVarZza.zzb(zzwbVar.zzc());
        for (zzwa zzwaVar : zzwbVar.zzg()) {
            zzwe zzweVarZza = zzwf.zza();
            zzweVarZza.zzb(zzwaVar.zzc().zzg());
            zzweVarZza.zzd(zzwaVar.zzi());
            zzweVarZza.zzc(zzwaVar.zzj());
            zzweVarZza.zza(zzwaVar.zza());
            zzwdVarZza.zza((zzwf) zzweVarZza.zzan());
        }
        return (zzwg) zzwdVarZza.zzan();
    }

    public static void zzb(zzwb zzwbVar) throws GeneralSecurityException {
        int iZzc = zzwbVar.zzc();
        int i2 = 0;
        boolean z = false;
        boolean z2 = true;
        for (zzwa zzwaVar : zzwbVar.zzg()) {
            if (zzwaVar.zzi() == 3) {
                if (!zzwaVar.zzh()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzwaVar.zza())));
                }
                if (zzwaVar.zzj() == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzwaVar.zza())));
                }
                if (zzwaVar.zzi() == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzwaVar.zza())));
                }
                if (zzwaVar.zza() == iZzc) {
                    if (z) {
                        j2b.m("keyset contains multiple primary keys");
                        return;
                    }
                    z = true;
                }
                z2 &= zzwaVar.zzc().zzc() == zzvn.ASYMMETRIC_PUBLIC;
                i2++;
            }
        }
        if (i2 == 0) {
            j2b.m("keyset must contain at least one ENABLED key");
        } else {
            if (z || z2) {
                return;
            }
            j2b.m("keyset doesn't contain a valid primary key");
        }
    }

    public static byte[] zzc(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }
}
