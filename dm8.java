package defpackage;

import android.view.ViewTreeObserver;
import com.facebook.react.views.virtual.view.ReactVirtualView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dm8 implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dm8(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = ReactVirtualView.K;
                ((ReactVirtualView) obj).r(false);
                break;
            default:
                ((dib) obj).c(null);
                break;
        }
    }
}
