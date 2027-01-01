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
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u47 implements nc8 {
    public final /* synthetic */ NewRechargeDialog a;

    public u47(NewRechargeDialog newRechargeDialog) {
        this.a = newRechargeDialog;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0236  */
    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        String book_id;
        String chapter_id;
        String t_book_id;
        NewRechargeDialog newRechargeDialog = this.a;
        if (newRechargeDialog.getContext() != null) {
            switch (i2) {
                case 102:
                    FragmentActivity activity = newRechargeDialog.getActivity();
                    if (activity != null) {
                        if (newRechargeDialog.m != 13) {
                            rea.h(activity, R.string.pay_cancel);
                        } else {
                            SkuDetail skuDetail = newRechargeDialog.p;
                            if (!(skuDetail instanceof VipSkuDetail)) {
                                rea.h(activity, R.string.pay_cancel);
                            } else {
                                VipSkuDetail vipSkuDetail = (VipSkuDetail) skuDetail;
                                FragmentActivity activity2 = newRechargeDialog.getActivity();
                                if (activity2 != null) {
                                    if (!(activity2 instanceof AppCompatActivity)) {
                                        rea.h(activity2, R.string.pay_cancel);
                                    } else {
                                        ReportBean reportBean = new ReportBean();
                                        EpisodeEntity episodeEntity = newRechargeDialog.A().F;
                                        String str2 = "";
                                        if (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) {
                                            book_id = "";
                                        }
                                        reportBean.setBookId(book_id);
                                        EpisodeEntity episodeEntity2 = newRechargeDialog.A().F;
                                        if (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
                                            chapter_id = "";
                                        }
                                        reportBean.setChapterId(chapter_id);
                                        EpisodeEntity episodeEntity3 = newRechargeDialog.A().F;
                                        reportBean.setChapterOrderId(Integer.valueOf(episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0));
                                        EpisodeEntity episodeEntity4 = newRechargeDialog.A().F;
                                        if (episodeEntity4 != null && (t_book_id = episodeEntity4.getT_book_id()) != null) {
                                            str2 = t_book_id;
                                        }
                                        reportBean.setTBookId(str2);
                                        reportBean.setPlayTraceId(newRechargeDialog.A().R0);
                                        reportBean.setReportInfo(newRechargeDialog.A().x1);
                                        reportBean.setPageName("player");
                                        reportBean.setSceneName("chap_play_scene");
                                        reportBean.setPopPosition(PopPosition.PLAYER.getValue());
                                        reportBean.setUnlockFlow(Integer.valueOf(newRechargeDialog.A().l1.getUnlock_flow()));
                                        reportBean.setPayMode(Integer.valueOf(newRechargeDialog.A().l1.getPay_mode()));
                                        EpisodeEntity episodeEntity5 = newRechargeDialog.A().F;
                                        EnterStoreBookData enterStoreBookData = episodeEntity5 != null ? new EnterStoreBookData(episodeEntity5.getBook_id(), episodeEntity5.getT_book_id(), episodeEntity5.getChapter_id(), episodeEntity5.getSerial_number()) : null;
                                        p pVar = p.a;
                                        int vip_type = vipSkuDetail.getVip_type();
                                        a15 a15Var = new a15(activity2, 3);
                                        int i3 = 11;
                                        ee1 ee1Var = new ee1(i3, newRechargeDialog, activity2);
                                        h hVarA = newRechargeDialog.A();
                                        p.s(vip_type, new wj1(108, b.a(hVarA, hVarA.F), new q47(newRechargeDialog, i3)), (AppCompatActivity) activity2, reportBean, enterStoreBookData, a15Var, new q47(newRechargeDialog, 12), ee1Var);
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 103:
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("chap_play_scene");
                    purchaseFailReportInfo.setPageName("player");
                    EpisodeEntity episodeEntity6 = newRechargeDialog.A().F;
                    purchaseFailReportInfo.setBookId(episodeEntity6 != null ? episodeEntity6.getBook_id() : null);
                    EpisodeEntity episodeEntity7 = newRechargeDialog.A().F;
                    purchaseFailReportInfo.setChapterId(episodeEntity7 != null ? episodeEntity7.getChapter_id() : null);
                    EpisodeEntity episodeEntity8 = newRechargeDialog.A().F;
                    purchaseFailReportInfo.setChapterOrderId(episodeEntity8 != null ? Integer.valueOf(episodeEntity8.getSerial_number()) : null);
                    purchaseFailReportInfo.setSkuPayType(newRechargeDialog.m);
                    FragmentActivity fragmentActivityRequireActivity = newRechargeDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    new oc2(fragmentActivityRequireActivity, purchaseFailReportInfo, webPayConfig, num, (u47) newRechargeDialog.C.getValue()).s();
                    break;
                case 105:
                    Context contextRequireContext = newRechargeDialog.requireContext();
                    contextRequireContext.getClass();
                    EpisodeEntity episodeEntity9 = newRechargeDialog.A().F;
                    String book_id2 = episodeEntity9 != null ? episodeEntity9.getBook_id() : null;
                    EpisodeEntity episodeEntity10 = newRechargeDialog.A().F;
                    String chapter_id2 = episodeEntity10 != null ? episodeEntity10.getChapter_id() : null;
                    EpisodeEntity episodeEntity11 = newRechargeDialog.A().F;
                    new sc8(contextRequireContext, "chap_play_scene", "player", book_id2, chapter_id2, episodeEntity11 != null ? Integer.valueOf(episodeEntity11.getSerial_number()) : null, (Function0) null, 192).show();
                    break;
                case 106:
                    break;
                case 108:
                    FragmentActivity fragmentActivityRequireActivity2 = newRechargeDialog.requireActivity();
                    fragmentActivityRequireActivity2.getClass();
                    EpisodeEntity episodeEntity12 = newRechargeDialog.A().F;
                    String book_id3 = episodeEntity12 != null ? episodeEntity12.getBook_id() : null;
                    EpisodeEntity episodeEntity13 = newRechargeDialog.A().F;
                    String chapter_id3 = episodeEntity13 != null ? episodeEntity13.getChapter_id() : null;
                    EpisodeEntity episodeEntity14 = newRechargeDialog.A().F;
                    a.a(fragmentActivityRequireActivity2, "chap_play_scene", "player", book_id3, chapter_id3, episodeEntity14 != null ? Integer.valueOf(episodeEntity14.getSerial_number()) : null, str, new q47(newRechargeDialog, 14), null, null, 768);
                    break;
            }
        }
        newRechargeDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        NewRechargeDialog newRechargeDialog = this.a;
        int i6 = 1;
        newRechargeDialog.n = true;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        if (z3) {
            NewRechargeDialog.y(newRechargeDialog, !z);
        } else if (newRechargeDialog.m == 13) {
            PlayletEntity playletEntity = newRechargeDialog.A().E;
            if (playletEntity != null) {
                playletEntity.setVip_status(1);
            }
            Context context = newRechargeDialog.getContext();
            if (context != null) {
                EpisodeEntity episodeEntity = newRechargeDialog.A().F;
                String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
                EpisodeEntity episodeEntity2 = newRechargeDialog.A().F;
                String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity3 = newRechargeDialog.A().F;
                Integer numValueOf = episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null;
                String value = PopPosition.FAST_PAY.getValue();
                String str3 = newRechargeDialog.f2213h;
                SkuDetail skuDetail = newRechargeDialog.p;
                VipSkuDetail vipSkuDetail = skuDetail instanceof VipSkuDetail ? (VipSkuDetail) skuDetail : null;
                t57.l(context, "chap_play_scene", "player", str, str2, numValueOf, value, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, newRechargeDialog.getChildFragmentManager(), new l17(i6, newRechargeDialog, z));
            }
            newRechargeDialog.A().z();
        } else {
            SkuDetail skuDetail2 = newRechargeDialog.p;
            if (skuDetail2 == null || skuDetail2.getType() != 19) {
                NewRechargeDialog.y(newRechargeDialog, !z);
            } else {
                FragmentActivity activity = newRechargeDialog.getActivity();
                if (activity != null) {
                    AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                    xw5 xw5Var = new xw5(activity);
                    gn4 gn4Var = new gn4(newRechargeDialog.A(), null, 2);
                    SkuDetail skuDetail3 = newRechargeDialog.p;
                    skuDetail3.getClass();
                    com.newleaf.app.android.victor.manager.a.g(appCompatActivity, xw5Var, gn4Var, skuDetail3.getGid(), new t47(newRechargeDialog, 5));
                } else {
                    NewRechargeDialog.y(newRechargeDialog, false);
                }
            }
        }
        newRechargeDialog.p = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
