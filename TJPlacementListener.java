package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface TJPlacementListener {
    void onContentDismiss(TJPlacement tJPlacement);

    void onContentReady(TJPlacement tJPlacement);

    void onContentShow(TJPlacement tJPlacement);

    void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str);

    void onRequestFailure(TJPlacement tJPlacement, TJError tJError);

    void onRequestSuccess(TJPlacement tJPlacement);

    void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i2);

    @Deprecated
    default void onClick(TJPlacement tJPlacement) {
    }
}
