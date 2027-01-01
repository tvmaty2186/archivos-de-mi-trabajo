package com.bytedance.sdk.openadsdk.ycx.zb;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.activity.single.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.wie;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.bytedance.sdk.openadsdk.utils.xz;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby extends PAGNativeAd {
    protected ycx dj;
    private boolean fby;
    private boolean jw;
    protected int lt;
    protected int lud;
    protected final Context sya;
    protected String ul;
    protected wie ycx;
    protected final tn zb;

    public fby(@NonNull Context context, @NonNull tn tnVar, int i2, boolean z) {
        this.zb = tnVar;
        this.sya = context;
        this.lud = i2;
        this.lt = tnVar.ksy();
        String strSya = oby.sya(i2);
        this.ul = strSya;
        if (z) {
            this.dj = new ycx(context, tnVar, strSya);
            this.ycx = new wie(context, this, tnVar, ycx(i2), this.dj);
        }
    }

    public ycx fby() {
        return this.dj;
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
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40BqQFW/iHbBblsww==", "b9oDlBe1f8KhTv5QnB0=", "XOs5sBuoe8apRNFS", 105);
            htf.sya("TTNativeAdImpl", th.getMessage());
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

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new dj(fby());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        if (this.jw) {
            return;
        }
        xz.ycx(this.zb, d, str, str2);
        this.jw = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null || list == null || list.size() <= 0) {
            return;
        }
        ycx(viewGroup, null, list, list2, view, new ul(pAGNativeAdInteractionListener));
    }

    public boolean ul() {
        tn tnVar = this.zb;
        return (tnVar == null || tnVar.liq() == 5 || pmi.dj().sya(this.lt) != 1) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        if (this.fby) {
            return;
        }
        xz.ycx(this.zb, d);
        this.fby = true;
    }

    public void ycx(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final lt ltVar) {
        if (viewGroup == null || list2 == null || list2.size() <= 0) {
            return;
        }
        if (ul()) {
            list3 = ycx(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && ltVar != null && ltVar.zb()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.fby.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final String strYcx = tru.ycx();
                    TTDelegateActivity.ycx(fby.this.zb, strYcx, new com.bytedance.sdk.openadsdk.core.dj.ul.ycx() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.fby.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.dj.ul.ycx
                        public void ycx() {
                            ltVar.ycx();
                            jc.zb().lt(strYcx);
                            PAGMediaView pAGMediaViewYcx = fby.this.fby().ycx();
                            if (pAGMediaViewYcx != null) {
                                pAGMediaViewYcx.close();
                            }
                        }
                    });
                }
            });
        }
        this.ycx.ycx(viewGroup, list, list2, list4, ltVar);
        tn tnVar = this.zb;
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(viewGroup, this.zb, (tnVar == null || tnVar.aq() != 2) ? null : new com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.zb.tx()));
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    private String ycx(int i2) {
        if (i2 == 1) {
            return "banner_ad";
        }
        if (i2 != 2) {
            return "embeded_ad";
        }
        return "interaction";
    }

    public void ycx(String str) {
        this.ul = str;
    }

    private List<View> ycx(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                linkedList.add(list.get(i2));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                linkedList.add(list2.get(i3));
            }
        }
        return linkedList;
    }
}
