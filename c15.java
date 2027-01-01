package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c15 implements nc8 {
    public final /* synthetic */ InteractNewAdAndSubUnlockDialog a;

    public c15(InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog) {
        this.a = interactNewAdAndSubUnlockDialog;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        FragmentActivity activity;
        InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = this.a;
        Context context = interactNewAdAndSubUnlockDialog.getContext();
        if (context != null) {
            switch (i2) {
                case 102:
                    xw5 xw5Var = interactNewAdAndSubUnlockDialog.j;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    VipSkuDetail vipSkuDetail = interactNewAdAndSubUnlockDialog.m;
                    if (vipSkuDetail != null && (activity = interactNewAdAndSubUnlockDialog.getActivity()) != null) {
                        if (!(activity instanceof AppCompatActivity)) {
                            rea.h(activity, R.string.pay_cancel);
                        } else {
                            InteractEntity interactEntity = interactNewAdAndSubUnlockDialog.y().s;
                            EnterStoreBookData enterStoreBookData = interactEntity != null ? new EnterStoreBookData(interactEntity.getBook_id(), interactEntity.getT_book_id(), interactEntity.getChapter_id(), interactEntity.getSerial_number()) : null;
                            p pVar = p.a;
                            ReportBean reportBean = interactNewAdAndSubUnlockDialog.n;
                            reportBean.getClass();
                            p.t((AppCompatActivity) activity, reportBean, vipSkuDetail.getVip_type(), enterStoreBookData, new a15(activity, 0), new ee1(5, interactNewAdAndSubUnlockDialog, activity), null, null, 192);
                        }
                    }
                    break;
                case 103:
                    xw5 xw5Var2 = interactNewAdAndSubUnlockDialog.j;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    Context context2 = interactNewAdAndSubUnlockDialog.getContext();
                    if (context2 != null) {
                        xw5 xw5Var3 = interactNewAdAndSubUnlockDialog.j;
                        if (xw5Var3 != null) {
                            xw5Var3.dismiss();
                        }
                        PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                        purchaseFailReportInfo.setSceneName("chap_play_scene");
                        purchaseFailReportInfo.setPageName("player");
                        InteractEntity interactEntity2 = interactNewAdAndSubUnlockDialog.y().s;
                        purchaseFailReportInfo.setBookId(interactEntity2 != null ? interactEntity2.getBook_id() : null);
                        InteractEntity interactEntity3 = interactNewAdAndSubUnlockDialog.y().s;
                        purchaseFailReportInfo.setChapterId(interactEntity3 != null ? interactEntity3.getChapter_id() : null);
                        InteractEntity interactEntity4 = interactNewAdAndSubUnlockDialog.y().s;
                        purchaseFailReportInfo.setChapterOrderId(interactEntity4 != null ? Integer.valueOf(interactEntity4.getSerial_number()) : null);
                        purchaseFailReportInfo.setSkuPayType(13);
                        new oc2(context2, purchaseFailReportInfo, webPayConfig, num, (c15) interactNewAdAndSubUnlockDialog.v.getValue()).s();
                    }
                    break;
                case 105:
                    InteractEntity interactEntity5 = interactNewAdAndSubUnlockDialog.y().s;
                    String book_id = interactEntity5 != null ? interactEntity5.getBook_id() : null;
                    InteractEntity interactEntity6 = interactNewAdAndSubUnlockDialog.y().s;
                    String chapter_id = interactEntity6 != null ? interactEntity6.getChapter_id() : null;
                    InteractEntity interactEntity7 = interactNewAdAndSubUnlockDialog.y().s;
                    new sc8(context, "chap_play_scene", "player", book_id, chapter_id, interactEntity7 != null ? Integer.valueOf(interactEntity7.getSerial_number()) : null, new y05(interactNewAdAndSubUnlockDialog, 7), 64).show();
                    break;
                case 106:
                    xw5 xw5Var4 = interactNewAdAndSubUnlockDialog.j;
                    if (xw5Var4 != null) {
                        xw5Var4.dismiss();
                    }
                    break;
                case 108:
                    FragmentActivity fragmentActivityRequireActivity = interactNewAdAndSubUnlockDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    InteractEntity interactEntity8 = interactNewAdAndSubUnlockDialog.y().s;
                    String book_id2 = interactEntity8 != null ? interactEntity8.getBook_id() : null;
                    InteractEntity interactEntity9 = interactNewAdAndSubUnlockDialog.y().s;
                    String chapter_id2 = interactEntity9 != null ? interactEntity9.getChapter_id() : null;
                    InteractEntity interactEntity10 = interactNewAdAndSubUnlockDialog.y().s;
                    a.a(fragmentActivityRequireActivity, "chap_play_scene", "player", book_id2, chapter_id2, interactEntity10 != null ? Integer.valueOf(interactEntity10.getSerial_number()) : null, str, new y05(interactNewAdAndSubUnlockDialog, 8), null, new y05(interactNewAdAndSubUnlockDialog, 9), 256);
                    break;
            }
        }
        interactNewAdAndSubUnlockDialog.m = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = this.a;
        interactNewAdAndSubUnlockDialog.q = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        xw5 xw5Var = interactNewAdAndSubUnlockDialog.j;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        InteractPlayletEntity interactPlayletEntity = interactNewAdAndSubUnlockDialog.y().r;
        if (interactPlayletEntity != null) {
            interactPlayletEntity.setVip_status(1);
        }
        if (z3) {
            t25 t25Var = interactNewAdAndSubUnlockDialog.f2086i;
            if (t25Var != null) {
                t25Var.invoke();
            }
        } else {
            Context context = interactNewAdAndSubUnlockDialog.getContext();
            if (context != null) {
                InteractEntity interactEntity = interactNewAdAndSubUnlockDialog.y().s;
                String str = (interactEntity == null || (book_id = interactEntity.getBook_id()) == null) ? "" : book_id;
                InteractEntity interactEntity2 = interactNewAdAndSubUnlockDialog.y().s;
                String str2 = (interactEntity2 == null || (chapter_id = interactEntity2.getChapter_id()) == null) ? "" : chapter_id;
                InteractEntity interactEntity3 = interactNewAdAndSubUnlockDialog.y().s;
                Integer numValueOf = interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null;
                String value = PopPosition.IAA_SUB_PANEL.getValue();
                String str3 = interactNewAdAndSubUnlockDialog.k;
                VipSkuDetail vipSkuDetail = interactNewAdAndSubUnlockDialog.m;
                if (vipSkuDetail == null) {
                    vipSkuDetail = null;
                }
                t57.l(context, "chap_play_scene", "player", str, str2, numValueOf, value, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, interactNewAdAndSubUnlockDialog.getChildFragmentManager(), new b15(interactNewAdAndSubUnlockDialog, 1));
            }
        }
        interactNewAdAndSubUnlockDialog.m = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
