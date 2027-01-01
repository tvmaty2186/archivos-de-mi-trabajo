package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Build;
import android.view.ViewGroup;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;
import razerdp.basepopup.a;
import razerdp.util.log.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class os7 implements ns7, utb {
    public static Typeface c(String str, pv3 pv3Var, int i2) {
        if (i2 == 0 && Intrinsics.b(pv3Var, pv3.d) && (str == null || str.length() == 0)) {
            Typeface typeface = Typeface.DEFAULT;
            typeface.getClass();
            return typeface;
        }
        Typeface typefaceCreate = Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), pv3Var.a, i2 == 1);
        typefaceCreate.getClass();
        return typefaceCreate;
    }

    @Override // defpackage.ns7
    public Typeface a(pv3 pv3Var, int i2) {
        pv3Var.getClass();
        return c(null, pv3Var, i2);
    }

    @Override // defpackage.utb
    public void b(ViewGroup.LayoutParams layoutParams, a aVar) {
        int iB;
        Activity activity;
        if (!(layoutParams instanceof WindowManager.LayoutParams) || aVar == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28 && (activity = aVar.a.d) != null) {
            layoutParams2.layoutInDisplayCutoutMode = activity.getWindow().getAttributes().layoutInDisplayCutoutMode;
        }
        if ((aVar.f4029i & 8) != 0) {
            b.e("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
            if (i2 >= 28 && ((iB = aVar.b()) == 48 || iB == 80)) {
                layoutParams2.layoutInDisplayCutoutMode = 1;
            }
        }
        layoutParams2.flags |= 33555200;
    }

    @Override // defpackage.ns7
    public Typeface e(f74 f74Var, pv3 pv3Var, int i2) {
        f74Var.getClass();
        pv3Var.getClass();
        return c(null, pv3Var, i2);
    }
}
