package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.drawerlayout.widget.DrawerLayout;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j13 extends r3 {
    public final /* synthetic */ int d;

    public /* synthetic */ j13(int i2) {
        this.d = i2;
    }

    @Override // defpackage.r3
    public void d(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 4:
                super.d(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
                break;
            case 5:
                view.getClass();
                accessibilityEvent.getClass();
                super.d(view, accessibilityEvent);
                Object tag = view.getTag(R.id.accessibility_role);
                if (tag instanceof ReactAccessibilityDelegate$AccessibilityRole) {
                    ReactAccessibilityDelegate$AccessibilityRole.Companion.getClass();
                    accessibilityEvent.setClassName(wg8.d((ReactAccessibilityDelegate$AccessibilityRole) tag));
                }
                break;
            default:
                super.d(view, accessibilityEvent);
                break;
        }
    }

    @Override // defpackage.r3
    public final void e(View view, l4 l4Var) {
        int scrollRange;
        int i2 = this.d;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (i2) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                int[] iArr = DrawerLayout.C;
                WeakHashMap weakHashMap = d7b.a;
                if (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) {
                    l4Var.b = -1;
                    accessibilityNodeInfo.setParent(null);
                }
                break;
            case 1:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                l4Var.s(null);
                break;
            case 2:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                l4Var.A(false);
                break;
            case 3:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                l4Var.s(null);
                break;
            case 4:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                l4Var.q(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                    l4Var.A(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        l4Var.b(f4.l);
                        l4Var.b(f4.p);
                    }
                    if (nestedScrollView.getScrollY() < scrollRange) {
                        l4Var.b(f4.k);
                        l4Var.b(f4.q);
                    }
                    break;
                }
                break;
            default:
                view.getClass();
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, l4Var.a);
                ReactAccessibilityDelegate$AccessibilityRole.Companion.getClass();
                ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRoleC = wg8.c(view);
                if (reactAccessibilityDelegate$AccessibilityRoleC != null) {
                    l4Var.q(wg8.d(reactAccessibilityDelegate$AccessibilityRoleC));
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    @Override // defpackage.r3
    public boolean h(View view, int i2, Bundle bundle) {
        int iMin;
        switch (this.d) {
            case 4:
                if (super.h(view, i2, bundle)) {
                    return true;
                }
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                if (nestedScrollView.isEnabled()) {
                    int height = nestedScrollView.getHeight();
                    Rect rect = new Rect();
                    if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                        height = rect.height();
                    }
                    if (i2 == 4096) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.v(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i2 == 8192 || i2 == 16908344) {
                        int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                        if (iMax != nestedScrollView.getScrollY()) {
                            nestedScrollView.v(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i2 == 16908346) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.v(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.h(view, i2, bundle);
        }
    }
}
