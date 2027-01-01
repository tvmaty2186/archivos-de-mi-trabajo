package defpackage;

import com.facebook.datasource.c;
import com.facebook.datasource.d;
import com.facebook.datasource.e;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.image.ImageLoaderModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ys4 extends d {
    public final /* synthetic */ ImageLoaderModule a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Promise c;

    public ys4(ImageLoaderModule imageLoaderModule, int i2, Promise promise) {
        this.a = imageLoaderModule;
        this.b = i2;
        this.c = promise;
    }

    @Override // com.facebook.datasource.d
    public final void d(e eVar) {
        try {
            this.a.removeRequest(this.b);
            c cVar = (c) eVar;
            this.c.reject("E_PREFETCH_FAILURE", cVar.c());
            cVar.close();
        } catch (Throwable th) {
            eVar.close();
            throw th;
        }
    }

    @Override // com.facebook.datasource.d
    public final void e(c cVar) {
        Promise promise = this.c;
        if (cVar.f()) {
            try {
                this.a.removeRequest(this.b);
                promise.resolve(Boolean.TRUE);
            } catch (Exception e) {
                promise.reject("E_PREFETCH_FAILURE", e);
            } finally {
                cVar.close();
            }
        }
    }
}
