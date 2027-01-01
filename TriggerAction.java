package com.cms.ad.sdk.api.ad;

import com.cms.ad.sdk.request.AdUnitState;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/api/ad/TriggerAction;", "", HandleInvocationsFromAdViewer.KEY_ACTION, "", "", TJAdUnitConstants.String.BEACON_PARAMS, "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TriggerAction {
    void action(@NotNull String action, @Nullable Object params, @NotNull AdUnitState adUnitState);
}
