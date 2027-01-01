package com.crazymaple.reelshort.comic.read.fragment;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.common.base.a;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import defpackage.ba1;
import defpackage.bbb;
import defpackage.be;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.ez3;
import defpackage.fb;
import defpackage.gf8;
import defpackage.hr1;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.mf1;
import defpackage.mq5;
import defpackage.of1;
import defpackage.pf1;
import defpackage.qf1;
import defpackage.rf1;
import defpackage.rv;
import defpackage.w34;
import defpackage.wq8;
import defpackage.x57;
import defpackage.xw5;
import defpackage.y94;
import defpackage.zab;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/reelshort/comic/read/fragment/ComicControlPanelFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lez3;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicControlPanelFragment extends BaseVMFragment<ez3, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f799i;
    public be j;
    public xw5 k;
    public final Lazy l;

    public ComicControlPanelFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment$special$$inlined$activityViewModels$default$2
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
        this.f798h = new Handler(Looper.getMainLooper());
        this.l = kotlin.a.b(new of1(this, 0));
    }

    public final void A() {
        ConstraintLayout constraintLayout = ((ez3) k()).r;
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((ez3) k()).r, "translationY", ((ez3) k()).r.getHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        View view = ((ez3) k()).C.d;
        view.getClass();
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((ez3) k()).C.d, "translationY", -((ez3) k()).C.d.getHeight(), 0.0f);
        objectAnimatorOfFloat2.setDuration(100L);
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            gf8.f(animatorSet, null, 3);
        } else {
            p pVar = new p();
            pVar.a(objectAnimatorOfFloat);
            pVar.a(objectAnimatorOfFloat2);
            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
            pVar.g();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_comic_control_panel;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        if (ji1.x()) {
            ((ez3) k()).x.setScaleX(-1.0f);
        } else {
            ((ez3) k()).x.setScaleX(1.0f);
        }
        rv.Y(this, new mf1(this, 0));
        ConstraintLayout constraintLayout = ((ez3) k()).r;
        constraintLayout.getClass();
        jr0.L(new ba1(6), constraintLayout);
        LinearLayout linearLayout = ((ez3) k()).C.r;
        linearLayout.getClass();
        jr0.L(new ba1(8), linearLayout);
        FrameLayout frameLayout = ((ez3) k()).C.q;
        frameLayout.getClass();
        jr0.L(new of1(this, 3), frameLayout);
        ImageView imageView = ((ez3) k()).z;
        imageView.getClass();
        jr0.K(250, imageView, new of1(this, 4));
        ImageView imageView2 = ((ez3) k()).B;
        imageView2.getClass();
        jr0.K(250, imageView2, new of1(this, 5));
        FrameLayout frameLayout2 = ((ez3) k()).s;
        frameLayout2.getClass();
        jr0.L(new of1(this, 6), frameLayout2);
        LinearLayout linearLayout2 = ((ez3) k()).t;
        linearLayout2.getClass();
        jr0.L(new of1(this, 7), linearLayout2);
        LinearLayout linearLayout3 = ((ez3) k()).u;
        linearLayout3.getClass();
        jr0.L(new of1(this, 8), linearLayout3);
        LinearLayout linearLayout4 = ((ez3) k()).v;
        linearLayout4.getClass();
        jr0.L(new of1(this, 9), linearLayout4);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        b onBackPressedDispatcher;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.a(this, (rf1) this.l.getValue());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (q()) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = ((ez3) k()).A.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = ((ez3) k()).A.animate();
            if (viewPropertyAnimatorAnimate2 != null) {
                viewPropertyAnimatorAnimate2.setListener(null);
            }
            ((ez3) k()).A.clearAnimation();
            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = ((ez3) k()).y.animate();
            if (viewPropertyAnimatorAnimate3 != null) {
                viewPropertyAnimatorAnimate3.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate4 = ((ez3) k()).y.animate();
            if (viewPropertyAnimatorAnimate4 != null) {
                viewPropertyAnimatorAnimate4.setListener(null);
            }
            ((ez3) k()).y.clearAnimation();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 1;
        y().W.observe(getViewLifecycleOwner(), new fb(13, new mf1(this, i2)));
        y().X.observe(getViewLifecycleOwner(), new fb(13, new mf1(this, 2)));
        y().l().observe(getViewLifecycleOwner(), new fb(13, new mf1(this, 3)));
        y().j().observe(getViewLifecycleOwner(), new fb(13, new mf1(this, 4)));
        final int i3 = 0;
        LiveEventBus.get("recharge_success").observe(getViewLifecycleOwner(), new jc7(this) { // from class: nf1
            public final /* synthetic */ ComicControlPanelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                ComicControlPanelFragment comicControlPanelFragment = this.b;
                switch (i4) {
                    case 0:
                        a.y(comicControlPanelFragment.y(), comicControlPanelFragment.y().S(), false, null, null, 28);
                        break;
                    default:
                        BookChapterEntity bookChapterEntityK = comicControlPanelFragment.y().k();
                        a.y(comicControlPanelFragment.y(), comicControlPanelFragment.y().S(), (bookChapterEntityK != null ? bookChapterEntityK.getUnlock_coins() : 0) > xxa.a.j(), null, null, 28);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(getViewLifecycleOwner(), new jc7(this) { // from class: nf1
            public final /* synthetic */ ComicControlPanelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                ComicControlPanelFragment comicControlPanelFragment = this.b;
                switch (i4) {
                    case 0:
                        a.y(comicControlPanelFragment.y(), comicControlPanelFragment.y().S(), false, null, null, 28);
                        break;
                    default:
                        BookChapterEntity bookChapterEntityK = comicControlPanelFragment.y().k();
                        a.y(comicControlPanelFragment.y(), comicControlPanelFragment.y().S(), (bookChapterEntityK != null ? bookChapterEntityK.getUnlock_coins() : 0) > xxa.a.j(), null, null, 28);
                        break;
                }
            }
        });
        y().s().observe(getViewLifecycleOwner(), new fb(13, new mf1(this, 5)));
        y().o().observe(getViewLifecycleOwner(), new fb(13, new mf1(this, 6)));
        y().t().observe(getViewLifecycleOwner(), new fb(13, new mf1(this, 7)));
        y().r().observe(getViewLifecycleOwner(), new fb(13, new mf1(this, 8)));
    }

    public final void v(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        AppCompatTextView appCompatTextView = ((ez3) k()).G;
        appCompatTextView.getClass();
        w34.r(appCompatTextView);
        ((ez3) k()).G.setText(mq5.r(bookChapterEntity.getCollect_num()));
        if (bookChapterEntity.is_collect() == 1) {
            ((ez3) k()).y.setImageResource(R.drawable.comic_icon_collection);
            ((ez3) k()).y.setContentDescription(ji1.o(R.string.description_un_collect));
        } else {
            ((ez3) k()).y.setImageResource(R.drawable.read_icon_collection_none);
            ((ez3) k()).y.setContentDescription(ji1.o(R.string.description_collect));
        }
    }

    public final void w(boolean z) {
        BookChapterEntity bookChapterEntityK = y().k();
        if (bookChapterEntityK == null) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = ((ez3) k()).G;
            appCompatTextView.getClass();
            w34.r(appCompatTextView);
            ((ez3) k()).G.setText(String.valueOf(mq5.r(bookChapterEntityK.getCollect_num())));
        } else {
            AppCompatTextView appCompatTextView2 = ((ez3) k()).H;
            appCompatTextView2.getClass();
            w34.r(appCompatTextView2);
            ((ez3) k()).H.setText(String.valueOf(mq5.r(bookChapterEntityK.getLike_num())));
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(((ez3) k()).d.getContext(), R.anim.baner_text_anim_click_in);
        animationLoadAnimation.setDuration(120L);
        animationLoadAnimation.setAnimationListener(new hr1(new pf1(this, z, bookChapterEntityK), 2));
        if (z) {
            ((ez3) k()).y.startAnimation(animationLoadAnimation);
        } else {
            ((ez3) k()).A.startAnimation(animationLoadAnimation);
        }
    }

    public final void x(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        AppCompatTextView appCompatTextView = ((ez3) k()).H;
        appCompatTextView.getClass();
        w34.r(appCompatTextView);
        ((ez3) k()).H.setText(mq5.r(bookChapterEntity.getLike_num()));
        if (bookChapterEntity.is_like() == 1) {
            ((ez3) k()).A.setImageResource(R.drawable.comic_icon_like);
            ((ez3) k()).A.setContentDescription(ji1.o(R.string.description_dislike));
        } else {
            ((ez3) k()).A.setImageResource(R.drawable.read_icon_like_none);
            ((ez3) k()).A.setContentDescription(ji1.o(R.string.description_like));
        }
    }

    public final c y() {
        return (c) this.g.getValue();
    }

    public final void z() {
        int i2 = 0;
        int i3 = 1;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((ez3) k()).r, "translationY", 0.0f, ((ez3) k()).r.getHeight());
        objectAnimatorOfFloat.setDuration(100L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((ez3) k()).C.d, "translationY", 0.0f, -((ez3) k()).C.d.getHeight());
        objectAnimatorOfFloat2.setDuration(100L);
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new qf1(this, i2));
            gf8.f(animatorSet, null, 3);
            return;
        }
        p pVar = new p();
        pVar.a(objectAnimatorOfFloat);
        pVar.a(objectAnimatorOfFloat2);
        pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
        pVar.f2330i = new of1(this, i3);
        pVar.g();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }
}
