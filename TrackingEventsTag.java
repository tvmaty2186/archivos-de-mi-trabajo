package io.bidmachine.iab.vast.tags;

import androidx.core.app.NotificationCompat;
import defpackage.uza;
import io.bidmachine.iab.vast.TrackingEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
class TrackingEventsTag extends VastXmlTag {
    private final EnumMap c;

    public TrackingEventsTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        TrackingEvent trackingEventValueOf;
        super(xmlPullParser);
        this.c = new EnumMap(TrackingEvent.class);
        xmlPullParser.require(2, null, "TrackingEvents");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.a(xmlPullParser.getName(), "Tracking")) {
                    String strA = new TrackingTag(xmlPullParser).a(NotificationCompat.CATEGORY_EVENT);
                    try {
                        trackingEventValueOf = TrackingEvent.valueOf(strA);
                    } catch (Exception unused) {
                        uza.a("VastXmlTag", "Event: %s is not valid. Skipping it.", strA);
                        trackingEventValueOf = null;
                    }
                    if (trackingEventValueOf != null) {
                        String strC = VastXmlTag.c(xmlPullParser);
                        List list = (List) this.c.get(trackingEventValueOf);
                        if (list != null) {
                            list.add(strC);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strC);
                            this.c.put(trackingEventValueOf, arrayList);
                        }
                    } else {
                        VastXmlTag.d(xmlPullParser);
                    }
                } else {
                    VastXmlTag.d(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "TrackingEvents");
    }

    public EnumMap a() {
        return this.c;
    }
}
