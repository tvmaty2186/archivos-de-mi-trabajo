package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ct5;
import defpackage.dv9;
import defpackage.lb0;
import defpackage.my5;
import defpackage.np8;
import defpackage.sh7;
import defpackage.ve5;
import defpackage.vp8;
import defpackage.wp8;
import defpackage.zg0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class LinearLayoutManager extends v implements ve5, vp8 {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final i mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final ct5 mLayoutChunkResult;
    private j mLayoutState;
    int mOrientation;
    sh7 mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new i();
        this.mLayoutChunkResult = new ct5();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView$LayoutManager$Properties properties = v.getProperties(context, attributeSet, i2, i3);
        setOrientation(properties.orientation);
        setReverseLayout(properties.reverseLayout);
        setStackFromEnd(properties.stackFromEnd);
    }

    public final void A(int i2, int i3) {
        this.mLayoutState.c = i3 - this.mOrientationHelper.k();
        j jVar = this.mLayoutState;
        jVar.d = i2;
        jVar.e = this.mShouldReverseLayout ? 1 : -1;
        jVar.f = -1;
        jVar.b = i3;
        jVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(wp8 wp8Var, int[] iArr) {
        int i2;
        int extraLayoutSpace = getExtraLayoutSpace(wp8Var);
        if (this.mLayoutState.f == -1) {
            i2 = 0;
        } else {
            i2 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i2;
    }

    @Override // androidx.recyclerview.widget.v
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.v
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int i2, int i3, wp8 wp8Var, np8 np8Var) {
        if (this.mOrientation != 0) {
            i2 = i3;
        }
        if (getChildCount() == 0 || i2 == 0) {
            return;
        }
        ensureLayoutState();
        y(i2 > 0 ? 1 : -1, Math.abs(i2), true, wp8Var);
        collectPrefetchPositionsForLayoutState(wp8Var, this.mLayoutState, np8Var);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int i2, np8 np8Var) {
        boolean z;
        int i3;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || (i3 = savedState.a) < 0) {
            x();
            z = this.mShouldReverseLayout;
            i3 = this.mPendingScrollPosition;
            if (i3 == -1) {
                i3 = z ? i2 - 1 : 0;
            }
        } else {
            z = savedState.c;
        }
        int i4 = z ? -1 : 1;
        for (int i5 = 0; i5 < this.mInitialPrefetchItemCount && i3 >= 0 && i3 < i2; i5++) {
            ((g) np8Var).a(i3, 0);
            i3 += i4;
        }
    }

    public void collectPrefetchPositionsForLayoutState(wp8 wp8Var, j jVar, np8 np8Var) {
        int i2 = jVar.d;
        if (i2 < 0 || i2 >= wp8Var.b()) {
            return;
        }
        ((g) np8Var).a(i2, Math.max(0, jVar.g));
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollExtent(wp8 wp8Var) {
        return n(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollOffset(wp8 wp8Var) {
        return o(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollRange(wp8 wp8Var) {
        return p(wp8Var);
    }

    @Override // defpackage.vp8
    @SuppressLint({"UnknownNullness"})
    public PointF computeScrollVectorForPosition(int i2) {
        if (getChildCount() == 0) {
            return null;
        }
        int i3 = (i2 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i3, 0.0f) : new PointF(0.0f, i3);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollExtent(wp8 wp8Var) {
        return n(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollOffset(wp8 wp8Var) {
        return o(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollRange(wp8 wp8Var) {
        return p(wp8Var);
    }

    public int convertFocusDirectionToLayoutDirection(int i2) {
        if (i2 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i2 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i2 == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i2 == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i2 != 66) {
            return (i2 == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
    }

    public j createLayoutState() {
        j jVar = new j();
        jVar.a = true;
        jVar.f258h = 0;
        jVar.f259i = 0;
        jVar.k = null;
        return jVar;
    }

    void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public int fill(w wVar, j jVar, wp8 wp8Var, boolean z) {
        int i2;
        int i3 = jVar.c;
        int i4 = jVar.g;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                jVar.g = i4 + i3;
            }
            v(wVar, jVar);
        }
        int i5 = jVar.c + jVar.f258h;
        ct5 ct5Var = this.mLayoutChunkResult;
        while (true) {
            if ((!jVar.l && i5 <= 0) || (i2 = jVar.d) < 0 || i2 >= wp8Var.b()) {
                break;
            }
            ct5Var.a = 0;
            ct5Var.b = false;
            ct5Var.c = false;
            ct5Var.d = false;
            layoutChunk(wVar, wp8Var, jVar, ct5Var);
            if (!ct5Var.b) {
                int i6 = jVar.b;
                int i7 = ct5Var.a;
                jVar.b = (jVar.f * i7) + i6;
                if (!ct5Var.c || jVar.k != null || !wp8Var.g) {
                    jVar.c -= i7;
                    i5 -= i7;
                }
                int i8 = jVar.g;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + i7;
                    jVar.g = i9;
                    int i10 = jVar.c;
                    if (i10 < 0) {
                        jVar.g = i9 + i10;
                    }
                    v(wVar, jVar);
                }
                if (z && ct5Var.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - jVar.c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z, z2) : findOneVisibleChild(getChildCount() - 1, -1, z, z2);
    }

    public View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z, z2) : findOneVisibleChild(0, getChildCount(), z, z2);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i2, int i3) {
        int i4;
        int i5;
        ensureLayoutState();
        if (i3 <= i2 && i3 >= i2) {
            return getChildAt(i2);
        }
        if (this.mOrientationHelper.e(getChildAt(i2)) < this.mOrientationHelper.k()) {
            i4 = 16644;
            i5 = 16388;
        } else {
            i4 = 4161;
            i5 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(i2, i3, i4, i5) : this.mVerticalBoundCheck.a(i2, i3, i4, i5);
    }

    public View findOneVisibleChild(int i2, int i3, boolean z, boolean z2) {
        ensureLayoutState();
        int i4 = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        int i5 = z ? 24579 : 320;
        if (!z2) {
            i4 = 0;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.a(i2, i3, i5, i4) : this.mVerticalBoundCheck.a(i2, i3, i5, i4);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public View findReferenceChild(w wVar, wp8 wp8Var, boolean z, boolean z2) {
        int i2;
        int childCount;
        int i3;
        ensureLayoutState();
        int childCount2 = getChildCount();
        if (z2) {
            childCount = getChildCount() - 1;
            i2 = -1;
            i3 = -1;
        } else {
            i2 = childCount2;
            childCount = 0;
            i3 = 1;
        }
        int iB = wp8Var.b();
        int iK = this.mOrientationHelper.k();
        int iG = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (childCount != i2) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            int iE = this.mOrientationHelper.e(childAt);
            int iB2 = this.mOrientationHelper.b(childAt);
            if (position >= 0 && position < iB) {
                if (!((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    boolean z3 = iB2 <= iK && iE < iK;
                    boolean z4 = iE >= iG && iB2 > iG;
                    if (!z3 && !z4) {
                        return childAt;
                    }
                    if (z) {
                        if (z4) {
                            view2 = childAt;
                        } else if (view == null) {
                            view = childAt;
                        }
                    } else if (z3) {
                        view2 = childAt;
                    } else if (view == null) {
                        view = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            childCount += i3;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public View findViewByPosition(int i2) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i2 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i2) {
                return childAt;
            }
        }
        return super.findViewByPosition(i2);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(wp8 wp8Var) {
        if (wp8Var.a != -1) {
            return this.mOrientationHelper.l();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.v
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void layoutChunk(w wVar, wp8 wp8Var, j jVar, ct5 ct5Var) {
        int iD;
        int i2;
        int paddingLeft;
        int i3;
        int iD2;
        View viewB = jVar.b(wVar);
        if (viewB == null) {
            ct5Var.b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewB.getLayoutParams();
        List list = jVar.k;
        boolean z = this.mShouldReverseLayout;
        int i4 = jVar.f;
        if (list == null) {
            if (z == (i4 == -1)) {
                addView(viewB);
            } else {
                addView(viewB, 0);
            }
        } else {
            if (z == (i4 == -1)) {
                addDisappearingView(viewB);
            } else {
                addDisappearingView(viewB, 0);
            }
        }
        measureChildWithMargins(viewB, 0, 0);
        ct5Var.a = this.mOrientationHelper.c(viewB);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iD2 = getWidth() - getPaddingRight();
                paddingLeft = iD2 - this.mOrientationHelper.d(viewB);
            } else {
                paddingLeft = getPaddingLeft();
                iD2 = this.mOrientationHelper.d(viewB) + paddingLeft;
            }
            int i5 = jVar.f;
            int i6 = jVar.b;
            int i7 = ct5Var.a;
            if (i5 == -1) {
                i3 = i6 - i7;
                iD = i6;
            } else {
                iD = i7 + i6;
                i3 = i6;
            }
            i2 = iD2;
        } else {
            int paddingTop = getPaddingTop();
            iD = this.mOrientationHelper.d(viewB) + paddingTop;
            int i8 = jVar.f;
            int i9 = jVar.b;
            int i10 = ct5Var.a;
            if (i8 == -1) {
                i2 = i9;
                paddingLeft = i9 - i10;
            } else {
                i2 = i9 + i10;
                paddingLeft = i9;
            }
            i3 = paddingTop;
        }
        layoutDecoratedWithMargins(viewB, paddingLeft, i3, i2, iD);
        if (layoutParams.isItemRemoved() || layoutParams.isItemChanged()) {
            ct5Var.c = true;
        }
        ct5Var.d = viewB.hasFocusable();
    }

    public final int n(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return lb0.k(wp8Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int o(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return lb0.l(wp8Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void onDetachedFromWindow(RecyclerView recyclerView, w wVar) {
        onDetachedFromWindow(recyclerView);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(wVar);
            wVar.b();
        }
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public View onFocusSearchFailed(View view, int i2, w wVar, wp8 wp8Var) {
        int iConvertFocusDirectionToLayoutDirection;
        View viewFindOnePartiallyOrCompletelyInvisibleChild;
        x();
        if (getChildCount() != 0 && (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i2)) != Integer.MIN_VALUE) {
            ensureLayoutState();
            y(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.l() * MAX_SCROLL_FACTOR), false, wp8Var);
            j jVar = this.mLayoutState;
            jVar.g = Integer.MIN_VALUE;
            jVar.a = false;
            fill(wVar, jVar, wp8Var, true);
            boolean z = this.mShouldReverseLayout;
            if (iConvertFocusDirectionToLayoutDirection == -1) {
                viewFindOnePartiallyOrCompletelyInvisibleChild = z ? findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1) : findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
            } else {
                viewFindOnePartiallyOrCompletelyInvisibleChild = z ? findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
            }
            View viewT = iConvertFocusDirectionToLayoutDirection == -1 ? t() : s();
            if (!viewT.hasFocusable()) {
                return viewFindOnePartiallyOrCompletelyInvisibleChild;
            }
            if (viewFindOnePartiallyOrCompletelyInvisibleChild != null) {
                return viewT;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:115:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x0202  */
    /* JADX WARN: Code duplicated, block: B:118:0x0206  */
    /* JADX WARN: Code duplicated, block: B:120:0x020a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0211  */
    /* JADX WARN: Code duplicated, block: B:123:0x0217  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:85:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x019e  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void onLayoutChildren(w wVar, wp8 wp8Var) {
        int iB;
        View focusedChild;
        boolean z;
        boolean z2;
        View viewFindReferenceChild;
        boolean z3;
        sh7 sh7Var;
        int iE;
        int iB2;
        int iK;
        int iG;
        boolean z4;
        boolean z5;
        RecyclerView.LayoutParams layoutParams;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iQ;
        int i7;
        View viewFindViewByPosition;
        int iE2;
        int iG2;
        int i8;
        int i9 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && wp8Var.b() == 0) {
            removeAndRecycleAllViews(wVar);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && (i8 = savedState.a) >= 0) {
            this.mPendingScrollPosition = i8;
        }
        ensureLayoutState();
        this.mLayoutState.a = false;
        x();
        View focusedChild2 = getFocusedChild();
        i iVar = this.mAnchorInfo;
        boolean z6 = true;
        if (!iVar.e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            iVar.c();
            i iVar2 = this.mAnchorInfo;
            iVar2.d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            if (wp8Var.g || (i2 = this.mPendingScrollPosition) == -1) {
                if (getChildCount() != 0) {
                    focusedChild = getFocusedChild();
                    if (focusedChild != null) {
                        layoutParams = (RecyclerView.LayoutParams) focusedChild.getLayoutParams();
                        if (!layoutParams.isItemRemoved() || layoutParams.getViewLayoutPosition() < 0 || layoutParams.getViewLayoutPosition() >= wp8Var.b()) {
                            z = this.mLastStackFromEnd;
                            z2 = this.mStackFromEnd;
                            if (z == z2 || (viewFindReferenceChild = findReferenceChild(wVar, wp8Var, iVar2.d, z2)) == null) {
                                iVar2.a();
                                if (this.mStackFromEnd) {
                                    iB = wp8Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                iVar2.b = iB;
                            } else {
                                int position = getPosition(viewFindReferenceChild);
                                z3 = iVar2.d;
                                sh7Var = iVar2.a;
                                if (z3) {
                                    iVar2.c = iVar2.a.m() + sh7Var.b(viewFindReferenceChild);
                                } else {
                                    iVar2.c = sh7Var.e(viewFindReferenceChild);
                                }
                                iVar2.b = position;
                                if (!wp8Var.g && supportsPredictiveItemAnimations()) {
                                    iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                    iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                    iK = this.mOrientationHelper.k();
                                    iG = this.mOrientationHelper.g();
                                    if (iB2 <= iK || iE >= iK) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (iE >= iG || iB2 <= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z4 || z5) {
                                        if (iVar2.d) {
                                            iK = iG;
                                        }
                                        iVar2.c = iK;
                                    }
                                }
                            }
                        } else {
                            iVar2.b(getPosition(focusedChild), focusedChild);
                        }
                    } else {
                        z = this.mLastStackFromEnd;
                        z2 = this.mStackFromEnd;
                        if (z == z2) {
                            iVar2.a();
                            if (this.mStackFromEnd) {
                                iB = wp8Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            iVar2.b = iB;
                        } else {
                            int position2 = getPosition(viewFindReferenceChild);
                            z3 = iVar2.d;
                            sh7Var = iVar2.a;
                            if (z3) {
                                iVar2.c = iVar2.a.m() + sh7Var.b(viewFindReferenceChild);
                            } else {
                                iVar2.c = sh7Var.e(viewFindReferenceChild);
                            }
                            iVar2.b = position2;
                            if (!wp8Var.g) {
                                iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                iK = this.mOrientationHelper.k();
                                iG = this.mOrientationHelper.g();
                                if (iB2 <= iK) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iE >= iG) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (iVar2.d) {
                                        iK = iG;
                                    }
                                    iVar2.c = iK;
                                } else {
                                    if (iVar2.d) {
                                        iK = iG;
                                    }
                                    iVar2.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    iVar2.a();
                    if (this.mStackFromEnd) {
                        iB = wp8Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    iVar2.b = iB;
                }
            } else if (i2 < 0 || i2 >= wp8Var.b()) {
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
                if (getChildCount() != 0) {
                    focusedChild = getFocusedChild();
                    if (focusedChild != null) {
                        layoutParams = (RecyclerView.LayoutParams) focusedChild.getLayoutParams();
                        if (layoutParams.isItemRemoved()) {
                            z = this.mLastStackFromEnd;
                            z2 = this.mStackFromEnd;
                            if (z == z2) {
                                iVar2.a();
                                if (this.mStackFromEnd) {
                                    iB = wp8Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                iVar2.b = iB;
                            } else {
                                int position3 = getPosition(viewFindReferenceChild);
                                z3 = iVar2.d;
                                sh7Var = iVar2.a;
                                if (z3) {
                                    iVar2.c = iVar2.a.m() + sh7Var.b(viewFindReferenceChild);
                                } else {
                                    iVar2.c = sh7Var.e(viewFindReferenceChild);
                                }
                                iVar2.b = position3;
                                if (!wp8Var.g) {
                                    iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                    iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                    iK = this.mOrientationHelper.k();
                                    iG = this.mOrientationHelper.g();
                                    if (iB2 <= iK) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iE >= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (iVar2.d) {
                                            iK = iG;
                                        }
                                        iVar2.c = iK;
                                    } else {
                                        if (iVar2.d) {
                                            iK = iG;
                                        }
                                        iVar2.c = iK;
                                    }
                                }
                            }
                        } else {
                            z = this.mLastStackFromEnd;
                            z2 = this.mStackFromEnd;
                            if (z == z2) {
                                iVar2.a();
                                if (this.mStackFromEnd) {
                                    iB = wp8Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                iVar2.b = iB;
                            } else {
                                int position4 = getPosition(viewFindReferenceChild);
                                z3 = iVar2.d;
                                sh7Var = iVar2.a;
                                if (z3) {
                                    iVar2.c = iVar2.a.m() + sh7Var.b(viewFindReferenceChild);
                                } else {
                                    iVar2.c = sh7Var.e(viewFindReferenceChild);
                                }
                                iVar2.b = position4;
                                if (!wp8Var.g) {
                                    iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                    iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                    iK = this.mOrientationHelper.k();
                                    iG = this.mOrientationHelper.g();
                                    if (iB2 <= iK) {
                                        z4 = false;
                                    } else {
                                        z4 = false;
                                    }
                                    if (iE >= iG) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (z4) {
                                        if (iVar2.d) {
                                            iK = iG;
                                        }
                                        iVar2.c = iK;
                                    } else {
                                        if (iVar2.d) {
                                            iK = iG;
                                        }
                                        iVar2.c = iK;
                                    }
                                }
                            }
                        }
                    } else {
                        z = this.mLastStackFromEnd;
                        z2 = this.mStackFromEnd;
                        if (z == z2) {
                            iVar2.a();
                            if (this.mStackFromEnd) {
                                iB = wp8Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            iVar2.b = iB;
                        } else {
                            int position5 = getPosition(viewFindReferenceChild);
                            z3 = iVar2.d;
                            sh7Var = iVar2.a;
                            if (z3) {
                                iVar2.c = iVar2.a.m() + sh7Var.b(viewFindReferenceChild);
                            } else {
                                iVar2.c = sh7Var.e(viewFindReferenceChild);
                            }
                            iVar2.b = position5;
                            if (!wp8Var.g) {
                                iE = this.mOrientationHelper.e(viewFindReferenceChild);
                                iB2 = this.mOrientationHelper.b(viewFindReferenceChild);
                                iK = this.mOrientationHelper.k();
                                iG = this.mOrientationHelper.g();
                                if (iB2 <= iK) {
                                    z4 = false;
                                } else {
                                    z4 = false;
                                }
                                if (iE >= iG) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (z4) {
                                    if (iVar2.d) {
                                        iK = iG;
                                    }
                                    iVar2.c = iK;
                                } else {
                                    if (iVar2.d) {
                                        iK = iG;
                                    }
                                    iVar2.c = iK;
                                }
                            }
                        }
                    }
                } else {
                    iVar2.a();
                    if (this.mStackFromEnd) {
                        iB = wp8Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    iVar2.b = iB;
                }
            } else {
                int i10 = this.mPendingScrollPosition;
                iVar2.b = i10;
                SavedState savedState2 = this.mPendingSavedState;
                if (savedState2 != null && savedState2.a >= 0) {
                    boolean z7 = savedState2.c;
                    iVar2.d = z7;
                    sh7 sh7Var2 = this.mOrientationHelper;
                    if (z7) {
                        iVar2.c = sh7Var2.g() - this.mPendingSavedState.b;
                    } else {
                        iVar2.c = sh7Var2.k() + this.mPendingSavedState.b;
                    }
                } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                    View viewFindViewByPosition2 = findViewByPosition(i10);
                    if (viewFindViewByPosition2 == null) {
                        if (getChildCount() > 0) {
                            iVar2.d = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                        }
                        iVar2.a();
                    } else if (this.mOrientationHelper.c(viewFindViewByPosition2) > this.mOrientationHelper.l()) {
                        iVar2.a();
                    } else {
                        int iE3 = this.mOrientationHelper.e(viewFindViewByPosition2) - this.mOrientationHelper.k();
                        sh7 sh7Var3 = this.mOrientationHelper;
                        if (iE3 < 0) {
                            iVar2.c = sh7Var3.k();
                            iVar2.d = false;
                        } else if (sh7Var3.g() - this.mOrientationHelper.b(viewFindViewByPosition2) < 0) {
                            iVar2.c = this.mOrientationHelper.g();
                            iVar2.d = true;
                        } else {
                            boolean z8 = iVar2.d;
                            sh7 sh7Var4 = this.mOrientationHelper;
                            iVar2.c = z8 ? this.mOrientationHelper.m() + sh7Var4.b(viewFindViewByPosition2) : sh7Var4.e(viewFindViewByPosition2);
                        }
                    }
                } else {
                    boolean z9 = this.mShouldReverseLayout;
                    iVar2.d = z9;
                    sh7 sh7Var5 = this.mOrientationHelper;
                    if (z9) {
                        iVar2.c = sh7Var5.g() - this.mPendingScrollPositionOffset;
                    } else {
                        iVar2.c = sh7Var5.k() + this.mPendingScrollPositionOffset;
                    }
                }
            }
            this.mAnchorInfo.e = true;
        } else if (focusedChild2 != null && (this.mOrientationHelper.e(focusedChild2) >= this.mOrientationHelper.g() || this.mOrientationHelper.b(focusedChild2) <= this.mOrientationHelper.k())) {
            this.mAnchorInfo.b(getPosition(focusedChild2), focusedChild2);
        }
        j jVar = this.mLayoutState;
        jVar.f = jVar.j >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(wp8Var, iArr);
        int iK2 = this.mOrientationHelper.k() + Math.max(0, this.mReusableIntPair[0]);
        int iH = this.mOrientationHelper.h() + Math.max(0, this.mReusableIntPair[1]);
        if (wp8Var.g && (i7 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i7)) != null) {
            boolean z10 = this.mShouldReverseLayout;
            sh7 sh7Var6 = this.mOrientationHelper;
            if (z10) {
                iG2 = sh7Var6.g() - this.mOrientationHelper.b(viewFindViewByPosition);
                iE2 = this.mPendingScrollPositionOffset;
            } else {
                iE2 = sh7Var6.e(viewFindViewByPosition) - this.mOrientationHelper.k();
                iG2 = this.mPendingScrollPositionOffset;
            }
            int i11 = iG2 - iE2;
            if (i11 > 0) {
                iK2 += i11;
            } else {
                iH -= i11;
            }
        }
        i iVar3 = this.mAnchorInfo;
        boolean z11 = iVar3.d;
        boolean z12 = this.mShouldReverseLayout;
        if (!z11 ? !z12 : z12) {
            i9 = 1;
        }
        onAnchorReady(wVar, wp8Var, iVar3, i9);
        detachAndScrapAttachedViews(wVar);
        this.mLayoutState.l = resolveIsInfinite();
        this.mLayoutState.getClass();
        this.mLayoutState.f259i = 0;
        i iVar4 = this.mAnchorInfo;
        boolean z13 = iVar4.d;
        int i12 = iVar4.b;
        if (z13) {
            A(i12, iVar4.c);
            j jVar2 = this.mLayoutState;
            jVar2.f258h = iK2;
            fill(wVar, jVar2, wp8Var, false);
            j jVar3 = this.mLayoutState;
            i4 = jVar3.b;
            int i13 = jVar3.d;
            int i14 = jVar3.c;
            if (i14 > 0) {
                iH += i14;
            }
            i iVar5 = this.mAnchorInfo;
            z(iVar5.b, iVar5.c);
            j jVar4 = this.mLayoutState;
            jVar4.f258h = iH;
            jVar4.d += jVar4.e;
            fill(wVar, jVar4, wp8Var, false);
            j jVar5 = this.mLayoutState;
            i3 = jVar5.b;
            int i15 = jVar5.c;
            if (i15 > 0) {
                A(i13, i4);
                j jVar6 = this.mLayoutState;
                jVar6.f258h = i15;
                fill(wVar, jVar6, wp8Var, false);
                i4 = this.mLayoutState.b;
            }
        } else {
            z(i12, iVar4.c);
            j jVar7 = this.mLayoutState;
            jVar7.f258h = iH;
            fill(wVar, jVar7, wp8Var, false);
            j jVar8 = this.mLayoutState;
            i3 = jVar8.b;
            int i16 = jVar8.d;
            int i17 = jVar8.c;
            if (i17 > 0) {
                iK2 += i17;
            }
            i iVar6 = this.mAnchorInfo;
            A(iVar6.b, iVar6.c);
            j jVar9 = this.mLayoutState;
            jVar9.f258h = iK2;
            jVar9.d += jVar9.e;
            fill(wVar, jVar9, wp8Var, false);
            j jVar10 = this.mLayoutState;
            int i18 = jVar10.b;
            int i19 = jVar10.c;
            if (i19 > 0) {
                z(i16, i3);
                j jVar11 = this.mLayoutState;
                jVar11.f258h = i19;
                fill(wVar, jVar11, wp8Var, false);
                i3 = this.mLayoutState.b;
            }
            i4 = i18;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iQ2 = q(i3, wVar, wp8Var, true);
                i5 = i4 + iQ2;
                i6 = i3 + iQ2;
                iQ = r(i5, wVar, wp8Var, false);
            } else {
                int iR = r(i4, wVar, wp8Var, true);
                i5 = i4 + iR;
                i6 = i3 + iR;
                iQ = q(i6, wVar, wp8Var, false);
            }
            i4 = i5 + iQ;
            i3 = i6 + iQ;
        }
        if (wp8Var.k && getChildCount() != 0 && !wp8Var.g && supportsPredictiveItemAnimations()) {
            List list = wVar.d;
            int size = list.size();
            int position6 = getPosition(getChildAt(0));
            int i20 = 0;
            int iC = 0;
            int iC2 = 0;
            while (i20 < size) {
                c0 c0Var = (c0) list.get(i20);
                if (!c0Var.isRemoved()) {
                    boolean z14 = c0Var.getLayoutPosition() < position6 ? z6 : false;
                    boolean z15 = this.mShouldReverseLayout;
                    sh7 sh7Var7 = this.mOrientationHelper;
                    View view = c0Var.itemView;
                    if (z14 != z15) {
                        iC += sh7Var7.c(view);
                    } else {
                        iC2 += sh7Var7.c(view);
                    }
                }
                i20++;
                z6 = true;
            }
            this.mLayoutState.k = list;
            if (iC > 0) {
                A(getPosition(t()), i4);
                j jVar12 = this.mLayoutState;
                jVar12.f258h = iC;
                jVar12.c = 0;
                jVar12.a(null);
                fill(wVar, this.mLayoutState, wp8Var, false);
            }
            if (iC2 > 0) {
                z(getPosition(s()), i3);
                j jVar13 = this.mLayoutState;
                jVar13.f258h = iC2;
                jVar13.c = 0;
                jVar13.a(null);
                fill(wVar, this.mLayoutState, wp8Var, false);
            }
            this.mLayoutState.k = null;
        }
        if (wp8Var.g) {
            this.mAnchorInfo.c();
        } else {
            sh7 sh7Var8 = this.mOrientationHelper;
            sh7Var8.b = sh7Var8.l();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void onLayoutCompleted(wp8 wp8Var) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.c();
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.a = -1;
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() <= 0) {
            savedState2.a = -1;
            return savedState2;
        }
        ensureLayoutState();
        boolean z = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        savedState2.c = z;
        if (z) {
            View viewS = s();
            savedState2.b = this.mOrientationHelper.g() - this.mOrientationHelper.b(viewS);
            savedState2.a = getPosition(viewS);
            return savedState2;
        }
        View viewT = t();
        savedState2.a = getPosition(viewT);
        savedState2.b = this.mOrientationHelper.e(viewT) - this.mOrientationHelper.k();
        return savedState2;
    }

    public final int p(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return lb0.m(wp8Var, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    @Override // defpackage.ve5
    public void prepareForDrop(@NonNull View view, @NonNull View view2, int i2, int i3) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        x();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        byte b = position < position2 ? (byte) 1 : (byte) -1;
        boolean z = this.mShouldReverseLayout;
        sh7 sh7Var = this.mOrientationHelper;
        if (z) {
            if (b == 1) {
                scrollToPositionWithOffset(position2, sh7Var.g() - (this.mOrientationHelper.c(view) + this.mOrientationHelper.e(view2)));
                return;
            } else {
                scrollToPositionWithOffset(position2, sh7Var.g() - this.mOrientationHelper.b(view2));
                return;
            }
        }
        if (b == -1) {
            scrollToPositionWithOffset(position2, sh7Var.e(view2));
        } else {
            scrollToPositionWithOffset(position2, sh7Var.b(view2) - this.mOrientationHelper.c(view));
        }
    }

    public final int q(int i2, w wVar, wp8 wp8Var, boolean z) {
        int iG;
        int iG2 = this.mOrientationHelper.g() - i2;
        if (iG2 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(-iG2, wVar, wp8Var);
        int i4 = i2 + i3;
        if (!z || (iG = this.mOrientationHelper.g() - i4) <= 0) {
            return i3;
        }
        this.mOrientationHelper.p(iG);
        return iG + i3;
    }

    public final int r(int i2, w wVar, wp8 wp8Var, boolean z) {
        int iK;
        int iK2 = i2 - this.mOrientationHelper.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(iK2, wVar, wp8Var);
        int i4 = i2 + i3;
        if (!z || (iK = i4 - this.mOrientationHelper.k()) <= 0) {
            return i3;
        }
        this.mOrientationHelper.p(-iK);
        return i3 - iK;
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.i() == 0 && this.mOrientationHelper.f() == 0;
    }

    public final View s() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    public int scrollBy(int i2, w wVar, wp8 wp8Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.a = true;
        int i3 = i2 > 0 ? 1 : -1;
        int iAbs = Math.abs(i2);
        y(i3, iAbs, true, wp8Var);
        j jVar = this.mLayoutState;
        int iFill = fill(wVar, jVar, wp8Var, false) + jVar.g;
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i2 = i3 * iFill;
        }
        this.mOrientationHelper.p(-i2);
        this.mLayoutState.j = i2;
        return i2;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i2, wVar, wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public void scrollToPosition(int i2) {
        this.mPendingScrollPosition = i2;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i2, int i3) {
        this.mPendingScrollPosition = i2;
        this.mPendingScrollPositionOffset = i3;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i2, wVar, wp8Var);
    }

    public void setInitialPrefetchItemCount(int i2) {
        this.mInitialPrefetchItemCount = i2;
    }

    public void setOrientation(int i2) {
        if (i2 != 0 && i2 != 1) {
            zg0.p(dv9.h("invalid orientation:", i2));
            return;
        }
        assertNotInLayoutOrScroll(null);
        if (i2 != this.mOrientation || this.mOrientationHelper == null) {
            sh7 sh7VarA = sh7.a(this, i2);
            this.mOrientationHelper = sh7VarA;
            this.mAnchorInfo.a = sh7VarA;
            this.mOrientation = i2;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z) {
        this.mSmoothScrollbarEnabled = z;
    }

    public void setStackFromEnd(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z) {
            return;
        }
        this.mStackFromEnd = z;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.v
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        l lVar = new l(recyclerView.getContext());
        lVar.setTargetPosition(i2);
        startSmoothScroll(lVar);
    }

    @Override // androidx.recyclerview.widget.v
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public final View t() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    public final void u() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            getPosition(childAt);
            this.mOrientationHelper.e(childAt);
        }
    }

    public final void v(w wVar, j jVar) {
        if (!jVar.a || jVar.l) {
            return;
        }
        int i2 = jVar.g;
        int i3 = jVar.f259i;
        if (jVar.f == -1) {
            int childCount = getChildCount();
            if (i2 < 0) {
                return;
            }
            int iF = (this.mOrientationHelper.f() - i2) + i3;
            if (this.mShouldReverseLayout) {
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    if (this.mOrientationHelper.e(childAt) < iF || this.mOrientationHelper.o(childAt) < iF) {
                        w(wVar, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = childCount - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View childAt2 = getChildAt(i6);
                if (this.mOrientationHelper.e(childAt2) < iF || this.mOrientationHelper.o(childAt2) < iF) {
                    w(wVar, i5, i6);
                    return;
                }
            }
            return;
        }
        if (i2 < 0) {
            return;
        }
        int i7 = i2 - i3;
        int childCount2 = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt3 = getChildAt(i8);
                if (this.mOrientationHelper.b(childAt3) > i7 || this.mOrientationHelper.n(childAt3) > i7) {
                    w(wVar, 0, i8);
                    return;
                }
            }
            return;
        }
        int i9 = childCount2 - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            View childAt4 = getChildAt(i10);
            if (this.mOrientationHelper.b(childAt4) > i7 || this.mOrientationHelper.n(childAt4) > i7) {
                w(wVar, i9, i10);
                return;
            }
        }
    }

    public void validateChildOrder() {
        getChildCount();
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iE = this.mOrientationHelper.e(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i2 = 1; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                int position2 = getPosition(childAt);
                int iE2 = this.mOrientationHelper.e(childAt);
                if (position2 < position) {
                    u();
                    StringBuilder sb = new StringBuilder("detected invalid position. loc invalid? ");
                    sb.append(iE2 < iE);
                    throw new RuntimeException(sb.toString());
                }
                if (iE2 > iE) {
                    u();
                    my5.h("detected invalid location");
                    return;
                }
            }
            return;
        }
        for (int i3 = 1; i3 < getChildCount(); i3++) {
            View childAt2 = getChildAt(i3);
            int position3 = getPosition(childAt2);
            int iE3 = this.mOrientationHelper.e(childAt2);
            if (position3 < position) {
                u();
                StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                sb2.append(iE3 < iE);
                throw new RuntimeException(sb2.toString());
            }
            if (iE3 < iE) {
                u();
                my5.h("detected invalid location");
                return;
            }
        }
    }

    public final void w(w wVar, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        if (i3 <= i2) {
            while (i2 > i3) {
                removeAndRecycleViewAt(i2, wVar);
                i2--;
            }
        } else {
            for (int i4 = i3 - 1; i4 >= i2; i4--) {
                removeAndRecycleViewAt(i4, wVar);
            }
        }
    }

    public final void x() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    public final void y(int i2, int i3, boolean z, wp8 wp8Var) {
        int iK;
        this.mLayoutState.l = resolveIsInfinite();
        this.mLayoutState.f = i2;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(wp8Var, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z2 = i2 == 1;
        j jVar = this.mLayoutState;
        int i4 = z2 ? iMax2 : iMax;
        jVar.f258h = i4;
        if (!z2) {
            iMax = iMax2;
        }
        jVar.f259i = iMax;
        if (z2) {
            jVar.f258h = this.mOrientationHelper.h() + i4;
            View viewS = s();
            j jVar2 = this.mLayoutState;
            jVar2.e = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(viewS);
            j jVar3 = this.mLayoutState;
            jVar2.d = position + jVar3.e;
            jVar3.b = this.mOrientationHelper.b(viewS);
            iK = this.mOrientationHelper.b(viewS) - this.mOrientationHelper.g();
        } else {
            View viewT = t();
            j jVar4 = this.mLayoutState;
            jVar4.f258h = this.mOrientationHelper.k() + jVar4.f258h;
            j jVar5 = this.mLayoutState;
            jVar5.e = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(viewT);
            j jVar6 = this.mLayoutState;
            jVar5.d = position2 + jVar6.e;
            jVar6.b = this.mOrientationHelper.e(viewT);
            iK = (-this.mOrientationHelper.e(viewT)) + this.mOrientationHelper.k();
        }
        j jVar7 = this.mLayoutState;
        jVar7.c = i3;
        if (z) {
            jVar7.c = i3 - iK;
        }
        jVar7.g = iK;
    }

    public final void z(int i2, int i3) {
        this.mLayoutState.c = this.mOrientationHelper.g() - i3;
        j jVar = this.mLayoutState;
        jVar.e = this.mShouldReverseLayout ? -1 : 1;
        jVar.d = i2;
        jVar.f = 1;
        jVar.b = i3;
        jVar.g = Integer.MIN_VALUE;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new k();
        public int a;
        public int b;
        public boolean c;

        @SuppressLint({"UnknownNullness"})
        public SavedState(SavedState savedState) {
            this.a = savedState.a;
            this.b = savedState.b;
            this.c = savedState.c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }

        public SavedState() {
        }
    }

    public LinearLayoutManager(Context context, int i2, boolean z) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new i();
        this.mLayoutChunkResult = new ct5();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i2);
        setReverseLayout(z);
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public void onAnchorReady(w wVar, wp8 wp8Var, i iVar, int i2) {
    }
}
