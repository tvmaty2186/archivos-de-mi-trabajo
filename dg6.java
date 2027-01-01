package defpackage;

import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class dg6 {
    public static final Map a = b.h(new Pair("mkv", "video/x-matroska"), new Pair("glb", "model/gltf-binary"));

    public static final String a(String str) {
        str.getClass();
        int iX = StringsKt.X(str, '.', 0, 6);
        String strSubstring = (iX < 0 || iX == str.length() + (-1)) ? null : str.substring(iX + 1);
        if (strSubstring == null) {
            return null;
        }
        Locale locale = Locale.US;
        String strJ = yz0.j(locale, strSubstring, locale);
        String mimeTypeFromExtension = (String) pk6.c.get(strJ);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = pk6.a.getMimeTypeFromExtension(strJ);
        }
        return mimeTypeFromExtension == null ? (String) a.get(strJ) : mimeTypeFromExtension;
    }
}
