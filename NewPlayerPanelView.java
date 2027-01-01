package com.newleaf.app.android.victor.player.newunlock;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$CmsAdPageName;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.ad.e;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.bean.UnlockPanelBean;
import com.newleaf.app.android.victor.player.bean.VipOuterDisplayInfo;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.b16;
import defpackage.c47;
import defpackage.d12;
import defpackage.d47;
import defpackage.dd1;
import defpackage.ds5;
import defpackage.e15;
import defpackage.e47;
import defpackage.ee1;
import defpackage.f47;
import defpackage.fo8;
import defpackage.g47;
import defpackage.g61;
import defpackage.gc1;
import defpackage.gf8;
import defpackage.goa;
import defpackage.h47;
import defpackage.hc;
import defpackage.i47;
import defpackage.ib;
import defpackage.j47;
import defpackage.ji1;
import defpackage.k17;
import defpackage.k47;
import defpackage.ki;
import defpackage.ks6;
import defpackage.l47;
import defpackage.lb0;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.m47;
import defpackage.mr6;
import defpackage.n39;
import defpackage.n47;
import defpackage.na4;
import defpackage.nc8;
import defpackage.o47;
import defpackage.oc2;
import defpackage.p47;
import defpackage.pq1;
import defpackage.r55;
import defpackage.rea;
import defpackage.rl9;
import defpackage.rua;
import defpackage.sc8;
import defpackage.sta;
import defpackage.t57;
import defpackage.te6;
import defpackage.tq4;
import defpackage.tta;
import defpackage.u8b;
import defpackage.uc;
import defpackage.w7b;
import defpackage.web;
import defpackage.wj1;
import defpackage.xbb;
import defpackage.xc;
import defpackage.xl0;
import defpackage.xt6;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.xz8;
import defpackage.ya;
import defpackage.yz0;
import defpackage.z02;
import defpackage.z69;
import defpackage.zb0;
import defpackage.zr1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005JKLMNB\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR0\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00101\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010F¨\u0006O"}, d2 = {"Lcom/newleaf/app/android/victor/player/newunlock/NewPlayerPanelView;", "Landroid/widget/FrameLayout;", "", "Lnc8;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lweb;", "getBottomBalancePanelBinding", "()Lweb;", "Lkotlin/Function2;", "", "", "closeClick", "setCloseClick", "(Lkotlin/jvm/functions/Function2;)V", "", "getHorizontalMargin", "()I", "getBottomMargin", "Lxw5;", "b", "Lxw5;", "getLoadingDialog", "()Lxw5;", "setLoadingDialog", "(Lxw5;)V", "loadingDialog", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "getCloseAction", "()Lkotlin/jvm/functions/Function1;", "setCloseAction", "(Lkotlin/jvm/functions/Function1;)V", "closeAction", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getPaySuccessAction", "()Lkotlin/jvm/functions/Function0;", "setPaySuccessAction", "(Lkotlin/jvm/functions/Function0;)V", "paySuccessAction", "e", "Z", "isSubscribe", "()Z", "setSubscribe", "(Z)V", "Lxc;", "g", "Lkotlin/Lazy;", "getAdLoadHelper", "()Lxc;", "adLoadHelper", "Lhc;", "h", "getAdButtonHelper", "()Lhc;", "adButtonHelper", "Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "getEpisodeEntity", "()Lcom/newleaf/app/android/victor/player/bean/EpisodeEntity;", "episodeEntity", "", "getReportPopPosition", "()Ljava/lang/String;", "reportPopPosition", "getReportOrderSrc", "reportOrderSrc", "i47", "k47", "h47", "g47", "j47", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewPlayerPanelView extends FrameLayout implements nc8 {
    public static final /* synthetic */ int z = 0;
    public h a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public xw5 loadingDialog;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function1 closeAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function0 paySuccessAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isSubscribe;
    public String f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy adLoadHelper;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Lazy adButtonHelper;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SkuDetail f2212i;
    public long j;
    public final long k;
    public boolean l;
    public web m;
    public ReportBean n;
    public i47 o;
    public ButtonBean p;
    public zr1 q;
    public boolean r;
    public boolean s;
    public k47 t;
    public boolean u;
    public boolean v;
    public final xbb w;
    public final e47 x;
    public final e47 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPlayerPanelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.adLoadHelper = kotlin.a.b(new ib(context, 12));
        this.adButtonHelper = kotlin.a.b(new e47(this, 2));
        this.k = 500L;
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.view_new_player_panel, this, true);
        w7bVarC.getClass();
        this.w = (xbb) w7bVarC;
        this.x = new e47(this, 5);
        this.y = new e47(this, 6);
    }

    public static void B(NewPlayerPanelView newPlayerPanelView) {
        UnlockModelBean unlockModelBean;
        Context context = newPlayerPanelView.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        int unlock_flow = 0;
        if (appCompatActivity == null) {
            newPlayerPanelView.u(false);
            return;
        }
        xl0 xl0Var = new xl0(appCompatActivity);
        h hVar = newPlayerPanelView.a;
        if (hVar != null && (unlockModelBean = hVar.l1) != null) {
            unlock_flow = unlockModelBean.getUnlock_flow();
        }
        xl0.b(xl0Var, appCompatActivity, "play_scene_", unlock_flow, !u8b.m(appCompatActivity), null, new ya(newPlayerPanelView, appCompatActivity), 184);
    }

    public static Unit a(NewPlayerPanelView newPlayerPanelView) {
        if (ji1.t()) {
            return Unit.a;
        }
        EpisodeEntity episodeEntity = newPlayerPanelView.getEpisodeEntity();
        if (episodeEntity != null) {
            newPlayerPanelView.A(episodeEntity);
        }
        newPlayerPanelView.v("click");
        return Unit.a;
    }

    public static Unit b(NewPlayerPanelView newPlayerPanelView, Activity activity, VipSkuDetail vipSkuDetail, String str) {
        String chapter_id;
        String book_id;
        PlayletEntity playletEntity;
        h hVar = newPlayerPanelView.a;
        if (hVar != null && (playletEntity = hVar.E) != null) {
            playletEntity.setVip_status(1);
        }
        EpisodeEntity episodeEntity = newPlayerPanelView.getEpisodeEntity();
        String str2 = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
        EpisodeEntity episodeEntity2 = newPlayerPanelView.getEpisodeEntity();
        String str3 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        EpisodeEntity episodeEntity3 = newPlayerPanelView.getEpisodeEntity();
        t57.l(activity, "chap_play_scene", "player", str2, str3, episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null, PopPosition.VIP_RETAIN.getValue(), str, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, ((AppCompatActivity) activity).getSupportFragmentManager(), new d47(newPlayerPanelView, 1));
        return Unit.a;
    }

    public static Unit c(NewPlayerPanelView newPlayerPanelView, h hVar) {
        EpisodeEntity episodeEntity = newPlayerPanelView.getEpisodeEntity();
        if (episodeEntity != null) {
            h.V(hVar, episodeEntity.getBook_id(), false, null, null, 0, 60);
        }
        return Unit.a;
    }

    public static boolean d(NewPlayerPanelView newPlayerPanelView) {
        EpisodeEntity episodeEntity;
        h hVar = newPlayerPanelView.a;
        if (hVar == null || (episodeEntity = newPlayerPanelView.getEpisodeEntity()) == null) {
            return false;
        }
        hVar.H = null;
        String chapter_id = episodeEntity.getChapter_id();
        Integer num = (Integer) hVar.x.getValue();
        h.i0(hVar, null, chapter_id, 1, num != null ? num.intValue() : 0, null, 497);
        return true;
    }

    public static AdvUnlockEntity e(NewPlayerPanelView newPlayerPanelView) {
        EpisodeEntity episodeEntity = newPlayerPanelView.getEpisodeEntity();
        if (episodeEntity != null) {
            return episodeEntity.getAdvUnlock();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final hc getAdButtonHelper() {
        return (hc) this.adButtonHelper.getValue();
    }

    private final xc getAdLoadHelper() {
        return (xc) this.adLoadHelper.getValue();
    }

    private final int getBottomMargin() {
        if (!p()) {
            return goa.e(73.0f);
        }
        Context context = getContext();
        context.getClass();
        return u8b.m((Activity) context) ? goa.e(44.0f) : goa.e(30.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EpisodeEntity getEpisodeEntity() {
        h hVar = this.a;
        if (hVar != null) {
            return hVar.F;
        }
        return null;
    }

    private final int getHorizontalMargin() {
        if (p()) {
            return z69.c ? goa.e(24.0f) : goa.e(16.0f);
        }
        return goa.e(32.0f);
    }

    private final String getReportOrderSrc() {
        return q() ? "unlock_page_new_free_ad" : "iaa_unlock_page";
    }

    private final String getReportPopPosition() {
        return q() ? PopPosition.TRANSITION_FREE_AD.getValue() : PopPosition.IAA_UNLOCK_PAGE.getValue();
    }

    public static final boolean h(NewPlayerPanelView newPlayerPanelView) {
        xbb xbbVar = newPlayerPanelView.w;
        int bottom = xbbVar.t.getBottom();
        int height = xbbVar.y.getHeight() - newPlayerPanelView.getBottomMargin();
        RecyclerView recyclerView = xbbVar.u;
        int top = (height - bottom) - (recyclerView.getTop() - xbbVar.x.getTop());
        return top >= 0 && recyclerView.getMeasuredHeight() <= top;
    }

    public static k47 m(h hVar) {
        EpisodeEntity episodeEntity;
        if (hVar.l1.getPay_mode() != 6 || (episodeEntity = hVar.F) == null) {
            return null;
        }
        String book_id = episodeEntity.getBook_id();
        String chapter_id = episodeEntity.getChapter_id();
        if (book_id == null || book_id.length() == 0 || chapter_id == null || chapter_id.length() == 0) {
            return null;
        }
        return new k47(book_id, chapter_id);
    }

    public final void A(EpisodeEntity episodeEntity) {
        h hVar = this.a;
        if (hVar == null) {
            return;
        }
        if (hVar.l1.getPay_mode() == 4 || hVar.l1.getPay_mode() == 5 || p()) {
            xw5 xw5Var = this.loadingDialog;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            setVisibility(8);
            LiveEventBus.get("unlock_mode_change").post("");
            return;
        }
        h hVar2 = this.a;
        if (hVar2 != null && !hVar2.l1.isServiceData()) {
            xw5 xw5Var2 = this.loadingDialog;
            if (xw5Var2 != null) {
                xw5Var2.show();
            }
            h.V(hVar2, episodeEntity.getBook_id(), false, new ks6(this, 10), new r55(17, this, episodeEntity), 0, 32);
            return;
        }
        if (xxa.a.y() >= episodeEntity.getUnlock_cost()) {
            u(false);
        } else {
            ConstraintLayout constraintLayout = this.w.y;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            LiveEventBus.get("show_fast_pay_panel").post("");
        }
        c cVar = lt8.a;
        PlayletEntity playletEntity = hVar.E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        EpisodeEntity episodeEntity2 = hVar.F;
        String chapter_id = episodeEntity2 != null ? episodeEntity2.getChapter_id() : null;
        EpisodeEntity episodeEntity3 = hVar.F;
        c.S(cVar, "chap_play_scene", "unlock", book_id, chapter_id, Integer.valueOf(hVar.T(episodeEntity3 != null ? episodeEntity3.getChapter_id() : null)), 0, 96);
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        String book_id;
        String chapter_id;
        UnlockModelBean unlockModelBean;
        UnlockModelBean unlockModelBean2;
        String t_book_id;
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            int i3 = 0;
            switch (i2) {
                case 102:
                    Context context2 = getContext();
                    Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                    if (activity != null) {
                        if ((activity instanceof AppCompatActivity) && this.isSubscribe && (this.f2212i instanceof VipSkuDetail)) {
                            ReportBean reportBean = new ReportBean();
                            EpisodeEntity episodeEntity = getEpisodeEntity();
                            String str2 = "";
                            if (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) {
                                book_id = "";
                            }
                            reportBean.setBookId(book_id);
                            EpisodeEntity episodeEntity2 = getEpisodeEntity();
                            if (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
                                chapter_id = "";
                            }
                            reportBean.setChapterId(chapter_id);
                            EpisodeEntity episodeEntity3 = getEpisodeEntity();
                            reportBean.setChapterOrderId(episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : 0);
                            EpisodeEntity episodeEntity4 = getEpisodeEntity();
                            if (episodeEntity4 != null && (t_book_id = episodeEntity4.getT_book_id()) != null) {
                                str2 = t_book_id;
                            }
                            reportBean.setTBookId(str2);
                            h hVar = this.a;
                            reportBean.setPlayTraceId(hVar != null ? hVar.R0 : null);
                            h hVar2 = this.a;
                            reportBean.setReportInfo(hVar2 != null ? hVar2.x1 : null);
                            reportBean.setPageName("player");
                            reportBean.setSceneName("chap_play_scene");
                            reportBean.setPopPosition(PopPosition.PLAYER.getValue());
                            h hVar3 = this.a;
                            reportBean.setUnlockFlow((hVar3 == null || (unlockModelBean2 = hVar3.l1) == null) ? null : Integer.valueOf(unlockModelBean2.getUnlock_flow()));
                            h hVar4 = this.a;
                            reportBean.setPayMode((hVar4 == null || (unlockModelBean = hVar4.l1) == null) ? null : Integer.valueOf(unlockModelBean.getPay_mode()));
                            EpisodeEntity episodeEntity5 = getEpisodeEntity();
                            EnterStoreBookData enterStoreBookData = episodeEntity5 != null ? new EnterStoreBookData(episodeEntity5.getBook_id(), episodeEntity5.getT_book_id(), episodeEntity5.getChapter_id(), episodeEntity5.getSerial_number()) : null;
                            p pVar = p.a;
                            AppCompatActivity appCompatActivity2 = (AppCompatActivity) activity;
                            SkuDetail skuDetail = this.f2212i;
                            int vip_type = skuDetail != null ? skuDetail.getVip_type() : 0;
                            int i4 = 1;
                            b16 b16Var = new b16(activity, i4);
                            ee1 ee1Var = new ee1(10, this, activity);
                            h hVar5 = this.a;
                            p.s(vip_type, hVar5 != null ? new wj1(108, com.newleaf.app.android.victor.marketing.b.a(hVar5, hVar5.F), new f47(hVar5, i3)) : null, appCompatActivity2, reportBean, enterStoreBookData, b16Var, new e47(this, i4), ee1Var);
                        } else {
                            rea.h(activity, R.string.pay_cancel);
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
                    Context context3 = getContext();
                    if (context3 != null) {
                        PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                        purchaseFailReportInfo.setSceneName("chap_play_scene");
                        purchaseFailReportInfo.setPageName("player");
                        EpisodeEntity episodeEntity6 = getEpisodeEntity();
                        purchaseFailReportInfo.setBookId(episodeEntity6 != null ? episodeEntity6.getBook_id() : null);
                        EpisodeEntity episodeEntity7 = getEpisodeEntity();
                        purchaseFailReportInfo.setChapterId(episodeEntity7 != null ? episodeEntity7.getChapter_id() : null);
                        EpisodeEntity episodeEntity8 = getEpisodeEntity();
                        purchaseFailReportInfo.setChapterOrderId(episodeEntity8 != null ? Integer.valueOf(episodeEntity8.getSerial_number()) : null);
                        purchaseFailReportInfo.setSkuPayType(this.isSubscribe ? 13 : 11);
                        new oc2(context3, purchaseFailReportInfo, webPayConfig, num, this).s();
                    }
                    break;
                case 105:
                    EpisodeEntity episodeEntity9 = getEpisodeEntity();
                    String book_id2 = episodeEntity9 != null ? episodeEntity9.getBook_id() : null;
                    EpisodeEntity episodeEntity10 = getEpisodeEntity();
                    String chapter_id2 = episodeEntity10 != null ? episodeEntity10.getChapter_id() : null;
                    EpisodeEntity episodeEntity11 = getEpisodeEntity();
                    new sc8(appCompatActivity, "chap_play_scene", "player", book_id2, chapter_id2, episodeEntity11 != null ? Integer.valueOf(episodeEntity11.getSerial_number()) : null, (Function0) null, 192).show();
                    break;
                case 106:
                    break;
                case 108:
                    EpisodeEntity episodeEntity12 = getEpisodeEntity();
                    String book_id3 = episodeEntity12 != null ? episodeEntity12.getBook_id() : null;
                    EpisodeEntity episodeEntity13 = getEpisodeEntity();
                    String chapter_id3 = episodeEntity13 != null ? episodeEntity13.getChapter_id() : null;
                    EpisodeEntity episodeEntity14 = getEpisodeEntity();
                    com.newleaf.app.android.victor.dialog.control.a.a(appCompatActivity, "chap_play_scene", "player", book_id3, chapter_id3, episodeEntity14 != null ? Integer.valueOf(episodeEntity14.getSerial_number()) : null, str, new e47(this, i3), null, null, 768);
                    break;
            }
        }
        this.f2212i = null;
    }

    @Nullable
    public final web getBottomBalancePanelBinding() {
        web webVar = this.m;
        if (webVar != null) {
            return webVar;
        }
        ViewStub viewStub = (ViewStub) this.w.z.a;
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        if (viewInflate != null) {
            this.m = (web) z02.a(viewInflate);
        }
        return this.m;
    }

    @Nullable
    public final Function1<Boolean, Unit> getCloseAction() {
        return this.closeAction;
    }

    @Nullable
    public final xw5 getLoadingDialog() {
        return this.loadingDialog;
    }

    @Nullable
    public final Function0<Unit> getPaySuccessAction() {
        return this.paySuccessAction;
    }

    public final ArrayList i() {
        UnlockModelBean unlockModelBean;
        ArrayList arrayList = new ArrayList();
        i47 i47Var = this.o;
        if (i47Var != null) {
            List list = i47Var.b;
            if (!i47Var.a.isEmpty()) {
                StoreVipOption storeVipOption = new StoreVipOption(0, null, null, i47Var.a, null, 23, null);
                Context context = getContext();
                List<SubscriptionCouponInfo> claimable_subscription_coupons = null;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity == null || !u8b.m(activity)) {
                    h hVar = this.a;
                    if (hVar != null && (unlockModelBean = hVar.l1) != null) {
                        claimable_subscription_coupons = unlockModelBean.getClaimable_subscription_coupons();
                    }
                    te6.M(arrayList, storeVipOption, claimable_subscription_coupons);
                } else {
                    arrayList.add(storeVipOption);
                }
            }
            if (!list.isEmpty()) {
                arrayList.add(new zb0(list));
            }
        }
        ButtonBean buttonBean = this.p;
        if (buttonBean != null) {
            arrayList.add(buttonBean);
        }
        return arrayList;
    }

    public final List j() {
        ButtonBean buttonBean;
        Object next;
        h hVar = this.a;
        if (hVar == null) {
            return EmptyList.INSTANCE;
        }
        VipOuterDisplayInfo vipOuterDisplay = hVar.l1.getVipOuterDisplay();
        List<VipSkuDetail> vipList = vipOuterDisplay != null ? vipOuterDisplay.getVipList() : null;
        if (vipList == null) {
            vipList = EmptyList.INSTANCE;
        }
        boolean z2 = false;
        boolean z3 = (vipOuterDisplay == null || vipOuterDisplay.getVipOuterDisplayFold() != 1 || vipList.isEmpty()) ? false : true;
        this.u = z3;
        if (!this.s && z3) {
            z2 = true;
        }
        List<VipSkuDetail> list = z2 ? EmptyList.INSTANCE : vipList;
        this.o = new i47(list, EmptyList.INSTANCE);
        ArrayList arrayList = new ArrayList();
        List<ButtonBean> buttons = hVar.l1.getUnlockPanel().getButtons();
        if (buttons != null) {
            Iterator<T> it = buttons.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ButtonBean) next).getType() != 1);
            buttonBean = (ButtonBean) next;
        } else {
            buttonBean = null;
        }
        if (buttonBean != null) {
            arrayList.add(buttonBean);
        }
        if (z2 && !vipList.isEmpty()) {
            arrayList.add(j47.a);
        }
        if (!list.isEmpty() && vipOuterDisplay != null) {
            String subtitle = vipOuterDisplay.getSubtitle();
            if (subtitle != null && subtitle.length() != 0) {
                arrayList.add(new g47(subtitle));
            }
            List<SubscriptionCouponInfo> claimable_subscription_coupons = hVar.l1.getClaimable_subscription_coupons();
            if (claimable_subscription_coupons == null) {
                claimable_subscription_coupons = EmptyList.INSTANCE;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : claimable_subscription_coupons) {
                if (((SubscriptionCouponInfo) obj).getType() == 2) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = arrayList2.isEmpty() ? null : arrayList2;
            if (arrayList3 != null) {
                arrayList.add(new ResumeSubscriptionModule(arrayList3));
            }
            arrayList.add(vipOuterDisplay);
        }
        return arrayList;
    }

    public final void k() {
        boolean zP = p();
        xbb xbbVar = this.w;
        if (!zP && !q()) {
            Context context = getContext();
            context.getClass();
            if (u8b.m((Activity) context)) {
                AppCompatTextView appCompatTextView = xbbVar.x;
                ImageView imageView = xbbVar.s;
                appCompatTextView.getClass();
                u8b.a(appCompatTextView, Integer.valueOf(goa.e(311.0f)), -2);
                RecyclerView recyclerView = xbbVar.u;
                recyclerView.getClass();
                u8b.a(recyclerView, Integer.valueOf(goa.e(311.0f)), -2);
                View view = xbbVar.v;
                view.getClass();
                view.setVisibility(8);
                imageView.getClass();
                goa.m(goa.e(42.0f), imageView);
                goa.u(goa.e(24.0f), imageView);
                CheckBox checkBox = xbbVar.q;
                checkBox.getClass();
                goa.b(goa.e(32.0f), checkBox);
                return;
            }
            AppCompatTextView appCompatTextView2 = xbbVar.x;
            ImageView imageView2 = xbbVar.s;
            appCompatTextView2.getClass();
            u8b.a(appCompatTextView2, -1, -2);
            RecyclerView recyclerView2 = xbbVar.u;
            recyclerView2.getClass();
            u8b.a(recyclerView2, -1, -2);
            View view2 = xbbVar.v;
            view2.getClass();
            view2.setVisibility(0);
            imageView2.getClass();
            goa.u(goa.e(12.0f), imageView2);
            goa.m(0, imageView2);
            CheckBox checkBox2 = xbbVar.q;
            checkBox2.getClass();
            goa.b(goa.e(108.0f), checkBox2);
            return;
        }
        Context context2 = getContext();
        context2.getClass();
        if (u8b.m((Activity) context2)) {
            d dVar = new d();
            ConstraintLayout constraintLayout = xbbVar.y;
            ImageView imageView3 = xbbVar.s;
            RecyclerView recyclerView3 = xbbVar.u;
            AppCompatTextView appCompatTextView3 = xbbVar.x;
            dVar.f(constraintLayout);
            dVar.k(appCompatTextView3.getId()).e.y = 1.0f;
            dVar.b(xbbVar.y);
            View view3 = xbbVar.v;
            view3.getClass();
            view3.setVisibility(8);
            appCompatTextView3.getClass();
            u8b.a(appCompatTextView3, Integer.valueOf(goa.e(385.0f)), -2);
            recyclerView3.getClass();
            u8b.a(recyclerView3, -2, -2);
            recyclerView3.getClass();
            goa.q(recyclerView3, Integer.valueOf(goa.e(32.0f)), Integer.valueOf(goa.e(16.0f)), Integer.valueOf(goa.e(32.0f)), Integer.valueOf(getBottomMargin()));
            imageView3.getClass();
            goa.m(goa.e(42.0f), imageView3);
            imageView3.getClass();
            goa.u(goa.e(24.0f), imageView3);
            return;
        }
        d dVar2 = new d();
        ConstraintLayout constraintLayout2 = xbbVar.y;
        ImageView imageView4 = xbbVar.s;
        RecyclerView recyclerView4 = xbbVar.u;
        AppCompatTextView appCompatTextView4 = xbbVar.x;
        dVar2.f(constraintLayout2);
        dVar2.k(appCompatTextView4.getId()).e.y = 1.0f;
        dVar2.b(xbbVar.y);
        View view4 = xbbVar.v;
        view4.getClass();
        view4.setVisibility(0);
        appCompatTextView4.getClass();
        u8b.a(appCompatTextView4, -1, -2);
        recyclerView4.getClass();
        u8b.a(recyclerView4, -1, -2);
        recyclerView4.getClass();
        goa.q(recyclerView4, Integer.valueOf(getHorizontalMargin()), Integer.valueOf(goa.e(24.0f)), Integer.valueOf(getHorizontalMargin()), Integer.valueOf(getBottomMargin()));
        imageView4.getClass();
        goa.u(goa.e(11.0f), imageView4);
        imageView4.getClass();
        goa.m(0, imageView4);
    }

    public final void l() {
        zr1 zr1Var = this.q;
        if (zr1Var == null) {
            return;
        }
        xbb xbbVar = this.w;
        if (xbbVar.d.getViewTreeObserver().isAlive()) {
            xbbVar.d.getViewTreeObserver().removeOnPreDrawListener(zr1Var);
        }
        this.q = null;
    }

    public final void n(RecyclerView recyclerView) {
        i47 i47Var;
        ButtonBean buttonBean;
        int i2;
        Object next;
        h hVar = this.a;
        if (hVar == null) {
            return;
        }
        VipOuterDisplayInfo vipOuterDisplay = hVar.l1.getVipOuterDisplay();
        List<VipSkuDetail> vipList = vipOuterDisplay != null ? vipOuterDisplay.getVipList() : null;
        if (vipList == null) {
            vipList = EmptyList.INSTANCE;
        }
        VipOuterDisplayInfo vipOuterDisplay2 = hVar.l1.getVipOuterDisplay();
        List<SkuDetail> iapList = vipOuterDisplay2 != null ? vipOuterDisplay2.getIapList() : null;
        if (iapList == null) {
            iapList = EmptyList.INSTANCE;
        }
        Context context = recyclerView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        int i3 = 2;
        if (activity == null || !u8b.m(activity)) {
            i47Var = new i47(vipList, CollectionsKt.l0(iapList, vipList.size() >= 2 ? 4 : 6));
        } else {
            i47Var = !vipList.isEmpty() ? new i47(vipList, EmptyList.INSTANCE) : new i47(EmptyList.INSTANCE, CollectionsKt.l0(iapList, 4));
        }
        this.o = i47Var;
        List<ButtonBean> buttons = hVar.l1.getUnlockPanel().getButtons();
        if (buttons != null) {
            Iterator<T> it = buttons.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ButtonBean) next).getType() != 1);
            buttonBean = (ButtonBean) next;
        } else {
            buttonBean = null;
        }
        this.p = buttonBean;
        ArrayList arrayListI = i();
        xbb xbbVar = this.w;
        AppCompatTextView appCompatTextView = xbbVar.w;
        appCompatTextView.getClass();
        int i4 = 0;
        if (!arrayListI.isEmpty()) {
            int size = arrayListI.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    i2 = 8;
                    break;
                }
                Object obj = arrayListI.get(i5);
                i5++;
                if (obj instanceof StoreVipOption) {
                    i2 = 0;
                    break;
                }
            }
        } else {
            i2 = 8;
            break;
        }
        appCompatTextView.setVisibility(i2);
        c47 c47Var = new c47(recyclerView, this, 1);
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        lb0.h(recyclerView);
        lb0.Y(recyclerView, new tq4(i4));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayListI);
        observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(xz8.D(recyclerView), null, null, null, this.n, 6, c47Var, 56));
        observableListMultiTypeAdapter.register(StoreVipOption.class, (ItemViewDelegate) new tta(xz8.D(recyclerView), hVar.l1.getClaimable_subscription_coupons(), this.n, c47Var, new c47(recyclerView, this, 2)));
        Object objD = xz8.D(recyclerView);
        if (objD == null) {
            Context context2 = recyclerView.getContext();
            context2.getClass();
            objD = (Activity) context2;
        }
        ds5 ds5Var = (ds5) objD;
        EpisodeEntity episodeEntity = getEpisodeEntity();
        observableListMultiTypeAdapter.register(zb0.class, (ItemViewDelegate) new sta(ds5Var, new xt6(17), new r55(19, this, hVar), new c47(this, recyclerView), episodeEntity != null ? episodeEntity.getUnlock_cost() : 0));
        observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) new l47(recyclerView, this, xz8.D(recyclerView)));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        Context context3 = recyclerView.getContext();
        Activity activity2 = context3 instanceof Activity ? (Activity) context3 : null;
        if (activity2 == null || u8b.m(activity2)) {
            return;
        }
        l();
        xbbVar.u.setVisibility(4);
        zr1 zr1Var = new zr1(this, i3);
        this.q = zr1Var;
        xbbVar.d.getViewTreeObserver().addOnPreDrawListener(zr1Var);
        xbbVar.y.requestLayout();
    }

    public final void o(RecyclerView recyclerView) {
        h hVar = this.a;
        if (hVar == null) {
            return;
        }
        VipOuterDisplayInfo vipOuterDisplay = hVar.l1.getVipOuterDisplay();
        ds5 ds5VarD = xz8.D(recyclerView);
        if (ds5VarD == null) {
            Context context = recyclerView.getContext();
            ds5VarD = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (ds5VarD == null) {
                return;
            }
        }
        ds5 ds5Var = ds5VarD;
        List listJ = j();
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        lb0.h(recyclerView);
        recyclerView.addItemDecoration(new tq4(2));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(listJ);
        observableListMultiTypeAdapter.register(j47.class, (ItemViewDelegate) new m47(ds5Var, this));
        observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) new n47(recyclerView, this, xz8.D(recyclerView)));
        observableListMultiTypeAdapter.register(g47.class, (ItemViewDelegate) new o47(recyclerView, vipOuterDisplay, xz8.D(recyclerView)));
        observableListMultiTypeAdapter.register(ResumeSubscriptionModule.class, (ItemViewDelegate) ll4.I(ds5Var, null, null, null, this.n, 11, new c47(recyclerView, this, 4), 56));
        observableListMultiTypeAdapter.register(VipOuterDisplayInfo.class, (ItemViewDelegate) new rua(ds5Var, new c47(recyclerView, this, 0)));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k();
        if (p() || q()) {
            boolean zQ = q();
            xbb xbbVar = this.w;
            if (zQ) {
                RecyclerView recyclerView = xbbVar.u;
                recyclerView.getClass();
                o(recyclerView);
            } else if (p()) {
                RecyclerView recyclerView2 = xbbVar.u;
                recyclerView2.getClass();
                n(recyclerView2);
            } else {
                q adapter = xbbVar.u.getAdapter();
                if (adapter == null || adapter.getItemCount() <= 0) {
                    return;
                }
                adapter.notifyItemRangeChanged(0, adapter.getItemCount());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        l();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (view == this && i2 == 8) {
            this.t = null;
            this.s = false;
            this.u = false;
            this.v = false;
        }
    }

    public final boolean p() {
        UnlockModelBean unlockModelBean;
        EpisodeEntity episodeEntity;
        h hVar = this.a;
        if (hVar != null && (unlockModelBean = hVar.l1) != null && unlockModelBean.getUnlock_process() == 3) {
            int iY = xxa.a.y();
            h hVar2 = this.a;
            if (iY < ((hVar2 == null || (episodeEntity = hVar2.F) == null) ? 0 : episodeEntity.getUnlock_cost())) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        UnlockModelBean unlockModelBean;
        h hVar = this.a;
        return (hVar == null || (unlockModelBean = hVar.l1) == null || unlockModelBean.getPay_mode() != 6) ? false : true;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z2, Object obj, boolean z3, boolean z4) {
        String chapter_id;
        String book_id;
        PlayletEntity playletEntity;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        if (z4) {
            B(this);
            return;
        }
        if (!this.isSubscribe) {
            B(this);
            return;
        }
        h hVar = this.a;
        if (hVar != null && (playletEntity = hVar.E) != null) {
            playletEntity.setVip_status(1);
        }
        if (z4) {
            B(this);
        } else {
            Context context = getContext();
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (appCompatActivity != null) {
                EpisodeEntity episodeEntity = getEpisodeEntity();
                String str = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
                EpisodeEntity episodeEntity2 = getEpisodeEntity();
                String str2 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity3 = getEpisodeEntity();
                Integer numValueOf = episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : null;
                String reportPopPosition = getReportPopPosition();
                String str3 = this.f;
                SkuDetail skuDetail = this.f2212i;
                VipSkuDetail vipSkuDetail = skuDetail instanceof VipSkuDetail ? (VipSkuDetail) skuDetail : null;
                t57.l(appCompatActivity, "chap_play_scene", "player", str, str2, numValueOf, reportPopPosition, str3, vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null, appCompatActivity.getSupportFragmentManager(), new d47(this, 0));
            }
        }
        h hVar2 = this.a;
        if (hVar2 != null) {
            hVar2.z();
        }
    }

    public final void s() {
        AdReportInfo adReportInfoConvertToAdReportInfo;
        PlayletEntity playletEntity;
        if (getAdLoadHelper().a()) {
            xw5 xw5Var = this.loadingDialog;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            Lazy lazy = g.u;
            g gVarO = n39.o();
            EpisodeEntity episodeEntity = getEpisodeEntity();
            AdReportInfo adReportInfo = null;
            adReportInfo = null;
            if (episodeEntity != null && (adReportInfoConvertToAdReportInfo = episodeEntity.convertToAdReportInfo()) != null) {
                adReportInfoConvertToAdReportInfo.setLocation(20002);
                h hVar = this.a;
                adReportInfoConvertToAdReportInfo.setPlayTraceId(hVar != null ? hVar.R0 : null);
                h hVar2 = this.a;
                adReportInfoConvertToAdReportInfo.setConvertFree((hVar2 == null || (playletEntity = hVar2.E) == null) ? 0 : playletEntity.getConvert_free());
                adReportInfo = adReportInfoConvertToAdReportInfo;
            }
            gVarO.r(adReportInfo, true);
        }
        getAdLoadHelper().c();
    }

    public final void setCloseAction(@Nullable Function1<? super Boolean, Unit> function1) {
        this.closeAction = function1;
    }

    public void setCloseClick(@NotNull Function2<? super Boolean, ? super Boolean, Unit> closeClick) {
        closeClick.getClass();
    }

    public final void setLoadingDialog(@Nullable xw5 xw5Var) {
        this.loadingDialog = xw5Var;
    }

    public final void setPaySuccessAction(@Nullable Function0<Unit> function0) {
        this.paySuccessAction = function0;
    }

    public final void setSubscribe(boolean z2) {
        this.isSubscribe = z2;
    }

    public final void t(boolean z2) {
        EpisodeEntity episodeEntity;
        if (!this.isSubscribe) {
            LiveEventBus.get("recharge_success").post("");
            return;
        }
        h hVar = this.a;
        if (hVar == null || (episodeEntity = getEpisodeEntity()) == null) {
            return;
        }
        PlayletEntity playletEntity = hVar.E;
        if (playletEntity != null) {
            playletEntity.setVip_status(1);
        }
        String book_id = episodeEntity.getBook_id();
        String chapter_id = episodeEntity.getChapter_id();
        LiveEventBus.get("recharge_success").post(new fo8(book_id == null ? "" : book_id, chapter_id == null ? "" : chapter_id, "player_dialog", episodeEntity.getSerial_number(), z2, "normal"));
    }

    public final void u(boolean z2) {
        h hVar = this.a;
        if (hVar == null) {
            return;
        }
        if (this.isSubscribe) {
            t(true);
            this.isSubscribe = false;
            return;
        }
        EpisodeEntity episodeEntity = getEpisodeEntity();
        if (episodeEntity != null) {
            hVar.H = episodeEntity.getChapter_id();
            if (z2 || xxa.a.y() >= episodeEntity.getUnlock_cost()) {
                String chapter_id = episodeEntity.getChapter_id();
                Integer num = (Integer) hVar.x.getValue();
                h.i0(hVar, null, chapter_id, 1, num != null ? num.intValue() : 0, null, 497);
            }
        }
        t(true);
    }

    public final void v(String str) {
        EpisodeEntity episodeEntity;
        ButtonBean buttonBean;
        String book_id;
        String chapter_id;
        EpisodeEntity episodeEntity2;
        UnlockModelBean unlockModelBean;
        mr6 mr6Var;
        Integer num;
        String t_book_id;
        UnlockModelBean unlockModelBean2;
        UnlockPanelBean unlockPanel;
        List<ButtonBean> buttons;
        Object next;
        AdvUnlockEntity advUnlock = ((str.equals("show") || str.equals("ad_unlock_click")) && (episodeEntity = getEpisodeEntity()) != null) ? episodeEntity.getAdvUnlock() : null;
        h hVar = this.a;
        if (hVar == null || (unlockModelBean2 = hVar.l1) == null || (unlockPanel = unlockModelBean2.getUnlockPanel()) == null || (buttons = unlockPanel.getButtons()) == null) {
            buttonBean = null;
        } else {
            Iterator<T> it = buttons.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ButtonBean) next).getType() != 3);
            buttonBean = (ButtonBean) next;
        }
        c cVar = lt8.a;
        EpisodeEntity episodeEntity3 = getEpisodeEntity();
        String str2 = "";
        if (episodeEntity3 == null || (book_id = episodeEntity3.getBook_id()) == null) {
            book_id = "";
        }
        EpisodeEntity episodeEntity4 = getEpisodeEntity();
        if (episodeEntity4 == null || (chapter_id = episodeEntity4.getChapter_id()) == null) {
            chapter_id = "";
        }
        EpisodeEntity episodeEntity5 = getEpisodeEntity();
        int serial_number = episodeEntity5 != null ? episodeEntity5.getSerial_number() : 0;
        EpisodeEntity episodeEntity6 = getEpisodeEntity();
        if (episodeEntity6 != null && (t_book_id = episodeEntity6.getT_book_id()) != null) {
            str2 = t_book_id;
        }
        Integer numValueOf = Integer.valueOf(advUnlock != null ? advUnlock.getAdv_chapters() : -1);
        Integer numValueOf2 = Integer.valueOf(((str.equals("show") || str.equals("click")) && (episodeEntity2 = getEpisodeEntity()) != null) ? episodeEntity2.getUnlock_cost() : 0);
        int require_watch = advUnlock != null ? advUnlock.getRequire_watch() : -1;
        int adv_used_times = advUnlock != null ? advUnlock.getAdv_used_times() : -1;
        int adv_limit_times = advUnlock != null ? advUnlock.getAdv_limit_times() : -1;
        h hVar2 = this.a;
        String str3 = hVar2 != null ? hVar2.R0 : null;
        int iIntValue = (hVar2 == null || (mr6Var = hVar2.x) == null || (num = (Integer) mr6Var.getValue()) == null) ? 0 : num.intValue();
        EpisodeEntity episodeEntity7 = getEpisodeEntity();
        int iD = episodeEntity7 != null ? d12.D(episodeEntity7) : 0;
        Integer numValueOf3 = Integer.valueOf(buttonBean != null ? buttonBean.getJumpType() : -1);
        h hVar3 = this.a;
        String str4 = book_id;
        cVar.f1(str, str4, chapter_id, serial_number, str2, numValueOf, numValueOf2, require_watch, adv_used_times, adv_limit_times, str3, iIntValue, iD, numValueOf3, (hVar3 == null || (unlockModelBean = hVar3.l1) == null) ? null : Integer.valueOf(unlockModelBean.getPay_mode()), (131072 & 32768) != 0 ? 1 : getContext().getResources().getConfiguration().orientation, 1, "player");
    }

    public final void w(String str, String str2) {
        ButtonBean buttonBean;
        RandomAccess randomAccessB0;
        UnlockModelBean unlockModelBean;
        VipOuterDisplayInfo vipOuterDisplay;
        List<VipSkuDetail> vipList;
        String book_id;
        String chapter_id;
        Integer numValueOf;
        mr6 mr6Var;
        Integer num;
        String t_book_id;
        UnlockModelBean unlockModelBean2;
        UnlockPanelBean unlockPanel;
        List<ButtonBean> buttons;
        Object next;
        boolean zQ = q();
        EpisodeEntity episodeEntity = getEpisodeEntity();
        AdvUnlockEntity advUnlock = episodeEntity != null ? episodeEntity.getAdvUnlock() : null;
        h hVar = this.a;
        if (hVar == null || (unlockModelBean2 = hVar.l1) == null || (unlockPanel = unlockModelBean2.getUnlockPanel()) == null || (buttons = unlockPanel.getButtons()) == null) {
            buttonBean = null;
        } else {
            Iterator<T> it = buttons.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ButtonBean) next).getType() != 1);
            buttonBean = (ButtonBean) next;
        }
        i47 i47Var = this.o;
        if (i47Var != null) {
            List list = i47Var.a;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((VipSkuDetail) it2.next()).getProduct_id());
            }
            List list2 = i47Var.b;
            ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((SkuDetail) it3.next()).getProduct_id());
            }
            randomAccessB0 = CollectionsKt.b0(arrayList2, arrayList);
        } else {
            h hVar2 = this.a;
            if (hVar2 == null || (unlockModelBean = hVar2.l1) == null || (vipOuterDisplay = unlockModelBean.getVipOuterDisplay()) == null || (vipList = vipOuterDisplay.getVipList()) == null) {
                randomAccessB0 = null;
            } else {
                List<VipSkuDetail> list3 = vipList;
                ArrayList arrayList3 = new ArrayList(dd1.o(list3, 10));
                Iterator<T> it4 = list3.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((VipSkuDetail) it4.next()).getProduct_id());
                }
                randomAccessB0 = arrayList3;
            }
        }
        c cVar = lt8.a;
        EpisodeEntity episodeEntity2 = getEpisodeEntity();
        String str3 = "";
        if (episodeEntity2 == null || (book_id = episodeEntity2.getBook_id()) == null) {
            book_id = "";
        }
        EpisodeEntity episodeEntity3 = getEpisodeEntity();
        if (episodeEntity3 == null || (chapter_id = episodeEntity3.getChapter_id()) == null) {
            chapter_id = "";
        }
        EpisodeEntity episodeEntity4 = getEpisodeEntity();
        int serial_number = episodeEntity4 != null ? episodeEntity4.getSerial_number() : 0;
        EpisodeEntity episodeEntity5 = getEpisodeEntity();
        if (episodeEntity5 != null && (t_book_id = episodeEntity5.getT_book_id()) != null) {
            str3 = t_book_id;
        }
        if (!zQ || str.equals("show") || str.equals("ad_unlock_click")) {
            numValueOf = Integer.valueOf(advUnlock != null ? advUnlock.getAdv_chapters() : -1);
        } else {
            numValueOf = null;
        }
        int require_watch = advUnlock != null ? advUnlock.getRequire_watch() : -1;
        int adv_used_times = advUnlock != null ? advUnlock.getAdv_used_times() : -1;
        int adv_limit_times = advUnlock != null ? advUnlock.getAdv_limit_times() : -1;
        h hVar3 = this.a;
        String str4 = hVar3 != null ? hVar3.R0 : null;
        int iIntValue = (hVar3 == null || (mr6Var = hVar3.x) == null || (num = (Integer) mr6Var.getValue()) == null) ? 0 : num.intValue();
        EpisodeEntity episodeEntity6 = getEpisodeEntity();
        int iD = episodeEntity6 != null ? d12.D(episodeEntity6) : 0;
        Integer numValueOf2 = Integer.valueOf(buttonBean != null ? buttonBean.getJumpType() : -1);
        if (randomAccessB0 == null) {
            randomAccessB0 = EmptyList.INSTANCE;
        }
        String reportPopPosition = getReportPopPosition();
        int i2 = (zQ && this.u) ? 1 : 0;
        String str5 = zQ ? "play_scene" : "chap_play_scene";
        cVar.getClass();
        int i3 = adv_limit_times;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i4 = iIntValue;
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", str5);
        linkedHashMap.put("_page_name", "player");
        linkedHashMap.put("_story_id", book_id);
        yz0.t(linkedHashMap, "_chap_id", chapter_id, serial_number, "_chap_order_id");
        linkedHashMap.put("t_book_id", str3);
        if (numValueOf != null) {
            linkedHashMap.put("chap_num", numValueOf);
        }
        linkedHashMap.put("ad_num", Integer.valueOf(require_watch));
        linkedHashMap.put("ad_used", Integer.valueOf(adv_used_times));
        linkedHashMap.put("ad_total", Integer.valueOf(i3));
        linkedHashMap.put("play_trace_id", str4);
        linkedHashMap.put("auto_unlock_status", Integer.valueOf(i4));
        linkedHashMap.put("ad_status", Integer.valueOf(iD));
        linkedHashMap.put("entry_target", numValueOf2);
        linkedHashMap.put("sku_info_list", randomAccessB0);
        yz0.t(linkedHashMap, "unlock_page_type", reportPopPosition, i2, "has_produt_collapse");
        if (str2 != null) {
            linkedHashMap.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_SKU_INFO, str2);
        }
        cVar.I("m_custom_event", "iaa_unlock_page_click", linkedHashMap);
    }

    public final void x() {
        List<VipSkuDetail> vipList;
        UnlockModelBean unlockModelBean;
        VipOuterDisplayInfo vipOuterDisplay;
        if (q() && this.v) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        i47 i47Var = this.o;
        if (i47Var == null || (vipList = i47Var.a) == null) {
            h hVar = this.a;
            vipList = (hVar == null || (unlockModelBean = hVar.l1) == null || (vipOuterDisplay = unlockModelBean.getVipOuterDisplay()) == null) ? null : vipOuterDisplay.getVipList();
            if (vipList == null) {
                vipList = EmptyList.INSTANCE;
            }
        }
        i47 i47Var2 = this.o;
        List<SkuDetail> list = i47Var2 != null ? i47Var2.b : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        for (VipSkuDetail vipSkuDetail : vipList) {
            String report = vipSkuDetail.getReport();
            if (report != null && report.length() > 0) {
                String report2 = vipSkuDetail.getReport();
                report2.getClass();
                arrayList.add(report2);
            }
        }
        for (SkuDetail skuDetail : list) {
            String report3 = skuDetail.getReport();
            if (report3 != null && report3.length() > 0) {
                String report4 = skuDetail.getReport();
                report4.getClass();
                arrayList.add(report4);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        c.x0(lt8.a, "chap_play_scene", "player", arrayList, getReportPopPosition(), null, getReportOrderSrc(), 160);
        if (q()) {
            this.v = true;
        }
    }

    public final void y() {
        String str;
        AdReportInfo adReportInfo;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        PlayletEntity playletEntity;
        e eVarW;
        AdvUnlockEntity advUnlock;
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return;
        }
        EpisodeEntity episodeEntity = getEpisodeEntity();
        List<Integer> adPriority = (episodeEntity == null || (advUnlock = episodeEntity.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
        EpisodeEntity episodeEntity2 = getEpisodeEntity();
        xc adLoadHelper = getAdLoadHelper();
        h hVar = this.a;
        if (hVar == null || (str = hVar.R0) == null) {
            str = "";
        }
        String str2 = str;
        uc ucVar = (uc) appCompatActivity;
        ki kiVarE = (hVar == null || (eVarW = hVar.W()) == null) ? null : eVarW.e();
        EpisodeEntity episodeEntity3 = getEpisodeEntity();
        if (episodeEntity3 == null || (adReportInfoConvertToAdReportInfo = episodeEntity3.convertToAdReportInfo()) == null) {
            adReportInfo = null;
        } else {
            adReportInfoConvertToAdReportInfo.setLocation(20002);
            h hVar2 = this.a;
            adReportInfoConvertToAdReportInfo.setPlayTraceId(hVar2 != null ? hVar2.R0 : null);
            h hVar3 = this.a;
            adReportInfoConvertToAdReportInfo.setConvertFree((hVar3 == null || (playletEntity = hVar3.E) == null) ? 0 : playletEntity.getConvert_free());
            adReportInfo = adReportInfoConvertToAdReportInfo;
        }
        gc1.l(appCompatActivity, adPriority, episodeEntity2, str2, adLoadHelper, ucVar, adReportInfo, kiVarE);
    }

    public final void z(h hVar) {
        String book_id;
        String chapter_id;
        String t_book_id;
        String string;
        int i2;
        AdvUnlockEntity advUnlock;
        ConstraintLayout constraintLayout;
        UnlockModelBean unlockModelBean;
        UnlockPanelBean unlockPanel;
        String title;
        String subtitle;
        List<VipSkuDetail> vipList;
        List<SkuDetail> iapList;
        ConstraintLayout constraintLayout2;
        String title2;
        l();
        this.o = null;
        this.p = null;
        this.r = false;
        k47 k47VarM = m(hVar);
        if (k47VarM == null || !k47VarM.equals(this.t) || this.a != hVar) {
            this.t = null;
            this.s = false;
            this.u = false;
            this.v = false;
        }
        this.t = k47VarM;
        xbb xbbVar = this.w;
        RecyclerView recyclerView = xbbVar.u;
        ConstraintLayout constraintLayout3 = xbbVar.y;
        recyclerView.setVisibility(0);
        this.f = ji1.r();
        this.a = hVar;
        constraintLayout3.getClass();
        constraintLayout3.setVisibility(0);
        h hVar2 = this.a;
        if (hVar2 == null) {
            return;
        }
        Context context = getContext();
        context.getClass();
        this.loadingDialog = new xw5(context);
        Observable<Object> observable = LiveEventBus.get("refresh_ad_num");
        Context context2 = getContext();
        context2.getClass();
        observable.observe((AppCompatActivity) context2, new k17(this, 2));
        ImageView imageView = xbbVar.s;
        RecyclerView recyclerView2 = xbbVar.u;
        View view = xbbVar.d;
        AppCompatTextView appCompatTextView = xbbVar.w;
        AppCompatTextView appCompatTextView2 = xbbVar.x;
        CheckBox checkBox = xbbVar.q;
        ConstraintLayout constraintLayout4 = xbbVar.r;
        imageView.setOnClickListener(new e15(this, 12));
        ReportBean reportBean = new ReportBean();
        EpisodeEntity episodeEntity = getEpisodeEntity();
        String strO = "";
        if (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) {
            book_id = "";
        }
        reportBean.setBookId(book_id);
        EpisodeEntity episodeEntity2 = getEpisodeEntity();
        if (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
            chapter_id = "";
        }
        reportBean.setChapterId(chapter_id);
        EpisodeEntity episodeEntity3 = getEpisodeEntity();
        reportBean.setChapterOrderId(episodeEntity3 != null ? Integer.valueOf(episodeEntity3.getSerial_number()) : 0);
        EpisodeEntity episodeEntity4 = getEpisodeEntity();
        if (episodeEntity4 == null || (t_book_id = episodeEntity4.getT_book_id()) == null) {
            t_book_id = "";
        }
        reportBean.setTBookId(t_book_id);
        reportBean.setPlayTraceId(hVar2.R0);
        reportBean.setTraceId(this.f);
        reportBean.setReportInfo(hVar2.x1);
        reportBean.setPageName("player");
        reportBean.setSceneName(q() ? "main_scene" : "chap_play_scene");
        reportBean.setOrderSrc(getReportOrderSrc());
        reportBean.setPopPosition(getReportPopPosition());
        reportBean.setUnlockFlow(Integer.valueOf(hVar2.l1.getUnlock_flow()));
        reportBean.setPayMode(Integer.valueOf(hVar2.l1.getPay_mode()));
        reportBean.setQuickBuy(1);
        this.n = reportBean;
        this.l = p() || q();
        if (q()) {
            constraintLayout4.setBackgroundResource(R.drawable.bg_iaa_unlock_panel);
            checkBox.getClass();
            checkBox.setVisibility(8);
            VipOuterDisplayInfo vipOuterDisplay = hVar2.l1.getVipOuterDisplay();
            if (vipOuterDisplay == null || (title2 = vipOuterDisplay.getTitle()) == null) {
                title2 = "";
            }
            appCompatTextView2.setText(title2);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            goa.n(new xt6(16), view);
            recyclerView2.getClass();
            o(recyclerView2);
            if (!this.u || this.s) {
                x();
            }
            w("show", null);
        } else if (p()) {
            web webVar = this.m;
            if (webVar != null && (constraintLayout2 = webVar.q) != null) {
                constraintLayout2.setVisibility(8);
            }
            constraintLayout4.setBackgroundResource(R.drawable.bg_iaa_unlock_panel);
            checkBox.getClass();
            checkBox.setVisibility(8);
            VipOuterDisplayInfo vipOuterDisplay2 = hVar2.l1.getVipOuterDisplay();
            if (vipOuterDisplay2 != null && (vipList = vipOuterDisplay2.getVipList()) != null && (!vipList.isEmpty()) && (iapList = vipOuterDisplay2.getIapList()) != null && (!iapList.isEmpty())) {
                appCompatTextView2.setMaxLines(2);
                appCompatTextView.setMaxLines(1);
            }
            if (vipOuterDisplay2 == null || (title = vipOuterDisplay2.getTitle()) == null) {
                title = "";
            }
            appCompatTextView2.setText(title);
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(0);
            if (vipOuterDisplay2 == null || (subtitle = vipOuterDisplay2.getSubtitle()) == null) {
                subtitle = "";
            }
            appCompatTextView.setText(subtitle);
            goa.n(new xt6(15), view);
            recyclerView2.getClass();
            n(recyclerView2);
        } else {
            appCompatTextView.getClass();
            appCompatTextView.setVisibility(8);
            d dVar = new d();
            dVar.f(constraintLayout3);
            dVar.k(appCompatTextView2.getId()).e.y = 0.5f;
            dVar.b(constraintLayout3);
            recyclerView2.getClass();
            goa.r(recyclerView2, Integer.valueOf(goa.e(32.0f)), Integer.valueOf(goa.e(24.0f)), Integer.valueOf(goa.e(32.0f)), null, 8);
            constraintLayout4.setBackgroundColor(ji1.g(R.color.color_black65));
            if (hVar2.l1.isServiceData()) {
                String title3 = hVar2.l1.getUnlockPanel().getTitle();
                if (title3 != null) {
                    strO = title3;
                }
            } else {
                strO = ji1.o(R.string.unlock_panel_title);
            }
            appCompatTextView2.setText(strO);
            goa.n(new xt6(14), view);
            EpisodeEntity episodeEntity5 = getEpisodeEntity();
            checkBox.setChecked(episodeEntity5 != null && episodeEntity5.is_auto() == 1);
            UnlockPanelBean unlockPanel2 = hVar2.l1.getUnlockPanel();
            if (unlockPanel2 == null || (string = unlockPanel2.getAutoUnlockTitle()) == null) {
                string = pq1.getString(getContext(), R.string.auto_unlock);
                string.getClass();
            }
            checkBox.setText(string);
            EpisodeEntity episodeEntity6 = getEpisodeEntity();
            checkBox.setVisibility(episodeEntity6 != null ? episodeEntity6.getAutoUnlockSwitch() : false ? 0 : 8);
            try {
                l lVar = xxa.a;
                if (lVar.n0()) {
                    web bottomBalancePanelBinding = getBottomBalancePanelBinding();
                    this.m = bottomBalancePanelBinding;
                    if (bottomBalancePanelBinding != null) {
                        h hVar3 = this.a;
                        String balanceTitle = (hVar3 == null || (unlockModelBean = hVar3.l1) == null || (unlockPanel = unlockModelBean.getUnlockPanel()) == null) ? null : unlockPanel.getBalanceTitle();
                        if (balanceTitle != null && balanceTitle.length() != 0) {
                            bottomBalancePanelBinding.x.setText(balanceTitle);
                        }
                        ConstraintLayout constraintLayout5 = bottomBalancePanelBinding.q;
                        constraintLayout5.getClass();
                        constraintLayout5.setVisibility(0);
                        bottomBalancePanelBinding.w.setText(String.valueOf(lVar.j()));
                        bottomBalancePanelBinding.v.setText(String.valueOf(lVar.g()));
                        bottomBalancePanelBinding.z.setText(ji1.p(R.string.d_coin, Integer.valueOf(lVar.k())));
                        bottomBalancePanelBinding.y.setText(ji1.p(R.string.d_bonus_v2, Integer.valueOf(lVar.h())));
                        ConstraintLayout constraintLayout6 = bottomBalancePanelBinding.u;
                        constraintLayout6.getClass();
                        goa.q(constraintLayout6, Integer.valueOf(goa.e(16.0f)), 0, 0, 0);
                        View view2 = bottomBalancePanelBinding.d;
                        view2.getClass();
                        u8b.a(view2, -1, Integer.valueOf(goa.e(64.0f)));
                    }
                } else {
                    web webVar2 = this.m;
                    if (webVar2 != null && (constraintLayout = webVar2.q) != null) {
                        constraintLayout.setVisibility(8);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            mr6 mr6Var = hVar2.x;
            EpisodeEntity episodeEntity7 = getEpisodeEntity();
            mr6Var.setValue(episodeEntity7 != null ? Integer.valueOf(episodeEntity7.is_auto()) : 0);
            h hVar4 = this.a;
            if (hVar4 != null) {
                ArrayList arrayList = new ArrayList();
                List<ButtonBean> buttons = hVar4.l1.getUnlockPanel().getButtons();
                int i3 = 4;
                int i4 = 3;
                if (buttons != null) {
                    for (ButtonBean buttonBean : buttons) {
                        int type = buttonBean.getType();
                        if (type == 1) {
                            EpisodeEntity episodeEntity8 = getEpisodeEntity();
                            if (episodeEntity8 != null && (advUnlock = episodeEntity8.getAdvUnlock()) != null && advUnlock.getAdv_chapters() > 0) {
                                arrayList.add(buttonBean);
                                if (advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                                    AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                                    com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.PLAY_REWARD_UNLOCK_LIMIT);
                                } else {
                                    AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                                    com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.PLAY_REWARD_UNLOCK);
                                }
                            }
                        } else if (type == 2) {
                            buttonBean.setIconRes(xxa.a.n0() ? R.drawable.icon_coins_16 : 0);
                            arrayList.add(buttonBean);
                        } else if (type == 3) {
                            arrayList.add(new h47(buttonBean));
                        } else if (type == 4) {
                            arrayList.add(buttonBean);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    String strO2 = ji1.o(R.string.unlock_now);
                    strO2.getClass();
                    arrayList.add(new ButtonBean(2, strO2, null, true, 0, 0, 0, null, 244, null));
                }
                if (recyclerView2.getItemDecorationCount() == 0) {
                    i2 = 0;
                    recyclerView2.addItemDecoration(new rl9(0, 0, goa.e(12.0f), true));
                } else {
                    i2 = 0;
                }
                recyclerView2.setItemAnimator(null);
                recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
                Context context3 = recyclerView2.getContext();
                AppCompatActivity appCompatActivity = context3 instanceof AppCompatActivity ? (AppCompatActivity) context3 : null;
                if (appCompatActivity != null) {
                    hc adButtonHelper = getAdButtonHelper();
                    e47 e47Var = new e47(this, i4);
                    EpisodeEntity episodeEntity9 = getEpisodeEntity();
                    observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.M(appCompatActivity, adButtonHelper, e47Var, true, episodeEntity9 != null ? episodeEntity9.getUnlock_cost() : i2, this.x, new e47(this, i3), null, new r55(18, this, recyclerView2), null, null, null, 7456));
                }
                observableListMultiTypeAdapter.register(h47.class, (ItemViewDelegate) new p47(this, recyclerView2, hVar4, recyclerView2.getContext()));
                recyclerView2.setAdapter(observableListMultiTypeAdapter);
            }
            checkBox.setOnCheckedChangeListener(new g61(hVar2, 5));
            v("show");
            EpisodeEntity episodeEntity10 = hVar2.F;
            if (episodeEntity10 != null) {
                c.q1(lt8.a, "chap_play_scene", "player", "play_this_episode", episodeEntity10.getBook_id(), episodeEntity10.getChapter_id(), episodeEntity10.getSerial_number(), 0, 192);
            }
        }
        k();
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewPlayerPanelView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ NewPlayerPanelView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
