package defpackage;

import android.graphics.Bitmap;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import io.bidmachine.media3.ui.PlayerView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class tc7 implements InvocationHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tc7(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return OfferwallAdapterBridge.tapjoyPlacementListener$lambda$5((OfferwallAdapterBridge) obj2, obj, method, objArr);
            default:
                PlayerView playerView = (PlayerView) obj2;
                int i3 = PlayerView.G;
                if (!method.getName().equals("onImageAvailable")) {
                    return null;
                }
                playerView.o.post(new fr7(8, playerView, (Bitmap) objArr[1]));
                return null;
        }
    }
}
