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
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m17 implements nc8 {
    public final /* synthetic */ NewAdAndSubUnlockDialog a;

    public m17(NewAdAndSubUnlockDialog newAdAndSubUnlockDialog) {
        this.a = newAdAndSubUnlockDialog;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        FragmentActivity activity;
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = this.a;
        Context context = newAdAndSubUnlockDialog.getContext();
        if (context != null) {
            switch (i2) {
                case 102:
                    xw5 xw5Var = newAdAndSubUnlockDialog.l;
                    if (xw5Var != null) {
                        xw5Var.dismiss();
                    }
                    VipSkuDetail vipSkuDetail = newAdAndSubUnlockDialog.o;
                    if (vipSkuDetail != null && (activity = newAdAndSubUnlockDialog.getActivity()) != null) {
                        if (!(activity instanceof AppCompatActivity)) {
                            rea.h(activity, R.string.pay_cancel);
                        } else {
                            EpisodeEntity episodeEntity = newAdAndSubUnlockDialog.y().F;
                            EnterStoreBookData enterStoreBookData = episodeEntity != null ? new EnterStoreBookData(episodeEntity.getBook_id(), episodeEntity.getT_book_id(), episodeEntity.getChapter_id(), episodeEntity.getSerial_number()) : null;
                            ReportBean reportBean = newAdAndSubUnlockDialog.p;
                            if (reportBean != null) {
                                reportBean.setPopPosition(PopPosition.PLAYER.getValue());
                            } else {
                                reportBean = new ReportBean();
                            }
                            ReportBean reportBean2 = reportBean;
                            p pVar = p.a;
                            AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                            int vip_type = vipSkuDetail.getVip_type();
                            a15 a15Var = new a15(activity, 2);
                            ee1 ee1Var = new ee1(9, newAdAndSubUnlockDialog, activity);
                            h hVarY = newAdAndSubUnlockDialog.y();
                            p.s(vip_type, new wj1(108, b.a(hVarY, hVarY.F), new i17(newAdAndSubUnlockDialog, 1)), appCompatActivity, reportBean2, enterStoreBookData, a15Var, new i17(newAdAndSubUnlockDialog, 2), ee1Var);
                        }
                    }
                    break;
                case 103:
                    xw5 xw5Var2 = newAdAndSubUnlockDialog.l;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    xw5 xw5Var3 = newAdAndSubUnlockDialog.l;
                    if (xw5Var3 != null) {
                        xw5Var3.dismiss();
                    }
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("chap_play_scene");
                    purchaseFailReportInfo.setPageName("player");
                    EpisodeEntity episodeEntity2 = newAdAndSubUnlockDialog.y().F;
                    purchaseFailReportInfo.setBookId(episodeEntity2 != null ? episodeEntity2.getBook_id() : null);
                    EpisodeEntity episodeEntity3 = newAdAndSubUnlockDialog.y().F;
                    purchaseFailReportInfo.setChapterId(episodeEntity3 != null ? episodeEntity3.getChapter_id() : null);
                    EpisodeEntity episodeEntity4 = newAdAndSubUnlockDialog.y().F;
                    purchaseFailReportInfo.setChapterOrderId(episodeEntity4 != null ? Integer.valueOf(episodeEntity4.getSerial_number()) : null);
                    purchaseFailReportInfo.setSkuPayType(13);
                    Context contextRequireContext = newAdAndSubUnlockDialog.requireContext();
                    contextRequireContext.getClass();
                    new oc2(contextRequireContext, purchaseFailReportInfo, webPayConfig, num, (m17) newAdAndSubUnlockDialog.v.getValue()).s();
                    break;
                case 105:
                    EpisodeEntity episodeEntity5 = newAdAndSubUnlockDialog.y().F;
                    String book_id = episodeEntity5 != null ? episodeEntity5.getBook_id() : null;
                    EpisodeEntity episodeEntity6 = newAdAndSubUnlockDialog.y().F;
                    String chapter_id = episodeEntity6 != null ? episodeEntity6.getChapter_id() : null;
                    EpisodeEntity episodeEntity7 = newAdAndSubUnlockDialog.y().F;
                    new sc8(context, "chap_play_scene", "player", book_id, chapter_id, episodeEntity7 != null ? Integer.valueOf(episodeEntity7.getSerial_number()) : null, new i17(newAdAndSubUnlockDialog, 10), 64).show();
                    break;
                case 106:
                    xw5 xw5Var4 = newAdAndSubUnlockDialog.l;
                    if (xw5Var4 != null) {
                        xw5Var4.dismiss();
                    }
                    break;
                case 108:
                    FragmentActivity fragmentActivityRequireActivity = newAdAndSubUnlockDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    EpisodeEntity episodeEntity8 = newAdAndSubUnlockDialog.y().F;
                    String book_id2 = episodeEntity8 != null ? episodeEntity8.getBook_id() : null;
                    EpisodeEntity episodeEntity9 = newAdAndSubUnlockDialog.y().F;
                    String chapter_id2 = episodeEntity9 != null ? episodeEntity9.getChapter_id() : null;
                    EpisodeEntity episodeEntity10 = newAdAndSubUnlockDialog.y().F;
                    a.a(fragmentActivityRequireActivity, "chap_play_scene", "player", book_id2, chapter_id2, episodeEntity10 != null ? Integer.valueOf(episodeEntity10.getSerial_number()) : null, str, new i17(newAdAndSubUnlockDialog, 11), null, new i17(newAdAndSubUnlockDialog, 12), 256);
                    break;
            }
        }
        newAdAndSubUnlockDialog.o = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = this.a;
        newAdAndSubUnlockDialog.r = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        xw5 xw5Var = newAdAndSubUnlockDialog.l;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        PlayletEntity playletEntity = newAdAndSubUnlockDialog.y().E;
        if (playletEntity != null) {
            playletEntity.setVip_status(1);
        }
        if (z3) {
            hta htaVar = newAdAndSubUnlockDialog.j;
            if (htaVar != null) {
                htaVar.invoke(Boolean.valueOf(!z));
            }
        } else {
            Context context = newAdAndSubUnlockDialog.getContext();
            if (context != null) {
                EpisodeEntity episodeEntity = newAdAndSubUnlockDialog.y().F;
                String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
                EpisodeEntity episodeEntity2 = newAdAndSubUnlockDialog.y().F;
                String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity3 = newAdAndSubUnlockDialog.y().F;
                Integer numValueOf = episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null;
                String value = PopPosition.IAA_SUB_PANEL.getValue();
                String str3 = newAdAndSubUnlockDialog.m;
                VipSkuDetail vipSkuDetail = newAdAndSubUnlockDialog.o;
                if (vipSkuDetail == null) {
                    vipSkuDetail = null;
                }
                t57.l(context, "chap_play_scene", "player", str, str2, numValueOf, value, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, newAdAndSubUnlockDialog.getChildFragmentManager(), new l17(0, newAdAndSubUnlockDialog, z));
            }
        }
        newAdAndSubUnlockDialog.o = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
