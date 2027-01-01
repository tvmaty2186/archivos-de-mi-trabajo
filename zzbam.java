package com.google.android.gms.internal.ads;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbam implements Runnable {
    public /* synthetic */ zzbam(byte[] bArr) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzban.zze = MessageDigest.getInstance(SameMD5.TAG);
            countDownLatch = zzban.zzc;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzban.zzc;
        } catch (Throwable th) {
            zzban.zzc.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    private zzbam() {
        throw null;
    }
}
