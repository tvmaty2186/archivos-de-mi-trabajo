package defpackage;

import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rx5 {
    public static final Locale[] a = {new Locale("en", "XA"), new Locale("ar", "XB")};

    public static Locale a(String str) {
        return Locale.forLanguageTag(str);
    }

    public static boolean b(@NonNull Locale locale, @NonNull Locale locale2) {
        if (locale.equals(locale2)) {
            return true;
        }
        if (locale.getLanguage().equals(locale2.getLanguage())) {
            Locale[] localeArr = a;
            int length = localeArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    int length2 = localeArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            String strS = l55.S(locale);
                            if (!strS.isEmpty()) {
                                return strS.equals(l55.S(locale2));
                            }
                            String country = locale.getCountry();
                            if (country.isEmpty() || country.equals(locale2.getCountry())) {
                                return true;
                            }
                        } else {
                            if (localeArr[i3].equals(locale2)) {
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    if (localeArr[i2].equals(locale)) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return false;
    }
}
