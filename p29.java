package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p29 extends yk7 {
    public static final p29 r = new p29(0);
    public static final p29 s = new p29(1);
    public final /* synthetic */ int q;

    public /* synthetic */ p29(int i2) {
        this.q = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yk7
    public final Bitmap J(Serializable serializable, BitmapFactory.Options options) {
        switch (this.q) {
            case 0:
                byte[] bArr = (byte[]) serializable;
                return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            default:
                return BitmapFactory.decodeFile((String) serializable, options);
        }
    }
}
