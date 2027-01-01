package com.crazymaple.reelshort.comic.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.newleaf.app.android.victor.R;
import defpackage.dt;
import defpackage.gf8;
import defpackage.goa;
import defpackage.jo5;
import defpackage.lo5;
import defpackage.vf1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR*\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010(\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%¨\u0006*"}, d2 = {"Lcom/crazymaple/reelshort/comic/view/ComicImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/airbnb/lottie/LottieAnimationView;", "getLoadingView", "()Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/view/View;", "getFailView", "()Landroid/view/View;", "Landroid/widget/LinearLayout;", "getFailContentView", "()Landroid/widget/LinearLayout;", "Ljo5;", "e", "Lkotlin/Lazy;", "getLoadFailViewBinding", "()Ljo5;", "loadFailViewBinding", "Llo5;", "f", "getLoadFailViewSmallBinding", "()Llo5;", "loadFailViewSmallBinding", "", "value", "h", "Z", "getShowLoading", "()Z", "setShowLoading", "(Z)V", "showLoading", "i", "isFail", "setFail", "module_comic"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicImageView extends AppCompatImageView {
    public static final /* synthetic */ int j = 0;
    public final GestureDetector a;
    public final RectF b;
    public final Matrix c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy loadFailViewBinding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy loadFailViewSmallBinding;
    public ValueAnimator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean showLoading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public boolean isFail;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicImageView(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new RectF();
        final int i3 = 0;
        this.loadFailViewBinding = a.b(new Function0() { // from class: uf1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                ComicImageView comicImageView = this;
                Context context2 = context;
                switch (i4) {
                    case 0:
                        int i5 = ComicImageView.j;
                        View viewInflate = View.inflate(context2, R.layout.layout_comic_item_load_fail_view, null);
                        if (viewInflate == null) {
                            return null;
                        }
                        ComicImageView.c(comicImageView.getLayoutDirection(), viewInflate);
                        w7b w7bVarA = z02.a(viewInflate);
                        if (w7bVarA instanceof jo5) {
                            return (jo5) w7bVarA;
                        }
                        return null;
                    default:
                        int i6 = ComicImageView.j;
                        View viewInflate2 = View.inflate(context2, R.layout.layout_comic_item_load_fail_view_small, null);
                        if (viewInflate2 == null) {
                            return null;
                        }
                        ComicImageView.c(comicImageView.getLayoutDirection(), viewInflate2);
                        w7b w7bVarA2 = z02.a(viewInflate2);
                        if (w7bVarA2 instanceof lo5) {
                            return (lo5) w7bVarA2;
                        }
                        return null;
                }
            }
        });
        final int i4 = 1;
        this.loadFailViewSmallBinding = a.b(new Function0() { // from class: uf1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                ComicImageView comicImageView = this;
                Context context2 = context;
                switch (i5) {
                    case 0:
                        int i6 = ComicImageView.j;
                        View viewInflate = View.inflate(context2, R.layout.layout_comic_item_load_fail_view, null);
                        if (viewInflate == null) {
                            return null;
                        }
                        ComicImageView.c(comicImageView.getLayoutDirection(), viewInflate);
                        w7b w7bVarA = z02.a(viewInflate);
                        if (w7bVarA instanceof jo5) {
                            return (jo5) w7bVarA;
                        }
                        return null;
                    default:
                        int i7 = ComicImageView.j;
                        View viewInflate2 = View.inflate(context2, R.layout.layout_comic_item_load_fail_view_small, null);
                        if (viewInflate2 == null) {
                            return null;
                        }
                        ComicImageView.c(comicImageView.getLayoutDirection(), viewInflate2);
                        w7b w7bVarA2 = z02.a(viewInflate2);
                        if (w7bVarA2 instanceof lo5) {
                            return (lo5) w7bVarA2;
                        }
                        return null;
                }
            }
        });
        this.a = new GestureDetector(context, new vf1(this));
    }

    public static void c(int i2, View view) {
        if (view.getLayoutDirection() != i2) {
            view.setLayoutDirection(i2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    childAt.getClass();
                    c(i2, childAt);
                }
            }
        }
    }

    private final LinearLayout getFailContentView() {
        if (d()) {
            lo5 loadFailViewSmallBinding = getLoadFailViewSmallBinding();
            if (loadFailViewSmallBinding != null) {
                return loadFailViewSmallBinding.q;
            }
            return null;
        }
        jo5 loadFailViewBinding = getLoadFailViewBinding();
        if (loadFailViewBinding != null) {
            return loadFailViewBinding.r;
        }
        return null;
    }

    private final View getFailView() {
        if (d()) {
            lo5 loadFailViewSmallBinding = getLoadFailViewSmallBinding();
            if (loadFailViewSmallBinding != null) {
                return loadFailViewSmallBinding.d;
            }
            return null;
        }
        jo5 loadFailViewBinding = getLoadFailViewBinding();
        if (loadFailViewBinding != null) {
            return loadFailViewBinding.d;
        }
        return null;
    }

    private final jo5 getLoadFailViewBinding() {
        return (jo5) this.loadFailViewBinding.getValue();
    }

    private final lo5 getLoadFailViewSmallBinding() {
        return (lo5) this.loadFailViewSmallBinding.getValue();
    }

    private final LottieAnimationView getLoadingView() {
        if (d()) {
            lo5 loadFailViewSmallBinding = getLoadFailViewSmallBinding();
            if (loadFailViewSmallBinding != null) {
                return loadFailViewSmallBinding.r;
            }
            return null;
        }
        jo5 loadFailViewBinding = getLoadFailViewBinding();
        if (loadFailViewBinding != null) {
            return loadFailViewBinding.s;
        }
        return null;
    }

    public final boolean d() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        return layoutParams == null || layoutParams.height <= goa.e(240.0f);
    }

    public final void e() {
        if (this.g != null) {
            return;
        }
        LottieAnimationView loadingView = getLoadingView();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.removeAllUpdateListeners();
        valueAnimatorOfFloat.addUpdateListener(new dt(1, loadingView, this));
        gf8.f(valueAnimatorOfFloat, null, 3);
        this.g = valueAnimatorOfFloat;
    }

    public final boolean getShowLoading() {
        return this.showLoading;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.showLoading || this.isFail) {
            return;
        }
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.g = null;
    }

    @Override // android.view.View
    public final void onDrawForeground(Canvas canvas) {
        LinearLayout failContentView;
        LottieAnimationView loadingView;
        Matrix matrix = this.c;
        canvas.getClass();
        super.onDrawForeground(canvas);
        View failView = getFailView();
        if (failView == null || (failContentView = getFailContentView()) == null || (loadingView = getLoadingView()) == null) {
            return;
        }
        if (failContentView.getVisibility() == 0 || loadingView.getVisibility() == 0) {
            int iSave = canvas.save();
            try {
                float width = canvas.getWidth() / getMeasuredWidth();
                float height = canvas.getHeight() / getMeasuredHeight();
                canvas.scale(width, height, 0.0f, 0.0f);
                matrix.setScale(width, height, 0.0f, 0.0f);
                failView.draw(canvas);
                matrix.mapRect(this.b, this.d);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        View failView = getFailView();
        if (failView != null) {
            failView.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
        }
        View failView2 = getFailView();
        if (failView2 != null) {
            failView2.layout(i2, i3, i4, i5);
        }
        boolean zD = d();
        RectF rectF = this.d;
        if (zD) {
            lo5 loadFailViewSmallBinding = getLoadFailViewSmallBinding();
            if (loadFailViewSmallBinding != null) {
                LinearLayout linearLayout = loadFailViewSmallBinding.q;
                rectF.set(linearLayout.getLeft(), linearLayout.getTop(), linearLayout.getRight(), linearLayout.getBottom());
                return;
            }
            return;
        }
        jo5 loadFailViewBinding = getLoadFailViewBinding();
        if (loadFailViewBinding != null) {
            AppCompatTextView appCompatTextView = loadFailViewBinding.q;
            LinearLayout linearLayout2 = loadFailViewBinding.r;
            rectF.set(linearLayout2.getLeft() + appCompatTextView.getLeft(), linearLayout2.getTop() + appCompatTextView.getTop(), linearLayout2.getLeft() + appCompatTextView.getRight(), linearLayout2.getTop() + appCompatTextView.getBottom());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onRtlPropertiesChanged(int i2) {
        super.onRtlPropertiesChanged(i2);
        View failView = getFailView();
        if (failView != null) {
            c(i2, failView);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return this.a.onTouchEvent(motionEvent);
    }

    public final void setFail(boolean z) {
        LinearLayout failContentView = getFailContentView();
        if (failContentView != null) {
            failContentView.setVisibility(z ? 0 : 8);
        }
        this.isFail = z;
        requestLayout();
        postInvalidate();
    }

    public final void setShowLoading(boolean z) {
        LottieAnimationView loadingView = getLoadingView();
        if (loadingView != null) {
            loadingView.setVisibility(z ? 0 : 8);
        }
        if (z) {
            e();
        } else {
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.g;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.g = null;
        }
        this.showLoading = z;
        requestLayout();
        postInvalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComicImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComicImageView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ComicImageView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
