package com.facebook.hermes.unicode;

import defpackage.my5;
import defpackage.ox2;
import java.text.Collator;
import java.text.DateFormat;
import java.text.Normalizer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@ox2
public class AndroidUnicodeUtils {
    @ox2
    public static String convertToCase(String str, int i2, boolean z) {
        Locale locale = z ? Locale.getDefault() : Locale.ENGLISH;
        if (i2 == 0) {
            return str.toUpperCase(locale);
        }
        if (i2 == 1) {
            return str.toLowerCase(locale);
        }
        my5.h("Invalid target case");
        return null;
    }

    @ox2
    public static String dateFormat(double d, boolean z, boolean z2) {
        DateFormat timeInstance;
        if (z && z2) {
            timeInstance = DateFormat.getDateTimeInstance(2, 2);
        } else if (z) {
            timeInstance = DateFormat.getDateInstance(2);
        } else {
            if (!z2) {
                my5.h("Bad dateFormat configuration");
                return null;
            }
            timeInstance = DateFormat.getTimeInstance(2);
        }
        return timeInstance.format(Long.valueOf((long) d)).toString();
    }

    @ox2
    public static int localeCompare(String str, String str2) {
        return Collator.getInstance().compare(str, str2);
    }

    @ox2
    public static String normalize(String str, int i2) {
        if (i2 == 0) {
            return Normalizer.normalize(str, Normalizer.Form.NFC);
        }
        if (i2 == 1) {
            return Normalizer.normalize(str, Normalizer.Form.NFD);
        }
        if (i2 == 2) {
            return Normalizer.normalize(str, Normalizer.Form.NFKC);
        }
        if (i2 == 3) {
            return Normalizer.normalize(str, Normalizer.Form.NFKD);
        }
        my5.h("Invalid form");
        return null;
    }
}
