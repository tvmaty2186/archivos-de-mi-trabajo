package defpackage;

import android.text.TextUtils;
import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rrb extends vl9 {
    public final hl7 m = new hl7();
    public final drb n = new drb();

    /* JADX WARN: Code duplicated, block: B:132:0x0259  */
    /* JADX WARN: Code duplicated, block: B:133:0x0264  */
    /* JADX WARN: Code duplicated, block: B:135:0x026d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0277  */
    /* JADX WARN: Code duplicated, block: B:138:0x027f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0287  */
    /* JADX WARN: Code duplicated, block: B:141:0x028b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0293  */
    /* JADX WARN: Code duplicated, block: B:144:0x0299  */
    /* JADX WARN: Code duplicated, block: B:146:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:162:0x02de  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:169:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:171:0x0304  */
    /* JADX WARN: Code duplicated, block: B:172:0x0308  */
    /* JADX WARN: Code duplicated, block: B:174:0x0310  */
    /* JADX WARN: Code duplicated, block: B:176:0x0320  */
    /* JADX WARN: Code duplicated, block: B:177:0x0324  */
    /* JADX WARN: Code duplicated, block: B:180:0x0335  */
    /* JADX WARN: Code duplicated, block: B:183:0x033e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0340  */
    /* JADX WARN: Code duplicated, block: B:187:0x0349  */
    /* JADX WARN: Code duplicated, block: B:188:0x034b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0354  */
    /* JADX WARN: Code duplicated, block: B:195:0x035c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0361  */
    /* JADX WARN: Code duplicated, block: B:197:0x0366  */
    /* JADX WARN: Code duplicated, block: B:199:0x0379  */
    /* JADX WARN: Code duplicated, block: B:219:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:242:0x0358 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v5, types: [l1a] */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.vl9
    public final l1a b(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
        int i3;
        ?? Trim;
        ?? r9;
        ?? Substring;
        ?? r22;
        ?? string;
        Matcher matcher;
        String strGroup;
        byte b;
        int i4;
        boolean z2;
        hrb hrbVarD;
        ?? D;
        rrb rrbVar = this;
        hl7 hl7Var = rrbVar.m;
        hl7Var.y(bArr, i2);
        ArrayList arrayList = new ArrayList();
        try {
            int i5 = urb.a;
            int i6 = hl7Var.b;
            String strE = hl7Var.e();
            ?? r5 = 0;
            if (strE == null || !strE.startsWith("WEBVTT")) {
                hl7Var.A(i6);
                throw ParserException.createForMalformedContainer("Expected WEBVTT. Got " + hl7Var.e(), null);
            }
            while (!TextUtils.isEmpty(hl7Var.e())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z3 = false;
                int i7 = -1;
                int i8 = 0;
                byte b2 = -1;
                while (true) {
                    i3 = 1;
                    if (b2 != -1) {
                        break;
                    }
                    i8 = hl7Var.b;
                    String strE2 = hl7Var.e();
                    if (strE2 == null) {
                        b2 = 0;
                    } else if ("STYLE".equals(strE2)) {
                        b2 = 2;
                    } else {
                        b2 = strE2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                hl7Var.A(i8);
                if (b2 == 0) {
                    return new vrb(arrayList2, 1);
                }
                if (b2 == 1) {
                    while (!TextUtils.isEmpty(hl7Var.e())) {
                    }
                } else if (b2 != 2) {
                    ?? r23 = r5;
                    if (b2 == 3) {
                        Pattern pattern = qrb.a;
                        String strE3 = hl7Var.e();
                        if (strE3 == null) {
                            D = r23;
                        } else {
                            Pattern pattern2 = qrb.a;
                            Matcher matcher2 = pattern2.matcher(strE3);
                            if (matcher2.matches()) {
                                D = qrb.d(r23, matcher2, hl7Var, arrayList);
                            } else {
                                String strE4 = hl7Var.e();
                                if (strE4 == null) {
                                    D = 0;
                                } else {
                                    Matcher matcher3 = pattern2.matcher(strE4);
                                    if (matcher3.matches()) {
                                        hrbVarD = qrb.d(strE3.trim(), matcher3, hl7Var, arrayList);
                                    } else {
                                        D = 0;
                                    }
                                }
                            }
                        }
                        if (D != 0) {
                            D = hrbVarD;
                            arrayList2.add(D);
                        }
                    }
                    D = hrbVarD;
                    rrbVar = this;
                    r5 = 0;
                } else {
                    if (!arrayList2.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    hl7Var.e();
                    drb drbVar = rrbVar.n;
                    hl7 hl7Var2 = drbVar.a;
                    StringBuilder sb = drbVar.b;
                    sb.setLength(0);
                    int i9 = hl7Var.b;
                    while (!TextUtils.isEmpty(hl7Var.e())) {
                    }
                    hl7Var2.y(hl7Var.a, hl7Var.b);
                    hl7Var2.A(i9);
                    ArrayList arrayList3 = new ArrayList();
                    ?? r6 = r5;
                    while (true) {
                        drb.c(hl7Var2);
                        if (hl7Var2.a() >= 5 && "::cue".equals(hl7Var2.o(5, w51.c))) {
                            int i10 = hl7Var2.b;
                            String strB = drb.b(hl7Var2, sb);
                            if (strB == null) {
                                r9 = r6;
                            } else if ("{".equals(strB)) {
                                hl7Var2.A(i10);
                                r9 = "";
                            } else {
                                if ("(".equals(strB)) {
                                    int i11 = hl7Var2.b;
                                    int i12 = hl7Var2.c;
                                    int i13 = z3 ? 1 : 0;
                                    while (i11 < i12 && i13 == 0) {
                                        int i14 = i11 + 1;
                                        i13 = ((char) hl7Var2.a[i11]) == ')' ? i3 : z3 ? 1 : 0;
                                        i11 = i14;
                                    }
                                    Trim = hl7Var2.o((i11 - 1) - hl7Var2.b, w51.c).trim();
                                } else {
                                    Trim = r6;
                                }
                                r9 = Trim;
                                if (!")".equals(drb.b(hl7Var2, sb))) {
                                    r9 = r6;
                                }
                            }
                        } else {
                            r9 = r6;
                        }
                        if (r9 == 0 || !"{".equals(drb.b(hl7Var2, sb))) {
                            break;
                        }
                        frb frbVar = new frb();
                        frbVar.a = "";
                        frbVar.b = "";
                        frbVar.c = Collections.EMPTY_SET;
                        frbVar.d = "";
                        frbVar.e = r6;
                        frbVar.g = z3;
                        frbVar.f2793i = z3;
                        frbVar.j = i7;
                        frbVar.k = i7;
                        frbVar.l = i7;
                        frbVar.m = i7;
                        frbVar.n = i7;
                        frbVar.p = i7;
                        frbVar.q = z3;
                        if ("".equals(r9)) {
                            r22 = r6;
                        } else {
                            int iIndexOf = r9.indexOf(91);
                            if (iIndexOf != i7) {
                                Matcher matcher4 = drb.c.matcher(r9.substring(iIndexOf));
                                if (matcher4.matches()) {
                                    String strGroup2 = matcher4.group(i3);
                                    strGroup2.getClass();
                                    frbVar.d = strGroup2;
                                }
                                Substring = r9.substring(z3 ? 1 : 0, iIndexOf);
                            } else {
                                Substring = r9;
                            }
                            int i15 = iya.a;
                            String[] strArrSplit = Substring.split("\\.", i7);
                            String str = strArrSplit[z3 ? 1 : 0];
                            int iIndexOf2 = str.indexOf(35);
                            if (iIndexOf2 != i7) {
                                frbVar.b = str.substring(z3 ? 1 : 0, iIndexOf2);
                                frbVar.a = str.substring(iIndexOf2 + 1);
                            } else {
                                frbVar.b = str;
                            }
                            int length = strArrSplit.length;
                            r22 = r6;
                            if (length > i3) {
                                int length2 = strArrSplit.length;
                                jna.d(length2 <= strArrSplit.length ? i3 : z3 ? 1 : 0);
                                frbVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i3, length2)));
                                r22 = r6;
                            }
                        }
                        ?? r7 = r22;
                        ?? r10 = z3 ? 1 : 0;
                        while (r10 == 0) {
                            int i16 = hl7Var2.b;
                            String strB2 = drb.b(hl7Var2, sb);
                            ?? r14 = (strB2 == null || "}".equals(strB2)) ? i3 : z3;
                            if (r14 == 0) {
                                hl7Var2.A(i16);
                                drb.c(hl7Var2);
                                String strA = drb.a(hl7Var2, sb);
                                if (!"".equals(strA) && ":".equals(drb.b(hl7Var2, sb))) {
                                    drb.c(hl7Var2);
                                    StringBuilder sb2 = new StringBuilder();
                                    boolean z4 = false;
                                    while (true) {
                                        if (z4) {
                                            string = sb2.toString();
                                            break;
                                        }
                                        int i17 = hl7Var2.b;
                                        boolean z5 = z4;
                                        String strB3 = drb.b(hl7Var2, sb);
                                        if (strB3 == null) {
                                            string = r22;
                                            break;
                                        }
                                        if ("}".equals(strB3) || ";".equals(strB3)) {
                                            hl7Var2.A(i17);
                                            z4 = true;
                                        } else {
                                            sb2.append(strB3);
                                            z4 = z5;
                                        }
                                    }
                                    if (string != 0 && !"".equals(string)) {
                                        int i18 = hl7Var2.b;
                                        String strB4 = drb.b(hl7Var2, sb);
                                        if (";".equals(strB4)) {
                                            if (TtmlNode.ATTR_TTS_COLOR.equals(strA)) {
                                                frbVar.f = td1.a(string, true);
                                                frbVar.g = true;
                                            } else if ("background-color".equals(strA)) {
                                                frbVar.f2792h = td1.a(string, true);
                                                frbVar.f2793i = true;
                                            } else if ("ruby-position".equals(strA)) {
                                                if ("over".equals(string)) {
                                                    frbVar.p = 1;
                                                } else if ("under".equals(string)) {
                                                    frbVar.p = 2;
                                                }
                                            } else if ("text-combine-upright".equals(strA)) {
                                                if ("all".equals(string)) {
                                                    z2 = true;
                                                } else {
                                                    z2 = true;
                                                }
                                                frbVar.q = z2;
                                            } else if ("text-decoration".equals(strA)) {
                                                if (TtmlNode.UNDERLINE.equals(string)) {
                                                    frbVar.k = 1;
                                                }
                                            } else if ("font-family".equals(strA)) {
                                                frbVar.e = ofa.d0(string);
                                            } else if ("font-weight".equals(strA)) {
                                                if (TtmlNode.BOLD.equals(string)) {
                                                    frbVar.l = 1;
                                                }
                                            } else if ("font-style".equals(strA)) {
                                                if (TtmlNode.ITALIC.equals(string)) {
                                                    frbVar.m = 1;
                                                }
                                            } else if ("font-size".equals(strA)) {
                                                matcher = drb.d.matcher(ofa.d0(string));
                                                if (matcher.matches()) {
                                                    strGroup = matcher.group(2);
                                                    strGroup.getClass();
                                                    switch (strGroup.hashCode()) {
                                                        case 37:
                                                            if (!strGroup.equals("%")) {
                                                                b = 0;
                                                            }
                                                            switch (b) {
                                                                case 0:
                                                                    i4 = 1;
                                                                    frbVar.n = 3;
                                                                    break;
                                                                case 1:
                                                                    i4 = 1;
                                                                    frbVar.n = 2;
                                                                    break;
                                                                case 2:
                                                                    i4 = 1;
                                                                    frbVar.n = 1;
                                                                    break;
                                                                default:
                                                                    g0.e();
                                                                    return r22;
                                                            }
                                                            String strGroup3 = matcher.group(i4);
                                                            strGroup3.getClass();
                                                            frbVar.o = Float.parseFloat(strGroup3);
                                                            break;
                                                        case 3240:
                                                            if (!strGroup.equals("em")) {
                                                                b = 1;
                                                            }
                                                            switch (b) {
                                                                case 0:
                                                                    i4 = 1;
                                                                    frbVar.n = 3;
                                                                    break;
                                                                case 1:
                                                                    i4 = 1;
                                                                    frbVar.n = 2;
                                                                    break;
                                                                case 2:
                                                                    i4 = 1;
                                                                    frbVar.n = 1;
                                                                    break;
                                                                default:
                                                                    g0.e();
                                                                    return r22;
                                                            }
                                                            String strGroup4 = matcher.group(i4);
                                                            strGroup4.getClass();
                                                            frbVar.o = Float.parseFloat(strGroup4);
                                                            break;
                                                        case 3592:
                                                            if (!strGroup.equals("px")) {
                                                                b = 2;
                                                            }
                                                            switch (b) {
                                                                case 0:
                                                                    i4 = 1;
                                                                    frbVar.n = 3;
                                                                    break;
                                                                case 1:
                                                                    i4 = 1;
                                                                    frbVar.n = 2;
                                                                    break;
                                                                case 2:
                                                                    i4 = 1;
                                                                    frbVar.n = 1;
                                                                    break;
                                                                default:
                                                                    g0.e();
                                                                    return r22;
                                                            }
                                                            String strGroup5 = matcher.group(i4);
                                                            strGroup5.getClass();
                                                            frbVar.o = Float.parseFloat(strGroup5);
                                                            break;
                                                    }
                                                    b = -1;
                                                    switch (b) {
                                                        case 0:
                                                            i4 = 1;
                                                            frbVar.n = 3;
                                                            break;
                                                        case 1:
                                                            i4 = 1;
                                                            frbVar.n = 2;
                                                            break;
                                                        case 2:
                                                            i4 = 1;
                                                            frbVar.n = 1;
                                                            break;
                                                        default:
                                                            g0.e();
                                                            return r22;
                                                    }
                                                    String strGroup6 = matcher.group(i4);
                                                    strGroup6.getClass();
                                                    frbVar.o = Float.parseFloat(strGroup6);
                                                } else {
                                                    hw6.u0();
                                                }
                                            }
                                        } else if ("}".equals(strB4)) {
                                            hl7Var2.A(i18);
                                            if (TtmlNode.ATTR_TTS_COLOR.equals(strA)) {
                                                frbVar.f = td1.a(string, true);
                                                frbVar.g = true;
                                            } else if ("background-color".equals(strA)) {
                                                frbVar.f2792h = td1.a(string, true);
                                                frbVar.f2793i = true;
                                            } else if ("ruby-position".equals(strA)) {
                                                if ("over".equals(string)) {
                                                    frbVar.p = 1;
                                                } else if ("under".equals(string)) {
                                                    frbVar.p = 2;
                                                }
                                            } else if ("text-combine-upright".equals(strA)) {
                                                if ("all".equals(string) || string.startsWith("digits")) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                frbVar.q = z2;
                                            } else if ("text-decoration".equals(strA)) {
                                                if (TtmlNode.UNDERLINE.equals(string)) {
                                                    frbVar.k = 1;
                                                }
                                            } else if ("font-family".equals(strA)) {
                                                frbVar.e = ofa.d0(string);
                                            } else if ("font-weight".equals(strA)) {
                                                if (TtmlNode.BOLD.equals(string)) {
                                                    frbVar.l = 1;
                                                }
                                            } else if ("font-style".equals(strA)) {
                                                if (TtmlNode.ITALIC.equals(string)) {
                                                    frbVar.m = 1;
                                                }
                                            } else if ("font-size".equals(strA)) {
                                                matcher = drb.d.matcher(ofa.d0(string));
                                                if (matcher.matches()) {
                                                    hw6.u0();
                                                } else {
                                                    strGroup = matcher.group(2);
                                                    strGroup.getClass();
                                                    switch (strGroup.hashCode()) {
                                                        case 37:
                                                            if (!strGroup.equals("%")) {
                                                                b = 0;
                                                            }
                                                            switch (b) {
                                                                case 0:
                                                                    i4 = 1;
                                                                    frbVar.n = 3;
                                                                    break;
                                                                case 1:
                                                                    i4 = 1;
                                                                    frbVar.n = 2;
                                                                    break;
                                                                case 2:
                                                                    i4 = 1;
                                                                    frbVar.n = 1;
                                                                    break;
                                                                default:
                                                                    g0.e();
                                                                    return r22;
                                                            }
                                                            String strGroup7 = matcher.group(i4);
                                                            strGroup7.getClass();
                                                            frbVar.o = Float.parseFloat(strGroup7);
                                                            break;
                                                        case 3240:
                                                            if (!strGroup.equals("em")) {
                                                                b = 1;
                                                            }
                                                            switch (b) {
                                                                case 0:
                                                                    i4 = 1;
                                                                    frbVar.n = 3;
                                                                    break;
                                                                case 1:
                                                                    i4 = 1;
                                                                    frbVar.n = 2;
                                                                    break;
                                                                case 2:
                                                                    i4 = 1;
                                                                    frbVar.n = 1;
                                                                    break;
                                                                default:
                                                                    g0.e();
                                                                    return r22;
                                                            }
                                                            String strGroup8 = matcher.group(i4);
                                                            strGroup8.getClass();
                                                            frbVar.o = Float.parseFloat(strGroup8);
                                                            break;
                                                        case 3592:
                                                            if (!strGroup.equals("px")) {
                                                                b = 2;
                                                            }
                                                            switch (b) {
                                                                case 0:
                                                                    i4 = 1;
                                                                    frbVar.n = 3;
                                                                    break;
                                                                case 1:
                                                                    i4 = 1;
                                                                    frbVar.n = 2;
                                                                    break;
                                                                case 2:
                                                                    i4 = 1;
                                                                    frbVar.n = 1;
                                                                    break;
                                                                default:
                                                                    g0.e();
                                                                    return r22;
                                                            }
                                                            String strGroup9 = matcher.group(i4);
                                                            strGroup9.getClass();
                                                            frbVar.o = Float.parseFloat(strGroup9);
                                                            break;
                                                    }
                                                    b = -1;
                                                    switch (b) {
                                                        case 0:
                                                            i4 = 1;
                                                            frbVar.n = 3;
                                                            break;
                                                        case 1:
                                                            i4 = 1;
                                                            frbVar.n = 2;
                                                            break;
                                                        case 2:
                                                            i4 = 1;
                                                            frbVar.n = 1;
                                                            break;
                                                        default:
                                                            g0.e();
                                                            return r22;
                                                    }
                                                    String strGroup10 = matcher.group(i4);
                                                    strGroup10.getClass();
                                                    frbVar.o = Float.parseFloat(strGroup10);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            r7 = strB2;
                            r10 = r14;
                            z3 = false;
                            i3 = 1;
                        }
                        if ("}".equals(r7)) {
                            arrayList3.add(frbVar);
                        }
                        r6 = r22;
                        z3 = false;
                        i7 = -1;
                        i3 = 1;
                    }
                    ?? r24 = r6;
                    arrayList.addAll(arrayList3);
                    rrbVar = this;
                    r5 = r24;
                }
            }
        } catch (ParserException e) {
            throw new SubtitleDecoderException(e);
        }
    }
}
