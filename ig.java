package defpackage;

import android.os.SystemClock;
import android.view.View;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheet;
import io.bidmachine.rendering.internal.view.privacy.c;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ig implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ ig(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                AdjoeBottomSheet.a(function0, view);
                break;
            case 1:
                if (SystemClock.elapsedRealtime() - ji1.b >= 500) {
                    ji1.b = SystemClock.elapsedRealtime();
                    function0.invoke();
                    break;
                }
                break;
            case 2:
                int i3 = c.f3266h;
                function0.getClass();
                function0.invoke();
                break;
            default:
                int i4 = c.f3266h;
                function0.invoke();
                break;
        }
    }
}
