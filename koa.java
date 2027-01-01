package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.d;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManager;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class koa extends yoa {
    public final /* synthetic */ int b = 1;
    public final /* synthetic */ zoa c;
    public final Object d;
    public final Serializable e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public koa(zoa zoaVar, qba qbaVar, int i2, String str, bl8 bl8Var) {
        super(i2);
        this.c = zoaVar;
        this.d = qbaVar;
        this.e = str;
        this.f = bl8Var;
        rv.e(i2, "createView");
    }

    @Override // defpackage.voa
    public final void execute() {
        switch (this.b) {
            case 0:
                rv.F(this.a, "createView");
                mx6 mx6Var = this.c.b;
                qba qbaVar = (qba) this.d;
                int i2 = this.a;
                String str = (String) this.e;
                bl8 bl8Var = (bl8) this.f;
                synchronized (mx6Var) {
                    UiThreadUtil.assertOnUiThread();
                    d dVar = new d("NativeViewHierarchyManager_createView");
                    dVar.h("tag", String.valueOf(i2));
                    dVar.i(str, "className");
                    dVar.j();
                    try {
                        ViewManager viewManagerA = mx6Var.d.a(str);
                        mx6Var.a.put(i2, viewManagerA.createView(i2, qbaVar, bl8Var, null, mx6Var.e));
                        mx6Var.b.put(i2, viewManagerA);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                return;
            default:
                mx6 mx6Var2 = this.c.b;
                int i3 = this.a;
                int[] iArr = (int[]) this.d;
                y5b[] y5bVarArr = (y5b[]) this.e;
                int[] iArr2 = (int[]) this.f;
                synchronized (mx6Var2) {
                    UiThreadUtil.assertOnUiThread();
                    Set setH = mx6Var2.h(i3);
                    ViewGroup viewGroup = (ViewGroup) mx6Var2.a.get(i3);
                    ViewGroupManager viewGroupManager = (ViewGroupManager) mx6Var2.l(i3);
                    if (viewGroup == null) {
                        throw new IllegalViewOperationException("Trying to manageChildren view with tag " + i3 + " which doesn't exist\n detail: " + mx6.d(viewGroup, viewGroupManager, iArr, y5bVarArr, iArr2));
                    }
                    int childCount = viewGroupManager.getChildCount(viewGroup);
                    if (iArr != null) {
                        int length = iArr.length - 1;
                        while (true) {
                            if (length < 0) {
                                break;
                            }
                            int i4 = iArr[length];
                            if (i4 < 0) {
                                throw new IllegalViewOperationException("Trying to remove a negative view index:" + i4 + " view tag: " + i3 + "\n detail: " + mx6.d(viewGroup, viewGroupManager, iArr, y5bVarArr, iArr2));
                            }
                            if (viewGroupManager.getChildAt(viewGroup, i4) == null) {
                                if (mx6Var2.c.get(i3) && viewGroupManager.getChildCount(viewGroup) == 0) {
                                    return;
                                }
                                throw new IllegalViewOperationException("Trying to remove a view index above child count " + i4 + " view tag: " + i3 + "\n detail: " + mx6.d(viewGroup, viewGroupManager, iArr, y5bVarArr, iArr2));
                            }
                            if (i4 >= childCount) {
                                throw new IllegalViewOperationException("Trying to remove an out of order view index:" + i4 + " view tag: " + i3 + "\n detail: " + mx6.d(viewGroup, viewGroupManager, iArr, y5bVarArr, iArr2));
                            }
                            viewGroupManager.getChildAt(viewGroup, i4);
                            if (mx6Var2.f3683i) {
                                mx6Var2.g.getClass();
                                LegacyArchitectureLogLevel.ERROR.getClass();
                            }
                            viewGroupManager.removeViewAt(viewGroup, i4);
                            length--;
                            childCount = i4;
                        }
                    }
                    if (iArr2 != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= iArr2.length) {
                                break;
                            }
                            int i6 = iArr2[i5];
                            View view = (View) mx6Var2.a.get(i6);
                            if (view == null) {
                                throw new IllegalViewOperationException("Trying to destroy unknown view tag: " + i6 + "\n detail: " + mx6.d(viewGroup, viewGroupManager, iArr, y5bVarArr, iArr2));
                            }
                            if (mx6Var2.f3683i) {
                                mx6Var2.g.getClass();
                                LegacyArchitectureLogLevel.ERROR.getClass();
                            }
                            mx6Var2.g(view);
                            i5++;
                        }
                    }
                    if (y5bVarArr != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 >= y5bVarArr.length) {
                                break;
                            }
                            y5b y5bVar = y5bVarArr[i7];
                            View view2 = (View) mx6Var2.a.get(y5bVar.a);
                            if (view2 == null) {
                                throw new IllegalViewOperationException("Trying to add unknown view tag: " + y5bVar.a + "\n detail: " + mx6.d(viewGroup, viewGroupManager, iArr, y5bVarArr, iArr2));
                            }
                            int i8 = y5bVar.b;
                            if (!setH.isEmpty()) {
                                i8 = 0;
                                int i9 = 0;
                                while (i8 < viewGroup.getChildCount() && i9 != y5bVar.b) {
                                    if (!setH.contains(Integer.valueOf(viewGroup.getChildAt(i8).getId()))) {
                                        i9++;
                                    }
                                    i8++;
                                }
                            }
                            viewGroupManager.addView(viewGroup, view2, i8);
                            i7++;
                        }
                    }
                    if (setH.isEmpty()) {
                        mx6Var2.j.remove(Integer.valueOf(i3));
                    }
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public koa(zoa zoaVar, int i2, int[] iArr, y5b[] y5bVarArr, int[] iArr2) {
        super(i2);
        this.c = zoaVar;
        this.d = iArr;
        this.e = y5bVarArr;
        this.f = iArr2;
    }
}
