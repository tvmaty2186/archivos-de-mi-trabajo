package defpackage;

import com.facebook.react.bridge.UiThreadUtil;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class eh8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ fh8 b;

    public /* synthetic */ eh8(fh8 fh8Var, int i2) {
        this.a = i2;
        this.b = fh8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        fh8 fh8Var = this.b;
        switch (i2) {
            case 0:
                UiThreadUtil.assertOnUiThread();
                fh8Var.a = new h9c(4);
                return;
            default:
                synchronized (fh8Var.b) {
                    fh8Var.c();
                    Unit unit = Unit.a;
                }
                return;
        }
    }
}
