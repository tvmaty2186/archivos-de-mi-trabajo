package defpackage;

import com.facebook.react.uimanager.PointerEvents;
import java.util.Locale;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x18 {
    public static PointerEvents a(String str) {
        if (str == null) {
            return PointerEvents.AUTO;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        return PointerEvents.valueOf(d.u(upperCase, "-", "_", false));
    }
}
