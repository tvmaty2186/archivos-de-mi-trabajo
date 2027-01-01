package io.bidmachine.iab.vast.tags;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.iab.utils.IabElementStyle;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class AppodealExtensionTag extends ExtensionTag {
    private final IabElementStyle d;
    private final IabElementStyle e;
    private final IabElementStyle f;
    private final IabElementStyle g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final IabElementStyle f3179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final IabElementStyle f3180i;
    private final IabElementStyle j;
    private final IabElementStyle k;
    private final PostBannerTag l;
    private Integer m;
    private Integer n;
    private CompanionTag o;
    private Boolean p;
    private Float q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private Integer v;

    public AppodealExtensionTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        super(xmlPullParser);
        this.d = new IabElementStyle();
        this.e = new IabElementStyle();
        this.f = new IabElementStyle();
        this.g = new IabElementStyle();
        this.f3179h = new IabElementStyle();
        this.f3180i = new IabElementStyle();
        this.j = new IabElementStyle();
        this.k = new IabElementStyle();
        this.l = new PostBannerTag();
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        xmlPullParser.require(2, null, "Extension");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (VastXmlTag.a(name, "Video")) {
                    VastXmlTag.a(xmlPullParser, this.d);
                } else if (VastXmlTag.a(name, "LoadingView")) {
                    VastXmlTag.a(xmlPullParser, this.j);
                } else if (VastXmlTag.a(name, "Countdown")) {
                    VastXmlTag.a(xmlPullParser, this.k);
                } else if (VastXmlTag.a(name, "Progress")) {
                    VastXmlTag.a(xmlPullParser, this.f3179h);
                } else if (VastXmlTag.a(name, "ClosableView")) {
                    VastXmlTag.a(xmlPullParser, this.g);
                } else if (VastXmlTag.a(name, "Mute")) {
                    VastXmlTag.a(xmlPullParser, this.f);
                } else if (VastXmlTag.a(name, "CTA")) {
                    VastXmlTag.a(xmlPullParser, this.e);
                } else if (VastXmlTag.a(name, "RepeatView")) {
                    VastXmlTag.a(xmlPullParser, this.f3180i);
                } else if (VastXmlTag.a(name, "Postbanner")) {
                    this.l.parse(xmlPullParser);
                } else if (VastXmlTag.a(name, "Autorotate")) {
                    this.p = Boolean.valueOf(VastXmlTag.b(xmlPullParser));
                } else if (VastXmlTag.a(name, "R1")) {
                    this.t = VastXmlTag.b(xmlPullParser);
                } else if (VastXmlTag.a(name, "R2")) {
                    this.u = VastXmlTag.b(xmlPullParser);
                } else if (VastXmlTag.a(name, "ForceOrientation")) {
                    this.v = VastXmlTag.g(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "CtaText")) {
                    this.e.setContent(VastXmlTag.c(xmlPullParser));
                } else if (VastXmlTag.a(name, "ShowCta")) {
                    this.e.setVisible(Boolean.valueOf(VastXmlTag.b(xmlPullParser)));
                } else if (VastXmlTag.a(name, "ShowMute")) {
                    this.f.setVisible(Boolean.valueOf(VastXmlTag.b(xmlPullParser)));
                } else if (VastXmlTag.a(name, "ShowCompanion")) {
                    this.l.setVisible(VastXmlTag.b(xmlPullParser));
                } else if (VastXmlTag.a(name, "CompanionCloseTime")) {
                    int iF = VastXmlTag.f(VastXmlTag.c(xmlPullParser));
                    if (iF > -1) {
                        this.l.setCloseTimeSec(iF);
                    }
                } else if (VastXmlTag.a(name, "Muted")) {
                    this.r = VastXmlTag.b(xmlPullParser);
                } else if (VastXmlTag.a(name, "VideoClickable")) {
                    this.s = VastXmlTag.b(xmlPullParser);
                } else if (VastXmlTag.a(name, "CtaXPosition")) {
                    this.e.setHorizontalPosition(VastXmlTag.h(VastXmlTag.c(xmlPullParser)));
                } else if (VastXmlTag.a(name, "CtaYPosition")) {
                    this.e.setVerticalPosition(VastXmlTag.i(VastXmlTag.c(xmlPullParser)));
                } else if (VastXmlTag.a(name, "CloseXPosition")) {
                    this.g.setHorizontalPosition(VastXmlTag.h(VastXmlTag.c(xmlPullParser)));
                } else if (VastXmlTag.a(name, "CloseYPosition")) {
                    this.g.setVerticalPosition(VastXmlTag.i(VastXmlTag.c(xmlPullParser)));
                } else if (VastXmlTag.a(name, "MuteXPosition")) {
                    this.f.setHorizontalPosition(VastXmlTag.h(VastXmlTag.c(xmlPullParser)));
                } else if (VastXmlTag.a(name, "MuteYPosition")) {
                    this.f.setVerticalPosition(VastXmlTag.i(VastXmlTag.c(xmlPullParser)));
                } else if (VastXmlTag.a(name, "AssetsColor")) {
                    Integer numC = VastXmlTag.c(VastXmlTag.c(xmlPullParser));
                    if (numC != null) {
                        this.m = numC;
                    }
                } else if (VastXmlTag.a(name, "AssetsBackgroundColor")) {
                    Integer numC2 = VastXmlTag.c(VastXmlTag.c(xmlPullParser));
                    if (numC2 != null) {
                        this.n = numC2;
                    }
                } else if (VastXmlTag.a(name, "Companion")) {
                    CompanionTag companionTag = new CompanionTag(xmlPullParser);
                    if (companionTag.isValidTag() && companionTag.hasCreative()) {
                        this.o = companionTag;
                    }
                } else if (VastXmlTag.a(name, "CloseTime")) {
                    String strC = VastXmlTag.c(xmlPullParser);
                    if (strC != null) {
                        this.q = Float.valueOf(Float.parseFloat(strC));
                    }
                } else if (VastXmlTag.a(name, "ShowProgress")) {
                    this.f3179h.setVisible(Boolean.valueOf(VastXmlTag.b(xmlPullParser)));
                } else {
                    VastXmlTag.d(xmlPullParser);
                }
            }
        }
        xmlPullParser.require(3, null, "Extension");
    }

    @Nullable
    public Integer getAssetsBackgroundColor() {
        return this.n;
    }

    @Nullable
    public Integer getAssetsColor() {
        return this.m;
    }

    @NonNull
    public IabElementStyle getCloseStyle() {
        return this.g;
    }

    @Nullable
    public Float getCloseTimeSec() {
        return this.q;
    }

    @Nullable
    public CompanionTag getCompanionTag() {
        return this.o;
    }

    @NonNull
    public IabElementStyle getCountDownStyle() {
        return this.k;
    }

    @NonNull
    public IabElementStyle getCtaStyle() {
        return this.e;
    }

    @Nullable
    public Integer getForceOrientation() {
        return this.v;
    }

    @NonNull
    public IabElementStyle getLoadingStyle() {
        return this.j;
    }

    @NonNull
    public IabElementStyle getMuteStyle() {
        return this.f;
    }

    @NonNull
    public PostBannerTag getPostBannerTag() {
        return this.l;
    }

    @NonNull
    public IabElementStyle getProgressStyle() {
        return this.f3179h;
    }

    @NonNull
    public IabElementStyle getRepeatStyle() {
        return this.f3180i;
    }

    @NonNull
    public IabElementStyle getVideoStyle() {
        return this.d;
    }

    @Nullable
    public Boolean isAutoRotate() {
        return this.p;
    }

    public boolean isMuted() {
        return this.r;
    }

    public boolean isR1() {
        return this.t;
    }

    public boolean isR2() {
        return this.u;
    }

    public boolean isVideoClickable() {
        return this.s;
    }
}
