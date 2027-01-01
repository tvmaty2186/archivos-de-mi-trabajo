package defpackage;

import com.facebook.react.uimanager.style.Overflow;
import com.tapjoy.TJAdUnitConstants;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ji7 {
    public static Overflow a(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -1217487446) {
            if (lowerCase.equals(TJAdUnitConstants.String.HIDDEN)) {
                return Overflow.HIDDEN;
            }
            return null;
        }
        if (iHashCode == -907680051) {
            if (lowerCase.equals("scroll")) {
                return Overflow.SCROLL;
            }
            return null;
        }
        if (iHashCode == 466743410 && lowerCase.equals(TJAdUnitConstants.String.VISIBLE)) {
            return Overflow.VISIBLE;
        }
        return null;
    }
}
