package defpackage;

import android.net.Uri;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class qt4 {
    public static final List a = cd1.i(new pt4(360), new pt4(540), new pt4(825));

    public static String a(String str, ImageProcessOptions imageProcessOptions) {
        Object next;
        pt4 pt4Var;
        Object objH;
        String rawQuery;
        if (str != null && !StringsKt.V(str) && imageProcessOptions != null && !StringsKt.M(str, "gif", false)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Integer widthPx = imageProcessOptions.getWidthPx();
            String lowerCase = null;
            if (widthPx == null || widthPx.intValue() < 0) {
                widthPx = null;
            }
            if (widthPx == null) {
                pt4Var = null;
            } else {
                int iMax = z69.c ? Math.max(widthPx.intValue(), 540) : widthPx.intValue();
                Iterator it = a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((pt4) next).a.intValue() < iMax);
                pt4Var = (pt4) next;
            }
            if (pt4Var != null) {
                arrayList2.add("w_" + pt4Var.a.intValue());
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add("resize,".concat(CollectionsKt.U(arrayList2, ",", null, null, null, 62)));
            }
            Integer quality = imageProcessOptions.getQuality();
            if (quality != null) {
                int iIntValue = quality.intValue();
                if (1 > iIntValue || iIntValue >= 101) {
                    quality = null;
                }
                if (quality != null) {
                    arrayList.add("quality,q_" + quality.intValue());
                }
            }
            if (!arrayList.isEmpty()) {
                try {
                    px8 px8Var = Result.Companion;
                    URI uri = new URI(str);
                    String scheme = uri.getScheme();
                    if (scheme != null) {
                        Locale locale = Locale.US;
                        locale.getClass();
                        lowerCase = scheme.toLowerCase(locale);
                        lowerCase.getClass();
                    }
                    if ((Intrinsics.b(lowerCase, HttpHost.DEFAULT_SCHEME_NAME) || Intrinsics.b(lowerCase, "https")) && (((rawQuery = uri.getRawQuery()) == null || !StringsKt.M(rawQuery, "x-oss-process=", false)) && (rawQuery == null || !d.y(rawQuery, "image/", false)))) {
                        Uri uri2 = Uri.parse(str);
                        String strConcat = "x-oss-process=image/".concat(CollectionsKt.U(arrayList, "/", null, null, null, 62));
                        String encodedQuery = uri2.getEncodedQuery();
                        if (encodedQuery != null && !StringsKt.V(encodedQuery)) {
                            strConcat = js1.i(encodedQuery, "&", strConcat);
                        }
                        String string = uri2.buildUpon().encodedQuery(strConcat).build().toString();
                        string.getClass();
                        objH = Result.m806constructorimpl(string);
                        Object obj = str;
                        if (Result.m809exceptionOrNullimpl(objH) == null) {
                            obj = objH;
                        }
                        return (String) obj;
                    }
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
            }
        }
        return str;
    }
}
