package defpackage;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapters.MolocoMediationAdapter;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.crazymaple.reelshort.common.bean.BookVolumeEntity;
import com.crazymaple.reelshort.common.catalogmanager.a;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.n0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class le1 implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ le1(Object obj, Object obj2, x44 x44Var, Object obj3, int i2, int i3) {
        this.a = i3;
        this.b = obj;
        this.c = obj2;
        this.d = x44Var;
        this.e = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0275  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List<SkuDetail> iap_list;
        List<SkuDetail> iap_list2;
        List<SkuDetail> iap_list3;
        String chapter_id;
        String book_id;
        PlayletEntity playletEntity;
        int i2 = this.a;
        int i3 = 1;
        int size = 0;
        boolean z = 0;
        size = 0;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                FragmentActivity fragmentActivity = (FragmentActivity) obj6;
                Fragment fragment = (Fragment) obj5;
                ComebackInfo comebackInfo = (ComebackInfo) obj4;
                ConstraintLayout constraintLayout = (ConstraintLayout) obj3;
                SkuDetail skuDetail = (SkuDetail) obj;
                String str = (String) obj2;
                c cVar = c.a;
                if ((skuDetail != null ? skuDetail.getVip_type() : 0) > 0) {
                    cVar.g();
                    String value = PopPosition.VIP_DISCOUNT.getValue();
                    VipSkuDetail vipSkuDetail = skuDetail instanceof VipSkuDetail ? (VipSkuDetail) skuDetail : null;
                    t57.l(fragmentActivity, "main_scene", "discover", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, value, (56 & 128) != 0 ? "" : str, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, fragment.getChildFragmentManager(), (56 & 1024) != 0 ? null : new v71(i3));
                } else {
                    mr6 mr6Var = c.f2142h;
                    ComebackInfo comebackInfo2 = (ComebackInfo) mr6Var.getValue();
                    if (comebackInfo2 != null && (iap_list3 = comebackInfo2.getIap_list()) != null) {
                        hd1.w(new me1(skuDetail, size), iap_list3);
                    }
                    mr6Var.setValue(comebackInfo2);
                    HashMap map = nk2.a;
                    TabType tabType = TabType.HOME;
                    nk2.a(tabType).o();
                    nk2.a(tabType).s();
                    if (((comebackInfo2 == null || (iap_list2 = comebackInfo2.getIap_list()) == null) ? 0 : iap_list2.size()) > 0) {
                        c.j(fragment, comebackInfo, constraintLayout);
                    } else {
                        if (comebackInfo2 != null && (iap_list = comebackInfo2.getIap_list()) != null) {
                            size = iap_list.size();
                        }
                        if (size > 0) {
                            c.j(fragment, comebackInfo, constraintLayout);
                        }
                    }
                }
                return Unit.a;
            case 1:
                u44 u44Var = (u44) obj6;
                Integer num = (Integer) obj5;
                a aVar = (a) obj4;
                String str2 = (String) obj3;
                BookInfoEntity bookInfoEntity = (BookInfoEntity) obj;
                List list = (List) obj2;
                if (bookInfoEntity != null) {
                    int currentPage = bookInfoEntity.getCurrentPage();
                    aVar.getClass();
                    BookVolumeEntity bookVolumeEntityB = a.B(bookInfoEntity, str2);
                    z = currentPage < (bookVolumeEntityB != null ? bookVolumeEntityB.getTotalPages() : 0) ? 0 : 1;
                }
                u44Var.invoke(Integer.valueOf(bookInfoEntity != null ? bookInfoEntity.getCurrentPage() : num.intValue()), list, Boolean.valueOf(z));
                return Unit.a;
            case 2:
                return ((MolocoMediationAdapter) obj6).lambda$loadAdViewAd$5((MaxAdFormat) obj5, (MaxAdViewAdapterListener) obj4, (MaxAdapterResponseParameters) obj3, (Banner) obj, (MolocoAdError.AdCreateError) obj2);
            case 3:
                return ((MolocoMediationAdapter) obj6).lambda$loadNativeAd$6((MaxNativeAdAdapterListener) obj5, (MaxAdapterResponseParameters) obj4, (Activity) obj3, (NativeAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 4:
                ReactHostImpl reactHostImpl = (ReactHostImpl) obj6;
                String str3 = (String) obj5;
                String str4 = (String) obj3;
                b8a b8aVar = (b8a) obj;
                String str5 = (String) obj2;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                b8aVar.getClass();
                str5.getClass();
                ReactInstance reactInstance = (ReactInstance) b8aVar.d();
                ReactInstance reactInstance2 = reactHostImpl.j;
                String strConcat = "Stage: ".concat(str5);
                String strI = js1.i(str3, " reason: ", (String) obj4);
                if (b8aVar.f()) {
                    Exception excC = b8aVar.c();
                    if (excC == null) {
                        j2b.h("Required value was null.");
                        return null;
                    }
                    String strH = jl5.h("Fault reason: ", excC.getMessage());
                    StringBuilder sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(": ReactInstance task faulted. ");
                    sb.append(strConcat);
                    sb.append(". ");
                    sb.append(strH);
                    reactHostImpl.i(null, str4, dv9.l(sb, ". ", strI));
                } else if (b8aVar.e()) {
                    reactHostImpl.i(null, str4, do3.k(str3, ": ReactInstance task cancelled. ", strConcat, ". ", strI));
                } else {
                    if (reactInstance != null) {
                        if (reactInstance2 != null && reactInstance != reactInstance2) {
                            reactHostImpl.i(null, str4, do3.k(str3, ": Detected two different ReactInstances. Returning old. ", strConcat, ". ", strI));
                        }
                        return reactInstance;
                    }
                    reactHostImpl.i(null, str4, do3.k(str3, ": ReactInstance task returned null. ", strConcat, ". ", strI));
                }
                return reactInstance2;
            case 5:
                VipSubscribeVideoCardView vipSubscribeVideoCardView = (VipSubscribeVideoCardView) obj6;
                h hVar = (h) obj5;
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj4;
                EpisodeEntity episodeEntity = (EpisodeEntity) obj3;
                VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                String str6 = (String) obj2;
                int i4 = VipSubscribeVideoCardView.C;
                vipSubscribeVideoCardView.H();
                if (hVar != null && (playletEntity = hVar.E) != null) {
                    playletEntity.setVip_status(1);
                }
                t57.l(appCompatActivity, "chap_play_scene", "player", (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id, (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null) ? "" : chapter_id, episodeEntity != null ? Integer.valueOf(episodeEntity.getSerial_number()) : null, PopPosition.VIP_RETAIN.getValue(), str6, vipSkuDetail2 != null ? vipSkuDetail2.getSubSuccessPopup() : null, appCompatActivity.getSupportFragmentManager(), new phb(vipSubscribeVideoCardView, size));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                a0.a((bm6) obj6, (String) obj5, (Function0) obj4, (n0) obj3, (al1) obj, 385);
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                p.f((Activity) obj6, (m) obj5, (Function2) obj4, (v) obj3, (al1) obj, 1);
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                h1.r((s) obj6, (Function0) obj5, (Function0) obj4, (bm6) obj3, (al1) obj, 1);
                return Unit.a;
        }
    }

    public /* synthetic */ le1(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
