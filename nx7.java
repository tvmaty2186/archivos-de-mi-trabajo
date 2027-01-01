package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;
import io.bidmachine.media3.ui.PlayerControlView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nx7 {
    public final Runnable A;
    public final Runnable B;
    public final Runnable C;
    public final View.OnLayoutChangeListener D;
    public final /* synthetic */ int a;
    public final View b;
    public final ViewGroup c;
    public final ViewGroup d;
    public final ViewGroup e;
    public final ViewGroup f;
    public final ViewGroup g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewGroup f3764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewGroup f3765i;
    public final View j;
    public final View k;
    public final AnimatorSet l;
    public final AnimatorSet m;
    public final AnimatorSet n;
    public final AnimatorSet o;
    public final AnimatorSet p;
    public final ValueAnimator q;
    public final ValueAnimator r;
    public final ArrayList s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final FrameLayout x;
    public final Runnable y;
    public final Runnable z;

    public nx7(StyledPlayerControlView styledPlayerControlView) {
        final int i2 = 1;
        this.a = 1;
        this.x = styledPlayerControlView;
        final int i3 = 0;
        this.y = new c0a(this, 0);
        final int i4 = 3;
        this.z = new c0a(this, 3);
        int i5 = 4;
        this.A = new c0a(this, 4);
        this.B = new c0a(this, 5);
        this.C = new c0a(this, 6);
        this.D = new m01(this, 7);
        this.w = true;
        this.t = 0;
        this.s = new ArrayList();
        this.b = styledPlayerControlView.findViewById(R.id.exo_controls_background);
        this.c = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_center_controls);
        this.e = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_bottom_bar);
        this.d = viewGroup;
        this.f3765i = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_time);
        View viewFindViewById = styledPlayerControlView.findViewById(R.id.exo_progress);
        this.j = viewFindViewById;
        this.f = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_basic_controls);
        this.g = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_extra_controls);
        this.f3764h = (ViewGroup) styledPlayerControlView.findViewById(R.id.exo_extra_controls_scroll_view);
        View viewFindViewById2 = styledPlayerControlView.findViewById(R.id.exo_overflow_show);
        this.k = viewFindViewById2;
        View viewFindViewById3 = styledPlayerControlView.findViewById(R.id.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new sz9(this, i5));
            viewFindViewById3.setOnClickListener(new sz9(this, i5));
        }
        final int i6 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: d0a
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i4;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat.addListener(new e0a(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: d0a
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i3;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat2.addListener(new e0a(this, 1));
        Resources resources = styledPlayerControlView.getResources();
        float dimension = resources.getDimension(R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new f0a(this, styledPlayerControlView, i3));
        animatorSet.play(valueAnimatorOfFloat).with(f(viewFindViewById, 0.0f, dimension)).with(f(viewGroup, 0.0f, dimension));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new f0a(this, styledPlayerControlView, i2));
        animatorSet2.play(f(viewFindViewById, dimension, dimension2)).with(f(viewGroup, dimension, dimension2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new f0a(this, styledPlayerControlView, i6));
        animatorSet3.play(valueAnimatorOfFloat).with(f(viewFindViewById, 0.0f, dimension2)).with(f(viewGroup, 0.0f, dimension2));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new e0a(this, 2));
        animatorSet4.play(valueAnimatorOfFloat2).with(f(viewFindViewById, dimension, 0.0f)).with(f(viewGroup, dimension, 0.0f));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new e0a(this, 3));
        animatorSet5.play(valueAnimatorOfFloat2).with(f(viewFindViewById, dimension2, 0.0f)).with(f(viewGroup, dimension2, 0.0f));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: d0a
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i2;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat3.addListener(new e0a(this, 4));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: d0a
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i6;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat4.addListener(new e0a(this, 5));
    }

    public static int c(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + width;
    }

    public static int d(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + width;
    }

    public static ObjectAnimator e(View view, float f, float f2) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    public static ObjectAnimator f(View view, float f, float f2) {
        return ObjectAnimator.ofFloat(view, "translationY", f, f2);
    }

    public static boolean l(View view) {
        int id = view.getId();
        return id == R.id.exo_bottom_bar || id == R.id.exo_prev || id == R.id.exo_next || id == R.id.exo_rew || id == R.id.exo_rew_with_amount || id == R.id.exo_ffwd || id == R.id.exo_ffwd_with_amount;
    }

    public static boolean m(View view) {
        int id = view.getId();
        return id == R.id.exo_bottom_bar || id == R.id.exo_prev || id == R.id.exo_next || id == R.id.exo_rew || id == R.id.exo_rew_with_amount || id == R.id.exo_ffwd || id == R.id.exo_ffwd_with_amount;
    }

    public final void a(float f) {
        int i2 = this.a;
        ViewGroup viewGroup = this.f;
        ViewGroup viewGroup2 = this.f3765i;
        ViewGroup viewGroup3 = this.f3764h;
        switch (i2) {
            case 0:
                if (viewGroup3 != null) {
                    viewGroup3.setTranslationX((int) ((1.0f - f) * viewGroup3.getWidth()));
                }
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(1.0f - f);
                }
                if (viewGroup != null) {
                    viewGroup.setAlpha(1.0f - f);
                }
                break;
            default:
                if (viewGroup3 != null) {
                    viewGroup3.setTranslationX((int) ((1.0f - f) * viewGroup3.getWidth()));
                }
                if (viewGroup2 != null) {
                    viewGroup2.setAlpha(1.0f - f);
                }
                if (viewGroup != null) {
                    viewGroup.setAlpha(1.0f - f);
                }
                break;
        }
    }

    public final boolean b(View view) {
        int i2 = this.a;
        ArrayList arrayList = this.s;
        switch (i2) {
            case 0:
                return view != null && arrayList.contains(view);
            default:
                return view != null && arrayList.contains(view);
        }
    }

    public final void g(Runnable runnable, long j) {
        int i2 = this.a;
        FrameLayout frameLayout = this.x;
        switch (i2) {
            case 0:
                if (j >= 0) {
                    ((PlayerControlView) frameLayout).postDelayed(runnable, j);
                }
                break;
            default:
                if (j >= 0) {
                    ((StyledPlayerControlView) frameLayout).postDelayed(runnable, j);
                }
                break;
        }
    }

    public final void h() {
        int i2 = this.a;
        Runnable runnable = this.A;
        Runnable runnable2 = this.B;
        Runnable runnable3 = this.z;
        Runnable runnable4 = this.C;
        FrameLayout frameLayout = this.x;
        switch (i2) {
            case 0:
                PlayerControlView playerControlView = (PlayerControlView) frameLayout;
                playerControlView.removeCallbacks((jx7) runnable4);
                playerControlView.removeCallbacks((jx7) runnable3);
                playerControlView.removeCallbacks((jx7) runnable2);
                playerControlView.removeCallbacks((jx7) runnable);
                break;
            default:
                StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) frameLayout;
                styledPlayerControlView.removeCallbacks((c0a) runnable4);
                styledPlayerControlView.removeCallbacks((c0a) runnable3);
                styledPlayerControlView.removeCallbacks((c0a) runnable2);
                styledPlayerControlView.removeCallbacks((c0a) runnable);
                break;
        }
    }

    public final void i() {
        int i2 = this.a;
        Runnable runnable = this.B;
        Runnable runnable2 = this.A;
        Runnable runnable3 = this.C;
        FrameLayout frameLayout = this.x;
        switch (i2) {
            case 0:
                if (this.t != 3) {
                    h();
                    int showTimeoutMs = ((PlayerControlView) frameLayout).getShowTimeoutMs();
                    if (showTimeoutMs > 0) {
                        if (!this.w) {
                            g((jx7) runnable3, showTimeoutMs);
                        } else if (this.t != 1) {
                            g((jx7) runnable, showTimeoutMs);
                        } else {
                            g((jx7) runnable2, 2000L);
                        }
                    }
                    break;
                }
                break;
            default:
                if (this.t != 3) {
                    h();
                    int showTimeoutMs2 = ((StyledPlayerControlView) frameLayout).getShowTimeoutMs();
                    if (showTimeoutMs2 > 0) {
                        if (!this.w) {
                            g((c0a) runnable3, showTimeoutMs2);
                        } else if (this.t != 1) {
                            g((c0a) runnable, showTimeoutMs2);
                        } else {
                            g((c0a) runnable2, 2000L);
                        }
                    }
                    break;
                }
                break;
        }
    }

    public final void j(View view, boolean z) {
        int i2 = this.a;
        ArrayList arrayList = this.s;
        switch (i2) {
            case 0:
                if (view != null) {
                    if (!z) {
                        view.setVisibility(8);
                        arrayList.remove(view);
                    } else {
                        if (this.u && l(view)) {
                            view.setVisibility(4);
                        } else {
                            view.setVisibility(0);
                        }
                        arrayList.add(view);
                    }
                    break;
                }
                break;
            default:
                if (view != null) {
                    if (!z) {
                        view.setVisibility(8);
                        arrayList.remove(view);
                    } else {
                        if (this.u && m(view)) {
                            view.setVisibility(4);
                        } else {
                            view.setVisibility(0);
                        }
                        arrayList.add(view);
                    }
                    break;
                }
                break;
        }
    }

    public final void k(int i2) {
        int i3 = this.a;
        FrameLayout frameLayout = this.x;
        switch (i3) {
            case 0:
                PlayerControlView playerControlView = (PlayerControlView) frameLayout;
                int i4 = this.t;
                this.t = i2;
                if (i2 == 2) {
                    playerControlView.setVisibility(8);
                } else if (i4 == 2) {
                    playerControlView.setVisibility(0);
                }
                if (i4 != i2) {
                    for (ex7 ex7Var : playerControlView.d) {
                        playerControlView.getVisibility();
                        ((ez7) ex7Var).c.l();
                    }
                }
                break;
            default:
                StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) frameLayout;
                int i5 = this.t;
                this.t = i2;
                if (i2 == 2) {
                    styledPlayerControlView.setVisibility(8);
                } else if (i5 == 2) {
                    styledPlayerControlView.setVisibility(0);
                }
                if (i5 != i2) {
                    for (b0a b0aVar : styledPlayerControlView.d) {
                        styledPlayerControlView.getVisibility();
                        ((g0a) b0aVar).c.j();
                    }
                }
                break;
        }
    }

    public final void n() {
        switch (this.a) {
            case 0:
                if (!this.w) {
                    k(0);
                    i();
                } else {
                    int i2 = this.t;
                    if (i2 == 1) {
                        this.o.start();
                    } else if (i2 == 2) {
                        this.p.start();
                    } else if (i2 == 3) {
                        this.v = true;
                    } else if (i2 == 4) {
                    }
                    i();
                }
                break;
            default:
                if (!this.w) {
                    k(0);
                    i();
                } else {
                    int i3 = this.t;
                    if (i3 == 1) {
                        this.o.start();
                    } else if (i3 == 2) {
                        this.p.start();
                    } else if (i3 == 3) {
                        this.v = true;
                    } else if (i3 == 4) {
                    }
                    i();
                }
                break;
        }
    }

    public nx7(PlayerControlView playerControlView) {
        final int i2 = 0;
        this.a = 0;
        this.x = playerControlView;
        this.y = new jx7(this, i2);
        final int i3 = 3;
        this.z = new jx7(this, i3);
        this.A = new jx7(this, 4);
        this.B = new jx7(this, 5);
        this.C = new jx7(this, 6);
        this.D = new m01(this, i3);
        final int i4 = 1;
        this.w = true;
        this.t = 0;
        this.s = new ArrayList();
        this.b = playerControlView.findViewById(R.id.exo_controls_background);
        this.c = (ViewGroup) playerControlView.findViewById(R.id.exo_center_controls);
        this.e = (ViewGroup) playerControlView.findViewById(R.id.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) playerControlView.findViewById(R.id.exo_bottom_bar);
        this.d = viewGroup;
        this.f3765i = (ViewGroup) playerControlView.findViewById(R.id.exo_time);
        View viewFindViewById = playerControlView.findViewById(R.id.exo_progress);
        this.j = viewFindViewById;
        this.f = (ViewGroup) playerControlView.findViewById(R.id.exo_basic_controls);
        this.g = (ViewGroup) playerControlView.findViewById(R.id.exo_extra_controls);
        this.f3764h = (ViewGroup) playerControlView.findViewById(R.id.exo_extra_controls_scroll_view);
        View viewFindViewById2 = playerControlView.findViewById(R.id.exo_overflow_show);
        this.k = viewFindViewById2;
        View viewFindViewById3 = playerControlView.findViewById(R.id.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            int i5 = 21;
            viewFindViewById2.setOnClickListener(new e15(this, i5));
            viewFindViewById3.setOnClickListener(new e15(this, i5));
        }
        final int i6 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx7
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i3;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat.addListener(new lx7(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx7
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i2;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat2.addListener(new lx7(this, 1));
        Resources resources = playerControlView.getResources();
        float dimension = resources.getDimension(R.dimen.exo_styled_bottom_bar_height) - resources.getDimension(R.dimen.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(R.dimen.exo_styled_bottom_bar_height);
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new mx7(this, playerControlView, i2));
        animatorSet.play(valueAnimatorOfFloat).with(e(viewFindViewById, 0.0f, dimension)).with(e(viewGroup, 0.0f, dimension));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.m = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new mx7(this, playerControlView, i4));
        animatorSet2.play(e(viewFindViewById, dimension, dimension2)).with(e(viewGroup, dimension, dimension2));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.n = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new mx7(this, playerControlView, i6));
        animatorSet3.play(valueAnimatorOfFloat).with(e(viewFindViewById, 0.0f, dimension2)).with(e(viewGroup, 0.0f, dimension2));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.o = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new lx7(this, 2));
        animatorSet4.play(valueAnimatorOfFloat2).with(e(viewFindViewById, dimension, 0.0f)).with(e(viewGroup, dimension, 0.0f));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.p = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new lx7(this, 3));
        animatorSet5.play(valueAnimatorOfFloat2).with(e(viewFindViewById, dimension2, 0.0f)).with(e(viewGroup, dimension2, 0.0f));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.q = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx7
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i4;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat3.addListener(new lx7(this, 4));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.r = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx7
            public final /* synthetic */ nx7 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i7 = i6;
                nx7 nx7Var = this.b;
                switch (i7) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view = nx7Var.b;
                        if (view != null) {
                            view.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup2 = nx7Var.c;
                        if (viewGroup2 != null) {
                            viewGroup2.setAlpha(fFloatValue);
                        }
                        ViewGroup viewGroup3 = nx7Var.e;
                        if (viewGroup3 != null) {
                            viewGroup3.setAlpha(fFloatValue);
                        }
                        break;
                    case 1:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    case 2:
                        nx7Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        View view2 = nx7Var.b;
                        if (view2 != null) {
                            view2.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup4 = nx7Var.c;
                        if (viewGroup4 != null) {
                            viewGroup4.setAlpha(fFloatValue2);
                        }
                        ViewGroup viewGroup5 = nx7Var.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setAlpha(fFloatValue2);
                        }
                        break;
                }
            }
        });
        valueAnimatorOfFloat4.addListener(new lx7(this, 5));
    }
}
