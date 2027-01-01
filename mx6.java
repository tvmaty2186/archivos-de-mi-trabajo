package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.RootViewManager;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mx6 {
    public static final String k;
    public final SparseArray a;
    public final SparseArray b;
    public final SparseBooleanArray c;
    public final mab d;
    public final nh5 e;
    public final RootViewManager f;
    public final ds8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f3682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f3683i;
    public HashMap j;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
        k = mx6.class.getSimpleName();
    }

    public mx6(mab mabVar) {
        RootViewManager rootViewManager = new RootViewManager();
        this.e = new nh5();
        this.g = new ds8(12);
        this.f3682h = new RectF();
        this.d = mabVar;
        this.a = new SparseArray();
        this.b = new SparseArray();
        this.c = new SparseBooleanArray();
        this.f = rootViewManager;
    }

    public static String d(ViewGroup viewGroup, ViewGroupManager viewGroupManager, int[] iArr, y5b[] y5bVarArr, int[] iArr2) {
        StringBuilder sb = new StringBuilder();
        if (viewGroup != null) {
            sb.append("View tag:" + viewGroup.getId() + " View Type:" + viewGroup.getClass().toString() + "\n");
            StringBuilder sb2 = new StringBuilder("  children(");
            sb2.append(viewGroupManager.getChildCount(viewGroup));
            sb2.append("): [\n");
            sb.append(sb2.toString());
            for (int i2 = 0; viewGroupManager.getChildAt(viewGroup, i2) != null; i2 += 16) {
                int i3 = 0;
                while (true) {
                    int i4 = i2 + i3;
                    if (viewGroupManager.getChildAt(viewGroup, i4) == null || i3 >= 16) {
                        break;
                    }
                    sb.append(viewGroupManager.getChildAt(viewGroup, i4).getId() + ",");
                    i3++;
                }
                sb.append("\n");
            }
            sb.append(" ],\n");
        }
        if (iArr != null) {
            sb.append("  indicesToRemove(" + iArr.length + "): [\n");
            for (int i5 = 0; i5 < iArr.length; i5 += 16) {
                int i6 = 0;
                while (true) {
                    int i7 = i5 + i6;
                    if (i7 >= iArr.length || i6 >= 16) {
                        break;
                    }
                    sb.append(iArr[i7] + ",");
                    i6++;
                }
                sb.append("\n");
            }
            sb.append(" ],\n");
        }
        if (y5bVarArr != null) {
            sb.append("  viewsToAdd(" + y5bVarArr.length + "): [\n");
            for (int i8 = 0; i8 < y5bVarArr.length; i8 += 16) {
                int i9 = 0;
                while (true) {
                    int i10 = i8 + i9;
                    if (i10 >= y5bVarArr.length || i9 >= 16) {
                        break;
                    }
                    sb.append("[" + y5bVarArr[i10].b + "," + y5bVarArr[i10].a + "],");
                    i9++;
                }
                sb.append("\n");
            }
            sb.append(" ],\n");
        }
        if (iArr2 != null) {
            sb.append("  tagsToDelete(" + iArr2.length + "): [\n");
            for (int i11 = 0; i11 < iArr2.length; i11 += 16) {
                int i12 = 0;
                while (true) {
                    int i13 = i11 + i12;
                    if (i13 >= iArr2.length || i12 >= 16) {
                        break;
                    }
                    sb.append(iArr2[i13] + ",");
                    i12++;
                }
                sb.append("\n");
            }
            sb.append(" ]\n");
        }
        return sb.toString();
    }

    public final synchronized void a(int i2, View view) {
        try {
            if (view.getId() != -1) {
                xi3.f(k, "Trying to add a root view with an explicit id (" + view.getId() + ") already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView.");
            }
            this.a.put(i2, view);
            this.b.put(i2, this.f);
            this.c.put(i2, true);
            view.setId(i2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        this.g.getClass();
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public final void c(View view, int[] iArr) {
        float width = view.getWidth();
        float height = view.getHeight();
        RectF rectF = this.f3682h;
        rectF.set(0.0f, 0.0f, width, height);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF);
        }
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            Matrix matrix2 = view2.getMatrix();
            if (!matrix2.isIdentity()) {
                matrix2.mapRect(rectF);
            }
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
        iArr[0] = Math.round(rectF.left);
        iArr[1] = Math.round(rectF.top);
        iArr[2] = Math.round(rectF.right - rectF.left);
        iArr[3] = Math.round(rectF.bottom - rectF.top);
    }

    public final synchronized void e(int i2, int i3, ReadableArray readableArray) {
        UiThreadUtil.assertOnUiThread();
        View view = (View) this.a.get(i2);
        if (view == null) {
            throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i2 + "] and command " + i3);
        }
        l(i2).receiveCommand(view, i3, readableArray);
    }

    public final synchronized void f(int i2, String str, ReadableArray readableArray) {
        UiThreadUtil.assertOnUiThread();
        View view = (View) this.a.get(i2);
        if (view == null) {
            throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i2 + "] and command " + str);
        }
        l(i2).receiveCommand(view, str, readableArray);
    }

    public final synchronized void g(View view) {
        try {
            UiThreadUtil.assertOnUiThread();
            if (view == null) {
                return;
            }
            if (this.b.get(view.getId()) == null) {
                return;
            }
            if (!this.c.get(view.getId())) {
                l(view.getId()).onDropViewInstance(view);
            }
            ViewManager viewManager = (ViewManager) this.b.get(view.getId());
            if ((view instanceof ViewGroup) && (viewManager instanceof ViewGroupManager)) {
                ViewGroup viewGroup = (ViewGroup) view;
                ViewGroupManager viewGroupManager = (ViewGroupManager) viewManager;
                for (int childCount = viewGroupManager.getChildCount(viewGroup) - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroupManager.getChildAt(viewGroup, childCount);
                    if (childAt == null) {
                        xi3.f(k, "Unable to drop null child view");
                    } else if (this.a.get(childAt.getId()) != null) {
                        g(childAt);
                    }
                }
                viewGroupManager.removeAllViews(viewGroup);
            }
            this.a.remove(view.getId());
            this.b.remove(view.getId());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Set h(int i2) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        if (!this.j.containsKey(Integer.valueOf(i2))) {
            this.j.put(Integer.valueOf(i2), new HashSet());
        }
        return (Set) this.j.get(Integer.valueOf(i2));
    }

    public final synchronized void i(int i2, int[] iArr) {
        UiThreadUtil.assertOnUiThread();
        View view = (View) this.a.get(i2);
        if (view == null) {
            throw new IllegalViewOperationException("No native view for " + i2 + " currently exists");
        }
        View view2 = (View) l55.H(view);
        if (view2 == null) {
            throw new IllegalViewOperationException("Native view " + i2 + " is no longer on screen");
        }
        c(view2, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        c(view, iArr);
        iArr[0] = iArr[0] - i3;
        iArr[1] = iArr[1] - i4;
    }

    public final synchronized void j(int i2, int[] iArr) {
        UiThreadUtil.assertOnUiThread();
        View view = (View) this.a.get(i2);
        if (view == null) {
            throw new IllegalViewOperationException("No native view for " + i2 + " currently exists");
        }
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        iArr[2] = view.getWidth();
        iArr[3] = view.getHeight();
    }

    public final synchronized View k(int i2) {
        View view;
        view = (View) this.a.get(i2);
        if (view == null) {
            throw new IllegalViewOperationException("Trying to resolve view with tag " + i2 + " which doesn't exist");
        }
        return view;
    }

    public final synchronized ViewManager l(int i2) {
        ViewManager viewManager;
        viewManager = (ViewManager) this.b.get(i2);
        if (viewManager == null) {
            throw new IllegalViewOperationException("ViewManager for tag " + i2 + " could not be found.\n");
        }
        return viewManager;
    }

    public final synchronized void m(int i2, int i3) {
        View view = (View) this.a.get(i2);
        if (view == null) {
            throw new RetryableMountingLayerException("Could not find view with tag " + i2);
        }
        view.sendAccessibilityEvent(i3);
    }

    public final synchronized void n(int i2, bl8 bl8Var) {
        UiThreadUtil.assertOnUiThread();
        try {
            l(i2).updateProperties(k(i2), bl8Var);
        } catch (IllegalViewOperationException e) {
            xi3.g(k, "Unable to update properties for view tag " + i2, e);
        }
    }
}
