package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class e {
    public static final ByteString a;
    public static final ByteString b;
    public static final ByteString c;
    public static final ByteString d;
    public static final ByteString e;

    static {
        ByteString.Companion.getClass();
        a = aw0.c("/");
        b = aw0.c("\\");
        c = aw0.c("/\\");
        d = aw0.c(".");
        e = aw0.c("..");
    }

    public static final int a(ul7 ul7Var) {
        ByteString byteString = ul7Var.a;
        if (byteString.size() != 0) {
            if (byteString.getByte(0) != 47) {
                if (byteString.getByte(0) == 92) {
                    if (byteString.size() > 2 && byteString.getByte(1) == 92) {
                        int iIndexOf = byteString.indexOf(b, 2);
                        return iIndexOf == -1 ? byteString.size() : iIndexOf;
                    }
                } else if (byteString.size() > 2 && byteString.getByte(1) == 58 && byteString.getByte(2) == 92) {
                    char c2 = (char) byteString.getByte(0);
                    if ('a' <= c2 && c2 < '{') {
                        return 3;
                    }
                    if ('A' <= c2 && c2 < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    public static final ul7 b(ul7 ul7Var, ul7 ul7Var2, boolean z) {
        ul7Var2.getClass();
        if (a(ul7Var2) != -1 || ul7Var2.f() != null) {
            return ul7Var2;
        }
        ByteString byteStringC = c(ul7Var);
        if (byteStringC == null && (byteStringC = c(ul7Var2)) == null) {
            byteStringC = f(ul7.b);
        }
        bt0 bt0Var = new bt0();
        bt0Var.h0(ul7Var.a);
        if (bt0Var.b > 0) {
            bt0Var.h0(byteStringC);
        }
        bt0Var.h0(ul7Var2.a);
        return d(bt0Var, z);
    }

    public static final ByteString c(ul7 ul7Var) {
        ByteString byteString = ul7Var.a;
        ByteString byteString2 = a;
        if (ByteString.indexOf$default(byteString, byteString2, 0, 2, (Object) null) != -1) {
            return byteString2;
        }
        ByteString byteString3 = ul7Var.a;
        ByteString byteString4 = b;
        if (ByteString.indexOf$default(byteString3, byteString4, 0, 2, (Object) null) != -1) {
            return byteString4;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c A[EDGE_INSN: B:101:0x011c->B:84:0x011c BREAK  A[LOOP:1: B:53:0x00ab->B:116:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0125  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    public static final ul7 d(bt0 bt0Var, boolean z) throws EOFException {
        ByteString byteString;
        long j;
        char cR;
        boolean z2;
        ArrayList arrayList;
        boolean zExhausted;
        ByteString byteString2;
        int size;
        int i2;
        long jU;
        ByteString byteString3;
        ByteString byteString4;
        bt0 bt0Var2 = new bt0();
        ByteString byteStringE = null;
        int i3 = 0;
        while (true) {
            if (!bt0Var.Y(0L, a)) {
                byteString = b;
                if (!bt0Var.Y(0L, byteString)) {
                    break;
                }
            }
            byte b2 = bt0Var.readByte();
            if (byteStringE == null) {
                byteStringE = e(b2);
            }
            i3++;
        }
        boolean z3 = i3 >= 2 && Intrinsics.b(byteStringE, byteString);
        ByteString byteString5 = c;
        if (z3) {
            byteStringE.getClass();
            bt0Var2.h0(byteStringE);
            bt0Var2.h0(byteStringE);
        } else {
            if (i3 <= 0) {
                long jU2 = bt0Var.U(byteString5);
                if (byteStringE == null) {
                    byteStringE = jU2 == -1 ? f(ul7.b) : e(bt0Var.r(jU2));
                }
                if (Intrinsics.b(byteStringE, byteString) && bt0Var.b >= 2) {
                    j = -1;
                    if (bt0Var.r(1L) == 58 && (('a' <= (cR = (char) bt0Var.r(0L)) && cR < '{') || ('A' <= cR && cR < '['))) {
                        if (jU2 == 2) {
                            bt0Var2.write(bt0Var, 3L);
                        } else {
                            bt0Var2.write(bt0Var, 2L);
                        }
                    }
                }
                if (bt0Var2.b > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zExhausted = bt0Var.exhausted();
                    byteString2 = d;
                    if (!zExhausted) {
                        break;
                    }
                    jU = bt0Var.U(byteString5);
                    if (jU == j) {
                        byteString3 = bt0Var.readByteString(bt0Var.b);
                    } else {
                        byteString3 = bt0Var.readByteString(jU);
                        bt0Var.readByte();
                    }
                    byteString4 = e;
                    if (Intrinsics.b(byteString3, byteString4)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || Intrinsics.b(CollectionsKt.V(arrayList), byteString4)))) {
                                arrayList.add(byteString3);
                            } else if (!z3 || arrayList.size() != 1) {
                                if (!arrayList.isEmpty()) {
                                    arrayList.remove(arrayList.size() - 1);
                                }
                            }
                        }
                    } else if (Intrinsics.b(byteString3, byteString2) && !Intrinsics.b(byteString3, ByteString.EMPTY)) {
                        arrayList.add(byteString3);
                    }
                }
                size = arrayList.size();
                for (i2 = 0; i2 < size; i2++) {
                    if (i2 > 0) {
                        bt0Var2.h0(byteStringE);
                    }
                    bt0Var2.h0((ByteString) arrayList.get(i2));
                }
                if (bt0Var2.b == 0) {
                    bt0Var2.h0(byteString2);
                }
                return new ul7(bt0Var2.readByteString(bt0Var2.b));
            }
            byteStringE.getClass();
            bt0Var2.h0(byteStringE);
        }
        j = -1;
        if (bt0Var2.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zExhausted = bt0Var.exhausted();
            byteString2 = d;
            if (!zExhausted) {
                break;
                break;
            }
            jU = bt0Var.U(byteString5);
            if (jU == j) {
                byteString3 = bt0Var.readByteString(bt0Var.b);
            } else {
                byteString3 = bt0Var.readByteString(jU);
                bt0Var.readByte();
            }
            byteString4 = e;
            if (Intrinsics.b(byteString3, byteString4)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(byteString3);
            } else if (Intrinsics.b(byteString3, byteString2)) {
            }
        }
        size = arrayList.size();
        while (i2 < size) {
            if (i2 > 0) {
                bt0Var2.h0(byteStringE);
            }
            bt0Var2.h0((ByteString) arrayList.get(i2));
        }
        if (bt0Var2.b == 0) {
            bt0Var2.h0(byteString2);
        }
        return new ul7(bt0Var2.readByteString(bt0Var2.b));
    }

    public static final ByteString e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        zg0.p(dv9.h("not a directory separator: ", b2));
        return null;
    }

    public static final ByteString f(String str) {
        if (Intrinsics.b(str, "/")) {
            return a;
        }
        if (Intrinsics.b(str, "\\")) {
            return b;
        }
        zg0.p(jl5.h("not a directory separator: ", str));
        return null;
    }
}
