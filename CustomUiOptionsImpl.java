package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.CustomUiOptions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class CustomUiOptionsImpl implements CustomUiOptions {
    private boolean skippableSupport = false;
    private boolean aboutThisAdSupport = false;

    @Override // com.google.ads.interactivemedia.v3.api.CustomUiOptions
    public boolean getAboutThisAdSupport() {
        return this.aboutThisAdSupport;
    }

    @Override // com.google.ads.interactivemedia.v3.api.CustomUiOptions
    public boolean getSkippableSupport() {
        return this.skippableSupport;
    }

    @Override // com.google.ads.interactivemedia.v3.api.CustomUiOptions
    public void setAboutThisAdSupport(boolean z) {
        this.aboutThisAdSupport = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.CustomUiOptions
    public void setSkippableSupport(boolean z) {
        this.skippableSupport = z;
    }
}
