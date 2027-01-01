package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import defpackage.d7b;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements Runnable {
    public int a;
    public int b;
    public OverScroller c;
    public Interpolator d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ RecyclerView g;

    public b0(RecyclerView recyclerView) {
        this.g = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.d = interpolator;
        this.e = false;
        this.f = false;
        this.c = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final void a(int i2, int i3) {
        RecyclerView recyclerView = this.g;
        recyclerView.setScrollState(2);
        this.b = 0;
        this.a = 0;
        Interpolator interpolator = this.d;
        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
        if (interpolator != interpolator2) {
            this.d = interpolator2;
            this.c = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.c.fling(0, 0, i2, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        c();
    }

    public final void c() {
        if (this.e) {
            this.f = true;
            return;
        }
        RecyclerView recyclerView = this.g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = d7b.a;
        recyclerView.postOnAnimation(this);
    }

    public final void d(int i2, int i3, Interpolator interpolator, int i4) {
        RecyclerView recyclerView = this.g;
        if (i4 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i2);
            int iAbs2 = Math.abs(i3);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i4 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i5 = i4;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.d != interpolator) {
            this.d = interpolator;
            this.c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.b = 0;
        this.a = 0;
        recyclerView.setScrollState(2);
        this.c.startScroll(0, 0, i2, i3, i5);
        c();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        RecyclerView recyclerView = this.g;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.c.abortAnimation();
            return;
        }
        this.f = false;
        this.e = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i7 = currX - this.a;
            int i8 = currY - this.b;
            this.a = currX;
            this.b = currY;
            int iConsumeFlingInHorizontalStretch = recyclerView.consumeFlingInHorizontalStretch(i7);
            int iConsumeFlingInVerticalStretch = recyclerView.consumeFlingInVerticalStretch(i8);
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr, null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                iConsumeFlingInHorizontalStretch -= iArr2[0];
                iConsumeFlingInVerticalStretch -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i9 = iArr4[0];
                int i10 = iArr4[1];
                int i11 = iConsumeFlingInHorizontalStretch - i9;
                int i12 = iConsumeFlingInVerticalStretch - i10;
                a0 a0Var = recyclerView.mLayout.mSmoothScroller;
                if (a0Var != null && !a0Var.isPendingInitialRun() && a0Var.isRunning()) {
                    int iB = recyclerView.mState.b();
                    if (iB == 0) {
                        a0Var.stop();
                    } else if (a0Var.getTargetPosition() >= iB) {
                        a0Var.setTargetPosition(iB - 1);
                        a0Var.onAnimation(i9, i10);
                    } else {
                        a0Var.onAnimation(i9, i10);
                    }
                }
                i2 = i11;
                i4 = i9;
                i3 = i12;
                i5 = i10;
            } else {
                i2 = iConsumeFlingInHorizontalStretch;
                i3 = iConsumeFlingInVerticalStretch;
                i4 = 0;
                i5 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i4, i5, i2, i3, null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i13 = i2 - iArr6[0];
            int i14 = i3 - iArr6[1];
            if (i4 != 0 || i5 != 0) {
                recyclerView.dispatchOnScrolled(i4, i5);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i13 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i14 != 0));
            a0 a0Var2 = recyclerView.mLayout.mSmoothScroller;
            if ((a0Var2 == null || !a0Var2.isPendingInitialRun()) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i13 < 0) {
                        i6 = -currVelocity;
                    } else {
                        i6 = i13 > 0 ? currVelocity : 0;
                    }
                    if (i14 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i14 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i6, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    g gVar = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = gVar.c;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    gVar.d = 0;
                }
            } else {
                c();
                h hVar = recyclerView.mGapWorker;
                if (hVar != null) {
                    hVar.a(recyclerView, i4, i5);
                }
            }
        }
        a0 a0Var3 = recyclerView.mLayout.mSmoothScroller;
        if (a0Var3 != null && a0Var3.isPendingInitialRun()) {
            a0Var3.onAnimation(0, 0);
        }
        this.e = false;
        if (!this.f) {
            recyclerView.setScrollState(0);
            recyclerView.stopNestedScroll(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = d7b.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
