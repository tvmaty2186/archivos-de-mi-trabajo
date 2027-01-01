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
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p15 implements nc8 {
    public final /* synthetic */ InteractNewRechargeDialog a;

    public p15(InteractNewRechargeDialog interactNewRechargeDialog) {
        this.a = interactNewRechargeDialog;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01a9  */
    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        InteractNewRechargeDialog interactNewRechargeDialog = this.a;
        if (interactNewRechargeDialog.getContext() != null) {
            int i3 = 13;
            switch (i2) {
                case 102:
                    xw5 xw5Var = interactNewRechargeDialog.f2089h;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    FragmentActivity activity = interactNewRechargeDialog.getActivity();
                    if (activity != null) {
                        if (interactNewRechargeDialog.m == 13 && (activity instanceof AppCompatActivity)) {
                            SkuDetail skuDetail = interactNewRechargeDialog.p;
                            if (!(skuDetail instanceof VipSkuDetail)) {
                                rea.h(activity, R.string.pay_cancel);
                            } else {
                                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                                VipSkuDetail vipSkuDetail = (VipSkuDetail) skuDetail;
                                InteractEntity interactEntity = interactNewRechargeDialog.B().s;
                                if (interactEntity != null) {
                                    p pVar = p.a;
                                    ReportBean reportBean = interactNewRechargeDialog.q;
                                    reportBean.getClass();
                                    p.t(appCompatActivity, reportBean, vipSkuDetail.getVip_type(), new EnterStoreBookData(interactEntity.getBook_id(), interactEntity.getT_book_id(), interactEntity.getChapter_id(), interactEntity.getSerial_number()), new m15(appCompatActivity, 0), new ke1(interactNewRechargeDialog, 1, appCompatActivity, interactEntity), null, null, 192);
                                }
                            }
                        } else {
                            rea.h(activity, R.string.pay_cancel);
                        }
                    }
                    break;
                case 103:
                    xw5 xw5Var2 = interactNewRechargeDialog.f2089h;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    xw5 xw5Var3 = interactNewRechargeDialog.f2089h;
                    if (xw5Var3 != null) {
                        xw5Var3.dismiss();
                    }
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("chap_play_scene");
                    purchaseFailReportInfo.setPageName("player");
                    InteractEntity interactEntity2 = interactNewRechargeDialog.B().s;
                    purchaseFailReportInfo.setBookId(interactEntity2 != null ? interactEntity2.getBook_id() : null);
                    InteractEntity interactEntity3 = interactNewRechargeDialog.B().s;
                    purchaseFailReportInfo.setChapterId(interactEntity3 != null ? interactEntity3.getChapter_id() : null);
                    InteractEntity interactEntity4 = interactNewRechargeDialog.B().s;
                    purchaseFailReportInfo.setChapterOrderId(interactEntity4 != null ? Integer.valueOf(interactEntity4.getSerial_number()) : null);
                    SkuDetail skuDetail2 = interactNewRechargeDialog.p;
                    if (skuDetail2 != null && skuDetail2.getType() == 0) {
                        i3 = 11;
                    }
                    purchaseFailReportInfo.setSkuPayType(i3);
                    Context contextRequireContext = interactNewRechargeDialog.requireContext();
                    contextRequireContext.getClass();
                    new oc2(contextRequireContext, purchaseFailReportInfo, webPayConfig, num, (p15) interactNewRechargeDialog.G.getValue()).s();
                    break;
                case 105:
                    xw5 xw5Var4 = interactNewRechargeDialog.f2089h;
                    if (xw5Var4 != null) {
                        xw5Var4.dismiss();
                    }
                    Context contextRequireContext2 = interactNewRechargeDialog.requireContext();
                    contextRequireContext2.getClass();
                    InteractEntity interactEntity5 = interactNewRechargeDialog.B().s;
                    String book_id = interactEntity5 != null ? interactEntity5.getBook_id() : null;
                    InteractEntity interactEntity6 = interactNewRechargeDialog.B().s;
                    String chapter_id = interactEntity6 != null ? interactEntity6.getChapter_id() : null;
                    InteractEntity interactEntity7 = interactNewRechargeDialog.B().s;
                    new sc8(contextRequireContext2, "chap_play_scene", "player", book_id, chapter_id, interactEntity7 != null ? Integer.valueOf(interactEntity7.getSerial_number()) : null, (Function0) null, 192).show();
                    break;
                case 106:
                    xw5 xw5Var5 = interactNewRechargeDialog.f2089h;
                    if (xw5Var5 != null) {
                        xw5Var5.dismiss();
                    }
                    break;
                case 108:
                    FragmentActivity fragmentActivityRequireActivity = interactNewRechargeDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    InteractEntity interactEntity8 = interactNewRechargeDialog.B().s;
                    String book_id2 = interactEntity8 != null ? interactEntity8.getBook_id() : null;
                    InteractEntity interactEntity9 = interactNewRechargeDialog.B().s;
                    String chapter_id2 = interactEntity9 != null ? interactEntity9.getChapter_id() : null;
                    InteractEntity interactEntity10 = interactNewRechargeDialog.B().s;
                    a.a(fragmentActivityRequireActivity, "chap_play_scene", "player", book_id2, chapter_id2, interactEntity10 != null ? Integer.valueOf(interactEntity10.getSerial_number()) : null, str, new i15(interactNewRechargeDialog, 17), null, new i15(interactNewRechargeDialog, 18), 256);
                    break;
            }
        }
        interactNewRechargeDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        InteractNewRechargeDialog interactNewRechargeDialog = this.a;
        int i6 = 1;
        interactNewRechargeDialog.n = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        xw5 xw5Var = interactNewRechargeDialog.f2089h;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        if (z3) {
            interactNewRechargeDialog.Q();
        } else if (interactNewRechargeDialog.m == 13) {
            InteractPlayletEntity interactPlayletEntity = interactNewRechargeDialog.B().r;
            if (interactPlayletEntity != null) {
                interactPlayletEntity.setVip_status(1);
            }
            Context context = interactNewRechargeDialog.getContext();
            if (context != null) {
                InteractEntity interactEntity = interactNewRechargeDialog.B().s;
                String str = (interactEntity == null || (book_id = interactEntity.getBook_id()) == null) ? "" : book_id;
                InteractEntity interactEntity2 = interactNewRechargeDialog.B().s;
                String str2 = (interactEntity2 == null || (chapter_id = interactEntity2.getChapter_id()) == null) ? "" : chapter_id;
                InteractEntity interactEntity3 = interactNewRechargeDialog.B().s;
                Integer numValueOf = interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null;
                String value = PopPosition.FAST_PAY.getValue();
                String str3 = interactNewRechargeDialog.f2090i;
                SkuDetail skuDetail = interactNewRechargeDialog.p;
                VipSkuDetail vipSkuDetail = skuDetail instanceof VipSkuDetail ? (VipSkuDetail) skuDetail : null;
                t57.l(context, "chap_play_scene", "player", str, str2, numValueOf, value, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, interactNewRechargeDialog.getChildFragmentManager(), new n15(interactNewRechargeDialog, i6));
            }
        } else {
            rea.g(R.string.pay_suceess);
            interactNewRechargeDialog.Q();
        }
        interactNewRechargeDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
