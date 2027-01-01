package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C06933u extends C7O {
    public C06933u(C1027Hi c1027Hi) {
        super(c1027Hi);
        setCarouselLayoutManager(c1027Hi);
    }

    public AbstractC0891Cb getFullscreenCarouselRecyclerViewAdapter() {
        getAdapter();
        if (0 != 0) {
            getAdapter();
            return null;
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C7O
    public J7 getLayoutManager() {
        return (J7) super.getLayoutManager();
    }

    public AbstractC2034j1 getOnScrollListener() {
        return new C0985Fs(this);
    }

    private void setCarouselLayoutManager(C1027Hi c1027Hi) {
        J7 j7 = new J7(c1027Hi, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            j7.A2q(true);
        }
        super.setLayoutManager(j7);
    }

    @Override // com.facebook.ads.redexgen.X.C7O
    public void setLayoutManager(AbstractC2029iw abstractC2029iw) {
    }
}
