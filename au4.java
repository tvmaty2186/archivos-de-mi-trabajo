package defpackage;

import android.content.Context;
import android.net.Uri;
import com.facebook.react.modules.fresco.ImageCacheControl;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class au4 {
    public final String a;
    public final ImageCacheControl b;
    public final Uri c;
    public final double d;
    public boolean e;

    public au4(Context context, String str, double d, double d2, ImageCacheControl imageCacheControl) {
        Uri uriA;
        context.getClass();
        imageCacheControl.getClass();
        this.a = str;
        this.b = imageCacheControl;
        try {
            uriA = Uri.parse(str);
            if (uriA.getScheme() == null) {
                uriA = a(context);
            }
        } catch (NullPointerException unused) {
            uriA = a(context);
        }
        this.c = uriA;
        this.d = d * d2;
    }

    public final Uri a(Context context) {
        this.e = true;
        lw8 lw8Var = lw8.a;
        context.getClass();
        int iA = lw8.a(context, this.a);
        if (iA > 0) {
            Uri uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(iA)).build();
            uriBuild.getClass();
            return uriBuild;
        }
        Uri uri = Uri.EMPTY;
        uri.getClass();
        return uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !au4.class.equals(obj.getClass())) {
            return false;
        }
        au4 au4Var = (au4) obj;
        return Double.compare(au4Var.d, this.d) == 0 && this.e == au4Var.e && Intrinsics.b(this.c, au4Var.c) && Intrinsics.b(this.a, au4Var.a) && this.b == au4Var.b;
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.a, Double.valueOf(this.d), Boolean.valueOf(this.e), this.b);
    }

    public /* synthetic */ au4(Context context, String str, ImageCacheControl imageCacheControl, int i2) {
        this(context, str, 0.0d, 0.0d, (i2 & 16) != 0 ? ImageCacheControl.DEFAULT : imageCacheControl);
    }
}
