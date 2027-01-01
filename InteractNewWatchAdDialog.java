package com.newleaf.app.android.victor.interackPlayer.newunlock;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.CmsAdSdkConst$CmsAdPageName;
import com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.player.bean.AdUnlockGuidePopBean;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.e15;
import defpackage.ebb;
import defpackage.gf5;
import defpackage.goa;
import defpackage.hc;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.oy7;
import defpackage.u8b;
import defpackage.v15;
import defpackage.w34;
import defpackage.wq8;
import defpackage.x57;
import defpackage.x94;
import defpackage.xa;
import defpackage.z69;
import defpackage.zab;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/newunlock/InteractNewWatchAdDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMDialogFragment;", "Loy7;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractNewWatchAdDialog extends BaseVMDialogFragment<oy7, x57> {
    public final zab g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f2094i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2093h = true;
    public final Lazy j = a.b(new v15(this, 1));
    public final Lazy k = a.b(new v15(this, 2));

    public InteractNewWatchAdDialog() {
        final Function0 function0 = null;
        this.g = new zab(wq8.a(com.newleaf.app.android.victor.interackPlayer.viewmodel.a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewWatchAdDialog$special$$inlined$activityViewModels$default$2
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
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void C() {
        LiveEventBus.get("refresh_ad_num").observe(getViewLifecycleOwner(), new xa(this, 23));
    }

    public final com.newleaf.app.android.victor.interackPlayer.viewmodel.a F() {
        return (com.newleaf.app.android.victor.interackPlayer.viewmodel.a) this.g.getValue();
    }

    public final void H(String str) {
        AdvUnlockEntity advUnlock;
        AdvUnlockEntity advUnlock2;
        AdvUnlockEntity advUnlock3;
        AdvUnlockEntity advUnlock4;
        String chapter_id;
        String book_id;
        c cVar = lt8.a;
        InteractEntity interactEntity = F().s;
        String str2 = (interactEntity == null || (book_id = interactEntity.getBook_id()) == null) ? "" : book_id;
        InteractEntity interactEntity2 = F().s;
        String str3 = (interactEntity2 == null || (chapter_id = interactEntity2.getChapter_id()) == null) ? "" : chapter_id;
        InteractEntity interactEntity3 = F().s;
        int adv_limit_times = 0;
        int serial_number = interactEntity3 != null ? interactEntity3.getSerial_number() : 0;
        InteractEntity interactEntity4 = F().s;
        int adv_chapters = (interactEntity4 == null || (advUnlock4 = interactEntity4.getAdvUnlock()) == null) ? 0 : advUnlock4.getAdv_chapters();
        InteractEntity interactEntity5 = F().s;
        int require_watch = (interactEntity5 == null || (advUnlock3 = interactEntity5.getAdvUnlock()) == null) ? 0 : advUnlock3.getRequire_watch();
        InteractEntity interactEntity6 = F().s;
        int adv_used_times = (interactEntity6 == null || (advUnlock2 = interactEntity6.getAdvUnlock()) == null) ? 0 : advUnlock2.getAdv_used_times();
        InteractEntity interactEntity7 = F().s;
        if (interactEntity7 != null && (advUnlock = interactEntity7.getAdvUnlock()) != null) {
            adv_limit_times = advUnlock.getAdv_limit_times();
        }
        cVar.K(serial_number, adv_chapters, require_watch, adv_used_times, adv_limit_times, str, str2, str3, F().w, "player");
    }

    public final void I(Function0 function0) {
        this.f2094i = function0;
    }

    public final void J() {
        AdvUnlockEntity advUnlock;
        InteractEntity interactEntity = F().s;
        if (interactEntity == null || (advUnlock = interactEntity.getAdvUnlock()) == null) {
            return;
        }
        hc hcVar = (hc) this.k.getValue();
        AppCompatTextView appCompatTextView = ((oy7) o()).t.t;
        appCompatTextView.getClass();
        AppCompatTextView appCompatTextView2 = ((oy7) o()).t.s;
        appCompatTextView2.getClass();
        hcVar.b(advUnlock, appCompatTextView, appCompatTextView2);
        if (advUnlock.getAdv_used_times() >= advUnlock.getAdv_limit_times()) {
            AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
            com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.INTERACT_REWARD_UNLOCK_LIMIT);
        } else {
            AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
            com.newleaf.app.android.victor.ad.cmsAd.c.n(CmsAdSdkConst$CmsAdPageName.INTERACT_REWARD_UNLOCK);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int k() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int m() {
        return 17;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int n() {
        return -2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        H("close");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        try {
            E(260, 260, ((oy7) o()).r, ((oy7) o()).q);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Function0 function0;
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        if (!this.f2093h || (function0 = this.f2094i) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        WindowManager.LayoutParams attributes;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.65f;
        }
        super.onStart();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int q() {
        return R.layout.player_new_unlock_ad_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int s() {
        return R.style.commonDialog;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final int t() {
        FragmentActivity activity = getActivity();
        if (activity != null && u8b.n(activity) && !z69.c) {
            return goa.e(376.0f);
        }
        FragmentActivity activity2 = getActivity();
        return goa.e(((activity2 != null ? u8b.n(activity2) : false) && z69.c) ? 376 : 260);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void v() {
        Pair pair;
        FragmentActivity activity;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        InteractEntity interactEntity = F().s;
        if (interactEntity != null) {
            ji1.r();
            AdvUnlockEntity advUnlock = interactEntity.getAdvUnlock();
            if (advUnlock != null) {
                advUnlock.getAdv_limit_times();
            }
            AdvUnlockEntity advUnlock2 = interactEntity.getAdvUnlock();
            if (advUnlock2 != null) {
                advUnlock2.getAdv_used_times();
            }
            oy7 oy7Var = (oy7) o();
            RoundImageView roundImageView = oy7Var.s;
            gf5 gf5Var = oy7Var.t;
            J();
            boolean z = (z69.c || (activity = getActivity()) == null || !u8b.n(activity)) ? false : true;
            if (!z69.c && z) {
                int iF = (int) ((((double) z69.f()) * 0.8d) - ((double) goa.e(68.0f)));
                if (iF > goa.e(345.0f)) {
                    iF = goa.e(345.0f);
                }
                int iE = (int) (iF / 1.3269231f);
                if (iE > goa.e(260.0f)) {
                    iE = goa.e(260.0f);
                } else if (iE < goa.e(160.0f)) {
                    iE = goa.e(160.0f);
                }
                pair = new Pair(Integer.valueOf(iE), Integer.valueOf(iF));
            } else {
                pair = new Pair(Integer.valueOf(goa.e(260.0f)), Integer.valueOf(goa.e(345.0f)));
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.width = iIntValue;
            layoutParams.height = iIntValue2;
            roundImageView.setLayoutParams(layoutParams);
            Set set = x94.a;
            AdUnlockGuidePopBean adUnlockPop = F().R.getAdUnlockPop();
            String image = adUnlockPop != null ? adUnlockPop.getImage() : null;
            roundImageView.getClass();
            x94.g(image, roundImageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(260.0f)), null, null, 6, null), 4048);
            oy7Var.r.setOnClickListener(new e15(this, 1));
            AppCompatTextView appCompatTextView = gf5Var.s;
            View view = gf5Var.d;
            appCompatTextView.getClass();
            w34.P(appCompatTextView, null);
            gf5Var.r.setImageResource(R.drawable.icon_unlock_button_ad);
            view.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
            goa.n(new v15(this, 0), view);
            H("show");
        }
        E(260, 260, ((oy7) o()).r, ((oy7) o()).q);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final Class w() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMDialogFragment
    public final void u() {
    }
}
