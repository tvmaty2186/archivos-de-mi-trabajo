package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhhi {
    public static zzhgn zza(byte[] bArr, zzhhg zzhhgVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        try {
            return zzhgn.zza(zzhfy.zza(bArr).zzb(), zzhfzVar);
        } catch (IOException unused) {
            j2b.m("Parse keyset failed");
            return null;
        }
    }

    public static byte[] zzb(zzhgn zzhgnVar, zzhhg zzhhgVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                zzhgnVar.zzb(zzhfzVar).zzaO(byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            } finally {
                byteArrayOutputStream.close();
            }
        } catch (IOException | IllegalArgumentException e) {
            x7c.t("Serialize keyset failed", e);
            return null;
        }
    }
}
