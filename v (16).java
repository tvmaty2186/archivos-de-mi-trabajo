package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import defpackage.ho3;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.yz0;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v extends t {
    public static final u n = new u();
    public final StringReader b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2489i;
    public String j;
    public String k;
    public int l;
    public int m;
    public final j0 a = new j0();
    public final char[] c = new char[1024];
    public int d = 0;
    public int e = 0;
    public int f = 1;
    public int g = 1;

    public v(StringReader stringReader) {
        ArrayList arrayList = new ArrayList();
        this.f2488h = arrayList;
        arrayList.add(w.f);
        this.b = stringReader;
    }

    public final String a(char c) throws b0 {
        StringBuilder sb = null;
        do {
            int i2 = this.d;
            while (true) {
                int i3 = this.d;
                if (i3 < this.e) {
                    char[] cArr = this.c;
                    int i4 = i3 + 1;
                    this.d = i4;
                    char c2 = cArr[i3];
                    if (c2 == c) {
                        if (sb == null) {
                            return this.a.a(cArr, i2, (i4 - i2) - 1);
                        }
                        sb.append(cArr, i2, (i4 - i2) - 1);
                        return sb.toString();
                    }
                    if (c2 == '\\') {
                        if (sb == null) {
                            sb = new StringBuilder();
                        }
                        sb.append(this.c, i2, (this.d - i2) - 1);
                        if (this.d == this.e && !b(1)) {
                            a("Unterminated escape sequence");
                            throw null;
                        }
                        char[] cArr2 = this.c;
                        int i5 = this.d;
                        this.d = i5 + 1;
                        char c3 = cArr2[i5];
                        if (c3 == 'b') {
                            c3 = '\b';
                        } else if (c3 == 'f') {
                            c3 = '\f';
                        } else if (c3 == 'n') {
                            c3 = '\n';
                        } else if (c3 == 'r') {
                            c3 = '\r';
                        } else if (c3 == 't') {
                            c3 = '\t';
                        } else if (c3 == 'u') {
                            if (i5 + 5 > this.e && !b(4)) {
                                a("Unterminated escape sequence");
                                throw null;
                            }
                            String strA = this.a.a(this.c, this.d, 4);
                            this.d += 4;
                            c3 = (char) Integer.parseInt(strA, 16);
                        }
                        sb.append(c3);
                        i2 = this.d;
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.c, i2, this.d - i2);
        } while (b(1));
        a("Unterminated string");
        throw null;
    }

    public final int b(boolean z) throws b0, EOFException {
        if (!z) {
            int iC = c();
            if (iC != 44 && iC != 59) {
                if (iC != 125) {
                    a("Unterminated object");
                    throw null;
                }
                ArrayList arrayList = this.f2488h;
                this.f2489i = 4;
                return 4;
            }
        } else {
            if (c() == 125) {
                ArrayList arrayList2 = this.f2488h;
                this.f2489i = 4;
                return 4;
            }
            this.d--;
        }
        int iC2 = c();
        if (iC2 != 34) {
            if (iC2 != 39) {
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            }
            a("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
        this.j = a((char) iC2);
        w wVar = w.d;
        ArrayList arrayList3 = this.f2488h;
        arrayList3.set(arrayList3.size() - 1, wVar);
        this.f2489i = 5;
        return 5;
    }

    public final int c() throws b0, EOFException {
        while (true) {
            if (this.d >= this.e && !b(1)) {
                throw new EOFException("End of input");
            }
            char[] cArr = this.c;
            int i2 = this.d;
            int i3 = i2 + 1;
            this.d = i3;
            char c = cArr[i2];
            if (c != '\t' && c != '\n' && c != '\r' && c != ' ') {
                if (c == '#') {
                    a("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw null;
                }
                if (c != '/' || (i3 == this.e && !b(1))) {
                    return c;
                }
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k = null;
        this.f2489i = 0;
        this.f2488h.clear();
        this.f2488h.add(w.f2490h);
        this.b.close();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0178  */
    /* JADX WARN: Code duplicated, block: B:119:0x018e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0198  */
    /* JADX WARN: Code duplicated, block: B:123:0x019f  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x0109  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x0117  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e  */
    public final int d() throws Throwable {
        int i2;
        String string;
        int i3;
        int i4;
        Throwable th;
        char[] cArr;
        int i5;
        char c;
        int i6;
        int i7;
        char c2;
        int i8;
        char c3;
        char[] cArr2;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char[] cArr3;
        char c13;
        char c14;
        char c15;
        char c16;
        int iC = c();
        if (iC == 34) {
            this.k = a((char) iC);
            this.f2489i = 6;
            return 6;
        }
        if (iC == 39) {
            a("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
        if (iC == 91) {
            this.f2488h.add(w.a);
            this.f2489i = 1;
            return 1;
        }
        if (iC == 123) {
            this.f2488h.add(w.c);
            this.f2489i = 3;
            return 3;
        }
        this.d--;
        this.l = -1;
        int i9 = 0;
        this.m = 0;
        StringBuilder sb = null;
        do {
            int i10 = 0;
            while (true) {
                int i11 = this.d + i10;
                int i12 = this.e;
                char[] cArr4 = this.c;
                i2 = 9;
                if (i11 < i12) {
                    char c17 = cArr4[i11];
                    if (c17 != '\t' && c17 != '\n' && c17 != '\f' && c17 != '\r' && c17 != ' ') {
                        if (c17 != '#') {
                            if (c17 != ',') {
                                if (c17 != '/' && c17 != '=') {
                                    if (c17 != '{' && c17 != '}' && c17 != ':') {
                                        if (c17 != ';') {
                                            switch (c17) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i10++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        a("Use JsonReader.setLenient(true) to accept malformed JSON");
                        throw null;
                    }
                    i9 = i10;
                } else if (i10 >= cArr4.length) {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.c, this.d, i10);
                    this.m += i10;
                    this.d += i10;
                } else if (!b(i10 + 1)) {
                    this.c[this.e] = 0;
                    i9 = i10;
                }
                if (sb == null) {
                    this.l = this.d;
                    string = null;
                } else {
                    sb.append(this.c, this.d, i9);
                    string = sb.toString();
                }
                i3 = this.m + i9;
                this.m = i3;
                this.d += i9;
                this.k = string;
                if (i3 != 0) {
                    a("Expected literal value");
                    throw null;
                }
                i4 = this.l;
                if (i4 == -1) {
                    if (i3 == 4 || !(('n' == (c13 = (cArr3 = this.c)[i4]) || 'N' == c13) && (('u' == (c14 = cArr3[i4 + 1]) || 'U' == c14) && (('l' == (c15 = cArr3[i4 + 2]) || 'L' == c15) && ('l' == (c16 = cArr3[i4 + 3]) || 'L' == c16))))) {
                        i2 = 8;
                        if (i3 == 4) {
                            char[] cArr5 = this.c;
                            c9 = cArr5[i4];
                            th = null;
                            if (('t' != c9 || 'T' == c9) && (('r' == (c10 = cArr5[i4 + 1]) || 'R' == c10) && (('u' == (c11 = cArr5[i4 + 2]) || 'U' == c11) && ('e' == (c12 = cArr5[i4 + 3]) || 'E' == c12)))) {
                                this.k = "true";
                            }
                        } else {
                            th = null;
                        }
                        if (i3 == 5 || !(('f' == (c4 = (cArr2 = this.c)[i4]) || 'F' == c4) && (('a' == (c5 = cArr2[i4 + 1]) || 'A' == c5) && (('l' == (c6 = cArr2[i4 + 2]) || 'L' == c6) && (('s' == (c7 = cArr2[i4 + 3]) || 'S' == c7) && ('e' == (c8 = cArr2[i4 + 4]) || 'E' == c8)))))) {
                            this.k = this.a.a(this.c, i4, i3);
                            cArr = this.c;
                            i5 = this.l;
                            int i13 = this.m;
                            c = cArr[i5];
                            if (c == '-') {
                                int i14 = i5 + 1;
                                i6 = i14;
                                c = cArr[i14];
                            } else {
                                i6 = i5;
                            }
                            if (c == '0') {
                                i7 = i6 + 1;
                                c2 = cArr[i7];
                            } else if (c < '1' && c <= '9') {
                                i7 = i6 + 1;
                                c2 = cArr[i7];
                                while (c2 >= '0' && c2 <= '9') {
                                    i7++;
                                    c2 = cArr[i7];
                                }
                            }
                            if (c2 == '.') {
                                i7++;
                                c2 = cArr[i7];
                                while (c2 >= '0' && c2 <= '9') {
                                    i7++;
                                    c2 = cArr[i7];
                                }
                            }
                            if (c2 != 'e' || c2 == 'E') {
                                i8 = i7 + 1;
                                c3 = cArr[i8];
                                if (c3 != '+' || c3 == '-') {
                                    i8 = i7 + 2;
                                    c3 = cArr[i8];
                                }
                                if (c3 < '0' && c3 <= '9') {
                                    int i15 = i8 + 1;
                                    char c18 = cArr[i15];
                                    i7 = i15;
                                    while (c18 >= '0' && c18 <= '9') {
                                        i7++;
                                        c18 = cArr[i7];
                                    }
                                    if (i7 == i5 + i13) {
                                        i2 = 7;
                                    }
                                }
                            } else if (i7 == i5 + i13) {
                                i2 = 7;
                            }
                        } else {
                            this.k = TJAdUnitConstants.String.FALSE;
                        }
                    } else {
                        this.k = "null";
                        th = null;
                    }
                    this.f2489i = i2;
                    if (i2 != 6) {
                        return i2;
                    }
                    a("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw th;
                }
                th = null;
                i2 = 6;
                this.f2489i = i2;
                if (i2 != 6) {
                    return i2;
                }
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw th;
            }
        } while (b(1));
        if (sb == null) {
            this.l = this.d;
            string = null;
        } else {
            sb.append(this.c, this.d, i9);
            string = sb.toString();
        }
        i3 = this.m + i9;
        this.m = i3;
        this.d += i9;
        this.k = string;
        if (i3 != 0) {
            a("Expected literal value");
            throw null;
        }
        i4 = this.l;
        if (i4 == -1) {
            if (i3 == 4) {
                i2 = 8;
                if (i3 == 4) {
                    char[] cArr6 = this.c;
                    c9 = cArr6[i4];
                    th = null;
                    if ('t' != c9) {
                        this.k = "true";
                    } else {
                        this.k = "true";
                    }
                } else {
                    th = null;
                }
                if (i3 == 5) {
                    this.k = this.a.a(this.c, i4, i3);
                    cArr = this.c;
                    i5 = this.l;
                    int i16 = this.m;
                    c = cArr[i5];
                    if (c == '-') {
                        int i17 = i5 + 1;
                        i6 = i17;
                        c = cArr[i17];
                    } else {
                        i6 = i5;
                    }
                    if (c == '0') {
                        i7 = i6 + 1;
                        c2 = cArr[i7];
                    } else if (c < '1') {
                    }
                    if (c2 == '.') {
                        i7++;
                        c2 = cArr[i7];
                        while (c2 >= '0') {
                            i7++;
                            c2 = cArr[i7];
                        }
                    }
                    if (c2 != 'e') {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    } else {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    }
                } else {
                    this.k = this.a.a(this.c, i4, i3);
                    cArr = this.c;
                    i5 = this.l;
                    int i18 = this.m;
                    c = cArr[i5];
                    if (c == '-') {
                        int i19 = i5 + 1;
                        i6 = i19;
                        c = cArr[i19];
                    } else {
                        i6 = i5;
                    }
                    if (c == '0') {
                        i7 = i6 + 1;
                        c2 = cArr[i7];
                    } else if (c < '1') {
                    }
                    if (c2 == '.') {
                        i7++;
                        c2 = cArr[i7];
                        while (c2 >= '0') {
                            i7++;
                            c2 = cArr[i7];
                        }
                    }
                    if (c2 != 'e') {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    } else {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    }
                }
            } else {
                i2 = 8;
                if (i3 == 4) {
                    char[] cArr7 = this.c;
                    c9 = cArr7[i4];
                    th = null;
                    if ('t' != c9) {
                        this.k = "true";
                    } else {
                        this.k = "true";
                    }
                } else {
                    th = null;
                }
                if (i3 == 5) {
                    this.k = this.a.a(this.c, i4, i3);
                    cArr = this.c;
                    i5 = this.l;
                    int i110 = this.m;
                    c = cArr[i5];
                    if (c == '-') {
                        int i111 = i5 + 1;
                        i6 = i111;
                        c = cArr[i111];
                    } else {
                        i6 = i5;
                    }
                    if (c == '0') {
                        i7 = i6 + 1;
                        c2 = cArr[i7];
                    } else if (c < '1') {
                    }
                    if (c2 == '.') {
                        i7++;
                        c2 = cArr[i7];
                        while (c2 >= '0') {
                            i7++;
                            c2 = cArr[i7];
                        }
                    }
                    if (c2 != 'e') {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    } else {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    }
                } else {
                    this.k = this.a.a(this.c, i4, i3);
                    cArr = this.c;
                    i5 = this.l;
                    int i112 = this.m;
                    c = cArr[i5];
                    if (c == '-') {
                        int i113 = i5 + 1;
                        i6 = i113;
                        c = cArr[i113];
                    } else {
                        i6 = i5;
                    }
                    if (c == '0') {
                        i7 = i6 + 1;
                        c2 = cArr[i7];
                    } else if (c < '1') {
                    }
                    if (c2 == '.') {
                        i7++;
                        c2 = cArr[i7];
                        while (c2 >= '0') {
                            i7++;
                            c2 = cArr[i7];
                        }
                    }
                    if (c2 != 'e') {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    } else {
                        i8 = i7 + 1;
                        c3 = cArr[i8];
                        if (c3 != '+') {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        } else {
                            i8 = i7 + 2;
                            c3 = cArr[i8];
                        }
                        if (c3 < '0') {
                        }
                    }
                }
            }
            this.f2489i = i2;
            if (i2 != 6) {
                return i2;
            }
            a("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw th;
        }
        th = null;
        i2 = 6;
        this.f2489i = i2;
        if (i2 != 6) {
            return i2;
        }
        a("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw th;
    }

    public final int e() {
        int i2 = this.f2489i;
        if (i2 != 0) {
            return i2;
        }
        switch ((w) yz0.e(1, this.f2488h)) {
            case a:
                return a(true);
            case b:
                return a(false);
            case c:
                return b(true);
            case d:
                int iC = c();
                if (iC == 58) {
                    w wVar = w.e;
                    ArrayList arrayList = this.f2488h;
                    arrayList.set(arrayList.size() - 1, wVar);
                    return d();
                }
                if (iC != 61) {
                    a("Expected ':'");
                    throw null;
                }
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            case e:
                return b(false);
            case f:
                w wVar2 = w.g;
                ArrayList arrayList2 = this.f2488h;
                arrayList2.set(arrayList2.size() - 1, wVar2);
                int iD = d();
                int i3 = this.f2489i;
                if (i3 == 1 || i3 == 3) {
                    return iD;
                }
                ho3.h("Expected JSON document to start with '[' or '{' but was ".concat(x.a(i3)));
                return 0;
            case g:
                try {
                    d();
                    a("Expected EOF");
                    throw null;
                } catch (EOFException unused) {
                    this.f2489i = 10;
                    return 10;
                }
            case f2490h:
                j2b.h("JsonReader is closed");
                return 0;
            default:
                l2c.o();
                return 0;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("v near ");
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(this.d, 20);
        sb2.append(this.c, this.d - iMin, iMin);
        sb2.append(this.c, this.d, Math.min(this.e - this.d, 20));
        sb.append((Object) sb2);
        return sb.toString();
    }

    public final boolean b(int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        while (true) {
            i3 = this.d;
            if (i6 >= i3) {
                break;
            }
            if (this.c[i6] == '\n') {
                this.f++;
                this.g = 1;
            } else {
                this.g++;
            }
            i6++;
        }
        int i7 = this.e;
        if (i7 != i3) {
            int i8 = i7 - i3;
            this.e = i8;
            char[] cArr = this.c;
            System.arraycopy(cArr, i3, cArr, 0, i8);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            StringReader stringReader = this.b;
            char[] cArr2 = this.c;
            int i9 = this.e;
            int i10 = stringReader.read(cArr2, i9, cArr2.length - i9);
            if (i10 == -1) {
                return false;
            }
            i4 = this.e + i10;
            this.e = i4;
            if (this.f == 1 && (i5 = this.g) == 1 && i4 > 0 && this.c[0] == 65279) {
                this.d++;
                this.g = i5 - 1;
            }
        } while (i4 < i2);
        return true;
    }

    public final int a(boolean z) throws b0, EOFException {
        if (z) {
            w wVar = w.b;
            ArrayList arrayList = this.f2488h;
            arrayList.set(arrayList.size() - 1, wVar);
        } else {
            int iC = c();
            if (iC != 44) {
                if (iC == 59) {
                    a("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw null;
                }
                if (iC == 93) {
                    ArrayList arrayList2 = this.f2488h;
                    this.f2489i = 2;
                    return 2;
                }
                a("Unterminated array");
                throw null;
            }
        }
        int iC2 = c();
        if (iC2 != 44 && iC2 != 59) {
            if (iC2 != 93) {
                this.d--;
                return d();
            }
            if (z) {
                ArrayList arrayList3 = this.f2488h;
                this.f2489i = 2;
                return 2;
            }
        }
        a("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final void a(int i2) {
        e();
        if (this.f2489i == i2) {
            e();
            this.f2489i = 0;
            this.k = null;
            this.j = null;
            return;
        }
        l2c.k("Expected ", x.a(i2), " but was ", x.a(e()));
    }

    public final void a(String str) throws b0 {
        StringBuilder sbS = ij6.s(str, " at line ");
        int i2 = this.f;
        for (int i3 = 0; i3 < this.d; i3++) {
            if (this.c[i3] == '\n') {
                i2++;
            }
        }
        sbS.append(i2);
        sbS.append(" column ");
        int i4 = this.g;
        for (int i5 = 0; i5 < this.d; i5++) {
            i4 = this.c[i5] == '\n' ? 1 : i4 + 1;
        }
        sbS.append(i4);
        throw new b0(sbS.toString());
    }
}
