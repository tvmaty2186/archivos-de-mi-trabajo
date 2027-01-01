package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class et9 implements z1a {
    public static final Pattern g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean a;
    public final dt9 b;
    public LinkedHashMap d;
    public float e = -3.4028235E38f;
    public float f = -3.4028235E38f;
    public final gl7 c = new gl7();

    public et9(List list) {
        if (list == null || list.isEmpty()) {
            this.a = false;
            this.b = null;
            return;
        }
        this.a = true;
        String strP = jya.p((byte[]) list.get(0));
        bxb.h(strP.startsWith("Format:"));
        dt9 dt9VarB = dt9.b(strP);
        dt9VarB.getClass();
        this.b = dt9VarB;
        b(new gl7((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i2;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i2 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i2 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i2, Long.valueOf(j));
        arrayList2.add(i2, i2 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i2 - 1)));
        return i2;
    }

    public static long c(String str) {
        Matcher matcher = g.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        String strGroup = matcher.group(1);
        int i2 = jya.a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02c4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(gl7 gl7Var, Charset charset) {
        int i2;
        it9 it9Var;
        while (true) {
            String strH = gl7Var.h(charset);
            if (strH == null) {
                return;
            }
            int i3 = 2;
            int i4 = 0;
            char c = '[';
            if ("[Script Info]".equalsIgnoreCase(strH)) {
                while (true) {
                    String strH2 = gl7Var.h(charset);
                    if (strH2 == null || (gl7Var.a() != 0 && gl7Var.c(charset) == '[')) {
                        break;
                    }
                    String[] strArrSplit = strH2.split(":");
                    if (strArrSplit.length == 2) {
                        String strD0 = ofa.d0(strArrSplit[0].trim());
                        strD0.getClass();
                        if (strD0.equals("playresx")) {
                            this.e = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strD0.equals("playresy")) {
                            try {
                                this.f = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strH)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    ft9 ft9Var = null;
                    while (true) {
                        String strH3 = gl7Var.h(charset);
                        if (strH3 != null && (gl7Var.a() == 0 || gl7Var.c(charset) != c)) {
                            int i5 = -1;
                            if (strH3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strH3.substring(7), ",");
                                int i6 = -1;
                                int i7 = -1;
                                int i8 = -1;
                                int i9 = -1;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                int i13 = -1;
                                int i14 = -1;
                                int i15 = -1;
                                for (int i16 = i4; i16 < strArrSplit2.length; i16++) {
                                    String strD1 = ofa.d0(strArrSplit2[i16].trim());
                                    strD1.getClass();
                                    switch (strD1.hashCode()) {
                                        case -1178781136:
                                            i2 = strD1.equals(TtmlNode.ITALIC) ? i4 : -1;
                                            break;
                                        case -1026963764:
                                            i2 = strD1.equals(TtmlNode.UNDERLINE) ? 1 : -1;
                                            break;
                                        case -192095652:
                                            i2 = strD1.equals("strikeout") ? i3 : -1;
                                            break;
                                        case -70925746:
                                            i2 = strD1.equals("primarycolour") ? 3 : -1;
                                            break;
                                        case 3029637:
                                            i2 = strD1.equals(TtmlNode.BOLD) ? 4 : -1;
                                            break;
                                        case 3373707:
                                            i2 = strD1.equals("name") ? 5 : -1;
                                            break;
                                        case 366554320:
                                            i2 = strD1.equals("fontsize") ? 6 : -1;
                                            break;
                                        case 767321349:
                                            i2 = strD1.equals("borderstyle") ? 7 : -1;
                                            break;
                                        case 1767875043:
                                            i2 = strD1.equals("alignment") ? 8 : -1;
                                            break;
                                        case 1988365454:
                                            i2 = strD1.equals("outlinecolour") ? 9 : -1;
                                            break;
                                        default:
                                            i2 = -1;
                                            break;
                                    }
                                    switch (i2) {
                                        case 0:
                                            i12 = i16;
                                            break;
                                        case 1:
                                            i13 = i16;
                                            break;
                                        case 2:
                                            i14 = i16;
                                            break;
                                        case 3:
                                            i8 = i16;
                                            break;
                                        case 4:
                                            i11 = i16;
                                            break;
                                        case 5:
                                            i6 = i16;
                                            break;
                                        case 6:
                                            i10 = i16;
                                            break;
                                        case 7:
                                            i15 = i16;
                                            break;
                                        case 8:
                                            i7 = i16;
                                            break;
                                        case 9:
                                            i9 = i16;
                                            break;
                                    }
                                }
                                if (i6 != -1) {
                                    ft9Var = new ft9(i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, strArrSplit2.length);
                                }
                            } else {
                                if (strH3.startsWith("Style:")) {
                                    if (ft9Var == null) {
                                        te6.J0("Skipping 'Style:' line before 'Format:' line: ".concat(strH3));
                                    } else {
                                        bxb.h(strH3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strH3.substring(6), ",");
                                        int length = strArrSplit3.length;
                                        int i17 = ft9Var.k;
                                        if (length != i17) {
                                            int length2 = strArrSplit3.length;
                                            int i18 = jya.a;
                                            Locale locale = Locale.US;
                                            StringBuilder sbM = jl5.m(i17, length2, "Skipping malformed 'Style:' line (expected ", " values, found ", "): '");
                                            sbM.append(strH3);
                                            sbM.append("'");
                                            te6.J0(sbM.toString());
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[ft9Var.a].trim();
                                                int i19 = ft9Var.b;
                                                int iA = i19 != -1 ? it9.a(strArrSplit3[i19].trim()) : -1;
                                                int i20 = ft9Var.c;
                                                Integer numC = i20 != -1 ? it9.c(strArrSplit3[i20].trim()) : null;
                                                int i21 = ft9Var.d;
                                                Integer numC2 = i21 != -1 ? it9.c(strArrSplit3[i21].trim()) : null;
                                                int i22 = ft9Var.e;
                                                float f = -3.4028235E38f;
                                                if (i22 != -1) {
                                                    String strTrim2 = strArrSplit3[i22].trim();
                                                    try {
                                                        f = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e) {
                                                        te6.K0("Failed to parse font size: '" + strTrim2 + "'", e);
                                                    }
                                                }
                                                float f2 = f;
                                                int i23 = ft9Var.f;
                                                boolean z = i23 != -1 && it9.b(strArrSplit3[i23].trim());
                                                int i24 = ft9Var.g;
                                                boolean z2 = i24 != -1 && it9.b(strArrSplit3[i24].trim());
                                                int i25 = ft9Var.f2798h;
                                                boolean z3 = i25 != -1 && it9.b(strArrSplit3[i25].trim());
                                                int i26 = ft9Var.f2799i;
                                                boolean z4 = i26 != -1 && it9.b(strArrSplit3[i26].trim());
                                                int i27 = ft9Var.j;
                                                if (i27 != -1) {
                                                    String strTrim3 = strArrSplit3[i27].trim();
                                                    try {
                                                        int i28 = Integer.parseInt(strTrim3.trim());
                                                        if (i28 == 1 || i28 == 3) {
                                                            i5 = i28;
                                                        } else {
                                                            te6.J0("Ignoring unknown BorderStyle: " + strTrim3);
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                }
                                                it9Var = new it9(strTrim, iA, numC, numC2, f2, z, z2, z3, z4, i5);
                                            } catch (RuntimeException e2) {
                                                te6.K0("Skipping malformed 'Style:' line: '" + strH3 + "'", e2);
                                                it9Var = null;
                                            }
                                            if (it9Var != null) {
                                                linkedHashMap.put(it9Var.a, it9Var);
                                            }
                                        }
                                        it9Var = null;
                                        if (it9Var != null) {
                                            linkedHashMap.put(it9Var.a, it9Var);
                                        }
                                    }
                                }
                                i3 = 2;
                                i4 = 0;
                                c = '[';
                            }
                        }
                    }
                }
                this.d = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strH)) {
                te6.k0("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strH)) {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.z1a
    public final void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        Charset charset;
        long j;
        SpannableString spannableString;
        int i4;
        float f;
        int i5;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i6;
        int i7;
        int i8;
        float f2;
        float f3;
        float f4;
        int i9;
        int i10;
        float f5;
        int i11;
        float f6;
        int i12;
        int i13;
        int iA;
        int i14;
        et9 et9Var = this;
        long j2 = y1aVar.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        gl7 gl7Var = et9Var.c;
        gl7Var.D(bArr, i2 + i3);
        gl7Var.F(i2);
        Charset charsetB = gl7Var.B();
        if (charsetB == null) {
            charsetB = StandardCharsets.UTF_8;
        }
        boolean z = et9Var.a;
        if (!z) {
            et9Var.b(gl7Var, charsetB);
        }
        dt9 dt9VarB = z ? et9Var.b : null;
        while (true) {
            String strH = gl7Var.h(charsetB);
            if (strH == null) {
                break;
            }
            if (strH.startsWith("Format:")) {
                dt9VarB = dt9.b(strH);
            } else {
                if (strH.startsWith("Dialogue:")) {
                    if (dt9VarB == null) {
                        te6.J0("Skipping dialogue line before complete format: ".concat(strH));
                    } else {
                        int i15 = dt9VarB.e;
                        bxb.h(strH.startsWith("Dialogue:"));
                        String[] strArrSplit = strH.substring(9).split(",", i15);
                        if (strArrSplit.length != i15) {
                            te6.J0("Skipping dialogue line with fewer columns than format: ".concat(strH));
                        } else {
                            long jC = c(strArrSplit[dt9VarB.a]);
                            if (jC == C.TIME_UNSET) {
                                te6.J0("Skipping invalid timing: ".concat(strH));
                            } else {
                                j = j2;
                                long jC2 = c(strArrSplit[dt9VarB.b]);
                                if (jC2 == C.TIME_UNSET || jC2 <= jC) {
                                    charset = charsetB;
                                    dt9VarB = dt9VarB;
                                    gl7Var = gl7Var;
                                    te6.J0("Skipping invalid timing: ".concat(strH));
                                } else {
                                    LinkedHashMap linkedHashMap = et9Var.d;
                                    it9 it9Var = (linkedHashMap == null || (i14 = dt9VarB.c) == -1) ? null : (it9) linkedHashMap.get(strArrSplit[i14].trim());
                                    String str = strArrSplit[dt9VarB.d];
                                    Matcher matcher = gt9.a.matcher(str);
                                    int i16 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        Charset charset2 = charsetB;
                                        String strGroup = matcher.group(1);
                                        Matcher matcher2 = matcher;
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = gt9.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        try {
                                            Matcher matcher3 = gt9.d.matcher(strGroup);
                                            if (matcher3.find()) {
                                                String strGroup2 = matcher3.group(1);
                                                strGroup2.getClass();
                                                iA = it9.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i16 = iA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        matcher = matcher2;
                                        charsetB = charset2;
                                    }
                                    charset = charsetB;
                                    String strReplace = gt9.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f7 = et9Var.e;
                                    float f8 = et9Var.f;
                                    SpannableString spannableString2 = new SpannableString(strReplace);
                                    if (it9Var != null) {
                                        boolean z2 = it9Var.g;
                                        Integer num = it9Var.d;
                                        Integer num2 = it9Var.c;
                                        if (num2 != null) {
                                            i9 = 33;
                                            i10 = 0;
                                            spannableString2.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString2.length(), 33);
                                        } else {
                                            i9 = 33;
                                            i10 = 0;
                                        }
                                        if (it9Var.j == 3 && num != null) {
                                            spannableString2.setSpan(new BackgroundColorSpan(num.intValue()), i10, spannableString2.length(), i9);
                                        }
                                        float f9 = it9Var.e;
                                        if (f9 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                            f5 = -3.4028235E38f;
                                            i11 = Integer.MIN_VALUE;
                                        } else {
                                            f5 = f9 / f8;
                                            i11 = 1;
                                        }
                                        boolean z3 = it9Var.f;
                                        if (z3 && z2) {
                                            f6 = f5;
                                            i12 = i11;
                                            i13 = 33;
                                            i4 = 0;
                                            spannableString2.setSpan(new StyleSpan(3), 0, spannableString2.length(), 33);
                                            spannableString = spannableString2;
                                        } else {
                                            f6 = f5;
                                            i12 = i11;
                                            i13 = 33;
                                            i4 = 0;
                                            if (z3) {
                                                spannableString = spannableString2;
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else {
                                                spannableString = spannableString2;
                                                if (z2) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            }
                                        }
                                        if (it9Var.f3324h) {
                                            spannableString.setSpan(new UnderlineSpan(), i4, spannableString.length(), i13);
                                        }
                                        if (it9Var.f3325i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i4, spannableString.length(), i13);
                                        }
                                        f = f6;
                                        i5 = i12;
                                    } else {
                                        dt9VarB = dt9VarB;
                                        gl7Var = gl7Var;
                                        spannableString = spannableString2;
                                        i4 = 0;
                                        f = -3.4028235E38f;
                                        i5 = Integer.MIN_VALUE;
                                    }
                                    if (i16 == -1) {
                                        i16 = it9Var != null ? it9Var.b : -1;
                                    }
                                    switch (i16) {
                                        case 0:
                                        default:
                                            ij6.t(i16, "Unknown alignment: ");
                                        case -1:
                                            alignment2 = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            alignment2 = alignment;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            alignment2 = alignment;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            alignment2 = alignment;
                                            break;
                                    }
                                    int i17 = Integer.MIN_VALUE;
                                    switch (i16) {
                                        case 0:
                                        default:
                                            ij6.t(i16, "Unknown alignment: ");
                                        case -1:
                                            i6 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i6 = i4;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i6 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i6 = 2;
                                            break;
                                    }
                                    switch (i16) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            ij6.t(i16, "Unknown alignment: ");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i17 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i17 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i17 = i4;
                                            break;
                                    }
                                    if (pointF == null || f8 == -3.4028235E38f || f7 == -3.4028235E38f) {
                                        float f10 = 0.95f;
                                        if (i6 != 0) {
                                            i8 = 1;
                                            if (i6 != 1) {
                                                i7 = 2;
                                                f2 = i6 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i7 = 2;
                                                f2 = 0.5f;
                                            }
                                        } else {
                                            i7 = 2;
                                            i8 = 1;
                                            f2 = 0.05f;
                                        }
                                        if (i17 == 0) {
                                            f10 = 0.05f;
                                        } else if (i17 == i8) {
                                            f10 = 0.5f;
                                        } else if (i17 != i7) {
                                            f10 = -3.4028235E38f;
                                        }
                                        f3 = f10;
                                        f4 = f2;
                                    } else {
                                        float f11 = pointF.x / f7;
                                        f3 = pointF.y / f8;
                                        f4 = f11;
                                    }
                                    ax1 ax1Var = new ax1(spannableString, alignment2, null, null, f3, i4, i17, f4, i6, i5, f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                                    int iA2 = a(jC2, arrayList2, arrayList);
                                    for (int iA3 = a(jC, arrayList2, arrayList); iA3 < iA2; iA3++) {
                                        ((List) arrayList.get(iA3)).add(ax1Var);
                                    }
                                }
                            }
                        }
                    }
                    charset = charsetB;
                    j = j2;
                    dt9VarB = dt9VarB;
                    gl7Var = gl7Var;
                } else {
                    charset = charsetB;
                    j = j2;
                    dt9VarB = dt9VarB;
                    gl7Var = gl7Var;
                }
                et9Var = this;
                charsetB = charset;
                j2 = j;
                dt9VarB = dt9VarB;
                gl7Var = gl7Var;
            }
        }
        long j3 = j2;
        ArrayList arrayList3 = (j3 == C.TIME_UNSET || !y1aVar.a) ? null : new ArrayList();
        int i18 = 0;
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            List list = (List) arrayList.get(i19);
            if (!list.isEmpty() || i19 == 0) {
                if (i19 == arrayList.size() - 1) {
                    g0.e();
                    return;
                }
                long jLongValue = ((Long) arrayList2.get(i19)).longValue();
                long jLongValue2 = ((Long) arrayList2.get(i19 + 1)).longValue() - ((Long) arrayList2.get(i19)).longValue();
                if (j3 == C.TIME_UNSET || jLongValue >= j3) {
                    xo1Var.accept(new gx1(list, jLongValue, jLongValue2));
                } else if (arrayList3 != null) {
                    arrayList3.add(new gx1(list, jLongValue, jLongValue2));
                }
            }
        }
        if (arrayList3 != null) {
            int size = arrayList3.size();
            while (i18 < size) {
                Object obj = arrayList3.get(i18);
                i18++;
                xo1Var.accept((gx1) obj);
            }
        }
    }

    @Override // defpackage.z1a
    public final int q() {
        return 1;
    }
}
