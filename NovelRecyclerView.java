package com.crazymaple.reelshort.novel.widget.recyclerview;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;
import defpackage.di1;
import defpackage.fo4;
import defpackage.jg1;
import defpackage.ji1;
import defpackage.jp4;
import defpackage.ob;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/crazymaple/reelshort/novel/widget/recyclerview/NovelRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getNovelLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "Ljp4;", "b", "Ljp4;", "getOnUserTouch", "()Ljp4;", "setOnUserTouch", "(Ljp4;)V", "onUserTouch", "Lkotlin/Function0;", "", "c", "Lkotlin/jvm/functions/Function0;", "getDisableScrollingAction", "()Lkotlin/jvm/functions/Function0;", "setDisableScrollingAction", "(Lkotlin/jvm/functions/Function0;)V", "disableScrollingAction", "module_novel"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NovelRecyclerView extends RecyclerView {
    public long a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public jp4 onUserTouch;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function0 disableScrollingAction;
    public final GestureDetector d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        GestureDetector gestureDetector = new GestureDetector(context, new di1(0));
        this.d = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new jg1(this, 2));
        addOnScrollListener(new ob(this, 22));
    }

    public static final void d(NovelRecyclerView novelRecyclerView, MotionEvent motionEvent) {
        int width;
        int height;
        int i2;
        jp4 jp4Var;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        LinearLayoutManager novelLayoutManager = novelRecyclerView.getNovelLayoutManager();
        if (novelLayoutManager == null || novelLayoutManager.getOrientation() != 1) {
            width = novelRecyclerView.getWidth() / 3;
            height = novelRecyclerView.getHeight();
            i2 = width;
        } else {
            height = novelRecyclerView.getHeight() / 3;
            width = novelRecyclerView.getWidth();
            i2 = height;
        }
        int i3 = 0;
        Rect rect = new Rect(0, 0, width, height);
        if (rect.contains(x, y)) {
            jp4 jp4Var2 = novelRecyclerView.onUserTouch;
            if (jp4Var2 != null) {
                fo4 fo4Var = (fo4) jp4Var2;
                if (ji1.t()) {
                    return;
                }
                NovelReadFragment.v((NovelReadFragment) fo4Var.a);
                return;
            }
            return;
        }
        int i4 = i2 << 1;
        LinearLayoutManager novelLayoutManager2 = novelRecyclerView.getNovelLayoutManager();
        if (novelLayoutManager2 == null || novelLayoutManager2.getOrientation() != 1) {
            width = i4;
        } else {
            i3 = i2;
            i2 = 0;
            height = i4;
        }
        rect.set(i2, i3, width, height);
        if (rect.contains(x, y)) {
            jp4 jp4Var3 = novelRecyclerView.onUserTouch;
            if (jp4Var3 != null) {
                fo4 fo4Var2 = (fo4) jp4Var3;
                if (ji1.t()) {
                    return;
                }
                NovelReadFragment.v((NovelReadFragment) fo4Var2.a);
                return;
            }
            return;
        }
        LinearLayoutManager novelLayoutManager3 = novelRecyclerView.getNovelLayoutManager();
        if (novelLayoutManager3 == null || novelLayoutManager3.getOrientation() != 1) {
            width = novelRecyclerView.getWidth();
        } else {
            height = novelRecyclerView.getHeight();
            i3 = i4;
            i4 = i2;
        }
        rect.set(i4, i3, width, height);
        if (!rect.contains(x, y) || (jp4Var = novelRecyclerView.onUserTouch) == null) {
            return;
        }
        fo4 fo4Var3 = (fo4) jp4Var;
        if (ji1.t()) {
            return;
        }
        NovelReadFragment.v((NovelReadFragment) fo4Var3.a);
    }

    private final LinearLayoutManager getNovelLayoutManager() {
        v layoutManager = getLayoutManager();
        if (layoutManager == null || !(layoutManager instanceof LinearLayoutManager)) {
            return null;
        }
        return (LinearLayoutManager) layoutManager;
    }

    @Nullable
    public final Function0<Boolean> getDisableScrollingAction() {
        return this.disableScrollingAction;
    }

    @Nullable
    public final jp4 getOnUserTouch() {
        return this.onUserTouch;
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
        motionEvent.getClass();
        Function0 function0 = this.disableScrollingAction;
        GestureDetector gestureDetector = this.d;
        if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
            gestureDetector.onTouchEvent(motionEvent);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            if (System.currentTimeMillis() - this.a < 100) {
                return true;
            }
            gestureDetector.onTouchEvent(motionEvent);
        }
        return zOnTouchEvent;
    }

    public final void setDisableScrollingAction(@Nullable Function0<Boolean> function0) {
        this.disableScrollingAction = function0;
    }

    public final void setOnUserTouch(@Nullable jp4 jp4Var) {
        this.onUserTouch = jp4Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NovelRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NovelRecyclerView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ NovelRecyclerView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
