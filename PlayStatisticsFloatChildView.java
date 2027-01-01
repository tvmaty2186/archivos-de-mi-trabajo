package com.newleaf.app.android.victor.player.statistics;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatChildView;
import com.newleaf.app.android.victor.view.AnimatablePillProgressView;
import defpackage.cd1;
import defpackage.goa;
import defpackage.ht7;
import defpackage.i5;
import defpackage.jg8;
import defpackage.lg;
import defpackage.oh;
import defpackage.pq1;
import defpackage.r32;
import defpackage.vs7;
import defpackage.ws7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatChildView;", "Landroid/widget/FrameLayout;", "", "value", "", "setActive", "(Z)V", "Landroid/graphics/PointF;", "getPendantCenterOnScreen", "()Landroid/graphics/PointF;", "Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatChildView$Shape;", "a", "Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatChildView$Shape;", "getShape", "()Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatChildView$Shape;", "shape", "Lkotlin/Function0;", "b", "Lkotlin/jvm/functions/Function0;", "getOnShapeChanged", "()Lkotlin/jvm/functions/Function0;", "setOnShapeChanged", "(Lkotlin/jvm/functions/Function0;)V", "onShapeChanged", "getStaticOnly", "()Z", "staticOnly", "Shape", "ws7", "oh", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayStatisticsFloatChildView extends FrameLayout {
    public static final /* synthetic */ int s = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Shape shape;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function0 onShapeChanged;
    public final ImageView c;
    public final AnimatablePillProgressView d;
    public final LottieAnimationView e;
    public final ImageView f;
    public final TextView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f2234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ht7 f2235i;
    public boolean j;
    public boolean k;
    public long l;
    public ValueAnimator m;
    public ValueAnimator n;
    public float o;
    public String p;
    public final vs7 q;
    public final vs7 r;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/player/statistics/PlayStatisticsFloatChildView$Shape;", "", "<init>", "(Ljava/lang/String;I)V", "CIRCLE", "EDGE_LONG", "EDGE_SHORT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Shape {
        CIRCLE,
        EDGE_LONG,
        EDGE_SHORT;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [vs7] */
    /* JADX WARN: Type inference failed for: r0v2, types: [vs7] */
    public PlayStatisticsFloatChildView(Context context) {
        super(context);
        context.getClass();
        this.shape = Shape.CIRCLE;
        final int i2 = 0;
        this.q = new Runnable(this) { // from class: vs7
            public final /* synthetic */ PlayStatisticsFloatChildView b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                PlayStatisticsFloatChildView playStatisticsFloatChildView = this.b;
                switch (i3) {
                    case 0:
                        if (playStatisticsFloatChildView.j) {
                            ht7 ht7Var = playStatisticsFloatChildView.f2235i;
                            PlayStatisticsFloatChildView.d(playStatisticsFloatChildView, (ht7Var == null || !ht7Var.f) ? PlayStatisticsFloatChildView.Shape.EDGE_SHORT : PlayStatisticsFloatChildView.Shape.EDGE_LONG, 6);
                        }
                        break;
                    default:
                        if (playStatisticsFloatChildView.j) {
                            PlayStatisticsFloatChildView.d(playStatisticsFloatChildView, PlayStatisticsFloatChildView.Shape.EDGE_SHORT, 6);
                        }
                        break;
                }
            }
        };
        final int i3 = 1;
        this.r = new Runnable(this) { // from class: vs7
            public final /* synthetic */ PlayStatisticsFloatChildView b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                PlayStatisticsFloatChildView playStatisticsFloatChildView = this.b;
                switch (i4) {
                    case 0:
                        if (playStatisticsFloatChildView.j) {
                            ht7 ht7Var = playStatisticsFloatChildView.f2235i;
                            PlayStatisticsFloatChildView.d(playStatisticsFloatChildView, (ht7Var == null || !ht7Var.f) ? PlayStatisticsFloatChildView.Shape.EDGE_SHORT : PlayStatisticsFloatChildView.Shape.EDGE_LONG, 6);
                        }
                        break;
                    default:
                        if (playStatisticsFloatChildView.j) {
                            PlayStatisticsFloatChildView.d(playStatisticsFloatChildView, PlayStatisticsFloatChildView.Shape.EDGE_SHORT, 6);
                        }
                        break;
                }
            }
        };
        setClipChildren(false);
        setClipToPadding(false);
        LayoutInflater.from(context).inflate(R.layout.view_play_statistics_float_child, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.statistics_edge_background);
        viewFindViewById.getClass();
        ImageView imageView = (ImageView) viewFindViewById;
        this.c = imageView;
        Drawable drawable = imageView.getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable != null) {
            imageView.setImageDrawable(new ws7(bitmapDrawable));
        }
        View viewFindViewById2 = findViewById(R.id.statistics_progress);
        viewFindViewById2.getClass();
        AnimatablePillProgressView animatablePillProgressView = (AnimatablePillProgressView) viewFindViewById2;
        this.d = animatablePillProgressView;
        View viewFindViewById3 = findViewById(R.id.statistics_animation);
        viewFindViewById3.getClass();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById3;
        this.e = lottieAnimationView;
        View viewFindViewById4 = findViewById(R.id.statistics_static);
        viewFindViewById4.getClass();
        this.f = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.statistics_circle_claim);
        viewFindViewById5.getClass();
        TextView textView = (TextView) viewFindViewById5;
        this.g = textView;
        View viewFindViewById6 = findViewById(R.id.statistics_edge_claim);
        viewFindViewById6.getClass();
        this.f2234h = (TextView) viewFindViewById6;
        textView.setTextColor(pq1.getColor(context, R.color.play_statistics_claim_text));
        textView.setBackground(new oh(4));
        animatablePillProgressView.setStatisticsShape(true);
        lottieAnimationView.c(new i5(this, 14));
    }

    public static void d(final PlayStatisticsFloatChildView playStatisticsFloatChildView, Shape shape, int i2) {
        char c;
        int i3;
        boolean z = (i2 & 2) != 0;
        long j = (i2 & 4) != 0 ? 300L : 10L;
        AnimatablePillProgressView animatablePillProgressView = playStatisticsFloatChildView.d;
        vs7 vs7Var = playStatisticsFloatChildView.r;
        playStatisticsFloatChildView.removeCallbacks(vs7Var);
        ValueAnimator valueAnimator = playStatisticsFloatChildView.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = animatablePillProgressView.f2332h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = animatablePillProgressView.f2333i;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        Shape shape2 = playStatisticsFloatChildView.shape;
        playStatisticsFloatChildView.shape = shape;
        Shape shape3 = Shape.CIRCLE;
        animatablePillProgressView.setStatisticsShape(shape == shape3);
        ImageView imageView = playStatisticsFloatChildView.c;
        Shape shape4 = Shape.EDGE_LONG;
        imageView.setVisibility(shape == shape4 ? 0 : 8);
        animatablePillProgressView.setVisibility(shape == shape4 ? 4 : 0);
        final int iE = goa.e(shape == shape3 ? 48 : shape == shape4 ? 92 : 32);
        final int iE2 = goa.e(shape == shape3 ? 48 : 32);
        int i4 = animatablePillProgressView.getLayoutParams().width;
        Integer numValueOf = Integer.valueOf(i4);
        if (i4 <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : goa.e(48.0f);
        int i5 = animatablePillProgressView.getLayoutParams().height;
        Integer numValueOf2 = i5 > 0 ? Integer.valueOf(i5) : null;
        final int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : goa.e(48.0f);
        if (!z || playStatisticsFloatChildView.getStaticOnly()) {
            c = 0;
            i3 = 2;
            playStatisticsFloatChildView.b(iE, iE2);
        } else {
            c = 0;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(j);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            i3 = 2;
            final int i6 = iIntValue;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: us7
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator4) {
                    int i7 = PlayStatisticsFloatChildView.s;
                    float fFloatValue = ((Float) ij6.g(valueAnimator4)).floatValue();
                    int i8 = i6;
                    int i9 = (int) (((iE - i8) * fFloatValue) + i8);
                    int i10 = iIntValue2;
                    this.a.b(i9, (int) (((iE2 - i10) * fFloatValue) + i10));
                }
            });
            valueAnimatorOfFloat.start();
            playStatisticsFloatChildView.m = valueAnimatorOfFloat;
        }
        if (z && !playStatisticsFloatChildView.getStaticOnly() && shape2 != shape) {
            float f = shape == shape3 ? 0.6363636f : shape2 == shape3 ? 1.5714285f : 1.0f;
            LottieAnimationView lottieAnimationView = playStatisticsFloatChildView.e;
            ImageView imageView2 = playStatisticsFloatChildView.f;
            View[] viewArr = new View[i3];
            viewArr[c] = lottieAnimationView;
            viewArr[1] = imageView2;
            for (View view : cd1.i(viewArr)) {
                view.animate().cancel();
                view.setScaleX(f);
                view.setScaleY(f);
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(shape == Shape.CIRCLE ? 100L : 300L).start();
            }
        }
        playStatisticsFloatChildView.g();
        if (shape == Shape.EDGE_LONG && playStatisticsFloatChildView.j) {
            playStatisticsFloatChildView.removeCallbacks(vs7Var);
            playStatisticsFloatChildView.postDelayed(vs7Var, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        Function0 function0 = playStatisticsFloatChildView.onShapeChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final boolean getStaticOnly() {
        if (r32.z().booleanValue()) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled();
    }

    public final void a(float f) {
        this.o = f;
        if (f < 0.0f) {
            f += 100.0f;
        }
        this.d.setProgress(f);
    }

    public final void b(int i2, int i3) {
        boolean z = this.shape == Shape.CIRCLE;
        int iE = z ? goa.e(6.0f) : 0;
        int iE2 = z ? goa.e(12.0f) : 0;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(i2, i3);
        }
        layoutParams.width = (iE * 2) + i2;
        layoutParams.height = iE2 + i3;
        setLayoutParams(layoutParams);
        AnimatablePillProgressView animatablePillProgressView = this.d;
        ViewGroup.LayoutParams layoutParams2 = animatablePillProgressView.getLayoutParams();
        layoutParams2.getClass();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
        layoutParams3.width = i2;
        layoutParams3.height = i3;
        layoutParams3.leftMargin = iE;
        animatablePillProgressView.setLayoutParams(layoutParams3);
        TextView textView = this.g;
        ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
        layoutParams4.getClass();
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
        layoutParams5.leftMargin = 0;
        textView.setLayoutParams(layoutParams5);
        int iE3 = goa.e(z ? 88 : 56);
        int iE4 = this.shape == Shape.EDGE_SHORT ? goa.e(2.0f) : 0;
        for (View view : cd1.i(this.e, this.f)) {
            ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
            layoutParams6.getClass();
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) layoutParams6;
            layoutParams7.width = iE3;
            layoutParams7.height = iE3;
            layoutParams7.leftMargin = z ? goa.e(-14.0f) : (i2 - goa.e(44.0f)) + iE4;
            layoutParams7.topMargin = goa.e(z ? -20.0f : -12.0f);
            view.setLayoutParams(layoutParams7);
        }
        Function0 function0 = this.onShapeChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void c() {
        removeCallbacks(this.q);
        removeCallbacks(this.r);
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.n;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        AnimatablePillProgressView animatablePillProgressView = this.d;
        ValueAnimator valueAnimator3 = animatablePillProgressView.f2332h;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = animatablePillProgressView.f2333i;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        this.k = false;
        LottieAnimationView lottieAnimationView = this.e;
        lottieAnimationView.d();
        for (View view : cd1.i(lottieAnimationView, this.f)) {
            view.animate().cancel();
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7  */
    public final void e(ht7 ht7Var) {
        ValueAnimator valueAnimator;
        ht7Var.getClass();
        long j = ht7Var.g;
        ht7 ht7Var2 = this.f2235i;
        boolean z = (ht7Var2 != null && ht7Var2.a.equals(ht7Var.a) && ht7Var2.b == ht7Var.b && Intrinsics.b(ht7Var2.c, ht7Var.c)) ? false : true;
        if (z) {
            c();
            Shape shape = Shape.CIRCLE;
            this.shape = shape;
            this.l = j;
            this.f2235i = ht7Var;
            d(this, shape, 4);
            if (this.j) {
                vs7 vs7Var = this.q;
                removeCallbacks(vs7Var);
                postDelayed(vs7Var, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        } else {
            this.f2235i = ht7Var;
        }
        boolean z2 = ht7Var.f;
        float fC = z2 ? 100.0f : jg8.c(ht7Var.e, 0.0f, 100.0f);
        long j2 = j - (ht7Var2 != null ? ht7Var2.g : j);
        boolean z3 = j2 == 1 && ht7Var2 != null && fC < ht7Var2.e;
        if (ht7Var2 == null || z || !this.j || getStaticOnly() || z2 || ht7Var2.d != ht7Var.d || ht7Var2.f || !(j2 == 0 || z3)) {
            valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            a(fC);
        } else {
            float f = ht7Var2.e;
            if (f > fC && !z3) {
                valueAnimator = this.n;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                a(fC);
            } else if (j2 != 0 || !Intrinsics.a(fC, Float.valueOf(f))) {
                ValueAnimator valueAnimator2 = this.n;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                float f2 = this.o;
                if (z3) {
                    f2 -= 100.0f;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, fC);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new lg(this, 13));
                valueAnimatorOfFloat.start();
                this.n = valueAnimatorOfFloat;
            }
        }
        if (this.j && !z && z2 && ((ht7Var2 == null || !ht7Var2.f) && this.shape != Shape.CIRCLE)) {
            d(this, Shape.EDGE_LONG, 6);
        }
        g();
        boolean z4 = j > this.l;
        this.l = j;
        if (!this.j || !z4 || z || getStaticOnly()) {
            if (this.k) {
                return;
            }
            f();
            return;
        }
        this.k = false;
        LottieAnimationView lottieAnimationView = this.e;
        lottieAnimationView.d();
        if (!Intrinsics.b(this.p, "play_statistics_reward.json")) {
            this.p = "play_statistics_reward.json";
            lottieAnimationView.setAnimation("play_statistics_reward.json");
        }
        lottieAnimationView.setRepeatCount(0);
        lottieAnimationView.setProgress(0.0f);
        this.k = true;
        lottieAnimationView.i();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0011  */
    public final void f() {
        boolean z;
        if (this.j) {
            ht7 ht7Var = this.f2235i;
            if (ht7Var != null) {
                z = ht7Var.f;
            }
            int i2 = !getStaticOnly() ? 0 : 8;
            LottieAnimationView lottieAnimationView = this.e;
            lottieAnimationView.setVisibility(i2);
            int i3 = getStaticOnly() ? 0 : 8;
            ImageView imageView = this.f;
            imageView.setVisibility(i3);
            if (getStaticOnly()) {
                lottieAnimationView.d();
                imageView.setImageResource(z ? R.drawable.play_statistics_completed : R.drawable.play_statistics_doing);
                return;
            }
            String str = z ? "play_statistics_reward.json" : "play_statistics_doing.json";
            if (!Intrinsics.b(this.p, str)) {
                this.p = str;
                lottieAnimationView.setAnimation(str);
            }
            if (z) {
                lottieAnimationView.d();
                lottieAnimationView.setProgress(1.0f);
            } else {
                if (lottieAnimationView.e.j()) {
                    return;
                }
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.i();
            }
        }
    }

    public final void g() {
        ht7 ht7Var = this.f2235i;
        this.g.setVisibility(ht7Var != null && ht7Var.f && this.shape == Shape.CIRCLE ? 0 : 8);
        ht7 ht7Var2 = this.f2235i;
        this.f2234h.setVisibility(ht7Var2 != null && ht7Var2.f && this.shape == Shape.EDGE_LONG ? 0 : 8);
    }

    @Nullable
    public final Function0<Unit> getOnShapeChanged() {
        return this.onShapeChanged;
    }

    @NotNull
    public final PointF getPendantCenterOnScreen() {
        int[] iArr = new int[2];
        AnimatablePillProgressView animatablePillProgressView = this.d;
        animatablePillProgressView.getLocationOnScreen(iArr);
        return new PointF((animatablePillProgressView.getWidth() / 2.0f) + iArr[0], (animatablePillProgressView.getHeight() / 2.0f) + iArr[1]);
    }

    @NotNull
    public final Shape getShape() {
        return this.shape;
    }

    public final void setActive(boolean value) {
        if (this.j == value) {
            return;
        }
        this.j = value;
        if (!value) {
            c();
            return;
        }
        ht7 ht7Var = this.f2235i;
        this.l = ht7Var != null ? ht7Var.g : 0L;
        if (ht7Var != null) {
            a(ht7Var.f ? 100.0f : jg8.c(ht7Var.e, 0.0f, 100.0f));
        }
        d(this, Shape.CIRCLE, 4);
        f();
        vs7 vs7Var = this.q;
        removeCallbacks(vs7Var);
        postDelayed(vs7Var, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public final void setOnShapeChanged(@Nullable Function0<Unit> function0) {
        this.onShapeChanged = function0;
    }
}
