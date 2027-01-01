package com.facebook.soloader;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a0 implements Closeable {
    public static void a(p pVar, byte[] bArr, File file) {
        RandomAccessFile randomAccessFile;
        int i2;
        StringBuilder sb = new StringBuilder("extracting DSO ");
        z zVar = (z) pVar.b;
        InputStream inputStream = (InputStream) pVar.c;
        sb.append(zVar.a);
        String string = sb.toString();
        if (q.e(4, "fb-UnpackingSoSource")) {
            Log.i("fb-UnpackingSoSource", string);
        }
        File file2 = new File(file, zVar.a);
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                try {
                    int iAvailable = inputStream.available();
                    if (iAvailable > 1) {
                        randomAccessFile = randomAccessFile2;
                        try {
                            SysUtil$LollipopSysdeps.fallocateIfSupported(randomAccessFile2.getFD(), iAvailable);
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                randomAccessFile.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } else {
                        randomAccessFile = randomAccessFile2;
                    }
                    int i3 = 0;
                    while (i3 < Integer.MAX_VALUE && (i2 = inputStream.read(bArr, 0, Math.min(bArr.length, Integer.MAX_VALUE - i3))) != -1) {
                        randomAccessFile.write(bArr, 0, i2);
                        i3 += i2;
                    }
                    randomAccessFile.setLength(randomAccessFile.getFilePointer());
                    if (!file2.setExecutable(true, false)) {
                        throw new IOException("cannot make file executable: " + file2);
                    }
                    randomAccessFile.close();
                    if (!file2.exists() || file2.setWritable(false)) {
                        return;
                    }
                    Log.e("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                } catch (Throwable th4) {
                    th = th4;
                    randomAccessFile = randomAccessFile2;
                }
            } catch (IOException e) {
                Log.e("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e);
                v.b(file2);
                throw e;
            }
        } catch (Throwable th5) {
            if (file2.exists() && !file2.setWritable(false)) {
                Log.e("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
            }
            throw th5;
        }
    }

    public abstract z[] d();

    public abstract void h(File file);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
