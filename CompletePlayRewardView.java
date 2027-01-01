package com.newleaf.app.android.victor.player.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.CompletePlayRewardResp;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import defpackage.a5;
import defpackage.cd1;
import defpackage.e7b;
import defpackage.gf8;
import defpackage.goa;
import defpackage.ij6;
import defpackage.lg;
import defpackage.oj1;
import defpackage.pj1;
import defpackage.qd0;
import defpackage.w34;
import defpackage.y94;
import defpackage.z69;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0011R#\u0010#\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R*\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/CompletePlayRewardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/player/bean/CompletePlayRewardResp;", "data", "", "setContent", "(Lcom/newleaf/app/android/victor/player/bean/CompletePlayRewardResp;)V", "margin", "setMarginBottom", "(I)V", "s", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "setAttrs", "(Landroid/util/AttributeSet;)V", "t", "I", "getStyle", "()I", "setStyle", "Le7b;", "kotlin.jvm.PlatformType", "u", "Lkotlin/Lazy;", "getMBinding", "()Le7b;", "mBinding", "Lkotlin/Function0;", "w", "Lkotlin/jvm/functions/Function0;", "getOnComplete", "()Lkotlin/jvm/functions/Function0;", "setOnComplete", "(Lkotlin/jvm/functions/Function0;)V", "onComplete", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CompletePlayRewardView extends ConstraintLayout {
    public static final /* synthetic */ int x = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public AttributeSet attrs;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int style;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy mBinding;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Function0 onComplete;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompletePlayRewardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.attrs = attributeSet;
        this.style = i2;
        this.mBinding = kotlin.a.b(new a5(this, 13));
        getMBinding().r.j();
        LottieAnimationView lottieAnimationView = getMBinding().r;
        lottieAnimationView.e.b.addUpdateListener(new lg(this, 4));
        getMBinding().r.c(new pj1(this, 1));
    }

    private final e7b getMBinding() {
        return (e7b) this.mBinding.getValue();
    }

    public static void q(CompletePlayRewardView completePlayRewardView) {
        TextView textView = completePlayRewardView.getMBinding().u;
        textView.getClass();
        textView.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "translationY", z69.b(12.0f), 0.0f);
        objectAnimatorOfFloat.setDuration(333L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            gf8.e(animatorSet, completePlayRewardView, R.id.tag_view_complete_reward_content_animator);
        } else {
            p pVar = new p();
            pVar.a(objectAnimatorOfFloat);
            pVar.a(objectAnimatorOfFloat2);
            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
            pVar.g();
        }
    }

    public static void r(CompletePlayRewardView completePlayRewardView) {
        if (completePlayRewardView.isAttachedToWindow()) {
            if (completePlayRewardView.getMBinding().r.e.j()) {
                completePlayRewardView.getMBinding().r.d();
            }
            completePlayRewardView.getMBinding().r.setProgress(0.0f);
            completePlayRewardView.getMBinding().r.i();
        }
    }

    public static void s(CompletePlayRewardView completePlayRewardView, ValueAnimator valueAnimator) {
        if (((Float) ij6.g(valueAnimator)).floatValue() < 0.9f || completePlayRewardView.v) {
            return;
        }
        completePlayRewardView.v = true;
        ImageView imageView = completePlayRewardView.getMBinding().q;
        imageView.getClass();
        TextView textView = completePlayRewardView.getMBinding().t;
        textView.getClass();
        imageView.setVisibility(0);
        textView.setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", z69.b(12.0f), 0.0f);
        objectAnimatorOfFloat.setDuration(333L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "translationY", z69.b(12.0f), 0.0f);
        objectAnimatorOfFloat2.setDuration(333L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(200L);
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            gf8.e(animatorSet, completePlayRewardView, R.id.tag_view_complete_reward_content_animator);
        } else {
            p pVar = new p();
            pVar.a(objectAnimatorOfFloat);
            pVar.a(objectAnimatorOfFloat2);
            pVar.a(objectAnimatorOfFloat3);
            pVar.a(objectAnimatorOfFloat4);
            pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
            pVar.g();
        }
        completePlayRewardView.postDelayed(new oj1(completePlayRewardView, 0), 67L);
    }

    public static final void t(CompletePlayRewardView completePlayRewardView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(completePlayRewardView.getMBinding().s, "translationY", 0.0f, z69.b(24.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(completePlayRewardView.getMBinding().s, "alpha", 1.0f, 0.0f);
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new pj1(completePlayRewardView, 0));
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(200L);
            gf8.e(animatorSet, completePlayRewardView, R.id.tag_view_complete_reward_disappear_animator);
            return;
        }
        p pVar = new p();
        pVar.a(objectAnimatorOfFloat);
        pVar.a(objectAnimatorOfFloat2);
        pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
        pVar.d(200L);
        pVar.f2330i = new qd0(completePlayRewardView, 21);
        pVar.g();
    }

    @Nullable
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @Nullable
    public final Function0<Unit> getOnComplete() {
        return this.onComplete;
    }

    public final int getStyle() {
        return this.style;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        setMarginBottom((configuration != null ? configuration.orientation : 1) == 1 ? goa.e(60.0f) : goa.e(32.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        getMBinding().r.j();
        if (getMBinding().r.e.j()) {
            getMBinding().r.d();
        }
        Iterator it = cd1.i(Integer.valueOf(R.id.tag_view_complete_reward_mask_animator), Integer.valueOf(R.id.tag_view_complete_reward_content_animator), Integer.valueOf(R.id.tag_view_complete_reward_disappear_animator)).iterator();
        while (it.hasNext()) {
            Object tag = getTag(((Number) it.next()).intValue());
            Animator animator = tag instanceof Animator ? (Animator) tag : null;
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
        }
    }

    public final void setAttrs(@Nullable AttributeSet attributeSet) {
        this.attrs = attributeSet;
    }

    public final void setContent(@NotNull CompletePlayRewardResp data) {
        data.getClass();
        getMBinding().t.setText(String.valueOf(data.getReceivedBonus()));
        TextView textView = getMBinding().u;
        String rewardText = data.getRewardText();
        if (rewardText == null) {
            rewardText = "";
        }
        textView.setText(rewardText);
        getMBinding().u.setTextColor(-1);
        TextView textView2 = getMBinding().u;
        textView2.getClass();
        w34.J(textView2, new String[]{"#FFE3BF", "#FFF0DD", "#FFE3BF"}, 0);
    }

    public final void setMarginBottom(int margin) {
        ConstraintLayout constraintLayout = getMBinding().s;
        constraintLayout.getClass();
        goa.b(margin, constraintLayout);
    }

    public final void setOnComplete(@Nullable Function0<Unit> function0) {
        this.onComplete = function0;
    }

    public final void setStyle(int i2) {
        this.style = i2;
    }

    public final void u() {
        this.v = false;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMBinding().v, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(133L);
        gf8.e(objectAnimatorOfFloat, this, R.id.tag_view_complete_reward_mask_animator);
        postDelayed(new oj1(this, 1), 67L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompletePlayRewardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompletePlayRewardView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ CompletePlayRewardView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
