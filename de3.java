package defpackage;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class de3 extends MediaDataSource {
    public long a;
    public final /* synthetic */ ie3 b;

    public de3(ie3 ie3Var) {
        this.b = ie3Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i2, int i3) {
        ie3 ie3Var = this.b;
        DataInputStream dataInputStream = ie3Var.a;
        if (i3 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.a;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        ie3Var.h(j);
                        this.a = j;
                    }
                }
                if (i3 > dataInputStream.available()) {
                    i3 = dataInputStream.available();
                }
                int i4 = ie3Var.read(bArr, i2, i3);
                if (i4 >= 0) {
                    this.a += (long) i4;
                    return i4;
                }
            } catch (IOException unused) {
            }
            this.a = -1L;
            return -1;
        }
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
