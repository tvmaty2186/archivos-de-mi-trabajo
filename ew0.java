package defpackage;

import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ew0 implements fw8 {
    public final /* synthetic */ int a = 2;
    public final Object b;

    public ew0(byte[] bArr) {
        in7.q(bArr, "Argument must not be null");
        this.b = bArr;
    }

    @Override // defpackage.fw8
    public final Class a() {
        switch (this.a) {
            case 0:
                return byte[].class;
            case 1:
                return ((File) this.b).getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // defpackage.fw8
    public final Object get() {
        switch (this.a) {
            case 0:
                return (byte[]) this.b;
            case 1:
                return (File) this.b;
            default:
                return (Bitmap) this.b;
        }
    }

    @Override // defpackage.fw8
    public final int getSize() {
        switch (this.a) {
            case 0:
                return ((byte[]) this.b).length;
            case 1:
                return 1;
            default:
                return hya.A((Bitmap) this.b);
        }
    }

    @Override // defpackage.fw8
    public final void recycle() {
        int i2 = this.a;
    }

    public ew0(File file) {
        in7.q(file, "Argument must not be null");
        this.b = file;
    }

    public ew0(Bitmap bitmap) {
        this.b = bitmap;
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
