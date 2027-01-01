package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import coil.size.Scale;
import com.newleaf.app.android.victor.R;
import java.io.Closeable;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public static final Bitmap.Config[] a;
    public static final Bitmap.Config b;
    public static final zh4 c;

    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2 >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        b = i2 >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        c = new zh4((String[]) new ArrayList(20).toArray(new String[0]));
    }

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || StringsKt.V(str)) {
            return null;
        }
        String strT0 = StringsKt.t0(StringsKt.t0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt.n0('.', StringsKt.n0('/', strT0, strT0), ""));
    }

    public static final keb c(ImageView imageView) {
        keb kebVar;
        Object tag = imageView.getTag(R.id.coil_request_manager);
        keb kebVar2 = tag instanceof keb ? (keb) tag : null;
        if (kebVar2 != null) {
            return kebVar2;
        }
        synchronized (imageView) {
            try {
                Object tag2 = imageView.getTag(R.id.coil_request_manager);
                kebVar = tag2 instanceof keb ? (keb) tag2 : null;
                if (kebVar == null) {
                    kebVar = new keb();
                    imageView.addOnAttachStateChangeListener(kebVar);
                    imageView.setTag(R.id.coil_request_manager, kebVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kebVar;
    }

    public static final boolean d(Uri uri) {
        return Intrinsics.b(uri.getScheme(), "file") && Intrinsics.b((String) CollectionsKt.firstOrNull(uri.getPathSegments()), "android_asset");
    }

    public static final int e(d12 d12Var, Scale scale) {
        if (d12Var instanceof tn2) {
            return ((tn2) d12Var).q;
        }
        int i2 = h.$EnumSwitchMapping$2[scale.ordinal()];
        if (i2 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i2 == 2) {
            return Integer.MAX_VALUE;
        }
        l2c.g();
        return 0;
    }
}
