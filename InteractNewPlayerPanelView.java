package com.newleaf.app.android.victor.interackPlayer.newunlock;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$CmsAdPageName;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.bean.UnlockPanelBean;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.d12;
import defpackage.d15;
import defpackage.e15;
import defpackage.f15;
import defpackage.fo8;
import defpackage.g15;
import defpackage.g61;
import defpackage.gc1;
import defpackage.goa;
import defpackage.gr1;
import defpackage.hc;
import defpackage.ib;
import defpackage.ji1;
import defpackage.ll4;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.n39;
import defpackage.nd4;
import defpackage.pq1;
import defpackage.rl9;
import defpackage.u8b;
import defpackage.uc;
import defpackage.uo4;
import defpackage.w7b;
import defpackage.web;
import defpackage.xa;
import defpackage.xbb;
import defpackage.xc;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.z02;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001?B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u000e2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R0\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010,\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R\u0016\u0010>\u001a\u0004\u0018\u00010;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/newunlock/InteractNewPlayerPanelView;", "Landroid/widget/FrameLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lweb;", "getBottomBalancePanelBinding", "()Lweb;", "Lkotlin/Function2;", "", "", "closeClick", "setCloseClick", "(Lkotlin/jvm/functions/Function2;)V", "Lxw5;", "b", "Lxw5;", "getLoadingDialog", "()Lxw5;", "setLoadingDialog", "(Lxw5;)V", "loadingDialog", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "getCloseAction", "()Lkotlin/jvm/functions/Function1;", "setCloseAction", "(Lkotlin/jvm/functions/Function1;)V", "closeAction", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function0;", "getPaySuccessAction", "()Lkotlin/jvm/functions/Function0;", "setPaySuccessAction", "(Lkotlin/jvm/functions/Function0;)V", "paySuccessAction", "e", "Z", "isSubscribe", "()Z", "setSubscribe", "(Z)V", "Lxc;", "f", "Lkotlin/Lazy;", "getAdLoadHelper", "()Lxc;", "adLoadHelper", "Lhc;", "g", "getAdButtonHelper", "()Lhc;", "adButtonHelper", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;", "getEpisodeEntity", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractEntity;", "episodeEntity", "f15", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractNewPlayerPanelView extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public a a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public xw5 loadingDialog;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function1 closeAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function0 paySuccessAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isSubscribe;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy adLoadHelper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Lazy adButtonHelper;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public web f2087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xbb f2088i;
    public final d15 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractNewPlayerPanelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.adLoadHelper = kotlin.a.b(new ib(context, 6));
        this.adButtonHelper = kotlin.a.b(new d15(this, 0));
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.view_new_player_panel, this, true);
        w7bVarC.getClass();
        this.f2088i = (xbb) w7bVarC;
        this.j = new d15(this, 1);
    }

    public static AdvUnlockEntity a(InteractNewPlayerPanelView interactNewPlayerPanelView) {
        InteractEntity episodeEntity = interactNewPlayerPanelView.getEpisodeEntity();
        if (episodeEntity != null) {
            return episodeEntity.getAdvUnlock();
        }
        return null;
    }

    public static Unit b(InteractNewPlayerPanelView interactNewPlayerPanelView) {
        String str;
        AdReportInfo adReportInfo;
        AdReportInfo adReportInfoConvertToAdReportInfo;
        AdvUnlockEntity advUnlock;
        if (ji1.t()) {
            return Unit.a;
        }
        Context context = interactNewPlayerPanelView.getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            InteractEntity episodeEntity = interactNewPlayerPanelView.getEpisodeEntity();
            List<Integer> adPriority = (episodeEntity == null || (advUnlock = episodeEntity.getAdvUnlock()) == null) ? null : advUnlock.getAdPriority();
            InteractEntity episodeEntity2 = interactNewPlayerPanelView.getEpisodeEntity();
            xc adLoadHelper = interactNewPlayerPanelView.getAdLoadHelper();
            a aVar = interactNewPlayerPanelView.a;
            if (aVar == null || (str = aVar.w) == null) {
                str = "";
            }
            String str2 = str;
            uc ucVar = (uc) appCompatActivity;
            InteractEntity episodeEntity3 = interactNewPlayerPanelView.getEpisodeEntity();
            if (episodeEntity3 == null || (adReportInfoConvertToAdReportInfo = episodeEntity3.convertToAdReportInfo()) == null) {
                adReportInfo = null;
            } else {
                adReportInfoConvertToAdReportInfo.setBookType(2);
                adReportInfoConvertToAdReportInfo.setLocation(20002);
                a aVar2 = interactNewPlayerPanelView.a;
                adReportInfoConvertToAdReportInfo.setPlayTraceId(aVar2 != null ? aVar2.w : null);
                adReportInfo = adReportInfoConvertToAdReportInfo;
            }
            gc1.l(appCompatActivity, adPriority, episodeEntity2, str2, adLoadHelper, ucVar, adReportInfo, null);
        }
        interactNewPlayerPanelView.f("ad_unlock_click");
        return Unit.a;
    }

    public static Unit c(InteractNewPlayerPanelView interactNewPlayerPanelView) {
        if (ji1.t()) {
            return Unit.a;
        }
        InteractEntity episodeEntity = interactNewPlayerPanelView.getEpisodeEntity();
        if (episodeEntity != null) {
            interactNewPlayerPanelView.h(episodeEntity);
        }
        interactNewPlayerPanelView.f("click");
        return Unit.a;
    }

    private final hc getAdButtonHelper() {
        return (hc) this.adButtonHelper.getValue();
    }

    private final xc getAdLoadHelper() {
        return (xc) this.adLoadHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InteractEntity getEpisodeEntity() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.s;
        }
        return null;
    }

    public final void e() {
        AdReportInfo adReportInfoConvertToAdReportInfo;
        if (getAdLoadHelper().a()) {
            xw5 xw5Var = this.loadingDialog;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            Lazy lazy = g.u;
            g gVarO = n39.o();
            InteractEntity episodeEntity = getEpisodeEntity();
            AdReportInfo adReportInfo = null;
            adReportInfo = null;
            if (episodeEntity != null && (adReportInfoConvertToAdReportInfo = episodeEntity.convertToAdReportInfo()) != null) {
                adReportInfoConvertToAdReportInfo.setBookType(2);
                adReportInfoConvertToAdReportInfo.setLocation(20002);
                a aVar = this.a;
                adReportInfoConvertToAdReportInfo.setPlayTraceId(aVar != null ? aVar.w : null);
                adReportInfo = adReportInfoConvertToAdReportInfo;
            }
            gVarO.r(adReportInfo, true);
        }
        getAdLoadHelper().c();
    }

    public final void f(String str) {
        InteractEntity episodeEntity;
        ButtonBean buttonBean;
        String book_id;
        String chapter_id;
        InteractEntity episodeEntity2;
        UnlockModelBean unlockModelBean;
        mr6 mr6Var;
        Integer num;
        String t_book_id;
        UnlockModelBean unlockModelBean2;
        UnlockPanelBean unlockPanel;
        List<ButtonBean> buttons;
        Object next;
        AdvUnlockEntity advUnlock = ((str.equals("show") || str.equals("ad_unlock_click")) && (episodeEntity = getEpisodeEntity()) != null) ? episodeEntity.getAdvUnlock() : null;
        a aVar = this.a;
        if (aVar == null || (unlockModelBean2 = aVar.R) == null || (unlockPanel = unlockModelBean2.getUnlockPanel()) == null || (buttons = unlockPanel.getButtons()) == null) {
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
        InteractEntity episodeEntity3 = getEpisodeEntity();
        String str2 = "";
        if (episodeEntity3 == null || (book_id = episodeEntity3.getBook_id()) == null) {
            book_id = "";
        }
        InteractEntity episodeEntity4 = getEpisodeEntity();
        if (episodeEntity4 == null || (chapter_id = episodeEntity4.getChapter_id()) == null) {
            chapter_id = "";
        }
        InteractEntity episodeEntity5 = getEpisodeEntity();
        int serial_number = episodeEntity5 != null ? episodeEntity5.getSerial_number() : 0;
        InteractEntity episodeEntity6 = getEpisodeEntity();
        if (episodeEntity6 != null && (t_book_id = episodeEntity6.getT_book_id()) != null) {
            str2 = t_book_id;
        }
        Integer numValueOf = Integer.valueOf(advUnlock != null ? advUnlock.getAdv_chapters() : -1);
        Integer numValueOf2 = Integer.valueOf(((str.equals("show") || str.equals("click")) && (episodeEntity2 = getEpisodeEntity()) != null) ? episodeEntity2.getUnlock_cost() : 0);
        int require_watch = advUnlock != null ? advUnlock.getRequire_watch() : -1;
        int adv_used_times = advUnlock != null ? advUnlock.getAdv_used_times() : -1;
        int adv_limit_times = advUnlock != null ? advUnlock.getAdv_limit_times() : -1;
        a aVar2 = this.a;
        String str3 = aVar2 != null ? aVar2.w : null;
        int iIntValue = (aVar2 == null || (mr6Var = aVar2.m) == null || (num = (Integer) mr6Var.getValue()) == null) ? 0 : num.intValue();
        InteractEntity episodeEntity7 = getEpisodeEntity();
        int iD = episodeEntity7 != null ? d12.D(episodeEntity7) : 0;
        Integer numValueOf3 = Integer.valueOf(buttonBean != null ? buttonBean.getJumpType() : -1);
        a aVar3 = this.a;
        cVar.f1(str, book_id, chapter_id, serial_number, str2, numValueOf, numValueOf2, require_watch, adv_used_times, adv_limit_times, str3, iIntValue, iD, numValueOf3, (aVar3 == null || (unlockModelBean = aVar3.R) == null) ? null : Integer.valueOf(unlockModelBean.getPay_mode()), (131072 & 32768) != 0 ? 1 : 0, 1, "player");
    }

    public final void g(a aVar) {
        String strO;
        AdvUnlockEntity advUnlock;
        ConstraintLayout constraintLayout;
        UnlockModelBean unlockModelBean;
        UnlockPanelBean unlockPanel;
        ji1.r();
        this.a = aVar;
        xbb xbbVar = this.f2088i;
        ConstraintLayout constraintLayout2 = xbbVar.y;
        constraintLayout2.getClass();
        int i2 = 0;
        constraintLayout2.setVisibility(0);
        a aVar2 = this.a;
        if (aVar2 == null) {
            return;
        }
        Context context = getContext();
        context.getClass();
        this.loadingDialog = new xw5(context);
        Observable<Object> observable = LiveEventBus.get("refresh_ad_num");
        Context context2 = getContext();
        context2.getClass();
        observable.observe((AppCompatActivity) context2, new xa(this, 21));
        AppCompatTextView appCompatTextView = xbbVar.x;
        CheckBox checkBox = xbbVar.q;
        if (aVar2.R.isServiceData()) {
            strO = aVar2.R.getUnlockPanel().getTitle();
            if (strO == null) {
                strO = "";
            }
        } else {
            strO = ji1.o(R.string.unlock_panel_title);
        }
        appCompatTextView.setText(strO);
        goa.n(new uo4(7), xbbVar.d);
        InteractEntity episodeEntity = getEpisodeEntity();
        checkBox.setChecked(episodeEntity != null && episodeEntity.is_auto() == 1);
        String autoUnlockTitle = aVar2.R.getUnlockPanel().getAutoUnlockTitle();
        if (autoUnlockTitle == null) {
            autoUnlockTitle = pq1.getString(getContext(), R.string.auto_unlock);
            autoUnlockTitle.getClass();
        }
        checkBox.setText(autoUnlockTitle);
        InteractEntity episodeEntity2 = getEpisodeEntity();
        checkBox.setVisibility(episodeEntity2 != null ? episodeEntity2.getAutoUnlockSwitch() : false ? 0 : 8);
        try {
            l lVar = xxa.a;
            if (lVar.n0()) {
                web bottomBalancePanelBinding = getBottomBalancePanelBinding();
                this.f2087h = bottomBalancePanelBinding;
                if (bottomBalancePanelBinding != null) {
                    a aVar3 = this.a;
                    String balanceTitle = (aVar3 == null || (unlockModelBean = aVar3.R) == null || (unlockPanel = unlockModelBean.getUnlockPanel()) == null) ? null : unlockPanel.getBalanceTitle();
                    if (balanceTitle != null && balanceTitle.length() != 0) {
                        bottomBalancePanelBinding.x.setText(balanceTitle);
                    }
                    ConstraintLayout constraintLayout3 = bottomBalancePanelBinding.q;
                    constraintLayout3.getClass();
                    constraintLayout3.setVisibility(0);
                    bottomBalancePanelBinding.w.setText(String.valueOf(lVar.j()));
                    bottomBalancePanelBinding.v.setText(String.valueOf(lVar.g()));
                    bottomBalancePanelBinding.z.setText(ji1.p(R.string.d_coin, Integer.valueOf(lVar.k())));
                    bottomBalancePanelBinding.y.setText(ji1.p(R.string.d_bonus_v2, Integer.valueOf(lVar.h())));
                    ConstraintLayout constraintLayout4 = bottomBalancePanelBinding.u;
                    constraintLayout4.getClass();
                    goa.q(constraintLayout4, Integer.valueOf(goa.e(16.0f)), 0, 0, 0);
                    View view = bottomBalancePanelBinding.d;
                    view.getClass();
                    u8b.a(view, -1, Integer.valueOf(goa.e(64.0f)));
                }
            } else {
                web webVar = this.f2087h;
                if (webVar != null && (constraintLayout = webVar.q) != null) {
                    constraintLayout.setVisibility(8);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        mr6 mr6Var = aVar2.m;
        InteractEntity episodeEntity3 = getEpisodeEntity();
        mr6Var.setValue(episodeEntity3 != null ? Integer.valueOf(episodeEntity3.is_auto()) : 0);
        RecyclerView recyclerView = xbbVar.u;
        recyclerView.getClass();
        a aVar4 = this.a;
        int i3 = 4;
        if (aVar4 != null) {
            ArrayList arrayList = new ArrayList();
            List<ButtonBean> buttons = aVar4.R.getUnlockPanel().getButtons();
            int i4 = 3;
            int i5 = 2;
            if (buttons != null) {
                for (ButtonBean buttonBean : buttons) {
                    int type = buttonBean.getType();
                    if (type == 1) {
                        InteractEntity episodeEntity4 = getEpisodeEntity();
                        if (episodeEntity4 != null && (advUnlock = episodeEntity4.getAdvUnlock()) != null && advUnlock.getAdv_chapters() > 0) {
                            arrayList.add(buttonBean);
                            if (advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
                                AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                                com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.INTERACT_REWARD_UNLOCK_LIMIT);
                            } else {
                                AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                                com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.INTERACT_REWARD_UNLOCK);
                            }
                        }
                    } else if (type == 2) {
                        buttonBean.setIconRes(xxa.a.n0() ? R.drawable.icon_coins_16 : 0);
                        arrayList.add(buttonBean);
                    } else if (type == 3) {
                        arrayList.add(new f15(buttonBean));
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
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.addItemDecoration(new rl9(0, 0, goa.e(12.0f), true));
            }
            recyclerView.setItemAnimator(null);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
            Context context3 = recyclerView.getContext();
            AppCompatActivity appCompatActivity = context3 instanceof AppCompatActivity ? (AppCompatActivity) context3 : null;
            if (appCompatActivity != null) {
                hc adButtonHelper = getAdButtonHelper();
                d15 d15Var = new d15(this, i5);
                InteractEntity episodeEntity5 = getEpisodeEntity();
                observableListMultiTypeAdapter.register(ButtonBean.class, (ItemViewDelegate) ll4.M(appCompatActivity, adButtonHelper, d15Var, true, episodeEntity5 != null ? episodeEntity5.getUnlock_cost() : 0, this.j, new d15(this, i4), null, new gr1(27, this, recyclerView), null, null, null, 7456));
            }
            observableListMultiTypeAdapter.register(f15.class, (ItemViewDelegate) new g15(this, recyclerView, aVar4, recyclerView.getContext()));
            recyclerView.setAdapter(observableListMultiTypeAdapter);
        }
        checkBox.setOnCheckedChangeListener(new g61(aVar2, i3));
        InteractEntity interactEntity = aVar2.s;
        if (interactEntity != null) {
            c.q1(lt8.a, "chap_play_scene", "player", "play_this_episode", interactEntity.getBook_id(), interactEntity.getChapter_id(), interactEntity.getSerial_number(), 0, 192);
        }
        xbbVar.s.setOnClickListener(new e15(this, i2));
        f("show");
    }

    @Nullable
    public final web getBottomBalancePanelBinding() {
        web webVar = this.f2087h;
        if (webVar != null) {
            return webVar;
        }
        ViewStub viewStub = (ViewStub) this.f2088i.z.a;
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        if (viewInflate != null) {
            this.f2087h = (web) z02.a(viewInflate);
        }
        return this.f2087h;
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

    public final void h(InteractEntity interactEntity) {
        InteractEntity episodeEntity;
        a aVar = this.a;
        if (aVar == null) {
            return;
        }
        if (aVar.R.getPay_mode() == 4 || aVar.R.getPay_mode() == 5) {
            xw5 xw5Var = this.loadingDialog;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            setVisibility(8);
            LiveEventBus.get("unlock_mode_change").post("");
            return;
        }
        a aVar2 = this.a;
        if (aVar2 != null && !aVar2.R.isServiceData()) {
            xw5 xw5Var2 = this.loadingDialog;
            if (xw5Var2 != null) {
                xw5Var2.show();
            }
            aVar2.v(interactEntity.getBook_id(), false, true, new nd4(this, 12), new gr1(26, this, interactEntity));
            return;
        }
        l lVar = xxa.a;
        if (lVar.y() >= interactEntity.getUnlock_cost()) {
            a aVar3 = this.a;
            if (aVar3 != null && (episodeEntity = getEpisodeEntity()) != null) {
                if (this.isSubscribe) {
                    InteractPlayletEntity interactPlayletEntity = aVar3.r;
                    if (interactPlayletEntity != null) {
                        interactPlayletEntity.setVip_status(1);
                    }
                    String book_id = episodeEntity.getBook_id();
                    String chapter_id = episodeEntity.getChapter_id();
                    LiveEventBus.get("recharge_success").post(new fo8(book_id == null ? "" : book_id, chapter_id == null ? "" : chapter_id, "player_dialog", episodeEntity.getSerial_number(), true, "interact"));
                    this.isSubscribe = false;
                } else {
                    aVar3.u = episodeEntity.getChapter_id();
                    if (lVar.y() >= episodeEntity.getUnlock_cost()) {
                        String chapter_id2 = episodeEntity.getChapter_id();
                        Integer num = (Integer) aVar3.m.getValue();
                        a.G(aVar3, null, chapter_id2, 1, num != null ? num.intValue() : 0, 113);
                    }
                }
            }
        } else {
            ConstraintLayout constraintLayout = this.f2088i.y;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            LiveEventBus.get("show_fast_pay_panel").post("");
        }
        c cVar = lt8.a;
        InteractPlayletEntity interactPlayletEntity2 = aVar.r;
        String book_id2 = interactPlayletEntity2 != null ? interactPlayletEntity2.getBook_id() : null;
        InteractEntity interactEntity2 = aVar.s;
        String chapter_id3 = interactEntity2 != null ? interactEntity2.getChapter_id() : null;
        InteractEntity interactEntity3 = aVar.s;
        c.S(cVar, "chap_play_scene", "unlock", book_id2, chapter_id3, Integer.valueOf(aVar.u(interactEntity3 != null ? interactEntity3.getChapter_id() : null)), 0, 96);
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

    public final void setSubscribe(boolean z) {
        this.isSubscribe = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InteractNewPlayerPanelView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ InteractNewPlayerPanelView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
