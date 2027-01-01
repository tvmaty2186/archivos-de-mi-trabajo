package com.mbridge.msdk.thrid.okhttp.internal.http2;

import defpackage.ho3;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class j implements Closeable {
    private static final Logger g = Logger.getLogger(e.class.getName());
    private final com.mbridge.msdk.thrid.okio.d a;
    private final boolean b;
    private final com.mbridge.msdk.thrid.okio.c c;
    private int d;
    private boolean e;
    final d.b f;

    public j(com.mbridge.msdk.thrid.okio.d dVar, boolean z) {
        this.a = dVar;
        this.b = z;
        com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
        this.c = cVar;
        this.f = new d.b(cVar);
        this.d = 16384;
    }

    public void a(int i2, int i3, byte b, byte b2) throws IOException {
        Logger logger = g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.a(false, i2, i3, b, b2));
        }
        int i4 = this.d;
        if (i3 > i4) {
            throw e.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i4), Integer.valueOf(i3));
        }
        if ((Integer.MIN_VALUE & i2) != 0) {
            throw e.a("reserved bit set: %s", Integer.valueOf(i2));
        }
        a(this.a, i3);
        this.a.writeByte(b & 255);
        this.a.writeByte(b2 & 255);
        this.a.writeInt(i2 & Integer.MAX_VALUE);
    }

    public synchronized void b(m mVar) throws IOException {
        int i2;
        try {
            if (this.e) {
                throw new IOException("closed");
            }
            int i3 = 0;
            a(0, mVar.d() * 6, (byte) 4, (byte) 0);
            while (i3 < 10) {
                if (mVar.d(i3)) {
                    if (i3 == 4) {
                        i2 = 3;
                    } else {
                        i2 = i3 == 7 ? 4 : i3;
                    }
                    this.a.writeShort(i2);
                    this.a.writeInt(mVar.a(i3));
                }
                i3++;
            }
            this.a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.e = true;
        this.a.close();
    }

    public synchronized void d() throws IOException {
        try {
            if (this.e) {
                throw new IOException("closed");
            }
            if (this.b) {
                Logger logger = g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(com.mbridge.msdk.thrid.okhttp.internal.c.a(">> CONNECTION %s", e.a.g()));
                }
                this.a.write(e.a.l());
                this.a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        this.a.flush();
    }

    public int h() {
        return this.d;
    }

    private void b(int i2, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.d, j);
            long j2 = iMin;
            j -= j2;
            a(i2, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.a.a(this.c, j2);
        }
    }

    public synchronized void a(int i2, int i3, List<c> list) throws IOException {
        if (!this.e) {
            this.f.a(list);
            long size = this.c.size();
            int iMin = (int) Math.min(this.d - 4, size);
            long j = iMin;
            a(i2, iMin + 4, (byte) 5, size == j ? (byte) 4 : (byte) 0);
            this.a.writeInt(i3 & Integer.MAX_VALUE);
            this.a.a(this.c, j);
            if (size > j) {
                b(i2, size - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(boolean z, int i2, int i3, List<c> list) throws IOException {
        if (!this.e) {
            a(z, i2, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i2, b bVar) throws IOException {
        if (!this.e) {
            if (bVar.a != -1) {
                a(i2, 4, (byte) 3, (byte) 0);
                this.a.writeInt(bVar.a);
                this.a.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(boolean z, int i2, com.mbridge.msdk.thrid.okio.c cVar, int i3) throws IOException {
        if (!this.e) {
            a(i2, z ? (byte) 1 : (byte) 0, cVar, i3);
        } else {
            throw new IOException("closed");
        }
    }

    public void a(int i2, byte b, com.mbridge.msdk.thrid.okio.c cVar, int i3) throws IOException {
        a(i2, i3, (byte) 0, b);
        if (i3 > 0) {
            this.a.a(cVar, i3);
        }
    }

    public synchronized void a(boolean z, int i2, int i3) throws IOException {
        if (!this.e) {
            a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.a.writeInt(i2);
            this.a.writeInt(i3);
            this.a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void a(int i2, b bVar, byte[] bArr) throws IOException {
        try {
            if (!this.e) {
                if (bVar.a != -1) {
                    a(0, bArr.length + 8, (byte) 7, (byte) 0);
                    this.a.writeInt(i2);
                    this.a.writeInt(bVar.a);
                    if (bArr.length > 0) {
                        this.a.write(bArr);
                    }
                    this.a.flush();
                } else {
                    throw e.a("errorCode.httpCode == -1", new Object[0]);
                }
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(int i2, long j) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j != 0 && j <= 2147483647L) {
            a(i2, 4, (byte) 8, (byte) 0);
            this.a.writeInt((int) j);
            this.a.flush();
        } else {
            throw e.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
    }

    public synchronized void a(m mVar) throws IOException {
        try {
            if (!this.e) {
                this.d = mVar.c(this.d);
                if (mVar.b() != -1) {
                    this.f.b(mVar.b());
                }
                a(0, 0, (byte) 4, (byte) 1);
                this.a.flush();
            } else {
                throw new IOException("closed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void a(com.mbridge.msdk.thrid.okio.d dVar, int i2) throws IOException {
        dVar.writeByte((i2 >>> 16) & 255);
        dVar.writeByte((i2 >>> 8) & 255);
        dVar.writeByte(i2 & 255);
    }

    public void a(boolean z, int i2, List<c> list) throws IOException {
        if (!this.e) {
            this.f.a(list);
            long size = this.c.size();
            int iMin = (int) Math.min(this.d, size);
            long j = iMin;
            byte b = size == j ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            a(i2, iMin, (byte) 1, b);
            this.a.a(this.c, j);
            if (size > j) {
                b(i2, size - j);
                return;
            }
            return;
        }
        ho3.h("closed");
    }
}
