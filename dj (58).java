package com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.xkz.jc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    public static Set<jc> ycx(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        jc jcVarYcx;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(lud.ul, "vendor");
                    String strZb = null;
                    String strZb2 = null;
                    String strZb3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() == 3 && "Verification".equals(xmlPullParser.getName())) {
                            break;
                        }
                        xmlPullParser.next();
                        if (xmlPullParser.getEventType() == 2) {
                            String name = xmlPullParser.getName();
                            name.getClass();
                            switch (name) {
                                case "Tracking":
                                    if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(lud.ul, NotificationCompat.CATEGORY_EVENT))) {
                                        break;
                                    } else {
                                        strZb3 = lud.zb(xmlPullParser, "Tracking");
                                        break;
                                    }
                                    break;
                                case "JavaScriptResource":
                                    if (!CampaignEx.KEY_OMID.equals(xmlPullParser.getAttributeValue(lud.ul, "apiFramework"))) {
                                        break;
                                    } else {
                                        strZb = lud.zb(xmlPullParser, "JavaScriptResource");
                                        break;
                                    }
                                    break;
                                case "VerificationParameters":
                                    strZb2 = lud.zb(xmlPullParser, "VerificationParameters");
                                    break;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strZb) && (jcVarYcx = jc.ycx(strZb, attributeValue, strZb2, strZb3)) != null) {
                        hashSet.add(jcVarYcx);
                    }
                } else {
                    lud.ycx(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
