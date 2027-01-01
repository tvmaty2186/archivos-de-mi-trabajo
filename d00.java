package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import java.io.File;
import java.io.IOException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d00 implements rk3 {
    public final /* synthetic */ int a;
    public final Uri b;
    public final kh7 c;

    public /* synthetic */ d00(Uri uri, kh7 kh7Var, int i2) {
        this.a = i2;
        this.b = uri;
        this.c = kh7Var;
    }

    @Override // defpackage.rk3
    public final Object a(Continuation continuation) throws XmlPullParserException, IOException {
        Integer intOrNull;
        Drawable drawableA;
        int i2 = this.a;
        Uri uri = this.b;
        kh7 kh7Var = this.c;
        boolean z = true;
        switch (i2) {
            case 0:
                String strU = CollectionsKt.U(CollectionsKt.J(uri.getPathSegments(), 1), "/", null, null, null, 62);
                in8 in8Var = new in8(sa2.T(kh7Var.a.getAssets().open(strU)));
                Context context = kh7Var.a;
                a00 a00Var = new a00();
                Bitmap.Config[] configArr = i.a;
                File cacheDir = context.getCacheDir();
                cacheDir.mkdirs();
                return new qq9(new nq9(in8Var, cacheDir, a00Var), i.b(MimeTypeMap.getSingleton(), strU), DataSource.DISK);
            default:
                String authority = uri.getAuthority();
                if (authority != null) {
                    if (StringsKt.V(authority)) {
                        authority = null;
                    }
                    if (authority != null) {
                        String str = (String) CollectionsKt.W(uri.getPathSegments());
                        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                            j2b.h(dv9.g(uri, "Invalid android.resource URI: "));
                            return null;
                        }
                        int iIntValue = intOrNull.intValue();
                        Context context2 = kh7Var.a;
                        Resources resources = authority.equals(context2.getPackageName()) ? context2.getResources() : context2.getPackageManager().getResourcesForApplication(authority);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        String strB = i.b(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.X(charSequence, '/', 0, 6), charSequence.length()).toString());
                        if (!Intrinsics.b(strB, "text/xml")) {
                            TypedValue typedValue2 = new TypedValue();
                            in8 in8Var2 = new in8(sa2.T(resources.openRawResource(iIntValue, typedValue2)));
                            sw8 sw8Var = new sw8(typedValue2.density);
                            File cacheDir2 = context2.getCacheDir();
                            cacheDir2.mkdirs();
                            return new qq9(new nq9(in8Var2, cacheDir2, sw8Var), strB, DataSource.DISK);
                        }
                        if (authority.equals(context2.getPackageName())) {
                            drawableA = jx6.p(context2, iIntValue);
                            if (drawableA == null) {
                                zg0.u(dv9.h("Invalid resource ID: ", iIntValue));
                                return null;
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(iIntValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context2.getTheme();
                            ThreadLocal threadLocal = cx8.a;
                            drawableA = xw8.a(resources, iIntValue, theme);
                            if (drawableA == null) {
                                zg0.u(dv9.h("Invalid resource ID: ", iIntValue));
                                return null;
                            }
                        }
                        if (!(drawableA instanceof VectorDrawable) && !(drawableA instanceof x0b)) {
                            z = false;
                        }
                        if (z) {
                            drawableA = new BitmapDrawable(context2.getResources(), n39.f(drawableA, kh7Var.b, kh7Var.c, kh7Var.d, kh7Var.e));
                        }
                        return new t03(drawableA, z, DataSource.DISK);
                    }
                }
                j2b.h(dv9.g(uri, "Invalid android.resource URI: "));
                return null;
        }
    }
}
