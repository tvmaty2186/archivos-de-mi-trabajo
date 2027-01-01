package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.permissions.PermissionsModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wo7 implements Callback {
    public final /* synthetic */ Promise a;
    public final /* synthetic */ PermissionsModule b;
    public final /* synthetic */ String c;

    public wo7(Promise promise, PermissionsModule permissionsModule, String str) {
        this.a = promise;
        this.b = permissionsModule;
        this.c = str;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object... objArr) {
        objArr.getClass();
        Object obj = objArr[0];
        obj.getClass();
        int[] iArr = (int[]) obj;
        int length = iArr.length;
        Promise promise = this.a;
        PermissionsModule permissionsModule = this.b;
        if (length != 0 && iArr[0] == 0) {
            promise.resolve(permissionsModule.GRANTED);
            return;
        }
        Object obj2 = objArr[1];
        obj2.getClass();
        if (((qo7) obj2).shouldShowRequestPermissionRationale(this.c)) {
            promise.resolve(permissionsModule.DENIED);
        } else {
            promise.resolve(permissionsModule.NEVER_ASK_AGAIN);
        }
    }
}
