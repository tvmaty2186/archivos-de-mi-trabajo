package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.cicada.player.utils.webVtt.VttCssStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wg3 extends r3 {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final bs8 o = new bs8(10);
    public static final ds8 p = new ds8(10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f4491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f4492i;
    public vg3 j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    public wg3(View view) {
        if (view == null) {
            zg0.p("View may not be null");
            throw null;
        }
        this.f4492i = view;
        this.f4491h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = d7b.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public final void A(int i2, int i3) {
        View view;
        ViewParent parent;
        if (i2 == Integer.MIN_VALUE || !this.f4491h.isEnabled() || (parent = (view = this.f4492i).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, l(i2, i3));
    }

    @Override // defpackage.r3
    public gz6 b(View view) {
        if (this.j == null) {
            this.j = new vg3(this);
        }
        return this.j;
    }

    @Override // defpackage.r3
    public void e(View view, l4 l4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, l4Var.a);
        w(l4Var);
    }

    public final boolean k(int i2) {
        if (this.l != i2) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        y(i2, false);
        A(i2, 8);
        return true;
    }

    public final AccessibilityEvent l(int i2, int i3) {
        View view = this.f4492i;
        if (i2 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i3);
        l4 l4VarT = t(i2);
        accessibilityEventObtain2.getText().add(l4VarT.j());
        AccessibilityNodeInfo accessibilityNodeInfo = l4VarT.a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            my5.h("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            return null;
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        accessibilityEventObtain2.setSource(view, i2);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final l4 m(int i2) {
        l4 l4VarM = l4.m();
        AccessibilityNodeInfo accessibilityNodeInfo = l4VarM.a;
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setFocusable(true);
        l4VarM.q("android.view.View");
        Rect rect = n;
        l4VarM.o(rect);
        accessibilityNodeInfo.setBoundsInScreen(rect);
        l4VarM.b = -1;
        View view = this.f4492i;
        accessibilityNodeInfo.setParent(view);
        x(i2, l4VarM);
        if (l4VarM.j() == null && accessibilityNodeInfo.getContentDescription() == null) {
            my5.h("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
            return null;
        }
        Rect rect2 = this.e;
        l4VarM.g(rect2);
        if (rect2.equals(rect)) {
            my5.h("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
            return null;
        }
        int actions = accessibilityNodeInfo.getActions();
        if ((actions & 64) != 0) {
            my5.h("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        if ((actions & 128) != 0) {
            my5.h("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        accessibilityNodeInfo.setPackageName(view.getContext().getPackageName());
        l4VarM.c = i2;
        accessibilityNodeInfo.setSource(view, i2);
        if (this.k == i2) {
            accessibilityNodeInfo.setAccessibilityFocused(true);
            l4VarM.a(128);
        } else {
            accessibilityNodeInfo.setAccessibilityFocused(false);
            l4VarM.a(64);
        }
        boolean z = this.l == i2;
        if (z) {
            l4VarM.a(2);
        } else if (accessibilityNodeInfo.isFocusable()) {
            l4VarM.a(1);
        }
        accessibilityNodeInfo.setFocused(z);
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        accessibilityNodeInfo.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            l4VarM.g(rect3);
            if (l4VarM.b != -1) {
                l4 l4VarM2 = l4.m();
                for (int i3 = l4VarM.b; i3 != -1; i3 = l4VarM2.b) {
                    l4VarM2.b = -1;
                    l4VarM2.a.setParent(view, -1);
                    l4VarM2.o(rect);
                    x(i3, l4VarM2);
                    l4VarM2.g(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfo.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (true) {
                        if (!(parent instanceof View)) {
                            if (parent == null) {
                                break;
                            }
                            accessibilityNodeInfo.setVisibleToUser(true);
                            break;
                        }
                        View view2 = (View) parent;
                        if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                            break;
                        }
                        parent = view2.getParent();
                    }
                }
            }
        }
        return l4VarM;
    }

    public final boolean n(MotionEvent motionEvent) {
        int i2;
        AccessibilityManager accessibilityManager = this.f4491h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iP = p(motionEvent.getX(), motionEvent.getY());
            int i3 = this.m;
            if (i3 != iP) {
                this.m = iP;
                A(iP, 128);
                A(i3, 256);
            }
            if (iP == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i2 = this.m) == Integer.MIN_VALUE) {
                return false;
            }
            if (i2 != Integer.MIN_VALUE) {
                this.m = Integer.MIN_VALUE;
                A(Integer.MIN_VALUE, 128);
                A(i2, 256);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    public final boolean o(KeyEvent keyEvent) {
        int i2;
        int i3 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i4 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i4 = 33;
                                } else if (keyCode == 21) {
                                    i4 = 17;
                                } else if (keyCode != 22) {
                                    i4 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i3 < repeatCount && s(i4, null)) {
                                    i3++;
                                    z = true;
                                }
                                return z;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i2 = this.l;
                                if (i2 != Integer.MIN_VALUE) {
                                    v(i2, 16, null);
                                }
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i2 = this.l;
                    if (i2 != Integer.MIN_VALUE) {
                        v(i2, 16, null);
                    }
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return s(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return s(1, null);
                }
            }
        }
        return false;
    }

    public abstract int p(float f, float f2);

    public abstract void q(ArrayList arrayList);

    public final void r(int i2) {
        View view;
        ViewParent parent;
        if (i2 == Integer.MIN_VALUE || !this.f4491h.isEnabled() || (parent = (view = this.f4492i).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventL = l(i2, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        accessibilityEventL.setContentChangeTypes(0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventL);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    public final boolean s(int i2, Rect rect) {
        int i3;
        Object obj;
        l4 l4Var;
        ArrayList arrayList = new ArrayList();
        q(arrayList);
        gr9 gr9Var = new gr9();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            gr9Var.d(((Integer) arrayList.get(i4)).intValue(), m(((Integer) arrayList.get(i4)).intValue()));
        }
        int i5 = this.l;
        int i6 = Integer.MIN_VALUE;
        l4 l4Var2 = i5 == Integer.MIN_VALUE ? null : (l4) gr9Var.c(i5);
        bs8 bs8Var = o;
        ds8 ds8Var = p;
        View view = this.f4492i;
        int i7 = -1;
        if (i2 == 1 || i2 == 2) {
            WeakHashMap weakHashMap = d7b.a;
            boolean z = view.getLayoutDirection() == 1;
            ds8Var.getClass();
            int iE = gr9Var.e();
            ArrayList arrayList2 = new ArrayList(iE);
            for (int i8 = 0; i8 < iE; i8++) {
                arrayList2.add((l4) gr9Var.f(i8));
            }
            Collections.sort(arrayList2, new gu3(z, bs8Var));
            if (i2 == 1) {
                i3 = 0;
                int size = arrayList2.size();
                if (l4Var2 != null) {
                    size = arrayList2.indexOf(l4Var2);
                }
                int i9 = size - 1;
                obj = i9 >= 0 ? arrayList2.get(i9) : null;
            } else {
                if (i2 != 2) {
                    zg0.p("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                    return false;
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (l4Var2 == null ? -1 : arrayList2.lastIndexOf(l4Var2)) + 1;
                obj = iLastIndexOf < size2 ? arrayList2.get(iLastIndexOf) : null;
                i3 = 0;
            }
            l4Var = (l4) obj;
        } else {
            if (i2 != 17 && i2 != 33 && i2 != 66 && i2 != 130) {
                zg0.p("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            Rect rect2 = new Rect();
            int i10 = this.l;
            if (i10 != Integer.MIN_VALUE) {
                t(i10).g(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i2 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i2 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i2 == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i2 != 130) {
                        zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            Rect rect3 = new Rect(rect2);
            if (i2 == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i2 == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i2 == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i2 != 130) {
                    zg0.p("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    return false;
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            ds8Var.getClass();
            int iE2 = gr9Var.e();
            Rect rect4 = new Rect();
            l4Var = null;
            for (int i11 = 0; i11 < iE2; i11++) {
                l4 l4Var3 = (l4) gr9Var.f(i11);
                if (l4Var3 != l4Var2) {
                    bs8Var.getClass();
                    l4Var3.g(rect4);
                    if (lu0.T(i2, rect2, rect4)) {
                        if (!lu0.T(i2, rect2, rect3) || lu0.i(i2, rect2, rect4, rect3)) {
                            rect3.set(rect4);
                            l4Var = l4Var3;
                        } else if (!lu0.i(i2, rect2, rect3, rect4)) {
                            int iZ = lu0.Z(i2, rect2, rect4);
                            int iA0 = lu0.a0(i2, rect2, rect4);
                            int i12 = (iA0 * iA0) + (iZ * 13 * iZ);
                            int iZ2 = lu0.Z(i2, rect2, rect3);
                            int iA1 = lu0.a0(i2, rect2, rect3);
                            if (i12 < (iA1 * iA1) + (iZ2 * 13 * iZ2)) {
                                rect3.set(rect4);
                                l4Var = l4Var3;
                            }
                        }
                    }
                }
            }
            i3 = 0;
        }
        l4 l4Var4 = l4Var;
        if (l4Var4 != null) {
            if (gr9Var.a) {
                yk7.d(gr9Var);
            }
            int i13 = gr9Var.d;
            for (int i14 = i3; i14 < i13; i14++) {
                if (gr9Var.c[i14] == l4Var4) {
                    i7 = i14;
                    break;
                }
            }
            if (gr9Var.a) {
                yk7.d(gr9Var);
            }
            i6 = gr9Var.b[i7];
        }
        return z(i6);
    }

    public final l4 t(int i2) {
        if (i2 != -1) {
            return m(i2);
        }
        View view = this.f4492i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        l4 l4Var = new l4(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = d7b.a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        q(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            my5.h("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            l4Var.a.addChild(view, ((Integer) arrayList.get(i3)).intValue());
        }
        return l4Var;
    }

    public final void u(boolean z, int i2, Rect rect) {
        int i3 = this.l;
        if (i3 != Integer.MIN_VALUE) {
            k(i3);
        }
        if (z) {
            s(i2, rect);
        }
    }

    public abstract boolean v(int i2, int i3, Bundle bundle);

    public abstract void x(int i2, l4 l4Var);

    public final boolean z(int i2) {
        int i3;
        View view = this.f4492i;
        if ((!view.isFocused() && !view.requestFocus()) || (i3 = this.l) == i2) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            k(i3);
        }
        if (i2 == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i2;
        y(i2, true);
        A(i2, 8);
        return true;
    }

    public void w(l4 l4Var) {
    }

    public void y(int i2, boolean z) {
    }
}
