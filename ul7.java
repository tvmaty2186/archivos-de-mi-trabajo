package defpackage;

import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ul7 implements Comparable {
    public static final String b;
    public final ByteString a;

    static {
        String str = File.separator;
        str.getClass();
        b = str;
    }

    public ul7(ByteString byteString) {
        byteString.getClass();
        this.a = byteString;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iA = e.a(this);
        ByteString byteString = this.a;
        if (iA == -1) {
            iA = 0;
        } else if (iA < byteString.size() && byteString.getByte(iA) == 92) {
            iA++;
        }
        int size = byteString.size();
        int i2 = iA;
        while (iA < size) {
            if (byteString.getByte(iA) == 47 || byteString.getByte(iA) == 92) {
                arrayList.add(byteString.substring(i2, iA));
                i2 = iA + 1;
            }
            iA++;
        }
        if (i2 < byteString.size()) {
            arrayList.add(byteString.substring(i2, byteString.size()));
        }
        return arrayList;
    }

    public final ul7 b() {
        ByteString byteString = e.d;
        ByteString byteString2 = this.a;
        if (!Intrinsics.b(byteString2, byteString)) {
            ByteString byteString3 = e.a;
            if (!Intrinsics.b(byteString2, byteString3)) {
                ByteString byteString4 = e.b;
                if (!Intrinsics.b(byteString2, byteString4) && (!byteString2.endsWith(e.e) || (byteString2.size() != 2 && !byteString2.rangeEquals(byteString2.size() - 3, byteString3, 0, 1) && !byteString2.rangeEquals(byteString2.size() - 3, byteString4, 0, 1)))) {
                    int iLastIndexOf$default = ByteString.lastIndexOf$default(byteString2, byteString3, 0, 2, (Object) null);
                    if (iLastIndexOf$default == -1) {
                        iLastIndexOf$default = ByteString.lastIndexOf$default(byteString2, byteString4, 0, 2, (Object) null);
                    }
                    if (iLastIndexOf$default != 2 || f() == null) {
                        if (iLastIndexOf$default != 1 || !byteString2.startsWith(byteString4)) {
                            if (iLastIndexOf$default != -1 || f() == null) {
                                if (iLastIndexOf$default == -1) {
                                    return new ul7(byteString);
                                }
                                return iLastIndexOf$default == 0 ? new ul7(ByteString.substring$default(byteString2, 0, 1, 1, null)) : new ul7(ByteString.substring$default(byteString2, 0, iLastIndexOf$default, 1, null));
                            }
                            if (byteString2.size() != 2) {
                                return new ul7(ByteString.substring$default(byteString2, 0, 2, 1, null));
                            }
                        }
                    } else if (byteString2.size() != 3) {
                        return new ul7(ByteString.substring$default(byteString2, 0, 3, 1, null));
                    }
                }
            }
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ul7 ul7Var = (ul7) obj;
        ul7Var.getClass();
        return this.a.compareTo(ul7Var.a);
    }

    public final ul7 d(ul7 ul7Var) {
        ul7Var.getClass();
        ByteString byteString = ul7Var.a;
        int iA = e.a(this);
        ByteString byteString2 = this.a;
        ul7 ul7Var2 = iA == -1 ? null : new ul7(byteString2.substring(0, iA));
        int iA2 = e.a(ul7Var);
        if (!Intrinsics.b(ul7Var2, iA2 == -1 ? null : new ul7(byteString.substring(0, iA2)))) {
            l57.x("Paths of different roots cannot be relative to each other: ", this, " and ", ul7Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = ul7Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i2 = 0;
        while (i2 < iMin && Intrinsics.b(arrayListA.get(i2), arrayListA2.get(i2))) {
            i2++;
        }
        if (i2 == iMin && byteString2.size() == byteString.size()) {
            return nl4.x(".");
        }
        if (arrayListA2.subList(i2, arrayListA2.size()).indexOf(e.e) != -1) {
            l57.x("Impossible relative path to resolve: ", this, " and ", ul7Var);
            return null;
        }
        bt0 bt0Var = new bt0();
        ByteString byteStringC = e.c(ul7Var);
        if (byteStringC == null && (byteStringC = e.c(this)) == null) {
            byteStringC = e.f(b);
        }
        int size = arrayListA2.size();
        for (int i3 = i2; i3 < size; i3++) {
            bt0Var.h0(e.e);
            bt0Var.h0(byteStringC);
        }
        int size2 = arrayListA.size();
        while (i2 < size2) {
            bt0Var.h0((ByteString) arrayListA.get(i2));
            bt0Var.h0(byteStringC);
            i2++;
        }
        return e.d(bt0Var, false);
    }

    public final ul7 e(String str) {
        str.getClass();
        bt0 bt0Var = new bt0();
        bt0Var.C0(str);
        return e.b(this, e.d(bt0Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ul7) && Intrinsics.b(((ul7) obj).a, this.a);
    }

    public final Character f() {
        ByteString byteString = e.a;
        ByteString byteString2 = this.a;
        if (ByteString.indexOf$default(byteString2, byteString, 0, 2, (Object) null) != -1 || byteString2.size() < 2 || byteString2.getByte(1) != 58) {
            return null;
        }
        char c = (char) byteString2.getByte(0);
        if (('a' > c || c >= '{') && ('A' > c || c >= '[')) {
            return null;
        }
        return Character.valueOf(c);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final File toFile() {
        return new File(this.a.utf8());
    }

    public final String toString() {
        return this.a.utf8();
    }
}
