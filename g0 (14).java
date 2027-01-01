package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g0 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l b;

    public /* synthetic */ g0(l lVar, int i2) {
        this.a = i2;
        this.b = lVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u uVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u) obj;
                C videoPlayer$moloco_sdk_release = lVar.getVideoPlayer$moloco_sdk_release();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar = lVar.j;
                kotlinx.coroutines.flow.f0 f0Var = lVar.f1843h;
                long jLongValue = ((Number) uVar.a).longValue();
                videoPlayer$moloco_sdk_release.f1830h = jLongValue;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.l lVar2 = videoPlayer$moloco_sdk_release.k;
                if (lVar2 != null) {
                    lVar2.seekTo(jLongValue);
                }
                lVar.getVideoPlayer$moloco_sdk_release().setPlay(((Boolean) f0Var.getValue()).booleanValue());
                if (bVar != null) {
                    long jLongValue2 = ((Number) uVar.a).longValue();
                    bVar.p = jLongValue2;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k kVar = bVar.l;
                    if (kVar != null) {
                        kVar.seekTo(jLongValue2);
                    }
                }
                if (((Boolean) f0Var.getValue()).booleanValue()) {
                    if (bVar != null) {
                        bVar.o = true;
                        bVar.a();
                    }
                } else if (bVar != null) {
                    bVar.o = false;
                    bVar.a();
                }
                break;
            default:
                lVar.getVideoPlayer$moloco_sdk_release().setMute(((Boolean) obj).booleanValue());
                break;
        }
        return Unit.a;
    }
}
