package com.moloco.sdk.internal.unity_bridge.internal;

import com.moloco.sdk.internal.unity_bridge.MolocoUnityLoadCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MolocoUnityLoadCallback b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(MolocoUnityLoadCallback molocoUnityLoadCallback, String str, int i2) {
        this.a = i2;
        this.b = molocoUnityLoadCallback;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        MolocoUnityLoadCallback molocoUnityLoadCallback = this.b;
        switch (i2) {
            case 0:
                molocoUnityLoadCallback.onAdLoadSuccess(str);
                break;
            default:
                molocoUnityLoadCallback.onAdLoadSuccess(str);
                break;
        }
    }
}
