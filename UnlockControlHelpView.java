package com.newleaf.app.android.victor.player.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.player.PlayBackStatistics$PopupTypes;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewAdAndSubUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.newunlock.NewSubscribeUnlockDialog;
import com.newleaf.app.android.victor.player.newunlock.NewWatchAdDialog;
import defpackage.a86;
import defpackage.cta;
import defpackage.cy7;
import defpackage.dta;
import defpackage.eta;
import defpackage.fea;
import defpackage.fo8;
import defpackage.fta;
import defpackage.gn4;
import defpackage.gta;
import defpackage.hta;
import defpackage.i17;
import defpackage.ib;
import defpackage.ih1;
import defpackage.ita;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.jz7;
import defpackage.ki1;
import defpackage.kta;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.ota;
import defpackage.pr9;
import defpackage.ps7;
import defpackage.q47;
import defpackage.rea;
import defpackage.rv;
import defpackage.s2b;
import defpackage.s8a;
import defpackage.u8b;
import defpackage.uka;
import defpackage.v47;
import defpackage.xl0;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yt9;
import java.util.Calendar;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001e\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR*\u0010'\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/player/view/UnlockControlHelpView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "setAttrs", "(Landroid/util/AttributeSet;)V", "b", "I", "getStyle", "()I", "setStyle", "(I)V", "Lxw5;", "e", "Lkotlin/Lazy;", "getLoadingDialog", "()Lxw5;", "loadingDialog", "l", "getMLoadingDialog", "mLoadingDialog", "Lkotlin/Function0;", "", "p", "Lkotlin/jvm/functions/Function0;", "getCloseCallback", "()Lkotlin/jvm/functions/Function0;", "setCloseCallback", "(Lkotlin/jvm/functions/Function0;)V", "closeCallback", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnlockControlHelpView extends FrameLayout {
    public static final /* synthetic */ int q = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public AttributeSet attrs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int style;
    public final String c;
    public h d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy loadingDialog;
    public NewRechargeDialog f;
    public NewWatchAdDialog g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public NewSubscribeUnlockDialog f2255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public NewAdAndSubUnlockDialog f2256i;
    public fea j;
    public VipUpgradeDialog k;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy mLoadingDialog;
    public boolean m;
    public boolean n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Function0 closeCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnlockControlHelpView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.attrs = attributeSet;
        this.style = i2;
        this.c = "UnlockControlHelpView";
        this.loadingDialog = kotlin.a.b(new ib(context, 19));
        this.mLoadingDialog = kotlin.a.b(new ib(context, 20));
    }

    public static Unit a(UnlockControlHelpView unlockControlHelpView) {
        unlockControlHelpView.getMLoadingDialog().dismiss();
        rea.j(ji1.o(R.string.no_network_check_network));
        return Unit.a;
    }

    public static Unit b(UnlockControlHelpView unlockControlHelpView) {
        unlockControlHelpView.getMLoadingDialog().dismiss();
        unlockControlHelpView.D();
        return Unit.a;
    }

    public static Unit c(UnlockControlHelpView unlockControlHelpView) {
        Context context = unlockControlHelpView.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && !appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed()) {
            xw5 loadingDialog = unlockControlHelpView.getLoadingDialog();
            try {
                if (loadingDialog.isShowing()) {
                    loadingDialog.dismiss();
                }
            } catch (Exception unused) {
            }
        }
        return Unit.a;
    }

    private final xw5 getLoadingDialog() {
        return (xw5) this.loadingDialog.getValue();
    }

    private final xw5 getMLoadingDialog() {
        return (xw5) this.mLoadingDialog.getValue();
    }

    public static boolean p() {
        try {
            Lazy lazy = s2b.a;
            long jLongValue = s2b.k().d(0L, "paywall_unlock_process_revert_flag").longValue();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLongValue);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(System.currentTimeMillis());
            return calendar2.get(6) == calendar.get(6);
        } catch (Exception unused) {
            return false;
        }
    }

    public static void t(UnlockControlHelpView unlockControlHelpView, EpisodeEntity episodeEntity, boolean z, boolean z2, int i2) {
        h hVar;
        mr6 mr6Var;
        Integer num;
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if (z) {
            unlockControlHelpView.s(episodeEntity, true, true);
            return;
        }
        h hVar2 = unlockControlHelpView.d;
        if (hVar2 != null) {
            hVar2.H = episodeEntity.getChapter_id();
        }
        if ((z2 || xxa.a.y() >= episodeEntity.getUnlock_cost()) && (hVar = unlockControlHelpView.d) != null) {
            String chapter_id = episodeEntity.getChapter_id();
            h hVar3 = unlockControlHelpView.d;
            h.i0(hVar, null, chapter_id, 1, (hVar3 == null || (mr6Var = hVar3.x) == null || (num = (Integer) mr6Var.getValue()) == null) ? 0 : num.intValue(), null, 497);
        }
        unlockControlHelpView.s(episodeEntity, false, true);
    }

    public final void A(EpisodeEntity episodeEntity) {
        if (xxa.a.y() < episodeEntity.getUnlock_cost()) {
            z(episodeEntity, true);
        } else if (episodeEntity.is_auto() != 0) {
            t(this, episodeEntity, false, false, 14);
        } else if (this.d != null) {
            C();
        }
    }

    public final void B() {
        NewSubscribeUnlockDialog newSubscribeUnlockDialog = this.f2255h;
        int i2 = 1;
        if (newSubscribeUnlockDialog == null || !newSubscribeUnlockDialog.d) {
            NewSubscribeUnlockDialog newSubscribeUnlockDialog2 = new NewSubscribeUnlockDialog();
            newSubscribeUnlockDialog2.g = new v47(newSubscribeUnlockDialog2, 8);
            newSubscribeUnlockDialog2.f2216i = new hta(this, 0);
            newSubscribeUnlockDialog2.j = new hta(this, i2);
            newSubscribeUnlockDialog2.k = new cta(this, 2);
            this.f2255h = newSubscribeUnlockDialog2;
            Context context = getContext();
            context.getClass();
            w supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            supportFragmentManager.getClass();
            newSubscribeUnlockDialog2.x(supportFragmentManager);
        }
    }

    public final void C() {
        LiveEventBus.get("hide_new_unlock").post("");
        LiveEventBus.get("show_new_unlock").post("");
        j(false);
    }

    public final void D() {
        VipUpgradeDialog vipUpgradeDialog = this.k;
        if (vipUpgradeDialog == null || !vipUpgradeDialog.d) {
            VipUpgradeDialog vipUpgradeDialog2 = new VipUpgradeDialog();
            vipUpgradeDialog2.o = new s8a(25);
            vipUpgradeDialog2.p = new cta(this, 15);
            this.k = vipUpgradeDialog2;
            Context context = getContext();
            context.getClass();
            w supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            supportFragmentManager.getClass();
            vipUpgradeDialog2.x(supportFragmentManager);
        }
    }

    public final void E(EpisodeEntity episodeEntity, boolean z, boolean z2) {
        UnlockModelBean unlockModelBean;
        Context context = getContext();
        context.getClass();
        xl0 xl0Var = new xl0((AppCompatActivity) context);
        Context context2 = getContext();
        context2.getClass();
        h hVar = this.d;
        int unlock_flow = (hVar == null || (unlockModelBean = hVar.l1) == null) ? 1 : unlockModelBean.getUnlock_flow();
        h hVar2 = this.d;
        xl0.b(xl0Var, context2, "play_scene_", unlock_flow, (hVar2 == null || hVar2.b0()) ? false : true, null, new eta(this, episodeEntity, z, z2), 184);
    }

    public final boolean F(h hVar) {
        EpisodeEntity episodeEntity = hVar.F;
        if (episodeEntity == null) {
            return false;
        }
        hVar.H = null;
        j(false);
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null && !appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed()) {
            xw5 loadingDialog = getLoadingDialog();
            try {
                if (!loadingDialog.isShowing()) {
                    loadingDialog.show();
                }
            } catch (Exception unused) {
            }
        }
        String chapter_id = episodeEntity.getChapter_id();
        Integer num = (Integer) hVar.x.getValue();
        h.i0(hVar, null, chapter_id, 1, num != null ? num.intValue() : 0, new cta(this, 3), 241);
        return true;
    }

    public final void d(h hVar) {
        hVar.getClass();
        this.d = hVar;
        if (hVar.m1 != null) {
            D();
            return;
        }
        getMLoadingDialog().show();
        hVar.J(new cta(this, 8), new hta(this, 4));
    }

    public final void e(Function2 function2, int i2) {
        boolean zBooleanValue;
        String book_id;
        String chapter_id;
        UnlockModelBean unlockModelBean;
        UnlockModelBean unlockModelBean2;
        EpisodeEntity episodeEntity;
        String t_book_id;
        EpisodeEntity episodeEntity2;
        EpisodeEntity episodeEntity3;
        EpisodeEntity episodeEntity4;
        Lazy lazy = s2b.a;
        int i3 = 0;
        try {
            zBooleanValue = s2b.k().a("comeback_gift_has_trigger_" + xxa.a.A(), false).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            h hVar = this.d;
            int i4 = 1;
            if (hVar == null || !hVar.b0()) {
                com.newleaf.app.android.victor.manager.c cVar = com.newleaf.app.android.victor.manager.c.a;
                com.newleaf.app.android.victor.manager.c.e(i2);
                ReportBean reportBean = new ReportBean();
                h hVar2 = this.d;
                String str = "";
                if (hVar2 == null || (episodeEntity4 = hVar2.F) == null || (book_id = episodeEntity4.getBook_id()) == null) {
                    book_id = "";
                }
                reportBean.setBookId(book_id);
                h hVar3 = this.d;
                if (hVar3 == null || (episodeEntity3 = hVar3.F) == null || (chapter_id = episodeEntity3.getChapter_id()) == null) {
                    chapter_id = "";
                }
                reportBean.setChapterId(chapter_id);
                h hVar4 = this.d;
                reportBean.setChapterOrderId((hVar4 == null || (episodeEntity2 = hVar4.F) == null) ? 0 : Integer.valueOf(episodeEntity2.getSerial_number()));
                h hVar5 = this.d;
                if (hVar5 != null && (episodeEntity = hVar5.F) != null && (t_book_id = episodeEntity.getT_book_id()) != null) {
                    str = t_book_id;
                }
                reportBean.setTBookId(str);
                h hVar6 = this.d;
                reportBean.setPlayTraceId(hVar6 != null ? hVar6.R0 : null);
                h hVar7 = this.d;
                reportBean.setReportInfo(hVar7 != null ? hVar7.x1 : null);
                reportBean.setPageName("player");
                reportBean.setSceneName("chap_play_scene");
                h hVar8 = this.d;
                reportBean.setUnlockFlow((hVar8 == null || (unlockModelBean2 = hVar8.l1) == null) ? null : Integer.valueOf(unlockModelBean2.getUnlock_flow()));
                h hVar9 = this.d;
                reportBean.setPayMode((hVar9 == null || (unlockModelBean = hVar9.l1) == null) ? null : Integer.valueOf(unlockModelBean.getPay_mode()));
                Context context = getContext();
                context.getClass();
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                h hVar10 = this.d;
                com.newleaf.app.android.victor.manager.c.d(appCompatActivity, i2, reportBean, hVar10 != null ? hVar10.F : null, new ota(this, i2, i3), new i(this, function2, i4));
                return;
            }
        }
        function2.invoke(null, Boolean.FALSE);
    }

    public final void f(boolean z, h hVar, Function1 function1) {
        if (hVar.F != null) {
            int iY = xxa.a.y();
            EpisodeEntity episodeEntity = hVar.F;
            episodeEntity.getClass();
            if (iY >= episodeEntity.getUnlock_cost()) {
                function1.invoke(Boolean.FALSE);
                return;
            }
        }
        Context context = getContext();
        context.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
        com.newleaf.app.android.victor.manager.a.a(activityB instanceof AppCompatActivity ? (AppCompatActivity) activityB : null, getMLoadingDialog(), new gn4(hVar, null, 2), z, function1, new jz7(hVar, 3), new cta(this, 7), null);
    }

    public final void g(Function0 function0) {
        Context context = getContext();
        context.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
        AppCompatActivity appCompatActivity = activityB instanceof AppCompatActivity ? (AppCompatActivity) activityB : null;
        h hVar = this.d;
        if (appCompatActivity == null || hVar == null) {
            function0.invoke();
            return;
        }
        PlayletEntity playletEntity = hVar.E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        String str = book_id == null ? "" : book_id;
        PlayletEntity playletEntity2 = hVar.E;
        String t_book_id = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
        String str2 = t_book_id == null ? "" : t_book_id;
        EpisodeEntity episodeEntity = hVar.F;
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        String str3 = chapter_id == null ? "" : chapter_id;
        EpisodeEntity episodeEntity2 = hVar.F;
        int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
        String str4 = hVar.R0;
        String str5 = hVar.x1;
        PlayletEntity playletEntity3 = hVar.E;
        Integer book_source = playletEntity3 != null ? playletEntity3.getBook_source() : null;
        CopyOnWriteArrayList copyOnWriteArrayList = hVar.t;
        PlayletEntity playletEntity4 = hVar.E;
        Integer numA = com.newleaf.app.android.victor.lottery.a.a(copyOnWriteArrayList, playletEntity4 != null ? Integer.valueOf(playletEntity4.getChapter_count()) : null);
        UnlockControlHelpView$checkLotteryAfterPaymentPanelClosed$1 unlockControlHelpView$checkLotteryAfterPaymentPanelClosed$1 = new UnlockControlHelpView$checkLotteryAfterPaymentPanelClosed$1(hVar);
        fta ftaVar = new fta(this, hVar, function0, 1);
        str4.getClass();
        com.newleaf.app.android.victor.lottery.a.h(appCompatActivity, 3, str, str2, str3, serial_number, str4, str5, book_source, numA, unlockControlHelpView$checkLotteryAfterPaymentPanelClosed$1, ftaVar);
    }

    @Nullable
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @Nullable
    public final Function0<Unit> getCloseCallback() {
        return this.closeCallback;
    }

    public final int getStyle() {
        return this.style;
    }

    public final void h(Function0 function0) {
        Context context = getContext();
        context.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
        AppCompatActivity appCompatActivity = activityB instanceof AppCompatActivity ? (AppCompatActivity) activityB : null;
        h hVar = this.d;
        if (appCompatActivity == null || hVar == null) {
            function0.invoke();
            return;
        }
        PlayletEntity playletEntity = hVar.E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        String str = book_id == null ? "" : book_id;
        PlayletEntity playletEntity2 = hVar.E;
        String t_book_id = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
        String str2 = t_book_id == null ? "" : t_book_id;
        EpisodeEntity episodeEntity = hVar.F;
        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
        String str3 = chapter_id == null ? "" : chapter_id;
        EpisodeEntity episodeEntity2 = hVar.F;
        int i2 = 0;
        int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
        String str4 = hVar.R0;
        String str5 = hVar.x1;
        PlayletEntity playletEntity3 = hVar.E;
        Integer book_source = playletEntity3 != null ? playletEntity3.getBook_source() : null;
        CopyOnWriteArrayList copyOnWriteArrayList = hVar.t;
        PlayletEntity playletEntity4 = hVar.E;
        Integer numA = com.newleaf.app.android.victor.lottery.a.a(copyOnWriteArrayList, playletEntity4 != null ? Integer.valueOf(playletEntity4.getChapter_count()) : null);
        UnlockControlHelpView$checkLotteryBeforePaymentPanel$1 unlockControlHelpView$checkLotteryBeforePaymentPanel$1 = new UnlockControlHelpView$checkLotteryBeforePaymentPanel$1(hVar);
        fta ftaVar = new fta(this, hVar, function0, i2);
        str4.getClass();
        com.newleaf.app.android.victor.lottery.a.h(appCompatActivity, 4, str, str2, str3, serial_number, str4, str5, book_source, numA, unlockControlHelpView$checkLotteryBeforePaymentPanel$1, ftaVar);
    }

    public final void i(VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr, Function2 function2) {
        String book_id;
        String chapter_id;
        UnlockModelBean unlockModelBean;
        UnlockModelBean unlockModelBean2;
        EpisodeEntity episodeEntity;
        String t_book_id;
        EpisodeEntity episodeEntity2;
        EpisodeEntity episodeEntity3;
        EpisodeEntity episodeEntity4;
        UnlockModelBean unlockModelBean3;
        h hVar = this.d;
        if (hVar != null && (unlockModelBean3 = hVar.l1) != null && unlockModelBean3.getPay_mode() == 3) {
            function2.invoke(null, Boolean.FALSE);
            return;
        }
        ReportBean reportBean = new ReportBean();
        h hVar2 = this.d;
        String str = "";
        if (hVar2 == null || (episodeEntity4 = hVar2.F) == null || (book_id = episodeEntity4.getBook_id()) == null) {
            book_id = "";
        }
        reportBean.setBookId(book_id);
        h hVar3 = this.d;
        if (hVar3 == null || (episodeEntity3 = hVar3.F) == null || (chapter_id = episodeEntity3.getChapter_id()) == null) {
            chapter_id = "";
        }
        reportBean.setChapterId(chapter_id);
        h hVar4 = this.d;
        int i2 = 0;
        reportBean.setChapterOrderId((hVar4 == null || (episodeEntity2 = hVar4.F) == null) ? 0 : Integer.valueOf(episodeEntity2.getSerial_number()));
        h hVar5 = this.d;
        if (hVar5 != null && (episodeEntity = hVar5.F) != null && (t_book_id = episodeEntity.getT_book_id()) != null) {
            str = t_book_id;
        }
        reportBean.setTBookId(str);
        h hVar6 = this.d;
        reportBean.setPlayTraceId(hVar6 != null ? hVar6.R0 : null);
        h hVar7 = this.d;
        reportBean.setReportInfo(hVar7 != null ? hVar7.x1 : null);
        reportBean.setPageName("player");
        reportBean.setSceneName("chap_play_scene");
        h hVar8 = this.d;
        reportBean.setUnlockFlow((hVar8 == null || (unlockModelBean2 = hVar8.l1) == null) ? null : Integer.valueOf(unlockModelBean2.getUnlock_flow()));
        h hVar9 = this.d;
        reportBean.setPayMode((hVar9 == null || (unlockModelBean = hVar9.l1) == null) ? null : Integer.valueOf(unlockModelBean.getPay_mode()));
        p pVar = p.a;
        Context context = getContext();
        context.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        h hVar10 = this.d;
        p.u(appCompatActivity, vipLimitTimeDiscountManager$DialogShowSceneArr, reportBean, hVar10 != null ? hVar10.F : null, null, new gta(this, 2), new i(this, function2, i2), 40);
    }

    public final void j(boolean z) {
        Function0 function0;
        setVisibility(8);
        this.m = false;
        removeAllViews();
        if (z && (function0 = this.closeCallback) != null) {
            function0.invoke();
        }
        if (!this.n) {
            r();
        }
        this.n = false;
    }

    public final void k(h hVar) {
        UnlockModelBean unlockModelBean;
        Integer numValueOf = (hVar == null || (unlockModelBean = hVar.l1) == null) ? null : Integer.valueOf(unlockModelBean.getPay_mode());
        int i2 = 0;
        if (numValueOf != null && numValueOf.intValue() == 4) {
            i(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL}, new gta(this, i2));
            return;
        }
        int i3 = 1;
        if (numValueOf != null && numValueOf.intValue() == 5) {
            i(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL}, new gta(this, i3));
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            LiveEventBus.get("show_new_unlock").post("");
            j(false);
            return;
        }
        if (hVar == null) {
            return;
        }
        int iO = o(hVar.l1);
        int unlock_process = hVar.l1.getUnlock_process();
        boolean z = this.o;
        StringBuilder sbM = jl5.m(unlock_process, iO, "dealNewUnlockProcess   origProcess=", "   curProcess=", "  isRevertUnlockProcess=");
        sbM.append(z);
        sbM.append(" ");
        rv.S(this.c, sbM.toString());
        int i4 = 3;
        if (iO == 1) {
            i(new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL}, new gta(this, hVar, i4));
            return;
        }
        if (iO == 2) {
            f(true, hVar, new ita(hVar, this));
        } else {
            if (iO != 3) {
                return;
            }
            LiveEventBus.get("show_new_unlock").post("");
            j(false);
        }
    }

    public final void l(h hVar) {
        UnlockModelBean unlockModelBean = hVar.l1;
        EpisodeEntity episodeEntity = hVar.F;
        boolean z = episodeEntity == null || xxa.a.y() < episodeEntity.getUnlock_cost();
        int pay_mode = unlockModelBean.getPay_mode();
        if (pay_mode == 4) {
            w(true, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL}, new cta(this, 16));
            return;
        }
        if (pay_mode == 5) {
            w(true, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL}, new cta(this, 17));
            return;
        }
        if (pay_mode == 6) {
            w(true, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL}, new cta(this, hVar, 18));
            return;
        }
        int iO = o(unlockModelBean);
        if (iO == 1) {
            w(false, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_UNLOCK_PANEL}, new cta(this, hVar, 0));
        } else if (iO == 2) {
            w(z, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL, VipLimitTimeDiscountManager$DialogShowScene.BEFORE_CHARGE_PANEL}, new dta(hVar, this));
        } else {
            if (iO != 3) {
                return;
            }
            w(true, new VipLimitTimeDiscountManager$DialogShowScene[]{VipLimitTimeDiscountManager$DialogShowScene.BEFORE_FIRST_PROCESS_PANEL}, new cta(this, hVar, 1));
        }
    }

    public final void m(h hVar) {
        int popupBundleSwitch;
        EpisodeEntity episodeEntity;
        hVar.getClass();
        this.o = false;
        setVisibility(0);
        this.d = hVar;
        r();
        Integer num = com.newleaf.app.android.victor.marketing.a.d;
        if (num == null || !Intrinsics.b(com.newleaf.app.android.victor.marketing.a.c, xxa.a.A())) {
            UserInfo userInfoB = xxa.a.B();
            popupBundleSwitch = userInfoB != null ? userInfoB.getPopupBundleSwitch() : 0;
        } else {
            popupBundleSwitch = num.intValue();
        }
        int unlock_process = 1;
        if (popupBundleSwitch == 1) {
            hVar.y1 = false;
            p pVar = p.a;
            p.f(hVar.F);
            l(hVar);
            return;
        }
        p pVar2 = p.a;
        h hVar2 = this.d;
        Integer numValueOf = null;
        p.f(hVar2 != null ? hVar2.F : null);
        if (hVar.l1.getPay_mode() != 4 && hVar.l1.getPay_mode() != 5 && hVar.l1.getPay_mode() != 6) {
            UnlockModelBean unlockModelBean = hVar.l1;
            if (unlockModelBean.getUnlock_process() != 3 && q(unlockModelBean) && p()) {
                int unlock_process2 = unlockModelBean.getUnlock_process();
                if (unlock_process2 == 1) {
                    unlock_process = 2;
                } else if (unlock_process2 != 2) {
                    unlock_process = unlockModelBean.getUnlock_process();
                }
            } else {
                unlock_process = unlockModelBean.getUnlock_process();
            }
            numValueOf = Integer.valueOf(unlock_process);
        }
        cta ctaVar = new cta(this, 10);
        int pay_mode = hVar.l1.getPay_mode();
        if (pay_mode == 4 || pay_mode == 5 || (pay_mode != 6 && ((numValueOf == null || numValueOf.intValue() != 3) && numValueOf != null && numValueOf.intValue() == 2 && ((episodeEntity = hVar.F) == null || xxa.a.y() < episodeEntity.getUnlock_cost())))) {
            h(ctaVar);
        } else {
            ctaVar.invoke();
        }
    }

    public final void n() {
        if (this.m) {
            return;
        }
        this.m = true;
        yt9 yt9Var = com.newleaf.app.android.victor.lottery.a.j;
        com.newleaf.app.android.victor.lottery.a.j = null;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        LotteryWebDialog lotteryWebDialog = com.newleaf.app.android.victor.lottery.a.k;
        com.newleaf.app.android.victor.lottery.a.k = null;
        if (lotteryWebDialog != null) {
            lotteryWebDialog.n = null;
            lotteryWebDialog.p.removeCallbacksAndMessages(null);
            try {
                lotteryWebDialog.dismissAllowingStateLoss();
            } catch (Exception e) {
                jl5.t("dismiss player dialog failed: ", e.getMessage(), "LotteryWebDialog");
            }
        }
        NewWatchAdDialog newWatchAdDialog = this.g;
        if (newWatchAdDialog != null && newWatchAdDialog.isAdded()) {
            NewWatchAdDialog newWatchAdDialog2 = this.g;
            if (newWatchAdDialog2 != null) {
                newWatchAdDialog2.f2219h = false;
                newWatchAdDialog2.dismissAllowingStateLoss();
            }
            this.g = null;
        }
        NewRechargeDialog newRechargeDialog = this.f;
        if (newRechargeDialog != null && newRechargeDialog.isAdded()) {
            NewRechargeDialog newRechargeDialog2 = this.f;
            if (newRechargeDialog2 != null) {
                newRechargeDialog2.x = false;
                newRechargeDialog2.dismissAllowingStateLoss();
            }
            this.f = null;
        }
        NewSubscribeUnlockDialog newSubscribeUnlockDialog = this.f2255h;
        if (newSubscribeUnlockDialog != null && newSubscribeUnlockDialog.isAdded()) {
            NewSubscribeUnlockDialog newSubscribeUnlockDialog2 = this.f2255h;
            if (newSubscribeUnlockDialog2 != null) {
                newSubscribeUnlockDialog2.r = false;
                newSubscribeUnlockDialog2.dismissAllowingStateLoss();
            }
            this.f2255h = null;
        }
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = this.f2256i;
        if (newAdAndSubUnlockDialog != null && newAdAndSubUnlockDialog.isAdded()) {
            NewAdAndSubUnlockDialog newAdAndSubUnlockDialog2 = this.f2256i;
            if (newAdAndSubUnlockDialog2 != null) {
                newAdAndSubUnlockDialog2.f2209h = false;
                newAdAndSubUnlockDialog2.dismissAllowingStateLoss();
            }
            this.f2256i = null;
        }
        fea feaVar = this.j;
        if (feaVar != null && feaVar.isShowing()) {
            fea feaVar2 = this.j;
            if (feaVar2 != null) {
                feaVar2.dismiss();
            }
            this.j = null;
        }
        LiveEventBus.get("hide_new_unlock").post("");
        j(true);
    }

    public final int o(UnlockModelBean unlockModelBean) {
        int unlock_process;
        boolean z = false;
        if (unlockModelBean.getUnlock_process() != 3 && q(unlockModelBean)) {
            boolean zP = p();
            String str = this.c;
            if (zP) {
                rv.S(str, "not first display panel,start revert process");
                int unlock_process2 = unlockModelBean.getUnlock_process();
                if (unlock_process2 == 1) {
                    unlock_process = 2;
                    z = true;
                } else if (unlock_process2 != 2) {
                    unlock_process = unlockModelBean.getUnlock_process();
                } else {
                    unlock_process = 1;
                    z = true;
                }
            } else {
                rv.S(str, "First display panel of the day");
                Lazy lazy = s2b.a;
                s2b.k().i(System.currentTimeMillis(), "paywall_unlock_process_revert_flag");
                unlock_process = unlockModelBean.getUnlock_process();
            }
        } else {
            unlock_process = unlockModelBean.getUnlock_process();
        }
        this.o = z;
        return unlock_process;
    }

    public final boolean q(UnlockModelBean unlockModelBean) {
        EpisodeEntity episodeEntity;
        boolean unlockProcessRevert = unlockModelBean.getUnlockProcessRevert();
        boolean z = unlockModelBean.getUnlock_process() == 1 || unlockModelBean.getUnlock_process() == 2;
        int iY = xxa.a.y();
        h hVar = this.d;
        boolean z2 = iY < ((hVar == null || (episodeEntity = hVar.F) == null) ? 0 : episodeEntity.getUnlock_cost());
        rv.S(this.c, "isPaywallUnlockProcessRevertTest  isOpenRevertSwitch=" + unlockProcessRevert + "  isSupportRevertProcess=" + z + "  isLowBalance=" + z2);
        return unlockProcessRevert && z && z2;
    }

    public final void r() {
        h hVar = this.d;
        if (hVar != null) {
            Context context = getContext();
            context.getClass();
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            int i2 = hVar.F1;
            int i3 = 1;
            if (i2 != 1 && i2 == 2) {
                Context context2 = getContext();
                context2.getClass();
                i3 = u8b.f((AppCompatActivity) context2) == 1 ? 0 : 8;
            }
            appCompatActivity.setRequestedOrientation(i3);
        }
    }

    public final void s(EpisodeEntity episodeEntity, boolean z, boolean z2) {
        PlayletEntity playletEntity;
        if (!z) {
            LiveEventBus.get("recharge_success").post("");
            return;
        }
        h hVar = this.d;
        if (hVar != null && (playletEntity = hVar.E) != null) {
            playletEntity.setVip_status(1);
        }
        String book_id = episodeEntity.getBook_id();
        String chapter_id = episodeEntity.getChapter_id();
        LiveEventBus.get("recharge_success").post(new fo8(book_id == null ? "" : book_id, chapter_id == null ? "" : chapter_id, "player_dialog", episodeEntity.getSerial_number(), z2, "normal"));
    }

    public final void setAttrs(@Nullable AttributeSet attributeSet) {
        this.attrs = attributeSet;
    }

    public final void setCloseCallback(@Nullable Function0<Unit> function0) {
        this.closeCallback = function0;
    }

    public final void setStyle(int i2) {
        this.style = i2;
    }

    public final void u() {
        ps7 ps7Var;
        Context context = getContext();
        context.getClass();
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        if (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed() || appCompatActivity.getSupportFragmentManager().N() || getVisibility() != 0 || this.m) {
            j(false);
            return;
        }
        NewWatchAdDialog newWatchAdDialog = new NewWatchAdDialog();
        newWatchAdDialog.f2220i = new cta(this, 14);
        this.g = newWatchAdDialog;
        w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        newWatchAdDialog.D(supportFragmentManager);
        h hVar = this.d;
        if (hVar == null || (ps7Var = hVar.v1) == null) {
            return;
        }
        ps7Var.n(PlayBackStatistics$PopupTypes.POPUP_LOCK_AD);
    }

    public final void v(h hVar) {
        h hVar2;
        EpisodeEntity episodeEntity;
        EpisodeEntity episodeEntity2;
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        String strD0 = mq5.d0(System.currentTimeMillis());
        strD0.getClass();
        if (com.newleaf.app.android.victor.util.g.D(strD0) < hVar.l1.getRewardsGuideLimitCount() && (hVar2 = this.d) != null && (episodeEntity = hVar2.F) != null && episodeEntity.getIs_lock() == 1) {
            com.newleaf.app.android.victor.manager.l lVar = xxa.a;
            if (!lVar.p0()) {
                int iY = lVar.y();
                h hVar3 = this.d;
                if (iY < ((hVar3 == null || (episodeEntity2 = hVar3.F) == null) ? 0 : episodeEntity2.getUnlock_cost())) {
                    h hVar4 = this.d;
                    if ((hVar4 != null ? hVar4.N : false) && (hVar4 == null || !hVar4.b0())) {
                        fea feaVar = this.j;
                        if ((feaVar == null || !feaVar.isShowing()) && getVisibility() == 0 && !this.m) {
                            Context context = getContext();
                            context.getClass();
                            fea feaVar2 = new fea(context, hVar.F, new cta(this, hVar, 12), new cta(this, 13));
                            this.j = feaVar2;
                            feaVar2.show();
                            String strD1 = mq5.d0(System.currentTimeMillis());
                            strD1.getClass();
                            String strD2 = mq5.d0(System.currentTimeMillis());
                            strD2.getClass();
                            com.newleaf.app.android.victor.util.g.u0(com.newleaf.app.android.victor.util.g.D(strD2) + 1, strD1);
                            LiveEventBus.get("hide_new_unlock").post("");
                            return;
                        }
                        return;
                    }
                }
            }
        }
        C();
    }

    public final void w(boolean z, VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr, Function0 function0) {
        x(102, z, true, vipLimitTimeDiscountManager$DialogShowSceneArr, null, new ih1(10, function0));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    public final void x(int i2, boolean z, boolean z2, VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr, pr9 pr9Var, final Function1 function1) {
        int i3;
        boolean z3;
        EpisodeEntity episodeEntity;
        String str;
        String book_id;
        EpisodeEntity episodeEntity2;
        String chapter_id;
        EpisodeEntity episodeEntity3;
        String t_book_id;
        h hVar = this.d;
        Context context = getContext();
        context.getClass();
        Activity activityB = com.newleaf.app.android.victor.common.a.b(context);
        final AppCompatActivity appCompatActivity = activityB instanceof AppCompatActivity ? (AppCompatActivity) activityB : null;
        if (hVar == null || appCompatActivity == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        int i4 = 1;
        if (z) {
            i3 = i2;
            if (i3 != 105 || !hVar.y1) {
                z3 = true;
            }
            Integer numValueOf = Integer.valueOf(hVar.l1.getPay_mode());
            cy7 cy7VarA = com.newleaf.app.android.victor.marketing.b.a(hVar, hVar.F);
            ReportBean reportBean = new ReportBean();
            episodeEntity = hVar.F;
            str = "";
            if (episodeEntity != null || (book_id = episodeEntity.getBook_id()) == null) {
                book_id = "";
            }
            reportBean.setBookId(book_id);
            episodeEntity2 = hVar.F;
            if (episodeEntity2 != null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
                chapter_id = "";
            }
            reportBean.setChapterId(chapter_id);
            EpisodeEntity episodeEntity4 = hVar.F;
            reportBean.setChapterOrderId(Integer.valueOf(episodeEntity4 != null ? episodeEntity4.getSerial_number() : 0));
            episodeEntity3 = hVar.F;
            if (episodeEntity3 != null && (t_book_id = episodeEntity3.getT_book_id()) != null) {
                str = t_book_id;
            }
            reportBean.setTBookId(str);
            reportBean.setPlayTraceId(hVar.R0);
            reportBean.setReportInfo(hVar.x1);
            reportBean.setPageName("player");
            reportBean.setSceneName("chap_play_scene");
            reportBean.setUnlockFlow(Integer.valueOf(hVar.l1.getUnlock_flow()));
            reportBean.setPayMode(Integer.valueOf(hVar.l1.getPay_mode()));
            a86.c(new uka(appCompatActivity, i3, null, vipLimitTimeDiscountManager$DialogShowSceneArr, z3, z2, numValueOf, cy7VarA, null, reportBean, hVar.F, null, false, null, new dta(this, hVar, i4), new ih1(11, pr9Var), new gta(this, vipLimitTimeDiscountManager$DialogShowSceneArr, 4), null, 291396), new Function1() { // from class: com.newleaf.app.android.victor.player.view.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    int i5 = UnlockControlHelpView.q;
                    AppCompatActivity appCompatActivity2 = appCompatActivity;
                    ki1.C(androidx.lifecycle.b.a(appCompatActivity2), null, null, new UnlockControlHelpView$showMarketingPopup$1$1(appCompatActivity2, this, function1, zBooleanValue, null), 3);
                    return Unit.a;
                }
            });
        }
        i3 = i2;
        z3 = false;
        Integer numValueOf2 = Integer.valueOf(hVar.l1.getPay_mode());
        cy7 cy7VarA2 = com.newleaf.app.android.victor.marketing.b.a(hVar, hVar.F);
        ReportBean reportBean2 = new ReportBean();
        episodeEntity = hVar.F;
        str = "";
        if (episodeEntity != null) {
            book_id = "";
        } else {
            book_id = "";
        }
        reportBean2.setBookId(book_id);
        episodeEntity2 = hVar.F;
        if (episodeEntity2 != null) {
            chapter_id = "";
        } else {
            chapter_id = "";
        }
        reportBean2.setChapterId(chapter_id);
        EpisodeEntity episodeEntity5 = hVar.F;
        reportBean2.setChapterOrderId(Integer.valueOf(episodeEntity5 != null ? episodeEntity5.getSerial_number() : 0));
        episodeEntity3 = hVar.F;
        if (episodeEntity3 != null) {
            str = t_book_id;
        }
        reportBean2.setTBookId(str);
        reportBean2.setPlayTraceId(hVar.R0);
        reportBean2.setReportInfo(hVar.x1);
        reportBean2.setPageName("player");
        reportBean2.setSceneName("chap_play_scene");
        reportBean2.setUnlockFlow(Integer.valueOf(hVar.l1.getUnlock_flow()));
        reportBean2.setPayMode(Integer.valueOf(hVar.l1.getPay_mode()));
        a86.c(new uka(appCompatActivity, i3, null, vipLimitTimeDiscountManager$DialogShowSceneArr, z3, z2, numValueOf2, cy7VarA2, null, reportBean2, hVar.F, null, false, null, new dta(this, hVar, i4), new ih1(11, pr9Var), new gta(this, vipLimitTimeDiscountManager$DialogShowSceneArr, 4), null, 291396), new Function1() { // from class: com.newleaf.app.android.victor.player.view.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i5 = UnlockControlHelpView.q;
                AppCompatActivity appCompatActivity2 = appCompatActivity;
                ki1.C(androidx.lifecycle.b.a(appCompatActivity2), null, null, new UnlockControlHelpView$showMarketingPopup$1$1(appCompatActivity2, this, function1, zBooleanValue, null), 3);
                return Unit.a;
            }
        });
    }

    public final void y() {
        NewAdAndSubUnlockDialog newAdAndSubUnlockDialog = new NewAdAndSubUnlockDialog();
        newAdAndSubUnlockDialog.g = new i17(newAdAndSubUnlockDialog, 13);
        newAdAndSubUnlockDialog.f2210i = new hta(this, 2);
        newAdAndSubUnlockDialog.j = new hta(this, 3);
        newAdAndSubUnlockDialog.k = new cta(this, 4);
        this.f2256i = newAdAndSubUnlockDialog;
        Context context = getContext();
        context.getClass();
        w supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        supportFragmentManager.getClass();
        newAdAndSubUnlockDialog.x(supportFragmentManager);
    }

    public final void z(EpisodeEntity episodeEntity, boolean z) {
        h hVar;
        NewRechargeDialog newRechargeDialog = this.f;
        if ((newRechargeDialog == null || !newRechargeDialog.d) && (hVar = this.d) != null) {
            NewRechargeDialog newRechargeDialog2 = new NewRechargeDialog();
            newRechargeDialog2.g = new q47(newRechargeDialog2, 15);
            Bundle bundle = new Bundle();
            bundle.putBoolean("need_show_background", z);
            newRechargeDialog2.setArguments(bundle);
            this.f = newRechargeDialog2;
            newRechargeDialog2.k = new kta(hVar, this, episodeEntity);
            newRechargeDialog2.l = new cta(this, 6);
            com.newleaf.app.android.victor.manager.a.d(hVar.l1);
            NewRechargeDialog newRechargeDialog3 = this.f;
            if (newRechargeDialog3 != null) {
                Context context = getContext();
                context.getClass();
                w supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
                supportFragmentManager.getClass();
                newRechargeDialog3.x(supportFragmentManager);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnlockControlHelpView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnlockControlHelpView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ UnlockControlHelpView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
