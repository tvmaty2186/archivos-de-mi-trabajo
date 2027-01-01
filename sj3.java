package defpackage;

import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdOptionsViewPosition;
import com.facebook.ads.NativeBannerAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class sj3 extends NativeAdMapper {
    public final MediationAdLoadCallback a;
    public NativeAdBase b;
    public MediationNativeAdCallback c;
    public MediaView d;
    public NativeAdOptions e;
    public final oya f;

    public sj3(MediationAdLoadCallback mediationAdLoadCallback, oya oyaVar) {
        this.a = mediationAdLoadCallback;
        this.f = oyaVar;
    }

    @Override // com.google.android.gms.ads.mediation.NativeAdMapper
    public final void trackViews(View view, Map map, Map map2) {
        setOverrideClickHandling(true);
        ArrayList arrayList = new ArrayList(map.values());
        View view2 = (View) map.get("3003");
        NativeAdBase nativeAdBase = this.b;
        if (!(nativeAdBase instanceof NativeBannerAd)) {
            if (nativeAdBase instanceof NativeAd) {
                NativeAd nativeAd = (NativeAd) nativeAdBase;
                NativeAdOptions nativeAdOptions = this.e;
                if (nativeAdOptions != null) {
                    int adChoicesPlacement = nativeAdOptions.getAdChoicesPlacement();
                    if (adChoicesPlacement == 0) {
                        nativeAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.TOP_LEFT);
                    } else if (adChoicesPlacement == 1) {
                        nativeAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.TOP_RIGHT);
                    } else if (adChoicesPlacement == 2) {
                        nativeAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.BOTTOM_RIGHT);
                    } else if (adChoicesPlacement == 3) {
                        nativeAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.BOTTOM_LEFT);
                    }
                }
                boolean z = view2 instanceof ImageView;
                MediaView mediaView = this.d;
                if (z) {
                    nativeAd.registerViewForInteraction(view, mediaView, (ImageView) view2, arrayList);
                    return;
                } else {
                    nativeAd.registerViewForInteraction(view, mediaView, arrayList);
                    return;
                }
            }
            return;
        }
        if (view2 == null) {
            return;
        }
        if (!(view2 instanceof ImageView)) {
            Class<?> cls = view2.getClass();
            StringBuilder sb = new StringBuilder("Native ad icon asset is rendered with an incompatible class type. Meta Audience Network impression recording might be impacted for this ad. Expected: ImageView, actual: ");
            sb.append(cls);
            sb.append(".");
            return;
        }
        NativeBannerAd nativeBannerAd = (NativeBannerAd) nativeAdBase;
        NativeAdOptions nativeAdOptions2 = this.e;
        if (nativeAdOptions2 != null) {
            int adChoicesPlacement2 = nativeAdOptions2.getAdChoicesPlacement();
            if (adChoicesPlacement2 == 0) {
                nativeBannerAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.TOP_LEFT);
            } else if (adChoicesPlacement2 == 1) {
                nativeBannerAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.TOP_RIGHT);
            } else if (adChoicesPlacement2 == 2) {
                nativeBannerAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.BOTTOM_RIGHT);
            } else if (adChoicesPlacement2 == 3) {
                nativeBannerAd.setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition.BOTTOM_LEFT);
            }
        }
        nativeBannerAd.registerViewForInteraction(view, (ImageView) view2, arrayList);
    }

    @Override // com.google.android.gms.ads.mediation.NativeAdMapper
    public final void untrackView(View view) {
        NativeAdBase nativeAdBase = this.b;
        if (nativeAdBase != null) {
            nativeAdBase.unregisterView();
            this.b.destroy();
            this.b = null;
        }
        MediaView mediaView = this.d;
        if (mediaView != null) {
            mediaView.destroy();
            this.d = null;
        }
        super.untrackView(view);
    }
}
