package com.google.android.gms.internal.ads;

import defpackage.ij6;
import defpackage.x7c;
import defpackage.zg0;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjm implements zzhfw {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = new byte[0];
    private static final Set zze;
    private final String zzc;
    private final zzhfw zzd;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zze = Collections.unmodifiableSet(hashSet);
    }

    @Deprecated
    public zzhjm(zzhvj zzhvjVar, zzhfw zzhfwVar) throws GeneralSecurityException {
        if (!zze.contains(zzhvjVar.zza())) {
            String strZza = zzhvjVar.zza();
            zg0.p(ij6.q(new StringBuilder(String.valueOf(strZza).length() + 67), "Unsupported DEK key type: ", strZza, ". Only Tink AEAD key types are supported."));
            throw null;
        }
        this.zzc = zzhvjVar.zza();
        zzhvi zzhviVarZze = zzhvj.zze(zzhvjVar);
        zzhviVarZze.zzc(5);
        zzhhj.zzb(((zzhvj) zzhviVarZze.zzbu()).zzaN(), zzhhf.zza());
        this.zzd = zzhfwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhfw
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i2 = byteBufferWrap.getInt();
            if (i2 <= 0 || i2 > 4096 || i2 > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i2];
            byteBufferWrap.get(bArr3, 0, i2);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrZza = this.zzd.zza(bArr3, zzb);
            String str = this.zzc;
            zzifx zzifxVar = zzifx.zza;
            return ((zzhfw) zzhpj.zza().zzd(zzhpn.zza().zzg(zzhgx.zza(str, zzifx.zzt(bArrZza, 0, bArrZza.length), zzhgv.zzb, zzhgw.zzd, null), zzhga.zza()), zzhfw.class)).zza(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e) {
            e = e;
            x7c.t("invalid ciphertext", e);
            return null;
        } catch (NegativeArraySizeException e2) {
            e = e2;
            x7c.t("invalid ciphertext", e);
            return null;
        } catch (BufferUnderflowException e3) {
            e = e3;
            x7c.t("invalid ciphertext", e);
            return null;
        }
    }
}
