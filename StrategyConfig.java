package com.cms.ad.sdk.strategy;

import android.net.Uri;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/cms/ad/sdk/strategy/StrategyConfig;", "", "<init>", "()V", "privacyPolicyUri", "Landroid/net/Uri;", "getPrivacyPolicyUri", "()Landroid/net/Uri;", "setPrivacyPolicyUri", "(Landroid/net/Uri;)V", "termsOfServiceUri", "getTermsOfServiceUri", "setTermsOfServiceUri", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StrategyConfig {

    @Nullable
    private Uri privacyPolicyUri;

    @Nullable
    private Uri termsOfServiceUri;

    @Nullable
    public final Uri getPrivacyPolicyUri() {
        return this.privacyPolicyUri;
    }

    @Nullable
    public final Uri getTermsOfServiceUri() {
        return this.termsOfServiceUri;
    }

    public final void setPrivacyPolicyUri(@Nullable Uri uri) {
        this.privacyPolicyUri = uri;
    }

    public final void setTermsOfServiceUri(@Nullable Uri uri) {
        this.termsOfServiceUri = uri;
    }
}
