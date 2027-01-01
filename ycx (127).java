package com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.tapjoy.TJAdUnitConstants;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static com.bytedance.sdk.openadsdk.core.xkz.sya ycx(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        lud.ycx ycxVar;
        int i2;
        byte b;
        if (context == null) {
            lud.ycx(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i3 = displayMetrics.widthPixels;
        int i4 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        int i5 = (int) (i3 / f);
        int i6 = (int) (i4 / f);
        float f2 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.xkz.sya syaVar = null;
        while (true) {
            int i7 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("CompanionAds")) {
                return syaVar;
            }
            xmlPullParser.next();
            int i8 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Companion")) {
                String str = lud.ul;
                int iZb = lud.zb(xmlPullParser.getAttributeValue(str, TJAdUnitConstants.String.WIDTH));
                int iZb2 = lud.zb(xmlPullParser.getAttributeValue(str, TJAdUnitConstants.String.HEIGHT));
                if (iZb < 300 || iZb2 < 250) {
                    lud.ycx(xmlPullParser);
                    f2 = f2;
                    syaVar = syaVar;
                } else {
                    lud.ycx ycxVar2 = new lud.ycx();
                    while (true) {
                        if (xmlPullParser.getEventType() == i7 && xmlPullParser.getName().equals("Companion")) {
                            break;
                        }
                        iZb2 = iZb2;
                        iZb = iZb;
                        xmlPullParser.next();
                        if (xmlPullParser.getEventType() == i8) {
                            String name = xmlPullParser.getName();
                            name.getClass();
                            f2 = f2;
                            syaVar = syaVar;
                            byte b2 = -1;
                            switch (name.hashCode()) {
                                case -375340334:
                                    if (name.equals("IFrameResource")) {
                                        b = 0;
                                        b2 = b;
                                        break;
                                    }
                                    break;
                                case -348198615:
                                    if (name.equals("CompanionClickThrough")) {
                                        b = 1;
                                        b2 = b;
                                        break;
                                    }
                                    break;
                                case 611554000:
                                    if (name.equals("TrackingEvents")) {
                                        b2 = 2;
                                    }
                                    break;
                                case 676623548:
                                    if (name.equals("StaticResource")) {
                                        b2 = 3;
                                    }
                                    break;
                                case 1877773523:
                                    if (name.equals("CompanionClickTracking")) {
                                        b = 4;
                                        b2 = b;
                                        break;
                                    }
                                    break;
                                case 1928285401:
                                    if (name.equals("HTMLResource")) {
                                        b = 5;
                                        b2 = b;
                                        break;
                                    }
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    lud.ycx ycxVar3 = ycxVar2;
                                    i2 = 2;
                                    Point pointYcx = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.ycx(context, iZb, iZb2, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.HTML_RESOURCE);
                                    int i9 = pointYcx.x;
                                    int i10 = pointYcx.y;
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.IFRAME_RESOURCE;
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.NONE;
                                    float fYcx = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx(i5, i6, i9, i10, zbVar, enumC0124ycx);
                                    String strZb = lud.zb(xmlPullParser, "IFrameResource");
                                    if (!TextUtils.isEmpty(strZb) && fYcx > ycxVar3.ul && fYcx > f2) {
                                        ycxVar3.ul = fYcx;
                                        ycxVar3.ycx(strZb, enumC0124ycx, zbVar);
                                        ycxVar2 = ycxVar3;
                                        i8 = i2;
                                        iZb = iZb;
                                        iZb2 = iZb2;
                                        f2 = f2;
                                        syaVar = syaVar;
                                        i7 = 3;
                                    } else {
                                        lud.ycx(xmlPullParser, "IFrameResource", 3);
                                        ycxVar2 = ycxVar3;
                                        i7 = 3;
                                        i8 = 2;
                                    }
                                    break;
                                case 1:
                                    i2 = 2;
                                    ycxVar2.dj = lud.zb(xmlPullParser, "CompanionClickThrough");
                                    i8 = i2;
                                    iZb = iZb;
                                    iZb2 = iZb2;
                                    f2 = f2;
                                    syaVar = syaVar;
                                    i7 = 3;
                                    break;
                                case 2:
                                    ycxVar = ycxVar2;
                                    while (true) {
                                        if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                            break;
                                        }
                                        if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                            ycxVar.zb(lud.zb(xmlPullParser, "Tracking"));
                                        }
                                    }
                                    ycxVar2 = ycxVar;
                                    iZb2 = iZb2;
                                    f2 = f2;
                                    syaVar = syaVar;
                                    i7 = 3;
                                    i8 = 2;
                                    break;
                                case 3:
                                    ycxVar = ycxVar2;
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx2 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.NONE;
                                    String lowerCase = xmlPullParser.getAttributeValue(lud.ul, "creativeType").toLowerCase();
                                    Set<String> set = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.ycx;
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx3 = set.contains(lowerCase) ? com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.IMAGE : com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.JAVASCRIPT;
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar2 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.STATIC_RESOURCE;
                                    Point pointYcx2 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.ycx(context, iZb, iZb2, zbVar2);
                                    float fYcx2 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx(i5, i6, pointYcx2.x, pointYcx2.y, zbVar2, enumC0124ycx3);
                                    String strZb2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.contains(lowerCase)) ? lud.zb(xmlPullParser, "StaticResource") : null;
                                    if (fYcx2 >= ycxVar.ul && fYcx2 > f2 && !TextUtils.isEmpty(strZb2)) {
                                        ycxVar.ul = fYcx2;
                                        ycxVar.ycx(strZb2, enumC0124ycx3, zbVar2);
                                        ycxVar2 = ycxVar;
                                        iZb2 = iZb2;
                                        f2 = f2;
                                        syaVar = syaVar;
                                        i7 = 3;
                                        i8 = 2;
                                    } else {
                                        lud.ycx(xmlPullParser, "StaticResource", 3);
                                        iZb = iZb;
                                        ycxVar2 = ycxVar;
                                        iZb2 = iZb2;
                                        f2 = f2;
                                        i8 = 2;
                                        i7 = 3;
                                        syaVar = syaVar;
                                    }
                                    break;
                                case 4:
                                    ycxVar2.ycx(lud.zb(xmlPullParser, "CompanionClickTracking"));
                                    iZb2 = iZb2;
                                    f2 = f2;
                                    syaVar = syaVar;
                                    i7 = 3;
                                    i8 = 2;
                                    break;
                                case 5:
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar3 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb.HTML_RESOURCE;
                                    Point pointYcx3 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.ycx(context, iZb, iZb2, zbVar3);
                                    int i11 = pointYcx3.x;
                                    int i12 = pointYcx3.y;
                                    com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx4 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx.NONE;
                                    ycxVar = ycxVar2;
                                    float fYcx3 = com.bytedance.sdk.openadsdk.core.xkz.sya.ycx(i5, i6, i11, i12, zbVar3, enumC0124ycx4);
                                    String strZb3 = lud.zb(xmlPullParser, "HTMLResource");
                                    if (!TextUtils.isEmpty(strZb3) && fYcx3 > ycxVar.ul && fYcx3 > f2) {
                                        ycxVar.ul = fYcx3;
                                        ycxVar.ycx(strZb3, enumC0124ycx4, zbVar3);
                                        ycxVar2 = ycxVar;
                                        iZb2 = iZb2;
                                        f2 = f2;
                                        syaVar = syaVar;
                                        i7 = 3;
                                        i8 = 2;
                                    } else {
                                        lud.ycx(xmlPullParser, "HTMLResource", 3);
                                        ycxVar2 = ycxVar;
                                        i8 = 2;
                                        i7 = 3;
                                    }
                                    break;
                                default:
                                    lud.ycx(xmlPullParser);
                                    ycxVar = ycxVar2;
                                    ycxVar2 = ycxVar;
                                    iZb2 = iZb2;
                                    f2 = f2;
                                    syaVar = syaVar;
                                    i7 = 3;
                                    i8 = 2;
                                    break;
                            }
                        } else {
                            iZb = iZb;
                            iZb2 = iZb2;
                        }
                    }
                    if (!TextUtils.isEmpty(ycxVar2.ycx) && ycxVar2.ul >= f2) {
                        com.bytedance.sdk.openadsdk.core.xkz.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.xkz.sya(iZb, iZb2, ycxVar2.zb, ycxVar2.sya, ycxVar2.ycx, ycxVar2.lud, ycxVar2.lt, ycxVar2.dj);
                        f2 = ycxVar2.ul;
                        syaVar = syaVar2;
                    }
                }
            } else {
                f2 = f2;
                syaVar = syaVar;
            }
        }
    }
}
