package defpackage;

import android.os.Trace;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.yoga.YogaDirection;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class woa extends yoa {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final /* synthetic */ zoa g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public woa(zoa zoaVar, int i2, int i3, int i4, int i5, int i6, int i7, YogaDirection yogaDirection) {
        super(i3);
        this.g = zoaVar;
        this.b = i2;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i7;
        rv.e(i3, "updateLayout");
    }

    @Override // defpackage.voa
    public final void execute() {
        rv.F(this.a, "updateLayout");
        mx6 mx6Var = this.g.b;
        int i2 = this.b;
        int i3 = this.a;
        int i4 = this.c;
        int i5 = this.d;
        int i6 = this.e;
        int i7 = this.f;
        synchronized (mx6Var) {
            UiThreadUtil.assertOnUiThread();
            ArrayList arrayList = new ArrayList();
            arrayList.add("parentTag: " + String.valueOf(i2));
            arrayList.add("tag: " + String.valueOf(i3));
            Trace.beginSection(rv.r0("NativeViewHierarchyManager_updateLayout".concat("")));
            try {
                View viewK = mx6Var.k(i3);
                viewK.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
                ViewParent parent = viewK.getParent();
                if (parent instanceof h09) {
                    parent.requestLayout();
                }
                if (mx6Var.c.get(i2)) {
                    if (mx6Var.f3683i) {
                        mx6Var.g.getClass();
                        LegacyArchitectureLogLevel.ERROR.getClass();
                    }
                    viewK.layout(i4, i5, i6 + i4, i7 + i5);
                } else {
                    NativeModule nativeModule = (ViewManager) mx6Var.b.get(i2);
                    if (!(nativeModule instanceof rq4)) {
                        throw new IllegalViewOperationException("Trying to use view with tag " + i2 + " as a parent, but its Manager doesn't implement IViewManagerWithChildren");
                    }
                    rq4 rq4Var = (rq4) nativeModule;
                    if (rq4Var != null && !rq4Var.needsCustomLayoutForChildren()) {
                        if (mx6Var.f3683i) {
                            mx6Var.g.getClass();
                            LegacyArchitectureLogLevel.ERROR.getClass();
                        }
                        viewK.layout(i4, i5, i6 + i4, i7 + i5);
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }
}
