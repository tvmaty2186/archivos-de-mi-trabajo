package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzgm implements Runnable {
    public /* synthetic */ zzgm(byte[] bArr) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzgn.zzd = MessageDigest.getInstance(SameMD5.TAG);
            countDownLatch = zzgn.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzgn.zzb;
        } catch (Throwable th) {
            zzgn.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }

    private zzgm() {
        throw null;
    }
}
