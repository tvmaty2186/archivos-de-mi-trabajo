package com.newleaf.app.android.victor.interackPlayer.fragment;

import android.os.SystemClock;
import android.widget.LinearLayout;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.VibInfo;
import com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewRechargeDialog;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractPlayerOptionsViewModel;
import defpackage.b73;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.f25;
import defpackage.g04;
import defpackage.g25;
import defpackage.jc7;
import defpackage.qf1;
import defpackage.qy9;
import defpackage.un4;
import defpackage.va3;
import defpackage.wq8;
import defpackage.xxa;
import defpackage.ya;
import defpackage.zab;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/fragment/InteractPlayerOptionsFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lg04;", "Lcom/newleaf/app/android/victor/interackPlayer/viewmodel/InteractPlayerOptionsViewModel;", "Lun4;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractPlayerOptionsFragment extends BaseVMFragment<g04, InteractPlayerOptionsViewModel> implements un4 {
    public InteractNewRechargeDialog g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Pair f2082i;
    public VibInfo j;
    public InteractPlayerOptionsView k;
    public final zab l;
    public boolean m;
    public boolean n;
    public int o;
    public Pair p;
    public qf1 q;

    public InteractPlayerOptionsFragment() {
        super(true);
        this.f2081h = a.b(new f25(this, 0));
        final Function0 function0 = null;
        this.l = new zab(wq8.a(com.newleaf.app.android.victor.interackPlayer.viewmodel.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment$special$$inlined$activityViewModels$default$2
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
        this.o = 24;
        this.p = new Pair("", Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_interact_player_options;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((InteractPlayerOptionsViewModel) l()).j = v();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        this.q = new qf1(this, 1);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return InteractPlayerOptionsViewModel.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        ((InteractPlayerOptionsViewModel) l()).c.observe(this, new va3(5, new b73(27)));
        final int i2 = 1;
        ((InteractPlayerOptionsViewModel) l()).g.observe(this, new va3(5, new g25(this, i2)));
        final int i3 = 2;
        v().g.observe(this, new va3(5, new g25(this, i3)));
        ((InteractPlayerOptionsViewModel) l()).f2097h.observe(this, new va3(5, new g25(this, 3)));
        final int i4 = 0;
        LiveEventBus.get("interact_play_completed").observe(this, new jc7(this) { // from class: i25
            public final /* synthetic */ InteractPlayerOptionsFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                InteractPlayerOptionsView interactPlayerOptionsView;
                int i5 = i4;
                InteractPlayerOptionsFragment interactPlayerOptionsFragment = this.b;
                switch (i5) {
                    case 0:
                        InteractClipEntity interactClipEntity = interactPlayerOptionsFragment.v().t;
                        if (interactClipEntity != null) {
                            if ((!x05.c(interactClipEntity) || interactClipEntity.getWait_time() != 0) && (interactPlayerOptionsView = interactPlayerOptionsFragment.k) != null && goa.k(interactPlayerOptionsView)) {
                                interactPlayerOptionsView.C(x05.c(interactClipEntity) ? interactClipEntity.getWait_time() : 0, new uo4(12), new uo4(13));
                            }
                            break;
                        }
                        break;
                    case 1:
                        interactPlayerOptionsFragment.x();
                        break;
                    default:
                        interactPlayerOptionsFragment.x();
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_SHOW_UNLOCK_PANEL_VIEW).observe(this, new jc7(this) { // from class: i25
            public final /* synthetic */ InteractPlayerOptionsFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                InteractPlayerOptionsView interactPlayerOptionsView;
                int i5 = i2;
                InteractPlayerOptionsFragment interactPlayerOptionsFragment = this.b;
                switch (i5) {
                    case 0:
                        InteractClipEntity interactClipEntity = interactPlayerOptionsFragment.v().t;
                        if (interactClipEntity != null) {
                            if ((!x05.c(interactClipEntity) || interactClipEntity.getWait_time() != 0) && (interactPlayerOptionsView = interactPlayerOptionsFragment.k) != null && goa.k(interactPlayerOptionsView)) {
                                interactPlayerOptionsView.C(x05.c(interactClipEntity) ? interactClipEntity.getWait_time() : 0, new uo4(12), new uo4(13));
                            }
                            break;
                        }
                        break;
                    case 1:
                        interactPlayerOptionsFragment.x();
                        break;
                    default:
                        interactPlayerOptionsFragment.x();
                        break;
                }
            }
        });
        LiveEventBus.get("interact_play_pause").observe(this, new jc7(this) { // from class: i25
            public final /* synthetic */ InteractPlayerOptionsFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                InteractPlayerOptionsView interactPlayerOptionsView;
                int i5 = i3;
                InteractPlayerOptionsFragment interactPlayerOptionsFragment = this.b;
                switch (i5) {
                    case 0:
                        InteractClipEntity interactClipEntity = interactPlayerOptionsFragment.v().t;
                        if (interactClipEntity != null) {
                            if ((!x05.c(interactClipEntity) || interactClipEntity.getWait_time() != 0) && (interactPlayerOptionsView = interactPlayerOptionsFragment.k) != null && goa.k(interactPlayerOptionsView)) {
                                interactPlayerOptionsView.C(x05.c(interactClipEntity) ? interactClipEntity.getWait_time() : 0, new uo4(12), new uo4(13));
                            }
                            break;
                        }
                        break;
                    case 1:
                        interactPlayerOptionsFragment.x();
                        break;
                    default:
                        interactPlayerOptionsFragment.x();
                        break;
                }
            }
        });
    }

    public final com.newleaf.app.android.victor.interackPlayer.viewmodel.a v() {
        return (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.l.getValue();
    }

    public final void w(InteractOptionInfo interactOptionInfo) {
        InteractClipEntity interactClipEntity = v().t;
        if (interactClipEntity != null) {
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarV = v();
            String target = interactOptionInfo.getTarget();
            if (target == null) {
                target = "";
            }
            aVarV.K(interactClipEntity, target);
        }
        LiveEventBus.get("clip_change_play", String.class).post(interactOptionInfo.getTarget());
        InteractPlayerOptionsView interactPlayerOptionsView = this.k;
        if (interactPlayerOptionsView != null) {
            interactPlayerOptionsView.A();
        }
    }

    public final void x() {
        if (this.m) {
            this.m = false;
            ((g04) k()).r.d();
            LinearLayout linearLayout = ((g04) k()).q;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
        }
    }

    public final void y() {
        InteractNewRechargeDialog interactNewRechargeDialog = this.g;
        if (interactNewRechargeDialog != null && interactNewRechargeDialog.d) {
            interactNewRechargeDialog.dismiss();
        }
        InteractOptionInfo interactOptionInfo = ((InteractPlayerOptionsViewModel) l()).f2098i;
        if (interactOptionInfo != null) {
            z(interactOptionInfo);
        }
    }

    public final void z(InteractOptionInfo interactOptionInfo) {
        InteractNewRechargeDialog interactNewRechargeDialog;
        v().P = true;
        LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_PAUSE, Boolean.TYPE).post(Boolean.FALSE);
        if (interactOptionInfo.getUnlock_option_card() > 0 && xxa.a.n() >= interactOptionInfo.getUnlock_option_card()) {
            InteractEntity interactEntity = v().s;
            if (interactEntity != null) {
                InteractPlayerOptionsViewModel interactPlayerOptionsViewModel = (InteractPlayerOptionsViewModel) l();
                String book_id = interactEntity.getBook_id();
                Lazy lazy = qy9.a;
                String str = book_id == null ? "" : book_id;
                String chapter_id = interactEntity.getChapter_id();
                String str2 = chapter_id == null ? "" : chapter_id;
                String target = interactOptionInfo.getTarget();
                interactPlayerOptionsViewModel.j(0, interactOptionInfo.getUnlock_option_card(), str, str2, target == null ? "" : target);
                return;
            }
            return;
        }
        if (xxa.a.y() >= interactOptionInfo.getClip_num()) {
            InteractEntity interactEntity2 = v().s;
            if (interactEntity2 != null) {
                InteractPlayerOptionsViewModel interactPlayerOptionsViewModel2 = (InteractPlayerOptionsViewModel) l();
                String book_id2 = interactEntity2.getBook_id();
                Lazy lazy2 = qy9.a;
                String str3 = book_id2 == null ? "" : book_id2;
                String chapter_id2 = interactEntity2.getChapter_id();
                String str4 = chapter_id2 == null ? "" : chapter_id2;
                String target2 = interactOptionInfo.getTarget();
                interactPlayerOptionsViewModel2.j(interactOptionInfo.getClip_num(), 0, str3, str4, target2 == null ? "" : target2);
                return;
            }
            return;
        }
        int clip_num = interactOptionInfo.getClip_num();
        String target3 = interactOptionInfo.getTarget();
        String str5 = target3 != null ? target3 : "";
        InteractNewRechargeDialog interactNewRechargeDialog2 = new InteractNewRechargeDialog();
        interactNewRechargeDialog2.t = str5;
        interactNewRechargeDialog2.u = 3;
        interactNewRechargeDialog2.s = false;
        interactNewRechargeDialog2.r = clip_num;
        interactNewRechargeDialog2.l = new ya(this, 15);
        this.g = interactNewRechargeDialog2;
        if (getParentFragmentManager().N() || (interactNewRechargeDialog = this.g) == null) {
            return;
        }
        w parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        interactNewRechargeDialog.x(parentFragmentManager);
    }
}
