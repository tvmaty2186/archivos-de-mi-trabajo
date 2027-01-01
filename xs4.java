package defpackage;

import com.facebook.datasource.c;
import com.facebook.datasource.d;
import com.facebook.datasource.e;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xs4 extends d {
    public final /* synthetic */ int a;
    public final /* synthetic */ Promise b;

    public /* synthetic */ xs4(Promise promise, int i2) {
        this.a = i2;
        this.b = promise;
    }

    @Override // com.facebook.datasource.d
    public final void d(e eVar) {
        int i2 = this.a;
        Promise promise = this.b;
        switch (i2) {
            case 0:
                promise.reject("E_GET_SIZE_FAILURE", ((c) eVar).c());
                break;
            default:
                promise.reject("E_GET_SIZE_FAILURE", ((c) eVar).c());
                break;
        }
    }

    @Override // com.facebook.datasource.d
    public final void e(c cVar) {
        int i2 = this.a;
        Promise promise = this.b;
        switch (i2) {
            case 0:
                if (cVar.f()) {
                    u62 u62Var = (u62) cVar.getResult();
                    try {
                        if (u62Var == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        try {
                            za1 za1Var = (za1) u62Var.r();
                            WritableMap writableMapCreateMap = Arguments.createMap();
                            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                            readableMapBuilder.put(TJAdUnitConstants.String.WIDTH, za1Var.getWidth());
                            readableMapBuilder.put(TJAdUnitConstants.String.HEIGHT, za1Var.getHeight());
                            promise.resolve(writableMapCreateMap);
                            break;
                        } catch (Exception e) {
                            promise.reject("E_GET_SIZE_FAILURE", e);
                        }
                        return;
                    } finally {
                        u62Var.close();
                    }
                }
                return;
            default:
                if (cVar.f()) {
                    u62 u62Var2 = (u62) cVar.getResult();
                    try {
                        if (u62Var2 == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        try {
                            za1 za1Var2 = (za1) u62Var2.r();
                            WritableMap writableMapCreateMap2 = Arguments.createMap();
                            ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                            readableMapBuilder2.put(TJAdUnitConstants.String.WIDTH, za1Var2.getWidth());
                            readableMapBuilder2.put(TJAdUnitConstants.String.HEIGHT, za1Var2.getHeight());
                            promise.resolve(writableMapCreateMap2);
                            break;
                        } catch (Exception e2) {
                            promise.reject("E_GET_SIZE_FAILURE", e2);
                        }
                        return;
                    } finally {
                        u62Var2.close();
                    }
                }
                return;
        }
    }
}
