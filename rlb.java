package defpackage;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.floatview.WatchTaskRetractGuideView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rlb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ rlb(KeyEvent.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i2) {
            case 0:
                WatchTaskRetractGuideView watchTaskRetractGuideView = (WatchTaskRetractGuideView) callback;
                return z02.c(LayoutInflater.from(watchTaskRetractGuideView.getContext()), R.layout.view_watch_task_retract_guide, watchTaskRetractGuideView, true);
            default:
                wmb wmbVar = (wmb) callback;
                w7b w7bVarC = z02.c(wmbVar.getLayoutInflater(), R.layout.dialog_web_check_in_layout, null, false);
                wmbVar.setContentView(w7bVarC.d);
                return w7bVarC;
        }
    }
}
