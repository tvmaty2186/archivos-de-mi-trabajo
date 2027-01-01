package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p {
    public final s a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p b;

    public t(s sVar, com.moloco.sdk.internal.publisher.nativead.e eVar) {
        this.a = sVar;
        this.b = eVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p pVar = this.b;
        if (pVar != null) {
            pVar.destroy();
        }
    }
}
