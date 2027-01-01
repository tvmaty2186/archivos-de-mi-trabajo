package defpackage;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cy9 implements iw8 {
    public final ArrayList a;
    public final dv0 b;
    public final a36 c;

    public cy9(ArrayList arrayList, dv0 dv0Var, a36 a36Var) {
        this.a = arrayList;
        this.b = dv0Var;
        this.c = a36Var;
    }

    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        byte[] byteArray;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i4 = inputStream.read(bArr);
                if (i4 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i4);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.b.a(ByteBuffer.wrap(byteArray), i2, i3, ih7Var);
    }

    @Override // defpackage.iw8
    public final boolean b(Object obj, ih7 ih7Var) {
        return !((Boolean) ih7Var.a(z84.b)).booleanValue() && in7.r0(this.a, (InputStream) obj, this.c) == ImageHeaderParser$ImageType.GIF;
    }
}
