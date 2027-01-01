package com.newleaf.app.android.victor.player.ad.view;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardSlideItemView;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.goa;
import defpackage.ij6;
import defpackage.jr0;
import defpackage.of5;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.sy0;
import defpackage.vy8;
import defpackage.w7b;
import defpackage.wy8;
import defpackage.xx1;
import defpackage.xxa;
import defpackage.xy8;
import defpackage.z02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\tB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/player/ad/view/RewardVideoCardSlideItemView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lvy8;", "items", "", "setItems", "(Ljava/util/List;)V", "", "getMaxSequence", "()I", "getItemWidth", "itemWidth", "getItemHeight", "itemHeight", "getItemTopMargin", "itemTopMargin", "getItemHorizontalMargin", "itemHorizontalMargin", "", "getCenterX", "()F", "centerX", "getCenterY", "centerY", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardVideoCardSlideItemView extends View {
    public static final /* synthetic */ int k = 0;
    public final DecelerateInterpolator a;
    public final LinearInterpolator b;
    public final RectF c;
    public AnimatorSet d;
    public int e;
    public sy0 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public vy8 f2174i;
    public of5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardVideoCardSlideItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = new DecelerateInterpolator();
        this.b = new LinearInterpolator();
        this.c = new RectF();
        this.f2173h = new ArrayList();
    }

    public static void a(vy8 vy8Var, RewardVideoCardSlideItemView rewardVideoCardSlideItemView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
        vy8Var.e.setScale(fFloatValue, fFloatValue, rewardVideoCardSlideItemView.getCenterX(), rewardVideoCardSlideItemView.getCenterY());
        rewardVideoCardSlideItemView.postInvalidate();
    }

    public static void b(vy8 vy8Var, RewardVideoCardSlideItemView rewardVideoCardSlideItemView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
        vy8Var.e.setScale(fFloatValue, fFloatValue, rewardVideoCardSlideItemView.getCenterX(), rewardVideoCardSlideItemView.getCenterY());
        rewardVideoCardSlideItemView.postInvalidate();
    }

    public static void c(vy8 vy8Var, RewardVideoCardSlideItemView rewardVideoCardSlideItemView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
        vy8Var.e.setScale(fFloatValue, fFloatValue, rewardVideoCardSlideItemView.getCenterX(), rewardVideoCardSlideItemView.getCenterY());
        rewardVideoCardSlideItemView.postInvalidate();
    }

    public static void d(vy8 vy8Var, RewardVideoCardSlideItemView rewardVideoCardSlideItemView, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
        vy8Var.e.setScale(fFloatValue, fFloatValue, rewardVideoCardSlideItemView.getCenterX(), rewardVideoCardSlideItemView.getCenterY());
        rewardVideoCardSlideItemView.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getCenterX() {
        return this.c.centerX();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getCenterY() {
        return this.c.centerY();
    }

    private final int getItemHeight() {
        return -2;
    }

    private final int getItemHorizontalMargin() {
        return goa.e(16.0f);
    }

    private final int getItemTopMargin() {
        return goa.e(35.0f);
    }

    private final int getItemWidth() {
        return -1;
    }

    private final int getMaxSequence() {
        ArrayList arrayList = this.f2173h;
        if (arrayList.size() <= 1) {
            return 0;
        }
        return arrayList.size() == 2 ? 1 : 2;
    }

    public static float i(int i2) {
        if (i2 == 0) {
            return 1.0f;
        }
        if (i2 != 1) {
            return i2 != 2 ? 0.7f : 0.8f;
        }
        return 0.9f;
    }

    public static void j(View view, float f) {
        view.setAlpha(f);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                childAt.getClass();
                j(childAt, f);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Object obj;
        View view;
        View view2;
        canvas.getClass();
        super.draw(canvas);
        vy8 vy8Var = this.f2174i;
        if (vy8Var != null) {
            Matrix matrix = vy8Var.e;
            int iSave = canvas.save();
            canvas.concat(matrix);
            try {
                of5 of5Var = vy8Var.d;
                if (of5Var != null && (view2 = of5Var.d) != null) {
                    view2.draw(canvas);
                }
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
        for (int maxSequence = getMaxSequence(); -1 < maxSequence; maxSequence--) {
            ArrayList arrayList = this.f2173h;
            int size = arrayList.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i2);
                    i2++;
                }
            } while (((vy8) obj).f != maxSequence);
            vy8 vy8Var2 = (vy8) obj;
            if (vy8Var2 != null) {
                Matrix matrix2 = vy8Var2.e;
                int iSave2 = canvas.save();
                canvas.concat(matrix2);
                try {
                    of5 of5Var2 = vy8Var2.d;
                    if (of5Var2 != null && (view = of5Var2.d) != null) {
                        view.draw(canvas);
                    }
                    canvas.restoreToCount(iSave2);
                } catch (Throwable th2) {
                    canvas.restoreToCount(iSave2);
                    throw th2;
                }
            }
        }
    }

    public final void g(of5 of5Var) {
        int itemTopMargin = getItemTopMargin();
        int itemHorizontalMargin = getItemHorizontalMargin();
        ViewGroup.LayoutParams layoutParams = of5Var.q.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        FrameLayout.LayoutParams layoutParams3 = layoutParams2 == null ? new FrameLayout.LayoutParams(getItemWidth(), getItemHeight()) : layoutParams2;
        if (layoutParams2 != null && layoutParams3.width == getItemWidth() && layoutParams3.height == getItemHeight() && layoutParams3.topMargin == itemTopMargin && layoutParams3.leftMargin == itemHorizontalMargin && layoutParams3.rightMargin == itemHorizontalMargin && layoutParams3.getMarginStart() == itemHorizontalMargin && layoutParams3.getMarginEnd() == itemHorizontalMargin && layoutParams3.gravity == 49) {
            return;
        }
        layoutParams3.width = getItemWidth();
        layoutParams3.height = getItemHeight();
        layoutParams3.topMargin = itemTopMargin;
        layoutParams3.leftMargin = itemHorizontalMargin;
        layoutParams3.rightMargin = itemHorizontalMargin;
        layoutParams3.setMarginStart(itemHorizontalMargin);
        layoutParams3.setMarginEnd(itemHorizontalMargin);
        layoutParams3.gravity = 49;
        of5Var.q.setLayoutParams(layoutParams3);
    }

    public final of5 h(vy8 vy8Var) {
        View viewInflate = View.inflate(getContext(), R.layout.item_video_card_reward_slide_item, null);
        if (viewInflate != null) {
            jr0.M(getLayoutDirection(), viewInflate);
            w7b w7bVarA = z02.a(viewInflate);
            of5 of5Var = w7bVarA instanceof of5 ? (of5) w7bVarA : null;
            if (of5Var != null) {
                of5Var.v.setText(vy8Var.a);
                xy8.a(of5Var, vy8Var.c);
                of5Var.t.setText(vy8Var.b);
                of5Var.r.setImageResource(xxa.a.n0() ? R.drawable.icon_bonus_16 : R.drawable.icon_coins_16);
                g(of5Var);
                ConstraintLayout constraintLayout = of5Var.q;
                ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#190901"), 0.0f), new qx1(Color.parseColor("#54200A"), 1.0f));
                CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
                constraintLayout.setBackground(new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), goa.e(8.0f), new rx1(cd1.k(new qx1(Color.parseColor("#4DFFCF8C"), 1.0f)), customBackgroundLinearDrawable$Angle), goa.e(1.0f), 0.0f, null, 0.0f, 0.0f, 496));
                return of5Var;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010b  */
    public final void k() {
        Object obj;
        int i2;
        Object obj2;
        final int i3;
        Object obj3;
        int i4;
        Object obj4;
        final vy8 vy8Var;
        ArrayList arrayList = this.f2173h;
        int i5 = 1;
        if (arrayList.size() <= 1 || this.g) {
            return;
        }
        int i6 = this.e;
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        int size = arrayList.size();
        int i7 = 0;
        do {
            if (i7 >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i7);
                i7++;
            }
        } while (((vy8) obj).f != 0);
        final vy8 vy8Var2 = (vy8) obj;
        AnimatorSet animatorSet2 = new AnimatorSet();
        final int i8 = 2;
        DecelerateInterpolator decelerateInterpolator = this.a;
        if (vy8Var2 == null) {
            i2 = 0;
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.1f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
            i2 = 0;
            final int i9 = 3;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    View view;
                    View view2;
                    View view3;
                    int i10 = i9;
                    RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this;
                    vy8 vy8Var3 = vy8Var2;
                    switch (i10) {
                        case 0:
                            RewardVideoCardSlideItemView.a(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 1:
                            int i11 = RewardVideoCardSlideItemView.k;
                            float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var = vy8Var3.d;
                            if (of5Var != null && (view = of5Var.d) != null) {
                                RewardVideoCardSlideItemView.j(view, fFloatValue);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                        case 2:
                            RewardVideoCardSlideItemView.d(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 3:
                            RewardVideoCardSlideItemView.b(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 4:
                            int i12 = RewardVideoCardSlideItemView.k;
                            float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var2 = vy8Var3.d;
                            if (of5Var2 != null && (view2 = of5Var2.d) != null) {
                                RewardVideoCardSlideItemView.j(view2, fFloatValue2);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                        case 5:
                            RewardVideoCardSlideItemView.c(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        default:
                            int i13 = RewardVideoCardSlideItemView.k;
                            float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var3 = vy8Var3.d;
                            if (of5Var3 != null && (view3 = of5Var3.d) != null) {
                                RewardVideoCardSlideItemView.j(view3, fFloatValue3);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.setInterpolator(decelerateInterpolator);
            final int i10 = 4;
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    View view;
                    View view2;
                    View view3;
                    int i11 = i10;
                    RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this;
                    vy8 vy8Var3 = vy8Var2;
                    switch (i11) {
                        case 0:
                            RewardVideoCardSlideItemView.a(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 1:
                            int i12 = RewardVideoCardSlideItemView.k;
                            float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var = vy8Var3.d;
                            if (of5Var != null && (view = of5Var.d) != null) {
                                RewardVideoCardSlideItemView.j(view, fFloatValue);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                        case 2:
                            RewardVideoCardSlideItemView.d(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 3:
                            RewardVideoCardSlideItemView.b(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 4:
                            int i13 = RewardVideoCardSlideItemView.k;
                            float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var2 = vy8Var3.d;
                            if (of5Var2 != null && (view2 = of5Var2.d) != null) {
                                RewardVideoCardSlideItemView.j(view2, fFloatValue2);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                        case 5:
                            RewardVideoCardSlideItemView.c(vy8Var3, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        default:
                            int i14 = RewardVideoCardSlideItemView.k;
                            float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var3 = vy8Var3.d;
                            if (of5Var3 != null && (view3 = of5Var3.d) != null) {
                                RewardVideoCardSlideItemView.j(view3, fFloatValue3);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                    }
                }
            });
            animatorSet2.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        }
        AnimatorSet.Builder builderPlay = animatorSet.play(animatorSet2);
        int size2 = arrayList.size();
        int i11 = i2;
        do {
            if (i11 >= size2) {
                obj2 = null;
                break;
            } else {
                obj2 = arrayList.get(i11);
                i11++;
            }
        } while (((vy8) obj2).f != 1);
        final vy8 vy8Var3 = (vy8) obj2;
        AnimatorSet animatorSet3 = new AnimatorSet();
        LinearInterpolator linearInterpolator = this.b;
        if (vy8Var3 != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.9f, 1.0f);
            valueAnimatorOfFloat3.setDuration(500L);
            valueAnimatorOfFloat3.setInterpolator(linearInterpolator);
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    View view;
                    View view2;
                    View view3;
                    int i12 = i8;
                    RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this;
                    vy8 vy8Var4 = vy8Var3;
                    switch (i12) {
                        case 0:
                            RewardVideoCardSlideItemView.a(vy8Var4, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 1:
                            int i13 = RewardVideoCardSlideItemView.k;
                            float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var = vy8Var4.d;
                            if (of5Var != null && (view = of5Var.d) != null) {
                                RewardVideoCardSlideItemView.j(view, fFloatValue);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                        case 2:
                            RewardVideoCardSlideItemView.d(vy8Var4, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 3:
                            RewardVideoCardSlideItemView.b(vy8Var4, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        case 4:
                            int i14 = RewardVideoCardSlideItemView.k;
                            float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var2 = vy8Var4.d;
                            if (of5Var2 != null && (view2 = of5Var2.d) != null) {
                                RewardVideoCardSlideItemView.j(view2, fFloatValue2);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                        case 5:
                            RewardVideoCardSlideItemView.c(vy8Var4, rewardVideoCardSlideItemView, valueAnimator);
                            break;
                        default:
                            int i15 = RewardVideoCardSlideItemView.k;
                            float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                            of5 of5Var3 = vy8Var4.d;
                            if (of5Var3 != null && (view3 = of5Var3.d) != null) {
                                RewardVideoCardSlideItemView.j(view3, fFloatValue3);
                            }
                            rewardVideoCardSlideItemView.postInvalidate();
                            break;
                    }
                }
            });
            animatorSet3.play(valueAnimatorOfFloat3);
        }
        AnimatorSet.Builder builderWith = builderPlay.with(animatorSet3);
        AnimatorSet animatorSet4 = new AnimatorSet();
        of5 of5Var = this.j;
        if (of5Var == null) {
            i3 = i2;
        } else {
            int size3 = arrayList.size();
            int i12 = i2;
            while (true) {
                if (i12 >= size3) {
                    i4 = i5;
                    obj4 = null;
                    break;
                }
                obj4 = arrayList.get(i12);
                i12++;
                i4 = i5;
                if (((vy8) obj4).f == 0) {
                    break;
                } else {
                    i5 = i4;
                }
            }
            vy8 vy8Var4 = (vy8) obj4;
            if (vy8Var4 != null) {
                String str = vy8Var4.a;
                String str2 = vy8Var4.b;
                String str3 = vy8Var4.c;
                vy8Var = new vy8(str, str2, str3);
                vy8Var.d = of5Var;
                of5Var.v.setText(str);
                of5Var.t.setText(str2);
                xy8.a(of5Var, str3);
            } else {
                vy8Var = null;
            }
            if (vy8Var == null) {
                i3 = i2;
            } else {
                of5 of5Var2 = vy8Var.d;
                if (of5Var2 != null) {
                    of5Var2.r.setImageResource(xxa.a.n0() ? R.drawable.icon_bonus_16 : R.drawable.icon_coins_16);
                }
                this.f2174i = vy8Var;
                int i13 = arrayList.size() == 2 ? i4 : 2;
                float fI = i(i13 + 1);
                float fI2 = i(i13);
                vy8Var.e.setScale(fI, fI, getCenterX(), getCenterY());
                float[] fArr = new float[2];
                fArr[i2] = fI;
                fArr[i4] = fI2;
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fArr);
                valueAnimatorOfFloat4.setDuration(500L);
                valueAnimatorOfFloat4.setInterpolator(linearInterpolator);
                i3 = i2;
                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        View view;
                        View view2;
                        View view3;
                        int i14 = i3;
                        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this;
                        vy8 vy8Var5 = vy8Var;
                        switch (i14) {
                            case 0:
                                RewardVideoCardSlideItemView.a(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 1:
                                int i15 = RewardVideoCardSlideItemView.k;
                                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var3 = vy8Var5.d;
                                if (of5Var3 != null && (view = of5Var3.d) != null) {
                                    RewardVideoCardSlideItemView.j(view, fFloatValue);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 2:
                                RewardVideoCardSlideItemView.d(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 3:
                                RewardVideoCardSlideItemView.b(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 4:
                                int i16 = RewardVideoCardSlideItemView.k;
                                float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var4 = vy8Var5.d;
                                if (of5Var4 != null && (view2 = of5Var4.d) != null) {
                                    RewardVideoCardSlideItemView.j(view2, fFloatValue2);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 5:
                                RewardVideoCardSlideItemView.c(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            default:
                                int i17 = RewardVideoCardSlideItemView.k;
                                float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var5 = vy8Var5.d;
                                if (of5Var5 != null && (view3 = of5Var5.d) != null) {
                                    RewardVideoCardSlideItemView.j(view3, fFloatValue3);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                        }
                    }
                });
                float f = arrayList.size() == 2 ? 1.0f : 0.6f;
                float[] fArr2 = new float[2];
                fArr2[i3] = 0.0f;
                fArr2[i4] = f;
                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(fArr2);
                valueAnimatorOfFloat5.setDuration(250L);
                valueAnimatorOfFloat5.setInterpolator(decelerateInterpolator);
                final int i14 = i4;
                valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        View view;
                        View view2;
                        View view3;
                        int i15 = i14;
                        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this;
                        vy8 vy8Var5 = vy8Var;
                        switch (i15) {
                            case 0:
                                RewardVideoCardSlideItemView.a(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 1:
                                int i16 = RewardVideoCardSlideItemView.k;
                                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var3 = vy8Var5.d;
                                if (of5Var3 != null && (view = of5Var3.d) != null) {
                                    RewardVideoCardSlideItemView.j(view, fFloatValue);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 2:
                                RewardVideoCardSlideItemView.d(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 3:
                                RewardVideoCardSlideItemView.b(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 4:
                                int i17 = RewardVideoCardSlideItemView.k;
                                float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var4 = vy8Var5.d;
                                if (of5Var4 != null && (view2 = of5Var4.d) != null) {
                                    RewardVideoCardSlideItemView.j(view2, fFloatValue2);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 5:
                                RewardVideoCardSlideItemView.c(vy8Var5, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            default:
                                int i18 = RewardVideoCardSlideItemView.k;
                                float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var5 = vy8Var5.d;
                                if (of5Var5 != null && (view3 = of5Var5.d) != null) {
                                    RewardVideoCardSlideItemView.j(view3, fFloatValue3);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                        }
                    }
                });
                animatorSet4.play(valueAnimatorOfFloat4).with(valueAnimatorOfFloat5);
            }
        }
        AnimatorSet.Builder builderWith2 = builderWith.with(animatorSet4);
        if (arrayList.size() > 2) {
            int size4 = arrayList.size();
            int i15 = i3;
            while (true) {
                if (i15 >= size4) {
                    obj3 = null;
                    break;
                }
                Object obj5 = arrayList.get(i15);
                i15++;
                if (((vy8) obj5).f == 2) {
                    obj3 = obj5;
                    break;
                }
            }
            final vy8 vy8Var5 = (vy8) obj3;
            AnimatorSet animatorSet5 = new AnimatorSet();
            if (vy8Var5 != null) {
                ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.8f, 0.9f);
                valueAnimatorOfFloat6.setDuration(500L);
                valueAnimatorOfFloat6.setInterpolator(linearInterpolator);
                final int i16 = 5;
                valueAnimatorOfFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        View view;
                        View view2;
                        View view3;
                        int i17 = i16;
                        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this;
                        vy8 vy8Var6 = vy8Var5;
                        switch (i17) {
                            case 0:
                                RewardVideoCardSlideItemView.a(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 1:
                                int i18 = RewardVideoCardSlideItemView.k;
                                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var3 = vy8Var6.d;
                                if (of5Var3 != null && (view = of5Var3.d) != null) {
                                    RewardVideoCardSlideItemView.j(view, fFloatValue);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 2:
                                RewardVideoCardSlideItemView.d(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 3:
                                RewardVideoCardSlideItemView.b(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 4:
                                int i19 = RewardVideoCardSlideItemView.k;
                                float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var4 = vy8Var6.d;
                                if (of5Var4 != null && (view2 = of5Var4.d) != null) {
                                    RewardVideoCardSlideItemView.j(view2, fFloatValue2);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 5:
                                RewardVideoCardSlideItemView.c(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            default:
                                int i110 = RewardVideoCardSlideItemView.k;
                                float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var5 = vy8Var6.d;
                                if (of5Var5 != null && (view3 = of5Var5.d) != null) {
                                    RewardVideoCardSlideItemView.j(view3, fFloatValue3);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                        }
                    }
                });
                ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.6f, 1.0f);
                valueAnimatorOfFloat7.setDuration(250L);
                valueAnimatorOfFloat7.setInterpolator(decelerateInterpolator);
                final int i17 = 6;
                valueAnimatorOfFloat7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uy8
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        View view;
                        View view2;
                        View view3;
                        int i18 = i17;
                        RewardVideoCardSlideItemView rewardVideoCardSlideItemView = this;
                        vy8 vy8Var6 = vy8Var5;
                        switch (i18) {
                            case 0:
                                RewardVideoCardSlideItemView.a(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 1:
                                int i19 = RewardVideoCardSlideItemView.k;
                                float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var3 = vy8Var6.d;
                                if (of5Var3 != null && (view = of5Var3.d) != null) {
                                    RewardVideoCardSlideItemView.j(view, fFloatValue);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 2:
                                RewardVideoCardSlideItemView.d(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 3:
                                RewardVideoCardSlideItemView.b(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            case 4:
                                int i110 = RewardVideoCardSlideItemView.k;
                                float fFloatValue2 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var4 = vy8Var6.d;
                                if (of5Var4 != null && (view2 = of5Var4.d) != null) {
                                    RewardVideoCardSlideItemView.j(view2, fFloatValue2);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                            case 5:
                                RewardVideoCardSlideItemView.c(vy8Var6, rewardVideoCardSlideItemView, valueAnimator);
                                break;
                            default:
                                int i111 = RewardVideoCardSlideItemView.k;
                                float fFloatValue3 = ((Float) ij6.g(valueAnimator)).floatValue();
                                of5 of5Var5 = vy8Var6.d;
                                if (of5Var5 != null && (view3 = of5Var5.d) != null) {
                                    RewardVideoCardSlideItemView.j(view3, fFloatValue3);
                                }
                                rewardVideoCardSlideItemView.postInvalidate();
                                break;
                        }
                    }
                });
                animatorSet5.play(valueAnimatorOfFloat6).with(valueAnimatorOfFloat7);
            }
            builderWith2.with(animatorSet5);
        }
        animatorSet.addListener(new wy8(i6, this));
        animatorSet.start();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.c.set(i2, i3, i4, i5);
        of5 of5Var = this.j;
        if (of5Var != null) {
            View view = of5Var.d;
            view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            view.layout(i2, i3, i4, i5);
        }
        float centerX = getCenterX();
        float centerY = getCenterY();
        ArrayList arrayList = this.f2173h;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            vy8 vy8Var = (vy8) obj;
            of5 of5Var2 = vy8Var.d;
            if (of5Var2 == null) {
                return;
            }
            View view2 = of5Var2.d;
            view2.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            view2.layout(i2, i3, i4, i5);
            Matrix matrix = vy8Var.e;
            matrix.reset();
            float fI = i(vy8Var.f);
            matrix.setScale(fI, fI, centerX, centerY);
        }
    }

    public final void setItems(@NotNull List<vy8> items) {
        Handler mainHandler;
        items.getClass();
        this.e++;
        sy0 sy0Var = this.f;
        if (sy0Var != null && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
            mainHandler.removeCallbacks(sy0Var);
        }
        this.f = null;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.d = null;
        ArrayList arrayList = this.f2173h;
        arrayList.clear();
        this.f2174i = null;
        this.j = null;
        int i2 = 0;
        for (Object obj : items) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            vy8 vy8Var = (vy8) obj;
            of5 of5VarH = h(vy8Var);
            if (of5VarH == null) {
                return;
            }
            vy8Var.d = of5VarH;
            vy8Var.f = i2;
            i2 = i3;
        }
        vy8 vy8Var2 = (vy8) CollectionsKt.firstOrNull(items);
        if (vy8Var2 != null) {
            vy8 vy8Var3 = items.size() > 1 ? vy8Var2 : null;
            if (vy8Var3 != null) {
                this.j = h(vy8Var3);
            }
        }
        arrayList.addAll(items);
        requestLayout();
        postInvalidate();
        k();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RewardVideoCardSlideItemView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ RewardVideoCardSlideItemView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
