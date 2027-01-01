package defpackage;

import com.google.common.reflect.TypeToken;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class oma {
    public final Type[] a;
    public final boolean b;

    public oma(Type[] typeArr, boolean z) {
        this.a = typeArr;
        this.b = z;
    }

    public final boolean a(Type type) {
        Type[] typeArr = this.a;
        int length = typeArr.length;
        int i2 = 0;
        while (true) {
            boolean z = this.b;
            if (i2 >= length) {
                return !z;
            }
            if (TypeToken.of(typeArr[i2]).isSubtypeOf(type) == z) {
                return z;
            }
            i2++;
        }
    }
}
