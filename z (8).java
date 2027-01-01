package io.adjoe.johttp;

import defpackage.cja;
import defpackage.px8;
import defpackage.y02;
import defpackage.yz0;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class z {
    public static final Charset a(HttpURLConnection httpURLConnection) {
        Object objInvoke;
        String str;
        String string;
        String strY0;
        Object objH;
        httpURLConnection.getClass();
        String headerField = httpURLConnection.getHeaderField("Content-Type");
        if (headerField == null) {
            return null;
        }
        cja cjaVarJ = kotlin.sequences.a.j(CollectionsKt.F(CollectionsKt.J(StringsKt.d0(headerField, new char[]{';'}, 6), 1)), y.a);
        Iterator it = cjaVarJ.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                objInvoke = null;
                break;
            }
            objInvoke = cjaVarJ.b.invoke(it.next());
            List list = (List) objInvoke;
            if (list.size() == 2 && kotlin.text.d.q((String) list.get(0), "charset", true)) {
                break;
            }
        }
        List list2 = (List) objInvoke;
        if (list2 == null || (str = (String) list2.get(1)) == null || (string = StringsKt.x0(str).toString()) == null || (strY0 = StringsKt.y0(string, '\"')) == null) {
            return null;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Charset.forName(strY0));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (Charset) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    public static final InputStream a(InputStream inputStream, String str) {
        String strJ = null;
        if (inputStream == null) {
            return null;
        }
        if (str != null) {
            Locale locale = Locale.US;
            strJ = yz0.j(locale, str, locale);
        }
        return Intrinsics.b(strJ, "gzip") ? new GZIPInputStream(inputStream) : inputStream;
    }
}
