package defpackage;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bv0 implements iw8 {
    public final /* synthetic */ int a;
    public final pn b;

    public bv0(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new pn();
                break;
            default:
                this.b = new pn();
                break;
        }
    }

    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        int i4 = this.a;
        pn pnVar = this.b;
        switch (i4) {
            case 0:
                return pnVar.c(ImageDecoder.createSource((ByteBuffer) obj), i2, i3, ih7Var);
            default:
                return pnVar.c(ImageDecoder.createSource(hv0.b((InputStream) obj)), i2, i3, ih7Var);
        }
    }

    @Override // defpackage.iw8
    public final /* bridge */ /* synthetic */ boolean b(Object obj, ih7 ih7Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }
}
