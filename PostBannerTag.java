package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.uza;
import io.bidmachine.iab.utils.IabElementStyle;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class PostBannerTag extends VastXmlTag {
    private String g;
    private final IabElementStyle c = new IabElementStyle();
    private final IabElementStyle d = new IabElementStyle();
    private final IabElementStyle e = new IabElementStyle();
    private final IabElementStyle f = new IabElementStyle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f3185h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3186i = 0.0f;
    private boolean j = true;
    private boolean k = false;
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    public void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Postbanner");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                try {
                    String name = xmlPullParser.getName();
                    if (VastXmlTag.a(name, "CloseTime")) {
                        String strC = VastXmlTag.c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC)) {
                            this.f3185h = Float.parseFloat(strC);
                        }
                    } else if (VastXmlTag.a(name, "Duration")) {
                        String strC2 = VastXmlTag.c(xmlPullParser);
                        if (!TextUtils.isEmpty(strC2)) {
                            this.f3186i = Float.parseFloat(strC2);
                        }
                    } else if (VastXmlTag.a(name, "ClosableView")) {
                        VastXmlTag.a(xmlPullParser, this.c);
                    } else if (VastXmlTag.a(name, "Countdown")) {
                        VastXmlTag.a(xmlPullParser, this.d);
                    } else if (VastXmlTag.a(name, "LoadingView")) {
                        VastXmlTag.a(xmlPullParser, this.e);
                    } else if (VastXmlTag.a(name, "Progress")) {
                        VastXmlTag.a(xmlPullParser, this.f);
                    } else if (VastXmlTag.a(name, "UseNativeClose")) {
                        this.l = VastXmlTag.b(xmlPullParser);
                    } else if (VastXmlTag.a(name, "IgnoresSafeAreaLayoutGuide")) {
                        this.k = VastXmlTag.b(xmlPullParser);
                    } else if (VastXmlTag.a(name, "ProductLink")) {
                        this.g = VastXmlTag.c(xmlPullParser);
                    } else if (VastXmlTag.a(name, "R1")) {
                        this.m = VastXmlTag.b(xmlPullParser);
                    } else if (VastXmlTag.a(name, "R2")) {
                        this.n = VastXmlTag.b(xmlPullParser);
                    } else {
                        VastXmlTag.d(xmlPullParser);
                    }
                } catch (Throwable th) {
                    uza.c("VastXmlTag", th);
                }
            }
        }
        xmlPullParser.require(3, null, "Postbanner");
    }

    @NonNull
    public IabElementStyle getCloseStyle() {
        return this.c;
    }

    public float getCloseTimeSec() {
        return this.f3185h;
    }

    @NonNull
    public IabElementStyle getCountDownStyle() {
        return this.d;
    }

    public float getDurationSec() {
        return this.f3186i;
    }

    @NonNull
    public IabElementStyle getLoadingStyle() {
        return this.e;
    }

    @Nullable
    public String getProductLink() {
        return this.g;
    }

    @NonNull
    public IabElementStyle getProgressStyle() {
        return this.f;
    }

    public boolean isForceUseNativeClose() {
        return this.l;
    }

    public boolean isIgnoreSafeArea() {
        return this.k;
    }

    public boolean isR1() {
        return this.m;
    }

    public boolean isR2() {
        return this.n;
    }

    public boolean isVisible() {
        return this.j;
    }

    public void setCloseTimeSec(int i2) {
        this.f3185h = i2;
    }

    public void setVisible(boolean z) {
        this.j = z;
    }
}
