package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n0a implements z1a {
    public static final Pattern d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    public static final Pattern e = Pattern.compile("\\{\\\\.*?\\}");
    public final StringBuilder a = new StringBuilder();
    public final ArrayList b = new ArrayList();
    public final gl7 c = new gl7();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1  */
    public static ax1 a(Spanned spanned, String str) {
        int i2;
        int i3;
        if (str == null) {
            return new ax1(spanned, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                break;
            case -685620679:
                str.equals("{\\an2}");
                i2 = 1;
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                break;
            case -685620617:
                if (!str.equals("{\\an4}")) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                break;
            case -685620586:
                str.equals("{\\an5}");
                i2 = 1;
                break;
            case -685620555:
                if (!str.equals("{\\an6}")) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                break;
            case -685620493:
                str.equals("{\\an8}");
                i2 = 1;
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                break;
            default:
                i2 = 1;
                break;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                break;
            case -685620679:
                if (!str.equals("{\\an2}")) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
                break;
            case -685620617:
                str.equals("{\\an4}");
                i3 = 1;
                break;
            case -685620586:
                str.equals("{\\an5}");
                i3 = 1;
                break;
            case -685620555:
                str.equals("{\\an6}");
                i3 = 1;
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                break;
            case -685620493:
                if (!str.equals("{\\an8}")) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                break;
            default:
                i3 = 1;
                break;
        }
        float f = 0.5f;
        float f2 = 0.92f;
        if (i2 == 0) {
            f2 = 0.08f;
        } else if (i2 == 1) {
            f2 = 0.5f;
        } else if (i2 != 2) {
            gx8.c();
            return null;
        }
        if (i3 == 0) {
            f = 0.08f;
        } else if (i3 != 1) {
            if (i3 != 2) {
                gx8.c();
                return null;
            }
            f = 0.92f;
        }
        return new ax1(spanned, null, null, null, f, 0, i3, f2, i2, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    }

    public static long b(Matcher matcher, int i2) {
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

    @Override // defpackage.z1a
    public final void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        String str;
        n0a n0aVar = this;
        long j = y1aVar.b;
        gl7 gl7Var = n0aVar.c;
        gl7Var.D(bArr, i2 + i3);
        gl7Var.F(i2);
        Charset charsetB = gl7Var.B();
        if (charsetB == null) {
            charsetB = StandardCharsets.UTF_8;
        }
        long j2 = C.TIME_UNSET;
        ArrayList arrayList = (j == C.TIME_UNSET || !y1aVar.a) ? null : new ArrayList();
        while (true) {
            String strH = gl7Var.h(charsetB);
            int i4 = 0;
            if (strH == null) {
                break;
            }
            if (strH.length() != 0) {
                try {
                    Integer.parseInt(strH);
                    String strH2 = gl7Var.h(charsetB);
                    if (strH2 == null) {
                        te6.J0("Unexpected end");
                        break;
                    }
                    Matcher matcher = d.matcher(strH2);
                    if (matcher.matches()) {
                        long jB = b(matcher, 1);
                        long jB2 = b(matcher, 6);
                        StringBuilder sb = n0aVar.a;
                        sb.setLength(0);
                        ArrayList arrayList2 = n0aVar.b;
                        arrayList2.clear();
                        String strH3 = gl7Var.h(charsetB);
                        while (!TextUtils.isEmpty(strH3)) {
                            long j3 = j2;
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String strTrim = strH3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            Matcher matcher2 = e.matcher(strTrim);
                            int i5 = i4;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList2.add(strGroup);
                                int iStart = matcher2.start() - i5;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i5 += length;
                                j = j;
                            }
                            sb.append(sb2.toString());
                            strH3 = gl7Var.h(charsetB);
                            j2 = j3;
                            i4 = 0;
                        }
                        long j4 = j;
                        long j5 = j2;
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                str = null;
                                break;
                            }
                            str = (String) arrayList2.get(i6);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        if (j4 == j5 || jB >= j4) {
                            xo1Var.accept(new gx1(ImmutableList.of(a(spannedFromHtml, str)), jB, jB2 - jB));
                        } else if (arrayList != null) {
                            arrayList.add(new gx1(ImmutableList.of(a(spannedFromHtml, str)), jB, jB2 - jB));
                        }
                        n0aVar = this;
                        j2 = j5;
                        j = j4;
                    } else {
                        te6.J0("Skipping invalid timing: ".concat(strH2));
                        n0aVar = this;
                    }
                } catch (NumberFormatException unused) {
                    te6.J0("Skipping invalid index: ".concat(strH));
                }
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                xo1Var.accept((gx1) obj);
            }
        }
    }

    @Override // defpackage.z1a
    public final int q() {
        return 1;
    }
}
