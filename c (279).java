package com.airbnb.lottie.parser.moshi;

import com.applovin.shadow.okio.internal.Buffer;
import com.tapjoy.TJAdUnitConstants;
import defpackage.bt0;
import defpackage.in8;
import defpackage.j2b;
import defpackage.j72;
import defpackage.jh7;
import defpackage.l2c;
import java.io.EOFException;
import java.io.IOException;
import kotlin.text.Charsets;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {
    public static final ByteString l = ByteString.encodeUtf8("'\\");
    public static final ByteString m = ByteString.encodeUtf8("\"\\");
    public static final ByteString n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public final in8 f;
    public final bt0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f480i;
    public int j;
    public String k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public c(in8 in8Var) {
        this.b = new int[32];
        this.c = new String[32];
        this.d = new int[32];
        this.f479h = 0;
        this.f = in8Var;
        this.g = in8Var.b;
        d0(6);
    }

    public final boolean A0(int i2) throws JsonEncodingException {
        if (i2 == 9 || i2 == 10 || i2 == 12 || i2 == 13 || i2 == 32) {
            return false;
        }
        if (i2 != 35) {
            if (i2 == 44) {
                return false;
            }
            if (i2 != 47 && i2 != 61) {
                if (i2 == 123 || i2 == 125 || i2 == 58) {
                    return false;
                }
                if (i2 != 59) {
                    switch (i2) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        u0();
        throw null;
    }

    public final String B0() {
        String strD0;
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 14) {
            strD0 = E0();
        } else if (iV0 == 13) {
            strD0 = D0(m);
        } else if (iV0 == 12) {
            strD0 = D0(l);
        } else {
            if (iV0 != 15) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(Z());
                b.a(sb, n());
                return null;
            }
            strD0 = this.k;
        }
        this.f479h = 0;
        this.c[this.a - 1] = strD0;
        return strD0;
    }

    public final int C0(boolean z) throws JsonEncodingException, EOFException {
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            in8 in8Var = this.f;
            if (!in8Var.request(i3)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i2;
            bt0 bt0Var = this.g;
            byte bR = bt0Var.r(j);
            if (bR != 10 && bR != 32 && bR != 13 && bR != 9) {
                bt0Var.skip(j);
                if (bR == 47) {
                    if (in8Var.request(2L)) {
                        u0();
                        throw null;
                    }
                } else if (bR == 35) {
                    u0();
                    throw null;
                }
                return bR;
            }
            i2 = i3;
        }
    }

    public final String D0(ByteString byteString) throws JsonEncodingException, EOFException {
        StringBuilder sb = null;
        while (true) {
            long jA = this.f.a(byteString);
            if (jA == -1) {
                n0("Unterminated string");
                throw null;
            }
            bt0 bt0Var = this.g;
            if (bt0Var.r(jA) != 92) {
                if (sb == null) {
                    String string = bt0Var.readString(jA, Charsets.UTF_8);
                    bt0Var.readByte();
                    return string;
                }
                sb.append(bt0Var.readString(jA, Charsets.UTF_8));
                bt0Var.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(bt0Var.readString(jA, Charsets.UTF_8));
            bt0Var.readByte();
            sb.append(F0());
        }
    }

    public final String E0() {
        long jA = this.f.a(n);
        bt0 bt0Var = this.g;
        if (jA == -1) {
            return bt0Var.readUtf8();
        }
        bt0Var.getClass();
        return bt0Var.readString(jA, Charsets.UTF_8);
    }

    public final char F0() throws JsonEncodingException, EOFException {
        int i2;
        in8 in8Var = this.f;
        if (!in8Var.request(1L)) {
            n0("Unterminated escape sequence");
            throw null;
        }
        bt0 bt0Var = this.g;
        byte b = bt0Var.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            n0("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!in8Var.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path ".concat(n()));
        }
        char c = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            byte bR = bt0Var.r(i3);
            char c2 = (char) (c << 4);
            if (bR >= 48 && bR <= 57) {
                i2 = bR - 48;
            } else if (bR >= 97 && bR <= 102) {
                i2 = bR - 87;
            } else {
                if (bR < 65 || bR > 70) {
                    n0("\\u".concat(bt0Var.readString(4L, Charsets.UTF_8)));
                    throw null;
                }
                i2 = bR - 55;
            }
            c = (char) (i2 + c2);
        }
        bt0Var.skip(4L);
        return c;
    }

    public final void G0(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jA = this.f.a(byteString);
            if (jA == -1) {
                n0("Unterminated string");
                throw null;
            }
            bt0 bt0Var = this.g;
            if (bt0Var.r(jA) != 92) {
                bt0Var.skip(jA + 1);
                return;
            } else {
                bt0Var.skip(jA + 1);
                F0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int U() {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 16) {
            long j = this.f480i;
            int i2 = (int) j;
            if (j == i2) {
                this.f479h = 0;
                int[] iArr = this.d;
                int i3 = this.a - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new JsonDataException("Expected an int but was " + this.f480i + " at path " + n());
        }
        if (iV0 == 17) {
            long j2 = this.j;
            bt0 bt0Var = this.g;
            bt0Var.getClass();
            this.k = bt0Var.readString(j2, Charsets.UTF_8);
        } else if (iV0 == 9 || iV0 == 8) {
            String strD0 = iV0 == 9 ? D0(m) : D0(l);
            this.k = strD0;
            try {
                int i4 = Integer.parseInt(strD0);
                this.f479h = 0;
                int[] iArr2 = this.d;
                int i5 = this.a - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        } else if (iV0 != 11) {
            StringBuilder sb = new StringBuilder("Expected an int but was ");
            sb.append(Z());
            b.a(sb, n());
            return 0;
        }
        this.f479h = 11;
        try {
            double d = Double.parseDouble(this.k);
            int i6 = (int) d;
            if (i6 == d) {
                this.k = null;
                this.f479h = 0;
                int[] iArr3 = this.d;
                int i7 = this.a - 1;
                iArr3[i7] = iArr3[i7] + 1;
                return i6;
            }
            throw new JsonDataException("Expected an int but was " + this.k + " at path " + n());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.k + " at path " + n());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final String Y() {
        String string;
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 10) {
            string = E0();
        } else if (iV0 == 9) {
            string = D0(m);
        } else if (iV0 == 8) {
            string = D0(l);
        } else if (iV0 == 11) {
            string = this.k;
            this.k = null;
        } else if (iV0 == 16) {
            string = Long.toString(this.f480i);
        } else {
            if (iV0 != 17) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(Z());
                b.a(sb, n());
                return null;
            }
            long j = this.j;
            bt0 bt0Var = this.g;
            bt0Var.getClass();
            string = bt0Var.readString(j, Charsets.UTF_8);
        }
        this.f479h = 0;
        int[] iArr = this.d;
        int i2 = this.a - 1;
        iArr[i2] = iArr[i2] + 1;
        return string;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final JsonReader$Token Z() throws JsonEncodingException, EOFException {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        switch (iV0) {
            case 1:
                return JsonReader$Token.BEGIN_OBJECT;
            case 2:
                return JsonReader$Token.END_OBJECT;
            case 3:
                return JsonReader$Token.BEGIN_ARRAY;
            case 4:
                return JsonReader$Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader$Token.BOOLEAN;
            case 7:
                return JsonReader$Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader$Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader$Token.NAME;
            case 16:
            case 17:
                return JsonReader$Token.NUMBER;
            case 18:
                return JsonReader$Token.END_DOCUMENT;
            default:
                l2c.o();
                return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f479h = 0;
        this.b[0] = 8;
        this.a = 1;
        this.g.k();
        this.f.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void d() {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 3) {
            d0(1);
            this.d[this.a - 1] = 0;
            this.f479h = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(Z());
            b.a(sb, n());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int g0(j72 j72Var) {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 < 12 || iV0 > 15) {
            return -1;
        }
        if (iV0 == 15) {
            return z0(this.k, j72Var);
        }
        int iJ0 = this.f.j0((jh7) j72Var.c);
        if (iJ0 != -1) {
            this.f479h = 0;
            this.c[this.a - 1] = ((String[]) j72Var.b)[iJ0];
            return iJ0;
        }
        String str = this.c[this.a - 1];
        String strB0 = B0();
        int iZ0 = z0(strB0, j72Var);
        if (iZ0 == -1) {
            this.f479h = 15;
            this.k = strB0;
            this.c[this.a - 1] = str;
        }
        return iZ0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void h() {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 1) {
            d0(3);
            this.f479h = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(Z());
            b.a(sb, n());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void h0() {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 14) {
            long jA = this.f.a(n);
            bt0 bt0Var = this.g;
            if (jA == -1) {
                jA = bt0Var.b;
            }
            bt0Var.skip(jA);
        } else if (iV0 == 13) {
            G0(m);
        } else if (iV0 == 12) {
            G0(l);
        } else if (iV0 != 15) {
            StringBuilder sb = new StringBuilder("Expected a name but was ");
            sb.append(Z());
            b.a(sb, n());
            return;
        }
        this.f479h = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void k() {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 4) {
            StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
            sb.append(Z());
            b.a(sb, n());
        } else {
            int i2 = this.a;
            this.a = i2 - 1;
            int[] iArr = this.d;
            int i3 = i2 - 2;
            iArr[i3] = iArr[i3] + 1;
            this.f479h = 0;
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void m() {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 2) {
            StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
            sb.append(Z());
            b.a(sb, n());
            return;
        }
        int i2 = this.a;
        int i3 = i2 - 1;
        this.a = i3;
        this.c[i3] = null;
        int[] iArr = this.d;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f479h = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void m0() {
        int i2 = 0;
        do {
            int iV0 = this.f479h;
            if (iV0 == 0) {
                iV0 = v0();
            }
            if (iV0 == 3) {
                d0(1);
            } else {
                if (iV0 == 1) {
                    d0(3);
                } else if (iV0 == 4) {
                    i2--;
                    if (i2 < 0) {
                        StringBuilder sb = new StringBuilder("Expected a value but was ");
                        sb.append(Z());
                        b.a(sb, n());
                        return;
                    }
                    this.a--;
                } else if (iV0 == 2) {
                    i2--;
                    if (i2 < 0) {
                        StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                        sb2.append(Z());
                        b.a(sb2, n());
                        return;
                    }
                    this.a--;
                } else {
                    bt0 bt0Var = this.g;
                    if (iV0 == 14 || iV0 == 10) {
                        long jA = this.f.a(n);
                        if (jA == -1) {
                            jA = bt0Var.b;
                        }
                        bt0Var.skip(jA);
                    } else if (iV0 == 9 || iV0 == 13) {
                        G0(m);
                    } else if (iV0 == 8 || iV0 == 12) {
                        G0(l);
                    } else if (iV0 == 17) {
                        bt0Var.skip(this.j);
                    } else if (iV0 == 18) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(Z());
                        b.a(sb3, n());
                        return;
                    }
                }
                this.f479h = 0;
            }
            i2++;
            this.f479h = 0;
        } while (i2 != 0);
        int[] iArr = this.d;
        int i3 = this.a - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i3] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean p() throws JsonEncodingException, EOFException {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        return (iV0 == 2 || iV0 == 4 || iV0 == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean r() {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 5) {
            this.f479h = 0;
            int[] iArr = this.d;
            int i2 = this.a - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iV0 != 6) {
            StringBuilder sb = new StringBuilder("Expected a boolean but was ");
            sb.append(Z());
            b.a(sb, n());
            return false;
        }
        this.f479h = 0;
        int[] iArr2 = this.d;
        int i3 = this.a - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final double s() throws JsonEncodingException, EOFException {
        int iV0 = this.f479h;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 16) {
            this.f479h = 0;
            int[] iArr = this.d;
            int i2 = this.a - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f480i;
        }
        if (iV0 == 17) {
            long j = this.j;
            bt0 bt0Var = this.g;
            bt0Var.getClass();
            this.k = bt0Var.readString(j, Charsets.UTF_8);
        } else if (iV0 == 9) {
            this.k = D0(m);
        } else if (iV0 == 8) {
            this.k = D0(l);
        } else if (iV0 == 10) {
            this.k = E0();
        } else if (iV0 != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(Z());
            b.a(sb, n());
            return 0.0d;
        }
        this.f479h = 11;
        try {
            double d = Double.parseDouble(this.k);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + n());
            }
            this.k = null;
            this.f479h = 0;
            int[] iArr2 = this.d;
            int i3 = this.a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.k + " at path " + n());
        }
    }

    public final String toString() {
        return "JsonReader(" + this.f + ")";
    }

    public final void u0() throws JsonEncodingException {
        n0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:175:0x0207  */
    /* JADX WARN: Code duplicated, block: B:177:0x020d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    public final int v0() throws JsonEncodingException, EOFException {
        int i2;
        String str;
        String str2;
        long j;
        char cR;
        int i3;
        int i4;
        int i5;
        int i6;
        byte bR;
        int i7;
        int[] iArr = this.b;
        int i8 = this.a - 1;
        int i9 = iArr[i8];
        int i10 = 0;
        bt0 bt0Var = this.g;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iC0 = C0(true);
            bt0Var.readByte();
            if (iC0 != 44) {
                if (iC0 == 59) {
                    u0();
                    throw null;
                }
                if (iC0 == 93) {
                    this.f479h = 4;
                    return 4;
                }
                n0("Unterminated array");
                throw null;
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5) {
                    int iC1 = C0(true);
                    bt0Var.readByte();
                    if (iC1 != 44) {
                        if (iC1 == 59) {
                            u0();
                            throw null;
                        }
                        if (iC1 == 125) {
                            this.f479h = 2;
                            return 2;
                        }
                        n0("Unterminated object");
                        throw null;
                    }
                }
                int iC2 = C0(true);
                if (iC2 == 34) {
                    bt0Var.readByte();
                    this.f479h = 13;
                    return 13;
                }
                if (iC2 == 39) {
                    bt0Var.readByte();
                    u0();
                    throw null;
                }
                if (iC2 != 125) {
                    u0();
                    throw null;
                }
                if (i9 == 5) {
                    n0("Expected name");
                    throw null;
                }
                bt0Var.readByte();
                this.f479h = 2;
                return 2;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iC3 = C0(true);
                bt0Var.readByte();
                if (iC3 != 58) {
                    if (iC3 != 61) {
                        n0("Expected ':'");
                        throw null;
                    }
                    u0();
                    throw null;
                }
            } else if (i9 == 6) {
                iArr[i8] = 7;
            } else {
                if (i9 == 7) {
                    if (C0(false) == -1) {
                        this.f479h = 18;
                        return 18;
                    }
                    u0();
                    throw null;
                }
                if (i9 == 8) {
                    j2b.h("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iC4 = C0(true);
        if (iC4 == 34) {
            bt0Var.readByte();
            this.f479h = 9;
            return 9;
        }
        if (iC4 == 39) {
            u0();
            throw null;
        }
        if (iC4 != 44 && iC4 != 59) {
            if (iC4 == 91) {
                bt0Var.readByte();
                this.f479h = 3;
                return 3;
            }
            if (iC4 != 93) {
                if (iC4 == 123) {
                    bt0Var.readByte();
                    this.f479h = 1;
                    return 1;
                }
                byte bR2 = bt0Var.r(0L);
                in8 in8Var = this.f;
                if (bR2 == 116 || bR2 == 84) {
                    i2 = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bR2 != 102 && bR2 != 70) {
                        if (bR2 == 110 || bR2 == 78) {
                            i2 = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j = 0;
                            i2 = 0;
                            i10 = 0;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        int i11 = 1;
                        i3 = i10;
                        i4 = i3;
                        int i12 = i4;
                        long j2 = j;
                        while (true) {
                            i5 = i4 + 1;
                            if (in8Var.request(i5)) {
                                bR = bt0Var.r(i4);
                                if (bR != 43) {
                                    if (bR != 69 || bR == 101) {
                                        i7 = 6;
                                        if (i3 != 2 || i3 == 4) {
                                            i3 = 5;
                                            i4 = i5;
                                        } else {
                                            i6 = i10;
                                        }
                                    } else if (bR == 45) {
                                        i7 = 6;
                                        if (i3 == 0) {
                                            i3 = 1;
                                            i12 = 1;
                                        } else {
                                            if (i3 != 5) {
                                                i6 = i10;
                                            }
                                            i3 = i7;
                                        }
                                        i4 = i5;
                                    } else if (bR != 46) {
                                        if (bR >= 48 && bR <= 57) {
                                            if (i3 == 1 || i3 == 0) {
                                                i7 = 6;
                                                j2 = -(bR - 48);
                                                i3 = 2;
                                            } else {
                                                if (i3 == 2) {
                                                    if (j2 != j) {
                                                        long j3 = (10 * j2) - ((long) (bR - 48));
                                                        i11 &= (j2 > Buffer.OVERFLOW_ZONE || (j2 == Buffer.OVERFLOW_ZONE && j3 < j2)) ? 1 : i10;
                                                        j2 = j3;
                                                    }
                                                } else if (i3 == 3) {
                                                    i3 = 4;
                                                } else {
                                                    i7 = 6;
                                                    if (i3 == 5 || i3 == 6) {
                                                        i3 = 7;
                                                    }
                                                }
                                                i7 = 6;
                                                i4 = i5;
                                            }
                                            i4 = i5;
                                        } else if (!A0(bR)) {
                                        }
                                        i6 = i10;
                                    } else {
                                        i7 = 6;
                                        if (i3 == 2) {
                                            i3 = 3;
                                            i4 = i5;
                                        } else {
                                            i6 = i10;
                                        }
                                    }
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (A0(bt0Var.r(j))) {
                                        u0();
                                        throw null;
                                    }
                                    n0("Expected value");
                                    throw null;
                                }
                                i7 = 6;
                                if (i3 != 5) {
                                    i6 = i10;
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (A0(bt0Var.r(j))) {
                                        n0("Expected value");
                                        throw null;
                                    }
                                    u0();
                                    throw null;
                                }
                                i3 = i7;
                                i4 = i5;
                            }
                            if (i3 != 2 && i11 != 0 && ((j2 != Long.MIN_VALUE || i12 != 0) && (j2 != j || i12 == 0))) {
                                if (i12 == 0) {
                                    j2 = -j2;
                                }
                                this.f480i = j2;
                                bt0Var.skip(i4);
                                i6 = 16;
                                this.f479h = 16;
                            } else if (i3 != 2 || i3 == 4 || i3 == 7) {
                                this.j = i4;
                                i6 = 17;
                                this.f479h = 17;
                            } else {
                                i6 = i10;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (A0(bt0Var.r(j))) {
                                n0("Expected value");
                                throw null;
                            }
                            u0();
                            throw null;
                        }
                    }
                    i2 = 6;
                    str2 = TJAdUnitConstants.String.FALSE;
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i13 = 1;
                while (true) {
                    if (i13 >= length) {
                        if (!in8Var.request(length + 1) || !A0(bt0Var.r(length))) {
                            bt0Var.skip(length);
                            this.f479h = i2;
                            break;
                        }
                    } else {
                        int i14 = i13 + 1;
                        if (in8Var.request(i14) && ((cR = bt0Var.r(i13)) == str2.charAt(i13) || cR == str.charAt(i13))) {
                            i13 = i14;
                        }
                    }
                    i2 = 0;
                    break;
                }
                if (i2 != 0) {
                    return i2;
                }
                int i15 = 1;
                i3 = i10;
                i4 = i3;
                int i16 = i4;
                long j4 = j;
                while (true) {
                    i5 = i4 + 1;
                    if (in8Var.request(i5)) {
                        bR = bt0Var.r(i4);
                        if (bR != 43) {
                            if (bR != 69) {
                                i7 = 6;
                                if (i3 != 2) {
                                }
                                i3 = 5;
                                i4 = i5;
                            } else {
                                i7 = 6;
                                if (i3 != 2) {
                                }
                                i3 = 5;
                                i4 = i5;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (A0(bt0Var.r(j))) {
                                n0("Expected value");
                                throw null;
                            }
                            u0();
                            throw null;
                        }
                        i7 = 6;
                        if (i3 != 5) {
                            i6 = i10;
                            if (i6 != 0) {
                                return i6;
                            }
                            if (A0(bt0Var.r(j))) {
                                n0("Expected value");
                                throw null;
                            }
                            u0();
                            throw null;
                        }
                        i3 = i7;
                        i4 = i5;
                    }
                    if (i3 != 2) {
                        if (i3 != 2) {
                        }
                        this.j = i4;
                        i6 = 17;
                        this.f479h = 17;
                    } else {
                        if (i3 != 2) {
                        }
                        this.j = i4;
                        i6 = 17;
                        this.f479h = 17;
                    }
                    if (i6 != 0) {
                        return i6;
                    }
                    if (A0(bt0Var.r(j))) {
                        n0("Expected value");
                        throw null;
                    }
                    u0();
                    throw null;
                }
            }
            if (i9 == 1) {
                bt0Var.readByte();
                this.f479h = 4;
                return 4;
            }
        }
        if (i9 == 1 || i9 == 2) {
            u0();
            throw null;
        }
        n0("Unexpected value");
        throw null;
    }

    public final int z0(String str, j72 j72Var) {
        int length = ((String[]) j72Var.b).length;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(((String[]) j72Var.b)[i2])) {
                this.f479h = 0;
                this.c[this.a - 1] = str;
                return i2;
            }
        }
        return -1;
    }
}
