package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.a1;
import com.google.common.collect.a2;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tiktok.util.TTConst;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lla implements z1a {
    public static final Pattern b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f3573h = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h79 f3574i = new h79(30.0f, 1, 1);
    public final XmlPullParserFactory a;

    public lla() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            x7c.o("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static ola a(ola olaVar) {
        return olaVar == null ? new ola() : olaVar;
    }

    public static boolean b(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals("style") || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals(TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static int c(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f3573h.matcher(attributeValue);
        if (!matcher.matches()) {
            te6.J0("Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i2 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i3 = Integer.parseInt(strGroup2);
            if (i2 == 0 || i3 == 0) {
                z = false;
            }
            bxb.g("Invalid cell resolution " + i2 + " " + i3, z);
            return i3;
        } catch (NumberFormatException unused) {
            te6.J0("Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    public static void d(String str, ola olaVar) throws SubtitleDecoderException {
        Matcher matcher;
        int i2 = jya.a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = d;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException(js1.k(new StringBuilder("Invalid number of entries for fontSize: "), ".", strArrSplit.length));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            te6.J0("Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException(yz0.h("Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                olaVar.j = 3;
                break;
            case "em":
                olaVar.j = 2;
                break;
            case "px":
                olaVar.j = 1;
                break;
            default:
                throw new SubtitleDecoderException(yz0.h("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        olaVar.k = Float.parseFloat(strGroup2);
    }

    public static h79 e(XmlPullParser xmlPullParser) {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i3 = jya.a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            bxb.g("frameRateMultiplier doesn't have 2 parts", strArrSplit.length == 2);
            f2 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f2 = 1.0f;
        }
        h79 h79Var = f3574i;
        int i4 = h79Var.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i4 = Integer.parseInt(attributeValue3);
        }
        int i5 = h79Var.c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i5 = Integer.parseInt(attributeValue4);
        }
        return new h79(i2 * f2, i4, i5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x023e  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x020e  */
    public static void f(XmlPullParser xmlPullParser, HashMap map, int i2, vz vzVar, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strA;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        int i4;
        mla mlaVar;
        float f7;
        float f8;
        String strA2;
        ola olaVar;
        String strA3;
        ola olaVar2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (d12.L(xmlPullParser, "style")) {
                String strA4 = d12.A(xmlPullParser, "style");
                ola olaVarH = h(xmlPullParser, new ola());
                if (strA4 != null) {
                    String strTrim = strA4.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i5 = jya.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str : strArrSplit) {
                        olaVarH.a((ola) map.get(str));
                    }
                }
                String str2 = olaVarH.l;
                if (str2 != null) {
                    map.put(str2, olaVarH);
                }
            } else if (d12.L(xmlPullParser, TtmlNode.TAG_REGION)) {
                String strA5 = d12.A(xmlPullParser, "id");
                if (strA5 != null) {
                    String strA6 = d12.A(xmlPullParser, "origin");
                    if (strA6 == null && (strA3 = d12.A(xmlPullParser, "style")) != null && (olaVar2 = (ola) map.get(strA3)) != null) {
                        strA6 = olaVar2.t;
                    }
                    int i6 = 2;
                    Pattern pattern = g;
                    Pattern pattern2 = f;
                    if (strA6 != null) {
                        Matcher matcher = pattern2.matcher(strA6);
                        Matcher matcher2 = pattern.matcher(strA6);
                        if (matcher.matches()) {
                            try {
                                String strGroup = matcher.group(1);
                                strGroup.getClass();
                                f2 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher.group(2);
                                strGroup2.getClass();
                                f3 = Float.parseFloat(strGroup2) / 100.0f;
                            } catch (NumberFormatException unused) {
                                te6.J0("Ignoring region with malformed origin: ".concat(strA6));
                            }
                        } else if (!matcher2.matches()) {
                            te6.J0("Ignoring region with unsupported origin: ".concat(strA6));
                        } else if (vzVar == null) {
                            te6.J0("Ignoring region with missing tts:extent: ".concat(strA6));
                        } else {
                            try {
                                String strGroup3 = matcher2.group(1);
                                strGroup3.getClass();
                                int i7 = Integer.parseInt(strGroup3);
                                String strGroup4 = matcher2.group(2);
                                strGroup4.getClass();
                                int i8 = Integer.parseInt(strGroup4);
                                float f9 = i7 / vzVar.b;
                                f3 = i8 / vzVar.c;
                                f2 = f9;
                            } catch (NumberFormatException unused2) {
                                te6.J0("Ignoring region with malformed origin: ".concat(strA6));
                            }
                        }
                        mlaVar = null;
                    } else {
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    String strA7 = d12.A(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                    if (strA7 == null && (strA2 = d12.A(xmlPullParser, "style")) != null && (olaVar = (ola) map.get(strA2)) != null) {
                        strA7 = olaVar.u;
                    }
                    if (strA7 != null) {
                        Matcher matcher3 = pattern2.matcher(strA7);
                        Matcher matcher4 = pattern.matcher(strA7);
                        if (matcher3.matches()) {
                            try {
                                String strGroup5 = matcher3.group(1);
                                strGroup5.getClass();
                                f7 = Float.parseFloat(strGroup5) / 100.0f;
                                String strGroup6 = matcher3.group(2);
                                strGroup6.getClass();
                                f8 = Float.parseFloat(strGroup6) / 100.0f;
                            } catch (NumberFormatException unused3) {
                                te6.J0("Ignoring region with malformed extent: " + strA6);
                                mlaVar = null;
                            }
                        } else {
                            if (!matcher4.matches()) {
                                te6.J0("Ignoring region with unsupported extent: " + strA6);
                            } else if (vzVar == null) {
                                te6.J0("Ignoring region with missing tts:extent: " + strA6);
                            } else {
                                try {
                                    String strGroup7 = matcher4.group(1);
                                    strGroup7.getClass();
                                    int i9 = Integer.parseInt(strGroup7);
                                    String strGroup8 = matcher4.group(2);
                                    strGroup8.getClass();
                                    int i10 = Integer.parseInt(strGroup8);
                                    float f10 = i9 / vzVar.b;
                                    f8 = i10 / vzVar.c;
                                    f7 = f10;
                                } catch (NumberFormatException unused4) {
                                    te6.J0("Ignoring region with malformed extent: " + strA6);
                                    mlaVar = null;
                                }
                            }
                            mlaVar = null;
                        }
                        f4 = f7;
                        f5 = f8;
                    } else {
                        f4 = 1.0f;
                        f5 = 1.0f;
                    }
                    String strA8 = d12.A(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                    if (strA8 != null) {
                        String strD0 = ofa.d0(strA8);
                        strD0.getClass();
                        if (strD0.equals(TtmlNode.CENTER)) {
                            f6 = f3 + (f5 / 2.0f);
                            i3 = 1;
                        } else if (strD0.equals("after")) {
                            f6 = f3 + f5;
                            i3 = 2;
                        } else {
                            f6 = f3;
                            i3 = 0;
                        }
                    } else {
                        f6 = f3;
                        i3 = 0;
                    }
                    float f11 = 1.0f / i2;
                    String strA9 = d12.A(xmlPullParser, "writingMode");
                    if (strA9 != null) {
                        String strD1 = ofa.d0(strA9);
                        strD1.getClass();
                        switch (strD1) {
                            case "tb":
                            case "tblr":
                                i4 = i6;
                                break;
                            case "tbrl":
                                i4 = 1;
                                break;
                            default:
                                i6 = Integer.MIN_VALUE;
                                i4 = i6;
                                break;
                        }
                    } else {
                        i6 = Integer.MIN_VALUE;
                        i4 = i6;
                    }
                    mlaVar = new mla(strA5, f2, f6, 0, i3, f4, f5, 1, f11, i4);
                } else {
                    mlaVar = null;
                }
                if (mlaVar != null) {
                    map2.put(mlaVar.a, mlaVar);
                }
            } else if (d12.L(xmlPullParser, TtmlNode.TAG_METADATA)) {
                do {
                    xmlPullParser.next();
                    if (d12.L(xmlPullParser, "image") && (strA = d12.A(xmlPullParser, "id")) != null) {
                        map3.put(strA, xmlPullParser.nextText());
                    }
                } while (!d12.I(xmlPullParser, TtmlNode.TAG_METADATA));
            }
        } while (!d12.I(xmlPullParser, TtmlNode.TAG_HEAD));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
    public static jla g(XmlPullParser xmlPullParser, jla jlaVar, HashMap map, h79 h79Var) throws SubtitleDecoderException {
        long j;
        String[] strArrSplit;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        ola olaVarH = h(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long jI = C.TIME_UNSET;
        long jI2 = C.TIME_UNSET;
        long jI3 = C.TIME_UNSET;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlPullParser.getAttributeName(i2);
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    jI3 = i(attributeValue, h79Var);
                    break;
                case "end":
                    jI2 = i(attributeValue, h79Var);
                    break;
                case "begin":
                    jI = i(attributeValue, h79Var);
                    break;
                case "style":
                    String strTrim = attributeValue.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i3 = jya.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    if (strArrSplit.length > 0) {
                        strArr = strArrSplit;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith(SubSlotAdStatusManager.SPLIT_S)) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (jlaVar != null) {
            long j2 = jlaVar.d;
            if (j2 != C.TIME_UNSET) {
                if (jI != C.TIME_UNSET) {
                    jI += j2;
                }
                if (jI2 != C.TIME_UNSET) {
                    jI2 += j2;
                }
            }
        }
        if (jI2 != C.TIME_UNSET) {
            j = jI2;
        } else {
            if (jI3 != C.TIME_UNSET) {
                jI2 = jI + jI3;
            } else if (jlaVar != null) {
                long j3 = jlaVar.e;
                if (j3 != C.TIME_UNSET) {
                    j = j3;
                }
            }
            j = jI2;
        }
        return new jla(xmlPullParser.getName(), null, jI, j, olaVarH, strArr, str, strSubstring, jlaVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x01af  */
    /* JADX WARN: Code duplicated, block: B:145:0x021c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0230  */
    /* JADX WARN: Code duplicated, block: B:153:0x023e  */
    /* JADX WARN: Code duplicated, block: B:156:0x024c  */
    /* JADX WARN: Code duplicated, block: B:161:0x026c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0279  */
    /* JADX WARN: Code duplicated, block: B:164:0x027e  */
    /* JADX WARN: Code duplicated, block: B:167:0x028a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0290  */
    /* JADX WARN: Code duplicated, block: B:173:0x029a  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:178:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:181:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:183:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:186:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:189:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:191:0x02da  */
    /* JADX WARN: Code duplicated, block: B:192:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
    /* JADX WARN: Code duplicated, block: B:80:0x011f  */
    public static ola h(XmlPullParser xmlPullParser, ola olaVar) {
        byte b2;
        int i2;
        xf9 xf9VarH;
        xf9 xf9VarH2;
        xf9 xf9VarH3;
        a1 a1Var;
        Object next;
        String str;
        int iHashCode;
        a1 a1Var2;
        Object next2;
        String str2;
        int iHashCode2;
        int i3;
        r9a r9aVar;
        String str3;
        int iHashCode3;
        int attributeCount = xmlPullParser.getAttributeCount();
        ola olaVarA = olaVar;
        for (int i4 = 0; i4 < attributeCount; i4++) {
            String attributeValue = xmlPullParser.getAttributeValue(i4);
            String attributeName = xmlPullParser.getAttributeName(i4);
            attributeName.getClass();
            switch (attributeName) {
                case "fontStyle":
                    b2 = 0;
                    break;
                case "extent":
                    b2 = 1;
                    break;
                case "fontFamily":
                    b2 = 2;
                    break;
                case "textAlign":
                    b2 = 3;
                    break;
                case "origin":
                    b2 = 4;
                    break;
                case "textDecoration":
                    b2 = 5;
                    break;
                case "fontWeight":
                    b2 = 6;
                    break;
                case "id":
                    b2 = 7;
                    break;
                case "ruby":
                    b2 = 8;
                    break;
                case "color":
                    b2 = 9;
                    break;
                case "shear":
                    b2 = 10;
                    break;
                case "textCombine":
                    b2 = 11;
                    break;
                case "fontSize":
                    b2 = 12;
                    break;
                case "textEmphasis":
                    b2 = 13;
                    break;
                case "rubyPosition":
                    b2 = 14;
                    break;
                case "backgroundColor":
                    b2 = 15;
                    break;
                case "multiRowAlign":
                    b2 = 16;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            Layout.Alignment alignment = null;
            switch (b2) {
                case 0:
                    olaVarA = a(olaVarA);
                    olaVarA.f3820i = TtmlNode.ITALIC.equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 1:
                    olaVarA = a(olaVarA);
                    olaVarA.u = attributeValue;
                    break;
                case 2:
                    olaVarA = a(olaVarA);
                    olaVarA.a = attributeValue;
                    break;
                case 3:
                    olaVarA = a(olaVarA);
                    String strD0 = ofa.d0(attributeValue);
                    strD0.getClass();
                    switch (strD0) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    olaVarA.o = alignment;
                    break;
                case 4:
                    olaVarA = a(olaVarA);
                    olaVarA.t = attributeValue;
                    break;
                case 5:
                    String strD1 = ofa.d0(attributeValue);
                    strD1.getClass();
                    switch (strD1) {
                        case "nounderline":
                            olaVarA = a(olaVarA);
                            olaVarA.g = 0;
                            break;
                        case "underline":
                            olaVarA = a(olaVarA);
                            olaVarA.g = 1;
                            break;
                        case "nolinethrough":
                            olaVarA = a(olaVarA);
                            olaVarA.f = 0;
                            break;
                        case "linethrough":
                            olaVarA = a(olaVarA);
                            olaVarA.f = 1;
                            break;
                    }
                    break;
                case 6:
                    olaVarA = a(olaVarA);
                    olaVarA.f3819h = TtmlNode.BOLD.equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        olaVarA = a(olaVarA);
                        olaVarA.l = attributeValue;
                    }
                    break;
                case 8:
                    String strD2 = ofa.d0(attributeValue);
                    strD2.getClass();
                    switch (strD2) {
                        case "baseContainer":
                        case "base":
                            olaVarA = a(olaVarA);
                            olaVarA.m = 2;
                            break;
                        case "container":
                            olaVarA = a(olaVarA);
                            olaVarA.m = 1;
                            break;
                        case "delimiter":
                            olaVarA = a(olaVarA);
                            olaVarA.m = 4;
                            break;
                        case "textContainer":
                        case "text":
                            olaVarA = a(olaVarA);
                            olaVarA.m = 3;
                            break;
                    }
                    break;
                case 9:
                    olaVarA = a(olaVarA);
                    try {
                        olaVarA.b = ud1.a(attributeValue, false);
                        olaVarA.c = true;
                    } catch (IllegalArgumentException unused) {
                        te6.J0("Failed parsing color value: " + attributeValue);
                    }
                    break;
                case 10:
                    ola olaVarA2 = a(olaVarA);
                    Matcher matcher = e.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher.matches()) {
                        try {
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                        } catch (NumberFormatException e2) {
                            te6.K0("Failed to parse shear: " + attributeValue, e2);
                        }
                    } else {
                        te6.J0("Invalid value for shear: " + attributeValue);
                    }
                    olaVarA2.s = fMin;
                    olaVarA = olaVarA2;
                    break;
                case 11:
                    String strD3 = ofa.d0(attributeValue);
                    strD3.getClass();
                    if (strD3.equals("all")) {
                        olaVarA = a(olaVarA);
                        olaVarA.q = 1;
                    } else if (strD3.equals("none")) {
                        olaVarA = a(olaVarA);
                        olaVarA.q = 0;
                    }
                    break;
                case 12:
                    try {
                        olaVarA = a(olaVarA);
                        d(attributeValue, olaVarA);
                    } catch (SubtitleDecoderException unused2) {
                        te6.J0("Failed parsing fontSize value: " + attributeValue);
                    }
                    break;
                case 13:
                    olaVarA = a(olaVarA);
                    Pattern pattern = r9a.d;
                    if (attributeValue == null) {
                        r9aVar = null;
                    } else {
                        String strD4 = ofa.d0(attributeValue.trim());
                        if (strD4.isEmpty()) {
                            r9aVar = null;
                        } else {
                            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf(TextUtils.split(strD4, r9a.d));
                            a1 a1Var3 = new a1(a2.h(r9a.f4024h, immutableSetCopyOf));
                            String str4 = (String) (a1Var3.hasNext() ? a1Var3.next() : "outside");
                            int iHashCode4 = str4.hashCode();
                            if (iHashCode4 != -1392885889) {
                                if (iHashCode4 != -1106037339) {
                                    if (iHashCode4 == 92734940 && str4.equals("after")) {
                                        i2 = 2;
                                    }
                                } else if (str4.equals("outside")) {
                                    i2 = -2;
                                }
                                xf9VarH = a2.h(r9a.e, immutableSetCopyOf);
                                if (xf9VarH.isEmpty()) {
                                    xf9VarH2 = a2.h(r9a.g, immutableSetCopyOf);
                                    xf9VarH3 = a2.h(r9a.f, immutableSetCopyOf);
                                    if (xf9VarH2.isEmpty() || !xf9VarH3.isEmpty()) {
                                        a1Var = new a1(xf9VarH2);
                                        if (a1Var.hasNext()) {
                                            next = a1Var.next();
                                        } else {
                                            next = "filled";
                                        }
                                        str = (String) next;
                                        iHashCode = str.hashCode();
                                        if (iHashCode != -1274499742) {
                                            int i5 = (iHashCode != 3417674 && str.equals("open")) ? 2 : 1;
                                            a1Var2 = new a1(xf9VarH3);
                                            if (a1Var2.hasNext()) {
                                                next2 = a1Var2.next();
                                            } else {
                                                next2 = "circle";
                                            }
                                            str2 = (String) next2;
                                            iHashCode2 = str2.hashCode();
                                            if (iHashCode2 != -1360216880) {
                                                if (iHashCode2 != -905816648) {
                                                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                                                        i3 = 2;
                                                    }
                                                } else if (str2.equals("sesame")) {
                                                    i3 = 3;
                                                }
                                                r9aVar = new r9a(i3, i5, i2);
                                            } else {
                                                str2.equals("circle");
                                            }
                                            i3 = 1;
                                            r9aVar = new r9a(i3, i5, i2);
                                        } else {
                                            str.equals("filled");
                                        }
                                        a1Var2 = new a1(xf9VarH3);
                                        if (a1Var2.hasNext()) {
                                            next2 = a1Var2.next();
                                        } else {
                                            next2 = "circle";
                                        }
                                        str2 = (String) next2;
                                        iHashCode2 = str2.hashCode();
                                        if (iHashCode2 != -1360216880) {
                                            if (iHashCode2 != -905816648) {
                                                if (iHashCode2 == 99657) {
                                                    i3 = 2;
                                                }
                                            } else if (str2.equals("sesame")) {
                                                i3 = 3;
                                            }
                                            r9aVar = new r9a(i3, i5, i2);
                                        } else {
                                            str2.equals("circle");
                                        }
                                        i3 = 1;
                                        r9aVar = new r9a(i3, i5, i2);
                                    } else {
                                        r9aVar = new r9a(-1, 0, i2);
                                    }
                                } else {
                                    str3 = (String) new a1(xf9VarH).next();
                                    iHashCode3 = str3.hashCode();
                                    if (iHashCode3 != 3005871) {
                                        int i6 = (iHashCode3 != 3387192 && str3.equals("none")) ? 0 : -1;
                                        r9aVar = new r9a(i6, 0, i2);
                                    } else {
                                        str3.equals(TTConst.TRACK_TYPE_AUTO);
                                    }
                                    r9aVar = new r9a(i6, 0, i2);
                                }
                            } else {
                                str4.equals("before");
                            }
                            i2 = 1;
                            xf9VarH = a2.h(r9a.e, immutableSetCopyOf);
                            if (xf9VarH.isEmpty()) {
                                str3 = (String) new a1(xf9VarH).next();
                                iHashCode3 = str3.hashCode();
                                if (iHashCode3 != 3005871) {
                                    if (iHashCode3 != 3387192) {
                                    }
                                    r9aVar = new r9a(i6, 0, i2);
                                } else {
                                    str3.equals(TTConst.TRACK_TYPE_AUTO);
                                }
                                r9aVar = new r9a(i6, 0, i2);
                            } else {
                                xf9VarH2 = a2.h(r9a.g, immutableSetCopyOf);
                                xf9VarH3 = a2.h(r9a.f, immutableSetCopyOf);
                                if (xf9VarH2.isEmpty()) {
                                    a1Var = new a1(xf9VarH2);
                                    if (a1Var.hasNext()) {
                                        next = a1Var.next();
                                    } else {
                                        next = "filled";
                                    }
                                    str = (String) next;
                                    iHashCode = str.hashCode();
                                    if (iHashCode != -1274499742) {
                                        if (iHashCode != 3417674) {
                                        }
                                        a1Var2 = new a1(xf9VarH3);
                                        if (a1Var2.hasNext()) {
                                            next2 = a1Var2.next();
                                        } else {
                                            next2 = "circle";
                                        }
                                        str2 = (String) next2;
                                        iHashCode2 = str2.hashCode();
                                        if (iHashCode2 != -1360216880) {
                                            if (iHashCode2 != -905816648) {
                                                if (iHashCode2 == 99657) {
                                                    i3 = 2;
                                                }
                                            } else if (str2.equals("sesame")) {
                                                i3 = 3;
                                            }
                                            r9aVar = new r9a(i3, i5, i2);
                                        } else {
                                            str2.equals("circle");
                                        }
                                        i3 = 1;
                                        r9aVar = new r9a(i3, i5, i2);
                                    } else {
                                        str.equals("filled");
                                    }
                                    a1Var2 = new a1(xf9VarH3);
                                    if (a1Var2.hasNext()) {
                                        next2 = a1Var2.next();
                                    } else {
                                        next2 = "circle";
                                    }
                                    str2 = (String) next2;
                                    iHashCode2 = str2.hashCode();
                                    if (iHashCode2 != -1360216880) {
                                        if (iHashCode2 != -905816648) {
                                            if (iHashCode2 == 99657) {
                                                i3 = 2;
                                            }
                                        } else if (str2.equals("sesame")) {
                                            i3 = 3;
                                        }
                                        r9aVar = new r9a(i3, i5, i2);
                                    } else {
                                        str2.equals("circle");
                                    }
                                    i3 = 1;
                                    r9aVar = new r9a(i3, i5, i2);
                                } else {
                                    a1Var = new a1(xf9VarH2);
                                    if (a1Var.hasNext()) {
                                        next = a1Var.next();
                                    } else {
                                        next = "filled";
                                    }
                                    str = (String) next;
                                    iHashCode = str.hashCode();
                                    if (iHashCode != -1274499742) {
                                        if (iHashCode != 3417674) {
                                        }
                                        a1Var2 = new a1(xf9VarH3);
                                        if (a1Var2.hasNext()) {
                                            next2 = a1Var2.next();
                                        } else {
                                            next2 = "circle";
                                        }
                                        str2 = (String) next2;
                                        iHashCode2 = str2.hashCode();
                                        if (iHashCode2 != -1360216880) {
                                            if (iHashCode2 != -905816648) {
                                                if (iHashCode2 == 99657) {
                                                    i3 = 2;
                                                }
                                            } else if (str2.equals("sesame")) {
                                                i3 = 3;
                                            }
                                            r9aVar = new r9a(i3, i5, i2);
                                        } else {
                                            str2.equals("circle");
                                        }
                                        i3 = 1;
                                        r9aVar = new r9a(i3, i5, i2);
                                    } else {
                                        str.equals("filled");
                                    }
                                    a1Var2 = new a1(xf9VarH3);
                                    if (a1Var2.hasNext()) {
                                        next2 = a1Var2.next();
                                    } else {
                                        next2 = "circle";
                                    }
                                    str2 = (String) next2;
                                    iHashCode2 = str2.hashCode();
                                    if (iHashCode2 != -1360216880) {
                                        if (iHashCode2 != -905816648) {
                                            if (iHashCode2 == 99657) {
                                                i3 = 2;
                                            }
                                        } else if (str2.equals("sesame")) {
                                            i3 = 3;
                                        }
                                        r9aVar = new r9a(i3, i5, i2);
                                    } else {
                                        str2.equals("circle");
                                    }
                                    i3 = 1;
                                    r9aVar = new r9a(i3, i5, i2);
                                }
                            }
                        }
                    }
                    olaVarA.r = r9aVar;
                    break;
                case 14:
                    String strD5 = ofa.d0(attributeValue);
                    strD5.getClass();
                    if (strD5.equals("before")) {
                        olaVarA = a(olaVarA);
                        olaVarA.n = 1;
                    } else if (strD5.equals("after")) {
                        olaVarA = a(olaVarA);
                        olaVarA.n = 2;
                    }
                    break;
                case 15:
                    olaVarA = a(olaVarA);
                    try {
                        olaVarA.d = ud1.a(attributeValue, false);
                        olaVarA.e = true;
                    } catch (IllegalArgumentException unused3) {
                        te6.J0("Failed parsing background value: " + attributeValue);
                    }
                    break;
                case 16:
                    olaVarA = a(olaVarA);
                    String strD6 = ofa.d0(attributeValue);
                    strD6.getClass();
                    switch (strD6) {
                        case "center":
                            alignment = Layout.Alignment.ALIGN_CENTER;
                            break;
                        case "end":
                        case "right":
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                            break;
                        case "left":
                        case "start":
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            break;
                    }
                    olaVarA.p = alignment;
                    break;
            }
        }
        return olaVarA;
    }

    public static long i(String str, h79 h79Var) throws SubtitleDecoderException {
        double d2;
        double d3;
        Matcher matcher = b.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d4 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            double d5 = d4 + (Long.parseLong(strGroup2) * 60);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d6 = d5 + Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d7 = d6 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
            String strGroup5 = matcher.group(5);
            double d8 = d7 + (strGroup5 != null ? Long.parseLong(strGroup5) / h79Var.a : 0.0d);
            String strGroup6 = matcher.group(6);
            return (long) ((d8 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) h79Var.b)) / ((double) h79Var.a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = c.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException(jl5.h("Malformed time expression: ", str));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d9 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        switch (strGroup8) {
            case "f":
                d2 = h79Var.a;
                d9 /= d2;
                return (long) (d9 * 1000000.0d);
            case "h":
                d3 = 3600.0d;
                break;
            case "m":
                d3 = 60.0d;
                break;
            case "t":
                d2 = h79Var.c;
                d9 /= d2;
                return (long) (d9 * 1000000.0d);
            case "ms":
                d2 = 1000.0d;
                d9 /= d2;
                return (long) (d9 * 1000000.0d);
            default:
                return (long) (d9 * 1000000.0d);
        }
        d9 *= d3;
        return (long) (d9 * 1000000.0d);
    }

    public static vz k(XmlPullParser xmlPullParser) {
        String strA = d12.A(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (strA == null) {
            return null;
        }
        Matcher matcher = g.matcher(strA);
        if (!matcher.matches()) {
            te6.J0("Ignoring non-pixel tts extent: ".concat(strA));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i2 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new vz(i2, Integer.parseInt(strGroup2), 10);
        } catch (NumberFormatException unused) {
            te6.J0("Ignoring malformed tts extent: ".concat(strA));
            return null;
        }
    }

    @Override // defpackage.z1a
    public final void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        w34.X(m(i2, i3, bArr), y1aVar, xo1Var);
    }

    @Override // defpackage.z1a
    public final k1a m(int i2, int i3, byte[] bArr) {
        k1a k1aVar;
        k1a k1aVar2 = null;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new mla("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i2, i3), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            h79 h79VarE = f3574i;
            int iC = 15;
            int i4 = 0;
            x72 x72Var = null;
            vz vzVarK = null;
            while (eventType != 1) {
                jla jlaVar = (jla) arrayDeque.peek();
                if (i4 == 0) {
                    k1aVar = k1aVar2;
                    try {
                        String name = xmlPullParserNewPullParser.getName();
                        if (eventType == 2) {
                            if (TtmlNode.TAG_TT.equals(name)) {
                                h79VarE = e(xmlPullParserNewPullParser);
                                iC = c(xmlPullParserNewPullParser);
                                vzVarK = k(xmlPullParserNewPullParser);
                            }
                            vz vzVar = vzVarK;
                            h79 h79Var = h79VarE;
                            int i5 = iC;
                            if (b(name)) {
                                if (TtmlNode.TAG_HEAD.equals(name)) {
                                    f(xmlPullParserNewPullParser, map, i5, vzVar, map2, map3);
                                } else {
                                    try {
                                        jla jlaVarG = g(xmlPullParserNewPullParser, jlaVar, map2, h79Var);
                                        arrayDeque.push(jlaVarG);
                                        if (jlaVar != null) {
                                            if (jlaVar.m == null) {
                                                jlaVar.m = new ArrayList();
                                            }
                                            jlaVar.m.add(jlaVarG);
                                        }
                                    } catch (SubtitleDecoderException e2) {
                                        te6.K0("Suppressing parser error", e2);
                                        i4++;
                                    }
                                }
                                iC = i5;
                                h79VarE = h79Var;
                                vzVarK = vzVar;
                            } else {
                                te6.k0("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            }
                            i4++;
                            iC = i5;
                            h79VarE = h79Var;
                            vzVarK = vzVar;
                        } else if (eventType == 4) {
                            jlaVar.getClass();
                            jla jlaVarA = jla.a(xmlPullParserNewPullParser.getText());
                            if (jlaVar.m == null) {
                                jlaVar.m = new ArrayList();
                            }
                            jlaVar.m.add(jlaVarA);
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                                jla jlaVar2 = (jla) arrayDeque.peek();
                                jlaVar2.getClass();
                                x72Var = new x72(jlaVar2, map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    } catch (IOException e3) {
                        e = e3;
                        l2c.q("Unexpected error when reading input.", e);
                        return k1aVar;
                    } catch (XmlPullParserException e4) {
                        e = e4;
                        l2c.q("Unable to decode source", e);
                        return k1aVar;
                    }
                } else {
                    k1aVar = k1aVar2;
                    if (eventType == 2) {
                        i4++;
                    } else if (eventType == 3) {
                        i4--;
                    }
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                k1aVar2 = k1aVar;
            }
            k1aVar = k1aVar2;
            x72Var.getClass();
            return x72Var;
        } catch (IOException e5) {
            e = e5;
            k1aVar = k1aVar2;
        } catch (XmlPullParserException e6) {
            e = e6;
            k1aVar = k1aVar2;
        }
    }

    @Override // defpackage.z1a
    public final int q() {
        return 1;
    }
}
