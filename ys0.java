package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ys0 extends InputStream {
    public final /* synthetic */ int a;
    public final /* synthetic */ lt0 b;

    public /* synthetic */ ys0(lt0 lt0Var, int i2) {
        this.a = i2;
        this.b = lt0Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        int i2 = this.a;
        lt0 lt0Var = this.b;
        switch (i2) {
            case 0:
                return (int) Math.min(((bt0) lt0Var).b, 2147483647L);
            default:
                in8 in8Var = (in8) lt0Var;
                if (!in8Var.c) {
                    return (int) Math.min(in8Var.b.b, 2147483647L);
                }
                ho3.h("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.a) {
            case 0:
                break;
            default:
                ((in8) this.b).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.a;
        lt0 lt0Var = this.b;
        switch (i2) {
            case 0:
                bt0 bt0Var = (bt0) lt0Var;
                if (bt0Var.b > 0) {
                    return bt0Var.readByte() & 255;
                }
                return -1;
            default:
                in8 in8Var = (in8) lt0Var;
                bt0 bt0Var2 = in8Var.b;
                if (in8Var.c) {
                    ho3.h("closed");
                    return 0;
                }
                if (bt0Var2.b == 0 && in8Var.a.read(bt0Var2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return bt0Var2.readByte() & 255;
        }
    }

    public final String toString() {
        int i2 = this.a;
        lt0 lt0Var = this.b;
        switch (i2) {
            case 0:
                return ((bt0) lt0Var) + ".inputStream()";
            default:
                return ((in8) lt0Var) + ".inputStream()";
        }
    }

    private final void d() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.a;
        lt0 lt0Var = this.b;
        bArr.getClass();
        switch (i4) {
            case 0:
                return ((bt0) lt0Var).read(bArr, i2, i3);
            default:
                in8 in8Var = (in8) lt0Var;
                bt0 bt0Var = in8Var.b;
                if (!in8Var.c) {
                    rv.m(bArr.length, i2, i3);
                    if (bt0Var.b == 0 && in8Var.a.read(bt0Var, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                    return bt0Var.read(bArr, i2, i3);
                }
                ho3.h("closed");
                return 0;
        }
    }
}
