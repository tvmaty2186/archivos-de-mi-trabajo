package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c00 implements qk3 {
    public final /* synthetic */ int a;

    public /* synthetic */ c00(int i2) {
        this.a = i2;
    }

    @Override // defpackage.qk3
    public final rk3 a(Object obj, kh7 kh7Var) {
        switch (this.a) {
            case 0:
                Uri uri = (Uri) obj;
                if (i.d(uri)) {
                    return new d00(uri, kh7Var, 0);
                }
                return null;
            case 1:
                return new dn0((Bitmap) obj, kh7Var, 0);
            case 2:
                return new dn0((ByteBuffer) obj, kh7Var, 1);
            case 3:
                Uri uri2 = (Uri) obj;
                if (Intrinsics.b(uri2.getScheme(), "content")) {
                    return new zp1(uri2, kh7Var);
                }
                return null;
            case 4:
                return new dn0((Drawable) obj, kh7Var, 2);
            case 5:
                return new ql3((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (Intrinsics.b(uri3.getScheme(), "android.resource")) {
                    return new d00(uri3, kh7Var, 1);
                }
                return null;
        }
    }
}
