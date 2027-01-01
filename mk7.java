package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mk7 extends UnifiedNativeAdMapper {
    public final MediationAdLoadCallback a;
    public final gk7 b;
    public final pk7 c;
    public final ek7 d;
    public MediationNativeAdCallback e;
    public PAGNativeAd f;

    public mk7(MediationAdLoadCallback mediationAdLoadCallback, gk7 gk7Var, pk7 pk7Var, ek7 ek7Var) {
        this.a = mediationAdLoadCallback;
        this.b = gk7Var;
        this.c = pk7Var;
        this.d = ek7Var;
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public final void trackViews(View view, Map map, Map map2) {
        HashMap map3 = new HashMap(map);
        map3.remove("3011");
        map3.remove("3012");
        View view2 = (View) map3.get("3002");
        ArrayList arrayList = new ArrayList();
        if (view2 != null) {
            arrayList.add(view2);
        }
        this.f.registerViewForInteraction((ViewGroup) view, new ArrayList(map3.values()), arrayList, (View) null, new cf(this, 10));
        getAdChoicesContent().setOnClickListener(new g5(this, 7));
    }
}
