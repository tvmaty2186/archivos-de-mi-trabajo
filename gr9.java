package defpackage;

import android.content.res.ColorStateList;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gr9 implements Cloneable {
    public /* synthetic */ boolean a;
    public /* synthetic */ int[] b;
    public /* synthetic */ Object[] c;
    public /* synthetic */ int d;

    public gr9() {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.b = new int[i5];
        this.c = new Object[i5];
    }

    public final void a(int i2, ColorStateList colorStateList) {
        int i3 = this.d;
        if (i3 != 0 && i2 <= this.b[i3 - 1]) {
            d(i2, colorStateList);
            return;
        }
        if (this.a && i3 >= this.b.length) {
            yk7.d(this);
        }
        int i4 = this.d;
        if (i4 >= this.b.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.b = Arrays.copyOf(this.b, i8);
            this.c = Arrays.copyOf(this.c, i8);
        }
        this.b[i4] = i2;
        this.c[i4] = colorStateList;
        this.d = i4 + 1;
    }

    public final boolean b(int i2) {
        if (this.a) {
            yk7.d(this);
        }
        return abc.j(this.d, i2, this.b) >= 0;
    }

    public final Object c(int i2) {
        Object obj;
        int iJ = abc.j(this.d, i2, this.b);
        if (iJ < 0 || (obj = this.c[iJ]) == yk7.e) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        gr9 gr9Var = (gr9) objClone;
        gr9Var.b = (int[]) this.b.clone();
        gr9Var.c = (Object[]) this.c.clone();
        return gr9Var;
    }

    public final void d(int i2, Object obj) {
        int iJ = abc.j(this.d, i2, this.b);
        if (iJ >= 0) {
            this.c[iJ] = obj;
            return;
        }
        int i3 = ~iJ;
        int i4 = this.d;
        if (i3 < i4) {
            Object[] objArr = this.c;
            if (objArr[i3] == yk7.e) {
                this.b[i3] = i2;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.a && i4 >= this.b.length) {
            yk7.d(this);
            i3 = ~abc.j(this.d, i2, this.b);
        }
        int i5 = this.d;
        if (i5 >= this.b.length) {
            int i6 = (i5 + 1) * 4;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 4;
            this.b = Arrays.copyOf(this.b, i9);
            this.c = Arrays.copyOf(this.c, i9);
        }
        int i10 = this.d;
        if (i10 - i3 != 0) {
            int[] iArr = this.b;
            int i11 = i3 + 1;
            lz.f(i11, i3, i10, iArr, iArr);
            Object[] objArr2 = this.c;
            lz.g(objArr2, i11, objArr2, i3, this.d);
        }
        this.b[i3] = i2;
        this.c[i3] = obj;
        this.d++;
    }

    public final int e() {
        if (this.a) {
            yk7.d(this);
        }
        return this.d;
    }

    public final Object f(int i2) {
        if (this.a) {
            yk7.d(this);
        }
        Object[] objArr = this.c;
        if (i2 < objArr.length) {
            return objArr[i2];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (e() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        int i2 = this.d;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            if (this.a) {
                yk7.d(this);
            }
            sb.append(this.b[i3]);
            sb.append('=');
            Object objF = f(i3);
            if (objF != this) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
