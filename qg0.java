package defpackage;

import android.os.SystemClock;
import com.google.android.material.progressindicator.BaseProgressIndicator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class qg0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseProgressIndicator b;

    public /* synthetic */ qg0(BaseProgressIndicator baseProgressIndicator, int i2) {
        this.a = i2;
        this.b = baseProgressIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        BaseProgressIndicator baseProgressIndicator = this.b;
        switch (i2) {
            case 0:
                int i3 = BaseProgressIndicator.m;
                if (baseProgressIndicator.e > 0) {
                    SystemClock.uptimeMillis();
                }
                baseProgressIndicator.setVisibility(0);
                break;
            default:
                int i4 = BaseProgressIndicator.m;
                ((c13) baseProgressIndicator.getCurrentDrawable()).c(false, false, true);
                if (baseProgressIndicator.getProgressDrawable() == null || !baseProgressIndicator.getProgressDrawable().isVisible()) {
                    if (baseProgressIndicator.getIndeterminateDrawable() == null || !baseProgressIndicator.getIndeterminateDrawable().isVisible()) {
                        baseProgressIndicator.setVisibility(4);
                    }
                }
                break;
        }
    }
}
