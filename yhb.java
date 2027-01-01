package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yhb implements nc8 {
    public final /* synthetic */ VipUpgradeDialog a;

    public yhb(VipUpgradeDialog vipUpgradeDialog) {
        this.a = vipUpgradeDialog;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        FragmentActivity activity;
        String book_id;
        String chapter_id;
        String chapter_id2;
        String book_id2;
        VipUpgradeDialog vipUpgradeDialog = this.a;
        Context context = vipUpgradeDialog.getContext();
        if (context != null) {
            EpisodeEntity episodeEntityK = vipUpgradeDialog.y().K();
            switch (i2) {
                case 102:
                    xw5 xw5Var = vipUpgradeDialog.f2197h;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    if (vipUpgradeDialog.l != null && (activity = vipUpgradeDialog.getActivity()) != null) {
                        rea.h(activity, R.string.pay_cancel);
                    }
                    break;
                case 103:
                    xw5 xw5Var2 = vipUpgradeDialog.f2197h;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    EpisodeEntity episodeEntityK2 = vipUpgradeDialog.y().K();
                    xw5 xw5Var3 = vipUpgradeDialog.f2197h;
                    if (xw5Var3 != null) {
                        xw5Var3.dismiss();
                    }
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("chap_play_scene");
                    purchaseFailReportInfo.setPageName("player");
                    purchaseFailReportInfo.setBookId(episodeEntityK2 != null ? episodeEntityK2.getBook_id() : null);
                    purchaseFailReportInfo.setChapterId(episodeEntityK2 != null ? episodeEntityK2.getChapter_id() : null);
                    purchaseFailReportInfo.setChapterOrderId(episodeEntityK2 != null ? Integer.valueOf(episodeEntityK2.getSerial_number()) : null);
                    purchaseFailReportInfo.setSkuPayType(13);
                    Context contextRequireContext = vipUpgradeDialog.requireContext();
                    contextRequireContext.getClass();
                    new oc2(contextRequireContext, purchaseFailReportInfo, webPayConfig, num, (yhb) vipUpgradeDialog.r.getValue()).s();
                    break;
                case 105:
                    if (episodeEntityK == null || (book_id = episodeEntityK.getBook_id()) == null) {
                        book_id = "";
                    }
                    if (episodeEntityK == null || (chapter_id = episodeEntityK.getChapter_id()) == null) {
                        chapter_id = "";
                    }
                    new sc8(context, "chap_play_scene", "player", book_id, chapter_id, episodeEntityK != null ? Integer.valueOf(episodeEntityK.getSerial_number()) : null, new vhb(vipUpgradeDialog, 4), 64).show();
                    break;
                case 106:
                    xw5 xw5Var4 = vipUpgradeDialog.f2197h;
                    if (xw5Var4 != null) {
                        xw5Var4.dismiss();
                    }
                    break;
                case 108:
                    FragmentActivity fragmentActivityRequireActivity = vipUpgradeDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    a.a(fragmentActivityRequireActivity, "chap_play_scene", "player", (episodeEntityK == null || (book_id2 = episodeEntityK.getBook_id()) == null) ? "" : book_id2, (episodeEntityK == null || (chapter_id2 = episodeEntityK.getChapter_id()) == null) ? "" : chapter_id2, episodeEntityK != null ? Integer.valueOf(episodeEntityK.getSerial_number()) : null, str, new vhb(vipUpgradeDialog, 5), null, new vhb(vipUpgradeDialog, 6), 256);
                    break;
            }
        }
        vipUpgradeDialog.l = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        VipUpgradeDialog vipUpgradeDialog = this.a;
        vipUpgradeDialog.k = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        xw5 xw5Var = vipUpgradeDialog.f2197h;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        PlayletEntity playletEntity = vipUpgradeDialog.y().E;
        if (playletEntity != null) {
            playletEntity.setVip_status(1);
        }
        Context context = vipUpgradeDialog.getContext();
        if (context != null) {
            EpisodeEntity episodeEntityK = vipUpgradeDialog.y().K();
            String str = (episodeEntityK == null || (book_id = episodeEntityK.getBook_id()) == null) ? "" : book_id;
            String str2 = (episodeEntityK == null || (chapter_id = episodeEntityK.getChapter_id()) == null) ? "" : chapter_id;
            Integer numValueOf = episodeEntityK != null ? Integer.valueOf(episodeEntityK.getSerial_number()) : null;
            String value = PopPosition.UPGRADE_NOAD_VIP_PAY.getValue();
            String str3 = vipUpgradeDialog.f2198i;
            VipSkuDetail vipSkuDetail = vipUpgradeDialog.l;
            if (vipSkuDetail == null) {
                vipSkuDetail = null;
            }
            t57.l(context, "chap_play_scene", "player", str, str2, numValueOf, value, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, vipUpgradeDialog.getChildFragmentManager(), new y4(vipUpgradeDialog, 16));
        }
        vipUpgradeDialog.l = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
