package defpackage;

import com.facebook.react.uimanager.style.BorderStyle;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sq0 {
    public static BorderStyle a(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -1338941519) {
            if (lowerCase.equals("dashed")) {
                return BorderStyle.DASHED;
            }
            return null;
        }
        if (iHashCode == -1325970902) {
            if (lowerCase.equals("dotted")) {
                return BorderStyle.DOTTED;
            }
            return null;
        }
        if (iHashCode == 109618859 && lowerCase.equals("solid")) {
            return BorderStyle.SOLID;
        }
        return null;
    }
}
