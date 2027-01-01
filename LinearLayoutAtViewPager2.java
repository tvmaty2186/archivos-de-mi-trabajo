package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ji1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/view/LinearLayoutAtViewPager2;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LinearLayoutAtViewPager2 extends LinearLayout {
    public ViewPager2 a;
    public final boolean b;
    public int c;
    public int d;

    public /* synthetic */ LinearLayoutAtViewPager2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof ViewPager2) {
                this.a = (ViewPager2) childAt;
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x015b  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        q adapter;
        q adapter2;
        motionEvent.getClass();
        ViewPager2 viewPager2 = this.a;
        if (viewPager2 != null && viewPager2.r) {
            q adapter3 = viewPager2.getAdapter();
            if ((adapter3 != null ? adapter3.getItemCount() : 0) > 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.c = (int) motionEvent.getX();
                    this.d = (int) motionEvent.getY();
                    getParent().requestDisallowInterceptTouchEvent(!this.b);
                } else if (action == 1) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else if (action == 2) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    int iAbs = Math.abs(x - this.c);
                    int iAbs2 = Math.abs(y - this.d);
                    ViewPager2 viewPager3 = this.a;
                    if (viewPager3 != null) {
                        if (viewPager3.getOrientation() == 1) {
                            ViewPager2 viewPager4 = this.a;
                            if ((viewPager4 != null ? viewPager4.getAdapter() : null) != null) {
                                ViewPager2 viewPager5 = this.a;
                                numValueOf = viewPager5 != null ? Integer.valueOf(viewPager5.getCurrentItem()) : null;
                                ViewPager2 viewPager6 = this.a;
                                int itemCount = (viewPager6 == null || (adapter2 = viewPager6.getAdapter()) == null) ? 0 : adapter2.getItemCount();
                                if (iAbs2 > iAbs) {
                                    if (numValueOf != null && numValueOf.intValue() == 0 && y - this.d > 0) {
                                        getParent().requestDisallowInterceptTouchEvent(false);
                                    } else {
                                        getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount - 1 || y - this.d >= 0);
                                    }
                                } else if (iAbs > iAbs2) {
                                    getParent().requestDisallowInterceptTouchEvent(false);
                                }
                            }
                        } else if (viewPager3.getOrientation() == 0) {
                            ViewPager2 viewPager7 = this.a;
                            if ((viewPager7 != null ? viewPager7.getAdapter() : null) != null) {
                                if (iAbs > iAbs2) {
                                    ViewPager2 viewPager8 = this.a;
                                    numValueOf = viewPager8 != null ? Integer.valueOf(viewPager8.getCurrentItem()) : null;
                                    ViewPager2 viewPager9 = this.a;
                                    int itemCount2 = (viewPager9 == null || (adapter = viewPager9.getAdapter()) == null) ? 0 : adapter.getItemCount();
                                    if (ji1.x()) {
                                        if (numValueOf != null && numValueOf.intValue() == 0 && x - this.c <= 0) {
                                            getParent().requestDisallowInterceptTouchEvent(false);
                                        } else {
                                            getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount2 - 1 || x - this.c <= 0);
                                        }
                                    } else if (numValueOf != null && numValueOf.intValue() == 0 && x - this.c > 0) {
                                        getParent().requestDisallowInterceptTouchEvent(false);
                                    } else {
                                        getParent().requestDisallowInterceptTouchEvent(numValueOf == null || numValueOf.intValue() != itemCount2 - 1 || x - this.c >= 0);
                                    }
                                } else if (iAbs2 > iAbs) {
                                    getParent().requestDisallowInterceptTouchEvent(false);
                                }
                            }
                        }
                    }
                } else if (action == 3) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinearLayoutAtViewPager2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearLayoutAtViewPager2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinearLayoutAtViewPager2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
