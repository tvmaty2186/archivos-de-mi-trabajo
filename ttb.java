package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import razerdp.basepopup.a;
import razerdp.util.log.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ttb implements utb {
    @Override // defpackage.utb
    public final void b(ViewGroup.LayoutParams layoutParams, a aVar) {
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
        int fitInsetsTypes = layoutParams2.getFitInsetsTypes();
        if ((aVar.f4029i & 8) != 0) {
            b.e("WindowManagerProxy", "applyHelper  >>>  覆盖状态栏");
            if (i2 >= 28 && ((iB = aVar.b()) == 48 || iB == 80)) {
                layoutParams2.layoutInDisplayCutoutMode = 1;
            }
        }
        layoutParams2.setFitInsetsTypes((~WindowInsets.Type.statusBars()) & fitInsetsTypes & (~WindowInsets.Type.navigationBars()));
    }
}
