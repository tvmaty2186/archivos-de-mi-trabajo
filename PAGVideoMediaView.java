package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.sya.ycx;
import com.bytedance.sdk.openadsdk.core.syc.zb.lt;
import com.bytedance.sdk.openadsdk.utils.dj;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PAGVideoMediaView extends PAGMediaView implements ycx.InterfaceC0116ycx {
    private tn dj;
    private final com.bytedance.sdk.openadsdk.ycx.zb.ycx sya;
    private lt zb;

    public PAGVideoMediaView(Context context, @Nullable View view, @Nullable com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar) {
        super(context);
        ycx(view);
        this.sya = ycxVar;
    }

    private void ycx(View view) {
        if (view instanceof lt) {
            lt ltVar = (lt) view;
            this.zb = ltVar;
            addView(ltVar, -1, -1);
        }
    }

    private boolean zb() {
        lt ltVar = this.zb;
        if (ltVar != null) {
            return ltVar.xkz();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        lt ltVar = this.zb;
        if (ltVar != null) {
            ltVar.wie();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx
    public long getVideoProgress() {
        lt ltVar = this.zb;
        if (ltVar == null || ltVar.getNativeVideoController() == null) {
            return 0L;
        }
        return this.zb.getNativeVideoController().lt();
    }

    public void handleInterruptVideo() {
        if (zb()) {
            return;
        }
        ycx();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        dj.ycx(this, this.dj);
    }

    public void setMaterialMeta(tn tnVar) {
        this.dj = tnVar;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof ycx) {
            ((ycx) onClickListener).ycx((ycx.InterfaceC0116ycx) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.ycx.zb.ycx ycxVar = this.sya;
        if (ycxVar == null) {
            return;
        }
        ycxVar.ycx(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

    private void ycx() {
        lt ltVar = this.zb;
        if (ltVar != null) {
            ltVar.dy();
        }
    }
}
