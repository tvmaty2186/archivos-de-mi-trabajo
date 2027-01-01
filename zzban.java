package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzban {
    public static final /* synthetic */ int zzd = 0;
    static final Charset zza = StandardCharsets.UTF_8;
    static boolean zzb = false;
    private static MessageDigest zze = null;
    private static final Object zzf = new Object();
    private static final Object zzg = new Object();
    static final CountDownLatch zzc = new CountDownLatch(1);

    public static void zza() {
        synchronized (zzg) {
            try {
                if (!zzb) {
                    zzb = true;
                    new Thread(new zzbam(null)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String zzb(byte[] bArr, String str) throws GeneralSecurityException {
        zzbad zzbadVarZzc = zzc(bArr, str);
        return zzbah.zza(zzbadVarZzc == null ? zzh(zzg(4096).zzaN(), str, true) : ((zzbae) zzbadVarZzc.zzbu()).zzaN(), true);
    }

    public static zzbad zzc(byte[] bArr, String str) throws NoSuchAlgorithmException {
        Vector vectorZzd = zzd(bArr, 255);
        if (vectorZzd == null || vectorZzd.isEmpty()) {
            return null;
        }
        zzbad zzbadVarZza = zzbae.zza();
        int size = vectorZzd.size();
        for (int i2 = 0; i2 < size; i2++) {
            zzbadVarZza.zza(zzifx.zzt(zzh((byte[]) vectorZzd.get(i2), str, false), 0, 256));
        }
        byte[] bArrZze = zze(bArr);
        zzifx zzifxVar = zzifx.zza;
        zzbadVarZza.zzb(zzifx.zzt(bArrZze, 0, bArrZze.length));
        return zzbadVarZza;
    }

    public static Vector zzd(byte[] bArr, int i2) {
        int length = bArr.length;
        if (length <= 0) {
            return null;
        }
        int i3 = length + 254;
        Vector vector = new Vector();
        for (int i4 = 0; i4 < i3 / 255; i4++) {
            int i5 = i4 * 255;
            try {
                int length2 = bArr.length;
                if (length2 - i5 > 255) {
                    length2 = i5 + 255;
                }
                vector.add(Arrays.copyOfRange(bArr, i5, length2));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        return vector;
    }

    public static byte[] zze(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (zzf) {
            try {
                zza();
                MessageDigest messageDigest2 = null;
                try {
                    if (zzc.await(2L, TimeUnit.SECONDS) && (messageDigest = zze) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                if (messageDigest2 == null) {
                    throw new NoSuchAlgorithmException("Cannot compute hash");
                }
                messageDigest2.reset();
                messageDigest2.update(bArr);
                bArrDigest = zze.digest();
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrDigest;
    }

    public static zzazk zzg(int i2) {
        zzayj zzayjVarZzl = zzazk.zzl();
        zzayjVarZzl.zzl(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
        return (zzazk) zzayjVarZzl.zzbu();
    }

    private static byte[] zzh(byte[] bArr, String str, boolean z) throws NoSuchAlgorithmException {
        byte[] bArrArray;
        int length = bArr.length;
        int i2 = true != z ? 255 : 239;
        if (length > i2) {
            bArr = zzg(4096).zzaN();
        }
        int i3 = i2 + 1;
        int length2 = bArr.length;
        byte b = (byte) length2;
        if (length2 < i2) {
            byte[] bArr2 = new byte[i2 - length2];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(i3).put(b).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(i3).put(b).put(bArr).array();
        }
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(zze(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        zzbao[] zzbaoVarArr = new zzbbb().zzcK;
        int length3 = zzbaoVarArr.length;
        for (int i4 = 0; i4 < 12; i4++) {
            zzbaoVarArr[i4].zza(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            new zzbaf(str.getBytes(zza)).zza(bArr3);
        }
        return bArr3;
    }
}
