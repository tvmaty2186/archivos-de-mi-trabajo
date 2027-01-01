package com.tiktok.open.sdk.core.appcheck;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/tiktok/open/sdk/core/appcheck/ITikTokAppCheck;", "", "appPackageName", "", "getAppPackageName", "()Ljava/lang/String;", InAppPurchaseMetaData.KEY_SIGNATURE, "getSignature", "isAppInstalled", "", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ITikTokAppCheck {
    @NotNull
    String getAppPackageName();

    @NotNull
    String getSignature();

    boolean isAppInstalled();
}
