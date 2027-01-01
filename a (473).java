package com.facebook.hermes.intl;

import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJAdUnitConstants;
import defpackage.xx5;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final HashMap a = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys$1
        {
            HashMap map = a.a;
            put(DownloadCommon.DOWNLOAD_REPORT_CANCEL, "calendar");
            put("nu", "numbers");
            put("hc", "hours");
            put("co", "collation");
            put("kn", "colnumeric");
            put("kf", "colcasefirst");
        }
    };
    public static final HashMap b = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys$2
        {
            HashMap map = a.a;
            put("calendar", DownloadCommon.DOWNLOAD_REPORT_CANCEL);
            put("numbers", "nu");
            put("hours", "hc");
            put("collation", "co");
            put("colnumeric", "kn");
            put("colcasefirst", "kf");
        }
    };
    public static final Map c = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys$3
        {
            put("dictionary", "dict");
            put("phonebook", "phonebk");
            put("traditional", "trad");
            put("gb2312han", "gb2312");
        }
    };
    public static final Map d = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys$4
        {
            put("gregorian", "gregory");
        }
    };
    public static final Map e = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys$5
        {
            put("traditional", "traditio");
        }
    };

    static {
        new HashMap<String, String[]>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys$6
            {
                put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
                put("co", new String[]{"big5han", "compat", "dict", "direct", "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
                put(DownloadCommon.DOWNLOAD_REPORT_CANCEL, new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
            }
        };
    }

    public static boolean a(String str, String str2, xx5 xx5Var) {
        xx5Var.a();
        ULocale uLocale = xx5Var.a;
        String[] availableNames = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals("search")) {
                return false;
            }
            availableNames = android.icu.text.Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals(DownloadCommon.DOWNLOAD_REPORT_CANCEL)) {
            availableNames = Calendar.getKeywordValuesForLocale(DownloadCommon.DOWNLOAD_REPORT_CANCEL, uLocale, false);
        } else if (str.equals("nu")) {
            availableNames = NumberingSystem.getAvailableNames();
        }
        if (availableNames.length == 0) {
            return true;
        }
        return Arrays.asList(availableNames).contains(str2);
    }

    public static String b(String str) {
        Map map = c;
        return !((HashMap) map).containsKey(str) ? str : (String) ((HashMap) map).get(str);
    }

    public static Object c(Object obj, String str) {
        if (str.equals(DownloadCommon.DOWNLOAD_REPORT_CANCEL) && (obj instanceof String)) {
            String str2 = (String) obj;
            HashMap map = (HashMap) d;
            return !map.containsKey(str2) ? str2 : (String) map.get(str2);
        }
        if (str.equals("nu") && (obj instanceof String)) {
            String str3 = (String) obj;
            HashMap map2 = (HashMap) e;
            return !map2.containsKey(str3) ? str3 : (String) map2.get(str3);
        }
        if (str.equals("co") && (obj instanceof String)) {
            return b((String) obj);
        }
        if (str.equals("kn") && (obj instanceof String) && obj.equals("yes")) {
            return "true";
        }
        return ((str.equals("kn") || str.equals("kf")) && (obj instanceof String) && obj.equals("no")) ? TJAdUnitConstants.String.FALSE : obj;
    }
}
