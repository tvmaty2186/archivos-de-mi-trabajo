package com.facebook.ads;

import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.internal.l0;
import com.facebook.internal.m0;
import defpackage.st1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                MediaView mediaView = (MediaView) obj;
                mediaView.removeAllViews();
                ((AdNativeComponentView) mediaView).mAdComponentViewApi = null;
                mediaView.mMediaViewApi = DynamicLoaderFactory.makeLoader(mediaView.mConstructorParams.getContext()).createMediaViewApi();
                mediaView.attachAdComponentViewApi(mediaView.mMediaViewApi);
                mediaView.mMediaViewApi.initialize(mediaView.mConstructorParams, mediaView);
                break;
            default:
                if (!st1.a.contains(this)) {
                    try {
                        m0 m0Var = m0.a;
                        m0.a((l0) obj);
                    } catch (Throwable th) {
                        st1.a(this, th);
                    }
                    break;
                }
                break;
        }
    }
}
