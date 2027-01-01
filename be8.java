package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class be8 implements Closeable {
    public static final Logger g = Logger.getLogger(be8.class.getName());
    public final RandomAccessFile a;
    public int b;
    public int c;
    public zd8 d;
    public zd8 e;
    public final byte[] f;

    public be8(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.f = bArr;
        if (!file.exists()) {
            File file2 = new File(v10.e(file, new StringBuilder(), ".tmp"));
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    U(i2, iArr[i3], bArr2);
                    i2 += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    ho3.h("Rename failed!");
                    throw null;
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int i4 = i(0, bArr);
        this.b = i4;
        if (i4 <= randomAccessFile2.length()) {
            this.c = i(4, bArr);
            int i5 = i(8, bArr);
            int i6 = i(12, bArr);
            this.d = h(i5);
            this.e = h(i6);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.b + ", Actual length: " + randomAccessFile2.length());
    }

    public static void U(int i2, int i3, byte[] bArr) {
        bArr[i2] = (byte) (i3 >> 24);
        bArr[i2 + 1] = (byte) (i3 >> 16);
        bArr[i2 + 2] = (byte) (i3 >> 8);
        bArr[i2 + 3] = (byte) i3;
    }

    public static int i(int i2, byte[] bArr) {
        return ((bArr[i2] & 255) << 24) + ((bArr[i2 + 1] & 255) << 16) + ((bArr[i2 + 2] & 255) << 8) + (bArr[i2 + 3] & 255);
    }

    public final void a(byte[] bArr) {
        int iR;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    b(length);
                    boolean zD = d();
                    if (zD) {
                        iR = 16;
                    } else {
                        zd8 zd8Var = this.e;
                        iR = r(zd8Var.a + 4 + zd8Var.b);
                    }
                    zd8 zd8Var2 = new zd8(iR, length);
                    U(0, length, this.f);
                    n(iR, 4, this.f);
                    n(iR + 4, length, bArr);
                    s(this.b, this.c + 1, zD ? iR : this.d.a, iR);
                    this.e = zd8Var2;
                    this.c++;
                    if (zD) {
                        this.d = zd8Var2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final void b(int i2) throws IOException {
        int i3 = i2 + 4;
        int iP = this.b - p();
        if (iP >= i3) {
            return;
        }
        int i4 = this.b;
        do {
            iP += i4;
            i4 <<= 1;
        } while (iP < i3);
        RandomAccessFile randomAccessFile = this.a;
        randomAccessFile.setLength(i4);
        randomAccessFile.getChannel().force(true);
        zd8 zd8Var = this.e;
        int iR = r(zd8Var.a + 4 + zd8Var.b);
        if (iR < this.d.a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.b);
            long j = iR - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                zg0.o("Copied insufficient number of bytes!");
                return;
            }
        }
        int i5 = this.e.a;
        int i6 = this.d.a;
        if (i5 < i6) {
            int i7 = (this.b + i5) - 16;
            s(i4, this.c, i6, i7);
            this.e = new zd8(i7, this.e.b);
        } else {
            s(i4, this.c, i6, i5);
        }
        this.b = i4;
    }

    public final synchronized void c(ae8 ae8Var) {
        int iR = this.d.a;
        for (int i2 = 0; i2 < this.c; i2++) {
            zd8 zd8VarH = h(iR);
            ae8Var.a(new c38(this, zd8VarH), zd8VarH.b);
            iR = r(zd8VarH.a + 4 + zd8VarH.b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.a.close();
    }

    public final synchronized boolean d() {
        return this.c == 0;
    }

    public final zd8 h(int i2) throws IOException {
        if (i2 == 0) {
            return zd8.c;
        }
        RandomAccessFile randomAccessFile = this.a;
        randomAccessFile.seek(i2);
        return new zd8(i2, randomAccessFile.readInt());
    }

    public final synchronized void k() {
        if (d()) {
            throw new NoSuchElementException();
        }
        if (this.c == 1) {
            synchronized (this) {
                s(4096, 0, 0, 0);
                this.c = 0;
                zd8 zd8Var = zd8.c;
                this.d = zd8Var;
                this.e = zd8Var;
                if (this.b > 4096) {
                    RandomAccessFile randomAccessFile = this.a;
                    randomAccessFile.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
                    randomAccessFile.getChannel().force(true);
                }
                this.b = 4096;
            }
        } else {
            zd8 zd8Var2 = this.d;
            int iR = r(zd8Var2.a + 4 + zd8Var2.b);
            m(iR, 0, 4, this.f);
            int i2 = i(0, this.f);
            s(this.b, this.c - 1, iR, this.e.a);
            this.c--;
            this.d = new zd8(iR, i2);
        }
    }

    public final void m(int i2, int i3, int i4, byte[] bArr) throws IOException {
        int iR = r(i2);
        int i5 = iR + i4;
        int i6 = this.b;
        RandomAccessFile randomAccessFile = this.a;
        if (i5 <= i6) {
            randomAccessFile.seek(iR);
            randomAccessFile.readFully(bArr, i3, i4);
            return;
        }
        int i7 = i6 - iR;
        randomAccessFile.seek(iR);
        randomAccessFile.readFully(bArr, i3, i7);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i3 + i7, i4 - i7);
    }

    public final void n(int i2, int i3, byte[] bArr) throws IOException {
        int iR = r(i2);
        int i4 = iR + i3;
        int i5 = this.b;
        RandomAccessFile randomAccessFile = this.a;
        if (i4 <= i5) {
            randomAccessFile.seek(iR);
            randomAccessFile.write(bArr, 0, i3);
            return;
        }
        int i6 = i5 - iR;
        randomAccessFile.seek(iR);
        randomAccessFile.write(bArr, 0, i6);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i6, i3 - i6);
    }

    public final int p() {
        if (this.c == 0) {
            return 16;
        }
        zd8 zd8Var = this.e;
        int i2 = zd8Var.a;
        int i3 = this.d.a;
        return i2 >= i3 ? (i2 - i3) + 4 + zd8Var.b + 16 : (((i2 + 4) + zd8Var.b) + this.b) - i3;
    }

    public final int r(int i2) {
        int i3 = this.b;
        return i2 < i3 ? i2 : (i2 + 16) - i3;
    }

    public final void s(int i2, int i3, int i4, int i5) throws IOException {
        int[] iArr = {i2, i3, i4, i5};
        int i6 = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f;
            if (i6 >= 4) {
                RandomAccessFile randomAccessFile = this.a;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                U(i7, iArr[i6], bArr);
                i7 += 4;
                i6++;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(be8.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", first=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", element lengths=[");
        try {
            c(new eg0(sb));
        } catch (IOException e) {
            g.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }
}
