package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements Closeable {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final AutoCloseable c;

    public p(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.b = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.c = fileLockLock;
        } catch (Throwable th) {
            ((FileOutputStream) this.b).close();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i2 = this.a;
        AutoCloseable autoCloseable = this.c;
        switch (i2) {
            case 0:
                FileOutputStream fileOutputStream = (FileOutputStream) this.b;
                try {
                    FileLock fileLock = (FileLock) autoCloseable;
                    if (fileLock != null) {
                        fileLock.release();
                        break;
                    }
                    return;
                } finally {
                    fileOutputStream.close();
                }
            default:
                ((InputStream) autoCloseable).close();
                return;
        }
    }

    public p(z zVar, InputStream inputStream) {
        this.b = zVar;
        this.c = inputStream;
    }
}
