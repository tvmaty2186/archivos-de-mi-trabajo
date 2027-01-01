package com.newleaf.app.android.victor.hall.discover;

import android.animation.FloatArrayEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleEventObserver;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.ContinueBook;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.aa4;
import defpackage.ds5;
import defpackage.goa;
import defpackage.gr1;
import defpackage.ji1;
import defpackage.jr1;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.nr1;
import defpackage.op0;
import defpackage.ow2;
import defpackage.p94;
import defpackage.pa2;
import defpackage.q7b;
import defpackage.qr5;
import defpackage.qt4;
import defpackage.sr5;
import defpackage.u82;
import defpackage.w34;
import defpackage.w7b;
import defpackage.yt9;
import defpackage.z02;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/ContinuousWatchView2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/newleaf/app/android/victor/hall/bean/ContinueBook;", "continueBook", "", "setData", "(Lcom/newleaf/app/android/victor/hall/bean/ContinueBook;)V", "Lkotlin/Function0;", "t", "Lkotlin/jvm/functions/Function0;", "getCloseClick", "()Lkotlin/jvm/functions/Function0;", "setCloseClick", "(Lkotlin/jvm/functions/Function0;)V", "closeClick", "Landroidx/lifecycle/LifecycleEventObserver;", "K", "Lkotlin/Lazy;", "getLifecycleEventObserver", "()Landroidx/lifecycle/LifecycleEventObserver;", "lifecycleEventObserver", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContinuousWatchView2 extends ConstraintLayout {
    public static final /* synthetic */ int M = 0;
    public ValueAnimator A;
    public ValueAnimator B;
    public ValueAnimator C;
    public ValueAnimator D;
    public FrameLayout E;
    public ContinuousWatchFloatView2 F;
    public ds5 G;
    public yt9 H;
    public yt9 I;
    public final nr1 J;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Lazy lifecycleEventObserver;
    public long L;
    public q7b s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Function0 closeClick;
    public ContinueBook u;
    public final DecelerateInterpolator v;
    public final LinearInterpolator w;
    public final FloatArrayEvaluator x;
    public ValueAnimator y;
    public ValueAnimator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinuousWatchView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        w7b w7bVarC = z02.c(LayoutInflater.from(context), R.layout.view_continue_watch_layout, this, true);
        w7bVarC.getClass();
        this.s = (q7b) w7bVarC;
        this.v = new DecelerateInterpolator();
        this.w = new LinearInterpolator();
        this.x = new FloatArrayEvaluator();
        this.J = new nr1(this, context, Looper.getMainLooper());
        this.lifecycleEventObserver = kotlin.a.b(new jr1(this, 1));
    }

    private final LifecycleEventObserver getLifecycleEventObserver() {
        return (LifecycleEventObserver) this.lifecycleEventObserver.getValue();
    }

    public static final StartPlay q(ContinuousWatchView2 continuousWatchView2, ContinueBook continueBook, PlayletEntity playletEntity) {
        String play_info;
        continuousWatchView2.getClass();
        EpisodeEntity curEpisodeEntity = playletEntity.getCurEpisodeEntity();
        if (curEpisodeEntity == null || (play_info = curEpisodeEntity.getPlay_info()) == null || StringsKt.V(play_info)) {
            return null;
        }
        StartPlay startPlay = continueBook.getStartPlay();
        if (startPlay == null) {
            startPlay = new StartPlay(null, null, 0, 0L, null, null, 0, 0, null, null, 0, 0, false, 0.0f, null, 32767, null);
        }
        String book_id = continueBook.getBook_id();
        if (book_id == null) {
            book_id = curEpisodeEntity.getBook_id();
        }
        startPlay.setBook_id(book_id);
        String chapter_id = continueBook.getChapter_id();
        if (chapter_id == null) {
            chapter_id = curEpisodeEntity.getChapter_id();
        }
        startPlay.setChapter_id(chapter_id);
        startPlay.setAdult_content_remind(playletEntity.getAdult_content_remind());
        startPlay.setDuration(curEpisodeEntity.getDuration());
        startPlay.setPlay_info(play_info);
        startPlay.setVideo_type(curEpisodeEntity.getVideo_type());
        startPlay.setScreen_mode(curEpisodeEntity.getScreen_mode());
        startPlay.setNeed_show_pre_roll(curEpisodeEntity.getShowPreRoll());
        startPlay.setAspectRatio(curEpisodeEntity.getAspectRatio());
        startPlay.setVtt_lang(curEpisodeEntity.getVtt_lang());
        return startPlay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setData(ContinueBook continueBook) {
        ContinueBook continueBook2 = this.u;
        int i2 = 1;
        if (!Intrinsics.b(continueBook2 != null ? continueBook2.getBook_id() : null, continueBook.getBook_id())) {
            String book_id = continueBook.getBook_id();
            if (book_id == null) {
                book_id = "";
            }
            String chapter_id = continueBook.getChapter_id();
            String str = chapter_id != null ? chapter_id : "";
            int i3 = aa4.f + 1;
            aa4.f = i3;
            l8c.s(i3, continueBook.getRead_progress(), "show", book_id, str);
        }
        this.u = continueBook;
        goa.n(new gr1(i2, this, continueBook), this.s.s);
        List list = qt4.a;
        ((p94) com.bumptech.glide.a.e(this.s.w)).x(qt4.a(continueBook.getBook_pic(), new ImageProcessOptions(Integer.valueOf(goa.e(49.0f)), null, null, 6, null))).Z().X().W().M(this.s.w);
        this.s.x.setText(continueBook.getBook_title());
        TextView textView = this.s.y;
        textView.getClass();
        w34.P(textView, null);
        TextView textView2 = this.s.y;
        textView2.getClass();
        w34.k(textView2, new op0(continueBook, 19));
        if (this.F == null) {
            goa.n(new jr1(this, 0), this);
            int second = continueBook.getSecond();
            nr1 nr1Var = this.J;
            nr1Var.removeMessages(256);
            if (second == 0) {
                v();
            } else {
                nr1Var.sendEmptyMessageDelayed(256, ((long) second) * 1000);
            }
        }
        ds5 ds5Var = this.G;
        if (ds5Var == null) {
            return;
        }
        yt9 yt9Var = this.I;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        sr5 sr5VarA = androidx.lifecycle.b.a(ds5Var);
        pa2 pa2Var = ow2.a;
        this.I = ki1.C(sr5VarA, u82.b, null, new ContinuousWatchView2$preloadStarPlay$1(this, null), 2);
    }

    @Nullable
    public final Function0<Unit> getCloseClick() {
        return this.closeClick;
    }

    public final void s() {
        setOnClickListener(null);
        setClickable(false);
        ConstraintLayout constraintLayout = this.s.r;
        constraintLayout.getClass();
        constraintLayout.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.s.q.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.width = goa.e(60.0f);
            marginLayoutParams.height = goa.e(78.0f);
            marginLayoutParams.setMarginStart(goa.e(8.0f));
            marginLayoutParams.bottomMargin = goa.e(8.0f);
            this.s.z.setAlpha(1.0f);
            this.s.t.setAlpha(1.0f);
            this.s.v.setAlpha(1.0f);
            this.s.q.setRadius(getContext().getResources().getDimension(R.dimen.v_book_poster_image_radius));
            this.s.q.setLayoutParams(marginLayoutParams);
        }
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.f(this);
        dVar.e(this.s.s.getId(), 7);
        dVar.e(this.s.s.getId(), 4);
        dVar.g(this.s.s.getId(), 6, this.s.q.getId(), 6);
        dVar.g(this.s.s.getId(), 4, 0, 4);
        dVar.s(this.s.s.getId(), 6, goa.e(48.0f));
        dVar.s(this.s.s.getId(), 4, goa.e(74.0f));
        dVar.b(this);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.width = -2;
            marginLayoutParams2.height = -2;
        }
        Context context = getContext();
        context.getClass();
        ContinuousWatchFloatView2 continuousWatchFloatView2 = new ContinuousWatchFloatView2(context, this, new jr1(this, 2));
        this.F = continuousWatchFloatView2;
        FrameLayout frameLayout = this.E;
        if (frameLayout != null) {
            frameLayout.removeView(continuousWatchFloatView2);
        }
        FrameLayout frameLayout2 = this.E;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.F);
        }
        ContinuousWatchFloatView2 continuousWatchFloatView3 = this.F;
        if (continuousWatchFloatView3 != null) {
            continuousWatchFloatView3.bringToFront();
        }
    }

    public final void setCloseClick(@Nullable Function0<Unit> function0) {
        this.closeClick = function0;
    }

    public final void t() {
        String play_info;
        ContinueBook continueBook = this.u;
        if (continueBook == null) {
            return;
        }
        Context context = getContext();
        context.getClass();
        String book_id = continueBook.getBook_id();
        int book_type = continueBook.getBook_type();
        String chapter_id = continueBook.getChapter_id();
        long j = this.L;
        String strJ = ji1.j(-1, 95002, -1);
        StartPlay startPlay = continueBook.getStartPlay();
        StartPlay startPlay2 = continueBook.getStartPlay();
        boolean z = false;
        if (startPlay2 != null && (play_info = startPlay2.getPlay_info()) != null && play_info.length() > 0) {
            z = true;
        }
        com.newleaf.app.android.victor.common.a.f(context, book_id, book_type, chapter_id, Long.valueOf(j), "discover", false, 95002, strJ, startPlay, null, null, null, false, 0, 0, null, null, null, null, null, z, true, 134216000);
        this.L = 0L;
        StartPlay startPlay3 = continueBook.getStartPlay();
        if (startPlay3 != null) {
            startPlay3.setPlay_info("");
        }
        String book_id2 = continueBook.getBook_id();
        if (book_id2 == null) {
            book_id2 = "";
        }
        String chapter_id2 = continueBook.getChapter_id();
        l8c.s(aa4.f, continueBook.getRead_progress(), "click", book_id2, chapter_id2 != null ? chapter_id2 : "");
    }

    public final void u() {
        qr5 lifecycle;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.s.r.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = this.s.v.animate();
        if (viewPropertyAnimatorAnimate2 != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.y;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.y = null;
        ValueAnimator valueAnimator3 = this.z;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.z;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        this.z = null;
        ValueAnimator valueAnimator5 = this.A;
        if (valueAnimator5 != null) {
            valueAnimator5.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator6 = this.A;
        if (valueAnimator6 != null) {
            valueAnimator6.cancel();
        }
        this.A = null;
        ValueAnimator valueAnimator7 = this.B;
        if (valueAnimator7 != null) {
            valueAnimator7.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator8 = this.B;
        if (valueAnimator8 != null) {
            valueAnimator8.cancel();
        }
        ValueAnimator valueAnimator9 = this.C;
        if (valueAnimator9 != null) {
            valueAnimator9.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator10 = this.C;
        if (valueAnimator10 != null) {
            valueAnimator10.cancel();
        }
        this.C = null;
        ValueAnimator valueAnimator11 = this.B;
        if (valueAnimator11 != null) {
            valueAnimator11.removeAllUpdateListeners();
        }
        this.B = null;
        ValueAnimator valueAnimator12 = this.D;
        if (valueAnimator12 != null) {
            valueAnimator12.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator13 = this.D;
        if (valueAnimator13 != null) {
            valueAnimator13.cancel();
        }
        this.D = null;
        this.u = null;
        ds5 ds5Var = this.G;
        if (ds5Var != null && (lifecycle = ds5Var.getLifecycle()) != null) {
            lifecycle.c(getLifecycleEventObserver());
        }
        yt9 yt9Var = this.H;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.H = null;
        yt9 yt9Var2 = this.I;
        if (yt9Var2 != null) {
            yt9Var2.h(null);
        }
        this.I = null;
        this.G = null;
        this.J.removeMessages(256);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        ContinuousWatchFloatView2 continuousWatchFloatView2 = this.F;
        if (continuousWatchFloatView2 != null) {
            FrameLayout frameLayout = this.E;
            if (frameLayout != null) {
                frameLayout.removeView(continuousWatchFloatView2);
            }
            this.E = null;
            this.F = null;
        }
        removeAllViews();
        w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_continue_watch_layout, this, true);
        w7bVarC.getClass();
        this.s = (q7b) w7bVarC;
        setVisibility(8);
    }

    public final void v() {
        ContinueBook continueBook;
        if (!isAttachedToWindow() || aa4.g || (continueBook = this.u) == null) {
            return;
        }
        if (this.F == null) {
            this.J.removeMessages(256);
            s();
        }
        if (getVisibility() != 0) {
            String book_id = continueBook.getBook_id();
            if (book_id == null) {
                book_id = "";
            }
            String chapter_id = continueBook.getChapter_id();
            String str = chapter_id != null ? chapter_id : "";
            int i2 = aa4.f + 1;
            aa4.f = i2;
            l8c.s(i2, continueBook.getRead_progress(), "show", book_id, str);
        }
        setVisibility(0);
        ContinuousWatchFloatView2 continuousWatchFloatView2 = this.F;
        if (continuousWatchFloatView2 != null) {
            continuousWatchFloatView2.setVisibility(0);
        }
    }

    public final void w(FrameLayout frameLayout, ContinueBook continueBook, ds5 ds5Var) {
        frameLayout.getClass();
        continueBook.getClass();
        ds5Var.getClass();
        if (aa4.g) {
            return;
        }
        if (this.F != null) {
            setData(continueBook);
            return;
        }
        this.E = frameLayout;
        this.G = ds5Var;
        ds5Var.getLifecycle().c(getLifecycleEventObserver());
        ds5Var.getLifecycle().a(getLifecycleEventObserver());
        yt9 yt9Var = this.H;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.H = ki1.C(androidx.lifecycle.b.a(ds5Var), null, null, new ContinuousWatchView2$showView$1(ds5Var, this, continueBook, null), 3);
    }
}
