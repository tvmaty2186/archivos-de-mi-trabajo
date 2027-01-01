package defpackage;

import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ty extends AbstractMap implements Cloneable {
    public int a;
    public Object[] b;

    public static ty b() {
        return new ty();
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ty clone() {
        try {
            ty tyVar = (ty) super.clone();
            Object[] objArr = this.b;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                tyVar.b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return tyVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final int c(Object obj) {
        int i2 = this.a << 1;
        Object[] objArr = this.b;
        for (int i3 = 0; i3 < i2; i3 += 2) {
            Object obj2 = objArr[i3];
            if (obj == null) {
                if (obj2 == null) {
                    return i3;
                }
            } else {
                if (obj.equals(obj2)) {
                    return i3;
                }
            }
        }
        return -2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.a = 0;
        this.b = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return -2 != c(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i2 = this.a << 1;
        Object[] objArr = this.b;
        for (int i3 = 1; i3 < i2; i3 += 2) {
            Object obj2 = objArr[i3];
            if (obj == null) {
                if (obj2 == null) {
                    return true;
                }
            } else {
                if (obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Object d(int i2) {
        int i3 = this.a << 1;
        if (i2 < 0 || i2 >= i3) {
            return null;
        }
        int i4 = i2 + 1;
        Object obj = i4 < 0 ? null : this.b[i4];
        Object[] objArr = this.b;
        int i5 = (i3 - i2) - 2;
        if (i5 != 0) {
            System.arraycopy(objArr, i2 + 2, objArr, i2, i5);
        }
        this.a--;
        Object[] objArr2 = this.b;
        objArr2[i3 - 2] = null;
        objArr2[i3 - 1] = null;
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new oy(this, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int iC = c(obj) + 1;
        if (iC < 0) {
            return null;
        }
        return this.b[iC];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iC = c(obj) >> 1;
        if (iC == -1) {
            iC = this.a;
        }
        if (iC < 0) {
            kd4.l();
            return null;
        }
        int i2 = iC + 1;
        if (i2 < 0) {
            kd4.l();
            return null;
        }
        Object[] objArr = this.b;
        int i3 = i2 << 1;
        int length = objArr == null ? 0 : objArr.length;
        if (i3 > length) {
            int i4 = (length / 2) * 3;
            int i5 = i4 + 1;
            if (i5 % 2 != 0) {
                i5 = i4 + 2;
            }
            if (i5 >= i3) {
                i3 = i5;
            }
            if (i3 == 0) {
                this.b = null;
            } else {
                int i6 = this.a;
                if (i6 == 0 || i3 != objArr.length) {
                    Object[] objArr2 = new Object[i3];
                    this.b = objArr2;
                    if (i6 != 0) {
                        System.arraycopy(objArr, 0, objArr2, 0, i6 << 1);
                    }
                }
            }
        }
        int i7 = iC << 1;
        int i8 = i7 + 1;
        Object obj3 = i8 >= 0 ? this.b[i8] : null;
        Object[] objArr3 = this.b;
        objArr3[i7] = obj;
        objArr3[i8] = obj2;
        if (i2 > this.a) {
            this.a = i2;
        }
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return d(c(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.a;
    }
}
