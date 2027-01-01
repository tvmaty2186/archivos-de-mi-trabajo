package defpackage;

import com.newleaf.app.android.victor.view.floatview.BaseFloatView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class de0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseFloatView b;

    public /* synthetic */ de0(BaseFloatView baseFloatView, int i2) {
        this.a = i2;
        this.b = baseFloatView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        BaseFloatView baseFloatView = this.b;
        switch (i2) {
            case 0:
                BaseFloatView.a(baseFloatView);
                break;
            default:
                int i3 = BaseFloatView.z;
                baseFloatView.a = baseFloatView.getWidth();
                baseFloatView.b = baseFloatView.getHeight();
                baseFloatView.d = baseFloatView.getTopAvoidHeight();
                break;
        }
    }
}
