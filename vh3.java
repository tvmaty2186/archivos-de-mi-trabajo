package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vh3 {
    public static eh4 a(vtb vtbVar, FoldingFeature foldingFeature) {
        dh4 dh4Var;
        nu3 nu3Var;
        int i2;
        foldingFeature.getClass();
        int type = foldingFeature.getType();
        if (type != 1) {
            if (type == 2) {
                dh4Var = dh4.d;
            }
            return null;
        }
        dh4Var = dh4.c;
        int state = foldingFeature.getState();
        if (state != 1) {
            if (state == 2) {
                nu3Var = nu3.d;
            }
            return null;
        }
        nu3Var = nu3.c;
        Rect bounds = foldingFeature.getBounds();
        bounds.getClass();
        int i3 = bounds.left;
        int i4 = bounds.top;
        int i5 = bounds.right;
        int i6 = bounds.bottom;
        if (i3 > i5) {
            gha.i(jl5.e(i3, i5, "Left must be less than or equal to right, left: ", ", right: "));
            return null;
        }
        if (i4 > i6) {
            gha.i(jl5.e(i4, i6, "top must be less than or equal to bottom, top: ", ", bottom: "));
            return null;
        }
        kr0 kr0Var = vtbVar.a;
        kr0Var.getClass();
        Rect rect = new Rect(kr0Var.a, kr0Var.b, kr0Var.c, kr0Var.d);
        int i7 = i6 - i4;
        if ((i7 != 0 || i5 - i3 != 0) && (((i2 = i5 - i3) == rect.width() || i7 == rect.height()) && ((i2 >= rect.width() || i7 >= rect.height()) && (i2 != rect.width() || i7 != rect.height())))) {
            Rect bounds2 = foldingFeature.getBounds();
            bounds2.getClass();
            return new eh4(new kr0(bounds2), dh4Var, nu3Var);
        }
        return null;
    }

    public static qtb b(vtb vtbVar, WindowLayoutInfo windowLayoutInfo) {
        eh4 eh4VarA;
        windowLayoutInfo.getClass();
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        displayFeatures.getClass();
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                foldingFeature.getClass();
                eh4VarA = a(vtbVar, foldingFeature);
            } else {
                eh4VarA = null;
            }
            if (eh4VarA != null) {
                arrayList.add(eh4VarA);
            }
        }
        return new qtb(arrayList);
    }

    public static qtb c(Context context, WindowLayoutInfo windowLayoutInfo) {
        boolean z;
        ctb atbVar;
        vtb vtbVar;
        context.getClass();
        windowLayoutInfo.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            if (i2 < 29 || !(context instanceof Activity)) {
                zg0.v("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
                return null;
            }
            int i3 = wtb.a;
            return b(wtb.a((Activity) context), windowLayoutInfo);
        }
        int i4 = wtb.a;
        if (i2 >= 30) {
            vtbVar = qq1.c(context);
        } else {
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    my5.i("Context ", context, " is not a UiContext");
                    return null;
                }
                z = baseContext instanceof Activity;
                if (z || (baseContext instanceof InputMethodService)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                baseContext.getClass();
            }
            if (z) {
                vtbVar = wtb.a((Activity) baseContext);
            } else {
                if (!(baseContext instanceof InputMethodService)) {
                    throw new IllegalArgumentException(context + " is not a UiContext");
                }
                Object systemService = context.getSystemService("window");
                systemService.getClass();
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                defaultDisplay.getClass();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                Rect rect = new Rect(0, 0, point.x, point.y);
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 30) {
                    atbVar = new btb();
                } else {
                    atbVar = i5 >= 29 ? new atb() : new zsb();
                }
                ktb ktbVarB = atbVar.b();
                ktbVarB.getClass();
                vtbVar = new vtb(rect, ktbVarB);
            }
        }
        return b(vtbVar, windowLayoutInfo);
    }
}
