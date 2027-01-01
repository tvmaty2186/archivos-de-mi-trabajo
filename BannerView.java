package io.bidmachine.banner;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.gc0;
import defpackage.mc0;
import defpackage.myb;
import defpackage.nc0;
import defpackage.qra;
import io.bidmachine.AdView;
import io.bidmachine.AdsType;
import io.bidmachine.BannerAdSize;
import io.bidmachine.ViewAd;
import io.bidmachine.ViewAdObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class BannerView extends AdView<BannerView, myb, nc0, ViewAdObject<nc0, qra, mc0>, Object> {
    public BannerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // io.bidmachine.AdView
    public final ViewAd createAd(Context context) {
        return new myb(context, AdsType.Banner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public BannerAdSize getAdSize() {
        ViewAdObject viewAdObject;
        myb ad = getAd();
        if (ad == null || (viewAdObject = (ViewAdObject) ad.getLoadedAdObject()) == null) {
            return null;
        }
        int width = viewAdObject.getWidth();
        int height = viewAdObject.getHeight();
        return ((gc0) ((nc0) viewAdObject.getAdRequest()).getAdRequestParameters()).a.getIsAdaptive() ? BannerAdSize.adaptive(width, height) : BannerAdSize.firstFixedOrNull(width, height);
    }

    public BannerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
