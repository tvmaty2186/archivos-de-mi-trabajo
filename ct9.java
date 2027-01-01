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
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ct9 extends vl9 {
    public static final Pattern r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean m;
    public final dt9 n;
    public LinkedHashMap o;
    public float p = -3.4028235E38f;
    public float q = -3.4028235E38f;

    public ct9(List list) {
        if (list == null || list.isEmpty()) {
            this.m = false;
            this.n = null;
            return;
        }
        this.m = true;
        byte[] bArr = (byte[]) list.get(0);
        int i2 = iya.a;
        String str = new String(bArr, w51.c);
        jna.d(str.startsWith("Format:"));
        dt9 dt9VarC = dt9.c(str);
        dt9VarC.getClass();
        this.n = dt9VarC;
        f(new hl7((byte[]) list.get(1)));
    }

    public static int e(long j, ArrayList arrayList, ArrayList arrayList2) {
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

    public static long g(String str) {
        Matcher matcher = r.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        String strGroup = matcher.group(1);
        int i2 = iya.a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    @Override // defpackage.vl9
    public final l1a b(byte[] bArr, int i2, boolean z) {
        int i3;
        float f;
        int i4;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i5;
        int i6;
        int i7;
        float f2;
        float f3;
        float f4;
        int i8;
        int i9;
        float f5;
        int i10;
        float f6;
        int i11;
        int i12;
        int iA;
        int i13;
        ct9 ct9Var = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        hl7 hl7Var = new hl7(bArr, i2);
        boolean z2 = ct9Var.m;
        if (!z2) {
            ct9Var.f(hl7Var);
        }
        dt9 dt9VarC = z2 ? ct9Var.n : null;
        while (true) {
            String strE = hl7Var.e();
            if (strE == null) {
                return new ee6(21, arrayList, arrayList2);
            }
            if (strE.startsWith("Format:")) {
                dt9VarC = dt9.c(strE);
            } else {
                if (strE.startsWith("Dialogue:")) {
                    if (dt9VarC == null) {
                        "Skipping dialogue line before complete format: ".concat(strE);
                        hw6.u0();
                    } else {
                        int i14 = dt9VarC.e;
                        jna.d(strE.startsWith("Dialogue:"));
                        String[] strArrSplit = strE.substring(9).split(",", i14);
                        if (strArrSplit.length != i14) {
                            "Skipping dialogue line with fewer columns than format: ".concat(strE);
                            hw6.u0();
                        } else {
                            long jG = g(strArrSplit[dt9VarC.a]);
                            if (jG == C.TIME_UNSET) {
                                "Skipping invalid timing: ".concat(strE);
                                hw6.u0();
                            } else {
                                long jG2 = g(strArrSplit[dt9VarC.b]);
                                if (jG2 == C.TIME_UNSET) {
                                    "Skipping invalid timing: ".concat(strE);
                                    hw6.u0();
                                } else {
                                    LinkedHashMap linkedHashMap = ct9Var.o;
                                    jt9 jt9Var = (linkedHashMap == null || (i13 = dt9VarC.c) == -1) ? null : (jt9) linkedHashMap.get(strArrSplit[i13].trim());
                                    String str = strArrSplit[dt9VarC.d];
                                    Matcher matcher = ht9.a.matcher(str);
                                    int i15 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        String strGroup = matcher.group(1);
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = ht9.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        try {
                                            Matcher matcher2 = ht9.d.matcher(strGroup);
                                            if (matcher2.find()) {
                                                String strGroup2 = matcher2.group(1);
                                                strGroup2.getClass();
                                                iA = jt9.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i15 = iA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                    }
                                    String strReplace = ht9.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f7 = ct9Var.p;
                                    float f8 = ct9Var.q;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    float f9 = -3.4028235E38f;
                                    if (jt9Var != null) {
                                        boolean z3 = jt9Var.g;
                                        Integer num = jt9Var.d;
                                        Integer num2 = jt9Var.c;
                                        if (num2 != null) {
                                            i8 = 33;
                                            i9 = 0;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            i8 = 33;
                                            i9 = 0;
                                        }
                                        if (jt9Var.j == 3 && num != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i9, spannableString.length(), i8);
                                        }
                                        float f10 = jt9Var.e;
                                        if (f10 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                            f5 = -3.4028235E38f;
                                            i10 = Integer.MIN_VALUE;
                                        } else {
                                            f5 = f10 / f8;
                                            i10 = 1;
                                        }
                                        boolean z4 = jt9Var.f;
                                        if (z4 && z3) {
                                            f6 = f5;
                                            i11 = i10;
                                            i12 = 33;
                                            i3 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            f6 = f5;
                                            i11 = i10;
                                            i12 = 33;
                                            i3 = 0;
                                            if (z4) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z3) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (jt9Var.f3424h) {
                                            spannableString.setSpan(new UnderlineSpan(), i3, spannableString.length(), i12);
                                        }
                                        if (jt9Var.f3425i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i3, spannableString.length(), i12);
                                        }
                                        f = f6;
                                        i4 = i11;
                                    } else {
                                        hl7Var = hl7Var;
                                        dt9VarC = dt9VarC;
                                        i3 = 0;
                                        f = -3.4028235E38f;
                                        i4 = Integer.MIN_VALUE;
                                    }
                                    int i16 = -1;
                                    if (i15 != -1) {
                                        i16 = i15;
                                    } else if (jt9Var != null) {
                                        i16 = jt9Var.b;
                                    }
                                    switch (i16) {
                                        case 0:
                                        default:
                                            hw6.u0();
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
                                            hw6.u0();
                                        case -1:
                                            i5 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i5 = i3;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i5 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i5 = 2;
                                            break;
                                    }
                                    switch (i16) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            hw6.u0();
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
                                            i17 = i3;
                                            break;
                                    }
                                    if (pointF == null || f8 == -3.4028235E38f || f7 == -3.4028235E38f) {
                                        if (i5 != 0) {
                                            i6 = 1;
                                            if (i5 != 1) {
                                                i7 = 2;
                                                f2 = i5 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i7 = 2;
                                                f2 = 0.5f;
                                            }
                                        } else {
                                            i6 = 1;
                                            i7 = 2;
                                            f2 = 0.05f;
                                        }
                                        if (i17 == 0) {
                                            f9 = 0.05f;
                                        } else if (i17 == i6) {
                                            f9 = 0.5f;
                                        } else if (i17 == i7) {
                                            f9 = 0.95f;
                                        }
                                        f3 = f2;
                                        f4 = f9;
                                    } else {
                                        f3 = pointF.x / f7;
                                        f4 = pointF.y / f8;
                                    }
                                    bx1 bx1Var = new bx1(spannableString, alignment2, null, null, f4, i3, i17, f3, i5, i4, f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                                    int iE = e(jG2, arrayList2, arrayList);
                                    for (int iE2 = e(jG, arrayList2, arrayList); iE2 < iE; iE2++) {
                                        ((List) arrayList.get(iE2)).add(bx1Var);
                                    }
                                }
                            }
                        }
                    }
                    hl7Var = hl7Var;
                    dt9VarC = dt9VarC;
                } else {
                    hl7Var = hl7Var;
                    dt9VarC = dt9VarC;
                }
                ct9Var = this;
                hl7Var = hl7Var;
                dt9VarC = dt9VarC;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f(hl7 hl7Var) {
        int i2;
        jt9 jt9Var;
        while (true) {
            String strE = hl7Var.e();
            if (strE == null) {
                return;
            }
            int i3 = 2;
            int i4 = 0;
            char c = '[';
            if ("[Script Info]".equalsIgnoreCase(strE)) {
                while (true) {
                    String strE2 = hl7Var.e();
                    if (strE2 == null || (hl7Var.a() != 0 && (hl7Var.a[hl7Var.b] & 255) == 91)) {
                        break;
                    }
                    String[] strArrSplit = strE2.split(":");
                    if (strArrSplit.length == 2) {
                        String strD0 = ofa.d0(strArrSplit[0].trim());
                        strD0.getClass();
                        if (strD0.equals("playresx")) {
                            this.p = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strD0.equals("playresy")) {
                            try {
                                this.q = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strE)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    ft9 ft9Var = null;
                    while (true) {
                        String strE3 = hl7Var.e();
                        if (strE3 != null && (hl7Var.a() == 0 || (hl7Var.a[hl7Var.b] & 255) != c)) {
                            int i5 = -1;
                            if (strE3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strE3.substring(7), ",");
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
                                if (strE3.startsWith("Style:")) {
                                    if (ft9Var == null) {
                                        "Skipping 'Style:' line before 'Format:' line: ".concat(strE3);
                                        hw6.u0();
                                    } else {
                                        jna.d(strE3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strE3.substring(6), ",");
                                        if (strArrSplit3.length != ft9Var.k) {
                                            int i17 = iya.a;
                                            Locale locale = Locale.US;
                                            hw6.u0();
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[ft9Var.a].trim();
                                                int i18 = ft9Var.b;
                                                int iA = i18 != -1 ? jt9.a(strArrSplit3[i18].trim()) : -1;
                                                int i19 = ft9Var.c;
                                                Integer numC = i19 != -1 ? jt9.c(strArrSplit3[i19].trim()) : null;
                                                int i20 = ft9Var.d;
                                                Integer numC2 = i20 != -1 ? jt9.c(strArrSplit3[i20].trim()) : null;
                                                int i21 = ft9Var.e;
                                                float f = -3.4028235E38f;
                                                if (i21 != -1) {
                                                    String strTrim2 = strArrSplit3[i21].trim();
                                                    try {
                                                        f = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e) {
                                                        hw6.v0("Failed to parse font size: '" + strTrim2 + "'", e);
                                                    }
                                                }
                                                float f2 = f;
                                                int i22 = ft9Var.f;
                                                boolean z = i22 != -1 && jt9.b(strArrSplit3[i22].trim());
                                                int i23 = ft9Var.g;
                                                boolean z2 = i23 != -1 && jt9.b(strArrSplit3[i23].trim());
                                                int i24 = ft9Var.f2798h;
                                                boolean z3 = i24 != -1 && jt9.b(strArrSplit3[i24].trim());
                                                int i25 = ft9Var.f2799i;
                                                boolean z4 = i25 != -1 && jt9.b(strArrSplit3[i25].trim());
                                                int i26 = ft9Var.j;
                                                if (i26 != -1) {
                                                    try {
                                                        int i27 = Integer.parseInt(strArrSplit3[i26].trim().trim());
                                                        if (i27 == 1 || i27 == 3) {
                                                            i5 = i27;
                                                        } else {
                                                            hw6.u0();
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                }
                                                jt9Var = new jt9(strTrim, iA, numC, numC2, f2, z, z2, z3, z4, i5);
                                            } catch (RuntimeException e2) {
                                                hw6.v0("Skipping malformed 'Style:' line: '" + strE3 + "'", e2);
                                                jt9Var = null;
                                            }
                                            if (jt9Var != null) {
                                                linkedHashMap.put(jt9Var.a, jt9Var);
                                            }
                                        }
                                        jt9Var = null;
                                        if (jt9Var != null) {
                                            linkedHashMap.put(jt9Var.a, jt9Var);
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
                this.o = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strE)) {
                hw6.h0("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strE)) {
                return;
            }
        }
    }
}
