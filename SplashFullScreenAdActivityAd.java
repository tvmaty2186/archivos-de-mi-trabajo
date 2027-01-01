package com.cms.ad.sdk.splashfullscreen;

import android.app.Activity;
import com.cms.ad.sdk.api.AdError;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\tH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/splashfullscreen/SplashFullScreenAdActivityAd;", "", "bind", "", "activity", "Landroid/app/Activity;", "sessionId", "", "setOnVideoCompletedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function0;", "notifyShowFail", "adError", "Lcom/cms/ad/sdk/api/AdError;", "notifyClose", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SplashFullScreenAdActivityAd {
    boolean bind(@NotNull Activity activity, @NotNull String sessionId);

    void notifyClose();

    void notifyShowFail(@NotNull AdError adError);

    void setOnVideoCompletedListener(@Nullable Function0<Unit> listener);
}
