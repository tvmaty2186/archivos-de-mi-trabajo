package com.tapjoy.internal;

import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJPlacementListenerNative implements TJPlacementListener {
    public final long a;

    public TJPlacementListenerNative(long j) {
        if (j != 0) {
            this.a = j;
        } else {
            gx8.c();
            throw null;
        }
    }

    @a0
    public static Object create(long j) {
        return new TJPlacementListenerNative(j);
    }

    @a0
    @Deprecated
    private static native void onClickNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentDismissNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentReadyNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentShowNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onPurchaseRequestNative(long j, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4);

    @a0
    private static native void onRequestFailureNative(long j, TJPlacement tJPlacement, String str, int i2, String str2);

    @a0
    private static native void onRequestSuccessNative(long j, TJPlacement tJPlacement, String str);

    @a0
    private static native void onRewardRequestNative(long j, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4, int i2);

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentDismiss(TJPlacement tJPlacement) {
        onContentDismissNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentReady(TJPlacement tJPlacement) {
        onContentReadyNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentShow(TJPlacement tJPlacement) {
        onContentShowNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
        onPurchaseRequestNative(this.a, tJPlacement, tJPlacement.getName(), tJActionRequest, tJActionRequest.getRequestId(), tJActionRequest.getToken(), str);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        onRequestFailureNative(this.a, tJPlacement, tJPlacement.getName(), tJError.code, tJError.message);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestSuccess(TJPlacement tJPlacement) {
        onRequestSuccessNative(this.a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i2) {
        onRewardRequestNative(this.a, tJPlacement, tJPlacement.getName(), tJActionRequest, tJActionRequest.getRequestId(), tJActionRequest.getToken(), str, i2);
    }
}
