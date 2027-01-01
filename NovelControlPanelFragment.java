package com.crazymaple.reelshort.novel.read.fragment;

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
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.crazymaple.reelshort.common.base.a;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import defpackage.bbb;
import defpackage.bw4;
import defpackage.cw1;
import defpackage.do3;
import defpackage.e14;
import defpackage.ebb;
import defpackage.g58;
import defpackage.gf8;
import defpackage.hr1;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr0;
import defpackage.js1;
import defpackage.kl4;
import defpackage.kp0;
import defpackage.mf9;
import defpackage.mq5;
import defpackage.mr6;
import defpackage.n39;
import defpackage.nba;
import defpackage.p97;
import defpackage.px8;
import defpackage.q97;
import defpackage.qf1;
import defpackage.r55;
import defpackage.r97;
import defpackage.rea;
import defpackage.s97;
import defpackage.v97;
import defpackage.va3;
import defpackage.w34;
import defpackage.wq8;
import defpackage.x57;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y94;
import defpackage.zab;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/reelshort/novel/read/fragment/NovelControlPanelFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Le14;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NovelControlPanelFragment extends BaseVMFragment<e14, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f823i;
    public boolean j;
    public bw4 k;
    public long l;
    public boolean m;
    public xw5 n;
    public ExitRecommendDialog o;
    public final Lazy p;
    public boolean q;

    public NovelControlPanelFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(c.class), new Function0<ebb>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$special$$inlined$activityViewModels$default$2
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
        this.f822h = new Handler(Looper.getMainLooper());
        this.f823i = kotlin.a.b(new q97(this, 0));
        this.p = kotlin.a.b(new q97(this, 1));
    }

    public final c A() {
        return (c) this.g.getValue();
    }

    public final void B() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((e14) k()).r, "translationY", 0.0f, ((e14) k()).r.getHeight());
        objectAnimatorOfFloat.setDuration(100L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((e14) k()).F.d, "translationY", 0.0f, -((e14) k()).F.d.getHeight());
        objectAnimatorOfFloat2.setDuration(100L);
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new qf1(this, 3));
            gf8.f(animatorSet, null, 3);
            return;
        }
        p pVar = new p();
        pVar.a(objectAnimatorOfFloat);
        pVar.a(objectAnimatorOfFloat2);
        pVar.f2330i = new q97(this, 10);
        pVar.g();
    }

    public final void C() {
        kp0 kp0Var;
        String book_id;
        String chapter_id;
        String book_id2;
        String chapter_id2;
        Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_NOVEL_READER);
        BookChapterEntity bookChapterEntityK = A().k();
        if (bookChapterEntityK == null || !bookChapterEntityK.isReadEnable()) {
            BookChapterEntity bookChapterEntity = A().F;
            if (bookChapterEntity == null || (book_id = bookChapterEntity.getBook_id()) == null) {
                book_id = "";
            }
            BookChapterEntity bookChapterEntity2 = A().F;
            if (bookChapterEntity2 == null || (chapter_id = bookChapterEntity2.getChapter_id()) == null) {
                chapter_id = "";
            }
            BookChapterEntity bookChapterEntity3 = A().F;
            kp0Var = new kp0(book_id, chapter_id, "", bookChapterEntity3 != null ? bookChapterEntity3.getSequence() : 0);
        } else {
            BookChapterEntity bookChapterEntityK2 = A().k();
            if (bookChapterEntityK2 == null || (book_id2 = bookChapterEntityK2.getBook_id()) == null) {
                book_id2 = "";
            }
            BookChapterEntity bookChapterEntityK3 = A().k();
            if (bookChapterEntityK3 == null || (chapter_id2 = bookChapterEntityK3.getChapter_id()) == null) {
                chapter_id2 = "";
            }
            BookChapterEntity bookChapterEntityK4 = A().k();
            kp0Var = new kp0(book_id2, chapter_id2, "", bookChapterEntityK4 != null ? bookChapterEntityK4.getSequence() : 0);
        }
        observable.post(kp0Var);
    }

    public final void D() {
        ConstraintLayout constraintLayout = ((e14) k()).r;
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((e14) k()).r, "translationY", ((e14) k()).r.getHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(100L);
        View view = ((e14) k()).F.d;
        view.getClass();
        view.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((e14) k()).F.d, "translationY", -((e14) k()).F.d.getHeight(), 0.0f);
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
        return R.layout.fragment_novel_control_panel;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        if (ji1.x()) {
            ((e14) k()).y.setScaleX(-1.0f);
        } else {
            ((e14) k()).y.setScaleX(1.0f);
        }
        ConstraintLayout constraintLayout = ((e14) k()).r;
        constraintLayout.getClass();
        jr0.L(new r97(1), constraintLayout);
        LinearLayout linearLayout = ((e14) k()).F.s;
        linearLayout.getClass();
        jr0.L(new r97(2), linearLayout);
        FrameLayout frameLayout = ((e14) k()).F.q;
        frameLayout.getClass();
        jr0.L(new q97(this, 2), frameLayout);
        ImageView imageView = ((e14) k()).A;
        imageView.getClass();
        jr0.K(250, imageView, new q97(this, 3));
        ImageView imageView2 = ((e14) k()).C;
        imageView2.getClass();
        jr0.K(250, imageView2, new q97(this, 4));
        FrameLayout frameLayout2 = ((e14) k()).s;
        frameLayout2.getClass();
        jr0.L(new q97(this, 5), frameLayout2);
        LinearLayout linearLayout2 = ((e14) k()).t;
        linearLayout2.getClass();
        jr0.L(new q97(this, 6), linearLayout2);
        LinearLayout linearLayout3 = ((e14) k()).u;
        linearLayout3.getClass();
        jr0.L(new q97(this, 7), linearLayout3);
        LinearLayout linearLayout4 = ((e14) k()).w;
        linearLayout4.getClass();
        jr0.L(new q97(this, 8), linearLayout4);
        FrameLayout frameLayout3 = ((e14) k()).v;
        frameLayout3.getClass();
        jr0.L(new q97(this, 9), frameLayout3);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        b onBackPressedDispatcher;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.a(this, (v97) this.p.getValue());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.l = 0L;
        this.m = false;
        Lazy lazy = g.u;
        n39.o().p();
        com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
        com.newleaf.app.android.victor.ad.mapleAd.a.n();
        z();
        if (q()) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = ((e14) k()).B.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = ((e14) k()).B.animate();
            if (viewPropertyAnimatorAnimate2 != null) {
                viewPropertyAnimatorAnimate2.setListener(null);
            }
            ((e14) k()).B.clearAnimation();
            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = ((e14) k()).z.animate();
            if (viewPropertyAnimatorAnimate3 != null) {
                viewPropertyAnimatorAnimate3.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate4 = ((e14) k()).z.animate();
            if (viewPropertyAnimatorAnimate4 != null) {
                viewPropertyAnimatorAnimate4.setListener(null);
            }
            ((e14) k()).z.clearAnimation();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        y(A().k());
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        A().v0.observe(getViewLifecycleOwner(), new va3(14, new p97(this, i2)));
        A().W.observe(this, new va3(14, new p97(this, 9)));
        A().X.observe(getViewLifecycleOwner(), new va3(14, new p97(this, 10)));
        A().l().observe(this, new va3(14, new p97(this, 11)));
        A().j().observe(this, new va3(14, new p97(this, 12)));
        LiveEventBus.get("recharge_success").observe(this, new jc7(this) { // from class: u97
            public final /* synthetic */ NovelControlPanelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                NovelControlPanelFragment novelControlPanelFragment = this.b;
                switch (i3) {
                    case 0:
                        a.y(novelControlPanelFragment.A(), novelControlPanelFragment.A().S(), false, null, null, 28);
                        break;
                    default:
                        BookChapterEntity bookChapterEntityK = novelControlPanelFragment.A().k();
                        a.y(novelControlPanelFragment.A(), novelControlPanelFragment.A().S(), (bookChapterEntityK != null ? bookChapterEntityK.getUnlock_coins() : 0) > xxa.a.j(), null, null, 28);
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new jc7(this) { // from class: u97
            public final /* synthetic */ NovelControlPanelFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                NovelControlPanelFragment novelControlPanelFragment = this.b;
                switch (i4) {
                    case 0:
                        a.y(novelControlPanelFragment.A(), novelControlPanelFragment.A().S(), false, null, null, 28);
                        break;
                    default:
                        BookChapterEntity bookChapterEntityK = novelControlPanelFragment.A().k();
                        a.y(novelControlPanelFragment.A(), novelControlPanelFragment.A().S(), (bookChapterEntityK != null ? bookChapterEntityK.getUnlock_coins() : 0) > xxa.a.j(), null, null, 28);
                        break;
                }
            }
        });
        A().Z.observe(getViewLifecycleOwner(), new va3(14, new p97(this, i3)));
        A().s().observe(this, new va3(14, new p97(this, 2)));
        ((mr6) A().O.getValue()).observe(getViewLifecycleOwner(), new va3(14, new p97(this, 3)));
        A().o().observe(getViewLifecycleOwner(), new va3(14, new p97(this, 5)));
        A().t().observe(getViewLifecycleOwner(), new va3(14, new p97(this, 6)));
        A().r().observe(getViewLifecycleOwner(), new va3(14, new p97(this, 8)));
    }

    public final void v(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        AppCompatTextView appCompatTextView = ((e14) k()).J;
        appCompatTextView.getClass();
        w34.r(appCompatTextView);
        ((e14) k()).J.setText(mq5.r(bookChapterEntity.getCollect_num()));
        if (bookChapterEntity.is_collect() == 1) {
            ((e14) k()).z.setImageResource(R.drawable.comic_icon_collection);
            ((e14) k()).z.setContentDescription(ji1.o(R.string.description_un_collect));
        } else {
            ((e14) k()).z.setImageResource(nba.d().getBoard_bg_type() == 0 ? R.drawable.read_icon_collection_none : R.drawable.read_icon_collection_none_black);
            ((e14) k()).z.setContentDescription(ji1.o(R.string.description_collect));
        }
    }

    public final void w(boolean z) {
        BookChapterEntity bookChapterEntityK = A().k();
        if (bookChapterEntityK == null) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = ((e14) k()).J;
            appCompatTextView.getClass();
            w34.r(appCompatTextView);
            ((e14) k()).J.setText(String.valueOf(mq5.r(bookChapterEntityK.getCollect_num())));
        } else {
            AppCompatTextView appCompatTextView2 = ((e14) k()).K;
            appCompatTextView2.getClass();
            w34.r(appCompatTextView2);
            ((e14) k()).K.setText(String.valueOf(mq5.r(bookChapterEntityK.getLike_num())));
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(((e14) k()).d.getContext(), R.anim.baner_text_anim_click_in);
        animationLoadAnimation.setDuration(120L);
        animationLoadAnimation.setAnimationListener(new hr1(new s97(this, z, bookChapterEntityK), 2));
        if (z) {
            ((e14) k()).z.startAnimation(animationLoadAnimation);
        } else {
            ((e14) k()).B.startAnimation(animationLoadAnimation);
        }
    }

    public final void x(BookChapterEntity bookChapterEntity) {
        bookChapterEntity.getClass();
        AppCompatTextView appCompatTextView = ((e14) k()).K;
        appCompatTextView.getClass();
        w34.r(appCompatTextView);
        ((e14) k()).K.setText(mq5.r(bookChapterEntity.getLike_num()));
        if (bookChapterEntity.is_like() == 1) {
            ((e14) k()).B.setImageResource(R.drawable.comic_icon_like);
            ((e14) k()).B.setContentDescription(ji1.o(R.string.description_dislike));
        } else {
            ((e14) k()).B.setImageResource(nba.d().getBoard_bg_type() == 0 ? R.drawable.read_icon_like_none : R.drawable.read_icon_like_none_black);
            ((e14) k()).B.setContentDescription(ji1.o(R.string.description_like));
        }
    }

    public final void y(BookChapterEntity bookChapterEntity) {
        String strO;
        if (bookChapterEntity != null && bookChapterEntity.isAdultLeveAgree()) {
            String str = null;
            if (A().I(bookChapterEntity)) {
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                int iF = com.newleaf.app.android.victor.util.g.f();
                l lVar = xxa.a;
                String strI = do3.i(lVar.A(), "_novel_vip_free_hint_shown_by_day");
                g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                if (!g58Var.f(strI, "").equals(String.valueOf(iF)) && !this.q) {
                    FragmentActivity activity = getActivity();
                    AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                    if (appCompatActivity != null) {
                        String strA = lVar.A();
                        this.q = true;
                        String strO2 = ji1.o(R.string.novel_vip_free_unlock_chapter);
                        strO2.getClass();
                        if (kl4.w(appCompatActivity, strO2, 3, false, new r97(0), new p97(this, 4), new r55(22, strA, this), 8) == null) {
                            this.q = false;
                        }
                    }
                }
            }
            BookChapterEntity bookChapterEntity2 = A().C;
            if (bookChapterEntity.getLimited_status() != 1 || bookChapterEntity.getIsDbData() || bookChapterEntity2 != null) {
                if (bookChapterEntity2 == null || bookChapterEntity2.getLimited_status() != 1 || bookChapterEntity.getLimited_status() == 1) {
                    return;
                }
                rea.l(R.string.content_free_expires);
                A().C = null;
                A().O(bookChapterEntity);
                return;
            }
            A().C = bookChapterEntity;
            A().O(bookChapterEntity);
            if (bookChapterEntity.getLimited_status() != 3) {
                if (bookChapterEntity.getLimited_end_seconds() <= 0) {
                    strO = ji1.o(R.string.novel_free_toast_no_limit_time);
                } else {
                    long limited_end_seconds = bookChapterEntity.getLimited_end_seconds() * 1000;
                    long j = limited_end_seconds / 86400000;
                    Pair pair = new Pair(Long.valueOf(j), Long.valueOf((limited_end_seconds - (86400000 * j)) / 3600000));
                    try {
                        String strO3 = ji1.o(R.string.novel_read_free_toast);
                        strO3.getClass();
                        str = String.format(strO3, Arrays.copyOf(new Object[]{pair.getFirst(), pair.getSecond()}, 2));
                    } catch (Exception unused) {
                    }
                    strO = str;
                }
                if (strO == null) {
                    return;
                }
                w parentFragmentManager = getParentFragmentManager();
                parentFragmentManager.getClass();
                mf9.t(parentFragmentManager, strO, R.drawable.icon_clock_20, 120);
            }
        }
    }

    public final void z() {
        ExitRecommendDialog exitRecommendDialog = this.o;
        if (exitRecommendDialog == null) {
            return;
        }
        this.o = null;
        if (exitRecommendDialog.isAdded()) {
            try {
                px8 px8Var = Result.Companion;
                exitRecommendDialog.dismissAllowingStateLoss();
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }
}
