package defpackage;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qrb {
    public static final Pattern a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    public static final Pattern b = Pattern.compile("(\\S+?):(\\S+)");
    public static final Map c;
    public static final Map d;

    static {
        HashMap map = new HashMap();
        dv9.q(255, 255, 255, map, "white");
        dv9.q(0, 255, 0, map, "lime");
        dv9.q(0, 255, 255, map, "cyan");
        dv9.q(255, 0, 0, map, "red");
        dv9.q(255, 255, 0, map, "yellow");
        dv9.q(255, 0, 255, map, "magenta");
        dv9.q(0, 0, 255, map, "blue");
        dv9.q(0, 0, 0, map, "black");
        c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        dv9.q(255, 255, 255, map2, "bg_white");
        dv9.q(0, 255, 0, map2, "bg_lime");
        dv9.q(0, 255, 255, map2, "bg_cyan");
        dv9.q(255, 0, 0, map2, "bg_red");
        dv9.q(255, 255, 0, map2, "bg_yellow");
        dv9.q(255, 0, 255, map2, "bg_magenta");
        dv9.q(0, 0, 255, map2, "bg_blue");
        dv9.q(0, 0, 0, map2, "bg_black");
        d = Collections.unmodifiableMap(map2);
    }

    public static void a(String str, lrb lrbVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i2;
        int i3;
        int i4;
        int i5 = lrbVar.b;
        int length = spannableStringBuilder.length();
        String str2 = lrbVar.a;
        str2.getClass();
        int i6 = -1;
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                k5c.o(1, spannableStringBuilder, i5, length, 33);
                break;
            case "c":
                for (String str3 : lrbVar.d) {
                    Map map = c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i5, length, 33);
                    } else {
                        Map map2 = d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i5, length, 33);
                        }
                    }
                }
                break;
            case "i":
                k5c.o(2, spannableStringBuilder, i5, length, 33);
                break;
            case "u":
                lhc.b(spannableStringBuilder, i5, length, 33);
                break;
            case "ruby":
                int iC = c(list2, str, lrbVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, jrb.c);
                int i7 = lrbVar.b;
                int i8 = 0;
                int length2 = 0;
                while (i8 < arrayList.size()) {
                    if ("rt".equals(((jrb) arrayList.get(i8)).a.a)) {
                        jrb jrbVar = (jrb) arrayList.get(i8);
                        int iC2 = c(list2, str, jrbVar.a);
                        if (iC2 == i6) {
                            iC2 = iC != i6 ? iC : 1;
                        }
                        int i9 = jrbVar.a.b - length2;
                        int i10 = jrbVar.b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i9, i10);
                        spannableStringBuilder.delete(i9, i10);
                        spannableStringBuilder.setSpan(new c29(charSequenceSubSequence.toString(), iC2), i7, i9, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i7 = i9;
                    }
                    i8++;
                    i6 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, lrbVar);
        for (int i11 = 0; i11 < arrayListB.size(); i11++) {
            frb frbVar = ((nrb) arrayListB.get(i11)).b;
            int i12 = frbVar.l;
            if (i12 == -1 && frbVar.m == -1) {
                i2 = -1;
            } else {
                i2 = (frbVar.m == 1 ? (char) 2 : (char) 0) | (i12 == 1 ? (char) 1 : (char) 0);
            }
            if (i2 != -1) {
                int i13 = frbVar.l;
                if (i13 == -1 && frbVar.m == -1) {
                    i4 = -1;
                    i3 = 1;
                } else {
                    i3 = 1;
                    i4 = (i13 == 1 ? 1 : 0) | (frbVar.m == 1 ? 2 : 0);
                }
                d94.c(spannableStringBuilder, new StyleSpan(i4), i5, length);
            } else {
                i3 = 1;
            }
            if (frbVar.j == i3) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i5, length, 33);
            }
            if (frbVar.k == i3) {
                lhc.b(spannableStringBuilder, i5, length, 33);
            }
            if (frbVar.g) {
                if (!frbVar.g) {
                    j2b.h("Font color not defined");
                    return;
                }
                d94.c(spannableStringBuilder, new ForegroundColorSpan(frbVar.f), i5, length);
            }
            if (frbVar.f2793i) {
                if (!frbVar.f2793i) {
                    j2b.h("Background color not defined.");
                    return;
                }
                d94.c(spannableStringBuilder, new BackgroundColorSpan(frbVar.f2792h), i5, length);
            }
            if (frbVar.e != null) {
                d94.c(spannableStringBuilder, new TypefaceSpan(frbVar.e), i5, length);
            }
            int i14 = frbVar.n;
            if (i14 == 1) {
                d94.c(spannableStringBuilder, new AbsoluteSizeSpan((int) frbVar.o, true), i5, length);
            } else if (i14 == 2) {
                d94.c(spannableStringBuilder, new RelativeSizeSpan(frbVar.o), i5, length);
            } else if (i14 == 3) {
                d94.c(spannableStringBuilder, new RelativeSizeSpan(frbVar.o / 100.0f), i5, length);
            }
            if (frbVar.q) {
                spannableStringBuilder.setSpan(new yk4(), i5, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static ArrayList b(List list, String str, lrb lrbVar) {
        ?? r4;
        int size;
        boolean zIsEmpty;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            frb frbVar = (frb) list.get(i2);
            String str2 = lrbVar.a;
            Set set = lrbVar.d;
            String str3 = lrbVar.c;
            if (frbVar.a.isEmpty() && frbVar.b.isEmpty() && frbVar.c.isEmpty() && frbVar.d.isEmpty()) {
                zIsEmpty = TextUtils.isEmpty(str2);
            } else {
                int iA = frb.a(frb.a(frb.a(0, frbVar.a, str, 1073741824), frbVar.b, str2, 2), frbVar.d, str3, 4);
                if (iA == -1 || !set.containsAll(frbVar.c)) {
                    r4 = 0;
                } else {
                    size = iA + (frbVar.c.size() * 4);
                }
            }
            if (r4 > 0) {
                r4 = size;
                r4 = zIsEmpty;
                arrayList.add(new nrb(r4, frbVar));
            } else {
                r4 = size;
                r4 = zIsEmpty;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List list, String str, lrb lrbVar) {
        ArrayList arrayListB = b(list, str, lrbVar);
        for (int i2 = 0; i2 < arrayListB.size(); i2++) {
            int i3 = ((nrb) arrayListB.get(i2)).b.p;
            if (i3 != -1) {
                return i3;
            }
        }
        return -1;
    }

    public static hrb d(String str, Matcher matcher, hl7 hl7Var, ArrayList arrayList) {
        orb orbVar = new orb();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            orbVar.a = urb.b(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            orbVar.b = urb.b(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, orbVar);
            StringBuilder sb = new StringBuilder();
            String strE = hl7Var.e();
            while (!TextUtils.isEmpty(strE)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strE.trim());
                strE = hl7Var.e();
            }
            orbVar.c = f(str, sb.toString(), arrayList);
            return new hrb(orbVar.b().a(), orbVar.a, orbVar.b);
        } catch (NumberFormatException unused) {
            matcher.group();
            hw6.u0();
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, orb orbVar) {
        Matcher matcher = b.matcher(str);
        while (matcher.find()) {
            int i2 = 1;
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, orbVar);
                } else {
                    if ("align".equals(strGroup)) {
                        switch (strGroup2) {
                            case "center":
                            case "middle":
                                i2 = 2;
                                break;
                            case "end":
                                i2 = 3;
                                break;
                            case "left":
                                i2 = 4;
                                break;
                            case "right":
                                i2 = 5;
                                break;
                            case "start":
                                break;
                            default:
                                "Invalid alignment value: ".concat(strGroup2);
                                hw6.u0();
                                i2 = 2;
                                break;
                        }
                        orbVar.d = i2;
                    } else if (RequestParameters.POSITION.equals(strGroup)) {
                        int iIndexOf = strGroup2.indexOf(44);
                        if (iIndexOf != -1) {
                            String strSubstring = strGroup2.substring(iIndexOf + 1);
                            switch (strSubstring) {
                                case "line-left":
                                case "start":
                                    i2 = 0;
                                    break;
                                case "center":
                                case "middle":
                                    break;
                                case "line-right":
                                case "end":
                                    i2 = 2;
                                    break;
                                default:
                                    "Invalid anchor value: ".concat(strSubstring);
                                    hw6.u0();
                                    i2 = Integer.MIN_VALUE;
                                    break;
                            }
                            orbVar.f3838i = i2;
                            strGroup2 = strGroup2.substring(0, iIndexOf);
                        }
                        orbVar.f3837h = urb.a(strGroup2);
                    } else if (TJAdUnitConstants.String.SIZE.equals(strGroup)) {
                        orbVar.j = urb.a(strGroup2);
                    } else if ("vertical".equals(strGroup)) {
                        if (strGroup2.equals("lr")) {
                            i2 = 2;
                        } else if (!strGroup2.equals("rl")) {
                            "Invalid 'vertical' value: ".concat(strGroup2);
                            hw6.u0();
                            i2 = Integer.MIN_VALUE;
                        }
                        orbVar.k = i2;
                    } else {
                        hw6.u0();
                    }
                }
            } catch (NumberFormatException unused) {
                matcher.group();
                hw6.u0();
            }
        }
    }

    public static SpannedString f(String str, String str2, List list) {
        char c2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            String strTrim = "";
            if (i2 >= str2.length()) {
                break;
            }
            char cCharAt = str2.charAt(i2);
            if (cCharAt == '&') {
                i2++;
                int iIndexOf = str2.indexOf(59, i2);
                int iIndexOf2 = str2.indexOf(32, i2);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    switch (str2.substring(i2, iIndexOf)) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            hw6.u0();
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i2 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i2++;
            } else {
                int length = i2 + 1;
                if (length < str2.length()) {
                    boolean z = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i3 = length - 2;
                    boolean z2 = str2.charAt(i3) == '/';
                    int i4 = i2 + (z ? 2 : 1);
                    if (!z2) {
                        i3 = length - 1;
                    }
                    String strSubstring = str2.substring(i4, i3);
                    if (!strSubstring.trim().isEmpty()) {
                        String strTrim2 = strSubstring.trim();
                        jna.d(!strTrim2.isEmpty());
                        int i5 = iya.a;
                        String str3 = strTrim2.split("[ \\.]", 2)[0];
                        str3.getClass();
                        switch (str3) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                if (z) {
                                    while (!arrayDeque.isEmpty()) {
                                        lrb lrbVar = (lrb) arrayDeque.pop();
                                        a(str, lrbVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new jrb(lrbVar, spannableStringBuilder.length()));
                                        }
                                        if (lrbVar.a.equals(str3)) {
                                            break;
                                        }
                                    }
                                    break;
                                } else if (!z2) {
                                    int length2 = spannableStringBuilder.length();
                                    String strTrim3 = strSubstring.trim();
                                    jna.d(!strTrim3.isEmpty());
                                    int iIndexOf4 = strTrim3.indexOf(" ");
                                    if (iIndexOf4 == -1) {
                                        c2 = 0;
                                    } else {
                                        strTrim = strTrim3.substring(iIndexOf4).trim();
                                        c2 = 0;
                                        strTrim3 = strTrim3.substring(0, iIndexOf4);
                                    }
                                    String[] strArrSplit = strTrim3.split("\\.", -1);
                                    String str4 = strArrSplit[c2];
                                    HashSet hashSet = new HashSet();
                                    for (int i6 = 1; i6 < strArrSplit.length; i6++) {
                                        hashSet.add(strArrSplit[i6]);
                                    }
                                    arrayDeque.push(new lrb(str4, length2, strTrim, hashSet));
                                    break;
                                }
                                break;
                        }
                    }
                }
                i2 = length;
            }
        }
        while (!arrayDeque.isEmpty()) {
            a(str, (lrb) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        a(str, new lrb("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static void g(String str, orb orbVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            int i2 = 2;
            switch (strSubstring) {
                case "center":
                case "middle":
                    i2 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i2 = 0;
                    break;
                default:
                    "Invalid anchor value: ".concat(strSubstring);
                    hw6.u0();
                    i2 = Integer.MIN_VALUE;
                    break;
            }
            orbVar.g = i2;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            orbVar.e = urb.a(str);
            orbVar.f = 0;
        } else {
            orbVar.e = Integer.parseInt(str);
            orbVar.f = 1;
        }
    }
}
