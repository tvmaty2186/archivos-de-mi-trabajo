package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.net.Uri;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.c22;
import defpackage.f22;
import defpackage.ki1;
import defpackage.n62;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements c22 {
    public final String a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i b;
    public RandomAccessFile c;
    public long d;
    public boolean e;
    public boolean f;

    public f(String str, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i iVar) {
        str.getClass();
        iVar.getClass();
        this.a = str;
        this.b = iVar;
    }

    @Override // defpackage.c22
    public final long b(f22 f22Var) {
        f22Var.getClass();
        return ((Number) ki1.K(EmptyCoroutineContext.INSTANCE, new c.a(this, f22Var, null))).longValue();
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h c(String str) {
        return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h) ki1.K(EmptyCoroutineContext.INSTANCE, new c.b(this, str, null));
    }

    @Override // defpackage.c22
    public final void close() {
        try {
            RandomAccessFile randomAccessFile = this.c;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        } finally {
            this.c = null;
        }
    }

    @Override // defpackage.c22
    public final Uri getUri() {
        return Uri.parse(this.a);
    }

    @Override // defpackage.c22
    public final void i(n62 n62Var) {
        n62Var.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "addTransferListener", null, false, 12, null);
    }

    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) {
        IOException iOException;
        int i4;
        bArr.getClass();
        int i5 = 0;
        try {
            if (i3 == 0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Read length is 0", null, false, 12, null);
                return 0;
            }
            long j = this.d;
            String str = this.a;
            if (j == 0 && (c(str) instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d)) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Media stream is complete", null, false, 12, null);
                return -1;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h hVarC = c(str);
            if (hVarC instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Streaming failed: " + str, null, false, 12, null);
                this.f = true;
                return 0;
            }
            if (hVarC instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d) {
                RandomAccessFile randomAccessFile = this.c;
                i5 = randomAccessFile != null ? randomAccessFile.read(bArr, i2, i3) : 0;
                if (i5 > 0) {
                    this.e = true;
                    this.d -= (long) i5;
                }
                return i5;
            }
            loop0: while (true) {
                i4 = 0;
                while (true) {
                    if (i4 > 0) {
                        break loop0;
                    }
                    try {
                        if (!(c(str) instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.f)) {
                            break loop0;
                        }
                        RandomAccessFile randomAccessFile2 = this.c;
                        if (randomAccessFile2 != null) {
                            i4 = randomAccessFile2.read(bArr, i2, i3);
                        }
                    } catch (IOException e) {
                        iOException = e;
                        i5 = i4;
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Waiting for more data", iOException, false, 8, null);
                        return i5;
                    }
                }
            }
            if (i4 > 0) {
                this.e = true;
                this.d -= (long) i4;
            }
            return i4;
        } catch (IOException e2) {
            iOException = e2;
        }
    }
}
