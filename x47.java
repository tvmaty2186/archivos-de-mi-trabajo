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
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.marketing.b;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x47 implements nc8 {
    public final /* synthetic */ NewSubscribeUnlockDialog a;

    public x47(NewSubscribeUnlockDialog newSubscribeUnlockDialog) {
        this.a = newSubscribeUnlockDialog;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        FragmentActivity activity;
        NewSubscribeUnlockDialog newSubscribeUnlockDialog = this.a;
        FragmentActivity activity2 = newSubscribeUnlockDialog.getActivity();
        if (activity2 != null) {
            switch (i2) {
                case 102:
                    xw5 xw5Var = newSubscribeUnlockDialog.l;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    VipSkuDetail vipSkuDetail = newSubscribeUnlockDialog.p;
                    if (vipSkuDetail != null && (activity = newSubscribeUnlockDialog.getActivity()) != null) {
                        if (!(activity instanceof AppCompatActivity)) {
                            rea.h(activity, R.string.pay_cancel);
                        } else {
                            EpisodeEntity episodeEntity = newSubscribeUnlockDialog.y().F;
                            EnterStoreBookData enterStoreBookData = episodeEntity != null ? new EnterStoreBookData(episodeEntity.getBook_id(), episodeEntity.getT_book_id(), episodeEntity.getChapter_id(), episodeEntity.getSerial_number()) : null;
                            ReportBean reportBean = newSubscribeUnlockDialog.q;
                            if (reportBean != null) {
                                reportBean.setPopPosition(PopPosition.PLAYER.getValue());
                            } else {
                                reportBean = new ReportBean();
                            }
                            ReportBean reportBean2 = reportBean;
                            p pVar = p.a;
                            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                            int vip_type = vipSkuDetail.getVip_type();
                            a15 a15Var = new a15(activity, 4);
                            ee1 ee1Var = new ee1(12, newSubscribeUnlockDialog, activity);
                            h hVarY = newSubscribeUnlockDialog.y();
                            p.s(vip_type, new wj1(108, b.a(hVarY, hVarY.F), new v47(newSubscribeUnlockDialog, 0)), appCompatActivity, reportBean2, enterStoreBookData, a15Var, new v47(newSubscribeUnlockDialog, 1), ee1Var);
                        }
                    }
                    break;
                case 103:
                    xw5 xw5Var2 = newSubscribeUnlockDialog.l;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    xw5 xw5Var3 = newSubscribeUnlockDialog.l;
                    if (xw5Var3 != null) {
                        xw5Var3.dismiss();
                    }
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("chap_play_scene");
                    purchaseFailReportInfo.setPageName("player");
                    EpisodeEntity episodeEntity2 = newSubscribeUnlockDialog.y().F;
                    purchaseFailReportInfo.setBookId(episodeEntity2 != null ? episodeEntity2.getBook_id() : null);
                    EpisodeEntity episodeEntity3 = newSubscribeUnlockDialog.y().F;
                    purchaseFailReportInfo.setChapterId(episodeEntity3 != null ? episodeEntity3.getChapter_id() : null);
                    EpisodeEntity episodeEntity4 = newSubscribeUnlockDialog.y().F;
                    purchaseFailReportInfo.setChapterOrderId(episodeEntity4 != null ? Integer.valueOf(episodeEntity4.getSerial_number()) : null);
                    purchaseFailReportInfo.setSkuPayType(13);
                    FragmentActivity fragmentActivityRequireActivity = newSubscribeUnlockDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    new oc2(fragmentActivityRequireActivity, purchaseFailReportInfo, webPayConfig, num, (x47) newSubscribeUnlockDialog.t.getValue()).s();
                    break;
                case 105:
                    EpisodeEntity episodeEntity5 = newSubscribeUnlockDialog.y().F;
                    String book_id = episodeEntity5 != null ? episodeEntity5.getBook_id() : null;
                    EpisodeEntity episodeEntity6 = newSubscribeUnlockDialog.y().F;
                    String chapter_id = episodeEntity6 != null ? episodeEntity6.getChapter_id() : null;
                    EpisodeEntity episodeEntity7 = newSubscribeUnlockDialog.y().F;
                    new sc8(activity2, "chap_play_scene", "player", book_id, chapter_id, episodeEntity7 != null ? Integer.valueOf(episodeEntity7.getSerial_number()) : null, new v47(newSubscribeUnlockDialog, 5), 64).show();
                    break;
                case 106:
                    xw5 xw5Var4 = newSubscribeUnlockDialog.l;
                    if (xw5Var4 != null) {
                        xw5Var4.dismiss();
                    }
                    break;
                case 108:
                    EpisodeEntity episodeEntity8 = newSubscribeUnlockDialog.y().F;
                    String book_id2 = episodeEntity8 != null ? episodeEntity8.getBook_id() : null;
                    EpisodeEntity episodeEntity9 = newSubscribeUnlockDialog.y().F;
                    String chapter_id2 = episodeEntity9 != null ? episodeEntity9.getChapter_id() : null;
                    EpisodeEntity episodeEntity10 = newSubscribeUnlockDialog.y().F;
                    a.a(activity2, "chap_play_scene", "player", book_id2, chapter_id2, episodeEntity10 != null ? Integer.valueOf(episodeEntity10.getSerial_number()) : null, str, new v47(newSubscribeUnlockDialog, 6), null, new v47(newSubscribeUnlockDialog, 7), 256);
                    break;
            }
        }
        newSubscribeUnlockDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        NewSubscribeUnlockDialog newSubscribeUnlockDialog = this.a;
        newSubscribeUnlockDialog.o = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        xw5 xw5Var = newSubscribeUnlockDialog.l;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        PlayletEntity playletEntity = newSubscribeUnlockDialog.y().E;
        if (playletEntity != null) {
            playletEntity.setVip_status(1);
        }
        if (z3) {
            hta htaVar = newSubscribeUnlockDialog.j;
            if (htaVar != null) {
                htaVar.invoke(Boolean.valueOf(!z));
            }
        } else {
            Context context = newSubscribeUnlockDialog.getContext();
            if (context != null) {
                EpisodeEntity episodeEntity = newSubscribeUnlockDialog.y().F;
                String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
                EpisodeEntity episodeEntity2 = newSubscribeUnlockDialog.y().F;
                String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity3 = newSubscribeUnlockDialog.y().F;
                Integer numValueOf = episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null;
                String value = PopPosition.SUB_FAST_PAY.getValue();
                String str3 = newSubscribeUnlockDialog.m;
                VipSkuDetail vipSkuDetail = newSubscribeUnlockDialog.p;
                if (vipSkuDetail == null) {
                    vipSkuDetail = null;
                }
                t57.l(context, "chap_play_scene", "player", str, str2, numValueOf, value, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, newSubscribeUnlockDialog.getChildFragmentManager(), new l17(2, newSubscribeUnlockDialog, z));
            }
        }
        newSubscribeUnlockDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
