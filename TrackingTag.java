package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TrackingTag extends VastXmlTag {
    private static final String[] c = {NotificationCompat.CATEGORY_EVENT};

    public TrackingTag(XmlPullParser xmlPullParser) {
        super(xmlPullParser);
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return c;
    }
}
