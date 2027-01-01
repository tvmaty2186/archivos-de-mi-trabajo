package defpackage;

import android.webkit.ValueCallback;
import com.applovin.impl.x4;
import com.facebook.react.bridge.Callback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xx3 implements ValueCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xx3(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Callback) obj2).invoke((Boolean) obj);
                break;
            default:
                ((x4) obj2).b((String) obj);
                break;
        }
    }
}
