package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.q;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/view/FrameLayoutAtViewPager2;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FrameLayoutAtViewPager2 extends LinearLayout {
    public ViewPager2 a;
    public int b;
    public int c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameLayoutAtViewPager2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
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

    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        q adapter;
        q adapter2;
        motionEvent.getClass();
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 0) {
            this.b = (int) motionEvent.getX();
            this.c = (int) motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int iAbs = Math.abs(x - this.b);
            int iAbs2 = Math.abs(y - this.c);
            ViewPager2 viewPager2 = this.a;
            if (viewPager2 != null) {
                if (viewPager2.getOrientation() == 1) {
                    ViewPager2 viewPager3 = this.a;
                    if ((viewPager3 != null ? viewPager3.getAdapter() : null) != null) {
                        ViewPager2 viewPager4 = this.a;
                        numValueOf = viewPager4 != null ? Integer.valueOf(viewPager4.getCurrentItem()) : null;
                        ViewPager2 viewPager5 = this.a;
                        int itemCount = (viewPager5 == null || (adapter2 = viewPager5.getAdapter()) == null) ? 0 : adapter2.getItemCount();
                        if (iAbs2 > iAbs) {
                            if (numValueOf != null && numValueOf.intValue() == 0 && y - this.c > 0) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                            } else {
                                ViewParent parent = getParent();
                                int i2 = itemCount - 1;
                                if (numValueOf != null && numValueOf.intValue() == i2 && y - this.c < 0) {
                                    z = false;
                                }
                                parent.requestDisallowInterceptTouchEvent(z);
                            }
                        } else if (iAbs > iAbs2) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        }
                    }
                } else if (viewPager2.getOrientation() == 0) {
                    ViewPager2 viewPager6 = this.a;
                    if ((viewPager6 != null ? viewPager6.getAdapter() : null) != null) {
                        if (iAbs > iAbs2) {
                            ViewPager2 viewPager7 = this.a;
                            numValueOf = viewPager7 != null ? Integer.valueOf(viewPager7.getCurrentItem()) : null;
                            ViewPager2 viewPager8 = this.a;
                            int itemCount2 = (viewPager8 == null || (adapter = viewPager8.getAdapter()) == null) ? 0 : adapter.getItemCount();
                            if (numValueOf != null && numValueOf.intValue() == 0 && x - this.b > 0) {
                                getParent().requestDisallowInterceptTouchEvent(false);
                            } else {
                                ViewParent parent2 = getParent();
                                int i3 = itemCount2 - 1;
                                if (numValueOf != null && numValueOf.intValue() == i3 && x - this.b < 0) {
                                    z = false;
                                }
                                parent2.requestDisallowInterceptTouchEvent(z);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameLayoutAtViewPager2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }
}
