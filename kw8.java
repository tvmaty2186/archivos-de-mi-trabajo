package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kw8 implements iw8 {
    public static final eh7 b = new eh7("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, eh7.e);
    public final Context a;

    public kw8(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.iw8
    public final /* bridge */ /* synthetic */ fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        return c((Uri) obj, ih7Var);
    }

    @Override // defpackage.iw8
    public final boolean b(Object obj, ih7 ih7Var) {
        return ((Uri) obj).getScheme().equals("android.resource");
    }

    public final fw8 c(Uri uri, ih7 ih7Var) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        Context context = this.a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (!authority.contains(context.getPackageName())) {
                    l2c.l(dv9.g(uri, "Failed to obtain context or unrecognized Uri format for: "), e);
                    return null;
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                zg0.p(dv9.g(uri, "Failed to find resource id for: "));
                return null;
            }
        } else {
            if (pathSegments.size() != 1) {
                zg0.p(dv9.g(uri, "Unrecognized Uri format: "));
                return null;
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                l2c.l(dv9.g(uri, "Unrecognized Uri format: "), e2);
                return null;
            }
        }
        Resources.Theme theme = (Resources.Theme) ih7Var.a(b);
        in7.m("Can't get a theme from another package", contextCreatePackageContext.getPackageName().equals(authority) || theme == null);
        Drawable drawableY = theme == null ? mq5.y(context, contextCreatePackageContext, identifier, null) : mq5.y(context, context, identifier, theme);
        if (drawableY != null) {
            return new r84(drawableY, 1);
        }
        return null;
    }
}
