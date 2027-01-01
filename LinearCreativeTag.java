package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.uza;
import io.bidmachine.iab.vast.TrackingEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class LinearCreativeTag extends CreativeContentTag {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f3183i = {"skipoffset"};
    private Float c;
    private List d;
    private VideoClicksTag e;
    private String f;
    private EnumMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3184h;

    public LinearCreativeTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        this.f3184h = -1;
        xmlPullParser.require(2, null, "Linear");
        int iE = VastXmlTag.e(a("skipoffset"));
        if (iE > -1) {
            a(iE);
        }
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.a(name, "Duration")) {
                    float fE = VastXmlTag.e(VastXmlTag.c(xmlPullParser));
                    if (fE > -1.0f) {
                        setDurationSec(Float.valueOf(fE));
                    }
                } else if (VastXmlTag.a(name, "MediaFiles")) {
                    a(e(xmlPullParser));
                } else if (VastXmlTag.a(name, "VideoClicks")) {
                    a(new VideoClicksTag(xmlPullParser));
                } else if (VastXmlTag.a(name, "AdParameters")) {
                    setAdParameters(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "TrackingEvents")) {
                    a(new TrackingEventsTag(xmlPullParser).a());
                } else {
                    VastXmlTag.d(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Linear");
    }

    private void a(List list) {
        this.d = list;
    }

    private static List e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "MediaFiles");
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (VastXmlTag.a(xmlPullParser.getName(), "MediaFile")) {
                    MediaFileTag mediaFileTag = new MediaFileTag(xmlPullParser);
                    if (mediaFileTag.isValidTag()) {
                        arrayList.add(mediaFileTag);
                    } else {
                        uza.a("VastXmlTag", "MediaFile: is not valid. Skipping it.", new Object[0]);
                        VastXmlTag.d(xmlPullParser);
                    }
                } else {
                    VastXmlTag.d(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "MediaFiles");
        return arrayList;
    }

    @Nullable
    public String getAdParameters() {
        return this.f;
    }

    @Nullable
    public Float getDurationSec() {
        return this.c;
    }

    @Nullable
    public List<MediaFileTag> getMediaFileTagList() {
        return this.d;
    }

    public int getSkipOffsetSec() {
        return this.f3184h;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return f3183i;
    }

    @Nullable
    public Map<TrackingEvent, List<String>> getTrackingEventListMap() {
        return this.g;
    }

    @Nullable
    public VideoClicksTag getVideoClicksTag() {
        return this.e;
    }

    public void setAdParameters(@Nullable String str) {
        this.f = str;
    }

    public void setDurationSec(@Nullable Float f) {
        this.c = f;
    }

    private void a(VideoClicksTag videoClicksTag) {
        this.e = videoClicksTag;
    }

    private void a(EnumMap enumMap) {
        this.g = enumMap;
    }

    private void a(int i2) {
        this.f3184h = i2;
    }
}
