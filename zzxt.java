package com.google.android.gms.internal.pal;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxt implements zzjy {
    private static final byte[] zza = new byte[0];
    private final zzxw zzb;
    private final String zzc;
    private final byte[] zzd;
    private final zzxr zze;
    private final int zzf;

    public zzxt(ECPublicKey eCPublicKey, byte[] bArr, String str, int i2, zzxr zzxrVar) throws GeneralSecurityException {
        zzxx.zzd(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        this.zzb = new zzxw(eCPublicKey);
        this.zzd = bArr;
        this.zzc = str;
        this.zzf = i2;
        this.zze = zzxrVar;
    }

    @Override // com.google.android.gms.internal.pal.zzjy
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        zzxv zzxvVarZza = this.zzb.zza(this.zzc, this.zzd, bArr2, this.zze.zza(), this.zzf);
        byte[] bArrZza = this.zze.zzb(zzxvVarZza.zzb()).zza(bArr, zza);
        byte[] bArrZza2 = zzxvVarZza.zza();
        return ByteBuffer.allocate(bArrZza2.length + bArrZza.length).put(bArrZza2).put(bArrZza).array();
    }
}
