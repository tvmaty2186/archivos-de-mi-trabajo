package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgjv {
    private MessageDigest zza;
    private final zzgsw zzb;
    private final Object zzc = new Object();
    private boolean zzd = false;
    private SecureRandom zze;

    public zzgjv(zzgsw zzgswVar) {
        this.zzb = zzgswVar;
    }

    public final void zza() {
        if (zzc()) {
            return;
        }
        zzb(new SecureRandom());
    }

    public final synchronized void zzb(SecureRandom secureRandom) {
        zzgsu zzgsuVarZza = this.zzb.zza(202);
        try {
            try {
                try {
                    zzgsuVarZza.zza();
                    this.zze = secureRandom;
                    this.zza = MessageDigest.getInstance(SameMD5.TAG);
                    this.zzd = true;
                } catch (Throwable th) {
                    zzgsuVarZza.zzb(th);
                    throw th;
                }
            } catch (NoSuchAlgorithmException e) {
                zzgsuVarZza.zzb(e);
            }
            zzgsuVarZza.zzc();
        } catch (Throwable th2) {
            zzgsuVarZza.zzc();
            throw th2;
        }
    }

    public final synchronized boolean zzc() {
        return this.zzd;
    }

    public final byte[] zzd(byte[] bArr, String str, boolean z) {
        int length = bArr.length;
        int i2 = true != z ? 255 : 239;
        zzgvz.zza(length <= i2);
        ByteBuffer byteBufferPut = ByteBuffer.allocate(i2 + 1).put((byte) length);
        if (length < i2) {
            int i3 = i2 - length;
            byte[] bArr2 = new byte[i3];
            this.zze.nextBytes(bArr2);
            bArr = Arrays.copyOf(bArr, length + i3);
            System.arraycopy(bArr2, 0, bArr, length, i3);
        }
        byte[] bArrArray = byteBufferPut.put(bArr).array();
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(zze(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        zzgjy[] zzgjyVarArr = new zzgkl().zzcK;
        int length2 = zzgjyVarArr.length;
        for (int i4 = 0; i4 < 12; i4++) {
            zzgjyVarArr[i4].zza(bArrArray, bArr3);
        }
        if (!zzgwq.zzc(str)) {
            new zzgjx(str.length() > 32 ? str.substring(0, 32).getBytes(StandardCharsets.UTF_8) : str.getBytes(StandardCharsets.UTF_8)).zza(bArr3);
        }
        return bArr3;
    }

    public final byte[] zze(byte[] bArr) {
        byte[] bArrDigest;
        synchronized (this.zzc) {
            this.zza.reset();
            this.zza.update(bArr);
            bArrDigest = this.zza.digest();
        }
        return bArrDigest;
    }

    public final zzbad zzf(byte[] bArr, String str) {
        zzbad zzbadVarZza = zzbae.zza();
        byte[] bArrZze = zze(bArr);
        zzifx zzifxVar = zzifx.zza;
        zzbadVarZza.zzb(zzifx.zzt(bArrZze, 0, bArrZze.length));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int length = bArr.length;
            if (i2 >= ((length - 1) / 255) + 1) {
                break;
            }
            int i3 = i2 * 255;
            int i4 = i3 + 255;
            if (length > i4) {
                length = i4;
            }
            arrayList.add(Arrays.copyOfRange(bArr, i3, length));
            i2++;
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            zzbadVarZza.zza(zzifx.zzt(zzd((byte[]) obj, str, false), 0, 256));
        }
        return zzbadVarZza;
    }

    public final String zzg(int i2, String str) {
        zzayj zzayjVarZzl = zzazk.zzl();
        zzayjVarZzl.zzl(i2);
        return Base64.encodeToString(zzd(((zzazk) zzayjVarZzl.zzbu()).zzaN(), str, true), 11);
    }
}
