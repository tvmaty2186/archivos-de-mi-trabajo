package defpackage;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gl9 {
    public int[] a;
    public Object[] b;
    public int c;

    public final int a(int i2, Object obj) {
        obj.getClass();
        int i3 = this.c;
        if (i3 == 0) {
            return -1;
        }
        int i4 = yk7.i(i3, i2, this.a);
        if (i4 < 0 || Intrinsics.b(obj, this.b[i4 << 1])) {
            return i4;
        }
        int i5 = i4 + 1;
        while (i5 < i3 && this.a[i5] == i2) {
            if (Intrinsics.b(obj, this.b[i5 << 1])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = i4 - 1; i6 >= 0 && this.a[i6] == i2; i6--) {
            if (Intrinsics.b(obj, this.b[i6 << 1])) {
                return i6;
            }
        }
        return ~i5;
    }

    public final int b() {
        int i2 = this.c;
        if (i2 == 0) {
            return -1;
        }
        int i3 = yk7.i(i2, 0, this.a);
        if (i3 < 0 || this.b[i3 << 1] == null) {
            return i3;
        }
        int i4 = i3 + 1;
        while (i4 < i2 && this.a[i4] == 0) {
            if (this.b[i4 << 1] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = i3 - 1; i5 >= 0 && this.a[i5] == 0; i5--) {
            if (this.b[i5 << 1] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this != obj) {
            try {
                if (!(obj instanceof gl9)) {
                    if ((obj instanceof Map) && this.c == ((Map) obj).size()) {
                        int i3 = this.c;
                        for (0; i2 < i3; i2 + 1) {
                            Object[] objArr = this.b;
                            int i4 = i2 << 1;
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr[i4 + 1];
                            Object obj4 = ((Map) obj).get(obj2);
                            if (obj3 == null) {
                                i2 = (obj4 == null && ((Map) obj).containsKey(obj2)) ? i2 + 1 : 0;
                            } else if (obj3.equals(obj4)) {
                            }
                        }
                    }
                    return false;
                }
                gl9 gl9Var = (gl9) obj;
                int i5 = this.c;
                if (i5 == gl9Var.c) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        Object[] objArr2 = this.b;
                        int i7 = i6 << 1;
                        Object obj5 = objArr2[i7];
                        Object obj6 = objArr2[i7 + 1];
                        int iB = obj5 == null ? gl9Var.b() : gl9Var.a(obj5.hashCode(), obj5);
                        Object obj7 = iB >= 0 ? gl9Var.b[(iB << 1) + 1] : null;
                        if (obj6 == null) {
                            if (obj7 == null) {
                                if ((obj5 == null ? gl9Var.b() : gl9Var.a(obj5.hashCode(), obj5)) >= 0) {
                                }
                            }
                        } else if (obj6.equals(obj7)) {
                        }
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        Object[] objArr = this.b;
        int i2 = this.c;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        int i2 = this.c;
        if (i2 <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(i2 * 28);
        sb.append('{');
        int i3 = this.c;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            int i5 = i4 << 1;
            Object obj = this.b[i5];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.b[i5 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
