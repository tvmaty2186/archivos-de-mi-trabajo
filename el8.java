package defpackage;

import android.view.View;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.views.switchview.ReactSwitch;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaNodeJNIBase;
import com.facebook.yoga.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class el8 extends mp5 implements c {
    public int A;
    public boolean B;
    public int z;

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    @Override // com.facebook.yoga.c
    public final long a(YogaNodeJNIBase yogaNodeJNIBase, float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        yogaMeasureMode.getClass();
        yogaMeasureMode2.getClass();
        if (!this.B) {
            qba qbaVar = this.d;
            yzb.f(qbaVar);
            ReactSwitch reactSwitch = new ReactSwitch(qbaVar);
            reactSwitch.setShowText(false);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            reactSwitch.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            this.z = reactSwitch.getMeasuredWidth();
            this.A = reactSwitch.getMeasuredHeight();
            this.B = true;
        }
        return h1.u(this.z, this.A);
    }
}
