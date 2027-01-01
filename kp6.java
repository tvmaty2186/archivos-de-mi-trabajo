package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class kp6 {
    public static final List a = cd1.i('\"', '\'', '`');
    public static final ib9 b = new ib9(18);
    public static final Set c = oz.Q(new String[]{"close", "expand", "open", "playVideo", "resize", "setOrientationProperties", "setResizeProperties", "useCustomClose", "noFill", "loaded", "AdStarted", "AdStopped", "AdSkipped", "AdSkippableStateChange", "AdVideoStart", "AdVideoFirstQuartile", "AdVideoMidpoint", "AdVideoThirdQuartile", "AdVideoComplete", "AdUserClose", "AdPaused", "AdPlaying", "AdClickThru", "AdLog", "AdError", "createCalendarEvent", "storePicture", "openPrivacySheet"});

    public static final boolean a(int i2) {
        return i2 > -1;
    }

    public static List b(String str) {
        str.getClass();
        List list = a;
        list.getClass();
        if (str.length() == 0) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Pair pair = null;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            int i4 = i3 + 1;
            if (cCharAt == '\\') {
                z = !z;
            } else {
                if (!z) {
                    if (pair == null) {
                        if (list.contains(Character.valueOf(cCharAt))) {
                            pair = new Pair(Character.valueOf(cCharAt), Integer.valueOf(i3));
                        }
                    } else if (cCharAt == ((Character) pair.getFirst()).charValue()) {
                        arrayList.add(new IntRange(((Number) pair.getSecond()).intValue(), i3, 1));
                        pair = null;
                    }
                }
                z = false;
            }
            i2++;
            i3 = i4;
        }
        return arrayList;
    }

    public static final int c(String str, String str2, List list) {
        str.getClass();
        list.getClass();
        if (str.length() == 0 || str2.length() == 0) {
            return -1;
        }
        Pattern patternCompile = Pattern.compile("<" + str2 + "(?=[\\s/>])[^>]*>", 2);
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        while (matcher.find()) {
            int iEnd = matcher.end();
            int i2 = iEnd - 1;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    IntRange intRange = (IntRange) it.next();
                    int i3 = intRange.a;
                    if (i2 > intRange.b || i3 > i2) {
                    }
                }
            }
            return iEnd;
        }
        return -1;
    }
}
