package io.ktor.http.cio;

import defpackage.mb9;
import defpackage.rb9;
import defpackage.zg0;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/cio/HttpHeadersMap;", "", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpHeadersMap {
    public final CharArrayBuilder a;
    public int b;
    public int c;
    public HeadersData d;

    public HttpHeadersMap(CharArrayBuilder charArrayBuilder) {
        charArrayBuilder.getClass();
        this.a = charArrayBuilder;
        this.d = (HeadersData) HttpHeadersMapKt.b.l0();
    }

    public final CharSequence a(String str) {
        str.getClass();
        if (this.b == 0) {
            return null;
        }
        AsciiCharTree asciiCharTree = CharsKt.a;
        int iAbs = Math.abs(CharsKt.a(str, 0, str.length()));
        int i2 = this.c;
        while (true) {
            int i3 = iAbs % i2;
            int i4 = i3 * 6;
            if (this.d.a(i4) == -1) {
                return null;
            }
            if (b(str, i4)) {
                return f(i4);
            }
            iAbs = i3 + 1;
            i2 = this.c;
        }
    }

    public final boolean b(CharSequence charSequence, int i2) {
        int iA = this.d.a(i2 + 1);
        int iA2 = this.d.a(i2 + 2);
        AsciiCharTree asciiCharTree = CharsKt.a;
        CharArrayBuilder charArrayBuilder = this.a;
        charArrayBuilder.getClass();
        charSequence.getClass();
        if (iA2 - iA != charSequence.length()) {
            return false;
        }
        for (int i3 = iA; i3 < iA2; i3++) {
            int iCharAt = charArrayBuilder.charAt(i3);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence.charAt(i3 - iA);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    public final CharSequence c(int i2) {
        return this.a.subSequence(this.d.a(i2 + 1), this.d.a(i2 + 2));
    }

    public final void d(int i2, int i3, int i4, int i5) {
        int i6;
        int i7 = this.b;
        double d = i7;
        int i8 = this.c;
        if (d >= ((double) i8) * 0.75d) {
            HeadersData headersData = this.d;
            this.b = 0;
            this.c = (i8 * 2) | 128;
            HeadersData headersData2 = (HeadersData) HttpHeadersMapKt.b.l0();
            int size = (headersData.a.size() * 2) | 1;
            for (int i9 = 0; i9 < size; i9++) {
                headersData2.a.add(HttpHeadersMapKt.a.l0());
            }
            this.d = headersData2;
            mb9 mb9VarA = rb9.a((Function2) headersData.b().b);
            while (mb9VarA.hasNext()) {
                int iIntValue = ((Number) mb9VarA.next()).intValue();
                d(headersData.a(iIntValue + 1), headersData.a(iIntValue + 2), headersData.a(iIntValue + 3), headersData.a(iIntValue + 4));
            }
            HttpHeadersMapKt.b.L(headersData);
            if (i7 != this.b) {
                zg0.p("Failed requirement.");
                return;
            }
        }
        CharArrayBuilder charArrayBuilder = this.a;
        int iAbs = Math.abs(CharsKt.a(charArrayBuilder, i2, i3));
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(i2, i3);
        int i10 = iAbs % this.c;
        int i11 = -1;
        while (true) {
            i6 = i10 * 6;
            if (this.d.a(i6) == -1) {
                break;
            }
            if (b(charSequenceSubSequence, i6)) {
                i11 = i10;
            }
            i10 = (i10 + 1) % this.c;
        }
        this.d.c(i6, iAbs);
        this.d.c(i6 + 1, i2);
        this.d.c(i6 + 2, i3);
        this.d.c(i6 + 3, i4);
        this.d.c(i6 + 4, i5);
        this.d.c(i6 + 5, -1);
        if (i11 != -1) {
            this.d.c((i11 * 6) + 5, i10);
        }
        this.b++;
    }

    public final void e() {
        this.b = 0;
        this.c = 0;
        HttpHeadersMapKt$HeadersDataPool$1 httpHeadersMapKt$HeadersDataPool$1 = HttpHeadersMapKt.b;
        httpHeadersMapKt$HeadersDataPool$1.L(this.d);
        this.d = (HeadersData) httpHeadersMapKt$HeadersDataPool$1.l0();
    }

    public final CharSequence f(int i2) {
        return this.a.subSequence(this.d.a(i2 + 3), this.d.a(i2 + 4));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HttpHeadersMapKt$IntArrayPool$1 httpHeadersMapKt$IntArrayPool$1 = HttpHeadersMapKt.a;
        mb9 mb9VarA = rb9.a((Function2) this.d.b().b);
        while (mb9VarA.hasNext()) {
            int iIntValue = ((Number) mb9VarA.next()).intValue();
            sb.append((CharSequence) "");
            sb.append(c(iIntValue));
            sb.append((CharSequence) " => ");
            sb.append(f(iIntValue));
            sb.append((CharSequence) "\n");
        }
        return sb.toString();
    }
}
