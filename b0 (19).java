package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t {
    public final /* synthetic */ n a;

    public b0(n nVar) {
        this.a = nVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar) {
        cVar.getClass();
        n nVar = this.a;
        nVar.b(com.moloco.sdk.internal.f0.b(nVar.d, MolocoAdError.ErrorType.AD_SHOW_ERROR, cVar, kotlin.collections.b.d()));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void c() {
        n nVar = this.a;
        com.facebook.d dVar = nVar.v;
        if (dVar != null) {
            dVar.onAdClicked(MolocoAdKt.createAdInfo$default(nVar.d, null, null, 6, null));
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t
    public final void a(boolean z) {
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i
    public final void b() {
    }
}
