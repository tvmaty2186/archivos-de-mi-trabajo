package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.c;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import java.util.Arrays;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dv6 implements jc7 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Ref$IntRef b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zu6 d;
    public final /* synthetic */ c e;
    public final /* synthetic */ EpisodeEntity f;
    public final /* synthetic */ tv7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2645h;

    public dv6(Ref$IntRef ref$IntRef, int i2, zu6 zu6Var, c cVar, EpisodeEntity episodeEntity, tv7 tv7Var, ResponseInfo responseInfo, NativeAd nativeAd) {
        this.b = ref$IntRef;
        this.c = i2;
        this.d = zu6Var;
        this.e = cVar;
        this.f = episodeEntity;
        this.g = tv7Var;
        this.f2645h = responseInfo;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        TextView textView;
        ImageView imageView;
        TextView textView2;
        ImageView imageView2;
        TextView textView3;
        ImageView imageView3;
        TextView textView4;
        ImageView imageView4;
        int i2 = this.a;
        tv7 tv7Var = this.g;
        int i3 = this.c;
        Ref$IntRef ref$IntRef = this.b;
        zu6 zu6Var = this.d;
        EpisodeEntity episodeEntity = this.f;
        Object obj2 = this.f2645h;
        switch (i2) {
            case 0:
                ((Number) obj).intValue();
                ResponseInfo responseInfo = (ResponseInfo) obj2;
                if (ref$IntRef.element <= i3) {
                    kbb kbbVar = zu6Var.b;
                    if (kbbVar != null && (imageView2 = kbbVar.x) != null) {
                        imageView2.setImageResource(R.drawable.icon_native_ad_lock);
                    }
                    kbb kbbVar2 = zu6Var.b;
                    if (kbbVar2 != null && (textView2 = kbbVar2.B) != null) {
                        String strO = ji1.o(R.string.basic_vip_skip_in);
                        strO.getClass();
                        textView2.setText(String.format(strO, Arrays.copyOf(new Object[]{Integer.valueOf(ref$IntRef.element)}, 1)));
                    }
                }
                int i4 = ref$IntRef.element;
                c cVar = this.e;
                if (i4 < 0) {
                    kbb kbbVar3 = zu6Var.b;
                    if (kbbVar3 != null && (imageView = kbbVar3.x) != null) {
                        imageView.setImageResource(R.drawable.icon_native_ad_move_arrow);
                    }
                    kbb kbbVar4 = zu6Var.b;
                    if (kbbVar4 != null && (textView = kbbVar4.B) != null) {
                        textView.setText(ji1.o(R.string.basic_vip_slide_to_skip));
                    }
                    cVar.b(episodeEntity.getNativeAdId());
                    tv7Var.invoke();
                    cVar.f2166i = null;
                    c.i(cVar, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, episodeEntity.getNativeAdId(), cVar.a.K(), responseInfo != null ? responseInfo.getResponseId() : null, null, null, null, null, null, responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, 496);
                }
                if (os6.a.h()) {
                    tv7 tv7Var2 = cVar.f2165h;
                    if (tv7Var2 == null || !((Boolean) tv7Var2.invoke()).booleanValue()) {
                        ref$IntRef.element--;
                    }
                }
                break;
            default:
                ((Number) obj).intValue();
                com.cms.ad.sdk.api.ResponseInfo responseInfo2 = (com.cms.ad.sdk.api.ResponseInfo) obj2;
                if (ref$IntRef.element <= i3) {
                    kbb kbbVar5 = zu6Var.b;
                    if (kbbVar5 != null && (imageView4 = kbbVar5.x) != null) {
                        imageView4.setImageResource(R.drawable.icon_native_ad_lock);
                    }
                    kbb kbbVar6 = zu6Var.b;
                    if (kbbVar6 != null && (textView4 = kbbVar6.B) != null) {
                        String strO2 = ji1.o(R.string.basic_vip_skip_in);
                        strO2.getClass();
                        textView4.setText(String.format(strO2, Arrays.copyOf(new Object[]{Integer.valueOf(ref$IntRef.element)}, 1)));
                    }
                }
                int i5 = ref$IntRef.element;
                c cVar2 = this.e;
                if (i5 < 0) {
                    kbb kbbVar7 = zu6Var.b;
                    if (kbbVar7 != null && (imageView3 = kbbVar7.x) != null) {
                        imageView3.setImageResource(R.drawable.icon_native_ad_move_arrow);
                    }
                    kbb kbbVar8 = zu6Var.b;
                    if (kbbVar8 != null && (textView3 = kbbVar8.B) != null) {
                        textView3.setText(ji1.o(R.string.basic_vip_slide_to_skip));
                    }
                    cVar2.b(episodeEntity.getNativeAdId());
                    tv7Var.invoke();
                    cVar2.f2166i = null;
                    c.i(cVar2, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, episodeEntity.getNativeAdId(), cVar2.a.K(), responseInfo2 != null ? responseInfo2.getResponseId() : null, null, null, null, null, null, responseInfo2 != null ? responseInfo2.getAdapterClassName() : null, 496);
                }
                if (os6.a.h()) {
                    tv7 tv7Var3 = cVar2.f2165h;
                    if (tv7Var3 == null || !((Boolean) tv7Var3.invoke()).booleanValue()) {
                        ref$IntRef.element--;
                    }
                }
                break;
        }
    }

    public dv6(Ref$IntRef ref$IntRef, int i2, zu6 zu6Var, c cVar, EpisodeEntity episodeEntity, tv7 tv7Var, com.cms.ad.sdk.api.ResponseInfo responseInfo) {
        this.b = ref$IntRef;
        this.c = i2;
        this.d = zu6Var;
        this.e = cVar;
        this.f = episodeEntity;
        this.g = tv7Var;
        this.f2645h = responseInfo;
    }
}
