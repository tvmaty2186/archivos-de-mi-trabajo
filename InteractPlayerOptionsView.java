package com.newleaf.app.android.victor.interackPlayer.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.airbnb.lottie.LottieAnimationView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewBinder;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.util.p;
import defpackage.b73;
import defpackage.g25;
import defpackage.g58;
import defpackage.gf8;
import defpackage.goa;
import defpackage.gr1;
import defpackage.k25;
import defpackage.l25;
import defpackage.ld2;
import defpackage.n25;
import defpackage.o25;
import defpackage.q25;
import defpackage.rl9;
import defpackage.t9b;
import defpackage.uo4;
import defpackage.v23;
import defpackage.wc;
import defpackage.x94;
import defpackage.xr2;
import defpackage.xxa;
import defpackage.y94;
import defpackage.yt9;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR#\u0010\u001c\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/view/InteractPlayerOptionsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/Function0;", "", "s", "Lkotlin/jvm/functions/Function0;", "getOnShowGuidelines", "()Lkotlin/jvm/functions/Function0;", "setOnShowGuidelines", "(Lkotlin/jvm/functions/Function0;)V", "onShowGuidelines", "", "t", "getActionShowPayPanel", "setActionShowPayPanel", "actionShowPayPanel", "Lt9b;", "kotlin.jvm.PlatformType", "u", "Lkotlin/Lazy;", "getMBinding", "()Lt9b;", "mBinding", "n25", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractPlayerOptionsView extends ConstraintLayout {
    public static final /* synthetic */ int D = 0;
    public final k25 A;
    public ld2 B;
    public long C;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Function0 onShowGuidelines;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Function0 actionShowPayPanel;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy mBinding;
    public LottieAnimationView v;
    public boolean w;
    public boolean x;
    public yt9 y;
    public final Handler z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPlayerOptionsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = a.b(new xr2(this, 11));
        this.z = new Handler(Looper.getMainLooper());
        this.A = new k25(this, 0);
        goa.n(new uo4(14), this);
        getMBinding().v.setItemAnimator(null);
        getMBinding().v.setAnimation(null);
        getMBinding().v.setLayoutManager(new LinearLayoutManager(context));
        getMBinding().v.addItemDecoration(new rl9(0, 0, z69.a(16.0f), true));
        goa.n(new l25(this, 0), getMBinding().u);
        setClipChildren(false);
        setClipToPadding(false);
        if (context instanceof AppCompatActivity) {
            ((AppCompatActivity) context).getLifecycle().a(new wc(this, 5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t9b getMBinding() {
        return (t9b) this.mBinding.getValue();
    }

    public static void q(InteractPlayerOptionsView interactPlayerOptionsView) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (interactPlayerOptionsView.getMBinding().v.getChildCount() > 0) {
            int childCount = interactPlayerOptionsView.getMBinding().v.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                int[] iArr = new int[2];
                InteractOptionLayout interactOptionLayout = (InteractOptionLayout) interactPlayerOptionsView.getMBinding().v.getChildAt(i2).findViewById(R.id.fl_option);
                interactOptionLayout.getLocationInWindow(iArr);
                arrayList2.add(interactOptionLayout);
                arrayList.add(iArr);
            }
            Lazy lazy = c.a;
            interactPlayerOptionsView.y = c.c(null, null, null, new InteractPlayerOptionsView$startFingerAnimator$1(arrayList, interactPlayerOptionsView, arrayList2, null));
        }
    }

    public static void r(InteractPlayerOptionsView interactPlayerOptionsView, uo4 uo4Var) {
        interactPlayerOptionsView.B = null;
        uo4Var.invoke();
        interactPlayerOptionsView.getMBinding().s.d();
        FrameLayout frameLayout = interactPlayerOptionsView.getMBinding().r;
        frameLayout.getClass();
        frameLayout.setVisibility(8);
        interactPlayerOptionsView.A();
    }

    public static void s(InteractPlayerOptionsView interactPlayerOptionsView) {
        InteractPlayerOptionsView interactPlayerOptionsView2;
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[2];
        interactPlayerOptionsView.getMBinding().z.getLocationInWindow(iArr);
        char c = 1;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(interactPlayerOptionsView.getMBinding().z, "translationY", interactPlayerOptionsView.getMBinding().z.getMeasuredHeight() + z69.h(), 0.0f);
        objectAnimatorOfFloat.setDuration(320L);
        Map map = y94.a;
        long j = 400;
        if (y94.b()) {
            arrayList.add(objectAnimatorOfFloat);
            int childCount = interactPlayerOptionsView.getMBinding().v.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = interactPlayerOptionsView.getMBinding().v.getChildAt(i2);
                childAt.getLocationInWindow(iArr);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childAt, "translationY", childAt.getMeasuredHeight() + z69.h(), 0.0f);
                objectAnimatorOfFloat2.setDuration(j);
                j += 80;
                arrayList.add(objectAnimatorOfFloat2);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            interactPlayerOptionsView2 = interactPlayerOptionsView;
            gf8.e(animatorSet, interactPlayerOptionsView2, R.id.tag_view_interact_panel_animator);
        } else {
            interactPlayerOptionsView2 = interactPlayerOptionsView;
            p pVar = new p();
            pVar.a(objectAnimatorOfFloat);
            int childCount2 = interactPlayerOptionsView2.getMBinding().v.getChildCount();
            int i3 = 0;
            while (i3 < childCount2) {
                View childAt2 = interactPlayerOptionsView2.getMBinding().v.getChildAt(i3);
                childAt2.getLocationInWindow(iArr);
                char c2 = c;
                float[] fArr = new float[2];
                fArr[0] = childAt2.getMeasuredHeight() + z69.h();
                fArr[c2] = 0.0f;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(childAt2, "translationY", fArr);
                objectAnimatorOfFloat3.setDuration(j);
                j += 80;
                pVar.a(objectAnimatorOfFloat3);
                i3++;
                c = c2;
            }
            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
            pVar.g = new DecelerateInterpolator();
            pVar.g();
        }
        TextView textView = interactPlayerOptionsView2.getMBinding().z;
        textView.getClass();
        textView.setVisibility(0);
        int childCount3 = interactPlayerOptionsView2.getMBinding().v.getChildCount();
        for (int i4 = 0; i4 < childCount3; i4++) {
            View childAt3 = interactPlayerOptionsView2.getMBinding().v.getChildAt(i4);
            childAt3.getClass();
            childAt3.setVisibility(0);
        }
    }

    public static Unit t(InteractPlayerOptionsView interactPlayerOptionsView, uo4 uo4Var) {
        interactPlayerOptionsView.getMBinding().s.d();
        FrameLayout frameLayout = interactPlayerOptionsView.getMBinding().r;
        frameLayout.getClass();
        frameLayout.setVisibility(8);
        interactPlayerOptionsView.A();
        uo4Var.invoke();
        ld2 ld2Var = interactPlayerOptionsView.B;
        if (ld2Var != null) {
            interactPlayerOptionsView.z.removeCallbacks(ld2Var);
        }
        interactPlayerOptionsView.B = null;
        return Unit.a;
    }

    public static final void v(InteractPlayerOptionsView interactPlayerOptionsView, boolean z) {
        if (z) {
            g gVar = g.a;
            if (g.J()) {
                return;
            }
            interactPlayerOptionsView.w = true;
            FrameLayout frameLayout = interactPlayerOptionsView.getMBinding().t;
            frameLayout.getClass();
            frameLayout.setVisibility(0);
            TextView textView = interactPlayerOptionsView.getMBinding().y;
            textView.getClass();
            v23 v23Var = new v23();
            String string = interactPlayerOptionsView.getContext().getString(R.string.interact_paid_options_guide_text1);
            string.getClass();
            v23Var.a(string, new b73(28));
            v23Var.a(" ", null);
            String string2 = interactPlayerOptionsView.getContext().getString(R.string.interact_paid_options_guide_text2);
            string2.getClass();
            v23Var.a(string2, null);
            Unit unit = Unit.a;
            textView.setText(v23Var.a);
            interactPlayerOptionsView.getMBinding().y.post(new k25(interactPlayerOptionsView, 1));
            Function0 function0 = interactPlayerOptionsView.onShowGuidelines;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        g gVar2 = g.a;
        if (g.I()) {
            return;
        }
        interactPlayerOptionsView.x = true;
        FrameLayout frameLayout2 = interactPlayerOptionsView.getMBinding().t;
        frameLayout2.getClass();
        frameLayout2.setVisibility(0);
        TextView textView2 = interactPlayerOptionsView.getMBinding().y;
        textView2.getClass();
        v23 v23Var2 = new v23();
        String string3 = interactPlayerOptionsView.getContext().getString(R.string.interact_free_options_guide_text);
        string3.getClass();
        v23Var2.a(string3, null);
        Unit unit2 = Unit.a;
        textView2.setText(v23Var2.a);
        interactPlayerOptionsView.getMBinding().y.post(new k25(interactPlayerOptionsView, 2));
        LottieAnimationView lottieAnimationView = new LottieAnimationView(interactPlayerOptionsView.getContext());
        lottieAnimationView.setId(View.generateViewId());
        lottieAnimationView.setElevation(goa.e(2.5f));
        interactPlayerOptionsView.addView(lottieAnimationView, goa.e(90.0f), goa.e(90.0f));
        d dVar = new d();
        dVar.f(interactPlayerOptionsView);
        dVar.g(lottieAnimationView.getId(), 3, 0, 3);
        dVar.g(lottieAnimationView.getId(), 6, 0, 6);
        dVar.b(interactPlayerOptionsView);
        interactPlayerOptionsView.v = lottieAnimationView;
        Set set = x94.a;
        x94.d("interact_player_guidelines.json", lottieAnimationView, null);
        interactPlayerOptionsView.getMBinding().v.post(new k25(interactPlayerOptionsView, 4));
        Function0 function1 = interactPlayerOptionsView.onShowGuidelines;
        if (function1 != null) {
            function1.invoke();
        }
    }

    public static final void w(InteractPlayerOptionsView interactPlayerOptionsView) {
        interactPlayerOptionsView.getMBinding().v.post(new k25(interactPlayerOptionsView, 3));
    }

    public final void A() {
        setVisibility(8);
        y();
    }

    public final boolean B() {
        FrameLayout frameLayout = getMBinding().t;
        frameLayout.getClass();
        if (goa.k(frameLayout)) {
            z();
            return true;
        }
        FrameLayout frameLayout2 = getMBinding().r;
        frameLayout2.getClass();
        if (!goa.k(frameLayout2)) {
            return false;
        }
        getMBinding().r.callOnClick();
        return true;
    }

    public final void C(int i2, uo4 uo4Var, uo4 uo4Var2) {
        FrameLayout frameLayout = getMBinding().r;
        frameLayout.getClass();
        frameLayout.setVisibility(0);
        ld2 ld2Var = this.B;
        Handler handler = this.z;
        if (ld2Var != null) {
            handler.removeCallbacks(ld2Var);
        }
        if (i2 > 0) {
            ld2 ld2Var2 = new ld2(28, this, uo4Var2);
            this.B = ld2Var2;
            long j = ((long) i2) * 1000;
            this.C = j;
            handler.postDelayed(ld2Var2, j);
        }
        goa.n(new gr1(29, this, uo4Var), getMBinding().r);
    }

    public final void D(String str, ArrayList arrayList, g25 g25Var) {
        Object obj;
        Object obj2;
        n25 n25Var;
        int size = arrayList.size();
        int i2 = 0;
        do {
            obj = null;
            if (i2 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i2);
            i2++;
            n25Var = (n25) obj2;
            if (n25Var.b > 0) {
                break;
            }
        } while (n25Var.c <= 0);
        boolean z = true;
        boolean z2 = ((n25) obj2) != null;
        g gVar = g.a;
        if ((!g.J() || !z2) && (!g.I() || z2)) {
            z = false;
        }
        y();
        if (z) {
            TextView textView = getMBinding().z;
            textView.getClass();
            textView.setVisibility(4);
        } else {
            this.z.postDelayed(this.A, 5500L);
        }
        getMBinding().z.setText(str);
        int iN = xxa.a.n();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            if (((n25) obj3).g > 0) {
                obj = obj3;
                break;
            }
        }
        n25 n25Var2 = (n25) obj;
        if (n25Var2 == null || iN < n25Var2.g) {
            ConstraintLayout constraintLayout = getMBinding().q;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
        } else {
            ConstraintLayout constraintLayout2 = getMBinding().q;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(0);
            getMBinding().w.setText(String.valueOf(iN));
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
        observableListMultiTypeAdapter.register(n25.class, (ItemViewBinder) new q25(z, iN, g25Var, this));
        getMBinding().v.addOnChildAttachStateChangeListener(new o25(this, arrayList, z2, z));
        getMBinding().v.setAdapter(observableListMultiTypeAdapter);
        setVisibility(0);
    }

    @Nullable
    public final Function0<Boolean> getActionShowPayPanel() {
        return this.actionShowPayPanel;
    }

    @Nullable
    public final Function0<Unit> getOnShowGuidelines() {
        return this.onShowGuidelines;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object tag = getTag(R.id.tag_view_interact_panel_animator);
        Animator animator = tag instanceof Animator ? (Animator) tag : null;
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        LottieAnimationView lottieAnimationView = this.v;
        if (lottieAnimationView != null) {
            Object tag2 = lottieAnimationView.getTag(R.id.tag_view_interact_finger_animator);
            Animator animator2 = tag2 instanceof Animator ? (Animator) tag2 : null;
            if (animator2 != null && animator2.isRunning()) {
                animator2.cancel();
            }
        }
        this.z.removeCallbacksAndMessages(null);
    }

    public final void setActionShowPayPanel(@Nullable Function0<Boolean> function0) {
        this.actionShowPayPanel = function0;
    }

    public final void setOnShowGuidelines(@Nullable Function0<Unit> function0) {
        this.onShowGuidelines = function0;
    }

    public final void x() {
        View childAt = getMBinding().v.getChildAt(0);
        if (childAt != null) {
            int[] iArr = new int[2];
            childAt.getLocationInWindow(iArr);
            int i2 = iArr[1];
            getMBinding().y.getLocationInWindow(iArr);
            int measuredHeight = getMBinding().y.getMeasuredHeight() + iArr[1];
            int iE = i2 - goa.e(20.0f);
            if (measuredHeight > iE) {
                getMBinding().y.setTranslationY(iE - measuredHeight);
            }
        }
    }

    public final void y() {
        this.z.removeCallbacks(this.A);
        yt9 yt9Var = this.y;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.y = null;
        LottieAnimationView lottieAnimationView = this.v;
        if (lottieAnimationView != null) {
            if (lottieAnimationView.e.j()) {
                lottieAnimationView.d();
            }
            Object tag = lottieAnimationView.getTag(R.id.tag_view_interact_finger_animator);
            Animator animator = tag instanceof Animator ? (Animator) tag : null;
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
            removeView(lottieAnimationView);
        }
        this.v = null;
    }

    public final void z() {
        FrameLayout frameLayout = getMBinding().t;
        frameLayout.getClass();
        if (goa.k(frameLayout)) {
            Function0 function0 = this.actionShowPayPanel;
            if (function0 == null || !((Boolean) function0.invoke()).booleanValue()) {
                LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_RESUME, Boolean.TYPE).post(Boolean.FALSE);
            }
            FrameLayout frameLayout2 = getMBinding().t;
            frameLayout2.getClass();
            frameLayout2.setVisibility(8);
        }
        y();
        g gVar = g.a;
        if (!g.J() && this.w) {
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var.g("interact_play_guide_options_paid", true);
        }
        if (g.I() || !this.x) {
            return;
        }
        g58 g58Var2 = g.b;
        if (g58Var2 != null) {
            g58Var2.g("interact_play_guide_options_free", true);
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }
}
