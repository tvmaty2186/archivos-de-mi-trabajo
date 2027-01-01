package com.google.android.gms.internal.ads;

import defpackage.kd4;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzajt {
    private final ByteArrayOutputStream zza;
    private final DataOutputStream zzb;

    public zzajt() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.zza = byteArrayOutputStream;
        this.zzb = new DataOutputStream(byteArrayOutputStream);
    }

    private static void zzb(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public final byte[] zza(zzajs zzajsVar) {
        ByteArrayOutputStream byteArrayOutputStream = this.zza;
        byteArrayOutputStream.reset();
        try {
            DataOutputStream dataOutputStream = this.zzb;
            zzb(dataOutputStream, zzajsVar.zza);
            zzb(dataOutputStream, zzajsVar.zzb);
            dataOutputStream.writeLong(zzajsVar.zzc);
            dataOutputStream.writeLong(zzajsVar.zzd);
            dataOutputStream.write(zzajsVar.zze);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            kd4.k(e);
            return null;
        }
    }
}
