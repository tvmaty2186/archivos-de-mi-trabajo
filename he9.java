package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class he9 implements jc7, e54 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ he9(int i2, Function1 function1) {
        this.a = i2;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 2:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 3:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 4:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 5:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // defpackage.e54
    public final x44 getFunctionDelegate() {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return function1;
    }

    public final int hashCode() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // defpackage.jc7
    public final /* synthetic */ void onChanged(Object obj) {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(obj);
                break;
            case 1:
                function1.invoke(obj);
                break;
            case 2:
                function1.invoke(obj);
                break;
            case 3:
                function1.invoke(obj);
                break;
            case 4:
                function1.invoke(obj);
                break;
            case 5:
                function1.invoke(obj);
                break;
            default:
                function1.invoke(obj);
                break;
        }
    }
}
