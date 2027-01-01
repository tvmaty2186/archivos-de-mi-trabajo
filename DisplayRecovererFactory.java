package com.unity3d.ads.adplayer;

import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.data.model.AdObject;
import defpackage.ws1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/unity3d/ads/adplayer/DisplayRecovererFactory;", "", "", "opportunityId", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/ads/adplayer/AndroidShowOptions;", "showOptions", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lcom/unity3d/ads/adplayer/DisplayRecoverer;", "create", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/adplayer/AndroidShowOptions;Lws1;)Lcom/unity3d/ads/adplayer/DisplayRecoverer;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DisplayRecovererFactory {
    @Nullable
    DisplayRecoverer create(@NotNull String opportunityId, @Nullable AdObject adObject, @NotNull AndroidShowOptions showOptions, @NotNull ws1 scope);
}
