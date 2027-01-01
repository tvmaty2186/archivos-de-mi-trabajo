package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.applovin.sdk.AppLovinMediationProvider;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class c02 extends DefaultHandler implements kl7 {
    public static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern c = Pattern.compile("CC([1-4])=.*");
    public static final Pattern d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final int[] e = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};
    public static final int[] f = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    public final XmlPullParserFactory a;

    public c02() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            x7c.o("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static long a(ArrayList arrayList, long j, long j2, int i2, long j3) {
        int i3;
        if (i2 >= 0) {
            i3 = i2 + 1;
        } else {
            int i4 = jya.a;
            i3 = (int) ((((j3 - j) + j2) - 1) / j2);
        }
        for (int i5 = 0; i5 < i3; i5++) {
            arrayList.add(new ga9(j, j2));
            j += j2;
        }
        return j;
    }

    public static void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i2 = 1;
            while (i2 != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i2++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i2--;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093 A[PHI: r13
      0x0093: PHI (r13v30 int) = (r13v5 int), (r13v8 int), (r13v33 int) binds: [B:128:0x01a3, B:120:0x0190, B:47:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    public static int c(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        int i2 = 5;
        byte b2 = 4;
        int i3 = 0;
        int i4 = -1;
        switch (attributeValue) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                iBitCount = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (iBitCount > 0 && iBitCount < 33) {
                    i4 = iBitCount;
                    break;
                }
                break;
            case "tag:dolby.com,2015:dash:audio_channel_configuration:2015":
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null && attributeValue3.length() == 6) {
                    int i5 = Integer.parseInt(attributeValue3, 16);
                    if ((8388608 & i5) != 0) {
                        String[] strArrZ = jya.Z(str);
                        if (strArrZ.length != 0) {
                            List listR = wj1.m('.').r(ofa.d0(strArrZ[0].trim()));
                            if (listR.size() == 4 && ((String) listR.get(0)).equals("ac-4")) {
                                String str2 = (String) listR.get(3);
                                str2.getClass();
                                if (str2.equals("03")) {
                                    i4 = 18;
                                    break;
                                } else if (str2.equals("04")) {
                                    i4 = 21;
                                    break;
                                }
                            }
                        }
                    } else {
                        iBitCount = 0;
                        while (true) {
                            int[] iArr = e;
                            if (i3 >= iArr.length) {
                                break;
                            }
                            iBitCount += ((i5 >> i3) & 1) * iArr[i3];
                            i3++;
                        }
                        if (iBitCount != 0) {
                            i4 = iBitCount;
                            break;
                        }
                    }
                }
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue4 != null) {
                    i4 = Integer.parseInt(attributeValue4);
                    break;
                }
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue5 != null) {
                    String strD0 = ofa.d0(attributeValue5);
                    strD0.getClass();
                    switch (strD0.hashCode()) {
                        case 1596796:
                            b2 = !strD0.equals("4000") ? (byte) -1 : (byte) 0;
                            break;
                        case 2937391:
                            b2 = !strD0.equals("a000") ? (byte) -1 : (byte) 1;
                            break;
                        case 3094034:
                            b2 = !strD0.equals("f800") ? (byte) -1 : (byte) 2;
                            break;
                        case 3094035:
                            b2 = !strD0.equals("f801") ? (byte) -1 : (byte) 3;
                            break;
                        case 3133436:
                            if (!strD0.equals("fa01")) {
                                b2 = -1;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        case 0:
                            i2 = 1;
                            break;
                        case 1:
                            i2 = 2;
                            break;
                        case 2:
                            break;
                        case 3:
                            i2 = 6;
                            break;
                        case 4:
                            i2 = 8;
                            break;
                        default:
                            i2 = -1;
                            break;
                    }
                } else {
                    i2 = -1;
                }
                i4 = i2;
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                String attributeValue6 = xmlPullParser.getAttributeValue(null, "value");
                int i6 = attributeValue6 == null ? -1 : Integer.parseInt(attributeValue6);
                if (i6 >= 0) {
                    int[] iArr2 = f;
                    if (i6 < iArr2.length) {
                        i4 = iArr2[i6];
                        break;
                    }
                }
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                String attributeValue7 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue7 != null && (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue7, 16))) != 0) {
                    i4 = iBitCount;
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!d12.I(xmlPullParser, "AudioChannelConfiguration"));
        return i4;
    }

    public static long d(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList f(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : z ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i3 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!d12.I(xmlPullParser, "BaseURL"));
        if (text != null && e94.z(text)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = text;
            }
            nh0[] nh0VarArr = {new nh0(text, attributeValue3, i2, i3)};
            rv.k(1, "arraySize");
            ArrayList arrayList2 = new ArrayList(a.e(6L));
            Collections.addAll(arrayList2, nh0VarArr);
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            nh0 nh0Var = (nh0) arrayList.get(i4);
            String strJ = e94.J(nh0Var.a, text);
            String str = attributeValue3 == null ? strJ : attributeValue3;
            if (z) {
                i2 = nh0Var.c;
                i3 = nh0Var.d;
                str = nh0Var.b;
            }
            arrayList3.add(new nh0(strJ, str, i2, i3));
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:81:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x013d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0160  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static Pair g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? text;
        ?? J;
        UUID uuid3;
        String attributeValue2;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue3 != null) {
            String strD0 = ofa.d0(attributeValue3);
            strD0.getClass();
            switch (strD0) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = hw0.c;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    J = uuid2;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = hw0.e;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    J = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = hw0.d;
                    attributeValue = null;
                    uuid2 = null;
                    text = uuid2;
                    J = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= attributeCount) {
                            attributeValue2 = null;
                            break;
                        }
                        String attributeName = xmlPullParser.getAttributeName(i2);
                        int iIndexOf = attributeName.indexOf(58);
                        if (iIndexOf != -1) {
                            attributeName = attributeName.substring(iIndexOf + 1);
                        }
                        if (attributeName.equals("default_KID")) {
                            attributeValue2 = xmlPullParser.getAttributeValue(i2);
                            break;
                        }
                        i2++;
                    }
                    if (!TextUtils.isEmpty(attributeValue2) && !"00000000-0000-0000-0000-000000000000".equals(attributeValue2)) {
                        String[] strArrSplit = attributeValue2.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                            uuidArr[i3] = UUID.fromString(strArrSplit[i3]);
                        }
                        uuid = hw0.b;
                        text = 0;
                        J = ju1.j(uuid, uuidArr, null);
                        break;
                    } else {
                        te6.J0("Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        uuid2 = uuid;
                        text = uuid2;
                        J = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    text = uuid2;
                    J = uuid2;
                    break;
            }
        } else {
            attributeValue = null;
            uuid = null;
            uuid2 = uuid;
            text = uuid2;
            J = uuid2;
        }
        do {
            xmlPullParser.next();
            if ((d12.L(xmlPullParser, "clearkey:Laurl") || d12.L(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                J = J;
                text = xmlPullParser.getText();
            } else if (d12.L(xmlPullParser, "ms:laurl")) {
                J = J;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (J == 0 && xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                int iIndexOf2 = name.indexOf(58);
                if (iIndexOf2 != -1) {
                    name = name.substring(iIndexOf2 + 1);
                }
                if (name.equals("pssh") && xmlPullParser.next() == 4) {
                    byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                    si5 si5VarT = ju1.T(bArrDecode);
                    UUID uuid4 = si5VarT == null ? null : (UUID) si5VarT.b;
                    if (uuid4 == null) {
                        te6.J0("Skipping malformed cenc:pssh data");
                        uuid = uuid4;
                        J = 0;
                        text = text;
                    } else {
                        UUID uuid5 = uuid4;
                        J = bArrDecode;
                        uuid = uuid5;
                        text = text;
                    }
                } else if (J == 0) {
                    uuid3 = hw0.e;
                    if (!uuid3.equals(uuid)) {
                        b(xmlPullParser);
                        J = J;
                        text = text;
                    } else {
                        b(xmlPullParser);
                        J = J;
                        text = text;
                    }
                } else {
                    b(xmlPullParser);
                    J = J;
                    text = text;
                }
            } else if (J == 0) {
                uuid3 = hw0.e;
                if (!uuid3.equals(uuid) && d12.L(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    J = ju1.j(uuid3, null, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    b(xmlPullParser);
                    J = J;
                    text = text;
                }
            } else {
                b(xmlPullParser);
                J = J;
                text = text;
            }
        } while (!d12.I(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(uuid, text, MimeTypes.VIDEO_MP4, J) : null);
    }

    public static int h(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static if2 i(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!d12.I(xmlPullParser, str));
        return new if2(attributeValue, attributeValue2, str2);
    }

    public static long j(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j;
        }
        Matcher matcher = jya.f.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d2 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d3 = d2 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d4 = d3 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d5 = d4 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d6 = d5 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j2 = (long) ((d6 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j2 : j2;
    }

    public static float k(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = b.matcher(attributeValue);
            if (matcher.matches()) {
                int i2 = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i2 / Integer.parseInt(strGroup) : i2;
            }
        }
        return f2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:314:0x0975  */
    /* JADX WARN: Code duplicated, block: B:317:0x0985  */
    /* JADX WARN: Code duplicated, block: B:332:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:335:0x09d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:336:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:337:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:342:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:344:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:346:0x0a02  */
    /* JADX WARN: Code duplicated, block: B:347:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:358:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:360:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:365:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:367:0x0a6e  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a78  */
    /* JADX WARN: Code duplicated, block: B:371:0x0a82 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:372:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:373:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:375:0x0a8e  */
    /* JADX WARN: Code duplicated, block: B:376:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:379:0x0a99  */
    /* JADX WARN: Code duplicated, block: B:380:0x0a9b  */
    /* JADX WARN: Code duplicated, block: B:383:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:384:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:387:0x0aaf  */
    /* JADX WARN: Code duplicated, block: B:388:0x0ab1  */
    /* JADX WARN: Code duplicated, block: B:391:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:392:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:395:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:398:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:399:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:400:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:401:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:402:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:407:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:409:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:411:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:422:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:423:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:426:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:427:0x0b89  */
    /* JADX WARN: Code duplicated, block: B:430:0x0b92  */
    /* JADX WARN: Code duplicated, block: B:431:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:433:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:434:0x0bb2  */
    /* JADX WARN: Code duplicated, block: B:436:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:438:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:441:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:443:0x0bda A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:449:0x0c01  */
    /* JADX WARN: Code duplicated, block: B:451:0x0c09  */
    /* JADX WARN: Code duplicated, block: B:454:0x0c11  */
    /* JADX WARN: Code duplicated, block: B:456:0x0c23 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:462:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:464:0x0c4b  */
    /* JADX WARN: Code duplicated, block: B:466:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:469:0x0c5c  */
    /* JADX WARN: Code duplicated, block: B:470:0x0c5f  */
    /* JADX WARN: Code duplicated, block: B:473:0x0c78  */
    /* JADX WARN: Code duplicated, block: B:475:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:479:0x0c97  */
    /* JADX WARN: Code duplicated, block: B:481:0x0c9b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:482:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:483:0x0c9f  */
    /* JADX WARN: Code duplicated, block: B:487:0x0cc6 A[LOOP:11: B:248:0x0698->B:487:0x0cc6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:521:0x0e8b  */
    /* JADX WARN: Code duplicated, block: B:526:0x0ea4  */
    /* JADX WARN: Code duplicated, block: B:529:0x0eb0  */
    /* JADX WARN: Code duplicated, block: B:532:0x0ebf  */
    /* JADX WARN: Code duplicated, block: B:535:0x0ecb  */
    /* JADX WARN: Code duplicated, block: B:544:0x0ef4  */
    /* JADX WARN: Code duplicated, block: B:547:0x0efc  */
    /* JADX WARN: Code duplicated, block: B:552:0x0f23  */
    /* JADX WARN: Code duplicated, block: B:556:0x0f36  */
    /* JADX WARN: Code duplicated, block: B:558:0x0f42  */
    /* JADX WARN: Code duplicated, block: B:561:0x0f4a  */
    /* JADX WARN: Code duplicated, block: B:564:0x0f5a A[LOOP:9: B:559:0x0f44->B:564:0x0f5a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:567:0x0f68  */
    /* JADX WARN: Code duplicated, block: B:570:0x0f8a  */
    /* JADX WARN: Code duplicated, block: B:572:0x0fa0  */
    /* JADX WARN: Code duplicated, block: B:574:0x0fae  */
    /* JADX WARN: Code duplicated, block: B:580:0x0ffa A[LOOP:5: B:159:0x0415->B:580:0x0ffa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:690:0x13c1  */
    /* JADX WARN: Code duplicated, block: B:692:0x13c5  */
    /* JADX WARN: Code duplicated, block: B:694:0x13c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:696:0x13cc  */
    /* JADX WARN: Code duplicated, block: B:700:0x13da  */
    /* JADX WARN: Code duplicated, block: B:702:0x13ea  */
    /* JADX WARN: Code duplicated, block: B:704:0x13f1 A[LOOP:1: B:45:0x00dc->B:704:0x13f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:706:0x0b2c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:0x0fc7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x13bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:0x0e7a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:0x0fce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x0eea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:0x0f5d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:0x0f56 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:0x092a A[EDGE_INSN: B:730:0x092a->B:293:0x092a BREAK  A[LOOP:11: B:248:0x0698->B:487:0x0cc6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:0x09b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:0x0a18 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:0x0a47 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x0ada A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:0x0b4a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:749:0x0b45 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:750:0x0c47 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:753:0x0bfc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:755:0x0c47 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:0x0c44 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static a02 l(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        int i2;
        boolean z;
        int i3;
        int i4;
        long j;
        long j2;
        long j3;
        ArrayList arrayList;
        long j4;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        long j5;
        String str2;
        String str3;
        String str4;
        long j6;
        long j7;
        ByteArrayOutputStream byteArrayOutputStream;
        String str5;
        String str6;
        String str7;
        ArrayList arrayList4;
        long j8;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        ArrayList arrayList5;
        long j9;
        ArrayList arrayList6;
        int i5;
        ArrayList arrayList7;
        long j10;
        long j11;
        String text;
        long j12;
        int i6;
        int i7;
        String str13;
        String str14;
        long j13;
        long j14;
        ia9 ia9VarQ;
        int i8;
        String str15;
        String strE;
        String str16;
        String str17;
        long j15;
        String str18;
        String str19;
        int i9;
        int i10;
        ArrayList arrayList8;
        int i11;
        int iN;
        int i12;
        int i13;
        ia9 ia9Var;
        ArrayList arrayList9;
        int i14;
        ArrayList arrayList10;
        Pair pairCreate;
        mx3 mx3Var;
        int iIntValue;
        int iIntValue2;
        int i15;
        int i16;
        int i17;
        String str20;
        int i18;
        int i19;
        String str21;
        ia9 ha9Var;
        ArrayList arrayList11;
        int i20;
        int i21;
        boolean z2;
        if2 if2Var;
        String str22;
        String[] strArrSplit;
        if2 if2Var2;
        String str23;
        String str24;
        int i22;
        int iN2;
        if2 if2Var3;
        if2 if2Var4;
        String str25;
        int i23;
        String str26;
        int i24;
        String str27;
        int i25;
        ArrayList arrayList12;
        int i26;
        mx3 mx3VarA;
        String str28;
        String str29;
        ArrayList arrayList13;
        String str30;
        long j16;
        ArrayList arrayList14;
        b bVar;
        ImmutableList immutableList;
        ia9 ia9Var2;
        ArrayList arrayList15;
        ArrayList arrayList16;
        Object iu8Var;
        int i27;
        String str31;
        int i28;
        DrmInitData.SchemeData schemeData;
        int size;
        DrmInitData.SchemeData schemeData2;
        int i29;
        DrmInitData.SchemeData schemeData3;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        String str32;
        String str33;
        String str34;
        int i30 = 0;
        String[] strArrSplit2 = new String[0];
        String str35 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArrSplit2 = attributeValue.split(",");
        }
        int length = strArrSplit2.length;
        int i31 = 0;
        while (true) {
            i2 = 1;
            if (i31 >= length) {
                z = false;
                break;
            }
            if (strArrSplit2[i31].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z = true;
                break;
            }
            i31++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long j22 = C.TIME_UNSET;
        long jR = attributeValue2 == null ? -9223372036854775807L : jya.R(attributeValue2);
        long j23 = j(xmlPullParser, "mediaPresentationDuration", C.TIME_UNSET);
        long j24 = j(xmlPullParser, "minBufferTime", C.TIME_UNSET);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long j25 = zEquals ? j(xmlPullParser, "minimumUpdatePeriod", C.TIME_UNSET) : -9223372036854775807L;
        long j26 = zEquals ? j(xmlPullParser, "timeShiftBufferDepth", C.TIME_UNSET) : -9223372036854775807L;
        long j27 = zEquals ? j(xmlPullParser, "suggestedPresentationDelay", C.TIME_UNSET) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long jR2 = attributeValue3 == null ? -9223372036854775807L : jya.R(attributeValue3);
        long jD = zEquals ? 0L : -9223372036854775807L;
        nh0[] nh0VarArr = {new nh0(uri.toString(), uri.toString(), z ? 1 : Integer.MIN_VALUE, 1)};
        rv.k(1, "arraySize");
        ArrayList arrayList17 = new ArrayList(a.e(6L));
        Collections.addAll(arrayList17, nh0VarArr);
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        long j28 = zEquals ? -9223372036854775807L : 0L;
        int i32 = 0;
        int i33 = 0;
        j98 j98Var = null;
        f70 f70Var = null;
        Uri uriK = null;
        kd6 kd6Var = null;
        while (true) {
            xmlPullParser.next();
            String str36 = "BaseURL";
            if (d12.L(xmlPullParser, "BaseURL")) {
                if (i32 == 0) {
                    jD = d(xmlPullParser, jD);
                    i32 = i2;
                }
                arrayList19.addAll(f(xmlPullParser, arrayList17, z));
                arrayList19 = arrayList19;
                jD = jD;
                z = z;
                i3 = i30;
                i4 = i2;
                arrayList18 = arrayList18;
                j3 = j22;
            } else {
                i3 = i30;
                boolean zL = d12.L(xmlPullParser, "ProgramInformation");
                i4 = i2;
                String str37 = Keys.WebAuth.QUERY_LANGUAGE;
                if (zL) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str35, "moreInformationURL");
                    String str38 = attributeValue4 == null ? str35 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str35, Keys.WebAuth.QUERY_LANGUAGE);
                    String str39 = attributeValue5 == null ? str35 : attributeValue5;
                    String strNextText = str35;
                    String strNextText2 = strNextText;
                    String strNextText3 = strNextText2;
                    while (true) {
                        xmlPullParser.next();
                        j = j22;
                        if (d12.L(xmlPullParser, "Title")) {
                            strNextText = xmlPullParser.nextText();
                        } else if (d12.L(xmlPullParser, "Source")) {
                            strNextText2 = xmlPullParser.nextText();
                        } else if (d12.L(xmlPullParser, "Copyright")) {
                            strNextText3 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        str32 = strNextText;
                        str33 = strNextText2;
                        str34 = strNextText3;
                        if (d12.I(xmlPullParser, "ProgramInformation")) {
                            break;
                        }
                        strNextText = str32;
                        strNextText2 = str33;
                        strNextText3 = str34;
                        j22 = j;
                    }
                    j98 j98Var2 = new j98(str32, str33, str34, str38, str39);
                    arrayList19 = arrayList19;
                    jD = jD;
                    j98Var = j98Var2;
                } else {
                    j = j22;
                    if (d12.L(xmlPullParser, "UTCTiming")) {
                        f70Var = new f70(xmlPullParser.getAttributeValue(str35, "schemeIdUri"), xmlPullParser.getAttributeValue(str35, "value"));
                    } else {
                        if (d12.L(xmlPullParser, HttpHeaders.LOCATION)) {
                            uriK = e94.K(uri.toString(), xmlPullParser.nextText());
                        } else if (d12.L(xmlPullParser, "ServiceDescription")) {
                            float f2 = -3.4028235E38f;
                            float f3 = -3.4028235E38f;
                            long j29 = j;
                            long j30 = j29;
                            long j31 = j30;
                            while (true) {
                                xmlPullParser.next();
                                if (d12.L(xmlPullParser, "Latency")) {
                                    arrayList19 = arrayList19;
                                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                    j29 = attributeValue6 == null ? j : Long.parseLong(attributeValue6);
                                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                    j30 = attributeValue7 == null ? j : Long.parseLong(attributeValue7);
                                    String attributeValue8 = xmlPullParser.getAttributeValue(null, AppLovinMediationProvider.MAX);
                                    j31 = attributeValue8 == null ? j : Long.parseLong(attributeValue8);
                                } else {
                                    arrayList19 = arrayList19;
                                    if (d12.L(xmlPullParser, "PlaybackRate")) {
                                        String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                        f2 = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                        String attributeValue10 = xmlPullParser.getAttributeValue(null, AppLovinMediationProvider.MAX);
                                        f3 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                    }
                                }
                                j17 = j29;
                                j18 = jD;
                                j19 = j30;
                                j20 = j26;
                                j21 = j31;
                                if (d12.I(xmlPullParser, "ServiceDescription")) {
                                    break;
                                }
                                j31 = j21;
                                j26 = j20;
                                arrayList19 = arrayList19;
                                j30 = j19;
                                jD = j18;
                                j29 = j17;
                            }
                            kd6 kd6Var2 = new kd6();
                            kd6Var2.a = j17;
                            kd6Var2.b = j19;
                            kd6Var2.c = j21;
                            kd6Var2.d = f2;
                            kd6Var2.e = f3;
                            kd6Var = kd6Var2;
                            z = z;
                            arrayList18 = arrayList18;
                            j2 = j20;
                            j3 = j;
                            arrayList = arrayList17;
                            jD = j18;
                        } else {
                            arrayList19 = arrayList19;
                            jD = jD;
                            long j32 = j26;
                            if (d12.L(xmlPullParser, "Period") && i33 == 0) {
                                ArrayList arrayList20 = !arrayList19.isEmpty() ? arrayList19 : arrayList17;
                                String str40 = "id";
                                String attributeValue11 = xmlPullParser.getAttributeValue(null, "id");
                                long j33 = j(xmlPullParser, "start", j28);
                                String str41 = "duration";
                                String str42 = "schemeIdUri";
                                long j34 = jR != j ? jR + j33 : j;
                                long j35 = j(xmlPullParser, "duration", j);
                                ArrayList arrayList21 = new ArrayList();
                                ArrayList arrayList22 = new ArrayList();
                                ArrayList arrayList23 = new ArrayList();
                                long j36 = j;
                                String str43 = "value";
                                Object obj = "Period";
                                int i34 = i3;
                                long jD2 = jD;
                                ia9 ia9VarR = null;
                                while (true) {
                                    xmlPullParser.next();
                                    if (d12.L(xmlPullParser, str36)) {
                                        if (i34 == 0) {
                                            jD2 = d(xmlPullParser, jD2);
                                            i34 = i4;
                                        }
                                        arrayList23.addAll(f(xmlPullParser, arrayList20, z));
                                        arrayList2 = arrayList20;
                                        str3 = str40;
                                        str36 = str36;
                                        str4 = str41;
                                        z = z;
                                        j4 = jD2;
                                        str = str37;
                                        j6 = j34;
                                        arrayList21 = arrayList21;
                                        arrayList22 = arrayList22;
                                        j3 = C.TIME_UNSET;
                                        arrayList3 = arrayList23;
                                        str2 = str42;
                                        j2 = j32;
                                        arrayList18 = arrayList18;
                                        jD = jD;
                                        arrayList = arrayList17;
                                        j5 = j28;
                                        j7 = j35;
                                    } else {
                                        j4 = jD2;
                                        String str44 = "SegmentTemplate";
                                        if (d12.L(xmlPullParser, "AdaptationSet")) {
                                            if (arrayList23.isEmpty()) {
                                                arrayList4 = arrayList20;
                                                arrayList2 = arrayList4;
                                            } else {
                                                arrayList2 = arrayList20;
                                                arrayList4 = arrayList23;
                                            }
                                            String attributeValue12 = xmlPullParser.getAttributeValue(null, str40);
                                            long j37 = attributeValue12 == null ? -1L : Long.parseLong(attributeValue12);
                                            int iH = h(xmlPullParser);
                                            String str45 = "AdaptationSet";
                                            String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                            arrayList3 = arrayList23;
                                            arrayList = arrayList17;
                                            String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                            j5 = j28;
                                            String attributeValue15 = xmlPullParser.getAttributeValue(null, "scte214:supplementalCodecs");
                                            xmlPullParser.getAttributeValue(null, "scte214:supplementalProfiles");
                                            String str46 = str41;
                                            String attributeValue16 = xmlPullParser.getAttributeValue(null, TJAdUnitConstants.String.WIDTH);
                                            int i35 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                            String str47 = str42;
                                            String attributeValue17 = xmlPullParser.getAttributeValue(null, TJAdUnitConstants.String.HEIGHT);
                                            int i36 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                            float fK = k(xmlPullParser, -1.0f);
                                            String str48 = "SegmentList";
                                            String str49 = "SegmentBase";
                                            String attributeValue18 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                            int i37 = attributeValue18 == null ? -1 : Integer.parseInt(attributeValue18);
                                            String attributeValue19 = xmlPullParser.getAttributeValue(null, str37);
                                            String str50 = "audioSamplingRate";
                                            String attributeValue20 = xmlPullParser.getAttributeValue(null, "label");
                                            ArrayList arrayList24 = new ArrayList();
                                            String str51 = attributeValue20;
                                            ArrayList arrayList25 = new ArrayList();
                                            ArrayList arrayList26 = new ArrayList();
                                            ArrayList arrayList27 = new ArrayList();
                                            float f4 = fK;
                                            ArrayList arrayList28 = new ArrayList();
                                            String str52 = TJAdUnitConstants.String.HEIGHT;
                                            ArrayList arrayList29 = new ArrayList();
                                            String str53 = TJAdUnitConstants.String.WIDTH;
                                            ArrayList arrayList30 = new ArrayList();
                                            String str54 = "scte214:supplementalProfiles";
                                            ArrayList arrayList31 = new ArrayList();
                                            ArrayList arrayList32 = new ArrayList();
                                            String str55 = str40;
                                            String str56 = "mimeType";
                                            String str57 = "codecs";
                                            int i38 = i3;
                                            ia9 ia9VarR2 = ia9VarR;
                                            long j38 = j36;
                                            long jD3 = j4;
                                            String str58 = attributeValue19;
                                            int iC = -1;
                                            String str59 = "scte214:supplementalCodecs";
                                            int i39 = iH;
                                            String str60 = null;
                                            while (true) {
                                                xmlPullParser.next();
                                                if (d12.L(xmlPullParser, str36)) {
                                                    if (i38 == 0) {
                                                        jD3 = d(xmlPullParser, jD3);
                                                        i38 = i4;
                                                    }
                                                    j8 = jD3;
                                                    arrayList32.addAll(f(xmlPullParser, arrayList4, z));
                                                } else {
                                                    j8 = jD3;
                                                    if (d12.L(xmlPullParser, "ContentProtection")) {
                                                        Pair pairG = g(xmlPullParser);
                                                        Object obj2 = pairG.first;
                                                        if (obj2 != null) {
                                                            str60 = (String) obj2;
                                                        }
                                                        Object obj3 = pairG.second;
                                                        if (obj3 != null) {
                                                            arrayList25.add((DrmInitData.SchemeData) obj3);
                                                        }
                                                    } else {
                                                        if (d12.L(xmlPullParser, "ContentComponent")) {
                                                            String attributeValue21 = xmlPullParser.getAttributeValue(null, str37);
                                                            if (str58 == null) {
                                                                str58 = attributeValue21;
                                                            } else if (attributeValue21 != null) {
                                                                bxb.m(str58.equals(attributeValue21));
                                                            }
                                                            int iH2 = h(xmlPullParser);
                                                            if (i39 == -1) {
                                                                i39 = iH2;
                                                            } else if (iH2 != -1) {
                                                                bxb.m(i39 == iH2 ? i4 : i3);
                                                            }
                                                            jD3 = j8;
                                                            arrayList32 = arrayList32;
                                                            arrayList30 = arrayList30;
                                                            z = z;
                                                            str8 = str37;
                                                            str10 = str59;
                                                            arrayList7 = arrayList31;
                                                            str11 = str57;
                                                            str12 = str56;
                                                            arrayList6 = arrayList29;
                                                            str9 = str45;
                                                            long j39 = j35;
                                                            attributeValue14 = attributeValue14;
                                                            arrayList5 = arrayList28;
                                                            j9 = j32;
                                                            j7 = j39;
                                                            arrayList18 = arrayList18;
                                                            arrayList = arrayList;
                                                            ArrayList arrayList33 = arrayList3;
                                                            i6 = i39;
                                                            arrayList26 = arrayList26;
                                                            j11 = j34;
                                                            arrayList3 = arrayList33;
                                                            jD = jD;
                                                            j5 = j5;
                                                        } else {
                                                            if (d12.L(xmlPullParser, "Role")) {
                                                                arrayList28.add(i(xmlPullParser, "Role"));
                                                            } else {
                                                                String str61 = "AudioChannelConfiguration";
                                                                if (d12.L(xmlPullParser, "AudioChannelConfiguration")) {
                                                                    iC = c(xmlPullParser, attributeValue14);
                                                                } else {
                                                                    String str62 = "ContentProtection";
                                                                    if (d12.L(xmlPullParser, "Accessibility")) {
                                                                        arrayList27.add(i(xmlPullParser, "Accessibility"));
                                                                    } else if (d12.L(xmlPullParser, "EssentialProperty")) {
                                                                        arrayList29.add(i(xmlPullParser, "EssentialProperty"));
                                                                    } else {
                                                                        arrayList25 = arrayList25;
                                                                        if (d12.L(xmlPullParser, "SupplementalProperty")) {
                                                                            arrayList30.add(i(xmlPullParser, "SupplementalProperty"));
                                                                            arrayList27 = arrayList27;
                                                                            arrayList21 = arrayList21;
                                                                            arrayList22 = arrayList22;
                                                                            str44 = str44;
                                                                            str9 = str45;
                                                                            str46 = str46;
                                                                            str47 = str47;
                                                                            str48 = str48;
                                                                            str49 = str49;
                                                                            f4 = f4;
                                                                            str54 = str54;
                                                                            str55 = str55;
                                                                            j10 = j38;
                                                                            i5 = i39;
                                                                            arrayList32 = arrayList32;
                                                                            arrayList30 = arrayList30;
                                                                            z = z;
                                                                            str8 = str37;
                                                                            str10 = str59;
                                                                            arrayList26 = arrayList26;
                                                                            arrayList7 = arrayList31;
                                                                            str11 = str57;
                                                                            str12 = str56;
                                                                            j11 = j34;
                                                                            arrayList3 = arrayList3;
                                                                            arrayList6 = arrayList29;
                                                                            long j40 = j35;
                                                                            attributeValue14 = attributeValue14;
                                                                            arrayList5 = arrayList28;
                                                                            j9 = j32;
                                                                            j7 = j40;
                                                                            arrayList18 = arrayList18;
                                                                            jD = jD;
                                                                            arrayList = arrayList;
                                                                            j5 = j5;
                                                                            j38 = j10;
                                                                            i6 = i5;
                                                                            jD3 = j8;
                                                                            str58 = str58;
                                                                            str9 = str9;
                                                                        } else {
                                                                            str8 = str37;
                                                                            String str63 = "Representation";
                                                                            arrayList27 = arrayList27;
                                                                            if (d12.L(xmlPullParser, "Representation")) {
                                                                                arrayList4 = arrayList4;
                                                                                ArrayList arrayList34 = !arrayList32.isEmpty() ? arrayList32 : arrayList4;
                                                                                String str64 = "SupplementalProperty";
                                                                                String str65 = str55;
                                                                                String str66 = "EssentialProperty";
                                                                                String attributeValue22 = xmlPullParser.getAttributeValue(null, str65);
                                                                                str55 = str65;
                                                                                String attributeValue23 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                                if (attributeValue23 == null) {
                                                                                    str13 = str56;
                                                                                    i7 = -1;
                                                                                } else {
                                                                                    String str67 = str56;
                                                                                    i7 = Integer.parseInt(attributeValue23);
                                                                                    str13 = str67;
                                                                                }
                                                                                String attributeValue24 = xmlPullParser.getAttributeValue(null, str13);
                                                                                String str68 = str57;
                                                                                str12 = str13;
                                                                                String str69 = attributeValue24 == null ? attributeValue13 : attributeValue24;
                                                                                String attributeValue25 = xmlPullParser.getAttributeValue(null, str68);
                                                                                String str70 = str59;
                                                                                str11 = str68;
                                                                                String str71 = attributeValue25 == null ? attributeValue14 : attributeValue25;
                                                                                String attributeValue26 = xmlPullParser.getAttributeValue(null, str70);
                                                                                String str72 = str54;
                                                                                str10 = str70;
                                                                                String str73 = attributeValue26 == null ? attributeValue15 : attributeValue26;
                                                                                xmlPullParser.getAttributeValue(null, str72);
                                                                                str54 = str72;
                                                                                String str74 = str53;
                                                                                String attributeValue27 = xmlPullParser.getAttributeValue(null, str74);
                                                                                int i40 = attributeValue27 == null ? i35 : Integer.parseInt(attributeValue27);
                                                                                str53 = str74;
                                                                                String str75 = str52;
                                                                                String attributeValue28 = xmlPullParser.getAttributeValue(null, str75);
                                                                                int i41 = attributeValue28 == null ? i36 : Integer.parseInt(attributeValue28);
                                                                                str52 = str75;
                                                                                float f5 = f4;
                                                                                String str76 = "InbandEventStream";
                                                                                float fK2 = k(xmlPullParser, f5);
                                                                                String str77 = str50;
                                                                                String attributeValue29 = xmlPullParser.getAttributeValue(null, str77);
                                                                                int i42 = attributeValue29 == null ? i37 : Integer.parseInt(attributeValue29);
                                                                                str50 = str77;
                                                                                ArrayList arrayList35 = new ArrayList();
                                                                                ArrayList arrayList36 = new ArrayList();
                                                                                ArrayList arrayList37 = new ArrayList(arrayList29);
                                                                                ArrayList arrayList38 = new ArrayList(arrayList30);
                                                                                ArrayList arrayList39 = new ArrayList();
                                                                                arrayList6 = arrayList29;
                                                                                int i43 = i42;
                                                                                f4 = f5;
                                                                                String str78 = str58;
                                                                                int i44 = i3;
                                                                                ia9 ia9VarP = ia9VarR2;
                                                                                long j41 = j38;
                                                                                int iC2 = iC;
                                                                                long jD4 = j8;
                                                                                String str79 = null;
                                                                                while (true) {
                                                                                    xmlPullParser.next();
                                                                                    if (d12.L(xmlPullParser, str36)) {
                                                                                        if (i44 == 0) {
                                                                                            jD4 = d(xmlPullParser, jD4);
                                                                                            i44 = i4;
                                                                                        }
                                                                                        long j42 = jD4;
                                                                                        arrayList39.addAll(f(xmlPullParser, arrayList34, z));
                                                                                        str61 = str61;
                                                                                        str36 = str36;
                                                                                        i39 = i39;
                                                                                        arrayList21 = arrayList21;
                                                                                        arrayList22 = arrayList22;
                                                                                        str44 = str44;
                                                                                        str45 = str45;
                                                                                        str46 = str46;
                                                                                        str47 = str47;
                                                                                        str48 = str48;
                                                                                        str76 = str76;
                                                                                        arrayList31 = arrayList31;
                                                                                        i7 = i7;
                                                                                        str55 = str55;
                                                                                        i43 = i43;
                                                                                        arrayList35 = arrayList35;
                                                                                        arrayList37 = arrayList37;
                                                                                        arrayList38 = arrayList38;
                                                                                        str78 = str78;
                                                                                        jD4 = j42;
                                                                                        j41 = j41;
                                                                                        arrayList32 = arrayList32;
                                                                                        arrayList30 = arrayList30;
                                                                                        z = z;
                                                                                        str14 = str71;
                                                                                        arrayList34 = arrayList34;
                                                                                        str49 = str49;
                                                                                        str66 = str66;
                                                                                        ia9VarQ = ia9VarP;
                                                                                        i8 = iC2;
                                                                                        arrayList39 = arrayList39;
                                                                                        str62 = str62;
                                                                                    } else {
                                                                                        if (d12.L(xmlPullParser, str61)) {
                                                                                            iC2 = c(xmlPullParser, str71);
                                                                                            str14 = str71;
                                                                                            str49 = str49;
                                                                                        } else {
                                                                                            str14 = str71;
                                                                                            str49 = str49;
                                                                                            if (d12.L(xmlPullParser, str49)) {
                                                                                                ia9VarP = p(xmlPullParser, (ha9) ia9VarP);
                                                                                            } else {
                                                                                                jD4 = jD4;
                                                                                                String str80 = str48;
                                                                                                if (d12.L(xmlPullParser, str80)) {
                                                                                                    int i45 = i39;
                                                                                                    long jD5 = d(xmlPullParser, j41);
                                                                                                    str48 = str80;
                                                                                                    str61 = str61;
                                                                                                    str36 = str36;
                                                                                                    arrayList39 = arrayList39;
                                                                                                    long j43 = j35;
                                                                                                    arrayList21 = arrayList21;
                                                                                                    arrayList22 = arrayList22;
                                                                                                    str45 = str45;
                                                                                                    str46 = str46;
                                                                                                    str47 = str47;
                                                                                                    i39 = i45;
                                                                                                    arrayList31 = arrayList31;
                                                                                                    i7 = i7;
                                                                                                    str62 = str62;
                                                                                                    str55 = str55;
                                                                                                    i43 = i43;
                                                                                                    str78 = str78;
                                                                                                    arrayList32 = arrayList32;
                                                                                                    arrayList30 = arrayList30;
                                                                                                    arrayList34 = arrayList34;
                                                                                                    long j44 = j32;
                                                                                                    long j45 = j34;
                                                                                                    str66 = str66;
                                                                                                    j13 = j45;
                                                                                                    j14 = j43;
                                                                                                    j41 = jD5;
                                                                                                    str44 = str44;
                                                                                                    str76 = str76;
                                                                                                    str63 = str63;
                                                                                                    ia9VarQ = q(xmlPullParser, (ea9) ia9VarP, j45, j43, jD4, jD5, j44);
                                                                                                    arrayList35 = arrayList35;
                                                                                                    arrayList37 = arrayList37;
                                                                                                    arrayList38 = arrayList38;
                                                                                                    i8 = iC2;
                                                                                                    z = z;
                                                                                                    str15 = str79;
                                                                                                    j9 = j44;
                                                                                                    arrayList36 = arrayList36;
                                                                                                } else {
                                                                                                    str48 = str80;
                                                                                                    str61 = str61;
                                                                                                    str36 = str36;
                                                                                                    i39 = i39;
                                                                                                    arrayList39 = arrayList39;
                                                                                                    j13 = j34;
                                                                                                    arrayList21 = arrayList21;
                                                                                                    arrayList22 = arrayList22;
                                                                                                    String str81 = str44;
                                                                                                    str45 = str45;
                                                                                                    str46 = str46;
                                                                                                    str47 = str47;
                                                                                                    arrayList31 = arrayList31;
                                                                                                    i7 = i7;
                                                                                                    str62 = str62;
                                                                                                    str55 = str55;
                                                                                                    i43 = i43;
                                                                                                    str78 = str78;
                                                                                                    arrayList32 = arrayList32;
                                                                                                    arrayList30 = arrayList30;
                                                                                                    arrayList34 = arrayList34;
                                                                                                    str66 = str66;
                                                                                                    long j46 = j32;
                                                                                                    j14 = j35;
                                                                                                    if (d12.L(xmlPullParser, str81)) {
                                                                                                        j9 = j46;
                                                                                                        long jD6 = d(xmlPullParser, j41);
                                                                                                        str44 = str81;
                                                                                                        z = z;
                                                                                                        fa9 fa9VarR = r(xmlPullParser, (fa9) ia9VarP, arrayList30, j13, j14, jD4, jD6, j9);
                                                                                                        j14 = j14;
                                                                                                        j13 = j13;
                                                                                                        j41 = jD6;
                                                                                                        ia9VarQ = fa9VarR;
                                                                                                        arrayList35 = arrayList35;
                                                                                                    } else {
                                                                                                        str44 = str81;
                                                                                                        z = z;
                                                                                                        j9 = j46;
                                                                                                        if (d12.L(xmlPullParser, str62)) {
                                                                                                            Pair pairG2 = g(xmlPullParser);
                                                                                                            Object obj4 = pairG2.first;
                                                                                                            if (obj4 != null) {
                                                                                                                str79 = (String) obj4;
                                                                                                            }
                                                                                                            Object obj5 = pairG2.second;
                                                                                                            if (obj5 != null) {
                                                                                                                arrayList35 = arrayList35;
                                                                                                                arrayList35.add((DrmInitData.SchemeData) obj5);
                                                                                                            } else {
                                                                                                                arrayList35 = arrayList35;
                                                                                                            }
                                                                                                            j13 = j13;
                                                                                                            j41 = j41;
                                                                                                            ia9VarQ = ia9VarP;
                                                                                                        } else {
                                                                                                            str76 = str76;
                                                                                                            arrayList35 = arrayList35;
                                                                                                            if (d12.L(xmlPullParser, str76)) {
                                                                                                                arrayList36 = arrayList36;
                                                                                                                arrayList36.add(i(xmlPullParser, str76));
                                                                                                                arrayList37 = arrayList37;
                                                                                                            } else {
                                                                                                                arrayList36 = arrayList36;
                                                                                                                if (d12.L(xmlPullParser, str66)) {
                                                                                                                    arrayList37 = arrayList37;
                                                                                                                    arrayList37.add(i(xmlPullParser, str66));
                                                                                                                } else {
                                                                                                                    j13 = j13;
                                                                                                                    String str82 = str64;
                                                                                                                    arrayList37 = arrayList37;
                                                                                                                    if (d12.L(xmlPullParser, str82)) {
                                                                                                                        if2 if2VarI = i(xmlPullParser, str82);
                                                                                                                        str64 = str82;
                                                                                                                        arrayList38 = arrayList38;
                                                                                                                        arrayList38.add(if2VarI);
                                                                                                                    } else {
                                                                                                                        str64 = str82;
                                                                                                                        arrayList38 = arrayList38;
                                                                                                                        b(xmlPullParser);
                                                                                                                    }
                                                                                                                }
                                                                                                                j41 = j41;
                                                                                                                str63 = str63;
                                                                                                                ia9VarQ = ia9VarP;
                                                                                                            }
                                                                                                            arrayList38 = arrayList38;
                                                                                                            j41 = j41;
                                                                                                            str63 = str63;
                                                                                                            ia9VarQ = ia9VarP;
                                                                                                        }
                                                                                                        i8 = iC2;
                                                                                                        str15 = str79;
                                                                                                    }
                                                                                                    arrayList36 = arrayList36;
                                                                                                    arrayList37 = arrayList37;
                                                                                                    arrayList38 = arrayList38;
                                                                                                    i8 = iC2;
                                                                                                    str15 = str79;
                                                                                                }
                                                                                            }
                                                                                            if (d12.I(xmlPullParser, str63)) {
                                                                                                break;
                                                                                            }
                                                                                            arrayList37 = arrayList37;
                                                                                            long j47 = j14;
                                                                                            arrayList35 = arrayList35;
                                                                                            ia9 ia9Var3 = ia9VarQ;
                                                                                            str76 = str76;
                                                                                            arrayList38 = arrayList38;
                                                                                            iC2 = i8;
                                                                                            str63 = str63;
                                                                                            arrayList36 = arrayList36;
                                                                                            str62 = str62;
                                                                                            attributeValue14 = attributeValue14;
                                                                                            arrayList30 = arrayList30;
                                                                                            arrayList32 = arrayList32;
                                                                                            str36 = str36;
                                                                                            str61 = str61;
                                                                                            arrayList6 = arrayList6;
                                                                                            j41 = j41;
                                                                                            arrayList39 = arrayList39;
                                                                                            str79 = str15;
                                                                                            jD4 = jD4;
                                                                                            i39 = i39;
                                                                                            arrayList21 = arrayList21;
                                                                                            arrayList22 = arrayList22;
                                                                                            arrayList31 = arrayList31;
                                                                                            str78 = str78;
                                                                                            i43 = i43;
                                                                                            str47 = str47;
                                                                                            str48 = str48;
                                                                                            str55 = str55;
                                                                                            i4 = 1;
                                                                                            str49 = str49;
                                                                                            j5 = j5;
                                                                                            jD = jD;
                                                                                            ia9VarP = ia9Var3;
                                                                                            str71 = str14;
                                                                                            str46 = str46;
                                                                                            str66 = str66;
                                                                                            arrayList34 = arrayList34;
                                                                                            i7 = i7;
                                                                                            str45 = str45;
                                                                                            long j48 = j13;
                                                                                            arrayList = arrayList;
                                                                                            arrayList18 = arrayList18;
                                                                                            arrayList3 = arrayList3;
                                                                                            j34 = j48;
                                                                                            j32 = j9;
                                                                                            arrayList28 = arrayList28;
                                                                                            z = z;
                                                                                            j35 = j47;
                                                                                            str44 = str44;
                                                                                        }
                                                                                        ia9VarQ = ia9VarP;
                                                                                        i8 = iC2;
                                                                                    }
                                                                                    str15 = str79;
                                                                                    j9 = j32;
                                                                                    j14 = j35;
                                                                                    j13 = j34;
                                                                                    if (d12.I(xmlPullParser, str63)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    arrayList37 = arrayList37;
                                                                                    long j49 = j14;
                                                                                    arrayList35 = arrayList35;
                                                                                    ia9 ia9Var4 = ia9VarQ;
                                                                                    str76 = str76;
                                                                                    arrayList38 = arrayList38;
                                                                                    iC2 = i8;
                                                                                    str63 = str63;
                                                                                    arrayList36 = arrayList36;
                                                                                    str62 = str62;
                                                                                    attributeValue14 = attributeValue14;
                                                                                    arrayList30 = arrayList30;
                                                                                    arrayList32 = arrayList32;
                                                                                    str36 = str36;
                                                                                    str61 = str61;
                                                                                    arrayList6 = arrayList6;
                                                                                    j41 = j41;
                                                                                    arrayList39 = arrayList39;
                                                                                    str79 = str15;
                                                                                    jD4 = jD4;
                                                                                    i39 = i39;
                                                                                    arrayList21 = arrayList21;
                                                                                    arrayList22 = arrayList22;
                                                                                    arrayList31 = arrayList31;
                                                                                    str78 = str78;
                                                                                    i43 = i43;
                                                                                    str47 = str47;
                                                                                    str48 = str48;
                                                                                    str55 = str55;
                                                                                    i4 = 1;
                                                                                    str49 = str49;
                                                                                    j5 = j5;
                                                                                    jD = jD;
                                                                                    ia9VarP = ia9Var4;
                                                                                    str71 = str14;
                                                                                    str46 = str46;
                                                                                    str66 = str66;
                                                                                    arrayList34 = arrayList34;
                                                                                    i7 = i7;
                                                                                    str45 = str45;
                                                                                    long j410 = j13;
                                                                                    arrayList = arrayList;
                                                                                    arrayList18 = arrayList18;
                                                                                    arrayList3 = arrayList3;
                                                                                    j34 = j410;
                                                                                    j32 = j9;
                                                                                    arrayList28 = arrayList28;
                                                                                    z = z;
                                                                                    j35 = j49;
                                                                                    str44 = str44;
                                                                                }
                                                                                if (rk6.k(str69)) {
                                                                                    strE = rk6.b(str14);
                                                                                } else {
                                                                                    if (rk6.o(str69)) {
                                                                                        strE = rk6.j(str14);
                                                                                    } else if (rk6.n(str69) || rk6.m(str69)) {
                                                                                        strE = str69;
                                                                                        str16 = strE;
                                                                                    } else {
                                                                                        str16 = str69;
                                                                                        if (MimeTypes.APPLICATION_MP4.equals(str16)) {
                                                                                            strE = rk6.e(str14);
                                                                                            if (MimeTypes.TEXT_VTT.equals(strE)) {
                                                                                                strE = MimeTypes.APPLICATION_MP4VTT;
                                                                                            }
                                                                                        } else {
                                                                                            strE = null;
                                                                                        }
                                                                                    }
                                                                                    if (MimeTypes.AUDIO_E_AC3.equals(strE)) {
                                                                                        i24 = i3;
                                                                                        while (true) {
                                                                                            str17 = str16;
                                                                                            j15 = j14;
                                                                                            str19 = "ec+3";
                                                                                            if (i24 < arrayList38.size()) {
                                                                                                strE = MimeTypes.AUDIO_E_AC3;
                                                                                                break;
                                                                                            }
                                                                                            if2 if2Var5 = (if2) arrayList38.get(i24);
                                                                                            str27 = if2Var5.a;
                                                                                            String str83 = if2Var5.b;
                                                                                            i25 = i24;
                                                                                            if ((!"tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str27) && "JOC".equals(str83)) || ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str27) && "ec+3".equals(str83))) {
                                                                                                strE = MimeTypes.AUDIO_E_AC3_JOC;
                                                                                                break;
                                                                                            }
                                                                                            i24 = i25 + 1;
                                                                                            str16 = str17;
                                                                                            j14 = j15;
                                                                                        }
                                                                                        str18 = str73;
                                                                                        if (!MimeTypes.AUDIO_E_AC3_JOC.equals(strE)) {
                                                                                        }
                                                                                        if (rk6.l(str19, str18)) {
                                                                                            if (str18 != null) {
                                                                                                str26 = str18;
                                                                                            } else {
                                                                                                str26 = str19;
                                                                                            }
                                                                                            strE = "video/dolby-vision";
                                                                                            str19 = str26;
                                                                                        }
                                                                                        i9 = i3;
                                                                                        i10 = i9;
                                                                                        while (i9 < arrayList28.size()) {
                                                                                            ArrayList arrayList40 = arrayList28;
                                                                                            ArrayList arrayList41 = arrayList38;
                                                                                            if2Var4 = (if2) arrayList40.get(i9);
                                                                                            int i46 = i9;
                                                                                            if (!ofa.j("urn:mpeg:dash:role:2011", if2Var4.a)) {
                                                                                                str25 = if2Var4.b;
                                                                                                if (str25 == null && (str25.equals("forced_subtitle") || str25.equals("forced-subtitle"))) {
                                                                                                    i23 = 2;
                                                                                                } else {
                                                                                                    i23 = i3;
                                                                                                }
                                                                                                i10 |= i23;
                                                                                            }
                                                                                            i9 = i46 + 1;
                                                                                            arrayList28 = arrayList40;
                                                                                            arrayList38 = arrayList41;
                                                                                        }
                                                                                        ArrayList arrayList42 = arrayList38;
                                                                                        arrayList8 = arrayList28;
                                                                                        i11 = i3;
                                                                                        iN = i11;
                                                                                        while (i11 < arrayList8.size()) {
                                                                                            if2Var3 = (if2) arrayList8.get(i11);
                                                                                            int i47 = i11;
                                                                                            if (ofa.j("urn:mpeg:dash:role:2011", if2Var3.a)) {
                                                                                                iN |= n(if2Var3.b);
                                                                                            }
                                                                                            i11 = i47 + 1;
                                                                                        }
                                                                                        i12 = i3;
                                                                                        i13 = i12;
                                                                                        while (i12 < arrayList27.size()) {
                                                                                            ArrayList arrayList43 = arrayList27;
                                                                                            int i48 = i12;
                                                                                            if2Var2 = (if2) arrayList43.get(i12);
                                                                                            ArrayList arrayList44 = arrayList35;
                                                                                            str23 = if2Var2.a;
                                                                                            ia9 ia9Var5 = ia9VarQ;
                                                                                            str24 = if2Var2.b;
                                                                                            if (ofa.j("urn:mpeg:dash:role:2011", str23)) {
                                                                                                iN2 = n(str24);
                                                                                            } else {
                                                                                                if (!ofa.j("urn:tva:metadata:cs:AudioPurposeCS:2007", if2Var2.a)) {
                                                                                                    if (str24 == null) {
                                                                                                        switch (str24.hashCode()) {
                                                                                                            case 49:
                                                                                                                if (str24.equals("1")) {
                                                                                                                    i22 = i3;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 50:
                                                                                                                if (str24.equals("2")) {
                                                                                                                    i22 = i4;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 51:
                                                                                                                if (str24.equals(ExtrasKt.KISS_TYPE_COMIC_STR)) {
                                                                                                                    i22 = 2;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 52:
                                                                                                                if (str24.equals("4")) {
                                                                                                                    i22 = 3;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 53:
                                                                                                            default:
                                                                                                                i22 = -1;
                                                                                                                break;
                                                                                                            case 54:
                                                                                                                if (str24.equals("6")) {
                                                                                                                    i22 = 4;
                                                                                                                } else {
                                                                                                                    i22 = -1;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        switch (i22) {
                                                                                                            case 0:
                                                                                                                iN2 = 512;
                                                                                                                break;
                                                                                                            case 1:
                                                                                                                iN2 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                                                                                                                break;
                                                                                                            case 2:
                                                                                                                iN2 = 4;
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                iN2 = 8;
                                                                                                                break;
                                                                                                            case 4:
                                                                                                                iN2 = i4;
                                                                                                                break;
                                                                                                            default:
                                                                                                                iN2 = i3;
                                                                                                                break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        iN2 = i3;
                                                                                                    }
                                                                                                }
                                                                                                i12 = i48 + 1;
                                                                                                arrayList27 = arrayList43;
                                                                                                ia9VarQ = ia9Var5;
                                                                                                arrayList35 = arrayList44;
                                                                                            }
                                                                                            i13 |= iN2;
                                                                                            i12 = i48 + 1;
                                                                                            arrayList27 = arrayList43;
                                                                                            ia9VarQ = ia9Var5;
                                                                                            arrayList35 = arrayList44;
                                                                                        }
                                                                                        ArrayList arrayList45 = arrayList35;
                                                                                        ia9Var = ia9VarQ;
                                                                                        arrayList9 = arrayList27;
                                                                                        int iO = iN | i13 | o(arrayList37) | o(arrayList42);
                                                                                        i14 = i3;
                                                                                        while (true) {
                                                                                            if (i14 < arrayList37.size()) {
                                                                                                arrayList10 = arrayList37;
                                                                                                pairCreate = null;
                                                                                                break;
                                                                                            }
                                                                                            if2Var = (if2) arrayList37.get(i14);
                                                                                            arrayList10 = arrayList37;
                                                                                            if ((!ofa.j("http://dashif.org/thumbnail_tile", if2Var.a) || ofa.j("http://dashif.org/guidelines/thumbnail_tile", if2Var.a)) && (str22 = if2Var.b) != null) {
                                                                                                int i49 = jya.a;
                                                                                                strArrSplit = str22.split("x", -1);
                                                                                                if (strArrSplit.length != 2) {
                                                                                                    continue;
                                                                                                } else {
                                                                                                    try {
                                                                                                        pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i3])), Integer.valueOf(Integer.parseInt(strArrSplit[i4])));
                                                                                                        break;
                                                                                                    } catch (NumberFormatException unused) {
                                                                                                        continue;
                                                                                                        i14++;
                                                                                                        arrayList37 = arrayList10;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i14++;
                                                                                            arrayList37 = arrayList10;
                                                                                        }
                                                                                        mx3Var = new mx3();
                                                                                        mx3Var.a = attributeValue22;
                                                                                        mx3Var.l = rk6.p(str17);
                                                                                        mx3Var.m = rk6.p(strE);
                                                                                        mx3Var.j = str19;
                                                                                        mx3Var.f3679i = i7;
                                                                                        mx3Var.e = i10;
                                                                                        mx3Var.f = iO;
                                                                                        String str84 = str78;
                                                                                        mx3Var.d = str84;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                        } else {
                                                                                            iIntValue = -1;
                                                                                        }
                                                                                        mx3Var.J = iIntValue;
                                                                                        if (pairCreate != null) {
                                                                                            iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                        } else {
                                                                                            iIntValue2 = -1;
                                                                                        }
                                                                                        mx3Var.K = iIntValue2;
                                                                                        if (rk6.o(strE)) {
                                                                                            mx3Var.t = i40;
                                                                                            mx3Var.u = i41;
                                                                                            mx3Var.v = fK2;
                                                                                        } else {
                                                                                            i15 = i40;
                                                                                            i16 = i41;
                                                                                            if (rk6.k(strE)) {
                                                                                                mx3Var.C = i8;
                                                                                                mx3Var.D = i43;
                                                                                            } else if (rk6.n(strE)) {
                                                                                                if (MimeTypes.APPLICATION_CEA608.equals(strE)) {
                                                                                                    i19 = i3;
                                                                                                    while (true) {
                                                                                                        if (i19 < arrayList9.size()) {
                                                                                                            if2 if2Var6 = (if2) arrayList9.get(i19);
                                                                                                            str21 = if2Var6.a;
                                                                                                            String str85 = if2Var6.b;
                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str21) && str85 != null) {
                                                                                                                Matcher matcher = c.matcher(str85);
                                                                                                                if (matcher.matches()) {
                                                                                                                    i18 = Integer.parseInt(matcher.group(i4));
                                                                                                                    break;
                                                                                                                }
                                                                                                                te6.J0("Unable to parse CEA-608 channel number from: ".concat(str85));
                                                                                                            }
                                                                                                            i19++;
                                                                                                            i4 = 1;
                                                                                                        } else {
                                                                                                            i18 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else if (MimeTypes.APPLICATION_CEA708.equals(strE)) {
                                                                                                    i17 = i3;
                                                                                                    while (true) {
                                                                                                        if (i17 < arrayList9.size()) {
                                                                                                            if2 if2Var7 = (if2) arrayList9.get(i17);
                                                                                                            str20 = if2Var7.a;
                                                                                                            String str86 = if2Var7.b;
                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str20) && str86 != null) {
                                                                                                                Matcher matcher2 = d.matcher(str86);
                                                                                                                if (matcher2.matches()) {
                                                                                                                    i18 = Integer.parseInt(matcher2.group(1));
                                                                                                                    break;
                                                                                                                }
                                                                                                                te6.J0("Unable to parse CEA-708 service block number from: ".concat(str86));
                                                                                                            }
                                                                                                            i17++;
                                                                                                        } else {
                                                                                                            i18 = -1;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    i18 = -1;
                                                                                                }
                                                                                                mx3Var.H = i18;
                                                                                            } else if (rk6.m(strE)) {
                                                                                                mx3Var.t = i15;
                                                                                                mx3Var.u = i16;
                                                                                            }
                                                                                        }
                                                                                        b bVar2 = new b(mx3Var);
                                                                                        if (ia9Var != null) {
                                                                                            ha9Var = ia9Var;
                                                                                        } else {
                                                                                            ha9Var = new ha9(null, 1L, 0L, 0L, 0L);
                                                                                        }
                                                                                        if (arrayList39.isEmpty()) {
                                                                                            arrayList11 = arrayList34;
                                                                                        } else {
                                                                                            arrayList11 = arrayList39;
                                                                                        }
                                                                                        b02 b02Var = new b02(bVar2, arrayList11, ha9Var, str15, arrayList45, arrayList36, arrayList10, arrayList42);
                                                                                        i20 = rk6.i(bVar2.n);
                                                                                        i21 = i39;
                                                                                        if (i21 != -1) {
                                                                                            if (i20 != -1) {
                                                                                                if (i21 == i20) {
                                                                                                    z2 = 1;
                                                                                                } else {
                                                                                                    z2 = i3;
                                                                                                }
                                                                                                bxb.m(z2);
                                                                                            }
                                                                                            i20 = i21;
                                                                                        }
                                                                                        ArrayList arrayList46 = arrayList31;
                                                                                        arrayList46.add(b02Var);
                                                                                        long j50 = j13;
                                                                                        i6 = i20;
                                                                                        arrayList26 = arrayList26;
                                                                                        j11 = j50;
                                                                                        arrayList7 = arrayList46;
                                                                                        arrayList27 = arrayList9;
                                                                                        arrayList5 = arrayList8;
                                                                                        j7 = j15;
                                                                                        str8 = str8;
                                                                                        str9 = str45;
                                                                                        str48 = str48;
                                                                                        str44 = str44;
                                                                                        str58 = str84;
                                                                                    } else {
                                                                                        str17 = str16;
                                                                                        j15 = j14;
                                                                                        str18 = str73;
                                                                                    }
                                                                                    str19 = str14;
                                                                                    if (rk6.l(str19, str18)) {
                                                                                        if (str18 != null) {
                                                                                            str26 = str18;
                                                                                        } else {
                                                                                            str26 = str19;
                                                                                        }
                                                                                        strE = "video/dolby-vision";
                                                                                        str19 = str26;
                                                                                    }
                                                                                    i9 = i3;
                                                                                    i10 = i9;
                                                                                    while (i9 < arrayList28.size()) {
                                                                                        ArrayList arrayList47 = arrayList28;
                                                                                        ArrayList arrayList48 = arrayList38;
                                                                                        if2Var4 = (if2) arrayList47.get(i9);
                                                                                        int i410 = i9;
                                                                                        if (!ofa.j("urn:mpeg:dash:role:2011", if2Var4.a)) {
                                                                                            str25 = if2Var4.b;
                                                                                            if (str25 == null) {
                                                                                                i23 = i3;
                                                                                            } else {
                                                                                                i23 = 2;
                                                                                            }
                                                                                            i10 |= i23;
                                                                                        }
                                                                                        i9 = i410 + 1;
                                                                                        arrayList28 = arrayList47;
                                                                                        arrayList38 = arrayList48;
                                                                                    }
                                                                                    ArrayList arrayList49 = arrayList38;
                                                                                    arrayList8 = arrayList28;
                                                                                    i11 = i3;
                                                                                    iN = i11;
                                                                                    while (i11 < arrayList8.size()) {
                                                                                        if2Var3 = (if2) arrayList8.get(i11);
                                                                                        int i411 = i11;
                                                                                        if (ofa.j("urn:mpeg:dash:role:2011", if2Var3.a)) {
                                                                                            iN |= n(if2Var3.b);
                                                                                        }
                                                                                        i11 = i411 + 1;
                                                                                    }
                                                                                    i12 = i3;
                                                                                    i13 = i12;
                                                                                    while (i12 < arrayList27.size()) {
                                                                                        ArrayList arrayList410 = arrayList27;
                                                                                        int i412 = i12;
                                                                                        if2Var2 = (if2) arrayList410.get(i12);
                                                                                        ArrayList arrayList411 = arrayList35;
                                                                                        str23 = if2Var2.a;
                                                                                        ia9 ia9Var6 = ia9VarQ;
                                                                                        str24 = if2Var2.b;
                                                                                        if (ofa.j("urn:mpeg:dash:role:2011", str23)) {
                                                                                            iN2 = n(str24);
                                                                                        } else {
                                                                                            if (!ofa.j("urn:tva:metadata:cs:AudioPurposeCS:2007", if2Var2.a)) {
                                                                                                if (str24 == null) {
                                                                                                    switch (str24.hashCode()) {
                                                                                                        case 49:
                                                                                                            if (str24.equals("1")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = i3;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 50:
                                                                                                            if (str24.equals("2")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = i4;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 51:
                                                                                                            if (str24.equals(ExtrasKt.KISS_TYPE_COMIC_STR)) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 2;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 52:
                                                                                                            if (str24.equals("4")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 3;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 53:
                                                                                                        default:
                                                                                                            i22 = -1;
                                                                                                            break;
                                                                                                        case 54:
                                                                                                            if (str24.equals("6")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 4;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    switch (i22) {
                                                                                                        case 0:
                                                                                                            iN2 = 512;
                                                                                                            break;
                                                                                                        case 1:
                                                                                                            iN2 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                                                                                                            break;
                                                                                                        case 2:
                                                                                                            iN2 = 4;
                                                                                                            break;
                                                                                                        case 3:
                                                                                                            iN2 = 8;
                                                                                                            break;
                                                                                                        case 4:
                                                                                                            iN2 = i4;
                                                                                                            break;
                                                                                                        default:
                                                                                                            iN2 = i3;
                                                                                                            break;
                                                                                                    }
                                                                                                } else {
                                                                                                    iN2 = i3;
                                                                                                }
                                                                                            }
                                                                                            i12 = i412 + 1;
                                                                                            arrayList27 = arrayList410;
                                                                                            ia9VarQ = ia9Var6;
                                                                                            arrayList35 = arrayList411;
                                                                                        }
                                                                                        i13 |= iN2;
                                                                                        i12 = i412 + 1;
                                                                                        arrayList27 = arrayList410;
                                                                                        ia9VarQ = ia9Var6;
                                                                                        arrayList35 = arrayList411;
                                                                                    }
                                                                                    ArrayList arrayList412 = arrayList35;
                                                                                    ia9Var = ia9VarQ;
                                                                                    arrayList9 = arrayList27;
                                                                                    int iO2 = iN | i13 | o(arrayList37) | o(arrayList49);
                                                                                    i14 = i3;
                                                                                    while (true) {
                                                                                        if (i14 < arrayList37.size()) {
                                                                                            arrayList10 = arrayList37;
                                                                                            pairCreate = null;
                                                                                            break;
                                                                                        }
                                                                                        if2Var = (if2) arrayList37.get(i14);
                                                                                        arrayList10 = arrayList37;
                                                                                        if (!ofa.j("http://dashif.org/thumbnail_tile", if2Var.a)) {
                                                                                            int i413 = jya.a;
                                                                                            strArrSplit = str22.split("x", -1);
                                                                                            if (strArrSplit.length != 2) {
                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i3])), Integer.valueOf(Integer.parseInt(strArrSplit[i4])));
                                                                                                break;
                                                                                                break;
                                                                                            }
                                                                                            continue;
                                                                                        } else {
                                                                                            int i414 = jya.a;
                                                                                            strArrSplit = str22.split("x", -1);
                                                                                            if (strArrSplit.length != 2) {
                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i3])), Integer.valueOf(Integer.parseInt(strArrSplit[i4])));
                                                                                                break;
                                                                                                break;
                                                                                            }
                                                                                            continue;
                                                                                        }
                                                                                        i14++;
                                                                                        arrayList37 = arrayList10;
                                                                                    }
                                                                                    mx3Var = new mx3();
                                                                                    mx3Var.a = attributeValue22;
                                                                                    mx3Var.l = rk6.p(str17);
                                                                                    mx3Var.m = rk6.p(strE);
                                                                                    mx3Var.j = str19;
                                                                                    mx3Var.f3679i = i7;
                                                                                    mx3Var.e = i10;
                                                                                    mx3Var.f = iO2;
                                                                                    String str87 = str78;
                                                                                    mx3Var.d = str87;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                    } else {
                                                                                        iIntValue = -1;
                                                                                    }
                                                                                    mx3Var.J = iIntValue;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                    } else {
                                                                                        iIntValue2 = -1;
                                                                                    }
                                                                                    mx3Var.K = iIntValue2;
                                                                                    if (rk6.o(strE)) {
                                                                                        mx3Var.t = i40;
                                                                                        mx3Var.u = i41;
                                                                                        mx3Var.v = fK2;
                                                                                    } else {
                                                                                        i15 = i40;
                                                                                        i16 = i41;
                                                                                        if (rk6.k(strE)) {
                                                                                            mx3Var.C = i8;
                                                                                            mx3Var.D = i43;
                                                                                        } else if (rk6.n(strE)) {
                                                                                            if (MimeTypes.APPLICATION_CEA608.equals(strE)) {
                                                                                                i19 = i3;
                                                                                                while (true) {
                                                                                                    if (i19 < arrayList9.size()) {
                                                                                                        if2 if2Var8 = (if2) arrayList9.get(i19);
                                                                                                        str21 = if2Var8.a;
                                                                                                        String str88 = if2Var8.b;
                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str21)) {
                                                                                                        }
                                                                                                        i19++;
                                                                                                        i4 = 1;
                                                                                                    } else {
                                                                                                        i18 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else if (MimeTypes.APPLICATION_CEA708.equals(strE)) {
                                                                                                i17 = i3;
                                                                                                while (true) {
                                                                                                    if (i17 < arrayList9.size()) {
                                                                                                        if2 if2Var9 = (if2) arrayList9.get(i17);
                                                                                                        str20 = if2Var9.a;
                                                                                                        String str89 = if2Var9.b;
                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str20)) {
                                                                                                        }
                                                                                                        i17++;
                                                                                                    } else {
                                                                                                        i18 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                i18 = -1;
                                                                                            }
                                                                                            mx3Var.H = i18;
                                                                                        } else if (rk6.m(strE)) {
                                                                                            mx3Var.t = i15;
                                                                                            mx3Var.u = i16;
                                                                                        }
                                                                                    }
                                                                                    b bVar3 = new b(mx3Var);
                                                                                    if (ia9Var != null) {
                                                                                        ha9Var = ia9Var;
                                                                                    } else {
                                                                                        ha9Var = new ha9(null, 1L, 0L, 0L, 0L);
                                                                                    }
                                                                                    if (arrayList39.isEmpty()) {
                                                                                        arrayList11 = arrayList39;
                                                                                    } else {
                                                                                        arrayList11 = arrayList34;
                                                                                    }
                                                                                    b02 b02Var2 = new b02(bVar3, arrayList11, ha9Var, str15, arrayList412, arrayList36, arrayList10, arrayList49);
                                                                                    i20 = rk6.i(bVar3.n);
                                                                                    i21 = i39;
                                                                                    if (i21 != -1) {
                                                                                        if (i20 != -1) {
                                                                                            if (i21 == i20) {
                                                                                                z2 = 1;
                                                                                            } else {
                                                                                                z2 = i3;
                                                                                            }
                                                                                            bxb.m(z2);
                                                                                        }
                                                                                        i20 = i21;
                                                                                    }
                                                                                    ArrayList arrayList413 = arrayList31;
                                                                                    arrayList413.add(b02Var2);
                                                                                    long j51 = j13;
                                                                                    i6 = i20;
                                                                                    arrayList26 = arrayList26;
                                                                                    j11 = j51;
                                                                                    arrayList7 = arrayList413;
                                                                                    arrayList27 = arrayList9;
                                                                                    arrayList5 = arrayList8;
                                                                                    j7 = j15;
                                                                                    str8 = str8;
                                                                                    str9 = str45;
                                                                                    str48 = str48;
                                                                                    str44 = str44;
                                                                                    str58 = str87;
                                                                                }
                                                                                str16 = str69;
                                                                                if (MimeTypes.AUDIO_E_AC3.equals(strE)) {
                                                                                    i24 = i3;
                                                                                    while (true) {
                                                                                        str17 = str16;
                                                                                        j15 = j14;
                                                                                        str19 = "ec+3";
                                                                                        if (i24 < arrayList38.size()) {
                                                                                            strE = MimeTypes.AUDIO_E_AC3;
                                                                                            break;
                                                                                        }
                                                                                        if2 if2Var10 = (if2) arrayList38.get(i24);
                                                                                        str27 = if2Var10.a;
                                                                                        String str810 = if2Var10.b;
                                                                                        i25 = i24;
                                                                                        if (!"tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str27)) {
                                                                                            i24 = i25 + 1;
                                                                                            str16 = str17;
                                                                                            j14 = j15;
                                                                                        } else {
                                                                                            i24 = i25 + 1;
                                                                                            str16 = str17;
                                                                                            j14 = j15;
                                                                                        }
                                                                                        strE = MimeTypes.AUDIO_E_AC3_JOC;
                                                                                        break;
                                                                                    }
                                                                                    str18 = str73;
                                                                                    if (!MimeTypes.AUDIO_E_AC3_JOC.equals(strE)) {
                                                                                    }
                                                                                    if (rk6.l(str19, str18)) {
                                                                                        if (str18 != null) {
                                                                                            str26 = str18;
                                                                                        } else {
                                                                                            str26 = str19;
                                                                                        }
                                                                                        strE = "video/dolby-vision";
                                                                                        str19 = str26;
                                                                                    }
                                                                                    i9 = i3;
                                                                                    i10 = i9;
                                                                                    while (i9 < arrayList28.size()) {
                                                                                        ArrayList arrayList414 = arrayList28;
                                                                                        ArrayList arrayList415 = arrayList38;
                                                                                        if2Var4 = (if2) arrayList414.get(i9);
                                                                                        int i415 = i9;
                                                                                        if (!ofa.j("urn:mpeg:dash:role:2011", if2Var4.a)) {
                                                                                            str25 = if2Var4.b;
                                                                                            if (str25 == null) {
                                                                                                i23 = i3;
                                                                                            } else {
                                                                                                i23 = 2;
                                                                                            }
                                                                                            i10 |= i23;
                                                                                        }
                                                                                        i9 = i415 + 1;
                                                                                        arrayList28 = arrayList414;
                                                                                        arrayList38 = arrayList415;
                                                                                    }
                                                                                    ArrayList arrayList416 = arrayList38;
                                                                                    arrayList8 = arrayList28;
                                                                                    i11 = i3;
                                                                                    iN = i11;
                                                                                    while (i11 < arrayList8.size()) {
                                                                                        if2Var3 = (if2) arrayList8.get(i11);
                                                                                        int i416 = i11;
                                                                                        if (ofa.j("urn:mpeg:dash:role:2011", if2Var3.a)) {
                                                                                            iN |= n(if2Var3.b);
                                                                                        }
                                                                                        i11 = i416 + 1;
                                                                                    }
                                                                                    i12 = i3;
                                                                                    i13 = i12;
                                                                                    while (i12 < arrayList27.size()) {
                                                                                        ArrayList arrayList417 = arrayList27;
                                                                                        int i417 = i12;
                                                                                        if2Var2 = (if2) arrayList417.get(i12);
                                                                                        ArrayList arrayList418 = arrayList35;
                                                                                        str23 = if2Var2.a;
                                                                                        ia9 ia9Var7 = ia9VarQ;
                                                                                        str24 = if2Var2.b;
                                                                                        if (ofa.j("urn:mpeg:dash:role:2011", str23)) {
                                                                                            iN2 = n(str24);
                                                                                        } else {
                                                                                            if (!ofa.j("urn:tva:metadata:cs:AudioPurposeCS:2007", if2Var2.a)) {
                                                                                                if (str24 == null) {
                                                                                                    switch (str24.hashCode()) {
                                                                                                        case 49:
                                                                                                            if (str24.equals("1")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = i3;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 50:
                                                                                                            if (str24.equals("2")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = i4;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 51:
                                                                                                            if (str24.equals(ExtrasKt.KISS_TYPE_COMIC_STR)) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 2;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 52:
                                                                                                            if (str24.equals("4")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 3;
                                                                                                            }
                                                                                                            break;
                                                                                                        case 53:
                                                                                                        default:
                                                                                                            i22 = -1;
                                                                                                            break;
                                                                                                        case 54:
                                                                                                            if (str24.equals("6")) {
                                                                                                                i22 = -1;
                                                                                                            } else {
                                                                                                                i22 = 4;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    switch (i22) {
                                                                                                        case 0:
                                                                                                            iN2 = 512;
                                                                                                            break;
                                                                                                        case 1:
                                                                                                            iN2 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                                                                                                            break;
                                                                                                        case 2:
                                                                                                            iN2 = 4;
                                                                                                            break;
                                                                                                        case 3:
                                                                                                            iN2 = 8;
                                                                                                            break;
                                                                                                        case 4:
                                                                                                            iN2 = i4;
                                                                                                            break;
                                                                                                        default:
                                                                                                            iN2 = i3;
                                                                                                            break;
                                                                                                    }
                                                                                                } else {
                                                                                                    iN2 = i3;
                                                                                                }
                                                                                            }
                                                                                            i12 = i417 + 1;
                                                                                            arrayList27 = arrayList417;
                                                                                            ia9VarQ = ia9Var7;
                                                                                            arrayList35 = arrayList418;
                                                                                        }
                                                                                        i13 |= iN2;
                                                                                        i12 = i417 + 1;
                                                                                        arrayList27 = arrayList417;
                                                                                        ia9VarQ = ia9Var7;
                                                                                        arrayList35 = arrayList418;
                                                                                    }
                                                                                    ArrayList arrayList419 = arrayList35;
                                                                                    ia9Var = ia9VarQ;
                                                                                    arrayList9 = arrayList27;
                                                                                    int iO3 = iN | i13 | o(arrayList37) | o(arrayList416);
                                                                                    i14 = i3;
                                                                                    while (true) {
                                                                                        if (i14 < arrayList37.size()) {
                                                                                            arrayList10 = arrayList37;
                                                                                            pairCreate = null;
                                                                                            break;
                                                                                        }
                                                                                        if2Var = (if2) arrayList37.get(i14);
                                                                                        arrayList10 = arrayList37;
                                                                                        if (!ofa.j("http://dashif.org/thumbnail_tile", if2Var.a)) {
                                                                                            int i418 = jya.a;
                                                                                            strArrSplit = str22.split("x", -1);
                                                                                            if (strArrSplit.length != 2) {
                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i3])), Integer.valueOf(Integer.parseInt(strArrSplit[i4])));
                                                                                                break;
                                                                                                break;
                                                                                            }
                                                                                            continue;
                                                                                        } else {
                                                                                            int i419 = jya.a;
                                                                                            strArrSplit = str22.split("x", -1);
                                                                                            if (strArrSplit.length != 2) {
                                                                                                pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i3])), Integer.valueOf(Integer.parseInt(strArrSplit[i4])));
                                                                                                break;
                                                                                                break;
                                                                                            }
                                                                                            continue;
                                                                                        }
                                                                                        i14++;
                                                                                        arrayList37 = arrayList10;
                                                                                    }
                                                                                    mx3Var = new mx3();
                                                                                    mx3Var.a = attributeValue22;
                                                                                    mx3Var.l = rk6.p(str17);
                                                                                    mx3Var.m = rk6.p(strE);
                                                                                    mx3Var.j = str19;
                                                                                    mx3Var.f3679i = i7;
                                                                                    mx3Var.e = i10;
                                                                                    mx3Var.f = iO3;
                                                                                    String str811 = str78;
                                                                                    mx3Var.d = str811;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                    } else {
                                                                                        iIntValue = -1;
                                                                                    }
                                                                                    mx3Var.J = iIntValue;
                                                                                    if (pairCreate != null) {
                                                                                        iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                    } else {
                                                                                        iIntValue2 = -1;
                                                                                    }
                                                                                    mx3Var.K = iIntValue2;
                                                                                    if (rk6.o(strE)) {
                                                                                        mx3Var.t = i40;
                                                                                        mx3Var.u = i41;
                                                                                        mx3Var.v = fK2;
                                                                                    } else {
                                                                                        i15 = i40;
                                                                                        i16 = i41;
                                                                                        if (rk6.k(strE)) {
                                                                                            mx3Var.C = i8;
                                                                                            mx3Var.D = i43;
                                                                                        } else if (rk6.n(strE)) {
                                                                                            if (MimeTypes.APPLICATION_CEA608.equals(strE)) {
                                                                                                i19 = i3;
                                                                                                while (true) {
                                                                                                    if (i19 < arrayList9.size()) {
                                                                                                        if2 if2Var11 = (if2) arrayList9.get(i19);
                                                                                                        str21 = if2Var11.a;
                                                                                                        String str812 = if2Var11.b;
                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str21)) {
                                                                                                        }
                                                                                                        i19++;
                                                                                                        i4 = 1;
                                                                                                    } else {
                                                                                                        i18 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else if (MimeTypes.APPLICATION_CEA708.equals(strE)) {
                                                                                                i17 = i3;
                                                                                                while (true) {
                                                                                                    if (i17 < arrayList9.size()) {
                                                                                                        if2 if2Var12 = (if2) arrayList9.get(i17);
                                                                                                        str20 = if2Var12.a;
                                                                                                        String str813 = if2Var12.b;
                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str20)) {
                                                                                                        }
                                                                                                        i17++;
                                                                                                    } else {
                                                                                                        i18 = -1;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                i18 = -1;
                                                                                            }
                                                                                            mx3Var.H = i18;
                                                                                        } else if (rk6.m(strE)) {
                                                                                            mx3Var.t = i15;
                                                                                            mx3Var.u = i16;
                                                                                        }
                                                                                    }
                                                                                    b bVar4 = new b(mx3Var);
                                                                                    if (ia9Var != null) {
                                                                                        ha9Var = ia9Var;
                                                                                    } else {
                                                                                        ha9Var = new ha9(null, 1L, 0L, 0L, 0L);
                                                                                    }
                                                                                    if (arrayList39.isEmpty()) {
                                                                                        arrayList11 = arrayList39;
                                                                                    } else {
                                                                                        arrayList11 = arrayList34;
                                                                                    }
                                                                                    b02 b02Var3 = new b02(bVar4, arrayList11, ha9Var, str15, arrayList419, arrayList36, arrayList10, arrayList416);
                                                                                    i20 = rk6.i(bVar4.n);
                                                                                    i21 = i39;
                                                                                    if (i21 != -1) {
                                                                                        if (i20 != -1) {
                                                                                            if (i21 == i20) {
                                                                                                z2 = 1;
                                                                                            } else {
                                                                                                z2 = i3;
                                                                                            }
                                                                                            bxb.m(z2);
                                                                                        }
                                                                                        i20 = i21;
                                                                                    }
                                                                                    ArrayList arrayList4110 = arrayList31;
                                                                                    arrayList4110.add(b02Var3);
                                                                                    long j52 = j13;
                                                                                    i6 = i20;
                                                                                    arrayList26 = arrayList26;
                                                                                    j11 = j52;
                                                                                    arrayList7 = arrayList4110;
                                                                                    arrayList27 = arrayList9;
                                                                                    arrayList5 = arrayList8;
                                                                                    j7 = j15;
                                                                                    str8 = str8;
                                                                                    str9 = str45;
                                                                                    str48 = str48;
                                                                                    str44 = str44;
                                                                                    str58 = str811;
                                                                                } else {
                                                                                    str17 = str16;
                                                                                    j15 = j14;
                                                                                    str18 = str73;
                                                                                }
                                                                                str19 = str14;
                                                                                if (rk6.l(str19, str18)) {
                                                                                    if (str18 != null) {
                                                                                        str26 = str18;
                                                                                    } else {
                                                                                        str26 = str19;
                                                                                    }
                                                                                    strE = "video/dolby-vision";
                                                                                    str19 = str26;
                                                                                }
                                                                                i9 = i3;
                                                                                i10 = i9;
                                                                                while (i9 < arrayList28.size()) {
                                                                                    ArrayList arrayList4111 = arrayList28;
                                                                                    ArrayList arrayList4112 = arrayList38;
                                                                                    if2Var4 = (if2) arrayList4111.get(i9);
                                                                                    int i4110 = i9;
                                                                                    if (!ofa.j("urn:mpeg:dash:role:2011", if2Var4.a)) {
                                                                                        str25 = if2Var4.b;
                                                                                        if (str25 == null) {
                                                                                            i23 = i3;
                                                                                        } else {
                                                                                            i23 = 2;
                                                                                        }
                                                                                        i10 |= i23;
                                                                                    }
                                                                                    i9 = i4110 + 1;
                                                                                    arrayList28 = arrayList4111;
                                                                                    arrayList38 = arrayList4112;
                                                                                }
                                                                                ArrayList arrayList4113 = arrayList38;
                                                                                arrayList8 = arrayList28;
                                                                                i11 = i3;
                                                                                iN = i11;
                                                                                while (i11 < arrayList8.size()) {
                                                                                    if2Var3 = (if2) arrayList8.get(i11);
                                                                                    int i4111 = i11;
                                                                                    if (ofa.j("urn:mpeg:dash:role:2011", if2Var3.a)) {
                                                                                        iN |= n(if2Var3.b);
                                                                                    }
                                                                                    i11 = i4111 + 1;
                                                                                }
                                                                                i12 = i3;
                                                                                i13 = i12;
                                                                                while (i12 < arrayList27.size()) {
                                                                                    ArrayList arrayList4114 = arrayList27;
                                                                                    int i4112 = i12;
                                                                                    if2Var2 = (if2) arrayList4114.get(i12);
                                                                                    ArrayList arrayList4115 = arrayList35;
                                                                                    str23 = if2Var2.a;
                                                                                    ia9 ia9Var8 = ia9VarQ;
                                                                                    str24 = if2Var2.b;
                                                                                    if (ofa.j("urn:mpeg:dash:role:2011", str23)) {
                                                                                        iN2 = n(str24);
                                                                                    } else {
                                                                                        if (!ofa.j("urn:tva:metadata:cs:AudioPurposeCS:2007", if2Var2.a)) {
                                                                                            if (str24 == null) {
                                                                                                switch (str24.hashCode()) {
                                                                                                    case 49:
                                                                                                        if (str24.equals("1")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = i3;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 50:
                                                                                                        if (str24.equals("2")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = i4;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 51:
                                                                                                        if (str24.equals(ExtrasKt.KISS_TYPE_COMIC_STR)) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = 2;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 52:
                                                                                                        if (str24.equals("4")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = 3;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 53:
                                                                                                    default:
                                                                                                        i22 = -1;
                                                                                                        break;
                                                                                                    case 54:
                                                                                                        if (str24.equals("6")) {
                                                                                                            i22 = -1;
                                                                                                        } else {
                                                                                                            i22 = 4;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                                switch (i22) {
                                                                                                    case 0:
                                                                                                        iN2 = 512;
                                                                                                        break;
                                                                                                    case 1:
                                                                                                        iN2 = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                                                                                                        break;
                                                                                                    case 2:
                                                                                                        iN2 = 4;
                                                                                                        break;
                                                                                                    case 3:
                                                                                                        iN2 = 8;
                                                                                                        break;
                                                                                                    case 4:
                                                                                                        iN2 = i4;
                                                                                                        break;
                                                                                                    default:
                                                                                                        iN2 = i3;
                                                                                                        break;
                                                                                                }
                                                                                            } else {
                                                                                                iN2 = i3;
                                                                                            }
                                                                                        }
                                                                                        i12 = i4112 + 1;
                                                                                        arrayList27 = arrayList4114;
                                                                                        ia9VarQ = ia9Var8;
                                                                                        arrayList35 = arrayList4115;
                                                                                    }
                                                                                    i13 |= iN2;
                                                                                    i12 = i4112 + 1;
                                                                                    arrayList27 = arrayList4114;
                                                                                    ia9VarQ = ia9Var8;
                                                                                    arrayList35 = arrayList4115;
                                                                                }
                                                                                ArrayList arrayList4116 = arrayList35;
                                                                                ia9Var = ia9VarQ;
                                                                                arrayList9 = arrayList27;
                                                                                int iO4 = iN | i13 | o(arrayList37) | o(arrayList4113);
                                                                                i14 = i3;
                                                                                while (true) {
                                                                                    if (i14 < arrayList37.size()) {
                                                                                        arrayList10 = arrayList37;
                                                                                        pairCreate = null;
                                                                                        break;
                                                                                    }
                                                                                    if2Var = (if2) arrayList37.get(i14);
                                                                                    arrayList10 = arrayList37;
                                                                                    if (!ofa.j("http://dashif.org/thumbnail_tile", if2Var.a)) {
                                                                                        int i4113 = jya.a;
                                                                                        strArrSplit = str22.split("x", -1);
                                                                                        if (strArrSplit.length != 2) {
                                                                                            pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i3])), Integer.valueOf(Integer.parseInt(strArrSplit[i4])));
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        continue;
                                                                                    } else {
                                                                                        int i4114 = jya.a;
                                                                                        strArrSplit = str22.split("x", -1);
                                                                                        if (strArrSplit.length != 2) {
                                                                                            pairCreate = Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[i3])), Integer.valueOf(Integer.parseInt(strArrSplit[i4])));
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        continue;
                                                                                    }
                                                                                    i14++;
                                                                                    arrayList37 = arrayList10;
                                                                                }
                                                                                mx3Var = new mx3();
                                                                                mx3Var.a = attributeValue22;
                                                                                mx3Var.l = rk6.p(str17);
                                                                                mx3Var.m = rk6.p(strE);
                                                                                mx3Var.j = str19;
                                                                                mx3Var.f3679i = i7;
                                                                                mx3Var.e = i10;
                                                                                mx3Var.f = iO4;
                                                                                String str814 = str78;
                                                                                mx3Var.d = str814;
                                                                                if (pairCreate != null) {
                                                                                    iIntValue = ((Integer) pairCreate.first).intValue();
                                                                                } else {
                                                                                    iIntValue = -1;
                                                                                }
                                                                                mx3Var.J = iIntValue;
                                                                                if (pairCreate != null) {
                                                                                    iIntValue2 = ((Integer) pairCreate.second).intValue();
                                                                                } else {
                                                                                    iIntValue2 = -1;
                                                                                }
                                                                                mx3Var.K = iIntValue2;
                                                                                if (rk6.o(strE)) {
                                                                                    mx3Var.t = i40;
                                                                                    mx3Var.u = i41;
                                                                                    mx3Var.v = fK2;
                                                                                } else {
                                                                                    i15 = i40;
                                                                                    i16 = i41;
                                                                                    if (rk6.k(strE)) {
                                                                                        mx3Var.C = i8;
                                                                                        mx3Var.D = i43;
                                                                                    } else if (rk6.n(strE)) {
                                                                                        if (MimeTypes.APPLICATION_CEA608.equals(strE)) {
                                                                                            i19 = i3;
                                                                                            while (true) {
                                                                                                if (i19 < arrayList9.size()) {
                                                                                                    if2 if2Var13 = (if2) arrayList9.get(i19);
                                                                                                    str21 = if2Var13.a;
                                                                                                    String str815 = if2Var13.b;
                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(str21)) {
                                                                                                    }
                                                                                                    i19++;
                                                                                                    i4 = 1;
                                                                                                } else {
                                                                                                    i18 = -1;
                                                                                                }
                                                                                            }
                                                                                        } else if (MimeTypes.APPLICATION_CEA708.equals(strE)) {
                                                                                            i17 = i3;
                                                                                            while (true) {
                                                                                                if (i17 < arrayList9.size()) {
                                                                                                    if2 if2Var14 = (if2) arrayList9.get(i17);
                                                                                                    str20 = if2Var14.a;
                                                                                                    String str816 = if2Var14.b;
                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(str20)) {
                                                                                                    }
                                                                                                    i17++;
                                                                                                } else {
                                                                                                    i18 = -1;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            i18 = -1;
                                                                                        }
                                                                                        mx3Var.H = i18;
                                                                                    } else if (rk6.m(strE)) {
                                                                                        mx3Var.t = i15;
                                                                                        mx3Var.u = i16;
                                                                                    }
                                                                                }
                                                                                b bVar5 = new b(mx3Var);
                                                                                if (ia9Var != null) {
                                                                                    ha9Var = ia9Var;
                                                                                } else {
                                                                                    ha9Var = new ha9(null, 1L, 0L, 0L, 0L);
                                                                                }
                                                                                if (arrayList39.isEmpty()) {
                                                                                    arrayList11 = arrayList39;
                                                                                } else {
                                                                                    arrayList11 = arrayList34;
                                                                                }
                                                                                b02 b02Var4 = new b02(bVar5, arrayList11, ha9Var, str15, arrayList4116, arrayList36, arrayList10, arrayList4113);
                                                                                i20 = rk6.i(bVar5.n);
                                                                                i21 = i39;
                                                                                if (i21 != -1) {
                                                                                    if (i20 != -1) {
                                                                                        if (i21 == i20) {
                                                                                            z2 = 1;
                                                                                        } else {
                                                                                            z2 = i3;
                                                                                        }
                                                                                        bxb.m(z2);
                                                                                    }
                                                                                    i20 = i21;
                                                                                }
                                                                                ArrayList arrayList4117 = arrayList31;
                                                                                arrayList4117.add(b02Var4);
                                                                                long j53 = j13;
                                                                                i6 = i20;
                                                                                arrayList26 = arrayList26;
                                                                                j11 = j53;
                                                                                arrayList7 = arrayList4117;
                                                                                arrayList27 = arrayList9;
                                                                                arrayList5 = arrayList8;
                                                                                j7 = j15;
                                                                                str8 = str8;
                                                                                str9 = str45;
                                                                                str48 = str48;
                                                                                str44 = str44;
                                                                                str58 = str814;
                                                                            } else {
                                                                                arrayList4 = arrayList4;
                                                                                String str90 = str58;
                                                                                str36 = str36;
                                                                                arrayList21 = arrayList21;
                                                                                arrayList22 = arrayList22;
                                                                                String str91 = str44;
                                                                                str9 = str45;
                                                                                str46 = str46;
                                                                                str47 = str47;
                                                                                String str92 = str48;
                                                                                str49 = str49;
                                                                                f4 = f4;
                                                                                str54 = str54;
                                                                                str55 = str55;
                                                                                arrayList32 = arrayList32;
                                                                                arrayList30 = arrayList30;
                                                                                z = z;
                                                                                str10 = str59;
                                                                                str11 = str57;
                                                                                str12 = str56;
                                                                                int i50 = i39;
                                                                                long j54 = j35;
                                                                                attributeValue14 = attributeValue14;
                                                                                arrayList5 = arrayList28;
                                                                                j9 = j32;
                                                                                arrayList18 = arrayList18;
                                                                                arrayList = arrayList;
                                                                                arrayList6 = arrayList29;
                                                                                long j55 = j34;
                                                                                arrayList3 = arrayList3;
                                                                                jD = jD;
                                                                                j5 = j5;
                                                                                if (d12.L(xmlPullParser, str49)) {
                                                                                    ia9VarR2 = p(xmlPullParser, (ha9) ia9VarR2);
                                                                                    str58 = str90;
                                                                                    arrayList26 = arrayList26;
                                                                                    arrayList7 = arrayList31;
                                                                                    j7 = j54;
                                                                                    jD3 = j8;
                                                                                    str8 = str8;
                                                                                    str9 = str9;
                                                                                    str48 = str92;
                                                                                    str44 = str91;
                                                                                    j11 = j55;
                                                                                    i6 = i50;
                                                                                } else {
                                                                                    str48 = str92;
                                                                                    if (d12.L(xmlPullParser, str48)) {
                                                                                        long jD7 = d(xmlPullParser, j38);
                                                                                        j12 = j55;
                                                                                        arrayList7 = arrayList31;
                                                                                        ia9VarR2 = q(xmlPullParser, (ea9) ia9VarR2, j12, j54, j8, jD7, j9);
                                                                                        j9 = j9;
                                                                                        j7 = j54;
                                                                                        j38 = jD7;
                                                                                        i6 = i50;
                                                                                        str58 = str90;
                                                                                        str44 = str91;
                                                                                    } else {
                                                                                        str58 = str90;
                                                                                        i5 = i50;
                                                                                        arrayList7 = arrayList31;
                                                                                        j7 = j54;
                                                                                        j10 = j38;
                                                                                        if (d12.L(xmlPullParser, str91)) {
                                                                                            long jD8 = d(xmlPullParser, j10);
                                                                                            str44 = str91;
                                                                                            ia9VarR2 = r(xmlPullParser, (fa9) ia9VarR2, arrayList30, j55, j7, j8, jD8, j9);
                                                                                            j12 = j55;
                                                                                            j7 = j7;
                                                                                            j38 = jD8;
                                                                                            i6 = i5;
                                                                                            str58 = str58;
                                                                                        } else {
                                                                                            str44 = str91;
                                                                                            if (d12.L(xmlPullParser, "InbandEventStream")) {
                                                                                                arrayList26 = arrayList26;
                                                                                                arrayList26.add(i(xmlPullParser, "InbandEventStream"));
                                                                                                j11 = j55;
                                                                                                str8 = str8;
                                                                                            } else {
                                                                                                arrayList26 = arrayList26;
                                                                                                if (d12.L(xmlPullParser, "Label")) {
                                                                                                    j11 = j55;
                                                                                                    str8 = str8;
                                                                                                    String attributeValue30 = xmlPullParser.getAttributeValue(null, str8);
                                                                                                    String str93 = "";
                                                                                                    while (true) {
                                                                                                        xmlPullParser.next();
                                                                                                        String str94 = str93;
                                                                                                        if (xmlPullParser.getEventType() == 4) {
                                                                                                            text = xmlPullParser.getText();
                                                                                                        } else {
                                                                                                            b(xmlPullParser);
                                                                                                            text = str94;
                                                                                                        }
                                                                                                        if (d12.I(xmlPullParser, "Label")) {
                                                                                                            break;
                                                                                                        }
                                                                                                        str93 = text;
                                                                                                    }
                                                                                                    arrayList24.add(new xm5(attributeValue30, text));
                                                                                                } else {
                                                                                                    j11 = j55;
                                                                                                    str8 = str8;
                                                                                                    if (xmlPullParser.getEventType() == 2) {
                                                                                                        b(xmlPullParser);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            j38 = j10;
                                                                                            i6 = i5;
                                                                                            jD3 = j8;
                                                                                            str58 = str58;
                                                                                            str9 = str9;
                                                                                        }
                                                                                    }
                                                                                    j11 = j12;
                                                                                }
                                                                            }
                                                                            jD3 = j8;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            arrayList25 = arrayList25;
                                                            arrayList27 = arrayList27;
                                                            arrayList21 = arrayList21;
                                                            arrayList22 = arrayList22;
                                                            str44 = str44;
                                                            str9 = str45;
                                                            str46 = str46;
                                                            str47 = str47;
                                                            str48 = str48;
                                                            str49 = str49;
                                                            f4 = f4;
                                                            str54 = str54;
                                                            str55 = str55;
                                                            j10 = j38;
                                                            i5 = i39;
                                                            arrayList32 = arrayList32;
                                                            arrayList30 = arrayList30;
                                                            z = z;
                                                            str8 = str37;
                                                            str10 = str59;
                                                            arrayList26 = arrayList26;
                                                            arrayList7 = arrayList31;
                                                            str11 = str57;
                                                            str12 = str56;
                                                            j11 = j34;
                                                            arrayList3 = arrayList3;
                                                            arrayList6 = arrayList29;
                                                            long j411 = j35;
                                                            attributeValue14 = attributeValue14;
                                                            arrayList5 = arrayList28;
                                                            j9 = j32;
                                                            j7 = j411;
                                                            arrayList18 = arrayList18;
                                                            jD = jD;
                                                            arrayList = arrayList;
                                                            j5 = j5;
                                                            j38 = j10;
                                                            i6 = i5;
                                                            jD3 = j8;
                                                            str58 = str58;
                                                            str9 = str9;
                                                        }
                                                        if (d12.I(xmlPullParser, str9)) {
                                                            arrayList12 = new ArrayList(arrayList7.size());
                                                            i26 = i3;
                                                            while (true) {
                                                                if (i26 < arrayList7.size()) {
                                                                    str = str8;
                                                                    i4 = 1;
                                                                    arrayList21.add(new mf(j37, i6, arrayList12, arrayList27, arrayList6, arrayList30));
                                                                    j2 = j9;
                                                                    j6 = j11;
                                                                    str2 = str47;
                                                                    str4 = str46;
                                                                    str3 = str55;
                                                                    break;
                                                                }
                                                                b02 b02Var5 = (b02) arrayList7.get(i26);
                                                                mx3VarA = b02Var5.a.a();
                                                                if (str51 == null && arrayList24.isEmpty()) {
                                                                    str28 = str51;
                                                                    mx3VarA.b = str28;
                                                                } else {
                                                                    str28 = str51;
                                                                    mx3VarA.c = ImmutableList.copyOf((Collection) arrayList24);
                                                                }
                                                                str29 = b02Var5.d;
                                                                if (str29 == null) {
                                                                    str29 = str60;
                                                                }
                                                                arrayList13 = b02Var5.e;
                                                                ArrayList arrayList50 = arrayList25;
                                                                arrayList13.addAll(arrayList50);
                                                                if (arrayList13.isEmpty()) {
                                                                    str30 = str8;
                                                                    str51 = str28;
                                                                    j16 = j9;
                                                                } else {
                                                                    i27 = i3;
                                                                    while (true) {
                                                                        if (i27 < arrayList13.size()) {
                                                                            str30 = str8;
                                                                            str31 = null;
                                                                            break;
                                                                        }
                                                                        schemeData3 = (DrmInitData.SchemeData) arrayList13.get(i27);
                                                                        str30 = str8;
                                                                        if (!hw0.c.equals(schemeData3.uuid) && (str31 = schemeData3.licenseServerUrl) != null) {
                                                                            arrayList13.remove(i27);
                                                                            break;
                                                                        }
                                                                        i27++;
                                                                        str8 = str30;
                                                                    }
                                                                    if (str31 != null) {
                                                                        i28 = i3;
                                                                        while (i28 < arrayList13.size()) {
                                                                            schemeData = (DrmInitData.SchemeData) arrayList13.get(i28);
                                                                            String str95 = str28;
                                                                            if (!hw0.b.equals(schemeData.uuid) && schemeData.licenseServerUrl == null) {
                                                                                arrayList13.set(i28, new DrmInitData.SchemeData(hw0.c, str31, schemeData.mimeType, schemeData.data));
                                                                            }
                                                                            i28++;
                                                                            j9 = j9;
                                                                            str28 = str95;
                                                                        }
                                                                    }
                                                                    str51 = str28;
                                                                    j16 = j9;
                                                                    for (size = arrayList13.size() - 1; size >= 0; size--) {
                                                                        schemeData2 = (DrmInitData.SchemeData) arrayList13.get(size);
                                                                        if (!schemeData2.hasData()) {
                                                                            for (i29 = i3; i29 < arrayList13.size(); i29++) {
                                                                                if (((DrmInitData.SchemeData) arrayList13.get(i29)).canReplace(schemeData2)) {
                                                                                    arrayList13.remove(size);
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    mx3VarA.q = new DrmInitData(str29, arrayList13);
                                                                }
                                                                arrayList14 = b02Var5.f;
                                                                arrayList14.addAll(arrayList26);
                                                                bVar = new b(mx3VarA);
                                                                immutableList = b02Var5.b;
                                                                ia9Var2 = b02Var5.c;
                                                                arrayList15 = b02Var5.g;
                                                                arrayList16 = b02Var5.f311h;
                                                                if (ia9Var2 instanceof ha9) {
                                                                    iu8Var = new ju8(bVar, immutableList, (ha9) ia9Var2, arrayList14, arrayList15, arrayList16);
                                                                } else {
                                                                    if (ia9Var2 instanceof da9) {
                                                                        zg0.p("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                        return null;
                                                                    }
                                                                    iu8Var = new iu8(bVar, immutableList, (da9) ia9Var2, arrayList14, arrayList15, arrayList16);
                                                                }
                                                                arrayList12.add(iu8Var);
                                                                i26++;
                                                                arrayList25 = arrayList50;
                                                                j9 = j16;
                                                                j7 = j7;
                                                                str8 = str30;
                                                            }
                                                        } else {
                                                            long j56 = j9;
                                                            i4 = 1;
                                                            str45 = str9;
                                                            str49 = str49;
                                                            arrayList31 = arrayList7;
                                                            arrayList = arrayList;
                                                            arrayList18 = arrayList18;
                                                            arrayList28 = arrayList5;
                                                            arrayList30 = arrayList30;
                                                            z = z;
                                                            arrayList29 = arrayList6;
                                                            str56 = str12;
                                                            arrayList25 = arrayList25;
                                                            arrayList4 = arrayList4;
                                                            arrayList21 = arrayList21;
                                                            str46 = str46;
                                                            str55 = str55;
                                                            str44 = str44;
                                                            str37 = str8;
                                                            j5 = j5;
                                                            jD = jD;
                                                            arrayList32 = arrayList32;
                                                            j32 = j56;
                                                            str57 = str11;
                                                            str59 = str10;
                                                            str54 = str54;
                                                            arrayList22 = arrayList22;
                                                            str47 = str47;
                                                            str48 = str48;
                                                            arrayList27 = arrayList27;
                                                            long j57 = j11;
                                                            arrayList26 = arrayList26;
                                                            i39 = i6;
                                                            f4 = f4;
                                                            arrayList3 = arrayList3;
                                                            j34 = j57;
                                                            attributeValue14 = attributeValue14;
                                                            j35 = j7;
                                                            str36 = str36;
                                                        }
                                                    }
                                                }
                                                jD3 = j8;
                                                arrayList32 = arrayList32;
                                                arrayList30 = arrayList30;
                                                z = z;
                                                str8 = str37;
                                                str10 = str59;
                                                arrayList7 = arrayList31;
                                                str11 = str57;
                                                str12 = str56;
                                                arrayList6 = arrayList29;
                                                str9 = str45;
                                                long j310 = j35;
                                                attributeValue14 = attributeValue14;
                                                arrayList5 = arrayList28;
                                                j9 = j32;
                                                j7 = j310;
                                                arrayList18 = arrayList18;
                                                arrayList = arrayList;
                                                ArrayList arrayList310 = arrayList3;
                                                i6 = i39;
                                                arrayList26 = arrayList26;
                                                j11 = j34;
                                                arrayList3 = arrayList310;
                                                jD = jD;
                                                j5 = j5;
                                                if (d12.I(xmlPullParser, str9)) {
                                                    arrayList12 = new ArrayList(arrayList7.size());
                                                    i26 = i3;
                                                    while (true) {
                                                        if (i26 < arrayList7.size()) {
                                                            str = str8;
                                                            i4 = 1;
                                                            arrayList21.add(new mf(j37, i6, arrayList12, arrayList27, arrayList6, arrayList30));
                                                            j2 = j9;
                                                            j6 = j11;
                                                            str2 = str47;
                                                            str4 = str46;
                                                            str3 = str55;
                                                            break;
                                                        }
                                                        b02 b02Var6 = (b02) arrayList7.get(i26);
                                                        mx3VarA = b02Var6.a.a();
                                                        if (str51 == null) {
                                                            str28 = str51;
                                                            mx3VarA.c = ImmutableList.copyOf((Collection) arrayList24);
                                                        } else {
                                                            str28 = str51;
                                                            mx3VarA.c = ImmutableList.copyOf((Collection) arrayList24);
                                                        }
                                                        str29 = b02Var6.d;
                                                        if (str29 == null) {
                                                            str29 = str60;
                                                        }
                                                        arrayList13 = b02Var6.e;
                                                        ArrayList arrayList51 = arrayList25;
                                                        arrayList13.addAll(arrayList51);
                                                        if (arrayList13.isEmpty()) {
                                                            i27 = i3;
                                                            while (true) {
                                                                if (i27 < arrayList13.size()) {
                                                                    str30 = str8;
                                                                    str31 = null;
                                                                    break;
                                                                }
                                                                schemeData3 = (DrmInitData.SchemeData) arrayList13.get(i27);
                                                                str30 = str8;
                                                                if (!hw0.c.equals(schemeData3.uuid)) {
                                                                }
                                                                i27++;
                                                                str8 = str30;
                                                            }
                                                            if (str31 != null) {
                                                                i28 = i3;
                                                                while (i28 < arrayList13.size()) {
                                                                    schemeData = (DrmInitData.SchemeData) arrayList13.get(i28);
                                                                    String str96 = str28;
                                                                    if (!hw0.b.equals(schemeData.uuid)) {
                                                                    }
                                                                    i28++;
                                                                    j9 = j9;
                                                                    str28 = str96;
                                                                }
                                                            }
                                                            str51 = str28;
                                                            j16 = j9;
                                                            while (size >= 0) {
                                                                schemeData2 = (DrmInitData.SchemeData) arrayList13.get(size);
                                                                if (!schemeData2.hasData()) {
                                                                    while (i29 < arrayList13.size()) {
                                                                        if (((DrmInitData.SchemeData) arrayList13.get(i29)).canReplace(schemeData2)) {
                                                                            arrayList13.remove(size);
                                                                            break;
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            mx3VarA.q = new DrmInitData(str29, arrayList13);
                                                        } else {
                                                            str30 = str8;
                                                            str51 = str28;
                                                            j16 = j9;
                                                        }
                                                        arrayList14 = b02Var6.f;
                                                        arrayList14.addAll(arrayList26);
                                                        bVar = new b(mx3VarA);
                                                        immutableList = b02Var6.b;
                                                        ia9Var2 = b02Var6.c;
                                                        arrayList15 = b02Var6.g;
                                                        arrayList16 = b02Var6.f311h;
                                                        if (ia9Var2 instanceof ha9) {
                                                            iu8Var = new ju8(bVar, immutableList, (ha9) ia9Var2, arrayList14, arrayList15, arrayList16);
                                                        } else {
                                                            if (ia9Var2 instanceof da9) {
                                                                zg0.p("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                return null;
                                                            }
                                                            iu8Var = new iu8(bVar, immutableList, (da9) ia9Var2, arrayList14, arrayList15, arrayList16);
                                                        }
                                                        arrayList12.add(iu8Var);
                                                        i26++;
                                                        arrayList25 = arrayList51;
                                                        j9 = j16;
                                                        j7 = j7;
                                                        str8 = str30;
                                                    }
                                                } else {
                                                    long j58 = j9;
                                                    i4 = 1;
                                                    str45 = str9;
                                                    str49 = str49;
                                                    arrayList31 = arrayList7;
                                                    arrayList = arrayList;
                                                    arrayList18 = arrayList18;
                                                    arrayList28 = arrayList5;
                                                    arrayList30 = arrayList30;
                                                    z = z;
                                                    arrayList29 = arrayList6;
                                                    str56 = str12;
                                                    arrayList25 = arrayList25;
                                                    arrayList4 = arrayList4;
                                                    arrayList21 = arrayList21;
                                                    str46 = str46;
                                                    str55 = str55;
                                                    str44 = str44;
                                                    str37 = str8;
                                                    j5 = j5;
                                                    jD = jD;
                                                    arrayList32 = arrayList32;
                                                    j32 = j58;
                                                    str57 = str11;
                                                    str59 = str10;
                                                    str54 = str54;
                                                    arrayList22 = arrayList22;
                                                    str47 = str47;
                                                    str48 = str48;
                                                    arrayList27 = arrayList27;
                                                    long j59 = j11;
                                                    arrayList26 = arrayList26;
                                                    i39 = i6;
                                                    f4 = f4;
                                                    arrayList3 = arrayList3;
                                                    j34 = j59;
                                                    attributeValue14 = attributeValue14;
                                                    j35 = j7;
                                                    str36 = str36;
                                                }
                                            }
                                        } else {
                                            arrayList2 = arrayList20;
                                            String str97 = str40;
                                            str36 = str36;
                                            String str98 = str41;
                                            String str99 = str42;
                                            str = str37;
                                            long j60 = j32;
                                            long j61 = j34;
                                            long j62 = j35;
                                            arrayList22 = arrayList22;
                                            arrayList3 = arrayList23;
                                            z = z;
                                            arrayList18 = arrayList18;
                                            jD = jD;
                                            ArrayList arrayList52 = arrayList21;
                                            arrayList = arrayList17;
                                            j5 = j28;
                                            if (d12.L(xmlPullParser, "EventStream")) {
                                                str2 = str99;
                                                String attributeValue31 = xmlPullParser.getAttributeValue(null, str2);
                                                String str100 = attributeValue31 == null ? "" : attributeValue31;
                                                str43 = str43;
                                                String attributeValue32 = xmlPullParser.getAttributeValue(null, str43);
                                                String str101 = attributeValue32 == null ? "" : attributeValue32;
                                                String attributeValue33 = xmlPullParser.getAttributeValue(null, "timescale");
                                                long j63 = attributeValue33 == null ? 1L : Long.parseLong(attributeValue33);
                                                String attributeValue34 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                                long j64 = attributeValue34 == null ? 0L : Long.parseLong(attributeValue34);
                                                ArrayList arrayList53 = new ArrayList();
                                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
                                                while (true) {
                                                    xmlPullParser.next();
                                                    String str102 = "Event";
                                                    if (d12.L(xmlPullParser, "Event")) {
                                                        String str103 = str97;
                                                        String attributeValue35 = xmlPullParser.getAttributeValue(null, str103);
                                                        long j65 = attributeValue35 == null ? 0L : Long.parseLong(attributeValue35);
                                                        str5 = str98;
                                                        String attributeValue36 = xmlPullParser.getAttributeValue(null, str5);
                                                        long j66 = attributeValue36 == null ? C.TIME_UNSET : Long.parseLong(attributeValue36);
                                                        String attributeValue37 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                        long j67 = attributeValue37 == null ? 0L : Long.parseLong(attributeValue37);
                                                        int i51 = jya.a;
                                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                                        long jW = jya.W(j66, 1000L, j63, roundingMode);
                                                        long jW2 = jya.W(j67 - j64, 1000000L, j63, roundingMode);
                                                        String attributeValue38 = xmlPullParser.getAttributeValue(null, "messageData");
                                                        if (attributeValue38 == null) {
                                                            attributeValue38 = null;
                                                        }
                                                        byteArrayOutputStream2.reset();
                                                        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                                        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream2, StandardCharsets.UTF_8.name());
                                                        xmlPullParser.nextToken();
                                                        while (!d12.I(xmlPullParser, str102)) {
                                                            switch (xmlPullParser.getEventType()) {
                                                                case 0:
                                                                    byteArrayOutputStream2 = byteArrayOutputStream2;
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                                                                    break;
                                                                case 1:
                                                                    byteArrayOutputStream2 = byteArrayOutputStream2;
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    xmlSerializerNewSerializer.endDocument();
                                                                    break;
                                                                case 2:
                                                                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    int i52 = i3;
                                                                    while (i52 < xmlPullParser.getAttributeCount()) {
                                                                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i52), xmlPullParser.getAttributeName(i52), xmlPullParser.getAttributeValue(i52));
                                                                        i52++;
                                                                        str102 = str102;
                                                                        str103 = str103;
                                                                    }
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 3:
                                                                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 4:
                                                                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 5:
                                                                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 6:
                                                                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 7:
                                                                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 8:
                                                                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 9:
                                                                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                case 10:
                                                                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                                default:
                                                                    str6 = str102;
                                                                    str7 = str103;
                                                                    break;
                                                            }
                                                            xmlPullParser.nextToken();
                                                            byteArrayOutputStream2 = byteArrayOutputStream2;
                                                            str102 = str6;
                                                            str103 = str7;
                                                        }
                                                        byteArrayOutputStream = byteArrayOutputStream2;
                                                        str3 = str103;
                                                        xmlSerializerNewSerializer.flush();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        Long lValueOf = Long.valueOf(jW2);
                                                        if (attributeValue38 != null) {
                                                            byteArray = attributeValue38.getBytes(StandardCharsets.UTF_8);
                                                        }
                                                        arrayList53.add(Pair.create(lValueOf, new vc3(str100, str101, jW, j65, byteArray)));
                                                    } else {
                                                        byteArrayOutputStream = byteArrayOutputStream2;
                                                        str5 = str98;
                                                        str3 = str97;
                                                        b(xmlPullParser);
                                                    }
                                                    if (d12.I(xmlPullParser, "EventStream")) {
                                                        long[] jArr = new long[arrayList53.size()];
                                                        vc3[] vc3VarArr = new vc3[arrayList53.size()];
                                                        for (int i53 = i3; i53 < arrayList53.size(); i53++) {
                                                            Pair pair = (Pair) arrayList53.get(i53);
                                                            jArr[i53] = ((Long) pair.first).longValue();
                                                            vc3VarArr[i53] = (vc3) pair.second;
                                                        }
                                                        arrayList22.add(new dd3(str100, str101, jArr, vc3VarArr));
                                                        str4 = str5;
                                                        arrayList21 = arrayList52;
                                                        j2 = j60;
                                                        j6 = j61;
                                                        j7 = j62;
                                                    } else {
                                                        str100 = str100;
                                                        str101 = str101;
                                                        str98 = str5;
                                                        j63 = j63;
                                                        str43 = str43;
                                                        j64 = j64;
                                                        byteArrayOutputStream2 = byteArrayOutputStream;
                                                        str97 = str3;
                                                    }
                                                }
                                            } else {
                                                str2 = str99;
                                                str3 = str97;
                                                if (d12.L(xmlPullParser, "SegmentBase")) {
                                                    ia9VarR = p(xmlPullParser, null);
                                                    arrayList22 = arrayList22;
                                                    str4 = str98;
                                                    arrayList21 = arrayList52;
                                                    j2 = j60;
                                                    j6 = j61;
                                                    j7 = j62;
                                                    j3 = C.TIME_UNSET;
                                                } else if (d12.L(xmlPullParser, "SegmentList")) {
                                                    j3 = C.TIME_UNSET;
                                                    long jD9 = d(xmlPullParser, C.TIME_UNSET);
                                                    arrayList22 = arrayList22;
                                                    str4 = str98;
                                                    j6 = j61;
                                                    ia9VarR = q(xmlPullParser, null, j6, j62, j4, jD9, j60);
                                                    j7 = j62;
                                                    j36 = jD9;
                                                    arrayList21 = arrayList52;
                                                    j2 = j60;
                                                } else {
                                                    str4 = str98;
                                                    j6 = j61;
                                                    j7 = j62;
                                                    j3 = C.TIME_UNSET;
                                                    if (d12.L(xmlPullParser, str44)) {
                                                        arrayList22 = arrayList22;
                                                        long jD10 = d(xmlPullParser, C.TIME_UNSET);
                                                        arrayList21 = arrayList52;
                                                        j2 = j60;
                                                        ia9VarR = r(xmlPullParser, null, ImmutableList.of(), j6, j7, j4, jD10, j2);
                                                        j6 = j6;
                                                        j7 = j7;
                                                        j36 = jD10;
                                                    } else {
                                                        arrayList21 = arrayList52;
                                                        j2 = j60;
                                                        if (d12.L(xmlPullParser, "AssetIdentifier")) {
                                                            arrayList22 = arrayList22;
                                                            i(xmlPullParser, "AssetIdentifier");
                                                        } else {
                                                            arrayList22 = arrayList22;
                                                            b(xmlPullParser);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        j3 = C.TIME_UNSET;
                                    }
                                    if (d12.I(xmlPullParser, obj)) {
                                        Pair pairCreate2 = Pair.create(new bo7(attributeValue11, j33, arrayList21, arrayList22), Long.valueOf(j7));
                                        bo7 bo7Var = (bo7) pairCreate2.first;
                                        if (bo7Var.b != j3) {
                                            long jLongValue = ((Long) pairCreate2.second).longValue();
                                            long j68 = jLongValue == j3 ? j3 : jLongValue + bo7Var.b;
                                            arrayList18 = arrayList18;
                                            arrayList18.add(bo7Var);
                                            j28 = j68;
                                        } else {
                                            if (!zEquals) {
                                                throw ParserException.createForMalformedManifest("Unable to determine start of period " + arrayList18.size(), null);
                                            }
                                            i33 = i4;
                                            j28 = j5;
                                            arrayList18 = arrayList18;
                                        }
                                    } else {
                                        obj = obj;
                                        j35 = j7;
                                        arrayList17 = arrayList;
                                        j28 = j5;
                                        arrayList18 = arrayList18;
                                        jD = jD;
                                        arrayList23 = arrayList3;
                                        str36 = str36;
                                        arrayList20 = arrayList2;
                                        str41 = str4;
                                        arrayList21 = arrayList21;
                                        arrayList22 = arrayList22;
                                        j34 = j6;
                                        j32 = j2;
                                        str42 = str2;
                                        jD2 = j4;
                                        z = z;
                                        str37 = str;
                                        str40 = str3;
                                    }
                                }
                            } else {
                                z = z;
                                arrayList18 = arrayList18;
                                j2 = j32;
                                j3 = j;
                                arrayList = arrayList17;
                                jD = jD;
                                b(xmlPullParser);
                                j28 = j28;
                            }
                        }
                        if (d12.I(xmlPullParser, "MPD")) {
                            if (j23 == j3) {
                                if (j28 != j3) {
                                    j23 = j28;
                                } else if (!zEquals) {
                                    throw ParserException.createForMalformedManifest("Unable to determine duration of static manifest.", null);
                                }
                            }
                            if (arrayList18.isEmpty()) {
                                throw ParserException.createForMalformedManifest("No periods found.", null);
                            }
                            return new a02(jR, j23, j24, zEquals, j25, j2, j27, jR2, j98Var, f70Var, kd6Var, uriK, arrayList18);
                        }
                        j26 = j2;
                        j22 = j3;
                        arrayList17 = arrayList;
                        i30 = i3;
                        i2 = i4;
                        arrayList19 = arrayList19;
                        z = z;
                        str35 = null;
                        arrayList18 = arrayList18;
                        jD = jD;
                    }
                }
                j3 = j;
            }
            arrayList = arrayList17;
            j2 = j26;
            if (d12.I(xmlPullParser, "MPD")) {
                if (j23 == j3) {
                    if (j28 != j3) {
                        j23 = j28;
                    } else if (!zEquals) {
                        throw ParserException.createForMalformedManifest("Unable to determine duration of static manifest.", null);
                    }
                }
                if (arrayList18.isEmpty()) {
                    return new a02(jR, j23, j24, zEquals, j25, j2, j27, jR2, j98Var, f70Var, kd6Var, uriK, arrayList18);
                }
                throw ParserException.createForMalformedManifest("No periods found.", null);
            }
            j26 = j2;
            j22 = j3;
            arrayList17 = arrayList;
            i30 = i3;
            i2 = i4;
            arrayList19 = arrayList19;
            z = z;
            str35 = null;
            arrayList18 = arrayList18;
            jD = jD;
        }
    }

    public static hg8 m(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j2 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j2 = (Long.parseLong(strArrSplit[1]) - j) + 1;
            }
        } else {
            j = 0;
        }
        return new hg8(attributeValue, j, j2);
    }

    public static int n(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int o(ArrayList arrayList) {
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (ofa.j("http://dashif.org/guidelines/trickmode", ((if2) arrayList.get(i3)).a)) {
                i2 = 16384;
            }
        }
        return i2;
    }

    public static ha9 p(XmlPullParser xmlPullParser, ha9 ha9Var) throws XmlPullParserException, IOException {
        long j = ha9Var != null ? ha9Var.b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j = Long.parseLong(attributeValue);
        }
        long j2 = j;
        long j3 = ha9Var != null ? ha9Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j3 = Long.parseLong(attributeValue2);
        }
        long j4 = j3;
        long j5 = ha9Var != null ? ha9Var.d : 0L;
        long j6 = ha9Var != null ? ha9Var.e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] strArrSplit = attributeValue3.split("-");
            j5 = Long.parseLong(strArrSplit[0]);
            j6 = (Long.parseLong(strArrSplit[1]) - j5) + 1;
        }
        long j7 = j6;
        long j8 = j5;
        hg8 hg8VarM = ha9Var != null ? ha9Var.a : null;
        while (true) {
            xmlPullParser.next();
            if (d12.L(xmlPullParser, "Initialization")) {
                hg8VarM = m(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            hg8 hg8Var = hg8VarM;
            if (d12.I(xmlPullParser, "SegmentBase")) {
                return new ha9(hg8Var, j2, j4, j8, j7);
            }
            hg8VarM = hg8Var;
        }
    }

    public static ea9 q(XmlPullParser xmlPullParser, ea9 ea9Var, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6 = ea9Var != null ? ea9Var.b : 1L;
        List arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j6 = Long.parseLong(attributeValue);
        }
        long j7 = j6;
        long j8 = ea9Var != null ? ea9Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j8 = Long.parseLong(attributeValue2);
        }
        long j9 = j8;
        long j10 = ea9Var != null ? ea9Var.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j10 = Long.parseLong(attributeValue3);
        }
        long j11 = j10;
        long j12 = ea9Var != null ? ea9Var.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j12 = Long.parseLong(attributeValue4);
        }
        long j13 = j12;
        long j14 = j4 == C.TIME_UNSET ? j3 : j4;
        long j15 = j14 == Long.MAX_VALUE ? -9223372036854775807L : j14;
        hg8 hg8VarM = null;
        List listS = null;
        do {
            xmlPullParser.next();
            if (d12.L(xmlPullParser, "Initialization")) {
                hg8VarM = m(xmlPullParser, "sourceURL", "range");
            } else if (d12.L(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j7, j2);
            } else if (d12.L(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!d12.I(xmlPullParser, "SegmentList"));
        if (ea9Var != null) {
            if (hg8VarM == null) {
                hg8VarM = ea9Var.a;
            }
            if (listS == null) {
                listS = ea9Var.f;
            }
            if (arrayList == null) {
                arrayList = ea9Var.j;
            }
        }
        return new ea9(hg8VarM, j7, j9, j13, j11, listS, j15, arrayList, jya.O(j5), jya.O(j));
    }

    public static fa9 r(XmlPullParser xmlPullParser, fa9 fa9Var, List list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long j6;
        long j7 = fa9Var != null ? fa9Var.b : 1L;
        hg8 hg8VarM = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j7 = Long.parseLong(attributeValue);
        }
        long j8 = j7;
        long j9 = fa9Var != null ? fa9Var.c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j9 = Long.parseLong(attributeValue2);
        }
        long j10 = j9;
        long j11 = fa9Var != null ? fa9Var.e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j11 = Long.parseLong(attributeValue3);
        }
        long j12 = j11;
        long j13 = fa9Var != null ? fa9Var.d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j13 = Long.parseLong(attributeValue4);
        }
        long j14 = j13;
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                j6 = -1;
                break;
            }
            if2 if2Var = (if2) list.get(i2);
            if (ofa.j("http://dashif.org/guidelines/last-segment-number", if2Var.a)) {
                j6 = Long.parseLong(if2Var.b);
                break;
            }
            i2++;
        }
        long j15 = j6;
        long j16 = j4 == C.TIME_UNSET ? j3 : j4;
        long j17 = j16 == Long.MAX_VALUE ? -9223372036854775807L : j16;
        rl7 rl7VarT = t(xmlPullParser, "media", fa9Var != null ? fa9Var.k : null);
        rl7 rl7VarT2 = t(xmlPullParser, GatewayException.GATEWAY_RESPONSE_DEPTH_INITIALIZATION, fa9Var != null ? fa9Var.j : null);
        List listS = null;
        do {
            xmlPullParser.next();
            if (d12.L(xmlPullParser, "Initialization")) {
                hg8VarM = m(xmlPullParser, "sourceURL", "range");
            } else if (d12.L(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j8, j2);
            } else {
                b(xmlPullParser);
            }
        } while (!d12.I(xmlPullParser, "SegmentTemplate"));
        if (fa9Var != null) {
            if (hg8VarM == null) {
                hg8VarM = fa9Var.a;
            }
            if (listS == null) {
                listS = fa9Var.f;
            }
        }
        return new fa9(hg8VarM, j8, j10, j14, j15, j12, listS, j17, rl7VarT2, rl7VarT, jya.O(j5), jya.O(j));
    }

    public static ArrayList s(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        long j3;
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long j4 = -9223372036854775807L;
        boolean z = false;
        int i2 = 0;
        do {
            xmlPullParser.next();
            if (d12.L(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long j5 = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z) {
                    int i3 = i2;
                    j3 = j5;
                    jA = a(arrayList, jA, j4, i3, j3);
                } else {
                    j3 = j5;
                }
                if (j3 != C.TIME_UNSET) {
                    jA = j3;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                j4 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i2 = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z = true;
            } else {
                b(xmlPullParser);
            }
        } while (!d12.I(xmlPullParser, "SegmentTimeline"));
        if (z) {
            int i4 = jya.a;
            a(arrayList, jA, j4, i2, jya.W(j2, j, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00fc. Please report as an issue. */
    public static rl7 t(XmlPullParser xmlPullParser, String str, rl7 rl7Var) {
        String strSubstring;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return rl7Var;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int length = 0;
        while (length < attributeValue.length()) {
            int iIndexOf = attributeValue.indexOf("$", length);
            if (iIndexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length));
                length = attributeValue.length();
            } else if (iIndexOf != length) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(length, iIndexOf));
                length = iIndexOf;
            } else if (attributeValue.startsWith("$$", length)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                length += 2;
            } else {
                arrayList3.add("");
                int i2 = length + 1;
                int iIndexOf2 = attributeValue.indexOf("$", i2);
                String strSubstring2 = attributeValue.substring(i2, iIndexOf2);
                if (strSubstring2.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring.concat(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    switch (strSubstring2) {
                        case "Number":
                            arrayList2.add(2);
                            break;
                        case "Time":
                            arrayList2.add(4);
                            break;
                        case "Bandwidth":
                            arrayList2.add(3);
                            break;
                        default:
                            zg0.p("Invalid template: ".concat(attributeValue));
                            return null;
                    }
                    arrayList3.set(arrayList2.size() - 1, strSubstring);
                }
                arrayList.add("");
                length = iIndexOf2 + 1;
            }
        }
        return new rl7(arrayList, 19, arrayList2, arrayList3);
    }

    @Override // defpackage.kl7
    public final Object e(Uri uri, d22 d22Var) throws ParserException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            xmlPullParserNewPullParser.setInput(d22Var, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return l(xmlPullParserNewPullParser, uri);
            }
            throw ParserException.createForMalformedManifest("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            throw ParserException.createForMalformedManifest(null, e2);
        }
    }
}
