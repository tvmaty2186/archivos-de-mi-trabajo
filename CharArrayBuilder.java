package io.ktor.http.cio.internals;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.dv9;
import defpackage.gha;
import defpackage.js1;
import defpackage.qh1;
import defpackage.v10;
import io.ktor.utils.io.pool.ObjectPool;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder;", "", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "SubSequenceImpl", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CharArrayBuilder implements CharSequence, Appendable {
    public final ObjectPool a;
    public ArrayList b;
    public char[] c;
    public String d;
    public boolean e;
    public int f;
    public int g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/internals/CharArrayBuilder$SubSequenceImpl;", "", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class SubSequenceImpl implements CharSequence {
        public final int a;
        public final int b;
        public String c;

        public SubSequenceImpl(int i2, int i3) {
            this.a = i2;
            this.b = i3;
        }

        @Override // java.lang.CharSequence
        public final char charAt(int i2) {
            int i3 = this.a + i2;
            if (i2 < 0) {
                gha.i(dv9.h("index is negative: ", i2));
                return (char) 0;
            }
            if (i3 < this.b) {
                return CharArrayBuilder.this.c(i3);
            }
            gha.i(v10.g(js1.m(i2, "index (", ") should be less than length ("), length(), ')'));
            return (char) 0;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence.length() == length()) {
                    int length = length();
                    for (int i2 = 0; i2 < length; i2++) {
                        if (CharArrayBuilder.this.c(this.a + i2) != charSequence.charAt(i2)) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            String str = this.c;
            if (str != null) {
                return str.hashCode();
            }
            int iC = 0;
            for (int i2 = this.a; i2 < this.b; i2++) {
                iC = (iC * 31) + CharArrayBuilder.this.c(i2);
            }
            return iC;
        }

        @Override // java.lang.CharSequence
        public final int length() {
            return this.b - this.a;
        }

        @Override // java.lang.CharSequence
        public final CharSequence subSequence(int i2, int i3) {
            if (i2 < 0) {
                gha.i(dv9.h("start is negative: ", i2));
                return null;
            }
            if (i2 > i3) {
                qh1.e("start (", i2, i3, ") should be less or equal to end (");
                return null;
            }
            int i4 = this.b;
            int i5 = this.a;
            if (i3 > i4 - i5) {
                gha.i(v10.g(new StringBuilder("end should be less than length ("), length(), ')'));
                return null;
            }
            if (i2 == i3) {
                return "";
            }
            return CharArrayBuilder.this.new SubSequenceImpl(i2 + i5, i5 + i3);
        }

        @Override // java.lang.CharSequence
        public final String toString() {
            String str = this.c;
            if (str != null) {
                return str;
            }
            String string = CharArrayBuilder.this.b(this.a, this.b).toString();
            this.c = string;
            return string;
        }
    }

    public CharArrayBuilder(int i2) {
        ObjectPool objectPool = CharArrayPoolKt.a;
        objectPool.getClass();
        this.a = objectPool;
    }

    public final char[] a(int i2) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            char[] cArr = this.c;
            cArr.getClass();
            return (char[]) arrayList.get(i2 / cArr.length);
        }
        if (i2 >= 2048) {
            f(i2);
            throw null;
        }
        char[] cArr2 = this.c;
        if (cArr2 != null) {
            return cArr2;
        }
        f(i2);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        if (charSequence == null) {
            return this;
        }
        int i4 = i2;
        while (i4 < i3) {
            char[] cArrD = d();
            int length = cArrD.length;
            int i5 = this.f;
            int i6 = length - i5;
            int iMin = Math.min(i3 - i4, i5);
            for (int i7 = 0; i7 < iMin; i7++) {
                cArrD[i6 + i7] = charSequence.charAt(i4 + i7);
            }
            i4 += iMin;
            this.f -= iMin;
        }
        this.d = null;
        this.g = (i3 - i2) + this.g;
        return this;
    }

    public final CharSequence b(int i2, int i3) {
        if (i2 == i3) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i3 - i2);
        for (int i4 = i2 - (i2 % VttCssStyle.STYLE_HAS_SHADOW_WIDTH); i4 < i3; i4 += VttCssStyle.STYLE_HAS_SHADOW_WIDTH) {
            char[] cArrA = a(i4);
            int iMin = Math.min(i3 - i4, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
            for (int iMax = Math.max(0, i2 - i4); iMax < iMin; iMax++) {
                sb.append(cArrA[iMax]);
            }
        }
        return sb;
    }

    public final char c(int i2) {
        char[] cArrA = a(i2);
        char[] cArr = this.c;
        cArr.getClass();
        return cArrA[i2 % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        if (i2 < 0) {
            gha.i(dv9.h("index is negative: ", i2));
            return (char) 0;
        }
        if (i2 < this.g) {
            return c(i2);
        }
        gha.i(v10.g(js1.m(i2, "index ", " is not in range [0, "), this.g, ')'));
        return (char) 0;
    }

    public final char[] d() {
        if (this.f != 0) {
            char[] cArr = this.c;
            cArr.getClass();
            return cArr;
        }
        char[] cArr2 = (char[]) this.a.l0();
        char[] cArr3 = this.c;
        this.c = cArr2;
        this.f = cArr2.length;
        this.e = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    public final void e() {
        ArrayList arrayList = this.b;
        ObjectPool objectPool = this.a;
        if (arrayList != null) {
            this.c = null;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                objectPool.L(arrayList.get(i2));
            }
        } else {
            char[] cArr = this.c;
            if (cArr != null) {
                objectPool.L(cArr);
            }
            this.c = null;
        }
        this.e = true;
        this.b = null;
        this.d = null;
        this.g = 0;
        this.f = 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.g == charSequence.length()) {
                int i2 = this.g;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (c(i3) != charSequence.charAt(i3)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i2) {
        if (this.e) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(" is not in range [0; ");
        char[] cArr = this.c;
        cArr.getClass();
        sb.append(cArr.length - this.f);
        sb.append(')');
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final int hashCode() {
        String str = this.d;
        if (str != null) {
            return str.hashCode();
        }
        int i2 = this.g;
        int iC = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iC = (iC * 31) + c(i3);
        }
        return iC;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.g;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 > i3) {
            qh1.e("startIndex (", i2, i3, ") should be less or equal to endIndex (");
            return null;
        }
        if (i2 < 0) {
            gha.i(dv9.h("startIndex is negative: ", i2));
            return null;
        }
        if (i3 <= this.g) {
            return new SubSequenceImpl(i2, i3);
        }
        gha.i(v10.g(js1.m(i3, "endIndex (", ") is greater than length ("), this.g, ')'));
        return null;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        String string = b(0, this.g).toString();
        this.d = string;
        return string;
    }

    public CharArrayBuilder() {
        this(0);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        char[] cArrD = d();
        char[] cArr = this.c;
        cArr.getClass();
        int length = cArr.length;
        int i2 = this.f;
        cArrD[length - i2] = c;
        this.d = null;
        this.f = i2 - 1;
        this.g++;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
