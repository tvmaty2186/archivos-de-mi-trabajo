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
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u15 implements nc8 {
    public final /* synthetic */ InteractNewSubscribeUnlockDialog a;

    public u15(InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog) {
        this.a = interactNewSubscribeUnlockDialog;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        FragmentActivity activity;
        String book_id;
        String chapter_id;
        String t_book_id;
        InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = this.a;
        FragmentActivity activity2 = interactNewSubscribeUnlockDialog.getActivity();
        if (activity2 != null) {
            switch (i2) {
                case 102:
                    xw5 xw5Var = interactNewSubscribeUnlockDialog.k;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    VipSkuDetail vipSkuDetail = interactNewSubscribeUnlockDialog.p;
                    if (vipSkuDetail != null && (activity = interactNewSubscribeUnlockDialog.getActivity()) != null) {
                        if (!(activity instanceof AppCompatActivity)) {
                            rea.h(activity, R.string.pay_cancel);
                        } else {
                            ReportBean reportBean = new ReportBean();
                            InteractEntity interactEntity = interactNewSubscribeUnlockDialog.y().s;
                            String str2 = "";
                            if (interactEntity == null || (book_id = interactEntity.getBook_id()) == null) {
                                book_id = "";
                            }
                            reportBean.setBookId(book_id);
                            InteractEntity interactEntity2 = interactNewSubscribeUnlockDialog.y().s;
                            if (interactEntity2 == null || (chapter_id = interactEntity2.getChapter_id()) == null) {
                                chapter_id = "";
                            }
                            reportBean.setChapterId(chapter_id);
                            InteractEntity interactEntity3 = interactNewSubscribeUnlockDialog.y().s;
                            reportBean.setChapterOrderId(Integer.valueOf(interactEntity3 != null ? interactEntity3.getSerial_number() : 0));
                            InteractEntity interactEntity4 = interactNewSubscribeUnlockDialog.y().s;
                            if (interactEntity4 != null && (t_book_id = interactEntity4.getT_book_id()) != null) {
                                str2 = t_book_id;
                            }
                            reportBean.setTBookId(str2);
                            reportBean.setPlayTraceId(interactNewSubscribeUnlockDialog.y().w);
                            reportBean.setReportInfo(interactNewSubscribeUnlockDialog.y().W);
                            reportBean.setPageName("player");
                            reportBean.setSceneName("chap_play_scene");
                            reportBean.setPopPosition(PopPosition.FAST_PAY.getValue());
                            reportBean.setUnlockFlow(Integer.valueOf(interactNewSubscribeUnlockDialog.y().R.getUnlock_flow()));
                            reportBean.setPayMode(Integer.valueOf(interactNewSubscribeUnlockDialog.y().R.getPay_mode()));
                            InteractEntity interactEntity5 = interactNewSubscribeUnlockDialog.y().s;
                            EnterStoreBookData enterStoreBookData = interactEntity5 != null ? new EnterStoreBookData(interactEntity5.getBook_id(), interactEntity5.getT_book_id(), interactEntity5.getChapter_id(), interactEntity5.getSerial_number()) : null;
                            p pVar = p.a;
                            p.t((AppCompatActivity) activity, reportBean, vipSkuDetail.getVip_type(), enterStoreBookData, new a15(activity, 1), new ee1(6, interactNewSubscribeUnlockDialog, activity), null, null, 192);
                        }
                    }
                    break;
                case 103:
                    xw5 xw5Var2 = interactNewSubscribeUnlockDialog.k;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    xw5 xw5Var3 = interactNewSubscribeUnlockDialog.k;
                    if (xw5Var3 != null) {
                        xw5Var3.dismiss();
                    }
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("chap_play_scene");
                    purchaseFailReportInfo.setPageName("player");
                    InteractEntity interactEntity6 = interactNewSubscribeUnlockDialog.y().s;
                    purchaseFailReportInfo.setBookId(interactEntity6 != null ? interactEntity6.getBook_id() : null);
                    InteractEntity interactEntity7 = interactNewSubscribeUnlockDialog.y().s;
                    purchaseFailReportInfo.setChapterId(interactEntity7 != null ? interactEntity7.getChapter_id() : null);
                    InteractEntity interactEntity8 = interactNewSubscribeUnlockDialog.y().s;
                    purchaseFailReportInfo.setChapterOrderId(interactEntity8 != null ? Integer.valueOf(interactEntity8.getSerial_number()) : null);
                    purchaseFailReportInfo.setSkuPayType(13);
                    Context contextRequireContext = interactNewSubscribeUnlockDialog.requireContext();
                    contextRequireContext.getClass();
                    new oc2(contextRequireContext, purchaseFailReportInfo, webPayConfig, num, (u15) interactNewSubscribeUnlockDialog.s.getValue()).s();
                    break;
                case 105:
                    InteractEntity interactEntity9 = interactNewSubscribeUnlockDialog.y().s;
                    String book_id2 = interactEntity9 != null ? interactEntity9.getBook_id() : null;
                    InteractEntity interactEntity10 = interactNewSubscribeUnlockDialog.y().s;
                    String chapter_id2 = interactEntity10 != null ? interactEntity10.getChapter_id() : null;
                    InteractEntity interactEntity11 = interactNewSubscribeUnlockDialog.y().s;
                    new sc8(activity2, "chap_play_scene", "player", book_id2, chapter_id2, interactEntity11 != null ? Integer.valueOf(interactEntity11.getSerial_number()) : null, new t15(interactNewSubscribeUnlockDialog, 3), 64).show();
                    break;
                case 106:
                    xw5 xw5Var4 = interactNewSubscribeUnlockDialog.k;
                    if (xw5Var4 != null) {
                        xw5Var4.dismiss();
                    }
                    break;
                case 108:
                    InteractEntity interactEntity12 = interactNewSubscribeUnlockDialog.y().s;
                    String book_id3 = interactEntity12 != null ? interactEntity12.getBook_id() : null;
                    InteractEntity interactEntity13 = interactNewSubscribeUnlockDialog.y().s;
                    String chapter_id3 = interactEntity13 != null ? interactEntity13.getChapter_id() : null;
                    InteractEntity interactEntity14 = interactNewSubscribeUnlockDialog.y().s;
                    a.a(activity2, "chap_play_scene", "player", book_id3, chapter_id3, interactEntity14 != null ? Integer.valueOf(interactEntity14.getSerial_number()) : null, str, new t15(interactNewSubscribeUnlockDialog, 4), null, new t15(interactNewSubscribeUnlockDialog, 5), 256);
                    break;
            }
        }
        interactNewSubscribeUnlockDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = this.a;
        interactNewSubscribeUnlockDialog.n = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        xw5 xw5Var = interactNewSubscribeUnlockDialog.k;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        InteractPlayletEntity interactPlayletEntity = interactNewSubscribeUnlockDialog.y().r;
        if (interactPlayletEntity != null) {
            interactPlayletEntity.setVip_status(1);
        }
        if (z3) {
            t25 t25Var = interactNewSubscribeUnlockDialog.j;
            if (t25Var != null) {
                t25Var.invoke();
            }
        } else {
            Context context = interactNewSubscribeUnlockDialog.getContext();
            if (context != null) {
                InteractEntity interactEntity = interactNewSubscribeUnlockDialog.y().s;
                String str = (interactEntity == null || (book_id = interactEntity.getBook_id()) == null) ? "" : book_id;
                InteractEntity interactEntity2 = interactNewSubscribeUnlockDialog.y().s;
                String str2 = (interactEntity2 == null || (chapter_id = interactEntity2.getChapter_id()) == null) ? "" : chapter_id;
                InteractEntity interactEntity3 = interactNewSubscribeUnlockDialog.y().s;
                Integer numValueOf = interactEntity3 != null ? Integer.valueOf(interactEntity3.getSerial_number()) : null;
                String value = PopPosition.SUB_FAST_PAY.getValue();
                String str3 = interactNewSubscribeUnlockDialog.l;
                VipSkuDetail vipSkuDetail = interactNewSubscribeUnlockDialog.p;
                if (vipSkuDetail == null) {
                    vipSkuDetail = null;
                }
                t57.l(context, "chap_play_scene", "player", str, str2, numValueOf, value, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, interactNewSubscribeUnlockDialog.getChildFragmentManager(), new s15(interactNewSubscribeUnlockDialog, 1));
            }
        }
        interactNewSubscribeUnlockDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
