package com.newleaf.app.android.victor.interackPlayer.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.c0;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.base.mvvm.CommonActivity;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.interackPlayer.bean.BgmEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.BgmInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractChapterProgress;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.PreCondition;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$refreshData$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractUnlockControlHelpView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.player.view.PagerLayoutManager;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import defpackage.ae;
import defpackage.ai;
import defpackage.b35;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.dd1;
import defpackage.du4;
import defpackage.dv9;
import defpackage.dz7;
import defpackage.e25;
import defpackage.ebb;
import defpackage.ee6;
import defpackage.ej;
import defpackage.ez9;
import defpackage.fe;
import defpackage.fea;
import defpackage.fn4;
import defpackage.fo8;
import defpackage.fr5;
import defpackage.fr7;
import defpackage.fy7;
import defpackage.g58;
import defpackage.gd7;
import defpackage.gf8;
import defpackage.goa;
import defpackage.h9c;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.js1;
import defpackage.jv7;
import defpackage.ki1;
import defpackage.kp4;
import defpackage.kv7;
import defpackage.l57;
import defpackage.lp0;
import defpackage.lt8;
import defpackage.ltb;
import defpackage.mr6;
import defpackage.mtb;
import defpackage.mv7;
import defpackage.nj0;
import defpackage.ntb;
import defpackage.oq8;
import defpackage.ov7;
import defpackage.p57;
import defpackage.ps7;
import defpackage.px8;
import defpackage.q21;
import defpackage.qc9;
import defpackage.qp9;
import defpackage.qw4;
import defpackage.r25;
import defpackage.rea;
import defpackage.rq8;
import defpackage.rv;
import defpackage.sx7;
import defpackage.t31;
import defpackage.u57;
import defpackage.u8b;
import defpackage.va3;
import defpackage.wq8;
import defpackage.x05;
import defpackage.x20;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y25;
import defpackage.y4;
import defpackage.yn4;
import defpackage.yt9;
import defpackage.z15;
import defpackage.z69;
import defpackage.zab;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/fragment/PlayerContainerFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lr25;", "Lsx7;", "<init>", "()V", "ai", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerContainerFragment extends BaseVMFragment<r25, sx7> {
    public boolean A;
    public boolean B;
    public yt9 C;
    public long D;
    public final du4 E;
    public b35 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PagerLayoutManager f2083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zab f2084i;
    public int j;
    public boolean k;
    public fea l;
    public boolean m;
    public String n;
    public ej o;
    public final oq8 p;
    public InteractCatalogDialog q;
    public final long r;
    public final long s;
    public final ai t;
    public z15 u;
    public int v;
    public final Lazy w;
    public PlayerMoreDialog x;
    public yt9 y;
    public xw5 z;

    public PlayerContainerFragment() {
        super(true);
        final Function0 function0 = null;
        this.f2084i = new zab(wq8.a(a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.k = true;
        this.n = "";
        this.p = new oq8();
        this.r = 800L;
        this.s = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.t = new ai(this, looperMyLooper, 12);
        this.v = 1;
        this.w = kotlin.a.b(new jv7(this, 3));
        this.E = new du4(this);
    }

    public static void d0(PlayerContainerFragment playerContainerFragment, String str, boolean z, int i2) {
        InteractEntity interactEntity;
        boolean z2 = (i2 & 1) == 0;
        if ((i2 & 2) != 0) {
            str = "pause_off";
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        playerContainerFragment.getClass();
        if (!z2 && playerContainerFragment.m) {
            rv.C("PlayInteract", "resumePlay isPlayletCompletionState=true sessionId=" + playerContainerFragment.J().X);
            return;
        }
        InteractEntity interactEntity2 = playerContainerFragment.J().s;
        if ((interactEntity2 == null || interactEntity2.getIs_lock() != 1) && Intrinsics.b(playerContainerFragment.J().S.getValue(), Boolean.TRUE) && (interactEntity = playerContainerFragment.J().s) != null && interactEntity.isRealServiceData()) {
            if (playerContainerFragment.B) {
                rv.C("PlayInteract", "resumePlay trigger startPlay -> has dialog in top");
                return;
            }
            playerContainerFragment.m = false;
            int i3 = playerContainerFragment.L().q;
            if ((1 > i3 || i3 > 4) && i3 != 6) {
                if (playerContainerFragment.J().z()) {
                    m0(playerContainerFragment, 0L, 3);
                    rv.C("PlayInteract", "resumePlay trigger startPlay sessionId=" + playerContainerFragment.J().X);
                    return;
                }
                return;
            }
            if (z2) {
                playerContainerFragment.L();
                playerContainerFragment.L().h(0L);
                playerContainerFragment.L().g();
                playerContainerFragment.Z("begin", true);
                rv.C("PlayInteract", "resumePlay trigger Replay sessionId=" + playerContainerFragment.J().X);
            } else {
                playerContainerFragment.L().g();
                playerContainerFragment.Z(str, false);
            }
            ((r25) playerContainerFragment.k()).r.l();
            dv9.s(playerContainerFragment.J().X, "resumePlay su sessionId=", "PlayInteract");
            if (z) {
                ((r25) playerContainerFragment.k()).r.d();
            } else {
                ((r25) playerContainerFragment.k()).r.h();
            }
        }
    }

    public static void h0(PlayerContainerFragment playerContainerFragment) {
        if (!playerContainerFragment.Q() && playerContainerFragment.P()) {
            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
            interactPlayerControlView.getClass();
            yn4.a(interactPlayerControlView, true, false, 4);
        }
        InteractEntity interactEntity = playerContainerFragment.J().s;
        if (interactEntity == null || interactEntity.getIs_lock() != 1 || playerContainerFragment.Q()) {
            return;
        }
        playerContainerFragment.i0(false);
    }

    public static /* synthetic */ void m0(PlayerContainerFragment playerContainerFragment, long j, int i2) {
        if ((i2 & 1) != 0) {
            j = 0;
        }
        playerContainerFragment.l0(j, MovePlayer.MOVE_TO);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[PHI: r0
      0x0086: PHI (r0v9 java.lang.String) = (r0v5 java.lang.String), (r0v11 java.lang.String) binds: [B:35:0x0090, B:30:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void v(PlayerContainerFragment playerContainerFragment) {
        List<String> jump;
        String str;
        Object obj;
        PreCondition pre_condition;
        InteractClipEntity interactClipEntity = playerContainerFragment.J().t;
        if (interactClipEntity == null || (jump = interactClipEntity.getJump()) == null) {
            jump = EmptyList.INSTANCE;
        }
        InteractEntity interactEntity = playerContainerFragment.J().s;
        String str2 = "";
        if (jump.size() <= 1 || interactEntity == null) {
            str = (String) CollectionsKt.R(0, jump);
            if (str != null) {
                str2 = str;
            }
        } else {
            Iterator<T> it = jump.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str3 = (String) next;
                str3.getClass();
                for (Object obj2 : interactEntity.getClipEntitys()) {
                    if (Intrinsics.b(((InteractClipEntity) obj2).getClip_id(), str3)) {
                        obj = obj2;
                        break;
                    }
                }
                InteractClipEntity interactClipEntity2 = (InteractClipEntity) obj;
                if ((interactClipEntity2 == null || (pre_condition = interactClipEntity2.getPre_condition()) == null) ? true : playerContainerFragment.J().m(pre_condition)) {
                    obj = next;
                    break;
                }
            }
            String str4 = (String) obj;
            if (str4 == null) {
                str = (String) CollectionsKt.R(0, jump);
                if (str != null) {
                    str2 = str;
                }
            } else {
                str2 = str4;
            }
        }
        InteractClipEntity interactClipEntity3 = playerContainerFragment.J().t;
        if (interactClipEntity3 != null) {
            playerContainerFragment.J().K(interactClipEntity3, str2);
        }
        playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    public static final void w(PlayerContainerFragment playerContainerFragment, fo8 fo8Var) {
        String book_id;
        String chapter_id;
        InteractNewRechargeDialog interactNewRechargeDialog;
        boolean z;
        playerContainerFragment.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - playerContainerFragment.D < 1000) {
            return;
        }
        Fragment fragmentD = playerContainerFragment.getParentFragmentManager().D(AppConfig.OPTIONS_PANEL_TAG);
        InteractPlayerOptionsFragment interactPlayerOptionsFragment = fragmentD instanceof InteractPlayerOptionsFragment ? (InteractPlayerOptionsFragment) fragmentD : null;
        if (interactPlayerOptionsFragment != null && (interactNewRechargeDialog = interactPlayerOptionsFragment.g) != null && (z = interactNewRechargeDialog.d) && interactNewRechargeDialog != null && z) {
            interactNewRechargeDialog.dismiss();
        }
        InteractEntity interactEntity = playerContainerFragment.J().s;
        if (interactEntity != null) {
            String str = fo8Var != null ? fo8Var.a : null;
            if (str != null && str.length() != 0) {
                if (!Intrinsics.b(fo8Var != null ? fo8Var.a : null, interactEntity.getBook_id())) {
                    return;
                }
            }
            playerContainerFragment.D = jElapsedRealtime;
            if (fo8Var != null) {
                book_id = fo8Var.a;
                if (book_id.length() <= 0) {
                    book_id = null;
                }
                if (book_id == null) {
                    book_id = interactEntity.getBook_id();
                }
            } else {
                book_id = interactEntity.getBook_id();
            }
            if (fo8Var != null) {
                String str2 = fo8Var.b;
                chapter_id = str2.length() > 0 ? str2 : null;
                if (chapter_id == null) {
                    chapter_id = interactEntity.getChapter_id();
                }
            } else {
                chapter_id = interactEntity.getChapter_id();
            }
            String str3 = chapter_id;
            if (fo8Var != null && !fo8Var.e) {
                a.M(playerContainerFragment.J(), book_id, str3);
                return;
            }
            InteractPlayletEntity interactPlayletEntity = playerContainerFragment.J().r;
            if (interactPlayletEntity != null) {
                interactPlayletEntity.setVip_status(1);
            }
            a.M(playerContainerFragment.J(), book_id, str3);
            a aVarJ = playerContainerFragment.J();
            Integer num = (Integer) playerContainerFragment.J().m.getValue();
            a.G(aVarJ, null, str3, 1, num != null ? num.intValue() : 0, 113);
        }
    }

    public final void A(int i2) {
        InteractClipEntity interactClipEntityQ;
        Context contextRequireContext;
        String book_id;
        Object next;
        if (J().z()) {
            this.j = i2;
            a aVarJ = J();
            InteractEntity interactEntity = (InteractEntity) gf8.z(i2, J().t());
            if (interactEntity == null) {
                return;
            }
            aVarJ.s = interactEntity;
            I();
            ((sx7) l()).f4154i = i2;
            J().g.setValue(0L);
            InteractEntity interactEntity2 = J().s;
            if (interactEntity2 != null) {
                J();
                interactClipEntityQ = a.q(interactEntity2, ((sx7) l()).f4153h);
            } else {
                interactClipEntityQ = null;
            }
            InteractEntity interactEntity3 = J().s;
            if (interactClipEntityQ != null && interactEntity3 != null) {
                sx7 sx7Var = (sx7) l();
                String clip_id = interactClipEntityQ.getClip_id();
                clip_id.getClass();
                sx7Var.f4153h = clip_id;
                J().O(interactClipEntityQ);
                ((r25) k()).r.c(interactEntity3, interactClipEntityQ, true);
            }
            int i3 = this.j;
            InteractEntity interactEntity4 = J().s;
            rv.S("PlayInteract", "curposition = " + i3 + "  isServiceData = " + (interactEntity4 != null ? Boolean.valueOf(interactEntity4.isRealServiceData()) : null));
            InteractEntity interactEntity5 = J().s;
            if (interactEntity5 == null) {
                return;
            }
            if (!interactEntity5.getWatch_coupon_hasShowed()) {
                interactEntity5.setWatch_coupon_hasShowed(true);
                int watch_coupon_status = interactEntity5.getWatch_coupon_status();
                if (watch_coupon_status == 1) {
                    rea.g(R.string.gift_coupons_used);
                } else if (watch_coupon_status == 2) {
                    rea.g(R.string.coupons_over_with_coins);
                }
            }
            try {
                contextRequireContext = requireContext();
            } catch (Exception unused) {
                contextRequireContext = null;
            }
            if (contextRequireContext != null) {
                J().n(contextRequireContext);
            }
            Y(interactEntity5, interactClipEntityQ);
            j0(false);
            if (X()) {
                return;
            }
            if (i2 < J().j.size()) {
                Iterator it = J().j.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((InteractCatalogBean) next).is_Playing());
                InteractCatalogBean interactCatalogBean = (InteractCatalogBean) next;
                if (interactCatalogBean != null) {
                    interactCatalogBean.set_Playing(false);
                }
                InteractCatalogBean interactCatalogBean2 = (InteractCatalogBean) gf8.z(i2, J().j);
                if (interactCatalogBean2 != null) {
                    interactCatalogBean2.set_Playing(true);
                }
            }
            PlayerMoreDialog playerMoreDialog = this.x;
            if (playerMoreDialog != null) {
                playerMoreDialog.dismissAllowingStateLoss();
            }
            InteractEntity interactEntity6 = J().s;
            String str = "";
            if (interactEntity6 == null || !interactEntity6.isRealServiceData() || interactClipEntityQ == null) {
                if (J().Q) {
                    rv.C("PlayInteract", "changeEpisode DirectPlay position = " + i2);
                    C("", MovePlayer.MOVE_TO);
                    k0(J().s);
                } else {
                    if (Q()) {
                        ((r25) k()).v.d();
                    }
                    rv.C("PlayInteract", "changeEpisode loadData position = " + i2);
                    J().H(i2, false);
                }
            } else {
                if (J().I()) {
                    c0();
                    return;
                }
                InteractEntity interactEntity7 = J().s;
                if (interactEntity7 == null || interactEntity7.getIs_lock() != 1) {
                    if (Q()) {
                        ((r25) k()).v.d();
                    }
                    ((r25) k()).r.l();
                    y(interactClipEntityQ);
                    W(interactClipEntityQ);
                    V();
                    if (((sx7) l()).g) {
                        m0(this, J().q, 2);
                    } else if (((sx7) l()).k) {
                        m0(this, ((sx7) l()).j, 2);
                        ((sx7) l()).k = false;
                    } else {
                        m0(this, 0L, 3);
                    }
                    f0();
                    k0(J().s);
                    rv.S("PlayInteract", "changeEpisode play position = " + i2);
                    z(false, false);
                    if (J().C) {
                        x();
                        a aVarJ2 = J();
                        long jM = M();
                        InteractClipEntity interactClipEntity = J().t;
                        aVarJ2.x(jM, Boolean.valueOf(interactClipEntity != null && interactClipEntity.getIsLastClip() == 1), new jv7(this, 9));
                    }
                } else {
                    i0(false);
                    this.t.removeMessages(1021);
                    I();
                    ((r25) k()).r.k();
                    if (J().R.getUnlock_flow() != 3 || J().R.getPay_mode() == 4 || J().R.getPay_mode() == 5) {
                        ((r25) k()).r.m();
                    } else {
                        ((r25) k()).r.h();
                    }
                    n0(false, false);
                    rv.C("PlayInteract", "changeEpisode stop curPosition = " + i2);
                }
            }
            UnlockModelBean unlockModelBean = J().R;
            if (unlockModelBean == null || !unlockModelBean.isServiceData()) {
                a aVarJ3 = J();
                InteractPlayletEntity interactPlayletEntity = J().r;
                if (interactPlayletEntity != null && (book_id = interactPlayletEntity.getBook_id()) != null) {
                    str = book_id;
                }
                a.w(aVarJ3, str, false, null, 30);
            }
        }
    }

    public final void B(int i2, boolean z) {
        InteractChapterProgress progress;
        String clip_id;
        InteractEntity interactEntity = (InteractEntity) gf8.z(i2, J().t());
        if (interactEntity == null) {
            return;
        }
        if (interactEntity.getProgress() == null || (progress = interactEntity.getProgress()) == null || (clip_id = progress.getClip_id()) == null || clip_id.length() <= 0 || i2 >= ((sx7) l()).f4154i) {
            if (!((sx7) l()).k && !z) {
                ((sx7) l()).f4153h = "";
            }
            A(i2);
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        ((r25) k()).t.scrollToPosition(i2);
        K().d = false;
        c0 c0VarFindViewHolderForAdapterPosition = ((r25) k()).t.findViewHolderForAdapterPosition(i2);
        if (c0VarFindViewHolderForAdapterPosition != null) {
            ((y25) c0VarFindViewHolderForAdapterPosition).e(interactEntity.getVideo_pic());
        }
        n0(false, false);
        this.j = i2;
        this.m = false;
        J().s = interactEntity;
        mr6 mr6Var = ((sx7) l()).l;
        Integer num = (Integer) mr6Var.getValue();
        mr6Var.setValue(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        t31 t31Var = new t31(context, interactEntity);
        t31Var.k = new lp0(this, i2, 6);
        t31Var.l = new jv7(this, 8);
        t31Var.setOnDismissListener(new y4(this, 11));
        t31Var.show();
    }

    public final void C(String str, MovePlayer movePlayer) {
        InteractEntity interactEntity;
        InteractEntity interactEntity2 = J().s;
        if (interactEntity2 == null) {
            return;
        }
        J();
        InteractClipEntity interactClipEntityQ = a.q(interactEntity2, str);
        if (interactClipEntityQ == null) {
            return;
        }
        rv.S("PlayInteract", "changePlayClip play clipId = ".concat(str));
        InteractClipEntity interactClipEntity = J().t;
        boolean isComplete = interactClipEntity != null ? interactClipEntity.getIsComplete() : false;
        long j = J().X;
        InteractPlayletEntity interactPlayletEntity = J().r;
        String book_id = interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null;
        InteractEntity interactEntity3 = J().s;
        rv.S("PlayInteract", "stopClipPlay b sessionId=" + j + ",bId=" + book_id + ",oId=" + (interactEntity3 != null ? interactEntity3.getChapter_id() : null));
        LiveEventBus.get("interact_play_pause").post("");
        L().e();
        rv.S("PlayInteract", "stopClipPlay pausePlay");
        if (J().s != null) {
            a0(J().s, J().t, isComplete ? CampaignEx.JSON_NATIVE_VIDEO_COMPLETE : "other");
            if (J().X > 0 && (interactEntity = J().s) != null) {
                String t_book_id = interactEntity.getT_book_id();
                String chapter_id = interactEntity.getChapter_id();
                int serial_number = interactEntity.getSerial_number();
                long j2 = J().X;
                InteractClipEntity interactClipEntity2 = J().t;
                Long lValueOf = interactClipEntity2 != null ? Long.valueOf(interactClipEntity2.getDuration()) : null;
                Long lValueOf2 = Long.valueOf(((ej) L()).k().getPlayedDuration());
                Long lValueOf3 = Long.valueOf(M());
                ps7 ps7Var = J().V;
                InteractClipEntity interactClipEntity3 = J().t;
                String clip_id = interactClipEntity3 != null ? interactClipEntity3.getClip_id() : null;
                InteractClipEntity interactClipEntity4 = J().t;
                p57.q(t_book_id, chapter_id, serial_number, j2, 4, 0, lValueOf, lValueOf2, lValueOf3, ps7Var, this.p, null, null, null, null, 0, clip_id, interactClipEntity4 != null ? Long.valueOf(interactClipEntity4.getDuration()) : null, 63520);
            }
            J().X = 0L;
            J().P = false;
        }
        J().g.setValue(0L);
        sx7 sx7Var = (sx7) l();
        String clip_id2 = interactClipEntityQ.getClip_id();
        clip_id2.getClass();
        sx7Var.f4153h = clip_id2;
        J().O(interactClipEntityQ);
        ((r25) k()).r.c(interactEntity2, interactClipEntityQ, true);
        X();
        if (Q()) {
            ((r25) k()).v.d();
        }
        ((r25) k()).r.l();
        y(interactClipEntityQ);
        W(interactClipEntityQ);
        V();
        if (J().C) {
            x();
            a aVarJ = J();
            long jM = M();
            InteractClipEntity interactClipEntity5 = J().t;
            aVarJ.x(jM, Boolean.valueOf(interactClipEntity5 != null && interactClipEntity5.getIsLastClip() == 1), new jv7(this, 4));
        }
        l0(0L, movePlayer);
        f0();
        z(false, false);
    }

    public final void D(boolean z) {
        Window window;
        Window window2;
        rv mtbVar;
        if (this.v != 0) {
            try {
                if (getContext() != null) {
                    if (!z) {
                        FragmentActivity activity = getActivity();
                        if (activity == null || (window = activity.getWindow()) == null) {
                            return;
                        }
                        u8b.l(window);
                        return;
                    }
                    FragmentActivity activity2 = getActivity();
                    if (activity2 == null || (window2 = activity2.getWindow()) == null) {
                        return;
                    }
                    Lazy lazy = u8b.a;
                    qp9 qp9Var = new qp9(window2.getDecorView());
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30) {
                        mtbVar = new ntb(window2, qp9Var);
                    } else {
                        mtbVar = i2 >= 26 ? new mtb(window2, qp9Var) : new ltb(window2, qp9Var);
                    }
                    mtbVar.n0(1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void E(InteractEntity interactEntity) {
        InteractPlayletEntity interactPlayletEntity;
        if (interactEntity == null || ((ej) L()).q != 3 || (interactPlayletEntity = J().r) == null || interactPlayletEntity.getIsInstanceEntity() || interactPlayletEntity.is_collect() != 0) {
            return;
        }
        String str = J().w;
        InteractPlayletEntity interactPlayletEntity2 = J().r;
        String book_title = interactPlayletEntity2 != null ? interactPlayletEntity2.getBook_title() : null;
        InteractPlayletEntity interactPlayletEntity3 = J().r;
        net.a.d(interactEntity, this, str, book_title, interactPlayletEntity3 != null ? interactPlayletEntity3.getBook_pic() : null, J().W, new kv7(this, 5));
    }

    public final void F() {
        if (J().r == null || J().s == null) {
            return;
        }
        InteractEntity interactEntity = J().s;
        if (interactEntity == null || interactEntity.getIs_lock() != 1) {
            Lazy lazy = c.a;
            c.c(null, null, null, new PlayerContainerFragment$deleteCachedBook$1(this, null));
        }
    }

    public final void H() {
        String video_id;
        List<InteractOptionInfo> options;
        yt9 yt9Var = this.C;
        ArrayList arrayList = null;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.C = null;
        if (this.o != null) {
            n0(false, true);
            InteractEntity interactEntity = J().s;
            InteractClipEntity interactClipEntity = J().t;
            if (this.k && interactEntity != null) {
                long j = 1;
                if (interactClipEntity != null) {
                    long duration = interactClipEntity.getDuration();
                    if (duration >= 1) {
                        j = duration;
                    }
                }
                long j2 = j;
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String str = this.n;
                String book_id = interactEntity.getBook_id();
                String chapter_id = interactEntity.getChapter_id();
                int serial_number = interactEntity.getSerial_number();
                int i2 = interactEntity.getIs_lock() == 0 ? 1 : 0;
                long totalDuration = interactEntity.getTotalDuration();
                if (interactClipEntity == null || (video_id = interactClipEntity.getVideo_id()) == null) {
                    video_id = "";
                }
                String str2 = video_id;
                int iM = (int) (((M() / 1000) * 100) / j2);
                int i3 = J().v;
                int video_type = interactEntity.getVideo_type();
                String t_book_id = interactEntity.getT_book_id();
                String str3 = J().w;
                String clip_id = interactClipEntity != null ? interactClipEntity.getClip_id() : null;
                Integer numValueOf = interactClipEntity != null ? Integer.valueOf(interactClipEntity.getClip_num()) : null;
                String strValueOf = String.valueOf(interactClipEntity != null ? interactClipEntity.getJump() : null);
                if (interactClipEntity != null && (options = interactClipEntity.getOptions()) != null) {
                    List<InteractOptionInfo> list = options;
                    arrayList = new ArrayList(dd1.o(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InteractOptionInfo) it.next()).getTarget());
                    }
                }
                com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_exit", "chap_play_scene", "player", str, book_id, chapter_id, serial_number, 0L, i2, totalDuration, str2, "other", iM, i3, video_type, t_book_id, 0, 0, null, null, str3, null, null, null, true, clip_id, j2, numValueOf, strValueOf, String.valueOf(arrayList), null, null, null, 0, null, null, null, null, String.valueOf(J().X), J().W, null, null, 0, Long.valueOf(M() / 1000), 0, J().c0, J().d0, J().e0, 0, null, -2116091904, 405119);
                this.k = false;
            }
            L().b();
            this.t.removeMessages(0);
        }
    }

    public final void I() {
        InteractCatalogDialog interactCatalogDialog = this.q;
        if (interactCatalogDialog != null && interactCatalogDialog.d) {
            try {
                FragmentActivity activity = getActivity();
                if (activity == null) {
                    activity = null;
                }
                if (activity != null && isAdded()) {
                    Lifecycle$State lifecycle$StateB = getLifecycle().b();
                    Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                    if (lifecycle$StateB.isAtLeast(lifecycle$State) && activity.getLifecycle().b().isAtLeast(lifecycle$State) && interactCatalogDialog.isAdded() && interactCatalogDialog.getLifecycle().b() != Lifecycle$State.DESTROYED && !interactCatalogDialog.getParentFragmentManager().N()) {
                        interactCatalogDialog.dismissAllowingStateLoss();
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final a J() {
        return (a) this.f2084i.getValue();
    }

    public final PagerLayoutManager K() {
        PagerLayoutManager pagerLayoutManager = this.f2083h;
        if (pagerLayoutManager != null) {
            return pagerLayoutManager;
        }
        Intrinsics.h("playerLayoutManager");
        throw null;
    }

    public final fy7 L() {
        ej ejVar = this.o;
        if (ejVar != null) {
            return ejVar;
        }
        Intrinsics.h("playerManager");
        throw null;
    }

    public final long M() {
        Long l = (Long) J().g.getValue();
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void O(RecommendBook recommendBook, String str, int i2, RecommendData recommendData) {
        if (recommendBook.getBook_type() == 2) {
            a aVarJ = J();
            str.getClass();
            aVarJ.w = str;
            LiveEventBus.get("interact_book_select").post(recommendBook);
            J().v = i2;
            return;
        }
        Context context = getContext();
        if (context != null) {
            com.newleaf.app.android.victor.common.a.f(context, recommendBook.getBook_id(), recommendBook.getBook_type(), null, 0L, "player", false, i2, str, recommendBook.getStart_play(), null, recommendData, recommendBook.getReport(), false, 0, 0, null, null, null, null, null, false, false, 536844608);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final boolean P() {
        return L().q == 3;
    }

    public final boolean Q() {
        InteractNewPlayerPanelView interactNewPlayerPanelView;
        Object objFindViewHolderForAdapterPosition = ((r25) k()).t.findViewHolderForAdapterPosition(this.j);
        if (((r25) k()).v.getVisibility() != 0) {
            fn4 fn4Var = objFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) objFindViewHolderForAdapterPosition : null;
            if (fn4Var == null || (interactNewPlayerPanelView = ((y25) fn4Var).d) == null || !goa.k(interactNewPlayerPanelView)) {
                return false;
            }
        }
        return true;
    }

    public final void R() {
        InteractClipEntity interactClipEntity = J().t;
        if ((interactClipEntity == null || interactClipEntity.getIsLastClip() != 1) && !J().A()) {
            return;
        }
        rv.S("PlayInteract", "loadNextEpisodeInfoIfNeed mCurrentPosition = " + this.j);
        J().H(this.j + 1, false);
    }

    public final void S(String str, StartPlay startPlay) {
        str.getClass();
        LiveEventBus.get("interact_reload_book_data").post(str);
        n0(false, true);
        L().a();
        b0();
        a aVarJ = J();
        aVarJ.K = false;
        aVarJ.J = false;
        mr6 mr6Var = aVarJ.f2099h;
        EmptyList emptyList = EmptyList.INSTANCE;
        mr6Var.setValue(emptyList);
        aVarJ.D = false;
        aVarJ.E = "";
        aVarJ.F = "";
        aVarJ.G = null;
        aVarJ.H = emptyList;
        aVarJ.r = null;
        aVarJ.g.setValue(0L);
        aVarJ.j.clear();
        aVarJ.n = true;
        aVarJ.p.clear();
        if (startPlay != null) {
            aVarJ.p(str, startPlay.getChapter_id(), startPlay, "");
        } else {
            aVarJ.E(str, true, false);
        }
        J().x = "";
    }

    public final void T(String str, boolean z) {
        InteractPlayletEntity interactPlayletEntity;
        Context context = getContext();
        if (context == null || (interactPlayletEntity = J().r) == null) {
            return;
        }
        InteractPlayletEntity interactPlayletEntity2 = new InteractPlayletEntity(interactPlayletEntity.getBook_id(), 0, null, 6, null);
        interactPlayletEntity2.setBook_title(interactPlayletEntity.getBook_title());
        interactPlayletEntity2.setBook_pic(interactPlayletEntity.getBook_pic());
        InteractEntity interactEntity = J().s;
        if (interactEntity != null) {
            InteractEntity interactEntity2 = new InteractEntity(0, 0, 0, 0, 0, false, false, 0, false, null, 0, 0, 0, false, 0, 0, 0, 0, 0, null, 0, null, null, null, 0, 0L, 67108863, null);
            interactEntity2.setBook_id(interactEntity.getBook_id());
            String chapter_id = interactEntity.getChapter_id();
            if (chapter_id == null) {
                chapter_id = "";
            }
            interactEntity2.setChapter_id(chapter_id);
            interactEntity2.setSerial_number(interactEntity.getSerial_number());
            interactEntity2.setVideo_type(interactEntity.getVideo_type());
            interactEntity2.set_lock(interactEntity.getIs_lock());
            interactPlayletEntity2.setCurEpisodeEntity(interactEntity2);
        }
        if (z) {
            FragmentActivity activity = getActivity();
            InteractPlayerActivity interactPlayerActivity = activity instanceof InteractPlayerActivity ? (InteractPlayerActivity) activity : null;
            if (interactPlayerActivity != null) {
                interactPlayerActivity.T = ((a) interactPlayerActivity.D()).P;
            }
        }
        int i2 = PlayingDetailActivity.G;
        u57.j(context, "player", str, J().W, interactPlayletEntity2, null, 96);
    }

    public final void U(String str) {
        if (J().s == null) {
            dv9.s(J().X, "pausePlay trigger curEpisodeEntity=null sessionId=", "PlayInteract");
            return;
        }
        LiveEventBus.get("interact_play_pause").post("");
        if (L().v) {
            dv9.s(J().X, "pausePlay trigger mIsPause=true sessionId=", "PlayInteract");
            return;
        }
        L().e();
        ((r25) k()).r.k();
        rv.S("PlayInteract", "pausePlay su sessionId=" + J().X);
        if (P()) {
            a0(J().s, J().t, str);
        } else {
            dv9.s(J().X, "pausePlay trigger isPlaying=false sessionId=", "PlayInteract");
        }
    }

    public final void V() {
        InteractClipEntity interactClipEntity = J().t;
        if ((interactClipEntity == null || interactClipEntity.getIsLastClip() != 1) && !J().A()) {
            return;
        }
        rv.S("PlayInteract", "preloadNextEpisodeIfNeed mCurrentPosition = " + this.j);
        InteractEntity interactEntity = J().s;
        List<InteractClipEntity> preLoad = interactEntity != null ? interactEntity.getPreLoad() : null;
        if (preLoad != null) {
            Iterator<T> it = preLoad.iterator();
            while (it.hasNext()) {
                y((InteractClipEntity) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final void W(InteractClipEntity interactClipEntity) {
        ?? arrayList;
        InteractEntity interactEntity = J().s;
        if (interactEntity != null) {
            ListBuilder listBuilderA = kotlin.collections.a.a();
            List<String> jump = interactClipEntity.getJump();
            if (jump != null) {
                if (jump.isEmpty()) {
                    jump = null;
                }
                if (jump != null) {
                    listBuilderA.addAll(jump);
                }
            }
            List<InteractOptionInfo> options = interactClipEntity.getOptions();
            if (options != null) {
                List<InteractOptionInfo> list = options.isEmpty() ? null : options;
                if (list != null) {
                    List<InteractOptionInfo> list2 = list;
                    ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((InteractOptionInfo) it.next()).getTarget());
                    }
                    listBuilderA.addAll(arrayList2);
                }
            }
            List listBuild = listBuilderA.build();
            if (listBuild == null || !(!listBuild.isEmpty())) {
                arrayList = EmptyList.INSTANCE;
            } else {
                List<InteractClipEntity> clipEntitys = interactEntity.getClipEntitys();
                arrayList = new ArrayList();
                for (Object obj : clipEntitys) {
                    if (listBuild.contains(((InteractClipEntity) obj).getClip_id())) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it2 = ((Iterable) arrayList).iterator();
            while (it2.hasNext()) {
                y((InteractClipEntity) it2.next());
            }
        }
    }

    public final boolean X() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        if (ji1.w(context)) {
            this.t.sendEmptyMessageDelayed(1021, this.r);
            return false;
        }
        c0 c0VarFindViewHolderForAdapterPosition = ((r25) k()).t.findViewHolderForAdapterPosition(this.j);
        if (c0VarFindViewHolderForAdapterPosition == null) {
            return false;
        }
        dz7 dz7Var = ((y25) c0VarFindViewHolderForAdapterPosition).c;
        dz7Var.C.i();
        dz7Var.w.setVisibility(8);
        return true;
    }

    public final void Y(InteractEntity interactEntity, InteractClipEntity interactClipEntity) {
        String video_id;
        long j;
        List<InteractOptionInfo> options;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str = this.n;
        String book_id = interactEntity.getBook_id();
        String chapter_id = interactEntity.getChapter_id();
        int serial_number = interactEntity.getSerial_number();
        int i2 = interactEntity.getIs_lock() == 0 ? 1 : 0;
        long totalDuration = interactEntity.getTotalDuration();
        if (interactClipEntity == null || (video_id = interactClipEntity.getVideo_id()) == null) {
            video_id = "";
        }
        String str2 = video_id;
        int i3 = J().v;
        int video_type = interactEntity.getVideo_type();
        InteractPlayletEntity interactPlayletEntity = J().r;
        ArrayList arrayList = null;
        String t_book_id = interactPlayletEntity != null ? interactPlayletEntity.getT_book_id() : null;
        String str3 = J().w;
        String clip_id = interactClipEntity != null ? interactClipEntity.getClip_id() : null;
        long duration = interactClipEntity != null ? interactClipEntity.getDuration() : 0L;
        Integer numValueOf = interactClipEntity != null ? Integer.valueOf(interactClipEntity.getClip_num()) : null;
        String strValueOf = String.valueOf(interactClipEntity != null ? interactClipEntity.getJump() : null);
        if (interactClipEntity == null || (options = interactClipEntity.getOptions()) == null) {
            j = 0;
        } else {
            List<InteractOptionInfo> list = options;
            j = 0;
            arrayList = new ArrayList(dd1.o(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InteractOptionInfo) it.next()).getTarget());
            }
        }
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_enter", "chap_play_scene", "player", str, book_id, chapter_id, serial_number, 0L, i2, totalDuration, str2, "", 0, i3, video_type, t_book_id, 0, 0, null, null, str3, null, null, null, true, clip_id, duration, numValueOf, strValueOf, String.valueOf(arrayList), null, null, null, 0, null, null, null, null, MBridgeConstans.ENDCARD_URL_TYPE_PL, J().W, null, null, 0, Long.valueOf(j), 0, J().c0, J().d0, J().e0, 0, null, -2116091904, 405119);
    }

    public final void Z(String str, boolean z) {
        ArrayList arrayList;
        LiveEventBus.get("interact_play_start").post("");
        if ((str.equals("begin") && z) || str.equals("pause_off")) {
            J().V.m();
        }
        InteractClipEntity interactClipEntity = J().t;
        if (interactClipEntity != null) {
            long duration = interactClipEntity.getDuration();
            long j = duration < 1 ? 1L : duration;
            InteractEntity interactEntity = J().s;
            if (interactEntity != null) {
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String str2 = this.n;
                String book_id = interactEntity.getBook_id();
                String chapter_id = interactEntity.getChapter_id();
                int serial_number = interactEntity.getSerial_number();
                int i2 = interactEntity.getIs_lock() == 0 ? 1 : 0;
                long totalDuration = interactEntity.getTotalDuration();
                String video_id = interactClipEntity.getVideo_id();
                if (video_id == null) {
                    video_id = "";
                }
                int i3 = J().v;
                int video_type = interactEntity.getVideo_type();
                String t_book_id = interactEntity.getT_book_id();
                String str3 = J().n ? J().x : "";
                String str4 = J().w;
                String clip_id = interactClipEntity.getClip_id();
                Integer numValueOf = Integer.valueOf(interactClipEntity.getClip_num());
                String strValueOf = String.valueOf(interactClipEntity.getJump());
                List<InteractOptionInfo> options = interactClipEntity.getOptions();
                if (options != null) {
                    List<InteractOptionInfo> list = options;
                    arrayList = new ArrayList(dd1.o(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((InteractOptionInfo) it.next()).getTarget());
                    }
                } else {
                    arrayList = null;
                }
                com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_start", "chap_play_scene", "player", str2, book_id, chapter_id, serial_number, 0L, i2, totalDuration, video_id, str, 0, i3, video_type, t_book_id, 0, 0, str3, null, str4, null, null, null, true, clip_id, j, numValueOf, strValueOf, String.valueOf(arrayList), null, null, null, 0, null, null, null, null, String.valueOf(J().X), J().W, null, null, 0, Long.valueOf(((!str.equals("begin") || z) ? M() : J().V.o) / 1000), 0, J().c0, J().d0, J().e0, 0, null, -2116354048, 405119);
                J().n = false;
            }
        }
    }

    public final void a0(InteractEntity interactEntity, InteractClipEntity interactClipEntity, String str) {
        String video_id;
        List<InteractOptionInfo> options;
        if (interactEntity != null) {
            long j = 1;
            if (interactClipEntity != null) {
                long duration = interactClipEntity.getDuration();
                if (duration >= 1) {
                    j = duration;
                }
            }
            long j2 = j;
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            String str2 = this.n;
            String book_id = interactEntity.getBook_id();
            String chapter_id = interactEntity.getChapter_id();
            int serial_number = interactEntity.getSerial_number();
            long jH = J().V.h(Long.MAX_VALUE);
            int i2 = interactEntity.getIs_lock() == 0 ? 1 : 0;
            long totalDuration = interactEntity.getTotalDuration();
            if (interactClipEntity == null || (video_id = interactClipEntity.getVideo_id()) == null) {
                video_id = "";
            }
            String str3 = video_id;
            int iM = (int) (((M() / 1000) * 100) / j2);
            int i3 = J().v;
            int video_type = interactEntity.getVideo_type();
            String t_book_id = interactEntity.getT_book_id();
            String str4 = J().w;
            ArrayList arrayList = null;
            String clip_id = interactClipEntity != null ? interactClipEntity.getClip_id() : null;
            Integer numValueOf = interactClipEntity != null ? Integer.valueOf(interactClipEntity.getClip_num()) : null;
            String strValueOf = String.valueOf(interactClipEntity != null ? interactClipEntity.getJump() : null);
            if (interactClipEntity != null && (options = interactClipEntity.getOptions()) != null) {
                List<InteractOptionInfo> list = options;
                ArrayList arrayList2 = new ArrayList(dd1.o(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((InteractOptionInfo) it.next()).getTarget());
                }
                arrayList = arrayList2;
            }
            com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, "play_end", "chap_play_scene", "player", str2, book_id, chapter_id, serial_number, jH, i2, totalDuration, str3, str, iM, i3, video_type, t_book_id, 0, 0, null, null, str4, null, null, null, true, clip_id, j2, numValueOf, strValueOf, String.valueOf(arrayList), null, null, null, 0, null, null, null, null, String.valueOf(J().X), J().W, null, null, 0, Long.valueOf(M() / 1000), 0, J().c0, J().d0, J().e0, 0, null, -2116091904, 405119);
        }
        Lazy lazy = q.a;
        if (q.g()) {
            ((r25) k()).x.r();
        }
    }

    public final void b0() {
        y25 y25Var;
        SameCastDialog sameCastDialog;
        I();
        ((r25) k()).s.setVisibility(8);
        ((r25) k()).v.d();
        y25 y25VarG = ((r25) k()).r.g();
        if (y25VarG != null) {
            dz7 dz7Var = y25VarG.c;
            qw4 qw4Var = dz7Var.r;
            qw4Var.getClass();
            qw4Var.v.setImageResource(R.drawable.icon_pause2);
            dz7Var.K.setProgress(0);
            qw4Var.t.setBackgroundResource(R.drawable.icon_item_video_like_none);
            qw4Var.r.setBackgroundResource(R.drawable.icon_item_video_collect_none_40);
            qw4Var.G.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
            qw4Var.C.setText(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        }
        ((r25) k()).r.setEnableHide(false);
        ((r25) k()).r.h();
        Object objFindViewHolderForAdapterPosition = ((r25) k()).t.findViewHolderForAdapterPosition(this.j);
        if ((objFindViewHolderForAdapterPosition instanceof fn4) && (sameCastDialog = (y25Var = (y25) ((fn4) objFindViewHolderForAdapterPosition)).e) != null && sameCastDialog.isAdded()) {
            SameCastDialog sameCastDialog2 = y25Var.e;
            if (sameCastDialog2 != null) {
                sameCastDialog2.dismissAllowingStateLoss();
            }
            y25Var.e = null;
        }
    }

    public final void c0() {
        n0(false, true);
        if (J().B()) {
            rea.g(R.string.free_expired);
        } else if (J().C()) {
            g gVar = g.a;
            if (!g.K()) {
                g.s0(true);
                rea.g(R.string.vip_expired);
            }
        } else {
            rea.g(R.string.episode_offline_tips);
        }
        a aVarJ = J();
        InteractPlayletEntity interactPlayletEntity = J().r;
        interactPlayletEntity.getClass();
        aVarJ.E(interactPlayletEntity.getBook_id(), true, true);
    }

    public final void e0() {
        U("pause_on");
        fea feaVar = this.l;
        if (feaVar != null && feaVar.isShowing()) {
            fea feaVar2 = this.l;
            if (feaVar2 != null) {
                feaVar2.dismiss();
            }
            this.l = null;
        }
        Context context = getContext();
        fea feaVar3 = context != null ? new fea(context, J().s, null, null) : null;
        this.l = feaVar3;
        if (feaVar3 != null) {
            feaVar3.show();
        }
    }

    public final void f0() {
        if (J().J()) {
            InteractPlayletEntity interactPlayletEntity = J().r;
            interactPlayletEntity.getClass();
            interactPlayletEntity.setLimit_free_status(1);
            a aVarJ = J();
            InteractPlayletEntity interactPlayletEntity2 = J().r;
            interactPlayletEntity2.getClass();
            a.M(aVarJ, interactPlayletEntity2.getBook_id(), "");
            rea.g(R.string.free_start);
            J().O = true;
            InteractPlayletEntity interactPlayletEntity3 = J().r;
            if (interactPlayletEntity3 != null) {
                interactPlayletEntity3.setHasShowFreeToast(true);
            }
        }
    }

    public final void g0(boolean z) {
        InteractPlayletEntity interactPlayletEntity;
        KoreanRating korean_rating;
        try {
            px8 px8Var = Result.Companion;
            if (!z || J().K) {
                yt9 yt9Var = this.y;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                KoLevelTagView koLevelTagView = ((r25) k()).w;
                koLevelTagView.getClass();
                koLevelTagView.setVisibility(8);
            } else {
                KoLevelTagView koLevelTagView2 = ((r25) k()).w;
                koLevelTagView2.getClass();
                if (koLevelTagView2.getVisibility() != 0 && (interactPlayletEntity = J().r) != null && (korean_rating = interactPlayletEntity.getKorean_rating()) != null) {
                    KoLevelTagView koLevelTagView3 = ((r25) k()).w;
                    koLevelTagView3.getClass();
                    koLevelTagView3.r(korean_rating, false);
                    KoLevelTagView koLevelTagView4 = ((r25) k()).w;
                    koLevelTagView4.getClass();
                    koLevelTagView4.setVisibility(0);
                    yt9 yt9Var2 = this.y;
                    if (yt9Var2 != null) {
                        yt9Var2.h(null);
                    }
                    this.y = ki1.C(b.a(this), null, null, new PlayerContainerFragment$showKoLevelTag$1$1$1(korean_rating, this, null), 3);
                }
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    public final synchronized void i0(boolean z) {
        if (!Q() || z) {
            ((r25) k()).v.c(J());
        }
    }

    public final void j0(boolean z) {
        y25 y25VarG = ((r25) k()).r.g();
        if (y25VarG == null) {
            return;
        }
        dz7 dz7Var = y25VarG.c;
        if (z) {
            LottieAnimationView lottieAnimationView = dz7Var.v;
            lottieAnimationView.getClass();
            lottieAnimationView.setVisibility(0);
            dz7Var.v.i();
            return;
        }
        dz7Var.v.d();
        LottieAnimationView lottieAnimationView2 = dz7Var.v;
        lottieAnimationView2.getClass();
        lottieAnimationView2.setVisibility(8);
    }

    public final void k0(InteractEntity interactEntity) {
        Object next;
        if (interactEntity != null) {
            try {
                if (k.k.r().getSubscribed_toast_switch()) {
                    a aVarJ = J();
                    String chapter_id = interactEntity.getChapter_id();
                    Iterator it = aVarJ.j.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.b(((InteractCatalogBean) next).getChapter_id(), chapter_id));
                    InteractCatalogBean interactCatalogBean = (InteractCatalogBean) next;
                    if (xxa.a.p0()) {
                        AppConfig appConfig = AppConfig.INSTANCE;
                        if (appConfig.isShowVipFreeToast() || interactCatalogBean == null || interactCatalogBean.getVip_free() != 1) {
                            return;
                        }
                        appConfig.setShowVipFreeToast(true);
                        Context context = getContext();
                        context.getClass();
                        rea.e((Activity) context, R.layout.toast_vip_free_watch_layout, 48, z69.a(104.0f), new l57(14));
                        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                        String strO = ji1.o(R.string.vipwatching_toast);
                        strO.getClass();
                        cVar.c1("chap_play_scene", "player", strO);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void l0(long j, MovePlayer movePlayer) {
        String currentUid;
        movePlayer.getClass();
        ej ejVar = (ej) L();
        if (ejVar.k().getCurrentUid() != null) {
            currentUid = ejVar.k().getCurrentUid();
            currentUid.getClass();
        } else {
            currentUid = "";
        }
        InteractClipEntity interactClipEntity = J().t;
        if (currentUid.equals(interactClipEntity != null ? interactClipEntity.getSum_clip_id() : null)) {
            if (L().q == 4 || L().q == 6) {
                FragmentActivity activity = getActivity();
                activity.getClass();
                if (((CommonActivity) activity).x) {
                    d0(this, null, false, 7);
                }
            }
            rv.S("PlayInteract", "startPlay the same again error");
            return;
        }
        this.m = false;
        InteractEntity interactEntity = J().s;
        if (interactEntity != null) {
            interactEntity.setComplete(false);
        }
        InteractClipEntity interactClipEntity2 = J().t;
        if (interactClipEntity2 != null) {
            interactClipEntity2.setComplete(false);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ai aiVar = this.t;
            if (aiVar.hasMessages(1021)) {
                ref$BooleanRef.element = true;
                aiVar.removeMessages(1021);
            }
            ov7 ov7Var = new ov7(0, j, this, activity2, ref$BooleanRef, movePlayer);
            z15 z15Var = this.u;
            if (z15Var == null || !z15Var.isShowing()) {
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                if (g58Var.a("interact_play_guide", false).booleanValue()) {
                    ov7Var.invoke();
                } else {
                    z15 z15Var2 = new z15(activity2);
                    z15Var2.j = ov7Var;
                    z15Var2.show();
                    this.u = z15Var2;
                }
            }
        }
        J().A = this.j;
        ((r25) k()).r.h();
        J().V.o = j;
        J().V.j();
        rv.S("PlayInteract", "startPlay end");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.interact_player_view_layout;
    }

    public final void n0(boolean z, boolean z2) {
        long j = J().X;
        InteractPlayletEntity interactPlayletEntity = J().r;
        String book_id = interactPlayletEntity != null ? interactPlayletEntity.getBook_id() : null;
        InteractEntity interactEntity = J().s;
        rv.S("PlayInteract", "stopPlay b sessionId=" + j + ",bId=" + book_id + ",oId=" + (interactEntity != null ? interactEntity.getChapter_id() : null));
        if (L().w) {
            dv9.s(J().X, "stopPlay trigger already stop sessionId=", "PlayInteract");
            return;
        }
        LiveEventBus.get("interact_play_pause").post("");
        if (z2 && P() && J().t != null) {
            a0(J().s, J().t, z ? CampaignEx.JSON_NATIVE_VIDEO_COMPLETE : "other");
        }
        L().j();
        rv.S("PlayInteract", "stopPlay su");
        if (J().s == null) {
            return;
        }
        J().P = false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((r25) k()).s.setPlayClickListener(new fe(this, 8));
        Context context = getContext();
        if (context == null) {
            return;
        }
        ((r25) k()).r.setContainerFragment(this);
        InteractPlayerControlView interactPlayerControlView = ((r25) k()).r;
        int i2 = 1;
        goa.n(new e25(interactPlayerControlView, i2), interactPlayerControlView.mBinding.q);
        ((r25) k()).t.setHasFixedSize(true);
        this.f2083h = new PagerLayoutManager(context);
        K().setItemPrefetchEnabled(true);
        if (K().b == null) {
            K().b = new ee6(9, this, context);
        }
        try {
            Map map = rq8.a;
            Pair pair = (Pair) map.get(540);
            int iIntValue = pair != null ? ((Number) pair.getFirst()).intValue() : 540;
            Pair pair2 = (Pair) map.get(540);
            this.v = com.newleaf.app.android.victor.common.a.e(1, 0.0f, iIntValue, pair2 != null ? ((Number) pair2.getSecond()).intValue() : 960);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.v == 0) {
            rv.C("PlayInteract", "use older strategy");
            L().i(ReelScaleMode.SCALE_ASPECT_FIT);
        } else {
            rv.C("PlayInteract", "strategyViewSelect  use new strategy");
            L().i(ReelScaleMode.SCALE_ASPECT_FILL);
        }
        ((r25) k()).t.setLayoutManager(K());
        Context context2 = getContext();
        if (context2 == null) {
            return;
        }
        int i3 = 0;
        this.g = new b35(context2, J(), this.v, new jv7(this, 10), new jv7(this, 11), new jv7(this, 12), new jv7(this, 13), new jv7(this, i3), new kv7(this, i3), new jv7(this, i2));
        ((r25) k()).t.setAdapter(this.g);
    }

    public final void o0(String str, boolean z) {
        String book_id;
        List listSplit$default = str != null ? StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null) : null;
        if (listSplit$default == null) {
            listSplit$default = EmptyList.INSTANCE;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            qc9.a.g((String) it.next(), z);
        }
        InteractPlayletEntity interactPlayletEntity = J().r;
        if (interactPlayletEntity == null || (book_id = interactPlayletEntity.getBook_id()) == null || book_id.length() == 0 || listSplit$default.isEmpty()) {
            return;
        }
        List list = listSplit$default;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.b((String) it2.next(), book_id)) {
                if (interactPlayletEntity.is_collect() == z) {
                    ((r25) k()).r.b();
                    return;
                }
                interactPlayletEntity.set_collect(z ? 1 : 0);
                int collect_count = interactPlayletEntity.getCollect_count() + (z ? 1 : -1);
                interactPlayletEntity.setCollect_count(collect_count >= 0 ? collect_count : 0);
                ((r25) k()).r.b();
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        ((r25) k()).v.dispatchConfigurationChanged(configuration);
        fea feaVar = this.l;
        if (feaVar == null || !feaVar.isShowing()) {
            return;
        }
        e0();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        PlayerMoreDialog playerMoreDialog;
        PlayerMoreDialog playerMoreDialog2;
        super.onDestroyView();
        if (!isAdded() || isDetached() || (playerMoreDialog = this.x) == null || !playerMoreDialog.isAdded() || (playerMoreDialog2 = this.x) == null) {
            return;
        }
        playerMoreDialog2.dismissAllowingStateLoss();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            Map map = rq8.a;
            this.o = xxa.a.U() ? new ej(context) : new ej(context);
        }
        fy7 fy7VarL = L();
        Controller controller = Controller.INTERACT;
        controller.getClass();
        ((ej) fy7VarL).o = ez9.K(1, controller.toString());
        ((ej) L()).k().setPreloadCount(4);
        ((r25) k()).r.setContainerFragment(this);
        InteractPlayerOptionsFragment interactPlayerOptionsFragment = new InteractPlayerOptionsFragment();
        w parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(parentFragmentManager);
        aVar.d(R.id.options_container, interactPlayerOptionsFragment, AppConfig.OPTIONS_PANEL_TAG);
        aVar.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return sx7.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        FragmentActivity activity = getActivity();
        final int i2 = 2;
        if (activity != null) {
            final int i3 = 1;
            final int i4 = 18;
            J().f0.observe(this, new va3(18, new kv7(this, i3)));
            J().f2100i.observe(getViewLifecycleOwner(), new va3(18, new kv7(this, i2)));
            J().S.observe(getViewLifecycleOwner(), new va3(18, new gd7(this)));
            final int i5 = 3;
            J().b.observe(getViewLifecycleOwner(), new va3(18, new kv7(this, i5)));
            LiveEventBus.get("load_interact_episode_success", InteractEntity.class).observe(getViewLifecycleOwner(), new mv7(this, activity));
            Class cls = Integer.TYPE;
            final int i6 = 16;
            LiveEventBus.get("interact_catalogue_select", cls).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i7 = i6;
                    String str = "";
                    int i8 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i7) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i8));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i9 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < size) {
                                            Object obj2 = arrayList.get(i10);
                                            i10++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i7 = 17;
            LiveEventBus.get("clip_change_play", String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i8 = i7;
                    String str = "";
                    int i9 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i8) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i9));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i10 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < size) {
                                            Object obj2 = arrayList.get(i11);
                                            i11++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            LiveEventBus.get("catalogue_data_update").observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i8 = i4;
                    String str = "";
                    int i9 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i8) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i9));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i10 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < size) {
                                            Object obj2 = arrayList.get(i11);
                                            i11++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i8 = 19;
            LiveEventBus.get("interact_book_select", RecommendBook.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i9 = i8;
                    String str = "";
                    int i10 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i9) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i10));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i11 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < size) {
                                            Object obj2 = arrayList.get(i12);
                                            i12++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i9 = 20;
            LiveEventBus.get("load_episode_content_fail", Pair.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i10 = i9;
                    String str = "";
                    int i11 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i10) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i11));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i12 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i13 = 0;
                                    while (true) {
                                        if (i13 < size) {
                                            Object obj2 = arrayList.get(i13);
                                            i13++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i10 = 0;
            LiveEventBus.get("recharge_success").observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i11 = i10;
                    String str = "";
                    int i12 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i11) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i12));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i13 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < size) {
                                            Object obj2 = arrayList.get(i14);
                                            i14++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            LiveEventBus.get("lose_audio_focus").observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i11 = i3;
                    String str = "";
                    int i12 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i11) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i12));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i13 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < size) {
                                            Object obj2 = arrayList.get(i14);
                                            i14++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i11 = 12;
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(getViewLifecycleOwner(), new fr5(i11));
            LiveEventBus.get("close_unlock_ui", cls).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i12 = i2;
                    String str = "";
                    int i13 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i12) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i13));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i14 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context = playerContainerFragment.getContext();
                            context.getClass();
                            if (((AppCompatActivity) context).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < size) {
                                            Object obj2 = arrayList.get(i15);
                                            i15++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            Observable<Object> observable = LiveEventBus.get("show_fast_pay_panel");
            Context context = getContext();
            context.getClass();
            observable.observe((AppCompatActivity) context, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i12 = i5;
                    String str = "";
                    int i13 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i12) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i13));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i14 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context2 = playerContainerFragment.getContext();
                            context2.getClass();
                            if (((AppCompatActivity) context2).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < size) {
                                            Object obj2 = arrayList.get(i15);
                                            i15++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            Observable<Object> observable2 = LiveEventBus.get("show_new_unlock");
            Context context2 = getContext();
            context2.getClass();
            final int i12 = 4;
            observable2.observe((AppCompatActivity) context2, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i13 = i12;
                    String str = "";
                    int i14 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i13) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i14));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i15 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context3 = playerContainerFragment.getContext();
                            context3.getClass();
                            if (((AppCompatActivity) context3).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 < size) {
                                            Object obj2 = arrayList.get(i16);
                                            i16++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            Observable<Object> observable3 = LiveEventBus.get("hide_new_unlock");
            Context context3 = getContext();
            context3.getClass();
            final int i13 = 5;
            observable3.observe((AppCompatActivity) context3, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i14 = i13;
                    String str = "";
                    int i15 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i14) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i15));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i16 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context4 = playerContainerFragment.getContext();
                            context4.getClass();
                            if (((AppCompatActivity) context4).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < size) {
                                            Object obj2 = arrayList.get(i17);
                                            i17++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            Observable<Object> observable4 = LiveEventBus.get("unlock_mode_change");
            Context context4 = getContext();
            context4.getClass();
            final int i14 = 6;
            observable4.observe((AppCompatActivity) context4, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i15 = i14;
                    String str = "";
                    int i16 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i15) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i16));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i17 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 < size) {
                                            Object obj2 = arrayList.get(i18);
                                            i18++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i15 = 7;
            LiveEventBus.get(EventBusConfigKt.EVENT_PAYPAL_PAY_SUCCESS_NOT_CALLBACK, android.util.Pair.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i16 = i15;
                    String str = "";
                    int i17 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i16) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i17));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i18 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 < size) {
                                            Object obj2 = arrayList.get(i19);
                                            i19++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            LiveEventBus.get("ad_watch_finish").observe(getViewLifecycleOwner(), new mv7(activity, this));
            Class cls2 = Boolean.TYPE;
            final int i16 = 8;
            LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_PAUSE, cls2).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i17 = i16;
                    String str = "";
                    int i18 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i17) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i18));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i19 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i110 = 0;
                                    while (true) {
                                        if (i110 < size) {
                                            Object obj2 = arrayList.get(i110);
                                            i110++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i17 = 9;
            LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_RESUME, cls2).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i18 = i17;
                    String str = "";
                    int i19 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i18) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i19));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i110 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i111 = 0;
                                    while (true) {
                                        if (i111 < size) {
                                            Object obj2 = arrayList.get(i111);
                                            i111++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i18 = 10;
            LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_REPLAY).observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i19 = i18;
                    String str = "";
                    int i110 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i19) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i110));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i111 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i112 = 0;
                                    while (true) {
                                        if (i112 < size) {
                                            Object obj2 = arrayList.get(i112);
                                            i112++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i19 = 11;
            LiveEventBus.get("interact_options_panel_from_user_touch").observe(getViewLifecycleOwner(), new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i110 = i19;
                    String str = "";
                    int i111 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i110) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i111));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i112 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i113 = 0;
                                    while (true) {
                                        if (i113 < size) {
                                            Object obj2 = arrayList.get(i113);
                                            i113++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i110 = i11;
                    String str = "";
                    int i111 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i110) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i111));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i112 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i113 = 0;
                                    while (true) {
                                        if (i113 < size) {
                                            Object obj2 = arrayList.get(i113);
                                            i113++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i20 = 13;
            LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i110 = i20;
                    String str = "";
                    int i111 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i110) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i111));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i112 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i113 = 0;
                                    while (true) {
                                        if (i113 < size) {
                                            Object obj2 = arrayList.get(i113);
                                            i113++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            final int i21 = 14;
            LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_OPTIONS_AUTO_JUMP_NEXT).observe(this, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i110 = i21;
                    String str = "";
                    int i111 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i110) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i111));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i112 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context5 = playerContainerFragment.getContext();
                            context5.getClass();
                            if (((AppCompatActivity) context5).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i113 = 0;
                                    while (true) {
                                        if (i113 < size) {
                                            Object obj2 = arrayList.get(i113);
                                            i113++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
            Observable observable5 = LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY, cls);
            Context context5 = getContext();
            context5.getClass();
            final int i22 = 15;
            observable5.observe((AppCompatActivity) context5, new jc7(this) { // from class: lv7
                public final /* synthetic */ PlayerContainerFragment b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.jc7
                public final void onChanged(Object obj) {
                    String book_id;
                    InteractNewPlayerPanelView interactNewPlayerPanelView;
                    InteractPlayletEntity interactPlayletEntity;
                    String book_id2;
                    int i110 = i22;
                    String str = "";
                    int i111 = 0;
                    PlayerContainerFragment playerContainerFragment = this.b;
                    switch (i110) {
                        case 0:
                            fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                            if (Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var == null || fo8Var.f.equals("interact"))) {
                                yt9 yt9Var = playerContainerFragment.C;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                ds5 viewLifecycleOwner = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner.getClass();
                                playerContainerFragment.C = ki1.C(b.a(viewLifecycleOwner), null, null, new PlayerContainerFragment$refreshData$$inlined$withOnResumed$1(viewLifecycleOwner, null, playerContainerFragment, fo8Var), 3);
                            }
                            Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                            if (mainHandler != null) {
                                mainHandler.post(new nv7(playerContainerFragment, i111));
                            }
                            a aVarJ = playerContainerFragment.J();
                            InteractEntity interactEntity = playerContainerFragment.J().s;
                            if (interactEntity != null && (book_id = interactEntity.getBook_id()) != null) {
                                str = book_id;
                            }
                            a.w(aVarJ, str, false, null, 28);
                            break;
                        case 1:
                            playerContainerFragment.L().e();
                            ((r25) playerContainerFragment.k()).r.k();
                            InteractPlayerControlView interactPlayerControlView = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView.getClass();
                            interactPlayerControlView.m();
                            break;
                        case 2:
                            InteractPlayerControlView interactPlayerControlView2 = ((r25) playerContainerFragment.k()).r;
                            interactPlayerControlView2.getClass();
                            interactPlayerControlView2.m();
                            ((r25) playerContainerFragment.k()).r.setEnableHide(false);
                            break;
                        case 3:
                            InteractUnlockControlHelpView interactUnlockControlHelpView = ((r25) playerContainerFragment.k()).v;
                            a aVarJ2 = playerContainerFragment.J();
                            interactUnlockControlHelpView.getClass();
                            interactUnlockControlHelpView.setVisibility(0);
                            interactUnlockControlHelpView.c = aVarJ2;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = VipLimitTimeDiscountManager$DialogShowScene.DISCOVER;
                            int i112 = InteractUnlockControlHelpView.j;
                            InteractEntity interactEntity2 = aVarJ2.s;
                            if (interactEntity2 != null) {
                                interactUnlockControlHelpView.h(interactEntity2);
                            }
                            Unit unit = Unit.a;
                            break;
                        case 4:
                            c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var = c0VarFindViewHolderForAdapterPosition instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition : null;
                            if (fn4Var != null) {
                                a aVarJ3 = playerContainerFragment.J();
                                y25 y25Var = (y25) fn4Var;
                                dz7 dz7Var = y25Var.c;
                                if (y25Var.d == null) {
                                    ViewStub viewStub = (ViewStub) dz7Var.W.a;
                                    View viewInflate = viewStub != null ? viewStub.inflate() : null;
                                    InteractNewPlayerPanelView interactNewPlayerPanelView2 = viewInflate instanceof InteractNewPlayerPanelView ? (InteractNewPlayerPanelView) viewInflate : null;
                                    y25Var.d = interactNewPlayerPanelView2;
                                    if (interactNewPlayerPanelView2 != null) {
                                        View view = interactNewPlayerPanelView2.f2088i.v;
                                        view.getClass();
                                        u8b.a(view, -1, Integer.valueOf(z69.b));
                                    }
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView3 = y25Var.d;
                                if (interactNewPlayerPanelView3 != null) {
                                    interactNewPlayerPanelView3.setVisibility(0);
                                }
                                InteractNewPlayerPanelView interactNewPlayerPanelView4 = y25Var.d;
                                if (interactNewPlayerPanelView4 != null) {
                                    interactNewPlayerPanelView4.g(aVarJ3);
                                }
                                View view2 = dz7Var.r.d;
                                view2.getClass();
                                view2.setVisibility(8);
                            }
                            ((r25) playerContainerFragment.k()).r.h();
                            break;
                        case 5:
                            c0 c0VarFindViewHolderForAdapterPosition2 = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(playerContainerFragment.j);
                            fn4 fn4Var2 = c0VarFindViewHolderForAdapterPosition2 instanceof fn4 ? (fn4) c0VarFindViewHolderForAdapterPosition2 : null;
                            if (fn4Var2 != null && (interactNewPlayerPanelView = ((y25) fn4Var2).d) != null) {
                                interactNewPlayerPanelView.setVisibility(8);
                                break;
                            }
                            break;
                        case 6:
                            ((r25) playerContainerFragment.k()).v.c(playerContainerFragment.J());
                            break;
                        case 7:
                            ((r25) playerContainerFragment.k()).v.getClass();
                            break;
                        case 8:
                            InteractPlayerControlView interactPlayerControlView3 = ((r25) playerContainerFragment.k()).r;
                            ((Boolean) obj).getClass();
                            interactPlayerControlView3.n("pause_on", playerContainerFragment.J().P);
                            break;
                        case 9:
                            Boolean bool = (Boolean) obj;
                            bool.getClass();
                            PlayerContainerFragment.d0(playerContainerFragment, "pause_off", bool.booleanValue(), 1);
                            break;
                        case 10:
                            PlayerContainerFragment.d0(playerContainerFragment, "other", false, 4);
                            break;
                        case 11:
                            PlayerContainerFragment.h0(playerContainerFragment);
                            break;
                        case 12:
                            playerContainerFragment.o0((String) obj, true);
                            break;
                        case 13:
                            playerContainerFragment.o0((String) obj, false);
                            break;
                        case 14:
                            try {
                                ds5 viewLifecycleOwner2 = playerContainerFragment.getViewLifecycleOwner();
                                viewLifecycleOwner2.getClass();
                                ki1.C(b.a(viewLifecycleOwner2), null, null, new PlayerContainerFragment$initObserve$lambda$26$0$$inlined$withOnResumed$1(viewLifecycleOwner2, null, playerContainerFragment), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        case 15:
                            Integer num = (Integer) obj;
                            playerContainerFragment.B = num != null && num.intValue() == 1;
                            Context context6 = playerContainerFragment.getContext();
                            context6.getClass();
                            if (((AppCompatActivity) context6).getLifecycle().b() == Lifecycle$State.RESUMED) {
                                if (num != null && num.intValue() == 1) {
                                    if (((ej) playerContainerFragment.L()).q != 3) {
                                        playerContainerFragment.A = false;
                                    } else {
                                        playerContainerFragment.U("pause_on");
                                        playerContainerFragment.A = true;
                                    }
                                    break;
                                } else if (playerContainerFragment.A && !playerContainerFragment.J().P) {
                                    PlayerContainerFragment.d0(playerContainerFragment, null, false, 7);
                                    break;
                                }
                            }
                            break;
                        case 16:
                            Integer num2 = (Integer) obj;
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            ((sx7) playerContainerFragment.l()).f4153h = "";
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) playerContainerFragment.J().j.get(iIntValue);
                            if (iIntValue == playerContainerFragment.J().t().size()) {
                                a aVarJ4 = playerContainerFragment.J();
                                interactCatalogBean.getClass();
                                mr6 mr6Var = aVarJ4.f2099h;
                                List list = (List) mr6Var.getValue();
                                ArrayList arrayList = list != null ? new ArrayList(list) : new ArrayList();
                                if (arrayList.isEmpty()) {
                                    interactPlayletEntity = aVarJ4.r;
                                    if (interactPlayletEntity != null && (book_id2 = interactPlayletEntity.getBook_id()) != null) {
                                        str = book_id2;
                                    }
                                    arrayList.add(x05.d(interactCatalogBean, str));
                                    mr6Var.setValue(arrayList);
                                    aVarJ4.H(iIntValue, false);
                                } else {
                                    int size = arrayList.size();
                                    int i113 = 0;
                                    while (true) {
                                        if (i113 < size) {
                                            Object obj2 = arrayList.get(i113);
                                            i113++;
                                            if (Intrinsics.b(((InteractEntity) obj2).getChapter_id(), interactCatalogBean.getChapter_id())) {
                                            }
                                        } else {
                                            interactPlayletEntity = aVarJ4.r;
                                            if (interactPlayletEntity != null) {
                                                str = book_id2;
                                            }
                                            arrayList.add(x05.d(interactCatalogBean, str));
                                            mr6Var.setValue(arrayList);
                                            aVarJ4.H(iIntValue, false);
                                        }
                                    }
                                }
                                b35 b35Var = playerContainerFragment.g;
                                if (b35Var != null) {
                                    b35Var.b(playerContainerFragment.J().t(), new u11(interactCatalogBean, iIntValue, playerContainerFragment, 17));
                                }
                            } else if (interactCatalogBean.is_lock() == 1 && iIntValue == playerContainerFragment.j) {
                                playerContainerFragment.i0(false);
                            } else {
                                playerContainerFragment.j = iIntValue;
                                ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                                ps7 ps7Var = playerContainerFragment.J().V;
                                ps7Var.getClass();
                                ps7Var.f = System.currentTimeMillis();
                            }
                            break;
                        case 17:
                            String str2 = (String) obj;
                            ps7 ps7Var2 = playerContainerFragment.J().V;
                            ps7Var2.getClass();
                            ps7Var2.f = System.currentTimeMillis();
                            str2.getClass();
                            playerContainerFragment.C(str2, MovePlayer.CHANGE_SOURCE);
                            playerContainerFragment.J().V.d("PlayerContainerFragment_changePlayClip");
                            break;
                        case 18:
                            b35 b35Var2 = playerContainerFragment.g;
                            if (b35Var2 != null) {
                                b35Var2.b(playerContainerFragment.J().t(), new fr7(3, obj, playerContainerFragment));
                            }
                            break;
                        case 19:
                            RecommendBook recommendBook = (RecommendBook) obj;
                            playerContainerFragment.z(false, true);
                            playerContainerFragment.S(recommendBook.getBook_id(), recommendBook.getStart_play());
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            xw5 xw5Var = playerContainerFragment.z;
                            if (xw5Var != null) {
                                xw5Var.dismiss();
                            }
                            playerContainerFragment.z = null;
                            int iS = playerContainerFragment.J().s(String.valueOf(pair.getFirst()));
                            c0 c0VarFindViewHolderForLayoutPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForLayoutPosition(iS >= 0 ? iS : 0);
                            if (c0VarFindViewHolderForLayoutPosition != null) {
                                dz7 dz7Var2 = ((y25) c0VarFindViewHolderForLayoutPosition).c;
                                dz7Var2.C.i();
                                dz7Var2.w.setVisibility(8);
                            }
                            if (playerContainerFragment.Q()) {
                                rv.C("PlayInteract", "LOAD_EPISODE_CONTENT_FAIL  hidepanel");
                                ((r25) playerContainerFragment.k()).v.d();
                            }
                            break;
                    }
                }
            });
        }
        Context context6 = getContext();
        if (context6 != null) {
            x20.I(context6, ((AppCompatActivity) context6).getLifecycle(), new jv7(this, i2));
        }
    }

    public final void x() {
        InteractClipEntity interactClipEntity = J().t;
        if ((interactClipEntity == null || interactClipEntity.getIsLastClip() != 1) && !J().A()) {
            return;
        }
        js1.q(this.j, "addNextEpisodeIfNeed mCurrentPosition = ", "PlayInteract");
        if (this.j != J().t().size() - 1 || this.j >= J().j.size() - 1) {
            return;
        }
        InteractCatalogBean interactCatalogBean = (InteractCatalogBean) J().j.get(this.j + 1);
        if (((r25) k()).t.getScrollState() != 0 || ((r25) k()).t.isComputingLayout()) {
            ((r25) k()).t.post(new fr7(4, this, interactCatalogBean));
            return;
        }
        a aVarJ = J();
        interactCatalogBean.getClass();
        aVarJ.l(interactCatalogBean);
    }

    public final void y(InteractClipEntity interactClipEntity) {
        List<BgmInfo> list;
        String sum_clip_id = interactClipEntity.getSum_clip_id();
        if (sum_clip_id != null && sum_clip_id.length() != 0 && !L().d.contains(interactClipEntity.getSum_clip_id())) {
            Map map = rq8.a;
            List listA = rq8.a(interactClipEntity.getPlay_info());
            List list2 = listA;
            if (list2 != null && !list2.isEmpty()) {
                fy7 fy7VarL = L();
                String sum_clip_id2 = interactClipEntity.getSum_clip_id();
                ej ejVar = (ej) fy7VarL;
                listA.getClass();
                sum_clip_id2.getClass();
                q21 q21Var = q21.a;
                String strD = q21.d(((PlayInfo) listA.get(0)).getPlayURL());
                ejVar.m.put(sum_clip_id2, strD);
                ejVar.k().addUrl(strD, sum_clip_id2);
                rv.S("PlayInteract", "addPlayUrlAndPreload " + interactClipEntity.getSum_clip_id());
                L().d.add(interactClipEntity.getSum_clip_id());
            }
        }
        nj0 nj0Var = (nj0) this.w.getValue();
        nj0Var.getClass();
        BgmEntity bgm = interactClipEntity.getBgm();
        if (bgm == null || (list = bgm.getList()) == null) {
            return;
        }
        for (BgmInfo bgmInfo : list) {
            h9c h9cVar = kp4.a;
            ae aeVar = new ae(28, nj0Var, bgmInfo);
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) h9cVar.b;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.execute(aeVar);
            }
        }
    }

    public final void z(boolean z, boolean z2) {
        InteractPlayletEntity interactPlayletEntity;
        InteractEntity interactEntityCopyEntity;
        List<InteractCatalogBean> catalogList;
        List<InteractCatalogBean> catalogList2;
        if (Intrinsics.b(J().S.getValue(), Boolean.TRUE)) {
            try {
                if (J().r == null || J().s == null || J().t == null || J().j.isEmpty()) {
                    return;
                }
                CacheBookEntity cacheBookEntity = new CacheBookEntity();
                l lVar = xxa.a;
                cacheBookEntity.userId = lVar.A();
                InteractPlayletEntity interactPlayletEntity2 = J().r;
                interactPlayletEntity2.getClass();
                cacheBookEntity.playletId = interactPlayletEntity2.getBook_id();
                String strA = lVar.A();
                InteractPlayletEntity interactPlayletEntity3 = J().r;
                cacheBookEntity.uniqueId = strA + (interactPlayletEntity3 != null ? interactPlayletEntity3.getBook_id() : null);
                InteractEntity interactEntity = J().s;
                long jM = 0;
                if (interactEntity == null || interactEntity.getIs_lock() != 1) {
                    InteractEntity interactEntity2 = J().s;
                    cacheBookEntity.chapterId = interactEntity2 != null ? interactEntity2.getChapter_id() : null;
                    InteractEntity interactEntity3 = J().s;
                    cacheBookEntity.isLock = interactEntity3 != null ? interactEntity3.getIs_lock() : 0;
                    InteractEntity interactEntity4 = J().s;
                    cacheBookEntity.lockCoin = interactEntity4 != null ? interactEntity4.getUnlock_cost() : 0;
                    InteractClipEntity interactClipEntity = J().t;
                    if (interactClipEntity == null || !x05.b(interactClipEntity)) {
                        jM = M();
                    }
                    cacheBookEntity.playedTime = jM;
                    cacheBookEntity.isCompleted = z;
                    cacheBookEntity.updateTime = System.currentTimeMillis();
                } else {
                    InteractEntity interactEntity5 = J().A == -1 ? (InteractEntity) J().t().get(0) : (InteractEntity) J().t().get(J().A);
                    cacheBookEntity.chapterId = interactEntity5.getChapter_id();
                    cacheBookEntity.isLock = interactEntity5.getIs_lock();
                    cacheBookEntity.lockCoin = interactEntity5.getUnlock_cost();
                    cacheBookEntity.playedTime = 0L;
                    cacheBookEntity.isCompleted = false;
                    cacheBookEntity.updateTime = System.currentTimeMillis();
                }
                if (z2) {
                    InteractPlayletEntity interactPlayletEntity4 = J().r;
                    if (interactPlayletEntity4 != null && (catalogList2 = interactPlayletEntity4.getCatalogList()) != null) {
                        catalogList2.clear();
                    }
                    InteractPlayletEntity interactPlayletEntity5 = J().r;
                    if (interactPlayletEntity5 != null) {
                        interactPlayletEntity5.setCatalogList(new ArrayList());
                    }
                    InteractPlayletEntity interactPlayletEntity6 = J().r;
                    if (interactPlayletEntity6 != null && (catalogList = interactPlayletEntity6.getCatalogList()) != null) {
                        catalogList.addAll(J().j);
                    }
                    InteractPlayletEntity interactPlayletEntity7 = J().r;
                    if (interactPlayletEntity7 != null) {
                        InteractEntity interactEntity6 = J().s;
                        if (interactEntity6 == null || interactEntity6.getIs_lock() != 1) {
                            interactEntityCopyEntity = J().s;
                        } else {
                            interactEntityCopyEntity = ((InteractEntity) J().t().get(J().A == -1 ? 0 : J().A)).copyEntity();
                            if (interactEntityCopyEntity.getIs_lock() == 1) {
                                interactEntityCopyEntity.setRealServiceData(false);
                            }
                        }
                        interactPlayletEntity7.setCurEpisodeEntity(interactEntityCopyEntity);
                    }
                    interactPlayletEntity = J().r;
                } else {
                    interactPlayletEntity = null;
                }
                Lazy lazy = c.a;
                c.c(null, null, null, new PlayerContainerFragment$cacheBook$1$1(cacheBookEntity, z2, interactPlayletEntity, null));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }
}
