package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.a1;
import com.google.common.collect.a2;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tiktok.util.TTConst;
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
public final class ila extends vl9 {
    public static final Pattern n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern t = Pattern.compile("^(\\d+) (\\d+)$");
    public static final h79 u = new h79(30.0f, 1, 1);
    public static final a0b v = new a0b(15, 8);
    public final XmlPullParserFactory m;

    public ila() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.m = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            x7c.o("Couldn't create XmlPullParserFactory instance", e);
            throw null;
        }
    }

    public static pla e(pla plaVar) {
        return plaVar == null ? new pla() : plaVar;
    }

    public static boolean f(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals(TtmlNode.TAG_BODY) || str.equals(TtmlNode.TAG_DIV) || str.equals("p") || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals("style") || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals(TtmlNode.TAG_REGION) || str.equals(TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static a0b g(XmlPullParser xmlPullParser, a0b a0bVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return a0bVar;
        }
        Matcher matcher = t.matcher(attributeValue);
        if (!matcher.matches()) {
            "Ignoring malformed cell resolution: ".concat(attributeValue);
            hw6.u0();
            return a0bVar;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i2 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i3 = Integer.parseInt(strGroup2);
            if (i2 != 0 && i3 != 0) {
                return new a0b(i3, 8);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + i2 + " " + i3);
        } catch (NumberFormatException unused) {
            "Ignoring malformed cell resolution: ".concat(attributeValue);
            hw6.u0();
            return a0bVar;
        }
    }

    public static void h(String str, pla plaVar) throws SubtitleDecoderException {
        Matcher matcher;
        int i2 = iya.a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException(js1.k(new StringBuilder("Invalid number of entries for fontSize: "), ".", strArrSplit.length));
            }
            matcher = pattern.matcher(strArrSplit[1]);
            hw6.u0();
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException(yz0.h("Invalid expression for fontSize: '", str, "'."));
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                plaVar.j = 3;
                break;
            case "em":
                plaVar.j = 2;
                break;
            case "px":
                plaVar.j = 1;
                break;
            default:
                throw new SubtitleDecoderException(yz0.h("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        plaVar.k = Float.parseFloat(strGroup2);
    }

    public static h79 i(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i3 = iya.a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f = 1.0f;
        }
        h79 h79Var = u;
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
        return new h79(i2 * f, i4, i5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    /* JADX WARN: Code duplicated, block: B:46:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0120  */
    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x0161  */
    /* JADX WARN: Code duplicated, block: B:57:0x016a  */
    /* JADX WARN: Code duplicated, block: B:58:0x016f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0178  */
    /* JADX WARN: Code duplicated, block: B:62:0x018a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0199  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01af  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0 A[PHI: r13
      0x01c0: PHI (r13v2 int) = (r13v1 int), (r13v0 int) binds: [B:81:0x01c3, B:77:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01da  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e4  */
    public static void j(XmlPullParser xmlPullParser, HashMap map, a0b a0bVar, vz vzVar, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strW;
        float f;
        float f2;
        String strW2;
        Matcher matcher;
        Matcher matcher2;
        float f3;
        float f4;
        String strW3;
        int i2;
        String strW4;
        int i3;
        nla nlaVar;
        String strD0;
        String strD1;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (sa2.F(xmlPullParser, "style")) {
                String strW5 = sa2.w(xmlPullParser, "style");
                pla plaVarL = l(xmlPullParser, new pla());
                if (strW5 != null) {
                    String strTrim = strW5.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i4 = iya.a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str : strArrSplit) {
                        plaVarL.a((pla) map.get(str));
                    }
                }
                String str2 = plaVarL.l;
                if (str2 != null) {
                    map.put(str2, plaVarL);
                }
            } else if (sa2.F(xmlPullParser, TtmlNode.TAG_REGION)) {
                String strW6 = sa2.w(xmlPullParser, "id");
                if (strW6 != null) {
                    String strW7 = sa2.w(xmlPullParser, "origin");
                    if (strW7 != null) {
                        Pattern pattern = r;
                        Matcher matcher3 = pattern.matcher(strW7);
                        Pattern pattern2 = s;
                        Matcher matcher4 = pattern2.matcher(strW7);
                        int i5 = 2;
                        if (matcher3.matches()) {
                            try {
                                String strGroup = matcher3.group(1);
                                strGroup.getClass();
                                float f5 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher3.group(2);
                                strGroup2.getClass();
                                f = Float.parseFloat(strGroup2) / 100.0f;
                                f2 = f5;
                                strW2 = sa2.w(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                                if (strW2 != null) {
                                    matcher = pattern.matcher(strW2);
                                    matcher2 = pattern2.matcher(strW2);
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            f3 = Float.parseFloat(strGroup3) / 100.0f;
                                            String strGroup4 = matcher.group(2);
                                            strGroup4.getClass();
                                            f4 = Float.parseFloat(strGroup4) / 100.0f;
                                        } catch (NumberFormatException unused) {
                                            "Ignoring region with malformed extent: ".concat(strW7);
                                            hw6.u0();
                                            nlaVar = null;
                                        }
                                    } else if (matcher2.matches()) {
                                        "Ignoring region with unsupported extent: ".concat(strW7);
                                        hw6.u0();
                                    } else if (vzVar == null) {
                                        "Ignoring region with missing tts:extent: ".concat(strW7);
                                        hw6.u0();
                                    } else {
                                        try {
                                            String strGroup5 = matcher2.group(1);
                                            strGroup5.getClass();
                                            int i6 = Integer.parseInt(strGroup5);
                                            String strGroup6 = matcher2.group(2);
                                            strGroup6.getClass();
                                            int i7 = Integer.parseInt(strGroup6);
                                            float f6 = i6 / vzVar.b;
                                            f4 = i7 / vzVar.c;
                                            f3 = f6;
                                        } catch (NumberFormatException unused2) {
                                            "Ignoring region with malformed extent: ".concat(strW7);
                                            hw6.u0();
                                            nlaVar = null;
                                        }
                                    }
                                    strW3 = sa2.w(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                    if (strW3 != null) {
                                        strD1 = ofa.d0(strW3);
                                        strD1.getClass();
                                        if (!strD1.equals(TtmlNode.CENTER)) {
                                            f += f4 / 2.0f;
                                            i2 = 1;
                                        } else if (strD1.equals("after")) {
                                            f += f4;
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    float f7 = 1.0f / a0bVar.b;
                                    strW4 = sa2.w(xmlPullParser, "writingMode");
                                    if (strW4 != null) {
                                        strD0 = ofa.d0(strW4);
                                        strD0.getClass();
                                        switch (strD0) {
                                            case "tb":
                                            case "tblr":
                                                i3 = i5;
                                                break;
                                            case "tbrl":
                                                i3 = 1;
                                                break;
                                            default:
                                                i5 = Integer.MIN_VALUE;
                                                i3 = i5;
                                                break;
                                        }
                                    } else {
                                        i5 = Integer.MIN_VALUE;
                                        i3 = i5;
                                    }
                                    nlaVar = new nla(strW6, f2, f, 0, i2, f3, f4, 1, f7, i3);
                                } else {
                                    hw6.u0();
                                }
                            } catch (NumberFormatException unused3) {
                                "Ignoring region with malformed origin: ".concat(strW7);
                                hw6.u0();
                            }
                        } else if (!matcher4.matches()) {
                            "Ignoring region with unsupported origin: ".concat(strW7);
                            hw6.u0();
                        } else if (vzVar == null) {
                            "Ignoring region with missing tts:extent: ".concat(strW7);
                            hw6.u0();
                        } else {
                            try {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i8 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                int i9 = Integer.parseInt(strGroup8);
                                f2 = i8 / vzVar.b;
                                f = i9 / vzVar.c;
                                strW2 = sa2.w(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                                if (strW2 != null) {
                                    matcher = pattern.matcher(strW2);
                                    matcher2 = pattern2.matcher(strW2);
                                    if (matcher.matches()) {
                                        String strGroup9 = matcher.group(1);
                                        strGroup9.getClass();
                                        f3 = Float.parseFloat(strGroup9) / 100.0f;
                                        String strGroup10 = matcher.group(2);
                                        strGroup10.getClass();
                                        f4 = Float.parseFloat(strGroup10) / 100.0f;
                                    } else if (matcher2.matches()) {
                                        "Ignoring region with unsupported extent: ".concat(strW7);
                                        hw6.u0();
                                    } else if (vzVar == null) {
                                        "Ignoring region with missing tts:extent: ".concat(strW7);
                                        hw6.u0();
                                    } else {
                                        String strGroup11 = matcher2.group(1);
                                        strGroup11.getClass();
                                        int i10 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher2.group(2);
                                        strGroup12.getClass();
                                        int i11 = Integer.parseInt(strGroup12);
                                        float f8 = i10 / vzVar.b;
                                        f4 = i11 / vzVar.c;
                                        f3 = f8;
                                    }
                                    strW3 = sa2.w(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                    if (strW3 != null) {
                                        strD1 = ofa.d0(strW3);
                                        strD1.getClass();
                                        if (!strD1.equals(TtmlNode.CENTER)) {
                                            f += f4 / 2.0f;
                                            i2 = 1;
                                        } else if (strD1.equals("after")) {
                                            i2 = 0;
                                        } else {
                                            f += f4;
                                            i2 = 2;
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    float f9 = 1.0f / a0bVar.b;
                                    strW4 = sa2.w(xmlPullParser, "writingMode");
                                    if (strW4 != null) {
                                        strD0 = ofa.d0(strW4);
                                        strD0.getClass();
                                        switch (strD0) {
                                            case 3694:
                                                if (strD0.equals("tb")) {
                                                }
                                                break;
                                            case 3553396:
                                                if (strD0.equals("tblr")) {
                                                }
                                                break;
                                            case 3553576:
                                                if (strD0.equals("tbrl")) {
                                                }
                                                break;
                                        }
                                        /*  JADX ERROR: Method code generation error
                                            java.lang.NullPointerException: Switch insn not found in header
                                            	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:216)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:295)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:274)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 602
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ila.j(org.xmlpull.v1.XmlPullParser, java.util.HashMap, a0b, vz, java.util.HashMap, java.util.HashMap):void");
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
                                    public static kla k(XmlPullParser xmlPullParser, kla klaVar, HashMap map, h79 h79Var) throws SubtitleDecoderException {
                                        long j;
                                        String[] strArrSplit;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        String[] strArr = null;
                                        pla plaVarL = l(xmlPullParser, null);
                                        String strSubstring = null;
                                        String str = "";
                                        long jM = C.TIME_UNSET;
                                        long jM2 = C.TIME_UNSET;
                                        long jM3 = C.TIME_UNSET;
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
                                                    jM3 = m(attributeValue, h79Var);
                                                    break;
                                                case "end":
                                                    jM2 = m(attributeValue, h79Var);
                                                    break;
                                                case "begin":
                                                    jM = m(attributeValue, h79Var);
                                                    break;
                                                case "style":
                                                    String strTrim = attributeValue.trim();
                                                    if (strTrim.isEmpty()) {
                                                        strArrSplit = new String[0];
                                                    } else {
                                                        int i3 = iya.a;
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
                                        if (klaVar != null) {
                                            long j2 = klaVar.d;
                                            if (j2 != C.TIME_UNSET) {
                                                if (jM != C.TIME_UNSET) {
                                                    jM += j2;
                                                }
                                                if (jM2 != C.TIME_UNSET) {
                                                    jM2 += j2;
                                                }
                                            }
                                        }
                                        if (jM2 != C.TIME_UNSET) {
                                            j = jM2;
                                        } else {
                                            if (jM3 != C.TIME_UNSET) {
                                                jM2 = jM + jM3;
                                            } else if (klaVar != null) {
                                                long j3 = klaVar.e;
                                                if (j3 != C.TIME_UNSET) {
                                                    j = j3;
                                                }
                                            }
                                            j = jM2;
                                        }
                                        return new kla(xmlPullParser.getName(), null, jM, j, plaVarL, strArr, str, strSubstring, klaVar);
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:112:0x0184  */
                                    /* JADX WARN: Code duplicated, block: B:137:0x01f1  */
                                    /* JADX WARN: Code duplicated, block: B:139:0x0205  */
                                    /* JADX WARN: Code duplicated, block: B:145:0x0213  */
                                    /* JADX WARN: Code duplicated, block: B:148:0x0221  */
                                    /* JADX WARN: Code duplicated, block: B:153:0x0241  */
                                    /* JADX WARN: Code duplicated, block: B:155:0x024e  */
                                    /* JADX WARN: Code duplicated, block: B:156:0x0253  */
                                    /* JADX WARN: Code duplicated, block: B:159:0x025f  */
                                    /* JADX WARN: Code duplicated, block: B:162:0x0265  */
                                    /* JADX WARN: Code duplicated, block: B:165:0x026f  */
                                    /* JADX WARN: Code duplicated, block: B:169:0x0281  */
                                    /* JADX WARN: Code duplicated, block: B:170:0x0286  */
                                    /* JADX WARN: Code duplicated, block: B:173:0x0292  */
                                    /* JADX WARN: Code duplicated, block: B:175:0x0297  */
                                    /* JADX WARN: Code duplicated, block: B:178:0x029d  */
                                    /* JADX WARN: Code duplicated, block: B:181:0x02a7  */
                                    /* JADX WARN: Code duplicated, block: B:183:0x02af  */
                                    /* JADX WARN: Code duplicated, block: B:184:0x02b1  */
                                    /* JADX WARN: Code duplicated, block: B:6:0x001f  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
                                    public static pla l(XmlPullParser xmlPullParser, pla plaVar) {
                                        byte b;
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
                                        s9a s9aVar;
                                        String str3;
                                        int iHashCode3;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        pla plaVarE = plaVar;
                                        for (int i4 = 0; i4 < attributeCount; i4++) {
                                            String attributeValue = xmlPullParser.getAttributeValue(i4);
                                            String attributeName = xmlPullParser.getAttributeName(i4);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "fontStyle":
                                                    b = 0;
                                                    break;
                                                case "fontFamily":
                                                    b = 1;
                                                    break;
                                                case "textAlign":
                                                    b = 2;
                                                    break;
                                                case "textDecoration":
                                                    b = 3;
                                                    break;
                                                case "fontWeight":
                                                    b = 4;
                                                    break;
                                                case "id":
                                                    b = 5;
                                                    break;
                                                case "ruby":
                                                    b = 6;
                                                    break;
                                                case "color":
                                                    b = 7;
                                                    break;
                                                case "shear":
                                                    b = 8;
                                                    break;
                                                case "textCombine":
                                                    b = 9;
                                                    break;
                                                case "fontSize":
                                                    b = 10;
                                                    break;
                                                case "textEmphasis":
                                                    b = 11;
                                                    break;
                                                case "rubyPosition":
                                                    b = 12;
                                                    break;
                                                case "backgroundColor":
                                                    b = 13;
                                                    break;
                                                case "multiRowAlign":
                                                    b = 14;
                                                    break;
                                                default:
                                                    b = -1;
                                                    break;
                                            }
                                            Layout.Alignment alignment = null;
                                            switch (b) {
                                                case 0:
                                                    plaVarE = e(plaVarE);
                                                    plaVarE.f3892i = TtmlNode.ITALIC.equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 1:
                                                    plaVarE = e(plaVarE);
                                                    plaVarE.a = attributeValue;
                                                    break;
                                                case 2:
                                                    plaVarE = e(plaVarE);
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
                                                    plaVarE.o = alignment;
                                                    break;
                                                case 3:
                                                    String strD1 = ofa.d0(attributeValue);
                                                    strD1.getClass();
                                                    switch (strD1) {
                                                        case "nounderline":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.g = 0;
                                                            break;
                                                        case "underline":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.g = 1;
                                                            break;
                                                        case "nolinethrough":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.f = 0;
                                                            break;
                                                        case "linethrough":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.f = 1;
                                                            break;
                                                    }
                                                    break;
                                                case 4:
                                                    plaVarE = e(plaVarE);
                                                    plaVarE.f3891h = TtmlNode.BOLD.equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 5:
                                                    if ("style".equals(xmlPullParser.getName())) {
                                                        plaVarE = e(plaVarE);
                                                        plaVarE.l = attributeValue;
                                                    }
                                                    break;
                                                case 6:
                                                    String strD2 = ofa.d0(attributeValue);
                                                    strD2.getClass();
                                                    switch (strD2) {
                                                        case "baseContainer":
                                                        case "base":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.m = 2;
                                                            break;
                                                        case "container":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.m = 1;
                                                            break;
                                                        case "delimiter":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.m = 4;
                                                            break;
                                                        case "textContainer":
                                                        case "text":
                                                            plaVarE = e(plaVarE);
                                                            plaVarE.m = 3;
                                                            break;
                                                    }
                                                    break;
                                                case 7:
                                                    plaVarE = e(plaVarE);
                                                    try {
                                                        plaVarE.b = td1.a(attributeValue, false);
                                                        plaVarE.c = true;
                                                    } catch (IllegalArgumentException unused) {
                                                        hw6.u0();
                                                    }
                                                    break;
                                                case 8:
                                                    pla plaVarE2 = e(plaVarE);
                                                    Matcher matcher = q.matcher(attributeValue);
                                                    float fMin = Float.MAX_VALUE;
                                                    if (matcher.matches()) {
                                                        try {
                                                            String strGroup = matcher.group(1);
                                                            strGroup.getClass();
                                                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                                                        } catch (NumberFormatException e) {
                                                            hw6.v0("Failed to parse shear: " + attributeValue, e);
                                                        }
                                                    } else {
                                                        hw6.u0();
                                                    }
                                                    plaVarE2.s = fMin;
                                                    plaVarE = plaVarE2;
                                                    break;
                                                case 9:
                                                    String strD3 = ofa.d0(attributeValue);
                                                    strD3.getClass();
                                                    if (strD3.equals("all")) {
                                                        plaVarE = e(plaVarE);
                                                        plaVarE.q = 1;
                                                    } else if (strD3.equals("none")) {
                                                        plaVarE = e(plaVarE);
                                                        plaVarE.q = 0;
                                                    }
                                                    break;
                                                case 10:
                                                    try {
                                                        plaVarE = e(plaVarE);
                                                        h(attributeValue, plaVarE);
                                                    } catch (SubtitleDecoderException unused2) {
                                                        hw6.u0();
                                                    }
                                                    break;
                                                case 11:
                                                    plaVarE = e(plaVarE);
                                                    Pattern pattern = s9a.d;
                                                    if (attributeValue == null) {
                                                        s9aVar = null;
                                                    } else {
                                                        String strD4 = ofa.d0(attributeValue.trim());
                                                        if (strD4.isEmpty()) {
                                                            s9aVar = null;
                                                        } else {
                                                            ImmutableSet immutableSetCopyOf = ImmutableSet.copyOf(TextUtils.split(strD4, s9a.d));
                                                            a1 a1Var3 = new a1(a2.h(s9a.f4105h, immutableSetCopyOf));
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
                                                                xf9VarH = a2.h(s9a.e, immutableSetCopyOf);
                                                                if (xf9VarH.isEmpty()) {
                                                                    xf9VarH2 = a2.h(s9a.g, immutableSetCopyOf);
                                                                    xf9VarH3 = a2.h(s9a.f, immutableSetCopyOf);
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
                                                                                s9aVar = new s9a(i3, i5, i2);
                                                                            } else {
                                                                                str2.equals("circle");
                                                                            }
                                                                            i3 = 1;
                                                                            s9aVar = new s9a(i3, i5, i2);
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
                                                                            s9aVar = new s9a(i3, i5, i2);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i3 = 1;
                                                                        s9aVar = new s9a(i3, i5, i2);
                                                                    } else {
                                                                        s9aVar = new s9a(-1, 0, i2);
                                                                    }
                                                                } else {
                                                                    str3 = (String) new a1(xf9VarH).next();
                                                                    iHashCode3 = str3.hashCode();
                                                                    if (iHashCode3 != 3005871) {
                                                                        int i6 = (iHashCode3 != 3387192 && str3.equals("none")) ? 0 : -1;
                                                                        s9aVar = new s9a(i6, 0, i2);
                                                                    } else {
                                                                        str3.equals(TTConst.TRACK_TYPE_AUTO);
                                                                    }
                                                                    s9aVar = new s9a(i6, 0, i2);
                                                                }
                                                            } else {
                                                                str4.equals("before");
                                                            }
                                                            i2 = 1;
                                                            xf9VarH = a2.h(s9a.e, immutableSetCopyOf);
                                                            if (xf9VarH.isEmpty()) {
                                                                str3 = (String) new a1(xf9VarH).next();
                                                                iHashCode3 = str3.hashCode();
                                                                if (iHashCode3 != 3005871) {
                                                                    if (iHashCode3 != 3387192) {
                                                                    }
                                                                    s9aVar = new s9a(i6, 0, i2);
                                                                } else {
                                                                    str3.equals(TTConst.TRACK_TYPE_AUTO);
                                                                }
                                                                s9aVar = new s9a(i6, 0, i2);
                                                            } else {
                                                                xf9VarH2 = a2.h(s9a.g, immutableSetCopyOf);
                                                                xf9VarH3 = a2.h(s9a.f, immutableSetCopyOf);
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
                                                                            s9aVar = new s9a(i3, i5, i2);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i3 = 1;
                                                                        s9aVar = new s9a(i3, i5, i2);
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
                                                                        s9aVar = new s9a(i3, i5, i2);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i3 = 1;
                                                                    s9aVar = new s9a(i3, i5, i2);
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
                                                                            s9aVar = new s9a(i3, i5, i2);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i3 = 1;
                                                                        s9aVar = new s9a(i3, i5, i2);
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
                                                                        s9aVar = new s9a(i3, i5, i2);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i3 = 1;
                                                                    s9aVar = new s9a(i3, i5, i2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    plaVarE.r = s9aVar;
                                                    break;
                                                case 12:
                                                    String strD5 = ofa.d0(attributeValue);
                                                    strD5.getClass();
                                                    if (strD5.equals("before")) {
                                                        plaVarE = e(plaVarE);
                                                        plaVarE.n = 1;
                                                    } else if (strD5.equals("after")) {
                                                        plaVarE = e(plaVarE);
                                                        plaVarE.n = 2;
                                                    }
                                                    break;
                                                case 13:
                                                    plaVarE = e(plaVarE);
                                                    try {
                                                        plaVarE.d = td1.a(attributeValue, false);
                                                        plaVarE.e = true;
                                                    } catch (IllegalArgumentException unused3) {
                                                        hw6.u0();
                                                    }
                                                    break;
                                                case 14:
                                                    plaVarE = e(plaVarE);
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
                                                    plaVarE.p = alignment;
                                                    break;
                                            }
                                        }
                                        return plaVarE;
                                    }

                                    public static long m(String str, h79 h79Var) throws SubtitleDecoderException {
                                        double d;
                                        double d2;
                                        Matcher matcher = n.matcher(str);
                                        if (matcher.matches()) {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            double d3 = Long.parseLong(strGroup) * 3600;
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            double d4 = d3 + (Long.parseLong(strGroup2) * 60);
                                            String strGroup3 = matcher.group(3);
                                            strGroup3.getClass();
                                            double d5 = d4 + Long.parseLong(strGroup3);
                                            String strGroup4 = matcher.group(4);
                                            double d6 = d5 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
                                            String strGroup5 = matcher.group(5);
                                            double d7 = d6 + (strGroup5 != null ? Long.parseLong(strGroup5) / h79Var.a : 0.0d);
                                            String strGroup6 = matcher.group(6);
                                            return (long) ((d7 + (strGroup6 != null ? (Long.parseLong(strGroup6) / ((double) h79Var.b)) / ((double) h79Var.a) : 0.0d)) * 1000000.0d);
                                        }
                                        Matcher matcher2 = o.matcher(str);
                                        if (!matcher2.matches()) {
                                            throw new SubtitleDecoderException(jl5.h("Malformed time expression: ", str));
                                        }
                                        String strGroup7 = matcher2.group(1);
                                        strGroup7.getClass();
                                        double d8 = Double.parseDouble(strGroup7);
                                        String strGroup8 = matcher2.group(2);
                                        strGroup8.getClass();
                                        switch (strGroup8) {
                                            case "f":
                                                d = h79Var.a;
                                                d8 /= d;
                                                return (long) (d8 * 1000000.0d);
                                            case "h":
                                                d2 = 3600.0d;
                                                break;
                                            case "m":
                                                d2 = 60.0d;
                                                break;
                                            case "t":
                                                d = h79Var.c;
                                                d8 /= d;
                                                return (long) (d8 * 1000000.0d);
                                            case "ms":
                                                d = 1000.0d;
                                                d8 /= d;
                                                return (long) (d8 * 1000000.0d);
                                            default:
                                                return (long) (d8 * 1000000.0d);
                                        }
                                        d8 *= d2;
                                        return (long) (d8 * 1000000.0d);
                                    }

                                    public static vz n(XmlPullParser xmlPullParser) {
                                        String strW = sa2.w(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                                        if (strW == null) {
                                            return null;
                                        }
                                        Matcher matcher = s.matcher(strW);
                                        if (!matcher.matches()) {
                                            "Ignoring non-pixel tts extent: ".concat(strW);
                                            hw6.u0();
                                            return null;
                                        }
                                        try {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            int i2 = Integer.parseInt(strGroup);
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            return new vz(i2, Integer.parseInt(strGroup2), 9);
                                        } catch (NumberFormatException unused) {
                                            "Ignoring malformed tts extent: ".concat(strW);
                                            hw6.u0();
                                            return null;
                                        }
                                    }

                                    @Override // defpackage.vl9
                                    public final l1a b(byte[] bArr, int i2, boolean z) throws SubtitleDecoderException {
                                        l1a l1aVar;
                                        HashMap map;
                                        HashMap map2;
                                        HashMap map3;
                                        l1a l1aVar2 = null;
                                        try {
                                            try {
                                                XmlPullParser xmlPullParserNewPullParser = this.m.newPullParser();
                                                HashMap map4 = new HashMap();
                                                HashMap map5 = new HashMap();
                                                HashMap map6 = new HashMap();
                                                map5.put("", new nla("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
                                                xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i2), null);
                                                ArrayDeque arrayDeque = new ArrayDeque();
                                                int eventType = xmlPullParserNewPullParser.getEventType();
                                                h79 h79VarI = u;
                                                a0b a0bVar = v;
                                                oc2 oc2Var = null;
                                                vz vzVarN = null;
                                                int i3 = 0;
                                                a0b a0bVarG = a0bVar;
                                                while (eventType != 1) {
                                                    kla klaVar = (kla) arrayDeque.peek();
                                                    l1aVar = l1aVar2;
                                                    if (i3 == 0) {
                                                        try {
                                                            String name = xmlPullParserNewPullParser.getName();
                                                            HashMap map7 = map4;
                                                            if (eventType == 2) {
                                                                if (TtmlNode.TAG_TT.equals(name)) {
                                                                    h79VarI = i(xmlPullParserNewPullParser);
                                                                    a0bVarG = g(xmlPullParserNewPullParser, a0bVar);
                                                                    vzVarN = n(xmlPullParserNewPullParser);
                                                                }
                                                                h79 h79Var = h79VarI;
                                                                vz vzVar = vzVarN;
                                                                if (f(name)) {
                                                                    if (TtmlNode.TAG_HEAD.equals(name)) {
                                                                        j(xmlPullParserNewPullParser, map7, a0bVarG, vzVar, map5, map6);
                                                                        map = map6;
                                                                        map2 = map5;
                                                                        map3 = map7;
                                                                    } else {
                                                                        map = map6;
                                                                        map2 = map5;
                                                                        map3 = map7;
                                                                        try {
                                                                            kla klaVarK = k(xmlPullParserNewPullParser, klaVar, map2, h79Var);
                                                                            arrayDeque.push(klaVarK);
                                                                            if (klaVar != null) {
                                                                                if (klaVar.m == null) {
                                                                                    klaVar.m = new ArrayList();
                                                                                }
                                                                                klaVar.m.add(klaVarK);
                                                                            }
                                                                        } catch (SubtitleDecoderException e) {
                                                                            hw6.v0("Suppressing parser error", e);
                                                                            i3++;
                                                                        }
                                                                    }
                                                                    vzVarN = vzVar;
                                                                    h79VarI = h79Var;
                                                                } else {
                                                                    hw6.h0("TtmlDecoder", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                                                                    i3++;
                                                                    vzVarN = vzVar;
                                                                    map = map6;
                                                                    h79VarI = h79Var;
                                                                    map2 = map5;
                                                                    map3 = map7;
                                                                }
                                                            } else {
                                                                map = map6;
                                                                map2 = map5;
                                                                map3 = map7;
                                                                if (eventType == 4) {
                                                                    klaVar.getClass();
                                                                    kla klaVarA = kla.a(xmlPullParserNewPullParser.getText());
                                                                    if (klaVar.m == null) {
                                                                        klaVar.m = new ArrayList();
                                                                    }
                                                                    klaVar.m.add(klaVarA);
                                                                } else if (eventType == 3) {
                                                                    if (xmlPullParserNewPullParser.getName().equals(TtmlNode.TAG_TT)) {
                                                                        kla klaVar2 = (kla) arrayDeque.peek();
                                                                        klaVar2.getClass();
                                                                        oc2Var = new oc2(klaVar2, map3, map2, map);
                                                                    }
                                                                    arrayDeque.pop();
                                                                }
                                                            }
                                                        } catch (IOException e2) {
                                                            e = e2;
                                                            l2c.q("Unexpected error when reading input.", e);
                                                            return l1aVar;
                                                        }
                                                    } else {
                                                        map = map6;
                                                        map2 = map5;
                                                        map3 = map4;
                                                        if (eventType == 2) {
                                                            i3++;
                                                        } else if (eventType == 3) {
                                                            i3--;
                                                        }
                                                    }
                                                    xmlPullParserNewPullParser.next();
                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                    l1aVar2 = l1aVar;
                                                    map4 = map3;
                                                    map5 = map2;
                                                    map6 = map;
                                                }
                                                l1aVar = l1aVar2;
                                                if (oc2Var != null) {
                                                    return oc2Var;
                                                }
                                                throw new SubtitleDecoderException("No TTML subtitles found");
                                            } catch (IOException e3) {
                                                e = e3;
                                                l1aVar = l1aVar2;
                                            }
                                        } catch (XmlPullParserException e4) {
                                            throw new SubtitleDecoderException("Unable to decode source", e4);
                                        }
                                    }
                                }
