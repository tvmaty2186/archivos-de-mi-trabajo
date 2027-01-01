package io.ktor.http.cio;

import defpackage.cb;
import defpackage.cd1;
import defpackage.ij6;
import defpackage.l57;
import defpackage.oz;
import defpackage.xo;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.utils.io.LineEndingMode;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpParserKt {
    public static final Set a = oz.Q(new Character[]{'/', '?', '#', '@'});
    public static final int b;
    public static final AsciiCharTree c;

    static {
        LineEndingMode.b.getClass();
        b = LineEndingMode.e | LineEndingMode.d;
        AsciiCharTree.Companion companion = AsciiCharTree.b;
        List listI = cd1.i("HTTP/1.0", "HTTP/1.1");
        companion.getClass();
        listI.getClass();
        c = AsciiCharTree.Companion.a(listI, new cb(23), new xo(4));
    }

    public static final void a(CharArrayBuilder charArrayBuilder, char c2) {
        throw new ParserException("Character with code " + (c2 & 255) + " is not allowed in header names, \n" + ((Object) charArrayBuilder));
    }

    public static final int b(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        int i2 = mutableRange.b;
        for (int i3 = mutableRange.a; i3 < i2; i3++) {
            char cCharAt = charArrayBuilder.charAt(i3);
            if (cCharAt == ':' && i3 != mutableRange.a) {
                mutableRange.a = i3 + 1;
                return i3;
            }
            if (Intrinsics.c(cCharAt, 32) <= 0 || StringsKt.N("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                int i4 = mutableRange.a;
                if (cCharAt == ':') {
                    throw new ParserException("Empty header names are not allowed as per RFC7230.");
                }
                if (i3 == i4) {
                    throw new ParserException("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
                }
                a(charArrayBuilder, cCharAt);
                throw null;
            }
        }
        throw new ParserException("No colon in HTTP header in " + charArrayBuilder.subSequence(mutableRange.a, mutableRange.b).toString() + " in builder: \n" + ((Object) charArrayBuilder));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0081 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0089 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fb A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0108 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #0 {all -> 0x0085, blocks: (B:23:0x0079, B:25:0x0081, B:29:0x0089, B:32:0x0094, B:35:0x00a0, B:38:0x00ac, B:40:0x00b1, B:56:0x00e3, B:19:0x0061, B:43:0x00ba, B:52:0x00d0, B:53:0x00d3, B:54:0x00d4, B:55:0x00db, B:57:0x00f3, B:58:0x00fa, B:59:0x00fb, B:61:0x0108), top: B:65:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ac A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0074 -> B:65:0x0079). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(io.ktor.utils.io.ByteReadChannel r17, io.ktor.http.cio.internals.CharArrayBuilder r18, io.ktor.http.cio.internals.MutableRange r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt.c(io.ktor.utils.io.ByteReadChannel, io.ktor.http.cio.internals.CharArrayBuilder, io.ktor.http.cio.internals.MutableRange, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final HttpMethod d(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        TokenizerKt.b(charArrayBuilder, mutableRange);
        HttpMethod httpMethod = (HttpMethod) CollectionsKt.f0(AsciiCharTree.a(CharsKt.a, charArrayBuilder, mutableRange.a, mutableRange.b, new xo(28)));
        if (httpMethod != null) {
            mutableRange.a = httpMethod.a.length() + mutableRange.a;
            return httpMethod;
        }
        int iA = TokenizerKt.a(charArrayBuilder, mutableRange);
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(mutableRange.a, iA);
        mutableRange.a = iA;
        return new HttpMethod(charSequenceSubSequence.toString());
    }

    public static final int e(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        TokenizerKt.b(charArrayBuilder, mutableRange);
        int i2 = mutableRange.b;
        int i3 = 0;
        for (int i4 = mutableRange.a; i4 < i2; i4++) {
            char cCharAt = charArrayBuilder.charAt(i4);
            if (cCharAt == ' ') {
                if (i3 >= 100 && i3 <= 999) {
                    i2 = i4;
                    break;
                }
                throw new ParserException(ij6.o("Status-code must be 3-digit. Status received: ", i3, '.'));
            }
            if ('0' > cCharAt || cCharAt >= ':') {
                throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + charArrayBuilder.subSequence(mutableRange.a, TokenizerKt.a(charArrayBuilder, mutableRange)).toString());
            }
            i3 = (i3 * 10) + (cCharAt - '0');
        }
        mutableRange.a = i2;
        return i3;
    }

    public static final String f(CharArrayBuilder charArrayBuilder, MutableRange mutableRange) {
        TokenizerKt.b(charArrayBuilder, mutableRange);
        int i2 = mutableRange.a;
        int i3 = mutableRange.b;
        if (i2 >= i3) {
            l57.q(charArrayBuilder, "Failed to parse version: ");
            return null;
        }
        String str = (String) CollectionsKt.f0(AsciiCharTree.a(c, charArrayBuilder, i2, i3, new xo(29)));
        if (str != null) {
            mutableRange.a = str.length() + mutableRange.a;
            return str;
        }
        int iA = TokenizerKt.a(charArrayBuilder, mutableRange);
        CharSequence charSequenceSubSequence = charArrayBuilder.subSequence(mutableRange.a, iA);
        mutableRange.a = iA;
        throw new ParserException("Unsupported HTTP version: " + ((Object) charSequenceSubSequence));
    }

    public static final void g(CharSequence charSequence) {
        if (StringsKt.P(charSequence, ":")) {
            throw new ParserException("Host header with ':' should contains port: " + ((Object) charSequence));
        }
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            Character chValueOf = Character.valueOf(charSequence.charAt(i2));
            Set set = a;
            if (set.contains(chValueOf)) {
                throw new ParserException("Host cannot contain any of the following symbols: " + set);
            }
        }
    }
}
