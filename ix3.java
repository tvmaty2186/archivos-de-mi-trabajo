package defpackage;

import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ix3 implements jc7, e54 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ ix3(int i2, Function1 function1) {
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
            case 6:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 7:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 8:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 9:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 10:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 11:
                if ((obj instanceof jc7) && (obj instanceof e54)) {
                    return Intrinsics.b(getFunctionDelegate(), ((e54) obj).getFunctionDelegate());
                }
                return false;
            case 12:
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
                return (kp2) function1;
            case 1:
                return (a25) function1;
            case 2:
                return (c46) function1;
            case 3:
                return (nd4) function1;
            case 4:
                return (ks6) function1;
            case 5:
                return (ks6) function1;
            case 6:
                return (c35) function1;
            case 7:
                return (ks6) function1;
            case 8:
                return (ks6) function1;
            case 9:
                return (rz7) function1;
            case 10:
                return (rz7) function1;
            case 11:
                return (m49) function1;
            case 12:
                return (d99) function1;
            default:
                return (uqa) function1;
        }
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
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
        }
        return getFunctionDelegate().hashCode();
    }

    @Override // defpackage.jc7
    public final /* synthetic */ void onChanged(Object obj) throws IOException {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((kp2) function1).invoke(obj);
                break;
            case 1:
                ((a25) function1).invoke(obj);
                break;
            case 2:
                ((c46) function1).invoke(obj);
                break;
            case 3:
                ((nd4) function1).invoke(obj);
                break;
            case 4:
                ((ks6) function1).invoke(obj);
                break;
            case 5:
                ((ks6) function1).invoke(obj);
                break;
            case 6:
                ((c35) function1).invoke(obj);
                break;
            case 7:
                ((ks6) function1).invoke(obj);
                break;
            case 8:
                ((ks6) function1).invoke(obj);
                break;
            case 9:
                ((rz7) function1).invoke(obj);
                break;
            case 10:
                ((rz7) function1).invoke(obj);
                break;
            case 11:
                ((m49) function1).invoke(obj);
                break;
            case 12:
                ((d99) function1).invoke(obj);
                break;
            default:
                ((uqa) function1).invoke(obj);
                break;
        }
    }
}
