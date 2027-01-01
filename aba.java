package defpackage;

import com.facebook.react.views.text.TextTransform;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class aba {
    public static String a(String str, TextTransform textTransform) {
        str.getClass();
        int i2 = textTransform == null ? -1 : bba.$EnumSwitchMapping$0[textTransform.ordinal()];
        if (i2 == 1) {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            return upperCase;
        }
        if (i2 == 2) {
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String lowerCase = str.toLowerCase(locale2);
            lowerCase.getClass();
            return lowerCase;
        }
        if (i2 != 3) {
            return str;
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance();
        wordInstance.setText(str);
        StringBuilder sb = new StringBuilder(str.length());
        int iFirst = wordInstance.first();
        int next = wordInstance.next();
        while (true) {
            int i3 = next;
            int i4 = iFirst;
            iFirst = i3;
            if (iFirst == -1) {
                return sb.toString();
            }
            String strSubstring = str.substring(i4, iFirst);
            if (strSubstring.length() > 0) {
                strSubstring = Character.toUpperCase(strSubstring.charAt(0)) + strSubstring.substring(1);
            }
            sb.append(strSubstring);
            next = wordInstance.next();
        }
    }
}
