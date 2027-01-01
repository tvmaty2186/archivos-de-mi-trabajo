package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziar implements zzhhb {
    static final zzhoe zza;
    static final zzhoe zzb;
    static final zzhoe zzc;
    public static final /* synthetic */ int zzd = 0;
    private static final byte[] zze = new byte[0];
    private static final byte[] zzf = {0};
    private final ECPublicKey zzg;
    private final String zzh;
    private final zzicq zzi;
    private final byte[] zzj;
    private final byte[] zzk;
    private final Provider zzl;

    static {
        zzhod zzhodVarZza = zzhoe.zza();
        zzhodVarZza.zza(zzidg.SHA256, zzhxh.zza);
        zzhodVarZza.zza(zzidg.SHA384, zzhxh.zzb);
        zzhodVarZza.zza(zzidg.SHA512, zzhxh.zzc);
        zza = zzhodVarZza.zzb();
        zzhod zzhodVarZza2 = zzhoe.zza();
        zzhodVarZza2.zza(zzicq.IEEE_P1363, zzhxi.zza);
        zzhodVarZza2.zza(zzicq.DER, zzhxi.zzb);
        zzb = zzhodVarZza2.zzb();
        zzhod zzhodVarZza3 = zzhoe.zza();
        zzhodVarZza3.zza(zzicp.NIST_P256, zzhxg.zza);
        zzhodVarZza3.zza(zzicp.NIST_P384, zzhxg.zzb);
        zzhodVarZza3.zza(zzicp.NIST_P521, zzhxg.zzc);
        zzc = zzhodVarZza3.zzb();
    }

    private zziar(ECPublicKey eCPublicKey, zzidg zzidgVar, zzicq zzicqVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            j2b.m("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            throw null;
        }
        this.zzh = zzidu.zza(zzidgVar);
        this.zzg = eCPublicKey;
        this.zzi = zzicqVar;
        this.zzj = bArr;
        this.zzk = bArr2;
        this.zzl = provider;
    }

    public static zzhhb zzb(zzhxo zzhxoVar, Provider provider) throws GeneralSecurityException {
        return new zziar((ECPublicKey) (provider != null ? KeyFactory.getInstance("EC", provider) : (KeyFactory) zzicx.zzf.zzb("EC")).generatePublic(new ECPublicKeySpec(zzhxoVar.zzd(), zzicr.zzb((zzicp) zzc.zzb(zzhxoVar.zzf().zzd())))), (zzidg) zza.zzb(zzhxoVar.zzf().zze()), (zzicq) zzb.zzb(zzhxoVar.zzf().zzc()), zzhxoVar.zze().zzc(), zzhxoVar.zzf().zzf().equals(zzhxj.zzc) ? zzf : zze, provider);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf A[RETURN] */
    private final void zzc(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b;
        int i7;
        byte b2;
        String str;
        Provider provider;
        Signature signature;
        byte[] bArr3;
        if (this.zzi == zzicq.IEEE_P1363) {
            EllipticCurve curve = this.zzg.getParams().getCurve();
            int length = bArr.length;
            int iBitLength = (zzhoc.zzc(curve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
            if (length != iBitLength + iBitLength) {
                j2b.m("Invalid signature");
                return;
            }
            bArr = zzicr.zza(bArr);
        }
        int length2 = bArr.length;
        if (length2 >= 8 && bArr[0] == 48) {
            int i8 = bArr[1] & 255;
            if (i8 == 129) {
                i8 = bArr[2] & 255;
                if (i8 >= 128) {
                    i2 = 2;
                    if (i8 == (length2 - 1) - i2 && bArr[i2 + 1] == 2 && (i6 = (i5 = (i4 = i2 + 3) + (i3 = bArr[i2 + 2] & 255)) + 1) < length2 && i3 != 0) {
                        b = bArr[i4];
                        if ((b & 255) < 128 && ((i3 <= 1 || b != 0 || (bArr[i2 + 4] & 255) >= 128) && bArr[i5] == 2)) {
                            i7 = bArr[i6] & 255;
                            if (i5 + 2 + i7 == length2 && i7 != 0) {
                                b2 = bArr[i2 + 5 + i3];
                                if ((b2 & 255) < 128 && (i7 <= 1 || b2 != 0 || (bArr[i2 + 6 + i3] & 255) >= 128)) {
                                    str = this.zzh;
                                    provider = this.zzl;
                                    if (provider != null) {
                                        signature = Signature.getInstance(str, provider);
                                    } else {
                                        signature = (Signature) zzicx.zzc.zzb(str);
                                    }
                                    signature.initVerify(this.zzg);
                                    signature.update(bArr2);
                                    bArr3 = this.zzk;
                                    if (bArr3.length > 0) {
                                        signature.update(bArr3);
                                    }
                                    try {
                                        if (signature.verify(bArr)) {
                                            return;
                                        }
                                    } catch (RuntimeException unused) {
                                    }
                                    j2b.m("Invalid signature");
                                    return;
                                }
                            }
                        }
                    }
                }
            } else if (i8 != 128 && i8 <= 129) {
                i2 = 1;
                if (i8 == (length2 - 1) - i2) {
                    b = bArr[i4];
                    if ((b & 255) < 128) {
                        i7 = bArr[i6] & 255;
                        if (i5 + 2 + i7 == length2) {
                            b2 = bArr[i2 + 5 + i3];
                            if ((b2 & 255) < 128) {
                                str = this.zzh;
                                provider = this.zzl;
                                if (provider != null) {
                                    signature = Signature.getInstance(str, provider);
                                } else {
                                    signature = (Signature) zzicx.zzc.zzb(str);
                                }
                                signature.initVerify(this.zzg);
                                signature.update(bArr2);
                                bArr3 = this.zzk;
                                if (bArr3.length > 0) {
                                    signature.update(bArr3);
                                }
                                if (signature.verify(bArr)) {
                                    return;
                                }
                                j2b.m("Invalid signature");
                                return;
                            }
                        }
                    }
                }
            }
        }
        j2b.m("Invalid signature");
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzj;
        int length = bArr3.length;
        if (length == 0) {
            zzc(bArr, bArr2);
        } else if (zzhqq.zzc(bArr3, bArr)) {
            zzc(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        } else {
            j2b.m("Invalid signature (output prefix mismatch)");
        }
    }
}
