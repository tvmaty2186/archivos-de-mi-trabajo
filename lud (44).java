package com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx;

import android.content.Context;
import android.text.TextUtils;
import android.util.Xml;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.xkz.jc;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud extends com.bytedance.sdk.openadsdk.core.xkz.ycx.zb {
    public static final String ul = null;

    public lud(Context context, int i2, int i3) {
        super(context, i2, i3);
    }

    private void sya(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx((tn) null, (List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya>) Collections.singletonList(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(str).ycx()), this.ycx > 0 ? com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.NO_ADS_VAST_RESPONSE : com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.UNDEFINED_ERROR, -1L, (String) null, (String) null), (com.bytedance.sdk.openadsdk.core.xkz.zb.sya.zb) null);
    }

    private com.bytedance.sdk.openadsdk.core.xkz.ycx ycx(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) throws Throwable {
        XmlPullParser xmlPullParser2;
        List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list2;
        XmlPullParser xmlPullParser3;
        List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list3;
        xmlPullParser.require(2, ul, "VAST");
        boolean z = false;
        String strZb = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    strZb = zb(xmlPullParser, name);
                } else {
                    if (!"Ad".equals(name)) {
                        xmlPullParser2 = xmlPullParser;
                        list2 = list;
                        ycx(xmlPullParser2);
                    } else if (ycx(xmlPullParser.getAttributeValue(ul, "sequence"))) {
                        while (true) {
                            if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                xmlPullParser2 = xmlPullParser;
                                list2 = list;
                                z = true;
                                break;
                            }
                            if (xmlPullParser.getEventType() == 2) {
                                String name2 = xmlPullParser.getName();
                                if ("InLine".equals(name2)) {
                                    xmlPullParser3 = xmlPullParser;
                                    list3 = list;
                                    com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarYcx = zb.ycx(this.zb, xmlPullParser3, list3, this.sya, this.dj);
                                    if (ycxVarYcx != null) {
                                        if (!TextUtils.isEmpty(ycxVarYcx.ul())) {
                                            return ycxVarYcx;
                                        }
                                        this.lud = -6;
                                        return null;
                                    }
                                } else {
                                    xmlPullParser3 = xmlPullParser;
                                    list3 = list;
                                    if ("Wrapper".equals(name2)) {
                                        com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarZb = zb(xmlPullParser3, list3);
                                        if (ycxVarZb != null) {
                                            return ycxVarZb;
                                        }
                                    } else {
                                        ycx(xmlPullParser3);
                                    }
                                }
                                xmlPullParser = xmlPullParser3;
                                list = list3;
                            }
                        }
                    } else {
                        ycx(xmlPullParser);
                        z = true;
                    }
                    xmlPullParser = xmlPullParser2;
                    list = list2;
                }
            }
        }
        if (!z) {
            this.lud = -4;
            sya(strZb);
        }
        if (this.lud == 0) {
            this.lud = -5;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [com.bytedance.sdk.openadsdk.core.xkz.ycx] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.lud, com.bytedance.sdk.openadsdk.core.xkz.ycx.zb] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v2 */
    private com.bytedance.sdk.openadsdk.core.xkz.ycx zb(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) throws Throwable {
        ?? r16;
        ?? r4 = 0;
        if (this.ycx >= 5) {
            ycx(xmlPullParser);
            return null;
        }
        com.bytedance.sdk.openadsdk.core.xkz.dj djVar = new com.bytedance.sdk.openadsdk.core.xkz.dj();
        String str = null;
        com.bytedance.sdk.openadsdk.core.xkz.sya syaVarYcx = null;
        Set<jc> setYcx = null;
        while (true) {
            if (xmlPullParser.getEventType() == 3 && "Wrapper".equals(xmlPullParser.getName())) {
                com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarYcx = ycx(str, r4, list);
                if (ycxVarYcx != null) {
                    if (ycxVarYcx.sya() == null) {
                        ycxVarYcx.ycx(syaVarYcx);
                    }
                    ycxVarYcx.ycx().ycx(djVar);
                    if (setYcx != null) {
                        ycxVarYcx.ycx(setYcx);
                    }
                }
                return ycxVarYcx;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.getClass();
                r16 = r4;
                switch (name) {
                    case "VASTAdTagURI":
                        String strYcx = ycx(zb(xmlPullParser, "VASTAdTagURI"), list);
                        if (!TextUtils.isEmpty(strYcx)) {
                            str = strYcx;
                            continue;
                            break;
                        } else {
                            ycx(xmlPullParser, "Wrapper", 3);
                            this.lud = -2;
                            return r16;
                        }
                        break;
                    case "Error":
                        list.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(zb(xmlPullParser, "Error")).ycx());
                        continue;
                        break;
                    case "Extensions":
                        break;
                    case "TrackingEvents":
                        sya.ycx(xmlPullParser, djVar);
                        continue;
                        break;
                    case "CompanionAds":
                        syaVarYcx = com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx.ycx.ycx(this.zb, xmlPullParser);
                        continue;
                        break;
                    case "ClickTracking":
                        djVar.ul(ycx(xmlPullParser, "ClickTracking"));
                        continue;
                        break;
                    case "Impression":
                        djVar.ycx(ycx(xmlPullParser, name));
                        continue;
                        break;
                    default:
                        continue;
                        break;
                }
                while (true) {
                    if (xmlPullParser.getEventType() != 3 || !"Extensions".equals(xmlPullParser.getName())) {
                        xmlPullParser.next();
                        if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                            setYcx = dj.ycx(xmlPullParser);
                        }
                    }
                }
            } else {
                r16 = r4;
            }
            r4 = r16;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        String dj;
        com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb sya;
        String ycx;
        com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx zb;
        final List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> lud = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> lt = new ArrayList();
        float ul = Float.MIN_VALUE;

        public ycx(String str, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar) {
            ycx(str, enumC0124ycx, zbVar);
        }

        public void ycx(String str) {
            this.lud.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(str).ycx());
        }

        public void zb(String str) {
            this.lt.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(str).ycx());
        }

        public void ycx(String str, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.EnumC0124ycx enumC0124ycx, com.bytedance.sdk.openadsdk.core.xkz.sya.ycx.zb zbVar) {
            this.ycx = str;
            this.zb = enumC0124ycx;
            this.sya = zbVar;
        }

        public ycx() {
        }
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVar) {
        if (this.lt == null) {
            this.lt = new com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx();
        }
        com.bytedance.sdk.openadsdk.core.xkz.ycx.zb.ycx ycxVar2 = this.lt;
        ycxVar2.ycx = this.lud;
        ycxVar2.zb = this.ycx;
        if (ycxVar != null) {
            ycxVar2.sya = ycxVar.ycx().zb.size() <= 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.xkz.ycx.zb
    public com.bytedance.sdk.openadsdk.core.xkz.ycx ycx(String str, File file, List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> list) throws Throwable {
        InputStream fileInputStream;
        this.lud = 0;
        InputStream inputStream = null;
        if (this.zb == null) {
            this.lud = -1;
            return null;
        }
        if (TextUtils.isEmpty(str) && file == null) {
            this.lud = -2;
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                fileInputStream = new ByteArrayInputStream(str.getBytes(C.UTF8_NAME));
            } else {
                fileInputStream = new FileInputStream(file);
            }
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
                    xmlPullParserNewPullParser.setInput(fileInputStream, C.UTF8_NAME);
                    xmlPullParserNewPullParser.nextTag();
                    com.bytedance.sdk.openadsdk.core.xkz.ycx ycxVarYcx = ycx(xmlPullParserNewPullParser, list);
                    ycx(ycxVarYcx);
                    try {
                        fileInputStream.close();
                        return ycxVarYcx;
                    } catch (IOException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 89);
                        return ycxVarYcx;
                    }
                } catch (Exception e2) {
                    e = e2;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 82);
                    this.lud = -3;
                    ycx((com.bytedance.sdk.openadsdk.core.xkz.ycx) null);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 89);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = fileInputStream;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "S+8/hgauX8aTXu9QgA==", 89);
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ycx(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return ycx(xmlPullParser, str, false);
    }

    public static List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ycx(XmlPullParser xmlPullParser, String str, boolean z) throws XmlPullParserException, IOException {
        return ycx(zb(xmlPullParser, str), z);
    }

    public static void ycx(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            g0.e();
            return;
        }
        int i2 = 1;
        while (i2 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static void ycx(XmlPullParser xmlPullParser, String str, int i2) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i2) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.xkz.zb.sya> ycx(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new com.bytedance.sdk.openadsdk.core.xkz.zb.sya.ycx(str).ycx(z).ycx());
    }

    public static String zb(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strTrim;
        String str2 = ul;
        xmlPullParser.require(2, str2, str);
        if (xmlPullParser.next() == 4) {
            strTrim = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            strTrim = "";
        }
        xmlPullParser.require(3, str2, str);
        return strTrim;
    }

    public static int zb(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J5xpJZ0k/CAbUkVw==", "be8+gTuxZfeVRtttjQOzLUk=", "T+EEmxc=", 235);
            return Integer.MIN_VALUE;
        }
    }
}
