package defpackage;

import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSBundleLoaderDelegate;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zn5 extends JSBundleLoader {
    public final AtomicReference a = new AtomicReference();

    @Override // com.facebook.react.bridge.JSBundleLoader
    public final String loadScript(JSBundleLoaderDelegate jSBundleLoaderDelegate) {
        jSBundleLoaderDelegate.getClass();
        Object obj = this.a.get();
        if (obj != null) {
            return ((JSBundleLoader) obj).loadScript(jSBundleLoaderDelegate);
        }
        j2b.h("Initial bundle loader must be bound before ReactHost start/reload");
        return null;
    }
}
