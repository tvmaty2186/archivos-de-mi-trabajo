package com.bytedance.sdk.openadsdk.core.dj;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.xz;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends PAGBannerAd {
    private boolean dj;
    private List<com.bytedance.sdk.openadsdk.core.dj.ycx> ea;
    private int fby;
    private final AtomicBoolean jc = new AtomicBoolean(false);
    private int jw;
    private lud lt;
    private boolean lud;
    protected AdSlot sya;
    private boolean ul;
    protected Context ycx;
    protected tn zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx();
    }

    public ul(Context context, tn tnVar, AdSlot adSlot) {
        this.fby = 0;
        this.jw = 0;
        this.ycx = context;
        this.zb = tnVar;
        this.sya = adSlot;
        this.fby = (int) adSlot.getExpressViewAcceptedWidth();
        this.jw = (int) this.sya.getExpressViewAcceptedHeight();
        ycx(this.zb);
        zb(tnVar);
    }

    private void ycx(int i2, tn tnVar) {
        if (i2 != 0) {
            if (!TextUtils.isEmpty(tnVar.nzi())) {
                tnVar.syc(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            }
            Map<String, Object> mapAb = tnVar.ab();
            if (mapAb == null || !mapAb.containsKey("price")) {
                return;
            }
            mapAb.put("price", MBridgeConstans.ENDCARD_URL_TYPE_PL);
        }
    }

    private void zb(tn tnVar) {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj;
        if (tnVar == null || (ycxVarDj = tnVar.dj()) == null) {
            return;
        }
        this.ea = new ArrayList();
        int size = ycxVarDj.lud().size();
        if (!this.ul) {
            this.ea.add(new com.bytedance.sdk.openadsdk.core.dj.ycx(this.ycx, tnVar, this.sya, this, false));
            return;
        }
        this.lt = new lud(ycxVarDj.fby(), this.ycx, this.fby, this.jw);
        for (int i2 = 0; i2 < size; i2++) {
            this.sya.setExpressViewAccepted(((this.fby - dc.sya(this.ycx, ycxVarDj.fby().lud())) - dc.sya(this.ycx, ycxVarDj.fby().lt())) - (dc.sya(this.ycx, ycxVarDj.fby().ul()) * 2), this.jw);
            tn tnVar2 = ycxVarDj.lud().get(i2);
            if (i2 != 0) {
                ycx(i2, tnVar2);
            }
            com.bytedance.sdk.openadsdk.core.dj.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.dj.ycx(this.ycx, tnVar2, this.sya, this, true);
            ycxVar.ycx(i2);
            this.ea.add(ycxVar);
        }
        this.lt.ycx(this.ea);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        try {
            List<com.bytedance.sdk.openadsdk.core.dj.ycx> list = this.ea;
            if (list == null || list.isEmpty()) {
                return;
            }
            if (this.ul) {
                this.lt.ycx();
            } else {
                this.ea.get(0).ul();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "a88KtwKyZ8KSa9N0gQGs", "X+s+gRGzcA==", 261);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public PAGBannerSize getBannerSize() {
        return this.sya != null ? new PAGBannerSize(this.fby, this.jw) : new PAGBannerSize(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        try {
            List<com.bytedance.sdk.openadsdk.core.dj.ycx> list = this.ea;
            if (list != null && !list.isEmpty()) {
                return this.ul ? this.lt.zb() : this.ea.get(0).ycx();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "a88KtwKyZ8KSa9N0gQGs", "XOs5twKyZ8KSfN5Ymw==", 236);
        }
        return new View(this.ycx);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        tn tnVar = this.zb;
        if (tnVar == null || tnVar.ab() == null) {
            return null;
        }
        try {
            return this.zb.ab().get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "a88KtwKyZ8KSa9N0gQGs", "XOs5sBuoe8apRNFS", 150);
            htf.sya("PAGBannerAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        tn tnVar = this.zb;
        if (tnVar != null) {
            return tnVar.ab();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.lud) {
            return;
        }
        xz.ycx(this.zb, d, str, str2);
        this.lud = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(final PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        List<com.bytedance.sdk.openadsdk.core.dj.ycx> list = this.ea;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < this.ea.size(); i2++) {
            this.ea.get(i2).ycx(new PAGBannerAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.core.dj.ul.1
                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
                public void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                    if (pAGBannerAdInteractionCallback2 != null) {
                        pAGBannerAdInteractionCallback2.onAdShowFailed(pAGErrorModel);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2;
                    if (!ul.this.jc.compareAndSet(false, true) || (pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback) == null) {
                        return;
                    }
                    pAGBannerAdInteractionCallback2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(final PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        List<com.bytedance.sdk.openadsdk.core.dj.ycx> list = this.ea;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < this.ea.size(); i2++) {
            this.ea.get(i2).ycx(new PAGBannerAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.ul.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdClicked() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdClicked();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdDismissed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener;
                    if (pAGBannerAdInteractionListener2 != null) {
                        pAGBannerAdInteractionListener2.onAdDismissed();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
                public void onAdShowed() {
                    PAGBannerAdInteractionListener pAGBannerAdInteractionListener2;
                    if (!ul.this.jc.compareAndSet(false, true) || (pAGBannerAdInteractionListener2 = pAGBannerAdInteractionListener) == null) {
                        return;
                    }
                    pAGBannerAdInteractionListener2.onAdShowed();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.dj) {
            return;
        }
        xz.ycx(this.zb, d);
        this.dj = true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    private void ycx(tn tnVar) {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj;
        boolean z;
        if (tnVar == null || (ycxVarDj = tnVar.dj()) == null) {
            return;
        }
        if (ycxVarDj.jw()) {
            z = ycxVarDj.lud().size() > 1;
        }
        this.ul = z;
    }

    public boolean ycx() {
        return this.ul;
    }
}
