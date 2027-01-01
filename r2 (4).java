package com.google.common.collect;

import defpackage.tv;
import defpackage.xz8;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r2 {
    public final Object a;
    public int b;
    public int c;
    public long d;
    public int e;
    public r2 f;
    public r2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r2 f1090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r2 f1091i;

    public r2(Object obj, int i2) {
        xz8.i(i2 > 0);
        this.a = obj;
        this.b = i2;
        this.d = i2;
        this.c = 1;
        this.e = 1;
        this.f = null;
        this.g = null;
    }

    public final r2 a(Comparator comparator, Object obj, int i2, int[] iArr) {
        int iCompare = comparator.compare(obj, this.a);
        if (iCompare < 0) {
            r2 r2Var = this.f;
            if (r2Var == null) {
                iArr[0] = 0;
                b(i2, obj);
                return this;
            }
            int i3 = r2Var.e;
            r2 r2VarA = r2Var.a(comparator, obj, i2, iArr);
            this.f = r2VarA;
            if (iArr[0] == 0) {
                this.c++;
            }
            this.d += (long) i2;
            if (r2VarA.e != i3) {
                return i();
            }
        } else {
            if (iCompare <= 0) {
                int i4 = this.b;
                iArr[0] = i4;
                long j = i2;
                xz8.i(((long) i4) + j <= 2147483647L);
                this.b += i2;
                this.d += j;
                return this;
            }
            r2 r2Var2 = this.g;
            if (r2Var2 == null) {
                iArr[0] = 0;
                c(i2, obj);
                return this;
            }
            int i5 = r2Var2.e;
            r2 r2VarA2 = r2Var2.a(comparator, obj, i2, iArr);
            this.g = r2VarA2;
            if (iArr[0] == 0) {
                this.c++;
            }
            this.d += (long) i2;
            if (r2VarA2.e != i5) {
                return i();
            }
        }
        return this;
    }

    public final void b(int i2, Object obj) {
        this.f = new r2(obj, i2);
        r2 r2Var = this.f1090h;
        Objects.requireNonNull(r2Var);
        TreeMultiset.successor(r2Var, this.f, this);
        this.e = Math.max(2, this.e);
        this.c++;
        this.d += (long) i2;
    }

    public final void c(int i2, Object obj) {
        r2 r2Var = new r2(obj, i2);
        this.g = r2Var;
        r2 r2Var2 = this.f1091i;
        Objects.requireNonNull(r2Var2);
        TreeMultiset.successor(this, r2Var, r2Var2);
        this.e = Math.max(2, this.e);
        this.c++;
        this.d += (long) i2;
    }

    public final int d() {
        r2 r2Var = this.f;
        int i2 = r2Var == null ? 0 : r2Var.e;
        r2 r2Var2 = this.g;
        return i2 - (r2Var2 != null ? r2Var2.e : 0);
    }

    public final r2 e(Comparator comparator, Object obj) {
        int iCompare = comparator.compare(obj, this.a);
        if (iCompare < 0) {
            r2 r2Var = this.f;
            if (r2Var != null) {
                return (r2) tv.n(r2Var.e(comparator, obj), this);
            }
        } else if (iCompare != 0) {
            r2 r2Var2 = this.g;
            if (r2Var2 == null) {
                return null;
            }
            return r2Var2.e(comparator, obj);
        }
        return this;
    }

    public final int f(Comparator comparator, Object obj) {
        int iCompare = comparator.compare(obj, this.a);
        if (iCompare < 0) {
            r2 r2Var = this.f;
            if (r2Var == null) {
                return 0;
            }
            return r2Var.f(comparator, obj);
        }
        if (iCompare <= 0) {
            return this.b;
        }
        r2 r2Var2 = this.g;
        if (r2Var2 == null) {
            return 0;
        }
        return r2Var2.f(comparator, obj);
    }

    public final r2 g() {
        int i2 = this.b;
        this.b = 0;
        r2 r2Var = this.f1090h;
        Objects.requireNonNull(r2Var);
        r2 r2Var2 = this.f1091i;
        Objects.requireNonNull(r2Var2);
        TreeMultiset.successor(r2Var, r2Var2);
        r2 r2Var3 = this.f;
        r2 r2Var4 = this.g;
        if (r2Var3 == null) {
            return r2Var4;
        }
        if (r2Var4 == null) {
            return r2Var3;
        }
        if (r2Var3.e >= r2Var4.e) {
            r2 r2Var5 = this.f1090h;
            Objects.requireNonNull(r2Var5);
            r2Var5.f = this.f.m(r2Var5);
            r2Var5.g = this.g;
            r2Var5.c = this.c - 1;
            r2Var5.d = this.d - ((long) i2);
            return r2Var5.i();
        }
        r2 r2Var6 = this.f1091i;
        Objects.requireNonNull(r2Var6);
        r2Var6.g = this.g.n(r2Var6);
        r2Var6.f = this.f;
        r2Var6.c = this.c - 1;
        r2Var6.d = this.d - ((long) i2);
        return r2Var6.i();
    }

    public final r2 h(Comparator comparator, Object obj) {
        int iCompare = comparator.compare(obj, this.a);
        if (iCompare > 0) {
            r2 r2Var = this.g;
            if (r2Var != null) {
                return (r2) tv.n(r2Var.h(comparator, obj), this);
            }
        } else if (iCompare != 0) {
            r2 r2Var2 = this.f;
            if (r2Var2 == null) {
                return null;
            }
            return r2Var2.h(comparator, obj);
        }
        return this;
    }

    public final r2 i() {
        int iD = d();
        if (iD == -2) {
            Objects.requireNonNull(this.g);
            if (this.g.d() > 0) {
                this.g = this.g.p();
            }
            return o();
        }
        if (iD != 2) {
            k();
            return this;
        }
        Objects.requireNonNull(this.f);
        if (this.f.d() < 0) {
            this.f = this.f.o();
        }
        return p();
    }

    public final void j() {
        this.c = TreeMultiset.distinctElements(this.g) + TreeMultiset.distinctElements(this.f) + 1;
        long j = this.b;
        r2 r2Var = this.f;
        long j2 = (r2Var == null ? 0L : r2Var.d) + j;
        r2 r2Var2 = this.g;
        this.d = (r2Var2 != null ? r2Var2.d : 0L) + j2;
        k();
    }

    public final void k() {
        r2 r2Var = this.f;
        int i2 = r2Var == null ? 0 : r2Var.e;
        r2 r2Var2 = this.g;
        this.e = Math.max(i2, r2Var2 != null ? r2Var2.e : 0) + 1;
    }

    public final r2 l(Comparator comparator, Object obj, int i2, int[] iArr) {
        int iCompare = comparator.compare(obj, this.a);
        if (iCompare < 0) {
            r2 r2Var = this.f;
            if (r2Var == null) {
                iArr[0] = 0;
                return this;
            }
            this.f = r2Var.l(comparator, obj, i2, iArr);
            int i3 = iArr[0];
            if (i3 > 0) {
                if (i2 >= i3) {
                    this.c--;
                    this.d -= (long) i3;
                } else {
                    this.d -= (long) i2;
                }
            }
            return i3 == 0 ? this : i();
        }
        if (iCompare <= 0) {
            int i4 = this.b;
            iArr[0] = i4;
            if (i2 >= i4) {
                return g();
            }
            this.b = i4 - i2;
            this.d -= (long) i2;
            return this;
        }
        r2 r2Var2 = this.g;
        if (r2Var2 == null) {
            iArr[0] = 0;
            return this;
        }
        this.g = r2Var2.l(comparator, obj, i2, iArr);
        int i5 = iArr[0];
        if (i5 > 0) {
            if (i2 >= i5) {
                this.c--;
                this.d -= (long) i5;
            } else {
                this.d -= (long) i2;
            }
        }
        return i();
    }

    public final r2 m(r2 r2Var) {
        r2 r2Var2 = this.g;
        if (r2Var2 == null) {
            return this.f;
        }
        this.g = r2Var2.m(r2Var);
        this.c--;
        this.d -= (long) r2Var.b;
        return i();
    }

    public final r2 n(r2 r2Var) {
        r2 r2Var2 = this.f;
        if (r2Var2 == null) {
            return this.g;
        }
        this.f = r2Var2.n(r2Var);
        this.c--;
        this.d -= (long) r2Var.b;
        return i();
    }

    public final r2 o() {
        xz8.t(this.g != null);
        r2 r2Var = this.g;
        this.g = r2Var.f;
        r2Var.f = this;
        r2Var.d = this.d;
        r2Var.c = this.c;
        j();
        r2Var.k();
        return r2Var;
    }

    public final r2 p() {
        xz8.t(this.f != null);
        r2 r2Var = this.f;
        this.f = r2Var.g;
        r2Var.g = this;
        r2Var.d = this.d;
        r2Var.c = this.c;
        j();
        r2Var.k();
        return r2Var;
    }

    public final r2 q(Comparator comparator, Object obj, int i2, int i3, int[] iArr) {
        int iCompare = comparator.compare(obj, this.a);
        if (iCompare < 0) {
            r2 r2Var = this.f;
            if (r2Var != null) {
                this.f = r2Var.q(comparator, obj, i2, i3, iArr);
                int i4 = iArr[0];
                if (i4 == i2) {
                    if (i3 == 0 && i4 != 0) {
                        this.c--;
                    } else if (i3 > 0 && i4 == 0) {
                        this.c++;
                    }
                    this.d += (long) (i3 - i4);
                }
                return i();
            }
            iArr[0] = 0;
            if (i2 == 0 && i3 > 0) {
                b(i3, obj);
                return this;
            }
        } else if (iCompare > 0) {
            r2 r2Var2 = this.g;
            if (r2Var2 != null) {
                this.g = r2Var2.q(comparator, obj, i2, i3, iArr);
                int i5 = iArr[0];
                if (i5 == i2) {
                    if (i3 == 0 && i5 != 0) {
                        this.c--;
                    } else if (i3 > 0 && i5 == 0) {
                        this.c++;
                    }
                    this.d += (long) (i3 - i5);
                }
                return i();
            }
            iArr[0] = 0;
            if (i2 == 0 && i3 > 0) {
                c(i3, obj);
                return this;
            }
        } else {
            int i6 = this.b;
            iArr[0] = i6;
            if (i2 == i6) {
                if (i3 == 0) {
                    return g();
                }
                this.d += (long) (i3 - i6);
                this.b = i3;
            }
        }
        return this;
    }

    public final r2 r(Comparator comparator, Object obj, int i2, int[] iArr) {
        int iCompare = comparator.compare(obj, this.a);
        if (iCompare < 0) {
            r2 r2Var = this.f;
            if (r2Var != null) {
                this.f = r2Var.r(comparator, obj, i2, iArr);
                if (i2 == 0 && iArr[0] != 0) {
                    this.c--;
                } else if (i2 > 0 && iArr[0] == 0) {
                    this.c++;
                }
                this.d += (long) (i2 - iArr[0]);
                return i();
            }
            iArr[0] = 0;
            if (i2 > 0) {
                b(i2, obj);
                return this;
            }
        } else {
            if (iCompare <= 0) {
                int i3 = this.b;
                iArr[0] = i3;
                if (i2 == 0) {
                    return g();
                }
                this.d += (long) (i2 - i3);
                this.b = i2;
                return this;
            }
            r2 r2Var2 = this.g;
            if (r2Var2 != null) {
                this.g = r2Var2.r(comparator, obj, i2, iArr);
                if (i2 == 0 && iArr[0] != 0) {
                    this.c--;
                } else if (i2 > 0 && iArr[0] == 0) {
                    this.c++;
                }
                this.d += (long) (i2 - iArr[0]);
                return i();
            }
            iArr[0] = 0;
            if (i2 > 0) {
                c(i2, obj);
            }
        }
        return this;
    }

    public final String toString() {
        return new Multisets$ImmutableEntry(this.a, this.b).toString();
    }

    public r2() {
        this.a = null;
        this.b = 1;
    }
}
