package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pw8 implements rl6 {
    public final /* synthetic */ int a;
    public final Resources b;

    public /* synthetic */ pw8(Resources resources, int i2) {
        this.a = i2;
        this.b = resources;
    }

    @Override // defpackage.rl6
    public final ql6 a(ve9 ve9Var) {
        int i2 = this.a;
        Resources resources = this.b;
        switch (i2) {
            case 0:
                return new f00(resources, ve9Var.r(Uri.class, AssetFileDescriptor.class));
            case 1:
                return new f00(resources, ve9Var.r(Uri.class, ParcelFileDescriptor.class));
            case 2:
                return new f00(resources, ve9Var.r(Uri.class, InputStream.class));
            default:
                return new f00(resources, zra.b);
        }
    }
}
