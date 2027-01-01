package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m0a extends vl9 {
    public static final Pattern o = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    public static final Pattern p = Pattern.compile("\\{\\\\.*?\\}");
    public final StringBuilder m = new StringBuilder();
    public final ArrayList n = new ArrayList();

    public static long e(Matcher matcher, int i2) {
        String strGroup = matcher.group(i2 + 1);
        long j = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i2 + 2);
        strGroup2.getClass();
        long j2 = (Long.parseLong(strGroup2) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + j;
        String strGroup3 = matcher.group(i2 + 3);
        strGroup3.getClass();
        long j3 = (Long.parseLong(strGroup3) * 1000) + j2;
        String strGroup4 = matcher.group(i2 + 4);
        if (strGroup4 != null) {
            j3 += Long.parseLong(strGroup4);
        }
        return j3 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:62:0x0155  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:67:0x0164  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8  */
    @Override // defpackage.vl9
    public final l1a b(byte[] bArr, int i2, boolean z) {
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        float f2;
        bx1 bx1Var;
        m0a m0aVar = this;
        ArrayList arrayList = new ArrayList();
        long[] jArrCopyOf = new long[32];
        hl7 hl7Var = new hl7(bArr, i2);
        int i7 = 0;
        int i8 = 0;
        while (true) {
            String strE = hl7Var.e();
            if (strE == null) {
                break;
            }
            if (strE.length() != 0) {
                try {
                    Integer.parseInt(strE);
                    String strE2 = hl7Var.e();
                    if (strE2 == null) {
                        hw6.u0();
                        break;
                    }
                    Matcher matcher = o.matcher(strE2);
                    if (matcher.matches()) {
                        long jE = e(matcher, 1);
                        if (i8 == jArrCopyOf.length) {
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i8 * 2);
                        }
                        int i9 = i8 + 1;
                        jArrCopyOf[i8] = jE;
                        long jE2 = e(matcher, 6);
                        if (i9 == jArrCopyOf.length) {
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9 * 2);
                        }
                        i8 += 2;
                        jArrCopyOf[i9] = jE2;
                        StringBuilder sb = m0aVar.m;
                        sb.setLength(i7);
                        ArrayList arrayList2 = m0aVar.n;
                        arrayList2.clear();
                        for (String strE3 = hl7Var.e(); !TextUtils.isEmpty(strE3); strE3 = hl7Var.e()) {
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String strTrim = strE3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            Matcher matcher2 = p.matcher(strTrim);
                            int i10 = i7;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList2.add(strGroup);
                                int iStart = matcher2.start() - i10;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i10 += length;
                            }
                            sb.append(sb2.toString());
                        }
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        int i11 = i7;
                        while (true) {
                            if (i11 >= arrayList2.size()) {
                                str = null;
                                break;
                            }
                            str = (String) arrayList2.get(i11);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            }
                            i11++;
                        }
                        if (str == null) {
                            bx1Var = new bx1(spannedFromHtml, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                        } else {
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (str.equals("{\\an1}")) {
                                        i3 = 0;
                                    } else {
                                        i3 = 1;
                                    }
                                    break;
                                case -685620679:
                                    str.equals("{\\an2}");
                                    i3 = 1;
                                    break;
                                case -685620648:
                                    if (str.equals("{\\an3}")) {
                                        i3 = 2;
                                    } else {
                                        i3 = 1;
                                    }
                                    break;
                                case -685620617:
                                    if (str.equals("{\\an4}")) {
                                        i3 = 0;
                                    } else {
                                        i3 = 1;
                                    }
                                    break;
                                case -685620586:
                                    str.equals("{\\an5}");
                                    i3 = 1;
                                    break;
                                case -685620555:
                                    if (str.equals("{\\an6}")) {
                                        i3 = 2;
                                    } else {
                                        i3 = 1;
                                    }
                                    break;
                                case -685620524:
                                    if (str.equals("{\\an7}")) {
                                        i3 = 0;
                                    } else {
                                        i3 = 1;
                                    }
                                    break;
                                case -685620493:
                                    str.equals("{\\an8}");
                                    i3 = 1;
                                    break;
                                case -685620462:
                                    if (str.equals("{\\an9}")) {
                                        i3 = 2;
                                    } else {
                                        i3 = 1;
                                    }
                                    break;
                                default:
                                    i3 = 1;
                                    break;
                            }
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (str.equals("{\\an1}")) {
                                        i4 = 2;
                                    } else {
                                        i4 = 1;
                                    }
                                    break;
                                case -685620679:
                                    if (str.equals("{\\an2}")) {
                                        i4 = 2;
                                    } else {
                                        i4 = 1;
                                    }
                                    break;
                                case -685620648:
                                    if (str.equals("{\\an3}")) {
                                        i4 = 2;
                                    } else {
                                        i4 = 1;
                                    }
                                    break;
                                case -685620617:
                                    str.equals("{\\an4}");
                                    i4 = 1;
                                    break;
                                case -685620586:
                                    str.equals("{\\an5}");
                                    i4 = 1;
                                    break;
                                case -685620555:
                                    str.equals("{\\an6}");
                                    i4 = 1;
                                    break;
                                case -685620524:
                                    if (str.equals("{\\an7}")) {
                                        i4 = 0;
                                    } else {
                                        i4 = 1;
                                    }
                                    break;
                                case -685620493:
                                    if (str.equals("{\\an8}")) {
                                        i4 = 0;
                                    } else {
                                        i4 = 1;
                                    }
                                    break;
                                case -685620462:
                                    if (str.equals("{\\an9}")) {
                                        i4 = 0;
                                    } else {
                                        i4 = 1;
                                    }
                                    break;
                                default:
                                    i4 = 1;
                                    break;
                            }
                            if (i3 != 0) {
                                i5 = 1;
                                if (i3 != 1) {
                                    i6 = 2;
                                    if (i3 != 2) {
                                        gx8.c();
                                        return null;
                                    }
                                    f = 0.92f;
                                } else {
                                    i6 = 2;
                                    f = 0.5f;
                                }
                            } else {
                                i5 = 1;
                                i6 = 2;
                                f = 0.08f;
                            }
                            if (i4 == 0) {
                                f2 = 0.08f;
                            } else if (i4 == i5) {
                                f2 = 0.5f;
                            } else {
                                if (i4 != i6) {
                                    gx8.c();
                                    return null;
                                }
                                f2 = 0.92f;
                            }
                            bx1Var = new bx1(spannedFromHtml, null, null, null, f2, 0, i4, f, i3, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
                        }
                        arrayList.add(bx1Var);
                        arrayList.add(bx1.r);
                    } else {
                        "Skipping invalid timing: ".concat(strE2);
                        hw6.u0();
                    }
                    m0aVar = this;
                    i7 = 0;
                } catch (NumberFormatException unused) {
                    "Skipping invalid index: ".concat(strE);
                    hw6.u0();
                }
            }
        }
        return new ah6(19, (bx1[]) arrayList.toArray(new bx1[i7]), Arrays.copyOf(jArrCopyOf, i8));
    }
}
