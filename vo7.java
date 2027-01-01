package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.permissions.PermissionsModule;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vo7 implements Callback {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ WritableNativeMap b;
    public final /* synthetic */ PermissionsModule c;
    public final /* synthetic */ Promise d;

    public vo7(ArrayList arrayList, WritableNativeMap writableNativeMap, PermissionsModule permissionsModule, Promise promise) {
        this.a = arrayList;
        this.b = writableNativeMap;
        this.c = permissionsModule;
        this.d = promise;
    }

    @Override // com.facebook.react.bridge.Callback
    public final void invoke(Object... objArr) {
        objArr.getClass();
        int i2 = 0;
        Object obj = objArr[0];
        obj.getClass();
        int[] iArr = (int[]) obj;
        Object obj2 = objArr[1];
        obj2.getClass();
        qo7 qo7Var = (qo7) obj2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        while (true) {
            WritableNativeMap writableNativeMap = this.b;
            if (i2 >= size) {
                this.d.resolve(writableNativeMap);
                return;
            }
            Object obj3 = arrayList.get(i2);
            obj3.getClass();
            String str = (String) obj3;
            int length = iArr.length;
            PermissionsModule permissionsModule = this.c;
            if (length > i2 && iArr[i2] == 0) {
                writableNativeMap.putString(str, permissionsModule.GRANTED);
            } else if (qo7Var.shouldShowRequestPermissionRationale(str)) {
                writableNativeMap.putString(str, permissionsModule.DENIED);
            } else {
                writableNativeMap.putString(str, permissionsModule.NEVER_ASK_AGAIN);
            }
            i2++;
        }
    }
}
