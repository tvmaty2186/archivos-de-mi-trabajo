package com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> sya(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return ycx(xmlPullParser, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    public static com.bytedance.sdk.openadsdk.core.xkz.zb ycx(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        com.bytedance.sdk.openadsdk.core.xkz.zb zbVar;
        int i2;
        int i3;
        int i4;
        com.bytedance.sdk.openadsdk.core.xkz.zb zbVar2 = null;
        while (true) {
            int i5 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("Icons")) {
                return zbVar2;
            }
            xmlPullParser.next();
            int i6 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Icon")) {
                String str = lud.ul;
                int iZb = lud.zb(xmlPullParser.getAttributeValue(str, TJAdUnitConstants.String.WIDTH));
                int iZb2 = lud.zb(xmlPullParser.getAttributeValue(str, TJAdUnitConstants.String.HEIGHT));
                if (iZb <= 0 || iZb > 300 || iZb2 <= 0 || iZb2 > 300) {
                    lud.ycx(xmlPullParser);
                    zbVar2 = zbVar2;
                } else {
                    int iYcx = com.bytedance.sdk.openadsdk.core.xkz.zb.ycx.ycx(xmlPullParser.getAttributeValue(str, "offset"));
                    int iYcx2 = com.bytedance.sdk.openadsdk.core.xkz.zb.ycx.ycx(xmlPullParser.getAttributeValue(str, "duration"));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    lud.ycx ycxVar = null;
                    String strZb = null;
                    while (true) {
                        if (xmlPullParser.next() == i5 && xmlPullParser.getName().equals("Icon")) {
                            break;
                        }
                        ArrayList arrayList3 = arrayList;
                        ArrayList arrayList4 = arrayList2;
                        if (xmlPullParser.getEventType() == i6) {
                            String name = xmlPullParser.getName();
                            name.getClass();
                            zbVar = zbVar2;
                            i2 = iYcx2;
                            switch (name) {
                                case "IconViewTracking":
                                    i3 = 3;
                                    i4 = 2;
                                    arrayList4.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(lud.zb(xmlPullParser, "IconViewTracking")).ycx());
                                    break;
                                case "IFrameResource":
                                    i3 = 3;
                                    i4 = 2;
                                    if (ycxVar != null) {
                                        lud.ycx(xmlPullParser);
                                        break;
                                    } else {
                                        ycxVar = new lud.ycx(lud.zb(xmlPullParser, "IFrameResource"), com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.NONE, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.IFRAME_RESOURCE);
                                        break;
                                    }
                                    break;
                                case "StaticResource":
                                    i3 = 3;
                                    i4 = 2;
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.NONE;
                                    String lowerCase = xmlPullParser.getAttributeValue(lud.ul, "creativeType").toLowerCase();
                                    Set<String> set = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.ycx;
                                    ycxVar = new lud.ycx((set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.contains(lowerCase)) ? lud.zb(xmlPullParser, "StaticResource") : null, set.contains(lowerCase) ? com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.IMAGE : com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.JAVASCRIPT, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.STATIC_RESOURCE);
                                    break;
                                case "IconClicks":
                                    while (true) {
                                        i3 = 3;
                                        if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("IconClicks")) {
                                            break;
                                        }
                                        if (xmlPullParser.getEventType() == 2) {
                                            if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                strZb = lud.zb(xmlPullParser, "IconClickThrough");
                                            } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                arrayList3.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(lud.zb(xmlPullParser, "IconClickTracking")).ycx());
                                            }
                                        }
                                    }
                                    i4 = 2;
                                    break;
                                case "HTMLResource":
                                    if (ycxVar != null && ycxVar.sya != com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.IFRAME_RESOURCE) {
                                        i3 = 3;
                                        i4 = 2;
                                        lud.ycx(xmlPullParser);
                                        break;
                                    } else {
                                        ycxVar = new lud.ycx(lud.zb(xmlPullParser, "HTMLResource"), com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.NONE, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.HTML_RESOURCE);
                                        zbVar2 = zbVar;
                                        iYcx2 = i2;
                                        i5 = 3;
                                        i6 = 2;
                                        break;
                                    }
                                    break;
                                default:
                                    i3 = 3;
                                    i4 = 2;
                                    lud.ycx(xmlPullParser);
                                    break;
                            }
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                        } else {
                            zbVar = zbVar2;
                            i2 = iYcx2;
                            i3 = i5;
                            i4 = i6;
                        }
                        i5 = i3;
                        i6 = i4;
                        zbVar2 = zbVar;
                        iYcx2 = i2;
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                    }
                    if (ycxVar != null && (zbVar2 == null || TextUtils.isEmpty(zbVar2.lud()))) {
                        zbVar2 = new com.bytedance.sdk.openadsdk.core.xkz.zb(iZb, iZb2, iYcx, iYcx2, ycxVar.zb, ycxVar.sya, ycxVar.ycx, arrayList, arrayList2, strZb);
                        lud.ycx(xmlPullParser, "Icons", i5);
                    }
                }
            } else {
                zbVar2 = zbVar2;
            }
        }
    }

    public static double zb(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String[] strArrSplit = lud.zb(xmlPullParser, "Duration").split(":");
        if (strArrSplit.length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(strArrSplit[1].trim()) * 60) + (Integer.parseInt(strArrSplit[0].trim()) * 3600) + Float.parseFloat(strArrSplit[2].trim());
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "d+cjkAKuWcaSWdJP", "XOs5owq4bMikX8VcmBivJg==", 203);
            return 0.0d;
        }
    }

    private static String ycx(XmlPullParser xmlPullParser, int i2, double d, com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar) throws XmlPullParserException, IOException {
        double d2 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = lud.ul;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iZb = lud.zb(xmlPullParser.getAttributeValue(str2, TJAdUnitConstants.String.WIDTH));
                int iZb2 = lud.zb(xmlPullParser.getAttributeValue(str2, TJAdUnitConstants.String.HEIGHT));
                int iZb3 = lud.zb(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strZb = lud.zb(xmlPullParser, "MediaFile");
                if (iZb > 0 && iZb2 > 0 && com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx.contains(attributeValue) && !TextUtils.isEmpty(strZb)) {
                    double dYcx = com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(i2, d, iZb, iZb2, iZb3, attributeValue);
                    if (dYcx > d2) {
                        str = strZb;
                        d2 = dYcx;
                        i3 = iZb;
                        i4 = iZb2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            ycxVar.dj(str);
            ycxVar.ycx(i3);
            ycxVar.zb(i4);
        }
        return str;
    }

    public static void ycx(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar, int i2, double d) throws XmlPullParserException, IOException {
        boolean z = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z && TextUtils.isEmpty(ycxVar.ul())) {
                        lud.ycx(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.getClass();
                    switch (name) {
                        case "VideoClicks":
                            ycx(xmlPullParser, ycxVar);
                            break;
                        case "Duration":
                            ycxVar.ycx(zb(xmlPullParser));
                            break;
                        case "MediaFiles":
                            ycx(xmlPullParser, i2, d, ycxVar);
                            z = true;
                            break;
                        case "Icons":
                            com.bytedance.sdk.openadsdk.core.xkz.zb zbVarYcx = ycx(xmlPullParser);
                            if (zbVarYcx != null && ycxVar.zb() == null) {
                                ycxVar.ycx(zbVarYcx);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            ycx(xmlPullParser, ycxVar.ycx());
                            break;
                        default:
                            lud.ycx(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static void ycx(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.xkz.dj djVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(lud.ul, NotificationCompat.CATEGORY_EVENT);
                    if (TextUtils.isEmpty(attributeValue)) {
                        lud.ycx(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "midpoint":
                                djVar.ycx(lud.zb(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case "thirdQuartile":
                                djVar.ycx(lud.zb(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case "resume":
                                djVar.sya(ycx(xmlPullParser, true));
                                break;
                            case "unmute":
                                djVar.ok(ycx(xmlPullParser, true));
                                break;
                            case "complete":
                                djVar.dj(sya(xmlPullParser));
                                break;
                            case "mute":
                                djVar.ea(ycx(xmlPullParser, true));
                                break;
                            case "skip":
                                djVar.lt(sya(xmlPullParser));
                                break;
                            case "close":
                                djVar.lud(sya(xmlPullParser));
                                break;
                            case "pause":
                                djVar.zb(ycx(xmlPullParser, true));
                                break;
                            case "start":
                            case "creativeView":
                                djVar.ycx(lud.zb(xmlPullParser, "Tracking"), 0L);
                                break;
                            case "firstQuartile":
                                djVar.ycx(lud.zb(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    lud.ycx(xmlPullParser);
                }
            }
        }
    }

    private static void ycx(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals("ClickThrough")) {
                    ycxVar.sya(lud.zb(xmlPullParser, "ClickThrough"));
                } else if (!name.equals("ClickTracking")) {
                    lud.ycx(xmlPullParser);
                } else {
                    ycxVar.ycx().ul(lud.ycx(xmlPullParser, "ClickTracking"));
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ycx(XmlPullParser xmlPullParser, boolean z) throws XmlPullParserException, IOException {
        return lud.ycx(xmlPullParser, "Tracking", z);
    }
}
