package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.profile.report.ReportActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class xs8 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReportActivity b;

    public /* synthetic */ xs8(ReportActivity reportActivity, int i2) {
        this.a = i2;
        this.b = reportActivity;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.a;
        ReportActivity reportActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = ReportActivity.L;
                if (z) {
                    reportActivity.N();
                }
                break;
            default:
                if (z) {
                    int i4 = ReportActivity.L;
                    reportActivity.N();
                }
                break;
        }
    }
}
