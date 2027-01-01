package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.bk8;
import defpackage.cga;
import defpackage.dga;
import defpackage.ei8;
import defpackage.jh8;
import defpackage.xi3;
import java.util.EnumSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final float[] a = new float[2];
    public static final PointF b = new PointF();
    public static final float[] c = new float[2];
    public static final Matrix d = new Matrix();

    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(float f, float f2, ViewGroup viewGroup, float[] fArr) {
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        fArr[0] = f;
        fArr[1] = f2;
        View viewC = c(fArr, viewGroup, null);
        if (viewC != 0) {
            while (viewC != 0 && viewC.getId() <= 0) {
                Object parent = viewC.getParent();
                viewC = parent instanceof View ? (View) parent : 0;
            }
            if (viewC != 0) {
                return viewC instanceof jh8 ? ((jh8) viewC).d(fArr[0], fArr[1]) : viewC.getId();
            }
        }
        return id;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
    
        if (((android.view.ViewGroup) r12).getClipChildren() != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.view.View b(float[] r11, android.view.View r12, java.util.EnumSet r13, java.util.List r14) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.a.b(float[], android.view.View, java.util.EnumSet, java.util.List):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View c(float[] fArr, View view, List list) {
        PointerEvents pointerEvents = view instanceof bk8 ? ((bk8) view).getPointerEvents() : PointerEvents.AUTO;
        if (!view.isEnabled()) {
            int i2 = dga.$EnumSwitchMapping$0[pointerEvents.ordinal()];
            if (i2 == 1) {
                pointerEvents = PointerEvents.BOX_NONE;
            } else if (i2 == 2) {
                pointerEvents = PointerEvents.NONE;
            }
        }
        int i3 = dga.$EnumSwitchMapping$0[pointerEvents.ordinal()];
        if (i3 == 2) {
            EnumSet enumSetOf = EnumSet.of(TouchTargetHelper$TouchTargetReturnType.SELF);
            enumSetOf.getClass();
            View viewB = b(fArr, view, enumSetOf, list);
            if (viewB != null && list != null) {
                list.add(new cga(view.getId(), view));
            }
            return viewB;
        }
        if (i3 == 3) {
            return null;
        }
        if (i3 != 4) {
            if (pointerEvents != PointerEvents.AUTO) {
                xi3.o("ReactNative", "Unknown pointer event type: " + pointerEvents);
            }
            EnumSet enumSetOf2 = EnumSet.of(TouchTargetHelper$TouchTargetReturnType.SELF, TouchTargetHelper$TouchTargetReturnType.CHILD);
            enumSetOf2.getClass();
            View viewB2 = b(fArr, view, enumSetOf2, list);
            if (viewB2 != null && list != null) {
                list.add(new cga(view.getId(), view));
            }
            return viewB2;
        }
        EnumSet enumSetOf3 = EnumSet.of(TouchTargetHelper$TouchTargetReturnType.CHILD);
        enumSetOf3.getClass();
        View viewB3 = b(fArr, view, enumSetOf3, list);
        if (viewB3 != null) {
            if (list != null) {
                list.add(new cga(view.getId(), view));
            }
            return viewB3;
        }
        if (!(view instanceof jh8) || !d(view, fArr[0], fArr[1]) || ((jh8) view).d(fArr[0], fArr[1]) == view.getId()) {
            return null;
        }
        if (list != null) {
            list.add(new cga(view.getId(), view));
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(View view, float f, float f2) {
        ei8 ei8Var = view instanceof ei8 ? (ei8) view : null;
        Rect hitSlopRect = ei8Var != null ? ei8Var.getHitSlopRect() : null;
        if (hitSlopRect != null) {
            return f >= ((float) (-hitSlopRect.left)) && f < ((float) (view.getWidth() + hitSlopRect.right)) && f2 >= ((float) (-hitSlopRect.top)) && f2 < ((float) (view.getHeight() + hitSlopRect.bottom));
        }
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }
}
