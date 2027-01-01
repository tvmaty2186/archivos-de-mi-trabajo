package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.jl5;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.iab.vast.TrackingEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class CompanionTag extends VastXmlTag {
    private static final String[] j = {TJAdUnitConstants.String.WIDTH, TJAdUnitConstants.String.HEIGHT, "id", "assetWidth", "assetHeight", "expandedWidth", "expandedHeight", "apiFramework", "adSlotID", "required"};
    private StaticResourceTag c;
    private String d;
    private String e;
    private String f;
    private List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map f3181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f3182i;

    public CompanionTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        xmlPullParser.require(2, null, "Companion");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.a(name, "StaticResource")) {
                    StaticResourceTag staticResourceTag = new StaticResourceTag(xmlPullParser);
                    if (staticResourceTag.isValidTag()) {
                        a(staticResourceTag);
                    }
                } else if (VastXmlTag.a(name, "IFrameResource")) {
                    n(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "HTMLResource")) {
                    setHtmlResource(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "CompanionClickThrough")) {
                    m(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "CompanionClickTracking")) {
                    l(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "TrackingEvents")) {
                    a(new TrackingEventsTag(xmlPullParser).a());
                } else if (VastXmlTag.a(name, "AdParameters")) {
                    setAdParameters(VastXmlTag.c(xmlPullParser));
                } else {
                    VastXmlTag.d(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Companion");
    }

    private void a(StaticResourceTag staticResourceTag) {
        this.c = staticResourceTag;
    }

    private void l(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.g == null) {
            this.g = new ArrayList();
        }
        this.g.add(str);
    }

    private void m(String str) {
        this.f = str;
    }

    private void n(String str) {
        this.d = str;
    }

    @Nullable
    public String getAdParameters() {
        return this.f3182i;
    }

    @Nullable
    public String getCompanionClickThrough() {
        return this.f;
    }

    @Nullable
    public List<String> getCompanionClickTrackingList() {
        return this.g;
    }

    public int getHeight() {
        return b(TJAdUnitConstants.String.HEIGHT);
    }

    @Nullable
    public String getHtml() {
        String htmlForMraid = getHtmlForMraid();
        if (htmlForMraid != null) {
            return e.g(htmlForMraid);
        }
        return null;
    }

    @Nullable
    public String getHtmlForMraid() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        StaticResourceTag staticResourceTag = this.c;
        if (staticResourceTag != null) {
            return jl5.i("<script type='text/javascript'>document.write('<a style=\"display: flex; width: 100%; height: 100%; justify-content: center; align-items: center\" href=\"", this.f, "\" target=\"_blank\"><img style=\"border-style: none; height: 100%; width: 100%; object-fit: contain;\" src=\"", staticResourceTag.getText(), "\"/></a>');</script>");
        }
        if (this.d == null) {
            return null;
        }
        int width = getWidth();
        int height = getHeight();
        return dv9.l(jl5.m(width, height, "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"", "\" height=\"", "\" src=\""), this.d, "\"></iframe>");
    }

    @Nullable
    public String getHtmlResource() {
        return this.e;
    }

    @Nullable
    public String getIFrameResource() {
        return this.d;
    }

    @Nullable
    public StaticResourceTag getStaticResourceTag() {
        return this.c;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return j;
    }

    @Nullable
    public Map<TrackingEvent, List<String>> getTrackingEventListMap() {
        return this.f3181h;
    }

    public int getWidth() {
        return b(TJAdUnitConstants.String.WIDTH);
    }

    public boolean hasCreative() {
        return (this.e == null && this.c == null && this.d == null) ? false : true;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    public boolean isValidTag() {
        return (TextUtils.isEmpty(a(TJAdUnitConstants.String.WIDTH)) || TextUtils.isEmpty(a(TJAdUnitConstants.String.HEIGHT))) ? false : true;
    }

    public void setAdParameters(@Nullable String str) {
        this.f3182i = str;
    }

    public void setHtmlResource(@Nullable String str) {
        this.e = str;
    }

    private void a(Map map) {
        this.f3181h = map;
    }
}
