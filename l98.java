package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaNodeJNIBase;
import com.facebook.yoga.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import java.util.HashSet;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l98 extends mp5 implements c {
    public String C;
    public final SparseIntArray z = new SparseIntArray();
    public final SparseIntArray A = new SparseIntArray();
    public final HashSet B = new HashSet();

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public l98() {
        C(this);
        this.C = ReactProgressBarViewManager.DEFAULT_STYLE;
    }

    @Override // com.facebook.yoga.c
    public final long a(YogaNodeJNIBase yogaNodeJNIBase, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        ck8 ck8Var = ReactProgressBarViewManager.Companion;
        String str = this.C;
        ck8Var.getClass();
        int iB = ck8.b(str);
        Integer numValueOf = Integer.valueOf(iB);
        HashSet hashSet = this.B;
        boolean zContains = hashSet.contains(numValueOf);
        SparseIntArray sparseIntArray = this.A;
        SparseIntArray sparseIntArray2 = this.z;
        if (!zContains) {
            qba qbaVar = this.d;
            yzb.f(qbaVar);
            ProgressBar progressBarA = ck8.a(iB, qbaVar);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(-2, 0);
            progressBarA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            sparseIntArray2.put(iB, progressBarA.getMeasuredHeight());
            sparseIntArray.put(iB, progressBarA.getMeasuredWidth());
            hashSet.add(Integer.valueOf(iB));
        }
        return h1.u(sparseIntArray.get(iB), sparseIntArray2.get(iB));
    }

    @dk8(name = ReactProgressBarViewManager.PROP_STYLE)
    public final void setStyle(@Nullable String str) {
        if (str == null) {
            str = ReactProgressBarViewManager.DEFAULT_STYLE;
        }
        this.C = str;
    }
}
