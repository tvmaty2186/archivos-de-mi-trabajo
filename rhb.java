package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rhb implements nc8 {
    public final /* synthetic */ VipSubscribeVideoCardView a;

    public rhb(VipSubscribeVideoCardView vipSubscribeVideoCardView) {
        this.a = vipSubscribeVideoCardView;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        VipSubscribeVideoCardView vipSubscribeVideoCardView = this.a;
        AppCompatActivity activity = vipSubscribeVideoCardView.getActivity();
        if (activity != null) {
            switch (i2) {
                case 102:
                    VipSubscribeVideoCardView.y(vipSubscribeVideoCardView);
                    break;
                case 103:
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    VipSubscribeVideoCardView.z(vipSubscribeVideoCardView, activity, webPayConfig, num);
                    break;
                case 105:
                    EpisodeEntity episodeEntityD = VipSubscribeVideoCardView.D(vipSubscribeVideoCardView.getMViewModel());
                    new sc8(activity, "chap_play_scene", "player", episodeEntityD != null ? episodeEntityD.getBook_id() : null, episodeEntityD != null ? episodeEntityD.getChapter_id() : null, episodeEntityD != null ? Integer.valueOf(episodeEntityD.getSerial_number()) : null, (Function0) null, 192).show();
                    break;
                case 106:
                    break;
                case 108:
                    EpisodeEntity episodeEntityD2 = VipSubscribeVideoCardView.D(vipSubscribeVideoCardView.getMViewModel());
                    a.a(activity, "chap_play_scene", "player", episodeEntityD2 != null ? episodeEntityD2.getBook_id() : null, episodeEntityD2 != null ? episodeEntityD2.getChapter_id() : null, episodeEntityD2 != null ? Integer.valueOf(episodeEntityD2.getSerial_number()) : null, str, new ohb(vipSubscribeVideoCardView, 3), null, null, 768);
                    break;
            }
        }
        vipSubscribeVideoCardView.v = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String book_id;
        String chapter_id;
        PlayletEntity playletEntity;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        VipSubscribeVideoCardView vipSubscribeVideoCardView = this.a;
        AppCompatActivity activity = vipSubscribeVideoCardView.getActivity();
        h mViewModel = vipSubscribeVideoCardView.getMViewModel();
        EpisodeEntity episodeEntityD = VipSubscribeVideoCardView.D(mViewModel);
        vipSubscribeVideoCardView.H();
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        if (mViewModel != null && (playletEntity = mViewModel.E) != null) {
            playletEntity.setVip_status(1);
        }
        if (activity != null) {
            String str = "";
            if (episodeEntityD == null || (book_id = episodeEntityD.getBook_id()) == null) {
                book_id = "";
            }
            if (episodeEntityD != null && (chapter_id = episodeEntityD.getChapter_id()) != null) {
                str = chapter_id;
            }
            Integer numValueOf = episodeEntityD != null ? Integer.valueOf(episodeEntityD.getSerial_number()) : null;
            String value = PopPosition.FULL_SCREEN_CARD.getValue();
            String str2 = vipSubscribeVideoCardView.u;
            VipSkuDetail vipSkuDetail = vipSubscribeVideoCardView.v;
            t57.l(activity, "chap_play_scene", "player", book_id, str, numValueOf, value, str2, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, activity.getSupportFragmentManager(), new phb(vipSubscribeVideoCardView, 1));
        } else {
            vipSubscribeVideoCardView.L();
        }
        if (mViewModel != null) {
            mViewModel.z();
        }
        vipSubscribeVideoCardView.v = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
