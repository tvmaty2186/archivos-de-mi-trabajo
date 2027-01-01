package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yra implements rl6 {
    public static final yra b = new yra(0);
    public final /* synthetic */ int a;

    public /* synthetic */ yra(int i2) {
        this.a = i2;
    }

    @Override // defpackage.rl6
    public final ql6 a(ve9 ve9Var) {
        switch (this.a) {
            case 0:
                return zra.b;
            case 1:
                return new vu0(new oya(5), 0);
            case 2:
                return new vu0(new s62(5), 0);
            case 3:
                return new zra(1);
            case 4:
                return new sy9(ve9Var.r(Uri.class, AssetFileDescriptor.class), 0);
            case 5:
                return new sy9(ve9Var.r(Uri.class, ParcelFileDescriptor.class), 0);
            case 6:
                return new sy9(ve9Var.r(Uri.class, InputStream.class), 0);
            case 7:
                return new sy9(ve9Var.r(r94.class, InputStream.class), 1);
            default:
                return new ywa(ve9Var.r(r94.class, InputStream.class));
        }
    }
}
