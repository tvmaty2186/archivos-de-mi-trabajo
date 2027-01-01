package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.SizeF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PermissionSwitch;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.dialog.bean.CommonCouponsBean;
import com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.CouponInfo;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallCheckDialogBean;
import com.newleaf.app.android.victor.hall.bean.HallDialogData;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedBack;
import com.newleaf.app.android.victor.hall.bean.RewardWebFloating;
import com.newleaf.app.android.victor.hall.bean.RewardWebFloatingInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountPopup;
import com.newleaf.app.android.victor.hall.bean.VipRewardCoinsInfo;
import com.newleaf.app.android.victor.hall.bean.WatchCouponBean;
import com.newleaf.app.android.victor.hall.discover.floating.RewardFloatingView;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment$dealDialogBean$1$2$2$1;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment$dealDialogBean$1$2$2$3;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.player.bean.IAPGiftActiveInfo;
import com.newleaf.app.android.victor.player.bean.IAPGiftCheckPop;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.VerticalRollingView;
import com.newleaf.app.android.victor.view.VerticalScrollSearchView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.RefreshWeb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xp2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverFirstChannelFragment b;

    public /* synthetic */ xp2(DiscoverFirstChannelFragment discoverFirstChannelFragment, int i2) {
        this.a = i2;
        this.b = discoverFirstChannelFragment;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0370 A[Catch: Exception -> 0x02b7, TryCatch #7 {Exception -> 0x02b7, blocks: (B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:96:0x02b2, B:100:0x02bb, B:102:0x02c9, B:104:0x02d1, B:105:0x02d8, B:107:0x02de, B:109:0x02ee, B:111:0x02f4, B:113:0x02fe, B:114:0x0305, B:116:0x030b, B:123:0x033e, B:125:0x0342, B:127:0x0358, B:129:0x035c, B:131:0x0363, B:133:0x0367, B:134:0x036a, B:135:0x0370, B:137:0x037a, B:138:0x037f), top: B:358:0x029e }] */
    /* JADX WARN: Code duplicated, block: B:137:0x037a A[Catch: Exception -> 0x02b7, TryCatch #7 {Exception -> 0x02b7, blocks: (B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:96:0x02b2, B:100:0x02bb, B:102:0x02c9, B:104:0x02d1, B:105:0x02d8, B:107:0x02de, B:109:0x02ee, B:111:0x02f4, B:113:0x02fe, B:114:0x0305, B:116:0x030b, B:123:0x033e, B:125:0x0342, B:127:0x0358, B:129:0x035c, B:131:0x0363, B:133:0x0367, B:134:0x036a, B:135:0x0370, B:137:0x037a, B:138:0x037f), top: B:358:0x029e }] */
    /* JADX WARN: Code duplicated, block: B:138:0x037f A[Catch: Exception -> 0x02b7, TRY_LEAVE, TryCatch #7 {Exception -> 0x02b7, blocks: (B:90:0x029e, B:92:0x02a4, B:94:0x02aa, B:96:0x02b2, B:100:0x02bb, B:102:0x02c9, B:104:0x02d1, B:105:0x02d8, B:107:0x02de, B:109:0x02ee, B:111:0x02f4, B:113:0x02fe, B:114:0x0305, B:116:0x030b, B:123:0x033e, B:125:0x0342, B:127:0x0358, B:129:0x035c, B:131:0x0363, B:133:0x0367, B:134:0x036a, B:135:0x0370, B:137:0x037a, B:138:0x037f), top: B:358:0x029e }] */
    /* JADX WARN: Code duplicated, block: B:254:0x05c3 A[Catch: Exception -> 0x049d, TryCatch #2 {Exception -> 0x049d, blocks: (B:197:0x0481, B:199:0x0488, B:201:0x048e, B:203:0x0496, B:209:0x04a1, B:211:0x04ab, B:213:0x04b1, B:215:0x04b5, B:220:0x04bf, B:222:0x04c5, B:225:0x04d0, B:227:0x04e0, B:229:0x04e6, B:231:0x04f5, B:233:0x050c, B:239:0x0520, B:241:0x0526, B:243:0x0538, B:245:0x054f, B:249:0x056f, B:253:0x0579, B:254:0x05c3, B:258:0x05d6, B:262:0x05e0, B:263:0x0629, B:265:0x062d, B:267:0x0656), top: B:348:0x0481 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:257:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:260:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:261:0x05df  */
    /* JADX WARN: Code duplicated, block: B:318:0x0749  */
    /* JADX WARN: Code duplicated, block: B:320:0x0751  */
    /* JADX WARN: Code duplicated, block: B:321:0x0770  */
    private final Object a(Object obj) {
        boolean z;
        PlayCompletedFeedBack.CompleteBook completedBook;
        boolean z2;
        boolean z3;
        int i2;
        UserInfo userInfoB;
        PermissionSwitch notificationPermission;
        long jCurrentTimeMillis;
        g58 g58Var;
        PermissionSwitch notificationPermission2;
        String str;
        Context context;
        String str2;
        String string;
        Object obj2;
        float f;
        List<RewardWebFloatingInfo> lists;
        JsonObject asJsonObject;
        FragmentActivity activity;
        DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1;
        DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2;
        UserInfo userInfoB2;
        Context context2;
        String string2;
        String string3;
        mr6 mr6Var;
        HallCheckDialogBean hallCheckDialogBean = (HallCheckDialogBean) obj;
        if (hallCheckDialogBean != null) {
            DiscoverFirstChannelFragment discoverFirstChannelFragment = this.b;
            w46 w46Var = (w46) discoverFirstChannelFragment.n.getValue();
            if (w46Var != null && (mr6Var = w46Var.g) != null) {
                mr6Var.setValue(hallCheckDialogBean);
            }
            ArrayList<HallDialogData> checkPopList = hallCheckDialogBean.getCheckPopList();
            int i3 = 0;
            if (checkPopList == null || checkPopList.size() != 0) {
                c cVar = c.a;
                ArrayList<HallDialogData> checkPopList2 = hallCheckDialogBean.getCheckPopList();
                int i4 = 1;
                String str3 = HallCheckDialogBean.TYPE_COMEBACK_INFO;
                if (checkPopList2 != null) {
                    int size = checkPopList2.size();
                    z = false;
                    int i5 = 0;
                    while (i5 < size) {
                        HallDialogData hallDialogData = checkPopList2.get(i5);
                        i5++;
                        if (Intrinsics.b(hallDialogData.getPopType(), HallCheckDialogBean.TYPE_COMEBACK_INFO)) {
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    l lVar = xxa.a;
                    if (!lVar.S()) {
                        Lazy lazy = s2b.a;
                        try {
                            s2b.k().c().t("comeback_gift_has_trigger_" + lVar.A());
                            s2b.k().c().t("comeback_strategy_scene_show_count_1_" + lVar.A());
                            s2b.k().c().t("comeback_strategy_scene_count_1_" + lVar.A());
                            s2b.k().c().t("comeback_strategy_scene_count_2_" + lVar.A());
                            s2b.k().c().t("comeback_strategy_scene_count_3_" + lVar.A());
                            s2b.k().c().t("comeback_checkpop_close_time_" + lVar.A());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                discoverFirstChannelFragment.l = false;
                ArrayList<HallDialogData> checkPopList3 = hallCheckDialogBean.getCheckPopList();
                if (checkPopList3 != null) {
                    int size2 = checkPopList3.size();
                    int i6 = 0;
                    z2 = false;
                    z3 = false;
                    completedBook = null;
                    while (i6 < size2) {
                        int i7 = i6 + 1;
                        HallDialogData hallDialogData2 = checkPopList3.get(i6);
                        String popType = hallDialogData2.getPopType();
                        if (popType != null) {
                            switch (popType.hashCode()) {
                                case -1270974096:
                                    str2 = str3;
                                    if (popType.equals(HallCheckDialogBean.TYPE_VIP_ENTRY_BANNER)) {
                                        z2 = hallDialogData2.getInfo() != null;
                                        Lazy lazy2 = o.a;
                                        o.a(hallDialogData2.getInfo());
                                        continue;
                                    }
                                    break;
                                case -917292862:
                                    str2 = str3;
                                    if (popType.equals(HallCheckDialogBean.TYPE_REWARD_ACTIVITY)) {
                                        try {
                                            if (hallDialogData2.isShow() != 1) {
                                                continue;
                                            } else if (hallDialogData2.getInfo() != null) {
                                                Gson gson = qc4.a;
                                                JsonObject info = hallDialogData2.getInfo();
                                                if (info == null || (string = info.toString()) == null) {
                                                    string = "";
                                                }
                                                RewardWebFloating rewardWebFloating = (RewardWebFloating) gson.fromJson(string, RewardWebFloating.class);
                                                List<RewardWebFloatingInfo> lists2 = rewardWebFloating != null ? rewardWebFloating.getLists() : null;
                                                if (lists2 != null && !lists2.isEmpty()) {
                                                    z3 = true;
                                                }
                                                RewardWebFloatingInfo rewardWebFloatingInfo = (rewardWebFloating == null || (lists = rewardWebFloating.getLists()) == null) ? null : (RewardWebFloatingInfo) CollectionsKt.R(0, lists);
                                                if (rewardWebFloatingInfo != null) {
                                                    g gVar = g.a;
                                                    int iG = g.g(rewardWebFloatingInfo.getH5Id());
                                                    if (rewardWebFloatingInfo.getCloseLimit() == 0 || iG <= rewardWebFloatingInfo.getCloseLimit()) {
                                                        ArrayList arrayList = ((e) discoverFirstChannelFragment.l()).v;
                                                        int size3 = arrayList.size();
                                                        int i8 = 0;
                                                        while (true) {
                                                            if (i8 >= size3) {
                                                                obj2 = null;
                                                                break;
                                                            }
                                                            obj2 = arrayList.get(i8);
                                                            i8++;
                                                            RewardWebFloatingInfo rewardWebFloatingInfo2 = (RewardWebFloatingInfo) obj2;
                                                            if (Intrinsics.b(rewardWebFloatingInfo2.getH5Id(), rewardWebFloatingInfo.getH5Id()) && Intrinsics.b(rewardWebFloatingInfo2.getVersion(), rewardWebFloatingInfo.getVersion())) {
                                                                break;
                                                            }
                                                        }
                                                        if (obj2 != null) {
                                                            RewardFloatingView rewardFloatingView = discoverFirstChannelFragment.k;
                                                            if (rewardFloatingView != null) {
                                                                NativeProtocol nativeProtocol = new NativeProtocol(null, 0, null, ToolBar.REFRESH, new RefreshWeb(d.u(gx.e(), "\n", "", false)), 7, null);
                                                                EarnRewardWebView earnRewardWebView = rewardFloatingView.D;
                                                                if (earnRewardWebView != null) {
                                                                    String json = qc4.a.toJson(nativeProtocol);
                                                                    json.getClass();
                                                                    earnRewardWebView.a(json);
                                                                }
                                                            }
                                                        } else {
                                                            Context context3 = discoverFirstChannelFragment.getContext();
                                                            if (context3 != null) {
                                                                ((e) discoverFirstChannelFragment.l()).v.add(rewardWebFloatingInfo);
                                                                float f2 = 8.0f;
                                                                if (discoverFirstChannelFragment.k == null) {
                                                                    DiscoverFirstChannelFragment$dealDialogBean$1$2$2$1 discoverFirstChannelFragment$dealDialogBean$1$2$2$1 = new DiscoverFirstChannelFragment$dealDialogBean$1$2$2$1(context3, null, 6, 0);
                                                                    if (rewardWebFloatingInfo.getShowClose() == 1) {
                                                                        f2 = 0.0f;
                                                                    }
                                                                    if (rewardWebFloatingInfo.getShowClose() == 1) {
                                                                        f = 20.0f;
                                                                    } else {
                                                                        f = 0.0f;
                                                                    }
                                                                    SizeF sizeF = new SizeF(f2, f);
                                                                    ViewGroup.LayoutParams layoutParams = discoverFirstChannelFragment$dealDialogBean$1$2$2$1.getLayoutParams();
                                                                    layoutParams.width = z69.a(rewardWebFloatingInfo.getWidth() + sizeF.getWidth());
                                                                    layoutParams.height = z69.a(rewardWebFloatingInfo.getHeight() + sizeF.getHeight());
                                                                    discoverFirstChannelFragment$dealDialogBean$1$2$2$1.setLayoutParams(layoutParams);
                                                                    discoverFirstChannelFragment$dealDialogBean$1$2$2$1.setDataInfo(rewardWebFloatingInfo);
                                                                    discoverFirstChannelFragment.k = discoverFirstChannelFragment$dealDialogBean$1$2$2$1;
                                                                    ((yz3) discoverFirstChannelFragment.k()).q.addView(discoverFirstChannelFragment.k, ((yz3) discoverFirstChannelFragment.k()).q.getChildCount());
                                                                } else {
                                                                    ConstraintLayout constraintLayout = ((yz3) discoverFirstChannelFragment.k()).q;
                                                                    constraintLayout.getClass();
                                                                    RewardFloatingView rewardFloatingView2 = discoverFirstChannelFragment.k;
                                                                    rewardFloatingView2.getClass();
                                                                    if (constraintLayout.indexOfChild(rewardFloatingView2) == -1) {
                                                                        DiscoverFirstChannelFragment$dealDialogBean$1$2$2$1 discoverFirstChannelFragment$dealDialogBean$1$2$2$2 = new DiscoverFirstChannelFragment$dealDialogBean$1$2$2$1(context3, null, 6, 0);
                                                                        if (rewardWebFloatingInfo.getShowClose() == 1) {
                                                                            f2 = 0.0f;
                                                                        }
                                                                        if (rewardWebFloatingInfo.getShowClose() == 1) {
                                                                            f = 20.0f;
                                                                        } else {
                                                                            f = 0.0f;
                                                                        }
                                                                        SizeF sizeF2 = new SizeF(f2, f);
                                                                        ViewGroup.LayoutParams layoutParams2 = discoverFirstChannelFragment$dealDialogBean$1$2$2$2.getLayoutParams();
                                                                        layoutParams2.width = z69.a(rewardWebFloatingInfo.getWidth() + sizeF2.getWidth());
                                                                        layoutParams2.height = z69.a(rewardWebFloatingInfo.getHeight() + sizeF2.getHeight());
                                                                        discoverFirstChannelFragment$dealDialogBean$1$2$2$2.setLayoutParams(layoutParams2);
                                                                        discoverFirstChannelFragment$dealDialogBean$1$2$2$2.setDataInfo(rewardWebFloatingInfo);
                                                                        discoverFirstChannelFragment.k = discoverFirstChannelFragment$dealDialogBean$1$2$2$2;
                                                                        ((yz3) discoverFirstChannelFragment.k()).q.addView(discoverFirstChannelFragment.k, ((yz3) discoverFirstChannelFragment.k()).q.getChildCount());
                                                                    } else {
                                                                        ((yz3) discoverFirstChannelFragment.k()).q.removeView(discoverFirstChannelFragment.k);
                                                                        DiscoverFirstChannelFragment$dealDialogBean$1$2$2$3 discoverFirstChannelFragment$dealDialogBean$1$2$2$3 = new DiscoverFirstChannelFragment$dealDialogBean$1$2$2$3(context3, null, 6, 0);
                                                                        if (rewardWebFloatingInfo.getShowClose() != 1) {
                                                                            f2 = 0.0f;
                                                                        }
                                                                        SizeF sizeF3 = new SizeF(f2, rewardWebFloatingInfo.getShowClose() == 1 ? 20.0f : 0.0f);
                                                                        ViewGroup.LayoutParams layoutParams3 = discoverFirstChannelFragment$dealDialogBean$1$2$2$3.getLayoutParams();
                                                                        layoutParams3.width = z69.a(rewardWebFloatingInfo.getWidth() + sizeF3.getWidth());
                                                                        layoutParams3.height = z69.a(rewardWebFloatingInfo.getHeight() + sizeF3.getHeight());
                                                                        discoverFirstChannelFragment$dealDialogBean$1$2$2$3.setLayoutParams(layoutParams3);
                                                                        discoverFirstChannelFragment$dealDialogBean$1$2$2$3.setDataInfo(rewardWebFloatingInfo);
                                                                        discoverFirstChannelFragment.k = discoverFirstChannelFragment$dealDialogBean$1$2$2$3;
                                                                        ((yz3) discoverFirstChannelFragment.k()).q.addView(discoverFirstChannelFragment.k, ((yz3) discoverFirstChannelFragment.k()).q.getChildCount());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e2) {
                                            yz0.p("大厅H5活动数据异常，exception=", e2);
                                        }
                                    }
                                    break;
                                case -609906197:
                                    if (popType.equals(str3)) {
                                        c cVar2 = c.a;
                                        ReportBean reportBean = (ReportBean) discoverFirstChannelFragment.r.getValue();
                                        ConstraintLayout constraintLayout2 = ((yz3) discoverFirstChannelFragment.k()).q;
                                        constraintLayout2.getClass();
                                        mr6 mr6Var2 = c.f2142h;
                                        reportBean.getClass();
                                        try {
                                            if (k.k.q()) {
                                                rv.S("ComebackTimeDiscountManager", "--showComebackTimeDiscountView skipped: uac free privilege active --");
                                                break;
                                            } else if (hallDialogData2.isShow() == 1 && hallDialogData2.getInfo() != null) {
                                                Gson gson2 = qc4.a;
                                                JsonObject info2 = hallDialogData2.getInfo();
                                                ComebackInfo comebackInfo = (ComebackInfo) gson2.fromJson((info2 == null || (asJsonObject = info2.getAsJsonObject(str3)) == null) ? null : asJsonObject.toString(), ComebackInfo.class);
                                                if (comebackInfo != null) {
                                                    List<VipSkuDetail> vip_list = comebackInfo.getVip_list();
                                                    if ((vip_list != null ? vip_list.size() : 0) <= 0) {
                                                        List<SkuDetail> iap_list = comebackInfo.getIap_list();
                                                        if ((iap_list != null ? iap_list.size() : 0) > 0) {
                                                        }
                                                    }
                                                    if (!c.a(1)) {
                                                        str2 = str3;
                                                        mr6Var2.setValue(comebackInfo);
                                                        comebackInfo.setResponseTime(System.currentTimeMillis());
                                                        c.j(discoverFirstChannelFragment, comebackInfo, constraintLayout2);
                                                    } else {
                                                        mr6Var2.setValue(comebackInfo);
                                                        str2 = str3;
                                                        try {
                                                            comebackInfo.setResponseTime(System.currentTimeMillis());
                                                            c.i(discoverFirstChannelFragment, reportBean, constraintLayout2);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            e.printStackTrace();
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            str2 = str3;
                                        }
                                    }
                                    break;
                                case -451107402:
                                    if (popType.equals(HallCheckDialogBean.TYPE_VIP_REWARD_COINS) && (activity = discoverFirstChannelFragment.getActivity()) != null) {
                                        int i9 = lhb.n;
                                        JsonObject info3 = hallDialogData2.getInfo();
                                        if (info3 != null) {
                                            try {
                                                VipRewardCoinsInfo vipRewardCoinsInfo = (VipRewardCoinsInfo) qc4.a.fromJson(info3.toString(), VipRewardCoinsInfo.class);
                                                if (vipRewardCoinsInfo != null) {
                                                    lhb lhbVar = new lhb(activity, vipRewardCoinsInfo);
                                                    HashMap map = nk2.a;
                                                    nk2.a(TabType.HOME).a(lhbVar);
                                                }
                                            } catch (Exception unused) {
                                            }
                                        }
                                    }
                                    break;
                                case -217758888:
                                    if (popType.equals(HallCheckDialogBean.TYPE_LIMIT_DISCOUNT)) {
                                        try {
                                            if (hallDialogData2.isShow() == i4 && hallDialogData2.getInfo() != null) {
                                                Gson gson3 = qc4.a;
                                                JsonObject info4 = hallDialogData2.getInfo();
                                                VipLimitTimeDiscountPopup vipLimitTimeDiscountPopup = (VipLimitTimeDiscountPopup) gson3.fromJson(info4 != null ? info4.toString() : null, VipLimitTimeDiscountPopup.class);
                                                if (vipLimitTimeDiscountPopup.getVipLimitTimePopup() != null && (userInfoB2 = xxa.a.B()) != null) {
                                                    userInfoB2.setVipLimitTimePopup(vipLimitTimeDiscountPopup.getVipLimitTimePopup());
                                                }
                                                VipLimitTimeDiscountInfo popupInfo = vipLimitTimeDiscountPopup.getPopupInfo();
                                                if (popupInfo != null) {
                                                    popupInfo.setResponseTime(System.currentTimeMillis());
                                                    discoverFirstChannelFragment.v(popupInfo);
                                                    String abtKey = popupInfo.getAbtKey();
                                                    if (abtKey != null && abtKey.length() > 0) {
                                                        p pVar = p.a;
                                                        if (p.g(VipLimitTimeDiscountManager$DialogShowScene.DISCOVER)) {
                                                            p.B(popupInfo.getAbtKey());
                                                        }
                                                    }
                                                    if (popupInfo.getPopConfig() == null) {
                                                        if (igb.d.a(VipLimitTimeDiscountManager$DialogShowScene.DISCOVER)) {
                                                            discoverFirstChannelFragment.L(popupInfo);
                                                        } else {
                                                            discoverFirstChannelFragment.l = true;
                                                        }
                                                        break;
                                                    } else {
                                                        p pVar2 = p.a;
                                                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                                                        int trigger_count = popupInfo.getPopConfig().getTrigger_count();
                                                        vipLimitTimeDiscountManager$DialogShowScene.getClass();
                                                        try {
                                                            VipLimitTimePopupConfig vipLimitTimePopupConfigG = xxa.a.G();
                                                            if (vipLimitTimePopupConfigG != null && p.o(new VipLimitTimeDiscountManager$DialogShowScene[]{vipLimitTimeDiscountManager$DialogShowScene}, vipLimitTimePopupConfigG.getTriggerScene()) && p.c(vipLimitTimePopupConfigG.getTriggerFrequency(), trigger_count, vipLimitTimePopupConfigG.getConfigId())) {
                                                                if (discoverFirstChannelFragment.m != null) {
                                                                    ConstraintLayout constraintLayout3 = ((yz3) discoverFirstChannelFragment.k()).q;
                                                                    constraintLayout3.getClass();
                                                                    DiscoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$3 = discoverFirstChannelFragment.m;
                                                                    discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$3.getClass();
                                                                    if (constraintLayout3.indexOfChild(discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$3) != -1 && (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1 = discoverFirstChannelFragment.m) != null && goa.k(discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$1) && (discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2 = discoverFirstChannelFragment.m) != null) {
                                                                        discoverFirstChannelFragment$showVipLimitTimeDiscountFloatView$1$1$2.setVisibility(8);
                                                                    }
                                                                }
                                                                discoverFirstChannelFragment.K(popupInfo, true);
                                                            } else if (igb.d.a(VipLimitTimeDiscountManager$DialogShowScene.DISCOVER)) {
                                                                discoverFirstChannelFragment.L(popupInfo);
                                                            } else {
                                                                discoverFirstChannelFragment.l = true;
                                                            }
                                                            break;
                                                        } catch (Exception unused2) {
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e5.printStackTrace();
                                            break;
                                        }
                                    }
                                    break;
                                case 392786389:
                                    if (popType.equals(HallCheckDialogBean.TYPE_WATCHCOUPON) && (context2 = discoverFirstChannelFragment.getContext()) != null) {
                                        Gson gson4 = qc4.a;
                                        JsonObject info5 = hallDialogData2.getInfo();
                                        WatchCouponBean watchCouponBean = (WatchCouponBean) gson4.fromJson(info5 != null ? info5.toString() : null, WatchCouponBean.class);
                                        if (hallDialogData2.isShow() == i4) {
                                            if ((watchCouponBean != null ? watchCouponBean.getCouponInfo() : null) != null) {
                                                CouponInfo couponInfo = watchCouponBean.getCouponInfo();
                                                CommonCouponsBean commonCouponsBean = new CommonCouponsBean(couponInfo.getBook_id(), couponInfo.getBook_type(), 0L, couponInfo.getBook_pic(), couponInfo.getBook_title(), couponInfo.getCouponExpDays(), 0L, couponInfo.getPreDayCoupons());
                                                commonCouponsBean.setStart_play(couponInfo.getStart_play());
                                                th1 th1Var = new th1(context2, commonCouponsBean, i4, "1");
                                                HashMap map2 = nk2.a;
                                                nk2.a(TabType.HOME).a(th1Var);
                                                com.newleaf.app.android.victor.report.kissreport.c.W(lt8.a, "main_scene", "discover", watchCouponBean.getCouponInfo().getBook_id(), "", Integer.valueOf(i3), "movie_ticket", watchCouponBean.getCouponInfo().getCouponExpDays(), watchCouponBean.getCouponInfo().getPreDayCoupons(), "free_gift_get", "daily_coupons_popup", null, null, 0, null, 0, 31744);
                                            }
                                        }
                                    }
                                    break;
                                case 1581287336:
                                    if (popType.equals(HallCheckDialogBean.TYPE_IAP_GIFT)) {
                                        try {
                                            Gson gson5 = qc4.a;
                                            JsonObject info6 = hallDialogData2.getInfo();
                                            if (info6 == null || (string2 = info6.toString()) == null) {
                                                string2 = "";
                                            }
                                            IAPGiftActiveInfo iap_gift = ((IAPGiftCheckPop) gson5.fromJson(string2, IAPGiftCheckPop.class)).getIap_gift();
                                            ls1 ls1Var = new ls1(8);
                                            iap_gift.getClass();
                                            if (!k.k.q()) {
                                                HashMap map3 = nk2.a;
                                                TabType tabType = TabType.HOME;
                                                if (!nk2.a(tabType).i(wq8.a(IAPGiftWebDialog.class))) {
                                                    b bVarA = nk2.a(tabType);
                                                    IAPGiftWebDialog iAPGiftWebDialogH = p57.h("discover", "main_scene", iap_gift, null, null, null, null, null, null);
                                                    iAPGiftWebDialogH.l = ls1Var;
                                                    bVarA.a(iAPGiftWebDialogH);
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e6.printStackTrace();
                                        }
                                    }
                                    break;
                                case 1945256508:
                                    if (popType.equals(HallCheckDialogBean.TYPE_PLAYCOMPLETEDFEEDBACK) && hallDialogData2.isShow() == i4) {
                                        Gson gson6 = qc4.a;
                                        JsonObject info7 = hallDialogData2.getInfo();
                                        if (info7 == null || (string3 = info7.toString()) == null) {
                                            string3 = "";
                                        }
                                        completedBook = ((PlayCompletedFeedBack) gson6.fromJson(string3, PlayCompletedFeedBack.class)).getCompletedBook();
                                    }
                                    break;
                            }
                            str2 = str3;
                        } else {
                            str2 = str3;
                        }
                        i6 = i7;
                        str3 = str2;
                        i3 = 0;
                        i4 = 1;
                    }
                } else {
                    completedBook = null;
                    z2 = false;
                    z3 = false;
                }
                if (completedBook != null && (context = discoverFirstChannelFragment.getContext()) != null) {
                    tj1 tj1Var = new tj1(context, completedBook);
                    HashMap map4 = nk2.a;
                    nk2.a(TabType.HOME).a(tj1Var);
                }
                Lazy lazy3 = s2b.a;
                try {
                    String strF = s2b.k().f("hall_enter_count_record", "");
                    i2 = (strF.length() == 0 || (str = (String) CollectionsKt.R(1, StringsKt__StringsKt.split$default(strF, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null))) == null) ? 0 : Integer.parseInt(str);
                } catch (Exception unused3) {
                }
                boolean z4 = true;
                if (i2 != 1) {
                    if (r87.a(new y87(discoverFirstChannelFragment.requireActivity()).b) || (userInfoB = xxa.a.B()) == null || (notificationPermission = userInfoB.getNotificationPermission()) == null) {
                        z4 = true;
                    } else {
                        z4 = true;
                        if (notificationPermission.getEnable()) {
                            g gVar2 = g.a;
                            g58 g58Var2 = g.b;
                            if (g58Var2 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            if (g58Var2.d(0L, "push_permission_dialog_time_interval").longValue() == 0) {
                                jCurrentTimeMillis = System.currentTimeMillis();
                                g58Var = g.b;
                                if (g58Var != null) {
                                    Intrinsics.h("preferences");
                                    throw null;
                                }
                                g58Var.i(jCurrentTimeMillis, "push_permission_dialog_time_interval");
                                FragmentActivity fragmentActivityRequireActivity = discoverFirstChannelFragment.requireActivity();
                                fragmentActivityRequireActivity.getClass();
                                yr2 yr2Var = new yr2(fragmentActivityRequireActivity);
                                nk2.d().a(yr2Var);
                                yr2Var.m = new zp2(discoverFirstChannelFragment, 3);
                            } else {
                                g58 g58Var3 = g.b;
                                if (g58Var3 == null) {
                                    Intrinsics.h("preferences");
                                    throw null;
                                }
                                int iA = ji1.a(g58Var3.d(0L, "push_permission_dialog_time_interval").longValue());
                                UserInfo userInfoB3 = l8c.m().B();
                                if (iA >= ((userInfoB3 == null || (notificationPermission2 = userInfoB3.getNotificationPermission()) == null) ? 0 : notificationPermission2.getPreTimes())) {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    g58Var = g.b;
                                    if (g58Var != null) {
                                        Intrinsics.h("preferences");
                                        throw null;
                                    }
                                    g58Var.i(jCurrentTimeMillis, "push_permission_dialog_time_interval");
                                    FragmentActivity fragmentActivityRequireActivity2 = discoverFirstChannelFragment.requireActivity();
                                    fragmentActivityRequireActivity2.getClass();
                                    yr2 yr2Var2 = new yr2(fragmentActivityRequireActivity2);
                                    nk2.d().a(yr2Var2);
                                    yr2Var2.m = new zp2(discoverFirstChannelFragment, 3);
                                }
                            }
                        }
                    }
                }
                if (!z3) {
                    discoverFirstChannelFragment.C();
                }
                if (!discoverFirstChannelFragment.l) {
                    p pVar3 = p.a;
                    if (p.m.getValue() == null) {
                        z4 = false;
                    }
                    if (!z4) {
                        discoverFirstChannelFragment.H(false);
                    }
                }
                if (!z2) {
                    ((yz3) discoverFirstChannelFragment.k()).u.q();
                    LiveEventBus.get(EventBusConfigKt.EVENT_REMOVE_VIP_ENTRY).post(Boolean.TRUE);
                }
            } else {
                discoverFirstChannelFragment.C();
                discoverFirstChannelFragment.H(false);
                c.a.g();
            }
            discoverFirstChannelFragment.w();
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LoadFailView loadFailViewX;
        LoadFailView loadFailViewX2;
        int i2;
        int i3 = this.a;
        float f = 0.0f;
        DiscoverFirstChannelFragment discoverFirstChannelFragment = this.b;
        switch (i3) {
            case 0:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    Collection collection = (Collection) ((e) discoverFirstChannelFragment.l()).r.getValue();
                    if ((collection == null || collection.isEmpty()) && (loadFailViewX2 = discoverFirstChannelFragment.x()) != null) {
                        loadFailViewX2.k();
                    }
                } else if (num != null && num.intValue() == 5) {
                    Collection collection2 = (Collection) ((e) discoverFirstChannelFragment.l()).r.getValue();
                    if (collection2 == null || collection2.isEmpty()) {
                        LoadFailView loadFailViewX3 = discoverFirstChannelFragment.x();
                        if (loadFailViewX3 != null) {
                            loadFailViewX3.i();
                        }
                    } else {
                        rea.g(R.string.network_exception_des);
                    }
                    discoverFirstChannelFragment.f2023i = false;
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num != null && num.intValue() == 2) {
                    if (discoverFirstChannelFragment.f2023i) {
                        discoverFirstChannelFragment.I();
                    }
                    discoverFirstChannelFragment.f2023i = false;
                    LoadFailView loadFailViewX4 = discoverFirstChannelFragment.x();
                    if (loadFailViewX4 != null) {
                        loadFailViewX4.f();
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                    dx0.a();
                } else if (num != null && num.intValue() == 4) {
                    Collection collection3 = (Collection) ((e) discoverFirstChannelFragment.l()).r.getValue();
                    if ((collection3 == null || collection3.isEmpty()) && (loadFailViewX = discoverFirstChannelFragment.x()) != null) {
                        loadFailViewX.h();
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else {
                    LoadFailView loadFailViewX5 = discoverFirstChannelFragment.x();
                    if (loadFailViewX5 != null) {
                        loadFailViewX5.f();
                    }
                }
                return Unit.a;
            case 1:
                return a(obj);
            case 2:
                if (((Boolean) obj).booleanValue()) {
                    discoverFirstChannelFragment.w();
                }
                return Unit.a;
            case 3:
                List list = (List) obj;
                if (list != null) {
                    VerticalScrollSearchView verticalScrollSearchView = ((yz3) discoverFirstChannelFragment.k()).u;
                    if (verticalScrollSearchView.s == null) {
                        verticalScrollSearchView.s = fdb.a(LayoutInflater.from(verticalScrollSearchView.getContext()), verticalScrollSearchView);
                        verticalScrollSearchView.r();
                    }
                    fdb fdbVar = verticalScrollSearchView.s;
                    if (fdbVar != null) {
                        ((VerticalRollingView) fdbVar.j).d(list, discoverFirstChannelFragment);
                    }
                    boolean zIsEmpty = list.isEmpty();
                    fdb fdbVar2 = verticalScrollSearchView.s;
                    if (zIsEmpty) {
                        if (fdbVar2 != null) {
                            fdbVar2.e.setVisibility(0);
                        }
                        fdb fdbVar3 = verticalScrollSearchView.s;
                        if (fdbVar3 != null) {
                            ((VerticalRollingView) fdbVar3.j).setVisibility(8);
                        }
                    } else {
                        if (fdbVar2 != null) {
                            fdbVar2.e.setVisibility(8);
                        }
                        fdb fdbVar4 = verticalScrollSearchView.s;
                        if (fdbVar4 != null) {
                            ((VerticalRollingView) fdbVar4.j).setVisibility(0);
                        }
                    }
                }
                return Unit.a;
            case 4:
                Direction direction = (Direction) obj;
                if (direction != null) {
                    List list2 = (List) ((e) discoverFirstChannelFragment.l()).r.getValue();
                    if ((list2 != null ? list2.size() : 0) <= 1) {
                        ConstraintLayout constraintLayout = ((yz3) discoverFirstChannelFragment.k()).x;
                        constraintLayout.getClass();
                        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                        if ((marginLayoutParams != null ? marginLayoutParams.topMargin : 0) != 0) {
                            int iB = discoverFirstChannelFragment.B();
                            discoverFirstChannelFragment.O(0.0f, iB);
                            discoverFirstChannelFragment.E(0.0f, iB);
                        }
                    } else {
                        int iB2 = discoverFirstChannelFragment.B();
                        ValueAnimator valueAnimator = discoverFirstChannelFragment.w;
                        if (valueAnimator != null) {
                            valueAnimator.removeAllListeners();
                        }
                        ValueAnimator valueAnimator2 = discoverFirstChannelFragment.w;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        int i4 = cq2.$EnumSwitchMapping$0[direction.ordinal()];
                        if (i4 != 1) {
                            if (i4 != 2) {
                                l2c.g();
                                return null;
                            }
                            f = 1.0f;
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(discoverFirstChannelFragment.x, f);
                        valueAnimatorOfFloat.setDuration(250L);
                        valueAnimatorOfFloat.addUpdateListener(new aq2(discoverFirstChannelFragment, iB2));
                        valueAnimatorOfFloat.addListener(new eq2(discoverFirstChannelFragment, f, iB2));
                        valueAnimatorOfFloat.start();
                        discoverFirstChannelFragment.w = valueAnimatorOfFloat;
                    }
                }
                return Unit.a;
            case 5:
                VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = (VipLimitTimeDiscountInfo) obj;
                if (vipLimitTimeDiscountInfo != null) {
                    discoverFirstChannelFragment.L(vipLimitTimeDiscountInfo);
                }
                return Unit.a;
            case 6:
                List list3 = (List) obj;
                if (discoverFirstChannelFragment.isAdded()) {
                    if (discoverFirstChannelFragment.F()) {
                        return Unit.a;
                    }
                    VerticalScrollSearchView verticalScrollSearchView2 = ((yz3) discoverFirstChannelFragment.k()).u;
                    verticalScrollSearchView2.getClass();
                    if (!goa.k(verticalScrollSearchView2)) {
                        VerticalScrollSearchView verticalScrollSearchView3 = ((yz3) discoverFirstChannelFragment.k()).u;
                        verticalScrollSearchView3.getClass();
                        verticalScrollSearchView3.setVisibility(0);
                    }
                    if (list3.size() == 1) {
                        discoverFirstChannelFragment.z().setVisibility(8);
                    } else {
                        discoverFirstChannelFragment.z().setVisibility(0);
                    }
                    if (((e) discoverFirstChannelFragment.l()).w.getValue() == Direction.DOWN) {
                        ((e) discoverFirstChannelFragment.l()).w.postValue(Direction.UP);
                    }
                    ((yz3) discoverFirstChannelFragment.k()).x.setAlpha(1.0f);
                    ((yz3) discoverFirstChannelFragment.k()).x.setTranslationY(0.0f);
                    ((yz3) discoverFirstChannelFragment.k()).z.setAdapter(new bq2(discoverFirstChannelFragment, list3));
                    ((yz3) discoverFirstChannelFragment.k()).z.setOffscreenPageLimit(2);
                    XSlidingTabLayout3 xSlidingTabLayout3Z = discoverFirstChannelFragment.z();
                    xSlidingTabLayout3Z.e = 0;
                    xSlidingTabLayout3Z.f = 0;
                    ArrayList arrayList = xSlidingTabLayout3Z.c;
                    arrayList.clear();
                    arrayList.addAll(list3);
                    xSlidingTabLayout3Z.d();
                    if (list3.size() > 1) {
                        ((yz3) discoverFirstChannelFragment.k()).z.d(1, false);
                    }
                    if (ofa.g == -1) {
                        i2 = 0;
                    } else {
                        Iterator it = list3.iterator();
                        i2 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                int i5 = i2 + 1;
                                if (i2 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                HallChannelDetail hallChannelDetail = (HallChannelDetail) next;
                                if (hallChannelDetail.getTab_id() == ofa.g) {
                                    ArrayList<HallSecondChannelDetail> sonList = hallChannelDetail.getSonList();
                                    if (sonList != null) {
                                        int size = sonList.size();
                                        int i6 = 0;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= size) {
                                                break;
                                            }
                                            HallSecondChannelDetail hallSecondChannelDetail = sonList.get(i7);
                                            i7++;
                                            int i8 = i6 + 1;
                                            if (i6 < 0) {
                                                cd1.n();
                                                throw null;
                                            }
                                            if (Intrinsics.b(hallSecondChannelDetail.getSecondChannelId(), ofa.f3803h)) {
                                                ofa.f3804i = new Pair(Integer.valueOf(ofa.g), Integer.valueOf(i6));
                                            }
                                            i6 = i8;
                                        }
                                    }
                                    ofa.g = -1;
                                    break;
                                }
                                i2 = i5;
                            } else {
                                ofa.g = -1;
                                i2 = 0;
                            }
                        }
                    }
                    ((yz3) discoverFirstChannelFragment.k()).z.d(i2, false);
                }
                return Unit.a;
            case 7:
                ((v69) obj).getClass();
                qy6 qy6Var = discoverFirstChannelFragment.t;
                if (qy6Var != null) {
                    qy6Var.h();
                }
                return Unit.a;
            default:
                String str = (String) obj;
                XSlidingTabLayout3 xSlidingTabLayout3Z2 = discoverFirstChannelFragment.z();
                LinearLayout linearLayout = xSlidingTabLayout3Z2.d;
                if (str != null && str.length() != 0) {
                    if ((linearLayout != null ? linearLayout.getChildCount() : 0) > 0) {
                        ArrayList arrayList2 = xSlidingTabLayout3Z2.c;
                        int size2 = arrayList2.size();
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size2) {
                                break;
                            }
                            Object obj2 = arrayList2.get(i10);
                            i10++;
                            int i11 = i9 + 1;
                            if (i9 < 0) {
                                cd1.n();
                                throw null;
                            }
                            iq4 iq4Var = (iq4) obj2;
                            if (Intrinsics.b(iq4Var.getDisplayRedPointTabMark(), str)) {
                                iq4Var.setDisplayRedPoint(false);
                                View childAt = linearLayout.getChildAt(i9);
                                View viewFindViewById = childAt != null ? childAt.findViewById(R.id.iv_red_point) : null;
                                if (viewFindViewById != null) {
                                    viewFindViewById.setVisibility(8);
                                }
                            }
                            i9 = i11;
                        }
                    }
                }
                return Unit.a;
        }
    }
}
