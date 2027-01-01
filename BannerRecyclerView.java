package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.ds5;
import defpackage.hc0;
import defpackage.hj7;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.nq2;
import defpackage.ob;
import defpackage.qe8;
import defpackage.t50;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002:\u0005 !\"#$B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001f\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/view/BannerRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getRealCount", "()I", "", "a", "Z", "getAutoSwitchEnable", "()Z", "setAutoSwitchEnable", "(Z)V", "autoSwitchEnable", "", "b", "J", "getAutoSwitchIntervalTime", "()J", "setAutoSwitchIntervalTime", "(J)V", "autoSwitchIntervalTime", "c", "getOnlyOneInterceptTouch", "setOnlyOneInterceptTouch", "onlyOneInterceptTouch", "hc0", "nq2", "ob", "ic0", "t50", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BannerRecyclerView extends RecyclerView implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean autoSwitchEnable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long autoSwitchIntervalTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean onlyOneInterceptTouch;
    public int d;
    public int e;
    public int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayoutManager f2340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f2341i;
    public ic0 j;
    public boolean k;
    public t50 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.autoSwitchIntervalTime = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        this.f = -1;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 0, false);
        this.f2340h = linearLayoutManager;
        this.f2341i = new CopyOnWriteArrayList();
        this.m = -1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, qe8.f3960i, 0, 0);
        try {
            this.autoSwitchEnable = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.autoSwitchIntervalTime = typedArrayObtainStyledAttributes.getInt(1, 5000);
            typedArrayObtainStyledAttributes.recycle();
            this.g = ViewConfiguration.get(context).getScaledTouchSlop();
            new hj7().attachToRecyclerView(this);
            setLayoutManager(linearLayoutManager);
            addOnScrollListener(new ob(this, 2));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void d(ArrayList arrayList, int i2, hc0 hc0Var) {
        ic0 ic0Var = new ic0(arrayList, hc0Var);
        this.j = ic0Var;
        setAdapter(ic0Var);
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        int size = arrayList.size();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        if (size > 1) {
            ref$IntRef2.element = 1073741823 - (1073741823 % size);
            if (i2 < size) {
                ref$IntRef.element = i2;
                ref$IntRef2.element += i2;
            }
            this.f2340h.scrollToPositionWithOffset(ref$IntRef2.element, 0);
        }
        addOnChildAttachStateChangeListener(new kc0(this, ref$IntRef2, ref$IntRef));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            this.f = motionEvent.getPointerId(0);
            this.d = (int) (motionEvent.getX() + 0.5f);
            this.e = (int) (motionEvent.getY() + 0.5f);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f);
            if (iFindPointerIndex < 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            int i2 = x - this.d;
            int i3 = y - this.e;
            int iAbs = Math.abs(i2);
            int i4 = this.g;
            if (iAbs > i4) {
                getParent().requestDisallowInterceptTouchEvent(this.onlyOneInterceptTouch || getRealCount() > 1);
            } else if (Math.abs(i3) > i4) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 5) {
            this.f = motionEvent.getPointerId(actionIndex);
            this.d = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.e = (int) (motionEvent.getY(actionIndex) + 0.5f);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(int i2) {
        if (getRealCount() <= 1) {
            return;
        }
        f();
        this.m = i2;
        t50 t50Var = new t50(this, i2);
        this.l = t50Var;
        postDelayed(t50Var, this.autoSwitchIntervalTime);
    }

    public final void f() {
        t50 t50Var = this.l;
        if (t50Var != null) {
            t50Var.c = true;
            removeCallbacks(t50Var);
        }
        this.l = null;
    }

    public final boolean getAutoSwitchEnable() {
        return this.autoSwitchEnable;
    }

    public final long getAutoSwitchIntervalTime() {
        return this.autoSwitchIntervalTime;
    }

    public final boolean getOnlyOneInterceptTouch() {
        return this.onlyOneInterceptTouch;
    }

    public final int getRealCount() {
        q adapter = getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        ic0 ic0Var = this.j;
        return ic0Var != null ? ((ArrayList) ic0Var.j).size() : itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View childAt;
        int position;
        super.onAttachedToWindow();
        if (this.k && (childAt = getChildAt(0)) != null && (position = this.f2340h.getPosition(childAt)) >= 0) {
            Iterator it = this.f2341i.iterator();
            while (it.hasNext()) {
                ((nq2) it.next()).a(position % getRealCount(), childAt);
            }
            if (this.autoSwitchEnable) {
                e(position);
            }
        }
        this.k = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
        this.k = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        int i3 = jc0.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return;
            }
            f();
        } else {
            if (!this.autoSwitchEnable || (i2 = this.m) == -1) {
                return;
            }
            e(i2);
        }
    }

    public final void setAutoSwitchEnable(boolean z) {
        this.autoSwitchEnable = z;
    }

    public final void setAutoSwitchIntervalTime(long j) {
        this.autoSwitchIntervalTime = j;
    }

    public final void setOnlyOneInterceptTouch(boolean z) {
        this.onlyOneInterceptTouch = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BannerRecyclerView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ BannerRecyclerView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
