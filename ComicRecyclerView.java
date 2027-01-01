package com.crazymaple.reelshort.comic.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.recyclerview.widget.ComicLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import defpackage.di1;
import defpackage.ig1;
import defpackage.jg1;
import defpackage.ji1;
import defpackage.ob;
import defpackage.pn4;
import defpackage.wt9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/crazymaple/reelshort/comic/view/ComicRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/ComicLayoutManager;", "getComicLayoutManager", "()Landroidx/recyclerview/widget/ComicLayoutManager;", "Lpn4;", "e", "Lpn4;", "getOnComicTouch", "()Lpn4;", "setOnComicTouch", "(Lpn4;)V", "onComicTouch", "Lkotlin/Function0;", "", "f", "Lkotlin/jvm/functions/Function0;", "getDisableScrollingAction", "()Lkotlin/jvm/functions/Function0;", "setDisableScrollingAction", "(Lkotlin/jvm/functions/Function0;)V", "disableScrollingAction", "module_comic"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ComicRecyclerView extends RecyclerView {
    public float a;
    public float b;
    public long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public pn4 onComicTouch;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function0 disableScrollingAction;
    public final ScaleGestureDetector g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GestureDetector f804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f805i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.g = new ScaleGestureDetector(context, new ig1(this));
        GestureDetector gestureDetector = new GestureDetector(context, new di1(0));
        this.f804h = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new jg1(this, 0));
        addOnScrollListener(new ob(this, 7));
    }

    public static final void d(ComicRecyclerView comicRecyclerView, MotionEvent motionEvent) {
        int width;
        int height;
        int i2;
        pn4 pn4Var;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ComicLayoutManager comicLayoutManager = comicRecyclerView.getComicLayoutManager();
        if (comicLayoutManager == null || comicLayoutManager.a != 1) {
            width = comicRecyclerView.getWidth() / 3;
            height = comicRecyclerView.getHeight();
            i2 = width;
        } else {
            height = comicRecyclerView.getHeight() / 3;
            width = comicRecyclerView.getWidth();
            i2 = height;
        }
        int i3 = 0;
        Rect rect = new Rect(0, 0, width, height);
        if (rect.contains(x, y)) {
            pn4 pn4Var2 = comicRecyclerView.onComicTouch;
            if (pn4Var2 != null) {
                wt9 wt9Var = (wt9) pn4Var2;
                if (ji1.t()) {
                    return;
                }
                ComicReadFragment.v((ComicReadFragment) wt9Var.b);
                return;
            }
            return;
        }
        int i4 = i2 << 1;
        ComicLayoutManager comicLayoutManager2 = comicRecyclerView.getComicLayoutManager();
        if (comicLayoutManager2 == null || comicLayoutManager2.a != 1) {
            width = i4;
        } else {
            i3 = i2;
            i2 = 0;
            height = i4;
        }
        rect.set(i2, i3, width, height);
        if (rect.contains(x, y)) {
            pn4 pn4Var3 = comicRecyclerView.onComicTouch;
            if (pn4Var3 != null) {
                wt9 wt9Var2 = (wt9) pn4Var3;
                if (ji1.t()) {
                    return;
                }
                ComicReadFragment.v((ComicReadFragment) wt9Var2.b);
                return;
            }
            return;
        }
        ComicLayoutManager comicLayoutManager3 = comicRecyclerView.getComicLayoutManager();
        if (comicLayoutManager3 == null || comicLayoutManager3.a != 1) {
            width = comicRecyclerView.getWidth();
        } else {
            height = comicRecyclerView.getHeight();
            i3 = i4;
            i4 = i2;
        }
        rect.set(i4, i3, width, height);
        if (!rect.contains(x, y) || (pn4Var = comicRecyclerView.onComicTouch) == null) {
            return;
        }
        wt9 wt9Var3 = (wt9) pn4Var;
        if (ji1.t()) {
            return;
        }
        ComicReadFragment.v((ComicReadFragment) wt9Var3.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComicLayoutManager getComicLayoutManager() {
        v layoutManager = getLayoutManager();
        if (layoutManager == null || !(layoutManager instanceof ComicLayoutManager)) {
            return null;
        }
        return (ComicLayoutManager) layoutManager;
    }

    @Nullable
    public final Function0<Boolean> getDisableScrollingAction() {
        return this.disableScrollingAction;
    }

    @Nullable
    public final pn4 getOnComicTouch() {
        return this.onComicTouch;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ValueAnimator valueAnimator;
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        Function0 function0 = this.disableScrollingAction;
        GestureDetector gestureDetector = this.f804h;
        if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
            gestureDetector.onTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getPointerCount() > 1) {
            ScaleGestureDetector scaleGestureDetector = this.g;
            scaleGestureDetector.onTouchEvent(motionEvent);
            if (scaleGestureDetector.isInProgress()) {
                this.f805i = true;
                return true;
            }
        }
        if (!this.f805i) {
            ComicLayoutManager comicLayoutManager = getComicLayoutManager();
            if (comicLayoutManager != null && (valueAnimator = comicLayoutManager.w) != null && valueAnimator.isRunning()) {
                return true;
            }
            if (System.currentTimeMillis() - this.c < 200) {
                return false;
            }
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (zOnTouchEvent) {
                if (System.currentTimeMillis() - this.d >= 100) {
                    gestureDetector.onTouchEvent(motionEvent);
                }
            }
            return zOnTouchEvent;
        }
        if (actionMasked == 1 || actionMasked == 6 || actionMasked == 3 || actionMasked == 4) {
            this.f805i = false;
            this.c = System.currentTimeMillis();
            ComicLayoutManager comicLayoutManager2 = getComicLayoutManager();
            if (comicLayoutManager2 != null) {
                if (comicLayoutManager2.r.width() >= comicLayoutManager2.x() * 2.0f) {
                    comicLayoutManager2.D(true);
                    return true;
                }
                comicLayoutManager2.D(false);
                return true;
            }
        }
        return true;
    }

    public final void setDisableScrollingAction(@Nullable Function0<Boolean> function0) {
        this.disableScrollingAction = function0;
    }

    public final void setOnComicTouch(@Nullable pn4 pn4Var) {
        this.onComicTouch = pn4Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComicRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ComicRecyclerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ComicRecyclerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
