package io.bidmachine.iab.vast.tags;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tapjoy.TJAdUnitConstants;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class MediaFileTag extends VastXmlTag {
    private static final String[] c = {"delivery", "type", TJAdUnitConstants.String.WIDTH, TJAdUnitConstants.String.HEIGHT, "codec", "id", "bitrate", "minBitrate", "maxBitrate", "scalable", "maintainAspectRatio", "apiFramework"};

    public MediaFileTag(XmlPullParser xmlPullParser) {
        super(xmlPullParser);
    }

    @Nullable
    public String getApiFramework() {
        return a("apiFramework");
    }

    public int getHeight() {
        return b(TJAdUnitConstants.String.HEIGHT);
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    @NonNull
    public String[] getSupportedAttributes() {
        return c;
    }

    @Nullable
    public String getType() {
        return a("type");
    }

    public int getWidth() {
        return b(TJAdUnitConstants.String.WIDTH);
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    public boolean isTextSupported() {
        return true;
    }

    @Override // io.bidmachine.iab.vast.tags.VastXmlTag
    public boolean isValidTag() {
        return (TextUtils.isEmpty(a("type")) || TextUtils.isEmpty(a(TJAdUnitConstants.String.WIDTH)) || TextUtils.isEmpty(a(TJAdUnitConstants.String.HEIGHT)) || TextUtils.isEmpty(getText())) ? false : true;
    }
}
