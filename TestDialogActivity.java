package com.newleaf.app.android.victor.dialog;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.RadioGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.CatalogOpenType;
import com.crazymaple.reelshort.common.dialog.BookIntroductionDialog;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.crazymaple.reelshort.novel.unlock.NovelWatchAdDialog;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.AccountBannedInfo;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.bean.NegativeFeedBackInfo;
import com.newleaf.app.android.victor.bean.NewVipBenefitsDesc;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.bean.OwnedUserInfo;
import com.newleaf.app.android.victor.bean.PayWays;
import com.newleaf.app.android.victor.bean.PurchaseItem;
import com.newleaf.app.android.victor.bean.SimpleBookInfo;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.SubScribeSuccessRewardInfo;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipBenefit;
import com.newleaf.app.android.victor.bean.VipBenefitsList;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.CloseVotePopup;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.VoteExpiredPopup;
import com.newleaf.app.android.victor.common.vote.VoteRuleDialog;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.dialog.bean.CommonCouponsBean;
import com.newleaf.app.android.victor.dialog.web.ComebackWebDialog;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedBack;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedbackCouponsBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.bean.VipRewardCoinsInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog;
import com.newleaf.app.android.victor.login.email.v2.BindEmailActivityV3;
import com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity;
import com.newleaf.app.android.victor.login.email.v2.EmailSuccessActivity;
import com.newleaf.app.android.victor.login.email.v2.EnterEmailActivity;
import com.newleaf.app.android.victor.login.phone.dialog.BindPhoneErrorDialog$State;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodV2Dialog;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.bean.AdUnlockGuidePopBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.player.bean.CoinsExperience;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.IAPGiftActiveInfo;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.bean.RetainRewardBean;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.bean.UnlockPanelBean;
import com.newleaf.app.android.victor.player.bean.VipSneakPeekBean;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import com.newleaf.app.android.victor.player.dialog.ContinueToWatchTopHintDialog;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.player.dialog.PlayerAudioDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerQualityDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedLandDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedRateDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitPlayRetainDialog;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewWatchAdDialog;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ar5;
import defpackage.b06;
import defpackage.b5;
import defpackage.bbb;
import defpackage.cd1;
import defpackage.cgb;
import defpackage.cw1;
import defpackage.du4;
import defpackage.dv9;
import defpackage.ebb;
import defpackage.ejb;
import defpackage.ek2;
import defpackage.fea;
import defpackage.gc1;
import defpackage.goa;
import defpackage.gx8;
import defpackage.hw6;
import defpackage.i7a;
import defpackage.ic0;
import defpackage.ic8;
import defpackage.it8;
import defpackage.iw6;
import defpackage.iy4;
import defpackage.k53;
import defpackage.kc8;
import defpackage.ki1;
import defpackage.kk9;
import defpackage.kl4;
import defpackage.l8c;
import defpackage.lc8;
import defpackage.lhb;
import defpackage.ll4;
import defpackage.lm4;
import defpackage.mf9;
import defpackage.mjb;
import defpackage.mq5;
import defpackage.n39;
import defpackage.n67;
import defpackage.nba;
import defpackage.nc1;
import defpackage.o17;
import defpackage.p57;
import defpackage.p8a;
import defpackage.ph6;
import defpackage.pm0;
import defpackage.q8a;
import defpackage.qc4;
import defpackage.qd3;
import defpackage.qhc;
import defpackage.r8a;
import defpackage.ra;
import defpackage.rm0;
import defpackage.rq;
import defpackage.rz9;
import defpackage.s57;
import defpackage.s8a;
import defpackage.sc8;
import defpackage.t31;
import defpackage.t57;
import defpackage.th1;
import defpackage.tj1;
import defpackage.u8b;
import defpackage.un8;
import defpackage.v8a;
import defpackage.ve3;
import defpackage.vj1;
import defpackage.w17;
import defpackage.w42;
import defpackage.w46;
import defpackage.w71;
import defpackage.wm1;
import defpackage.wq8;
import defpackage.x42;
import defpackage.x71;
import defpackage.xm1;
import defpackage.xw3;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yi1;
import defpackage.yl9;
import defpackage.yr2;
import defpackage.yz0;
import defpackage.yzb;
import defpackage.z15;
import defpackage.zab;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/TestDialogActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lra;", "<init>", "()V", "v8a", "ic0", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TestDialogActivity extends BaseActivity<ra> {
    public static final /* synthetic */ int O = 0;
    public final zab E;
    public final zab F;
    public final zab G;
    public final zab H;
    public final zab I;
    public final zab J;
    public final zab K;
    public WebFragment2 L;
    public RewardGuideDialog M;
    public final List N;

    public TestDialogActivity() {
        super(true);
        final Function0 function0 = null;
        this.E = new zab(wq8.a(com.newleaf.app.android.victor.player.view.h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.F = new zab(wq8.a(com.newleaf.app.android.victor.interackPlayer.viewmodel.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        };
        wq8.a(com.newleaf.app.android.victor.login.a.class);
        new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        };
        new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        };
        this.G = new zab(wq8.a(w46.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.H = new zab(wq8.a(com.newleaf.app.android.victor.common.vote.v2.c.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$14
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$13
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$15
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.I = new zab(wq8.a(com.crazymaple.reelshort.novel.read.activity.c.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$18
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.J = new zab(wq8.a(com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$20
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$19
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$21
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.K = new zab(wq8.a(com.newleaf.app.android.victor.common.vote.v2.d.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$23
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ebb invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$22
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final bbb invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.dialog.TestDialogActivity$special$$inlined$viewModels$default$24
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.N = cd1.i(new v8a(1, "AccountBannedDialog", "账号封禁弹窗，显示封禁原因和反馈入口", "BaseManageDialog", "账号相关"), new v8a(2, "BindEmailDialog", "付费后绑定邮箱弹窗，引导用户绑定邮箱获取奖励", "BaseVMDialogFragment", "账号相关"), new v8a(3, "BindingLoginDialog", "登录绑定弹窗，用于账号绑定操作", "BaseDialog", "账号相关"), new v8a(4, "ChooseUidDialog", "选择UID弹窗，支付成功后登录引导选择账号", "BaseBottomDialog", "账号相关"), new v8a(6, "PurchaseFailedDialog", "支付失败弹框，显示失败原因和客服入口", "BaseDialog", "购买相关"), new v8a(7, "PurchaseFailedTypeDialog", "支付失败类型弹框，分类显示不同失败原因", "BaseDialog", "购买相关"), new v8a(8, "PurchaseTipDialog", "支付挂起/重复购买提示弹窗", "BaseDialog", "购买相关"), new v8a(9, "ConfirmDialog", "确认/取消通用弹窗，用于二次确认操作", "BaseDialog", "通用弹框"), new v8a(11, "SingleContentDialog", "单内容弹窗", "BaseDialog", "通用弹框"), new v8a(12, "ToastDialog", "Toast样式弹窗", "BaseToastVMDialogFragment", "通用弹框"), new v8a(13, "LoadingDialog", "加载中弹窗", "BaseDialog", "通用弹框"), new v8a(14, "NewCommonDialog", "新样式通用弹框", "BaseDialog", "通用弹框"), new v8a(15, "SubscribeSuccessDialog", "订阅成功弹框，展示订阅成功和权益列表", "BaseBottomDialog", "订阅相关"), new v8a(18, "SubscribeInterestTransferDialog", "订阅权益迁移弹框", "BaseDialog", "订阅相关"), new v8a(19, "SubscribeVipDialog", "订阅VIP弹窗", "BaseBottomDialog", "订阅相关"), new v8a(21, "NoticeSubscribeDialog", "预告订阅弹窗", "BaseDialog", "订阅相关"), new v8a(23, "CompensationDialog", "补偿弹窗，发放金币/观影券等补偿", "BaseManageDialog", "奖励相关"), new v8a(24, "RewardGuideDialog", "福利页引导弹窗，引导用户进入福利页", "BaseVMDialogFragment", "奖励相关"), new v8a(25, "LoginRewardDialog", "登录奖励弹窗", "BaseManageDialog", "奖励相关"), new v8a(26, "VipRewardCoinsDialog", "VIP奖励金币弹窗，二次金币发放", "BaseDialog", "奖励相关"), new v8a(27, "CommonCouponsDialog", "通用观影券弹窗", "BaseManageDialog", "奖励相关"), new v8a(28, "ToEarnRewardDialog", "跳转到Earn Reward弹窗", "BaseDialog", "奖励相关"), new v8a(29, "EarnRewardsTimingDialog", "福利页领取激励奖励后定时弹窗", "BaseDialog", "奖励相关"), new v8a(30, "ScoringDialog", "评分弹窗，让用户对App进行评分", "BaseBottomDialog", "评分相关"), new v8a(32, "NoticeDialog", "通知弹框，显示活动、公告、更新等通知", "BaseManageDialog", "通知相关"), new v8a(34, "NegativeFeedBackTipsDialog", "长按负反馈提示弹窗", "BaseManageDialog", "反馈相关"), new v8a(35, "DiscoverPushPermissionDialog", "大厅推送权限申请弹窗", "BaseManageDialog", "权限相关"), new v8a(36, "NormalApplyPushPermissionDialog", "普通申请推送权限弹窗", "BaseDialog", "权限相关"), new v8a(38, "UserProtocolDialog", "用户协议弹窗，首次启动时展示", "BaseVMDialogFragment", "协议相关"), new v8a(40, "NewVipBenefitsDialog", "VIP新增权益说明弹窗", "BaseManageDialog", "VIP相关"), new v8a(41, "VipUpgradeDialog", "VIP升级弹窗", "BaseBottomDialog", "VIP相关"), new v8a(42, "VpnForbidDialog", "VPN禁止弹窗", "BaseDialog", "安全相关"), new v8a(45, "CoinsExperienceDialog", "金币体验弹窗", "BaseDialog", "解锁相关"), new v8a(46, "Forbidden18Dialog", "18+提示弹窗/惊悚剧弹窗", "BaseDialog", "内容提示"), new v8a(47, "NewRechargeDialog", "新版充值弹窗，金币充值", "BaseBottomDialog", "解锁相关"), new v8a(48, "NewSubscribeUnlockDialog", "新版订阅解锁弹窗", "BaseBottomDialog", "解锁相关"), new v8a(49, "NewWatchAdDialog", "新版看广告解锁弹窗", "BaseVMDialogFragment", "解锁相关"), new v8a(50, "NewAdAndSubUnlockDialog", "新版广告+订阅解锁弹窗", "BaseBottomDialog", "解锁相关"), new v8a(51, "NewPlayerPanelDialog", "新版播放器面板弹窗，综合解锁选项", "BaseBottomDialog", "解锁相关"), new v8a(53, "WebCheckInDialog", "H5签到弹窗", "BaseManageDialog", "签到相关"), new v8a(55, "DeeplinkCacheDialog", "作品推荐弹窗", "BaseManageDialog", "推荐相关"), new v8a(56, "DeeplinkDelayLandingDialog", "Deeplink延迟落地推荐弹窗", "BaseManageDialog", "推荐相关"), new v8a(57, "ExitRecommendV3Dialog", "新版退出推荐弹窗，显示推荐内容", "ExitRecommendDialog", "推荐相关"), new v8a(58, "ExitRetainRewardDialog", "退出挽留奖励弹窗", "ExitRecommendDialog", "推荐相关"), new v8a(59, "ExitPlayRetainDialog", "退出作品挽留弹窗", "ExitRecommendDialog", "推荐相关"), new v8a(60, "BeforeCompleteRecommendDialog", "完播前推荐弹窗", "BottomSheetVMDialogFragment", "推荐相关"), new v8a(61, "WebCustomDialog", "Web自定义弹窗，显示订阅样式", "BaseVMDialogFragment", "Web相关"), new v8a(62, "ComebackWebDialog", "回归Web弹窗", "BaseVMDialogFragment", "Web相关"), new v8a(63, "CheckInWebDialog", "签到Web弹窗", "BaseVMDialogFragment", "Web相关"), new v8a(64, "ChristmasWebDialog", "圣诞节活动Web弹窗", "BaseVMDialogFragment", "Web相关"), new v8a(65, "IAPGiftWebDialog", "IAP礼物Web弹窗", "BaseVMDialogFragment", "Web相关"), new v8a(66, "CatalogDialog2", "目录弹窗，显示剧集章节列表", "BaseCatalogDialog", "目录相关"), new v8a(67, "InteractCatalogDialog", "互动剧目录弹窗", "InteractBaseCatalogDialog", "目录相关"), new v8a(68, "ComicCatalogDialog", "漫画目录弹窗", "BaseBottomDialog", "目录相关"), new v8a(69, "NovelCatalogDialog", "小说目录弹窗", "BaseBottomDialog", "目录相关"), new v8a(70, "PlayerQualityDialog", "播放器分辨率选择弹窗", "BottomSheetVMDialogFragment", "播放控制"), new v8a(71, "PlayerSpeedRateDialog", "播放速度选择弹窗", "BottomSheetVMDialogFragment", "播放控制"), new v8a(72, "PlayerSpeedLandDialog", "横屏播放速度弹窗", "BaseLandVMDialogFragment", "播放控制"), new v8a(73, "PlayerSubtitleDialog", "播放器字幕选择弹窗", "BottomSheetVMDialogFragment", "播放控制"), new v8a(74, "PlayerAudioDialog", "播放器音轨选择弹窗", "BottomSheetVMDialogFragment", "播放控制"), new v8a(75, "PlayerMoreDialog", "播放器更多选项弹窗", "BottomSheetVMDialogFragment", "播放控制"), new v8a(79, "ContinueToWatchTopHintDialog", "继续观看顶部提示弹窗", "BaseVMDialogFragment", "提示相关"), new v8a(80, "HDExperienceBottomHintDialog", "HD体验底部提示弹窗", "BaseVMDialogFragment", "提示相关"), new v8a(81, "ReplayWarnDialog", "互动剧剧集切换提示弹窗", "BaseDialog", "提示相关"), new v8a(82, "InteractPlayGuideDialog", "互动剧播放引导弹窗", "BaseDialog", "引导相关"), new v8a(83, "ForwardToSettingsDialog", "前往设置弹窗", "BaseDialog", "设置相关"), new v8a(84, "EpisodeVoteDialog", "剧集投票弹窗", "BaseVMDialogFragment", "投票相关"), new v8a(85, "ClaimVoteDialog", "获取剧集投票弹窗", "BaseDialog", "投票相关"), new v8a(86, "VoteExpiredDialog", "投票过期弹窗", "BaseDialog", "投票相关"), new v8a(87, "VoteRankingEmptyDialog", "投票排行榜空数据提示弹窗", "BaseDialog", "投票相关"), new v8a(88, "VoteRuleDialog", "投票规则说明弹窗", "BaseVMDialogFragment", "投票相关"), new v8a(89, "BillRecordFilterDialog", "账单记录筛选弹窗", "BaseBottomDialog", "账单相关"), new v8a(90, "VipBenefitDialog", "VIP权益弹窗测试入口", "BaseDialog", "VIP相关"), new v8a(91, "RechargeMethodV2Dialog", "新版充值方式选择弹窗测试入口", "BaseBottomDialog", "支付相关"), new v8a(93, "ExchangeSuccessDialog", "兑换码兑换成功弹框", "BaseDialog", "兑换相关"), new v8a(94, "RechargeMethodDialog", "充值方式选择弹窗", "BaseBottomDialog", "支付相关"), new v8a(95, "RechargeConfirmDialog", "充值确认弹窗", "BaseDialog", "支付相关"), new v8a(96, "CustomShareDialog", "分享弹窗", "BaseBottomDialog", "分享相关"), new v8a(97, "NovelWatchAdDialog", "小说看广告解锁弹窗", "BaseVMDialogFragment", "解锁相关"), new v8a(98, "BookRechargeDialog", "书籍充值弹窗", "BaseBottomDialog", "充值相关"), new v8a(99, "BookIntroductionDialog", "书籍简介弹窗", "BaseBottomDialog", "书籍相关"), new v8a(100, "ReadSettingDialog", "小说阅读器设置面板", "BaseBottomDialog", "设置相关"), new v8a(101, "InteractNewRechargeDialog", "互动剧新版充值弹窗", "BaseBottomDialog", "解锁相关"), new v8a(102, "InteractNewSubscribeUnlockDialog", "互动剧新版订阅解锁弹窗", "BaseBottomDialog", "解锁相关"), new v8a(103, "InteractNewWatchAdDialog", "互动剧新版看广告解锁弹窗", "BaseVMDialogFragment", "解锁相关"), new v8a(104, "InteractNewAdAndSubUnlockDialog", "互动剧新版广告+订阅解锁弹窗", "BaseBottomDialog", "解锁相关"), new v8a(105, "InteractNewPlayerPanelDialog", "互动剧新版播放器面板弹窗", "BaseBottomDialog", "解锁相关"), new v8a(106, "LibraryDeleteDialog", "MyList删除确认弹框", "BaseDialog", "列表相关"), new v8a(107, "VoteCloseDialog", "投票过期弹窗(v2)", "BaseDialog", "投票相关"), new v8a(108, "VotePreviousWinsRankingDialog", "往期胜出排行弹窗", "BaseVMDialogFragment", "投票相关"), new v8a(109, "BookDetailDialog", "剧集详情页弹窗", "BottomSheetVMDialogFragment", "详情相关"), new v8a(110, "CompletedPlayFeedbackDialog", "完播反馈弹窗", "BaseManageDialog", "反馈相关"), new v8a(111, "CompletedPlayFeedbackSubDialog", "完播反馈二级弹窗", "BaseDialog", "反馈相关"), new v8a(112, "NegativeFeedBackDialog", "负反馈对话框", "BaseBottomDialog", "反馈相关"), new v8a(113, "SameCastDialog", "相同演员的视频弹窗", "BottomSheetVMDialogFragment", "详情相关"), new v8a(114, "SameTagDialog", "相同tag的视频弹窗", "BottomSheetVMDialogFragment", "详情相关"), new v8a(115, "NewBindEmailDialog", "新版邮箱绑定奖励弹窗", "BaseManageDialog", "邮箱绑定相关"), new v8a(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, "ExitRecommendDialog", "小说退出推荐弹框", "BaseBottomDialog", "Recommend"), new v8a(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, "ChangeBindEmailDialog", "改绑邮箱弹窗", "BaseDialog", "邮箱绑定相关"), new v8a(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, "EmailCodeActivity", "Email code page test entry", "BaseVMActivity", "Email activity"), new v8a(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, "EmailPasswordSettingActivity", "Email password setting page test entry", "BaseVMActivity", "Email activity"), new v8a(120, "EmailSuccessActivity", "Email success page test entry", "BaseVMActivity", "Email activity"), new v8a(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, "EnterEmailActivity", "Enter email page test entry", "BaseVMActivity", "Email activity"), new v8a(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, "EmailLoginActivityV2", "Email login page test entry", "BaseVMActivity", "Email activity"), new v8a(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, "BindEmailActivityV3", "Bind email page test entry", "BaseVMActivity", "Email activity"), new v8a(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, "AisVipActivateDialog", "AIS VIP activation dialog test entry", "BaseBottomDialog", "Phone login"), new v8a(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, "BindPhoneErrorDialog", "Bind phone result dialog test entry", "BaseDialog", "Phone login"), new v8a(126, "CountryRegionDialog", "Country region selector dialog test entry", "BaseBottomDialog", "Phone login"));
    }

    public static RecommendBook H() {
        RecommendBook recommendBook = (RecommendBook) qc4.a.fromJson("{\n                    \"lang\": \"pt\",\n                    \"t_book_id\": \"400010000000001804\",\n                    \"book_title\": \"\\u8461\\u8404\\u7259\\u8bed1804(\\u539f\\u521b)\",\n                    \"book_pic\": \"https:\\/\\/v-mps.crazymaplestudios.com\\/images\\/2635dd10-d738-11f0-84ad-6b5693b490dc.jpg\",\n                    \"book_source\": 1,\n                    \"special_desc\": \"Padr\\u00e3o200010000000001804200010000000001804\",\n                    \"book_type\": 1,\n                    \"is_reshoot\": 0,\n                    \"screen_mode\": 1,\n                    \"display_tag\": [\n                        \"Playing Dumb\"\n                    ],\n                    \"is_dub\": 0,\n                    \"book_genre\": 1,\n                    \"grade_content\": \"\",\n                    \"grade_country\": \"\",\n                    \"book_id\": \"6909e779950ff3a4aa0f0880\",\n                    \"read_count\": 16609,\n                    \"collect_count\": 11974,\n                    \"chapter_count\": 56,\n                    \"is_paid\": 1,\n                    \"copyright_control\": {\n                        \"open_country\": 2,\n                        \"country_id\": [\n                            \"kr\"\n                        ],\n                        \"open_channel\": 1,\n                        \"channel_version\": [\n                            \"all\"\n                        ]\n                    },\n                    \"display_tag_lang\": {\n                        \"en\": [\n                            \"Playing Dumb\"\n                        ]\n                    },\n                    \"reshoot_lang\": \"\",\n                    \"publish_at\": 1762261057,\n                    \"is_preview\": 0,\n                    \"online_at\": 1764918020,\n                    \"vtt_lang\": [\n\n                    ],\n                    \"is_new\": 0,\n                    \"min_paid_start\": 20,\n                    \"paid_start\": 20,\n                    \"theme\": [\n                        \"Playing Dumb\"\n                    ],\n                    \"tag\": [\n                        \"Playing Dumb\"\n                    ],\n                    \"theme_list\": [\n                        {\n                            \"tag_id\": \"6746967807fe589c3a0926af\",\n                            \"tag_name\": \"Playing Dumb\"\n                        }\n                    ],\n                    \"preLoad\": {\n                        \"video_id\": \"f032c0e2b97e71f0b02c3108f4850102\",\n                        \"video_pic\": \"https:\\/\\/dev-v-mps.crazymaplestudios.com\\/Snapshots\\/df1a5a9187dfd1b6.jpg\",\n                        \"duration\": 58,\n                        \"chapter_id\": \"jcn0ivbwfc\",\n                        \"serial_number\": 0,\n                        \"play_info\": \"\\/1Os8AS1uMXwzuffanBrQhhSz8tY4gerFY0d\\/fv1Sb9mfxIjJ3a04ML9lWvxHQtrzOe9CDObE\\/Y0F53dwMrqAYhcQnWBPXPu+B7fzHgVFkWHwRhk\\/CvjwJcfJ96k+VIpt09sjkLJVk6JUMXdsrPHdHyBQmtbhuG2VrXLpE5vmzqQAGG9UoR0aN1I6tDWPvUHhcFfxc\\/LkFWp1Y\\/nVcRUsU0SSZWF4DkWuqvEF9T3XCndN8lL8lSIzhnPKePsqf59dv6p4SN5E6UH\\/fUcECFMNpRfi3hOc3nJWYKOYu610gX8p6ch\\/1KvPVFYvffSlwWxnooZBgEek3ic8W8HPDrrSfjTAzkLmm2TqfowNd9Nsau+Oew3Ir6zxPNnQBwYt2OVhV34z3M8+zbg\\/i0H+ro0WXpDwn3Yqsk0oCCuWbXXqAWil5bzzMzqZa\\/KfndhDqtLwJ9x\\/6ptHasUB2T+4b9aVxNCJifcitMA2wgQDqARq4\\/O2W9Rq2\\/Me9YOfPDzvfQ82leQXlvP4CAGPCYNUz9y81REsvHGQpTBEqGDRDfkqg9a4F9\\/sKGn\\/nsIDsmwsMyeTjHeAwLS2FcjqXFr\\/VEDgg==\",\n                        \"vtt_lang\": [\n\n                        ]\n                    },\n                    \"start_play\": {\n                        \"screen_mode\": 1,\n                        \"chapter_id\": \"czxab71w7y\",\n                        \"duration\": 112,\n                        \"video_pic\": \"https:\\/\\/dev-v-mps.crazymaplestudios.com\\/Snapshots\\/f940c826f24029ec.jpg\",\n                        \"video_type\": 1,\n                        \"chapter_index\": 1,\n                        \"episode_index\": 1,\n                        \"play_info\": \"wef0uGWv3dLB1BtZl851zJY+fqLITndD0NOUKD2m6RGBd4F014FghEETa4giQO0i1J9Da2OA3zimcyK0SzHczzEX\\/PO1Xvv6rHgAmYq1Yjgh+Lg7XqmXUhcCkY3wfdVZqnC90nUKIkZVsMv1RWHMtt33v3DT0poNST9tqvLKaynYezMkXCMv7UpZkW0C+z3veW4Pe5Mb1dpfiSuJyptJB9RzGAFwoZ\\/PY\\/4Z6KH24NAa\\/6bcg2c9NmGBR87FWiDG8YZy2Y7eBmiJjbY1KVtvXMz4oOEoyhkIovKRq89YMfFFUP7sGFE8SJCbK9lZcJIqdwIUMjd4gfa9Y2ZLU+yMMRzadhSdcmsT4T0Hat+sF4OmyiOEhz2N0lp4j0YNZMKqe75tSaqs8GeTLAiw2BJTE3bqouE3yRgtn5ABhyr2\\/G4vZ89gtWuOZUU41DrWbAku793Yoq8uRviV6431XPHeCSZFHq8x3BlA41HH9seociv\\/7GirIoBl0f7e8a2uJZH2qJd+4EQ0lNtRXBYovPq28shOCsSnKJ7O+XjRils5wxqcxXpNWaHFKI3BMZCeauv2b+so5GULrpC4tjM17b5ZZQ==\",\n                        \"vtt_lang\": [\n\n                        ],\n                        \"aspect_ratio\": 0.56,\n                        \"adult_content_remind\": 0\n                    },\n                    \"is_collect\": 0,\n                    \"recall_level\": \"\",\n                    \"rank_level\": \"\",\n                    \"is_manual\": 1,\n                    \"report\": \"{\\\"is_manual\\\":1,\\\"recall_level\\\":\\\"\\\",\\\"show_session_id\\\":\\\"6e632ba1-ef74-40bb-9b20-c9685e8c3f1d\\\"}\"\n                }", RecommendBook.class);
        recommendBook.getClass();
        return recommendBook;
    }

    public static BookChapterEntity I() {
        return new BookChapterEntity("test_book_001", "test_chapter_001", "Test Novel", "Chapter 1", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", 1, 0, 0, 0L, 0L, 0, null, null, "test_chapter_002", "", "", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", 1, "test_t_book_001", "", 0, 0, 0, 0, "", 0L, "This is mock novel content for ExitRecommendDialog.", 10, "", 0, null, null, 0, "", null, null, 1000, new SpannableStringBuilder("This is mock novel content for ExitRecommendDialog."), null, "", 0, false, "", null, null, null, 0, 0, 28672, null);
    }

    public static EpisodeEntity J() {
        EpisodeEntity episodeEntity = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
        episodeEntity.setBook_id("test_book_001");
        episodeEntity.setChapter_id("test_chapter_001");
        episodeEntity.setT_book_id("test_t_book_001");
        episodeEntity.setSerial_number(1);
        episodeEntity.set_lock(1);
        episodeEntity.setUnlock_cost(100);
        episodeEntity.setVideo_type(1);
        episodeEntity.setScreen_mode(1);
        episodeEntity.setVipSneakPeek(0);
        episodeEntity.setAdvUnlock(new AdvUnlockEntity(3, 5, 0, 3600, System.currentTimeMillis(), "test_ad_id_001", 1, 1, "Watch Ad to Unlock", "Free unlock available", false, cd1.i(1, 2, 3), null, null, null, null, null, 126976, null));
        return episodeEntity;
    }

    public static RecommendData K() {
        return new RecommendData(cd1.k(H(), H(), H()), "test_chapter_001", 1, 0, "You may also like", 0, 0, 0, 1, 232, null);
    }

    public static InteractEntity L() {
        InteractEntity interactEntity = new InteractEntity(0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108863, null);
        interactEntity.setBook_id("test_book_001");
        interactEntity.setChapter_id("test_chapter_001");
        interactEntity.setT_book_id("test_t_book_001");
        interactEntity.setSerial_number(1);
        interactEntity.set_lock(1);
        interactEntity.setUnlock_cost(100);
        interactEntity.setVideo_type(1);
        interactEntity.setScreen_mode(1);
        interactEntity.setVipSneakPeek(0);
        interactEntity.setAdvUnlock(new AdvUnlockEntity(3, 5, 0, 3600, System.currentTimeMillis(), "test_ad_id_001", 1, 1, "Watch Ad to Unlock", "Free unlock available", false, cd1.i(1, 2, 3), null, null, null, null, null, 126976, null));
        return interactEntity;
    }

    public static UnlockModelBean M() {
        ArrayList arrayList = new ArrayList();
        SkuDetail skuDetail = new SkuDetail(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
        skuDetail.setGid(1);
        skuDetail.setProduct_id("com.test.coins.100");
        skuDetail.setCoins(100);
        skuDetail.setBonus(10);
        skuDetail.setPrice("0.99");
        skuDetail.setRate_tag(50);
        skuDetail.set_select(1);
        skuDetail.setType(0);
        arrayList.add(skuDetail);
        SkuDetail skuDetail2 = new SkuDetail(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
        skuDetail2.setGid(2);
        skuDetail2.setProduct_id("com.test.coins.500");
        skuDetail2.setCoins(500);
        skuDetail2.setBonus(50);
        skuDetail2.setPrice("4.99");
        skuDetail2.setRate_tag(50);
        skuDetail2.set_select(0);
        skuDetail2.setType(0);
        arrayList.add(skuDetail2);
        SkuDetail skuDetail3 = new SkuDetail(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
        skuDetail3.setGid(3);
        skuDetail3.setProduct_id("com.test.coins.1000");
        skuDetail3.setCoins(1000);
        skuDetail3.setBonus(100);
        skuDetail3.setPrice("9.99");
        skuDetail3.setRate_tag(50);
        skuDetail3.set_select(0);
        skuDetail3.setType(0);
        arrayList.add(skuDetail3);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new VipBenefitsList("Ad-free", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null));
        arrayList2.add(new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null));
        arrayList2.add(new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null));
        ArrayList arrayList3 = new ArrayList();
        VipSkuDetail vipSkuDetail = new VipSkuDetail(0, 0L, new VipBenefit("VIP Benefits", cd1.i(new VipBenefitsList("Ad-free", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Exclusive content", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null))), 0, 0, arrayList2, null, 0, 0, 0, 899, null);
        vipSkuDetail.setGid(101);
        vipSkuDetail.setProduct_id("com.test.vip.weekly");
        vipSkuDetail.setVip_type(1);
        vipSkuDetail.setPrice("2.99/week");
        vipSkuDetail.setVipCategory(1);
        arrayList3.add(vipSkuDetail);
        VipSkuDetail vipSkuDetail2 = new VipSkuDetail(0, 0L, new VipBenefit("VIP Benefits", cd1.i(new VipBenefitsList("Ad-free", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Exclusive content", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Priority support", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null))), 0, 0, arrayList2, null, 0, 0, 0, 899, null);
        vipSkuDetail2.setGid(102);
        vipSkuDetail2.setProduct_id("com.test.vip.monthly");
        vipSkuDetail2.setVip_type(2);
        vipSkuDetail2.setPrice("9.99");
        vipSkuDetail2.setVipCategory(2);
        arrayList3.add(vipSkuDetail2);
        VipSkuDetail vipSkuDetail3 = new VipSkuDetail(0, 0L, new VipBenefit("VIP Benefits", cd1.i(new VipBenefitsList("Ad-free", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Exclusive content", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Priority support", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null))), 0, 0, arrayList2, null, 0, 0, 0, 899, null);
        vipSkuDetail3.setGid(102);
        vipSkuDetail3.setProduct_id("com.test.vip.monthly");
        vipSkuDetail3.setVip_type(2);
        vipSkuDetail3.setPrice("9.99");
        vipSkuDetail3.setVipCategory(2);
        arrayList3.add(vipSkuDetail3);
        VipSkuDetail vipSkuDetail4 = new VipSkuDetail(0, 0L, new VipBenefit("VIP Benefits", cd1.i(new VipBenefitsList("Ad-free", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Exclusive content", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Priority support", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null))), 0, 0, arrayList2, null, 0, 0, 0, 899, null);
        vipSkuDetail4.setGid(102);
        vipSkuDetail4.setProduct_id("com.test.vip.monthly");
        vipSkuDetail4.setVip_type(2);
        vipSkuDetail4.setPrice("9.99");
        vipSkuDetail4.setVipCategory(2);
        arrayList3.add(vipSkuDetail4);
        VipSkuDetail vipSkuDetail5 = new VipSkuDetail(0, 0L, new VipBenefit("VIP Benefits", cd1.i(new VipBenefitsList("Ad-free", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Exclusive content", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Priority support", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null))), 0, 0, arrayList2, null, 0, 0, 0, 899, null);
        vipSkuDetail5.setGid(102);
        vipSkuDetail5.setProduct_id("com.test.vip.monthly");
        vipSkuDetail5.setVip_type(2);
        vipSkuDetail5.setPrice("9.99");
        vipSkuDetail5.setVipCategory(2);
        arrayList3.add(vipSkuDetail5);
        VipSkuDetail vipSkuDetail6 = new VipSkuDetail(0, 0L, new VipBenefit("VIP Benefits", cd1.i(new VipBenefitsList("Ad-free", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Unlimited access", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Exclusive content", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null), new VipBenefitsList("Priority support", "https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750", null))), 0, 0, arrayList2, null, 0, 0, 0, 899, null);
        vipSkuDetail6.setGid(102);
        vipSkuDetail6.setProduct_id("com.test.vip.monthly");
        vipSkuDetail6.setVip_type(2);
        vipSkuDetail6.setPrice("9.99");
        vipSkuDetail6.setVipCategory(2);
        arrayList3.add(vipSkuDetail6);
        return new UnlockModelBean(true, false, 3, 2, true, 2, 2, null, null, arrayList3, null, 0, arrayList, null, false, false, null, null, null, null, null, new UnlockPanelBean(2, "Unlock Episode", "Choose your preferred option", "Your Balance", dv9.h("Coins: ", xxa.a.y()), null, false, null, 224, null), "Quick Recharge", "Get -F_P- coins to unlock", "Coins", "Best value for you", "VIP Membership", "Unlock all episodes", null, null, 1, 0, null, null, null, new VipSneakPeekBean("Unlock Episode", arrayList3, arrayList3, 1, "VIP Benefits", "VIP Benefits", "Store tips"), 1, null, 0, 0, cd1.i(1, 2), null, null, null, false, null, null, null, null, -1340084862, 130599, null);
    }

    public static UnlockModelBean N() {
        UnlockModelBean unlockModelBeanM = M();
        return unlockModelBeanM.copy(((-2097193) & 1) != 0 ? unlockModelBeanM.isServiceData : false, ((-2097193) & 2) != 0 ? unlockModelBeanM.is_third_pay_blocked : false, ((-2097193) & 4) != 0 ? unlockModelBeanM.unlock_flow : 0, ((-2097193) & 8) != 0 ? unlockModelBeanM.pay_mode : 5, ((-2097193) & 16) != 0 ? unlockModelBeanM.short_unlock_flow : false, ((-2097193) & 32) != 0 ? unlockModelBeanM.unlock_process : 1, ((-2097193) & 64) != 0 ? unlockModelBeanM.unlock_panel_mode : 0, ((-2097193) & 128) != 0 ? unlockModelBeanM.vipBenefitTitle : null, ((-2097193) & 256) != 0 ? unlockModelBeanM.adVipBenefitTitle : null, ((-2097193) & 512) != 0 ? unlockModelBeanM.vip_list : null, ((-2097193) & 1024) != 0 ? unlockModelBeanM.adVipList : null, ((-2097193) & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? unlockModelBeanM.defaultTab : 0, ((-2097193) & 4096) != 0 ? unlockModelBeanM.fast_pay_list : null, ((-2097193) & 8192) != 0 ? unlockModelBeanM.fast_pay_list_paypal : null, ((-2097193) & 16384) != 0 ? unlockModelBeanM.auto_unlock_panel_switch : false, ((-2097193) & 32768) != 0 ? unlockModelBeanM.adv_unlock_guid_pop_switch : false, ((-2097193) & 65536) != 0 ? unlockModelBeanM.vip_book_list : null, ((-2097193) & 131072) != 0 ? unlockModelBeanM.store_tips : null, ((-2097193) & 262144) != 0 ? unlockModelBeanM.activity_type : null, ((-2097193) & 524288) != 0 ? unlockModelBeanM.activity_name : null, ((-2097193) & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? unlockModelBeanM.adUnlockPop : null, ((-2097193) & 2097152) != 0 ? unlockModelBeanM.unlockPanel : new UnlockPanelBean(2, "Unlock Episode", "Choose your unlock method", "Your Balance", dv9.h("Coins: ", xxa.a.y()), null, false, null, 224, null), ((-2097193) & 4194304) != 0 ? unlockModelBeanM.fastPayTitle : null, ((-2097193) & 8388608) != 0 ? unlockModelBeanM.fastPaySubTitle : null, ((-2097193) & 16777216) != 0 ? unlockModelBeanM.iapTitle : null, ((-2097193) & 33554432) != 0 ? unlockModelBeanM.iapSubTitle : null, ((-2097193) & 67108864) != 0 ? unlockModelBeanM.vipTitle : null, ((-2097193) & 134217728) != 0 ? unlockModelBeanM.vipSubTitle : null, ((-2097193) & 268435456) != 0 ? unlockModelBeanM.vipPromoSubTitle : null, ((-2097193) & 536870912) != 0 ? unlockModelBeanM.fastPayPriceTitle : null, ((-2097193) & 1073741824) != 0 ? unlockModelBeanM.iapVipSort : 0, ((-2097193) & Integer.MIN_VALUE) != 0 ? unlockModelBeanM.rewardsGuideLimitCount : 0, (131071 & 1) != 0 ? unlockModelBeanM.optionIapList : null, (131071 & 2) != 0 ? unlockModelBeanM.optionIapListPaypal : null, (131071 & 4) != 0 ? unlockModelBeanM.iapViewAll : null, (131071 & 8) != 0 ? unlockModelBeanM.vipSneakPeek : null, (131071 & 16) != 0 ? unlockModelBeanM.uiStyle : 0, (131071 & 32) != 0 ? unlockModelBeanM.iapGiftInfo : null, (131071 & 64) != 0 ? unlockModelBeanM.iapFoldLimit : 0, (131071 & 128) != 0 ? unlockModelBeanM.vipFoldLimit : 0, (131071 & 256) != 0 ? unlockModelBeanM.module_sort : null, (131071 & 512) != 0 ? unlockModelBeanM.adv_unlock_module : null, (131071 & 1024) != 0 ? unlockModelBeanM.earn_reward_module : null, (131071 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? unlockModelBeanM.vipOuterDisplay : null, (131071 & 4096) != 0 ? unlockModelBeanM.unlockProcessRevert : false, (131071 & 8192) != 0 ? unlockModelBeanM.vipOffDiscountText : null, (131071 & 16384) != 0 ? unlockModelBeanM.third_pay_promo : null, (131071 & 32768) != 0 ? unlockModelBeanM.claimable_subscription_coupons : null, (131071 & 65536) != 0 ? unlockModelBeanM.popupBundleSwitch : null);
    }

    public static UnlockModelBean O() {
        UnlockModelBean unlockModelBeanM = M();
        return unlockModelBeanM.copy(((-2097193) & 1) != 0 ? unlockModelBeanM.isServiceData : false, ((-2097193) & 2) != 0 ? unlockModelBeanM.is_third_pay_blocked : false, ((-2097193) & 4) != 0 ? unlockModelBeanM.unlock_flow : 0, ((-2097193) & 8) != 0 ? unlockModelBeanM.pay_mode : 1, ((-2097193) & 16) != 0 ? unlockModelBeanM.short_unlock_flow : false, ((-2097193) & 32) != 0 ? unlockModelBeanM.unlock_process : 1, ((-2097193) & 64) != 0 ? unlockModelBeanM.unlock_panel_mode : 0, ((-2097193) & 128) != 0 ? unlockModelBeanM.vipBenefitTitle : null, ((-2097193) & 256) != 0 ? unlockModelBeanM.adVipBenefitTitle : null, ((-2097193) & 512) != 0 ? unlockModelBeanM.vip_list : null, ((-2097193) & 1024) != 0 ? unlockModelBeanM.adVipList : null, ((-2097193) & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? unlockModelBeanM.defaultTab : 0, ((-2097193) & 4096) != 0 ? unlockModelBeanM.fast_pay_list : null, ((-2097193) & 8192) != 0 ? unlockModelBeanM.fast_pay_list_paypal : null, ((-2097193) & 16384) != 0 ? unlockModelBeanM.auto_unlock_panel_switch : false, ((-2097193) & 32768) != 0 ? unlockModelBeanM.adv_unlock_guid_pop_switch : false, ((-2097193) & 65536) != 0 ? unlockModelBeanM.vip_book_list : null, ((-2097193) & 131072) != 0 ? unlockModelBeanM.store_tips : null, ((-2097193) & 262144) != 0 ? unlockModelBeanM.activity_type : null, ((-2097193) & 524288) != 0 ? unlockModelBeanM.activity_name : null, ((-2097193) & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? unlockModelBeanM.adUnlockPop : new AdUnlockGuidePopBean("https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", true), ((-2097193) & 2097152) != 0 ? unlockModelBeanM.unlockPanel : new UnlockPanelBean(2, "Unlock Episode", "Watch ad to continue", "Your Balance", dv9.h("Coins: ", xxa.a.y()), null, false, null, 224, null), ((-2097193) & 4194304) != 0 ? unlockModelBeanM.fastPayTitle : null, ((-2097193) & 8388608) != 0 ? unlockModelBeanM.fastPaySubTitle : null, ((-2097193) & 16777216) != 0 ? unlockModelBeanM.iapTitle : null, ((-2097193) & 33554432) != 0 ? unlockModelBeanM.iapSubTitle : null, ((-2097193) & 67108864) != 0 ? unlockModelBeanM.vipTitle : null, ((-2097193) & 134217728) != 0 ? unlockModelBeanM.vipSubTitle : null, ((-2097193) & 268435456) != 0 ? unlockModelBeanM.vipPromoSubTitle : null, ((-2097193) & 536870912) != 0 ? unlockModelBeanM.fastPayPriceTitle : null, ((-2097193) & 1073741824) != 0 ? unlockModelBeanM.iapVipSort : 0, ((-2097193) & Integer.MIN_VALUE) != 0 ? unlockModelBeanM.rewardsGuideLimitCount : 0, (131071 & 1) != 0 ? unlockModelBeanM.optionIapList : null, (131071 & 2) != 0 ? unlockModelBeanM.optionIapListPaypal : null, (131071 & 4) != 0 ? unlockModelBeanM.iapViewAll : null, (131071 & 8) != 0 ? unlockModelBeanM.vipSneakPeek : null, (131071 & 16) != 0 ? unlockModelBeanM.uiStyle : 0, (131071 & 32) != 0 ? unlockModelBeanM.iapGiftInfo : null, (131071 & 64) != 0 ? unlockModelBeanM.iapFoldLimit : 0, (131071 & 128) != 0 ? unlockModelBeanM.vipFoldLimit : 0, (131071 & 256) != 0 ? unlockModelBeanM.module_sort : null, (131071 & 512) != 0 ? unlockModelBeanM.adv_unlock_module : null, (131071 & 1024) != 0 ? unlockModelBeanM.earn_reward_module : null, (131071 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? unlockModelBeanM.vipOuterDisplay : null, (131071 & 4096) != 0 ? unlockModelBeanM.unlockProcessRevert : false, (131071 & 8192) != 0 ? unlockModelBeanM.vipOffDiscountText : null, (131071 & 16384) != 0 ? unlockModelBeanM.third_pay_promo : null, (131071 & 32768) != 0 ? unlockModelBeanM.claimable_subscription_coupons : null, (131071 & 65536) != 0 ? unlockModelBeanM.popupBundleSwitch : null);
    }

    public static PlayRetainBean P() {
        RecommendBook recommendBookH = H();
        return new PlayRetainBean(1, "title", cd1.i(recommendBookH, recommendBookH, recommendBookH, recommendBookH, recommendBookH), new RetainRewardBean("button_url", "button_text", "title", "subtitle", "expires_text", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, recommendBookH, 1, 1));
    }

    public static void Y(TestDialogActivity testDialogActivity, s8a s8aVar) {
        testDialogActivity.getClass();
        xw5 xw5Var = new xw5(testDialogActivity);
        xw5Var.show();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        xw5Var.setOnCancelListener(new kk9(com.newleaf.app.android.victor.util.c.c(null, null, new TestDialogActivity$showSubscribeVipDialog$job$1(testDialogActivity, xw5Var, s8aVar, null), new TestDialogActivity$showSubscribeVipDialog$job$2("SubscribeVipDialog", "discover", "main_scene", s8aVar, testDialogActivity, xw5Var, null)), 2));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_test_dialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
        ((ra) B()).u.v.setText("Dialog测试列表 (" + this.N.size() + "个)");
        ki1.C(androidx.lifecycle.b.a(this), null, null, new TestDialogActivity$initData$1(this, null), 3);
        S().d0("6985c3b9b137bf6271735932", "");
        ((com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.a) this.J.getValue()).j((3 & 1) != 0, false);
        ((com.newleaf.app.android.victor.common.vote.v2.d) this.K.getValue()).j("66cfff26996a9ed8b1032b1a", "697465df126150fa6e09c825");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        ((ra) B()).r.setLayoutManager(new LinearLayoutManager(this));
        int i2 = 0;
        ((ra) B()).r.setAdapter(new ic0(this.N, new p8a(this, i2)));
        ((ra) B()).s.check(R.id.rb_image_process_quality_80);
        ((ra) B()).s.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: t8a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i3) {
                int i4 = TestDialogActivity.O;
                radioGroup.getClass();
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.c().v();
                TestDialogActivity testDialogActivity = this.a;
                Intent launchIntentForPackage = testDialogActivity.getPackageManager().getLaunchIntentForPackage(testDialogActivity.getPackageName());
                if (launchIntentForPackage == null) {
                    return;
                }
                launchIntentForPackage.addFlags(268468224);
                testDialogActivity.startActivity(launchIntentForPackage);
                Process.killProcess(Process.myPid());
            }
        });
        goa.n(new r8a(this, i2), ((ra) B()).u.q);
    }

    public final com.newleaf.app.android.victor.interackPlayer.viewmodel.a Q() {
        return (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.F.getValue();
    }

    public final com.newleaf.app.android.victor.player.view.h R() {
        return (com.newleaf.app.android.victor.player.view.h) this.E.getValue();
    }

    public final com.crazymaple.reelshort.novel.read.activity.c S() {
        return (com.crazymaple.reelshort.novel.read.activity.c) this.I.getValue();
    }

    public final void T() {
        UnlockModelBean unlockModelBeanN = N();
        EpisodeEntity episodeEntityJ = J();
        com.newleaf.app.android.victor.player.view.h hVarR = R();
        unlockModelBeanN.getClass();
        hVarR.l1 = unlockModelBeanN;
        R().y0(episodeEntityJ);
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = new NewAdAndSubUnlockDialog();
        newAdAndSubUnlockDialog.f2210i = new s8a(17);
        newAdAndSubUnlockDialog.show(getSupportFragmentManager(), "NewAdAndSubUnlockDialog");
    }

    public final void U() {
        UnlockModelBean unlockModelBeanO = O();
        EpisodeEntity episodeEntityJ = J();
        com.newleaf.app.android.victor.player.view.h hVarR = R();
        unlockModelBeanO.getClass();
        hVarR.l1 = unlockModelBeanO;
        R().y0(episodeEntityJ);
        NewWatchAdDialog newWatchAdDialog = new NewWatchAdDialog();
        newWatchAdDialog.f2220i = new r8a(this, 4);
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        newWatchAdDialog.D(supportFragmentManager);
    }

    public final void V() {
        R().l1 = M();
        NewRechargeDialog newRechargeDialog = new NewRechargeDialog();
        newRechargeDialog.k = new lm4(12);
        newRechargeDialog.show(getSupportFragmentManager(), "NewRechargeDialog");
    }

    public final void W(v8a v8aVar) {
        List<String> arrayList;
        String lottie;
        int i2 = 5;
        int i3 = 2;
        int i4 = 0;
        switch (v8aVar.a()) {
            case 1:
                b5 b5Var = new b5(this, new AccountBannedInfo("This is title", "00000This is content This is content This is content ntent This is content This is content T ntent This is content This is content T ntent This is content This is content T This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content This is content 123456789 content This is content This is content This is content This is content This is content This is content content This is content This is content This is content This is content This is content This is content 111111111111111111 content This is content This is content This is content This is content This is content This is content 2222222", "ok_butto_text"));
                b5Var.v(new i7a(17));
                b5Var.show();
                break;
            case 2:
                hw6.o0(this, "test_scene", "test_page", "test_show_scene", new i7a(6));
                break;
            case 3:
                new rm0(this).show();
                break;
            case 4:
                UserInfoDetail userInfoDetail = new UserInfoDetail(1234L, "test", 1, "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", 100, 100, 1, 1, null, 0, "test@test.com", Scopes.OPEN_ID, 1, true, null, "https://www.baidu.com/img/PC", false, "", false, false, false, 1900544, null);
                UpdateUidPopupInfo updateUidPopupInfo = new UpdateUidPopupInfo(true, "This is Title", "this is content this is contentthis is content this is content this is content this is content this is content", userInfoDetail, userInfoDetail, new HashMap());
                ChooseUidDialog chooseUidDialog = new ChooseUidDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("key_popup_info", updateUidPopupInfo);
                chooseUidDialog.setArguments(bundle);
                w supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                chooseUidDialog.x(supportFragmentManager);
                getSupportFragmentManager().c0(this, new gx8(22));
                break;
            case 6:
                ic8 ic8Var = new ic8(this, "test_scene", "test_page", "6979ee3e72140eedc809613c", "test_chapter_id", null, null, 0, 480);
                ic8Var.q(new i7a(13));
                ic8Var.show();
                break;
            case 7:
                PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                purchaseFailReportInfo.setSceneName("main_scene");
                purchaseFailReportInfo.setPageName("profile_main");
                purchaseFailReportInfo.setBookId("6979ee3e72140eedc809613c");
                purchaseFailReportInfo.setChapterId("");
                purchaseFailReportInfo.setChapterOrderId(1);
                purchaseFailReportInfo.setSkuPayType(11);
                new kc8(this, purchaseFailReportInfo, null, 1, null).show();
                break;
            case 8:
                sc8 sc8Var = new sc8((Context) this, "main_scene", "profile_main", "6979ee3e72140eedc809613c", "", (Integer) 1, 5, (Function0) new i7a(19));
                sc8Var.s();
                sc8Var.show();
                break;
            case 9:
                xm1 xm1Var = new xm1(this);
                String string = getString(R.string.notice_text);
                string.getClass();
                xm1Var.t(string);
                xm1Var.p();
                xm1Var.q(new wm1(xm1Var, 2));
                xm1Var.r(new wm1(xm1Var, 3));
                xm1Var.show();
                break;
            case 11:
                String string2 = getString(R.string.maximum_logout);
                string2.getClass();
                new yl9(this, string2).show();
                break;
            case 12:
                w supportFragmentManager2 = getSupportFragmentManager();
                supportFragmentManager2.getClass();
                mf9.t(supportFragmentManager2, "这是一个Toast样式的弹窗消息", 0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                break;
            case 13:
                xw5 xw5Var = new xw5(this);
                xw5Var.show();
                new Handler(getMainLooper()).postDelayed(new rz9(xw5Var, 6), 3000L);
                break;
            case 14:
                new w17(this, new s8a(13)).show();
                break;
            case 15:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new InterestDetail("test1", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "jump_test_1", 0, "vote_id_1", null, 0, null, 224, null));
                arrayList2.add(new InterestDetail("test1", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "jump_test_1", 0, "vote_id_1", null, 0, null, 224, null));
                arrayList2.add(new InterestDetail("test1", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "jump_test_1", 0, "vote_id_1", null, 0, null, 224, null));
                arrayList2.add(new InterestDetail("test1", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "jump_test_1", 0, "vote_id_1", null, 0, null, 224, null));
                arrayList2.add(new InterestDetail("test1", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "jump_test_1", 0, "vote_id_1", null, 0, null, 224, null));
                t57.l(this, "chap_play_scene", "player", (56 & 8) != 0 ? "" : "123", (56 & 16) != 0 ? "" : "123333", (56 & 32) != 0 ? 0 : 1, PopPosition.SUB_FAST_PAY.getValue(), (56 & 128) != 0 ? "" : "123", new SubScribeSuccessPopupInfo("This is title", "confirmBtnText", "18 個 VIP 特典を確認", true, new SubScribeSuccessRewardInfo("https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", 1000, "test"), arrayList2), getSupportFragmentManager(), (56 & 1024) != 0 ? null : null);
                break;
            case 18:
                OwnedUserInfo ownedUserInfo = new OwnedUserInfo(123456L, 1, "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "Your membership is active on another account. Would you like to transfer your membership benefits to this account?", "Test User");
                int i5 = i.p;
                s57.r(this, ownedUserInfo, new i7a(24), new i7a(21));
                break;
            case 19:
                Y(this, new s8a(14));
                break;
            case 21:
                new n67(this, 3, 1, 0).show();
                break;
            case 23:
                new yi1(this, new NoticeDetail("notice_001", 5, 1, "Compensation Reward", null, null, "We apologize for the inconvenience. Here is a compensation for your trouble.", 3, 1, null, 0, "Claim Now", null, 0, 0, null, 100, 0, "", null, 0, 0, "", "", null, 0, null, null, 1, null, 0, null)).show();
                break;
            case 24:
                X();
                break;
            case 25:
                new b06(this).show();
                break;
            case 26:
                new lhb(this, new VipRewardCoinsInfo("https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "VIP Reward", "Congratulations! You have received bonus coins as a VIP member.", 500, "Claim")).show();
                break;
            case 27:
                new th1(this, new CommonCouponsBean("6979ee3e72140eedc809613c", 1, System.currentTimeMillis() + 86400000, "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", "Test Book Title", 7, 86400L, 3), 1, "1").show();
                break;
            case 28:
                new fea(this, null, new i7a(26), new i7a(27)).show();
                break;
            case 29:
                new com.newleaf.app.android.victor.rewards.b(this, this, StatisticData.ERROR_CODE_NOT_FOUND).show();
                break;
            case 30:
                ScoringDialog scoringDialog = new ScoringDialog();
                scoringDialog.o = "test_scene";
                scoringDialog.p = "test_page";
                scoringDialog.B("test_popup");
                scoringDialog.show(getSupportFragmentManager(), "ScoringDialog");
                break;
            case 32:
                new g(this, new NoticeDetail("notice_test_001", 1, 1, "Test Notice", "https://v-mps.crazymaplestudios.com/images/a959f740-6648-11f1-865a-c1f540b5d1ba.png", null, "This is a test notice dialog content.", 1, 1, null, 0, "OK", "6979ee3e72140eedc809613c", 0, 0, null, 0, 0, "", null, 0, 0, "", "", null, 0, null, null, 1, null, 0, null)).show();
                break;
            case 34:
                k kVar = k.k;
                NegativeFeedBackInfo bookFeedbackInfo = kVar.r().getBookFeedbackInfo();
                if (bookFeedbackInfo == null || (arrayList = bookFeedbackInfo.getPicList()) == null) {
                    arrayList = new ArrayList<>();
                }
                List<String> list = arrayList;
                NegativeFeedBackInfo bookFeedbackInfo2 = kVar.r().getBookFeedbackInfo();
                String str = (bookFeedbackInfo2 == null || (lottie = bookFeedbackInfo2.getLottie()) == null) ? "" : lottie;
                Application application = AppConfig.INSTANCE.getApplication();
                du4 du4Var = new du4(this);
                application.getClass();
                if (TextUtils.isEmpty(str) || list.isEmpty()) {
                    du4Var.onError("图片或 JSON 地址为空");
                } else {
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.a(new NegativeFeedBackTipsManager$prepareResources$2(list, application, str, du4Var, null));
                }
                break;
            case 35:
                new yr2(this).show();
                break;
            case 36:
                new w71((FragmentActivity) this).show();
                break;
            case 38:
                UserProtocolDialog userProtocolDialog = new UserProtocolDialog();
                Bundle bundle2 = new Bundle();
                bundle2.putString("from_page", "test_page");
                userProtocolDialog.setArguments(bundle2);
                userProtocolDialog.show(getSupportFragmentManager(), "UserProtocolDialog");
                break;
            case 40:
                new b5(this, new NewVipBenefitsDesc("VIP Benefits", cd1.i("Unlimited Access", "Ad-Free Experience", "Exclusive Content"), new NoticeDetail("vip_benefits_001", 1, 1, "VIP Benefits", null, null, "Enjoy exclusive VIP benefits!", 1, 1, null, 0, "OK", null, 0, 0, null, 0, 0, "", null, 0, 0, "", "", null, 0, null, null, 1, null, 0, null))).show();
                break;
            case 41:
                R().J(new r8a(this, 5), new p8a(this, 1));
                break;
            case 42:
                mjb mjbVar = new mjb(this);
                String string3 = getString(R.string.vpn_forbid);
                string3.getClass();
                mjbVar.r(string3);
                mjbVar.s();
                String string4 = getString(R.string.ok);
                string4.getClass();
                mjbVar.q(string4);
                mjbVar.p(new q8a(mjbVar, i4));
                mjbVar.show();
                break;
            case 45:
                new nc1(this, new CoinsExperience(1, "Try Coins Experience", "100 coins", "Experience our premium content", "Get 100 coins to unlock this episode!")).show();
                break;
            case 46:
                new xw3(this, "This content is for 18+ only", "test_story_id", "6979ee3e72140eedc809613c", 0, 1, new i7a(4), new i7a(5)).show();
                break;
            case 47:
                V();
                break;
            case 48:
                EpisodeEntity episodeEntityJ = J();
                UnlockModelBean unlockModelBeanO = O();
                R().y0(episodeEntityJ);
                com.newleaf.app.android.victor.player.view.h hVarR = R();
                unlockModelBeanO.getClass();
                hVarR.l1 = unlockModelBeanO;
                NewSubscribeUnlockDialog newSubscribeUnlockDialog = new NewSubscribeUnlockDialog();
                newSubscribeUnlockDialog.A(new it8(23));
                newSubscribeUnlockDialog.show(getSupportFragmentManager(), "NewSubscribeUnlockDialog");
                break;
            case 49:
                U();
                break;
            case 50:
                T();
                break;
            case 53:
                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(androidx.lifecycle.b.a(this), "/api/video/sys/getCommonPopupApi", new TestDialogActivity$showDialog$26(null), new TestDialogActivity$showDialog$27(this, null));
                break;
            case 55:
                SimpleBookInfo simpleBookInfo = new SimpleBookInfo();
                simpleBookInfo.setBook_id("test_book_001");
                simpleBookInfo.setBook_pic("https://www.baidu.com/img/PCtm_d9c8750bed0b3c7d089fa71aee8040b08080f4a.png");
                simpleBookInfo.setBook_name("Recommended Book");
                simpleBookInfo.setT_book_id("test_t_book_001");
                new w42(this, simpleBookInfo, new it8(24)).show();
                break;
            case 56:
                SimpleBookInfo simpleBookInfo2 = new SimpleBookInfo();
                simpleBookInfo2.setBook_id("test_book_002");
                simpleBookInfo2.setBook_pic("https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750");
                simpleBookInfo2.setBook_name("Delayed Landing Book");
                simpleBookInfo2.setT_book_id("test_t_book_002");
                new x42(this, simpleBookInfo2, new it8(25)).show();
                break;
            case 57:
                Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.f("api/video/book/getPlayerRecommendV2", new TestDialogActivity$showDialog$30(this, null));
                break;
            case 58:
                PlayRetainBean playRetainBeanP = P();
                ExitRetainRewardDialog exitRetainRewardDialog = new ExitRetainRewardDialog();
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable("extra_param_retain_bean", playRetainBeanP);
                bundle3.putSerializable("extra_param_current_entity", J());
                bundle3.putString("play_trace_id", "test_trace_id");
                exitRetainRewardDialog.setArguments(bundle3);
                exitRetainRewardDialog.show(getSupportFragmentManager(), "ExitRetainRewardDialog");
                break;
            case 59:
                ExitPlayRetainDialog exitPlayRetainDialog = new ExitPlayRetainDialog();
                Bundle bundle4 = new Bundle();
                bundle4.putSerializable("extra_param_retain_bean", P());
                bundle4.putSerializable("extra_param_current_entity", J());
                bundle4.putString("play_trace_id", "test_trace_id");
                exitPlayRetainDialog.setArguments(bundle4);
                exitPlayRetainDialog.z(new i7a(7));
                exitPlayRetainDialog.show(getSupportFragmentManager(), "ExitPlayRetainDialog");
                break;
            case 60:
                RecommendBook recommendBookH = H();
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = new BeforeCompleteRecommendDialog();
                Bundle bundle5 = new Bundle();
                bundle5.putSerializable("book", recommendBookH);
                bundle5.putSerializable("episodeEntity", J());
                bundle5.putInt("dialogType", Intrinsics.b(l8c.m().t(), "single") ? 1 : 2);
                bundle5.putString("play_trace_id", "test_trace_id");
                beforeCompleteRecommendDialog.setArguments(bundle5);
                beforeCompleteRecommendDialog.show(getSupportFragmentManager(), "BeforeCompleteRecommendDialog");
                break;
            case 61:
                WebCustomDialog webCustomDialog = new WebCustomDialog();
                Bundle bundle6 = new Bundle();
                bundle6.putInt("SHOW_TYPE", 1);
                webCustomDialog.setArguments(bundle6);
                webCustomDialog.show(getSupportFragmentManager(), "WebCustomDialog");
                break;
            case 62:
                ComebackInfo comebackInfo = new ComebackInfo(System.currentTimeMillis(), "Welcome Back!", 3600, null, null, null, false, 120, null);
                ComebackWebDialog comebackWebDialog = new ComebackWebDialog();
                Bundle bundle7 = new Bundle();
                bundle7.putSerializable("COMEBACK_INFO", comebackInfo);
                comebackWebDialog.setArguments(bundle7);
                comebackWebDialog.show(getSupportFragmentManager(), "ComebackWebDialog");
                break;
            case 63:
                Lazy lazy4 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.d("/api/video/sys/getCommonPopupApi", new TestDialogActivity$showDialog$36(null), new TestDialogActivity$showDialog$37(this, null));
                break;
            case 64:
                Lazy lazy5 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.d("/api/video/sys/getCommonPopupApi", new TestDialogActivity$showDialog$38(null), new TestDialogActivity$showDialog$39(this, null));
                break;
            case 65:
                p57.h("test_page", "test_scene", new IAPGiftActiveInfo(1, 100, "Special Gift for You!", "Claim your free coins now", null, null, null, null, null, "https://www.example.com/gift", null, null, null, 7664, null), null, null, null, null, null, null).show(getSupportFragmentManager(), "IAPGiftWebDialog");
                break;
            case 66:
                InteractCatalogBean interactCatalogBean = new InteractCatalogBean("chapter_1");
                interactCatalogBean.setChapter_name("Chapter 1");
                interactCatalogBean.setSerial_number(1);
                interactCatalogBean.set_lock(0);
                interactCatalogBean.set_Playing(true);
                Unit unit = Unit.a;
                InteractCatalogBean interactCatalogBean2 = new InteractCatalogBean("chapter_2");
                interactCatalogBean2.setChapter_name("Chapter 2");
                interactCatalogBean2.setSerial_number(2);
                interactCatalogBean2.set_lock(1);
                InteractCatalogBean interactCatalogBean3 = new InteractCatalogBean("chapter_3");
                interactCatalogBean3.setChapter_name("Chapter 3");
                interactCatalogBean3.setSerial_number(3);
                interactCatalogBean3.set_lock(1);
                cd1.k(interactCatalogBean, interactCatalogBean2, interactCatalogBean3);
                CatalogDialog2 catalogDialog2 = new CatalogDialog2();
                it8 it8Var = new it8(26);
                catalogDialog2.w = it8Var;
                EpisodeCatalogFragment episodeCatalogFragmentZ = catalogDialog2.z();
                if (episodeCatalogFragmentZ != null) {
                    episodeCatalogFragmentZ.j = it8Var;
                }
                catalogDialog2.show(getSupportFragmentManager(), "CatalogDialog2");
                break;
            case 67:
                InteractCatalogBean interactCatalogBean4 = new InteractCatalogBean("chapter_1");
                interactCatalogBean4.setChapter_name("Chapter 1");
                interactCatalogBean4.setSerial_number(1);
                interactCatalogBean4.set_lock(0);
                interactCatalogBean4.set_Playing(true);
                Unit unit2 = Unit.a;
                InteractCatalogBean interactCatalogBean5 = new InteractCatalogBean("chapter_2");
                interactCatalogBean5.setChapter_name("Chapter 2");
                interactCatalogBean5.setSerial_number(2);
                interactCatalogBean5.set_lock(1);
                ArrayList arrayListK = cd1.k(interactCatalogBean4, interactCatalogBean5);
                InteractCatalogDialog interactCatalogDialog = new InteractCatalogDialog();
                Bundle bundleC = yz0.c("t_book_id", "test_t_book_id", "book_id", "test_book_id");
                bundleC.putInt("update_status", 1);
                bundleC.putString("update_time_text", "2024-01-01");
                bundleC.putString("chapter_id", "chapter_1");
                bundleC.putSerializable("catalogList", arrayListK);
                interactCatalogDialog.setArguments(bundleC);
                it8 it8Var2 = new it8(27);
                interactCatalogDialog.v = it8Var2;
                InteractCatalogFragment interactCatalogFragmentY = interactCatalogDialog.y();
                if (interactCatalogFragmentY != null) {
                    interactCatalogFragmentY.f = it8Var2;
                }
                interactCatalogDialog.show(getSupportFragmentManager(), "InteractCatalogDialog");
                break;
            case 68:
                w supportFragmentManager3 = getSupportFragmentManager();
                supportFragmentManager3.getClass();
                yzb.L(this, supportFragmentManager3, "69a26d5c519e5b67522b86b7", "1", CatalogOpenType.READ);
                break;
            case 69:
                w supportFragmentManager4 = getSupportFragmentManager();
                supportFragmentManager4.getClass();
                qhc.V(this, supportFragmentManager4, "6985c3b9b137bf6271735932", "1", CatalogOpenType.READ);
                break;
            case 70:
                PlayerQualityDialog playerQualityDialog = new PlayerQualityDialog();
                List listI = cd1.i(Float.valueOf(720.0f), Float.valueOf(1080.0f), Float.valueOf(1440.0f), Float.valueOf(2160.0f));
                listI.getClass();
                playerQualityDialog.f2190i = listI;
                playerQualityDialog.j = 1080.0f;
                playerQualityDialog.k = 2;
                playerQualityDialog.l = true;
                playerQualityDialog.m = 0;
                playerQualityDialog.show(getSupportFragmentManager(), "PlayerQualityDialog");
                break;
            case 71:
                if (!u8b.n(this)) {
                    PlayerSpeedRateDialog playerSpeedRateDialog = new PlayerSpeedRateDialog();
                    playerSpeedRateDialog.f2194i = 1.0f;
                    playerSpeedRateDialog.j = 0;
                    playerSpeedRateDialog.g = new it8(29);
                    playerSpeedRateDialog.show(getSupportFragmentManager(), "PlayerSpeedRateDialog");
                } else {
                    PlayerSpeedLandDialog playerSpeedLandDialog = new PlayerSpeedLandDialog();
                    playerSpeedLandDialog.d = 1.0f;
                    playerSpeedLandDialog.f = new it8(28);
                    playerSpeedLandDialog.show(getSupportFragmentManager(), "PlayerSpeedLandDialog");
                }
                break;
            case 72:
                if (!u8b.n(this)) {
                    PlayerSpeedRateDialog playerSpeedRateDialog2 = new PlayerSpeedRateDialog();
                    playerSpeedRateDialog2.f2194i = 1.0f;
                    playerSpeedRateDialog2.j = 0;
                    playerSpeedRateDialog2.g = new s8a(1);
                    playerSpeedRateDialog2.show(getSupportFragmentManager(), "PlayerSpeedRateDialog");
                } else {
                    PlayerSpeedLandDialog playerSpeedLandDialog2 = new PlayerSpeedLandDialog();
                    playerSpeedLandDialog2.d = 1.0f;
                    playerSpeedLandDialog2.f = new s8a(i4);
                    playerSpeedLandDialog2.show(getSupportFragmentManager(), "PlayerSpeedLandDialog");
                }
                break;
            case 73:
                List listI2 = cd1.i("en", "es", "ja", "ko", "fr", "zh", "th", "in", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "pt", "hi", "tr", "fil", "ja", "ko", "es", "fr");
                PlayerSubtitleDialog playerSubtitleDialog = new PlayerSubtitleDialog();
                Bundle bundle8 = new Bundle();
                bundle8.putStringArrayList("arg_items", listI2 != null ? new ArrayList<>(listI2) : null);
                bundle8.putString("arg_cur_option", "zh");
                bundle8.putInt("arg_view_strategy", 0);
                playerSubtitleDialog.setArguments(bundle8);
                playerSubtitleDialog.A(new s8a(2));
                playerSubtitleDialog.show(getSupportFragmentManager(), "PlayerSubtitleDialog");
                break;
            case 74:
                List listI3 = cd1.i("en", "es", "ja", "ko", "fr", "zh", "th", "in", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "pt", "hi", "tr", "fil", "ja", "ko", "es", "fr");
                PlayerAudioDialog playerAudioDialog = new PlayerAudioDialog();
                Bundle bundle9 = new Bundle();
                bundle9.putStringArrayList("arg_items", listI3 != null ? new ArrayList<>(listI3) : null);
                bundle9.putString("arg_cur_option", "zh");
                bundle9.putInt("arg_view_strategy", 0);
                playerAudioDialog.setArguments(bundle9);
                playerAudioDialog.z(new s8a(3));
                playerAudioDialog.show(getSupportFragmentManager(), "PlayerAudioDialog");
                break;
            case BANNER_SIZE_NEGOTIATED_VALUE:
                PlayerMoreDialog playerMoreDialog = new PlayerMoreDialog();
                PlayerMoreDialog.A(playerMoreDialog, 1, 1.0f, "1080p", 32);
                playerMoreDialog.show(getSupportFragmentManager(), "PlayerMoreDialog");
                break;
            case 79:
                i7a i7aVar = new i7a(8);
                s8a s8aVar = new s8a(4);
                if (getLifecycle().b() == Lifecycle$State.RESUMED) {
                    ContinueToWatchTopHintDialog continueToWatchTopHintDialog = new ContinueToWatchTopHintDialog();
                    continueToWatchTopHintDialog.g = "Continue watching from where you left off?";
                    continueToWatchTopHintDialog.f2179h = i7aVar;
                    continueToWatchTopHintDialog.f2180i = s8aVar;
                    w supportFragmentManager5 = getSupportFragmentManager();
                    supportFragmentManager5.getClass();
                    continueToWatchTopHintDialog.D(supportFragmentManager5);
                    break;
                }
                break;
            case 80:
                kl4.w(this, "Experience HD quality for the best viewing experience!", 1, false, new i7a(9), new s8a(i2), null, 200);
                break;
            case 81:
                InteractEntity interactEntity = new InteractEntity(1000, 500, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108860, null);
                interactEntity.setBook_id("test_book_id");
                interactEntity.setChapter_id("test_chapter_id");
                interactEntity.setT_book_id("test_t_book_id");
                interactEntity.setSerial_number(1);
                t31 t31Var = new t31(this, interactEntity);
                t31Var.k = new i7a(10);
                t31Var.r(new i7a(11));
                t31Var.show();
                break;
            case 82:
                z15 z15Var = new z15(this);
                z15Var.r(new i7a(12));
                z15Var.show();
                break;
            case 83:
                xm1 xm1Var2 = new xm1((Context) this);
                String string5 = getString(R.string.notice_notification_permission_desc);
                string5.getClass();
                ((ek2) xm1Var2.f4572i.getValue()).r.setText(string5);
                xm1Var2.s(new r8a(this, 1));
                xm1Var2.show();
                break;
            case 84:
                w supportFragmentManager6 = getSupportFragmentManager();
                supportFragmentManager6.getClass();
                EpisodeVoteDialog episodeVoteDialog = new EpisodeVoteDialog();
                Bundle bundle10 = new Bundle();
                Arguments arguments = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
                arguments.setShowViewFullRank(false);
                arguments.setBookId("66cfff26996a9ed8b1032b1a");
                arguments.setVoteId("697465df126150fa6e09c825");
                arguments.setCoverClickable(true);
                arguments.setHall(true);
                Unit unit3 = Unit.a;
                bundle10.putParcelable("argument_extra", arguments);
                episodeVoteDialog.setArguments(bundle10);
                episodeVoteDialog.D(supportFragmentManager6);
                break;
            case 85:
                x71 x71Var = new x71();
                int i6 = w71.l;
                iw6.W(this, x71Var);
                break;
            case 86:
                new mjb(this, new VoteExpiredPopup("Voting Ended", "This vote has ended. Thank you for participating!", "OK", null, false), false).show();
                break;
            case 87:
                new w71((Context) this).show();
                break;
            case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
                w supportFragmentManager7 = getSupportFragmentManager();
                supportFragmentManager7.getClass();
                VoteRuleDialog voteRuleDialog = new VoteRuleDialog();
                Bundle bundle11 = new Bundle();
                bundle11.putString("content", "These are the voting rules:\n\n1. Each user can vote once per day.\n2. Votes are final and cannot be changed.\n3. Winners will be announced weekly.");
                voteRuleDialog.setArguments(bundle11);
                voteRuleDialog.D(supportFragmentManager7);
                break;
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                new BillRecordFilterDialog().show(getSupportFragmentManager(), "BillRecordFilterDialog");
                break;
            case 90:
                new w71(this, new cgb("Unlock VIP Benefits", "Read VIP novels free for a limited time", "Valid for 7 days after activation", "Got it", new i7a(14), new i7a(15), new i7a(16))).show();
                break;
            case 91:
                SkuDetail skuDetail = new SkuDetail(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
                skuDetail.setGid(1001);
                skuDetail.setType(0);
                skuDetail.setChannel_id(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE);
                skuDetail.setGname("500 Coins");
                skuDetail.setCoins(500);
                skuDetail.setBonus(100);
                skuDetail.setOriginal_coins(500);
                skuDetail.setPrice("4.99");
                skuDetail.setProduct_id("coin_pack_500");
                skuDetail.setWeb_product_id("web_coin_pack_500");
                skuDetail.setRate_tag(1);
                skuDetail.set_select(1);
                skuDetail.setPic("https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750");
                skuDetail.setMark("Hot");
                skuDetail.setCancel_pay_retain_status(1);
                skuDetail.setCount_down(3600);
                skuDetail.setVip_type(0);
                skuDetail.setImmediately_text("Buy Now");
                skuDetail.setIap_text("Bonus 100 coins");
                skuDetail.setFlowing_light(true);
                WebPayConfig webPayConfig = new WebPayConfig();
                WebPayConfig.WebSkuDetail webSkuDetail = new WebPayConfig.WebSkuDetail();
                webSkuDetail.setGid(skuDetail.getGid());
                webSkuDetail.setProductId(skuDetail.getProduct_id());
                webSkuDetail.setCoins(skuDetail.getCoins());
                webSkuDetail.setBonus(skuDetail.getBonus());
                webSkuDetail.setVipSubTitle(skuDetail.getVip_sub());
                String identifier = skuDetail.getIdentifier();
                if (identifier == null) {
                    identifier = "";
                }
                webSkuDetail.setOfferId(identifier);
                String basePlanId = skuDetail.getBasePlanId();
                if (basePlanId == null) {
                    basePlanId = "";
                }
                webSkuDetail.setBasePlanId(basePlanId);
                webSkuDetail.setSub(skuDetail.getVip_type() > 0);
                String promotion_price = skuDetail.getPromotion_price();
                if (promotion_price == null) {
                    promotion_price = "3.99";
                }
                webSkuDetail.setDiscountPrice("$".concat(promotion_price));
                webSkuDetail.setShowPrice("$" + skuDetail.getPrice());
                webSkuDetail.setReportPrice(Integer.valueOf(skuDetail.calculatePriceAmount()));
                webSkuDetail.setCurrency(AppConstants.CURRENCY_TYPE);
                webSkuDetail.setPriceMicros(4990000L);
                webSkuDetail.setVipType(Integer.valueOf(skuDetail.getVip_type()));
                webSkuDetail.setPromotionNum(skuDetail.getPromotion_num());
                String order_source = skuDetail.getOrder_source();
                if (order_source == null) {
                    order_source = "test_order_src";
                }
                webSkuDetail.setCreateOrderSrc(order_source);
                String promotion_id = skuDetail.getPromotion_id();
                if (promotion_id == null) {
                    promotion_id = "";
                }
                webSkuDetail.setDiscountId(promotion_id);
                webSkuDetail.setPayChannel(0);
                webPayConfig.setWebSkuDetail(webSkuDetail);
                webPayConfig.setSkuDetail(skuDetail);
                webPayConfig.setThirdPayUrl("https://test-payment.example.com/pay");
                webPayConfig.setShowThirdPayUrl("https://test-payment.example.com/show");
                webPayConfig.setOrderId("TEST_ORDER_001");
                webPayConfig.setExternalTransactionToken("");
                webPayConfig.setComplianceToken("");
                webPayConfig.setCreateOrderTime(Long.valueOf(System.currentTimeMillis()));
                PurchaseItem purchaseItem = new PurchaseItem();
                purchaseItem.setName("Google Play");
                purchaseItem.setText("Pay with Google Play");
                PurchaseItem.Companion.getClass();
                purchaseItem.setType(lc8.a());
                purchaseItem.setReport_channel(1000001);
                purchaseItem.setButton_color("#FF5E2E");
                Unit unit4 = Unit.a;
                PurchaseItem purchaseItem2 = new PurchaseItem();
                purchaseItem2.setName("Credit Card");
                purchaseItem2.setText("Visa, Mastercard");
                purchaseItem2.setJump_url("https://test-payment.example.com/pay");
                purchaseItem2.setType(lc8.b());
                purchaseItem2.setReport_channel(1000002);
                purchaseItem2.setButton_color("#FF5E2E");
                PayWays payWays = new PayWays(cd1.k(purchaseItem, purchaseItem2), new ArrayList(), 0, 0, 2, 1, "", 0, null, null, null, null, 3972, null);
                RechargeMethodV2Dialog rechargeMethodV2Dialog = new RechargeMethodV2Dialog();
                rechargeMethodV2Dialog.L(skuDetail);
                rechargeMethodV2Dialog.J(webPayConfig);
                rechargeMethodV2Dialog.K(payWays);
                w supportFragmentManager8 = getSupportFragmentManager();
                supportFragmentManager8.getClass();
                rechargeMethodV2Dialog.x(supportFragmentManager8);
                break;
            case 93:
                qd3 qd3Var = new qd3(this);
                qd3Var.p();
                qd3Var.show();
                break;
            case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                SkuDetail skuDetail2 = new SkuDetail(0, 0, null, null, 0, 0, 0, null, null, null, 0, 0, null, 0, 0, null, null, null, 0, false, false, 0, null, null, null, 0, null, null, 0, null, false, 0, null, null, 0, null, 0, null, null, null, null, 0, false, null, null, null, null, null, -1, 65535, null);
                skuDetail2.setGid(1001);
                skuDetail2.setType(0);
                skuDetail2.setChannel_id(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE);
                skuDetail2.setGname("500 Coins");
                skuDetail2.setCoins(500);
                skuDetail2.setBonus(100);
                skuDetail2.setOriginal_coins(500);
                skuDetail2.setPrice("4.99");
                skuDetail2.setProduct_id("coin_pack_500");
                skuDetail2.setWeb_product_id("web_coin_pack_500");
                skuDetail2.setRate_tag(1);
                skuDetail2.set_select(1);
                skuDetail2.setPic("https://img2.baidu.com/it/u=2039224356,4046399458&fm=253&fmt=auto&app=138&f=PNG?w=500&h=750");
                skuDetail2.setDays(0);
                skuDetail2.setLimit_times(0);
                skuDetail2.setMark("Hot");
                skuDetail2.setVip_desc("");
                skuDetail2.setVip_sub("");
                skuDetail2.setCancel_pay_retain_status(1);
                skuDetail2.setCount_down(3600);
                skuDetail2.setVip_type(0);
                skuDetail2.setProduct_image("");
                skuDetail2.setImmediately_text("Buy Now");
                skuDetail2.setSign_reward_total_text("sign_reward_total_text");
                skuDetail2.setIap_text("Bonus 100 coins");
                skuDetail2.setFlowing_light(true);
                WebPayConfig webPayConfig2 = new WebPayConfig();
                WebPayConfig.WebSkuDetail webSkuDetail2 = new WebPayConfig.WebSkuDetail();
                webSkuDetail2.setGid(skuDetail2.getGid());
                webSkuDetail2.setProductId(skuDetail2.getProduct_id());
                webSkuDetail2.setCoins(skuDetail2.getCoins());
                webSkuDetail2.setBonus(skuDetail2.getBonus());
                webSkuDetail2.setVipSubTitle(skuDetail2.getVip_sub());
                String identifier2 = skuDetail2.getIdentifier();
                if (identifier2 == null) {
                    identifier2 = "";
                }
                webSkuDetail2.setOfferId(identifier2);
                String basePlanId2 = skuDetail2.getBasePlanId();
                if (basePlanId2 == null) {
                    basePlanId2 = "";
                }
                webSkuDetail2.setBasePlanId(basePlanId2);
                webSkuDetail2.setSub(skuDetail2.getVip_type() > 0);
                String promotion_price2 = skuDetail2.getPromotion_price();
                if (promotion_price2 == null) {
                    promotion_price2 = "3.99";
                }
                webSkuDetail2.setDiscountPrice("$".concat(promotion_price2));
                webSkuDetail2.setShowPrice("$" + skuDetail2.getPrice());
                webSkuDetail2.setReportPrice(Integer.valueOf(skuDetail2.calculatePriceAmount()));
                webSkuDetail2.setCurrency(AppConstants.CURRENCY_TYPE);
                webSkuDetail2.setPriceMicros(4990000L);
                webSkuDetail2.setVipType(Integer.valueOf(skuDetail2.getVip_type()));
                webSkuDetail2.setPromotionNum(skuDetail2.getPromotion_num());
                String order_source2 = skuDetail2.getOrder_source();
                if (order_source2 == null) {
                    order_source2 = "test_order_src";
                }
                webSkuDetail2.setCreateOrderSrc(order_source2);
                String promotion_id2 = skuDetail2.getPromotion_id();
                if (promotion_id2 == null) {
                    promotion_id2 = "";
                }
                webSkuDetail2.setDiscountId(promotion_id2);
                webSkuDetail2.setPayChannel(0);
                webPayConfig2.setWebSkuDetail(webSkuDetail2);
                webPayConfig2.setSkuDetail(skuDetail2);
                webPayConfig2.setThirdPayUrl("https://test-payment.example.com/pay");
                webPayConfig2.setShowThirdPayUrl("https://test-payment.example.com/show");
                webPayConfig2.setOrderId("TEST_ORDER_001");
                webPayConfig2.setExternalTransactionToken("");
                webPayConfig2.setComplianceToken("");
                webPayConfig2.setCreateOrderTime(Long.valueOf(System.currentTimeMillis()));
                RechargeMethodDialog rechargeMethodDialog = new RechargeMethodDialog();
                rechargeMethodDialog.F(skuDetail2);
                rechargeMethodDialog.E(webPayConfig2);
                w supportFragmentManager9 = getSupportFragmentManager();
                supportFragmentManager9.getClass();
                rechargeMethodDialog.x(supportFragmentManager9);
                break;
            case 95:
                new un8(this, "test_order_001", "", null).show();
                break;
            case 96:
                w supportFragmentManager10 = getSupportFragmentManager();
                supportFragmentManager10.getClass();
                com.newleaf.app.android.victor.share.ui.a.b(supportFragmentManager10, "Share with Friends", "Check out this amazing story!", new s8a(6), new s8a(7));
                break;
            case 97:
                if (S().l().getValue() != null) {
                    S().A(O());
                    NovelWatchAdDialog novelWatchAdDialog = new NovelWatchAdDialog();
                    novelWatchAdDialog.I(new r8a(this, i3));
                    novelWatchAdDialog.show(getSupportFragmentManager(), "NovelWatchAdDialog");
                } else {
                    S().d0("6985c3b9b137bf6271735932", "");
                }
                break;
            case 98:
                if (S().l().getValue() != null) {
                    BookRechargeDialog bookRechargeDialog = new BookRechargeDialog();
                    Bundle bundle12 = new Bundle();
                    bundle12.putInt("entry_type", 4);
                    bookRechargeDialog.setArguments(bundle12);
                    bookRechargeDialog.show(getSupportFragmentManager(), "BookRechargeDialog");
                } else {
                    S().d0("6985c3b9b137bf6271735932", "");
                }
                break;
            case 99:
                w supportFragmentManager11 = getSupportFragmentManager();
                supportFragmentManager11.getClass();
                BookIntroductionDialog bookIntroductionDialog = new BookIntroductionDialog();
                Bundle bundle13 = new Bundle();
                bundle13.putString("introduction", "This is a test book introduction. It tells the story of a brave hero on an epic adventure. Read more to discover what happens next!");
                bookIntroductionDialog.setArguments(bundle13);
                bookIntroductionDialog.show(supportFragmentManager11, "NovelIntroductionDialog");
                break;
            case 100:
                nba.f();
                ReadSettingDialog readSettingDialog = new ReadSettingDialog();
                readSettingDialog.z(new i7a(18));
                readSettingDialog.show(getSupportFragmentManager(), "ReadSettingDialog");
                break;
            case 101:
                Q().R = M();
                InteractNewRechargeDialog interactNewRechargeDialog = new InteractNewRechargeDialog();
                interactNewRechargeDialog.M(new lm4(11));
                interactNewRechargeDialog.show(getSupportFragmentManager(), "InteractNewRechargeDialog");
                break;
            case 102:
                InteractEntity interactEntityL = L();
                UnlockModelBean unlockModelBeanO2 = O();
                Q().s = interactEntityL;
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarQ = Q();
                unlockModelBeanO2.getClass();
                aVarQ.R = unlockModelBeanO2;
                InteractNewSubscribeUnlockDialog interactNewSubscribeUnlockDialog = new InteractNewSubscribeUnlockDialog();
                interactNewSubscribeUnlockDialog.B(new s8a(8));
                interactNewSubscribeUnlockDialog.show(getSupportFragmentManager(), "InteractNewSubscribeUnlockDialog");
                break;
            case 103:
                UnlockModelBean unlockModelBeanO3 = O();
                InteractEntity interactEntityL2 = L();
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarQ2 = Q();
                unlockModelBeanO3.getClass();
                aVarQ2.R = unlockModelBeanO3;
                Q().s = interactEntityL2;
                InteractNewWatchAdDialog interactNewWatchAdDialog = new InteractNewWatchAdDialog();
                interactNewWatchAdDialog.I(new r8a(this, 3));
                w supportFragmentManager12 = getSupportFragmentManager();
                supportFragmentManager12.getClass();
                interactNewWatchAdDialog.D(supportFragmentManager12);
                break;
            case 104:
                UnlockModelBean unlockModelBeanN = N();
                InteractEntity interactEntityL3 = L();
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarQ3 = Q();
                unlockModelBeanN.getClass();
                aVarQ3.R = unlockModelBeanN;
                Q().s = interactEntityL3;
                InteractNewAdAndSubUnlockDialog interactNewAdAndSubUnlockDialog = new InteractNewAdAndSubUnlockDialog();
                interactNewAdAndSubUnlockDialog.B(new s8a(9));
                interactNewAdAndSubUnlockDialog.show(getSupportFragmentManager(), "NewAdAndSubUnlockDialog");
                break;
            case 106:
                ar5 ar5Var = new ar5(this);
                ar5Var.s();
                ar5Var.u();
                ar5Var.t();
                ar5Var.q(new ph6(ar5Var, 22));
                ar5Var.r(new iy4(ar5Var));
                ar5Var.show();
                break;
            case 107:
                ejb ejbVar = new ejb(this, new CloseVotePopup("test_vote_id", "Voting Ended", "This voting event has ended. Thank you for participating!", "Remind Me", "Close", 0));
                ejbVar.show();
                ejbVar.p(new i7a(20));
                break;
            case 108:
                ((com.newleaf.app.android.victor.common.vote.v2.c) this.H.getValue()).l("693bc4306c8ec7551a0a60fd", "ROund 5 winner");
                break;
            case 109:
                w supportFragmentManager13 = getSupportFragmentManager();
                supportFragmentManager13.getClass();
                com.newleaf.app.android.victor.hall.discover.dialog.b.a(this, supportFragmentManager13, getLifecycle(), "discover", "6979ee3e72140eedc809613c", 1, "playTraceId", "reportInfo", null, null, 768);
                break;
            case 110:
                new tj1(this, new PlayCompletedFeedBack.CompleteBook("6979ee3e72140eedc809613c", "Test Book Title", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg")).show();
                break;
            case 111:
                new vj1(this, true, new PlayCompletedFeedbackCouponsBean.CouponInfo(1, "6979ee3e72140eedc809613c", "6979ee3e72140eedc809613c", "Test Book", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", StatisticData.ERROR_CODE_NOT_FOUND, 1675728000000L, 10000L, 0, false, 1675728000000L, 0L, VttCssStyle.STYLE_HAS_SHADOW_WIDTH, null), new PlayCompletedFeedBack.CompleteBook("6979ee3e72140eedc809613c", "Test Book Title", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg")).show();
                break;
            case 112:
                gc1.m(getSupportFragmentManager(), new NegativeFeedBackBookInfo("6979ee3e72140eedc809613c", 0, 1, 1, "Test Book Title", "https://v-mps.crazymaplestudios.com/images/a5843b50-5207-11ef-a96f-c3bf05c2bf9d.jpg", null, null, 0, 0, null, null, 0, 8130, null), new s8a(10), null);
                break;
            case 113:
                Cast cast = new Cast("690d93e67136c22b390d7b47", "yk8888英语", "https://v-mps.crazymaplestudios.com/images/90394110-cf50-11f0-84ad-6b5693b490dc.jpg", 0, 0, 1, null);
                Cast cast2 = new Cast("697c6099c75d82797206e3a4", "bed one impossible deal: she'll pose as", "https://v-mps.crazymaplestudios.com/images/c7ea98b0-fdaf-11f0-84ad-6b5693b490dc.jpg", 0, 0, 1, null);
                Cast cast3 = new Cast("6960b8a37377085e1806f42a", "The Dust of the Azure Dragon", "https://v-mps.crazymaplestudios.com/images/88a128b0-f1f5-11f0-84ad-6b5693b490dc.jpg", 0, 0, 1, null);
                PlayletEntity playletEntity = new PlayletEntity("6979ee3e72140eedc809613c", 0, "adult_content_remind_text", null);
                w supportFragmentManager14 = getSupportFragmentManager();
                supportFragmentManager14.getClass();
                mq5.W(supportFragmentManager14, "discover", "chap_play_scene", "player", "690d93e67136c22b390d7b47", cd1.e(cast, cast2, cast3), playletEntity, 0, "{\n  \"is_manual\" : 1,\n  \"recall_level\" : \"\",\n  \"show_session_id\" : \"f2aa8bce-75db-4a90-aa73-2af2d7fdda52\",\n  \"data_page\" : 1\n}", new i7a(22));
                break;
            case 114:
                PlayletEntity playletEntity2 = new PlayletEntity("6979ee3e72140eedc809613c", 0, "adult_content_remind_text", null);
                TagBean tagBean = new TagBean("TaId", "This is tagName", cd1.i(1, 2, 3, 4, 5));
                w supportFragmentManager15 = getSupportFragmentManager();
                supportFragmentManager15.getClass();
                n39.H(supportFragmentManager15, "discover", "chap_play_scene", "player", tagBean, playletEntity2, 0, 1, new i7a(23));
                break;
            case 115:
                int i7 = o17.n;
                mq5.X(this);
                break;
            case GZIP_ENCODE_ERROR_VALUE:
                RecommendData recommendDataK = K();
                BookChapterEntity bookChapterEntityI = I();
                ExitRecommendDialog exitRecommendDialog = new ExitRecommendDialog();
                Bundle bundle14 = new Bundle();
                bundle14.putSerializable("key_recommend_data", recommendDataK);
                bundle14.putString("key_referrer_story_id", bookChapterEntityI.getBook_id());
                bundle14.putString("key_referrer_chap_id", bookChapterEntityI.getChapter_id());
                bundle14.putInt("key_referrer_chap_order_id", bookChapterEntityI.getSequence());
                bundle14.putString("key_play_trace_id", "test_trace_id");
                exitRecommendDialog.setArguments(bundle14);
                int i8 = 3;
                exitRecommendDialog.B(new ve3(exitRecommendDialog, i8));
                exitRecommendDialog.C(new rq(i8));
                exitRecommendDialog.show(getSupportFragmentManager(), "ExitRecommendDialog");
                break;
            case ASSET_FAILED_STATUS_CODE_VALUE:
                int i9 = t31.m;
                s57.m(this);
                break;
            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                Intent intent = new Intent(this, (Class<?>) EmailCodeActivity.class);
                intent.putExtra("email", "test_user@example.com");
                intent.putExtra("fromPage", "from_register");
                intent.putExtra("scene", "test_dialog_scene");
                intent.putExtra("userScene", "profile_main");
                intent.putExtra("pageName", "test_dialog_email_code");
                startActivity(intent);
                break;
            case JSON_ENCODE_ERROR_VALUE:
                Intent intent2 = new Intent(this, (Class<?>) EmailPasswordSettingActivity.class);
                intent2.putExtra("email", "test_user@example.com");
                intent2.putExtra("emailCode", "1234");
                intent2.putExtra("fromPage", "from_register");
                intent2.putExtra("scene", "test_dialog_scene");
                intent2.putExtra("userScene", "profile_main");
                intent2.putExtra("pageName", "test_dialog_email_password_setting");
                startActivity(intent2);
                break;
            case 120:
                Intent intent3 = new Intent(this, (Class<?>) EmailSuccessActivity.class);
                intent3.putExtra("fromPage", "from_register");
                intent3.putExtra("email", "test_user@example.com");
                intent3.putExtra("pageName", "test_dialog_email_success");
                intent3.putExtra("scene", "test_dialog_scene");
                intent3.putExtra("rewardCoins", 100);
                startActivity(intent3);
                break;
            case TPAT_ERROR_VALUE:
                Intent intent4 = new Intent(this, (Class<?>) EnterEmailActivity.class);
                intent4.putExtra("_pre_page_name", "test_dialog");
                intent4.putExtra("userScene", "profile_main");
                intent4.putExtra("sceneName", "main_scene");
                startActivity(intent4);
                break;
            case INVALID_ADS_ENDPOINT_VALUE:
                Intent intent5 = new Intent(this, (Class<?>) EmailLoginActivityV2.class);
                intent5.putExtra("_pre_page_name", "test_dialog");
                intent5.putExtra("userScene", "profile_main");
                intent5.putExtra("sceneName", "main_scene");
                intent5.putExtra("email", "test_user@example.com");
                intent5.putExtra("pageName", "test_dialog_email_login");
                startActivity(intent5);
                break;
            case INVALID_RI_ENDPOINT_VALUE:
                Intent intent6 = new Intent(this, (Class<?>) BindEmailActivityV3.class);
                intent6.putExtra("fromPage", "from_bind_email");
                intent6.putExtra("scene", "test_dialog_scene");
                intent6.putExtra("userScene", "profile_main");
                startActivity(intent6);
                break;
            case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                w supportFragmentManager16 = getSupportFragmentManager();
                supportFragmentManager16.getClass();
                k53.m(supportFragmentManager16);
                break;
            case INVALID_METRICS_ENDPOINT_VALUE:
                s8a s8aVar2 = new s8a(11);
                pm0 pm0Var = new pm0(this, BindPhoneErrorDialog$State.ERROR, "This phone number is already bound to another account.", "OK");
                pm0Var.k = s8aVar2;
                pm0Var.show();
                break;
            case 126:
                w supportFragmentManager17 = getSupportFragmentManager();
                supportFragmentManager17.getClass();
                ll4.K(supportFragmentManager17, new s8a(12));
                break;
        }
    }

    public final void X() {
        ((w46) this.G.getValue()).h(null, null, new TestDialogActivity$showRewardGuideDialog$1(this, null));
    }
}
