package io.adjoe.joshi;

import com.google.android.gms.ads.RequestConfiguration;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.js1;
import defpackage.kd4;
import defpackage.l2c;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u0000 R2\u00020\u0001:\u0001RB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u001c\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u0014\u0010\u001b\u001a\u00020\u00112\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\bH\u0002J\u001a\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020'H\u0002J\u001a\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020'H\u0002J\t\u0010*\u001a\u00020\"H\u0096\u0002J\u0010\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\bH\u0002J\b\u0010-\u001a\u00020\"H\u0016J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\bH\u0016J\b\u00101\u001a\u00020\u000bH\u0016J\b\u00102\u001a\u00020\u000eH\u0016J\u0010\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\"H\u0002J\u0015\u00105\u001a\u0004\u0018\u0001H6\"\u0004\b\u0000\u00106H\u0016¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\b\u00109\u001a\u00020\u0003H\u0016J\b\u0010:\u001a\u00020\u000eH\u0016J\b\u0010;\u001a\u00020\u000eH\u0002J\b\u0010<\u001a\u00020=H\u0016J\t\u0010>\u001a\u00020\bH\u0082\bJ\b\u0010?\u001a\u00020\u0001H\u0016J\b\u0010@\u001a\u00020\bH\u0002J\b\u0010A\u001a\u00020\bH\u0002J\b\u0010B\u001a\u00020\u0011H\u0016J\b\u0010C\u001a\u00020\u0015H\u0002J\b\u0010D\u001a\u00020\u0015H\u0002J\u0010\u0010E\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\bH\u0002J\u0010\u0010G\u001a\u00020\b2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010H\u001a\u00020\b2\u0006\u0010&\u001a\u00020'H\u0016J\u0011\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0082\bJ\b\u0010K\u001a\u00020\u0011H\u0016J\u0010\u0010L\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0015H\u0002J\b\u0010M\u001a\u00020\"H\u0002J\b\u0010N\u001a\u00020\u0011H\u0002J\b\u0010O\u001a\u00020\u0011H\u0002J\b\u0010P\u001a\u00020\u0011H\u0016J\b\u0010Q\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lio/adjoe/joshi/JsonUtf8Reader;", "Lio/adjoe/joshi/JsonReader;", "source", "Ljava/io/Reader;", "(Ljava/io/Reader;)V", "buffer", "", "limit", "", "peeked", "peekedLong", "", "peekedNumberLength", "peekedString", "", "pos", "beginArray", "", "beginObject", "captureCompositeRaw", "open", "", "out", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "captureQuotedRaw", "quote", "captureUnquotedRaw", "checkLenient", "close", "doPeek", "endArray", "endObject", "fillBuffer", "", "min", "findName", "name", "options", "Lio/adjoe/joshi/JsonReader$Options;", "findString", "string", "hasNext", "isLiteral", "c", "nextBoolean", "nextDouble", "", "nextInt", "nextLong", "nextName", "nextNonWhitespace", "throwOnEof", "nextNull", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Ljava/lang/Object;", "nextQuotedValue", "nextSource", "nextString", "nextUnquotedValue", "peek", "Lio/adjoe/joshi/JsonReader$Token;", "peekIfNone", "peekJson", "peekKeyword", "peekNumber", "promoteNameToValue", "readChar", "readEscapeCharacter", "readFromBuffer", "length", "selectName", "selectString", "setPeeked", "peekedType", "skipName", "skipQuotedValue", "skipToEndOfBlockComment", "skipToEndOfLine", "skipUnquotedValue", "skipValue", "toString", "Companion", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JsonUtf8Reader extends JsonReader {
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_BUFFERED_NAME = 15;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 18;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 16;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 17;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;

    @NotNull
    private static final String UNQUOTED_STRING_TERMINALS = "{}[]:, \n\t\r\f/\\;#=";

    @NotNull
    private char[] buffer;
    private int limit;
    private int peeked;
    private long peekedLong;
    private int peekedNumberLength;

    @Nullable
    private String peekedString;
    private int pos;

    @NotNull
    private final Reader source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonUtf8Reader(@NotNull Reader reader) {
        super((DefaultConstructorMarker) null);
        reader.getClass();
        this.buffer = new char[1024];
        this.source = reader;
        pushScope(6);
    }

    private final void captureCompositeRaw(char open, StringBuilder out) throws JsonEncodingException {
        out.append(open);
        int i2 = 1;
        while (i2 > 0) {
            char c = readChar();
            out.append(c);
            if (c == '\"' || c == '\'') {
                captureQuotedRaw(c, out);
            }
            if (c != '\"' && c != '\'') {
                if (c == '[' || c == '{') {
                    i2++;
                } else if (c == ']') {
                    if (open == '[') {
                        i2--;
                    }
                } else if (c == '}') {
                    if (open == '{') {
                        i2--;
                    }
                } else if (c == '/' && getLenient()) {
                    if (fillBuffer(1)) {
                        char c2 = readChar();
                        out.append(c2);
                        if (c2 == '/') {
                            while (fillBuffer(1)) {
                                char c3 = readChar();
                                out.append(c3);
                                if (c3 == '\n' || c3 == '\r') {
                                }
                            }
                            return;
                        }
                        if (c2 == '*') {
                            char c4 = 0;
                            while (fillBuffer(1)) {
                                char c5 = readChar();
                                out.append(c5);
                                if (c4 != '*' || c5 != '/') {
                                    c4 = c5;
                                }
                            }
                            return;
                        }
                        continue;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private final void captureQuotedRaw(char quote, StringBuilder out) throws JsonEncodingException {
        out.append(quote);
        while (true) {
            char c = readChar();
            out.append(c);
            if (c == quote) {
                return;
            }
            if (c == '\\') {
                char c2 = readChar();
                out.append(c2);
                if (c2 == 'u') {
                    for (int i2 = 0; i2 < 4; i2++) {
                        out.append(readChar());
                    }
                }
            } else if (c == '\n' || c == '\r') {
                throw new JsonEncodingException("Unterminated string at path ".concat(getPath()));
            }
        }
    }

    private final void captureUnquotedRaw(StringBuilder out) {
        while (fillBuffer(1)) {
            char c = this.buffer[this.pos];
            if (StringsKt.S(UNQUOTED_STRING_TERMINALS, c, 0, 6) != -1) {
                return;
            }
            out.append(c);
            this.pos++;
        }
    }

    private final void checkLenient() throws JsonEncodingException {
        if (!getLenient()) {
            throw new JsonEncodingException("Use JsonReader.setLenient(true) to accept malformed JSON at path ".concat(getPath()));
        }
    }

    private final int doPeek() throws JsonEncodingException {
        int[] iArr = this.scopes;
        int i2 = this.stackSize;
        int i3 = iArr[i2 - 1];
        int i4 = 2;
        switch (i3) {
            case 1:
                iArr[i2 - 1] = 2;
                break;
            case 2:
                char cNextNonWhitespace = (char) nextNonWhitespace(true);
                this.pos++;
                if (cNextNonWhitespace == ']') {
                    this.peeked = 4;
                    return 4;
                }
                if (cNextNonWhitespace == ';') {
                    checkLenient();
                } else if (cNextNonWhitespace != ',') {
                    throw new JsonEncodingException("Unterminated array at path ".concat(getPath()));
                }
                break;
                break;
            case 3:
            case 5:
                iArr[i2 - 1] = 4;
                if (i3 == 5) {
                    char cNextNonWhitespace2 = (char) nextNonWhitespace(true);
                    this.pos++;
                    if (cNextNonWhitespace2 == '}') {
                        this.peeked = 2;
                        return 2;
                    }
                    if (cNextNonWhitespace2 != ',') {
                        if (cNextNonWhitespace2 != ';') {
                            throw new JsonEncodingException("Unterminated object at path ".concat(getPath()));
                        }
                        checkLenient();
                    }
                }
                char cNextNonWhitespace3 = (char) nextNonWhitespace(true);
                if (cNextNonWhitespace3 == '\"') {
                    this.pos++;
                    i4 = 13;
                } else if (cNextNonWhitespace3 == '\'') {
                    this.pos++;
                    checkLenient();
                    i4 = 12;
                } else if (cNextNonWhitespace3 != '}') {
                    checkLenient();
                    if (!isLiteral(cNextNonWhitespace3)) {
                        throw new JsonEncodingException("Expected name at path ".concat(getPath()));
                    }
                    i4 = 14;
                } else {
                    if (i3 == 5) {
                        throw new JsonEncodingException("Expected name at path ".concat(getPath()));
                    }
                    this.pos++;
                }
                this.peeked = i4;
                return i4;
            case 4:
                iArr[i2 - 1] = 5;
                char cNextNonWhitespace4 = (char) nextNonWhitespace(true);
                this.pos++;
                if (cNextNonWhitespace4 != ':') {
                    if (cNextNonWhitespace4 != '=') {
                        throw new JsonEncodingException("Expected ':' at path ".concat(getPath()));
                    }
                    checkLenient();
                    if (fillBuffer(1)) {
                        char[] cArr = this.buffer;
                        int i5 = this.pos;
                        if (cArr[i5] == '>') {
                            this.pos = i5 + 1;
                        }
                    }
                }
                break;
            case 6:
                iArr[i2 - 1] = 7;
                break;
            case 7:
                if (nextNonWhitespace(false) == -1) {
                    this.peeked = 18;
                    return 18;
                }
                checkLenient();
                break;
            default:
                if (i3 == 8) {
                    j2b.h("JsonReader is closed");
                    return 0;
                }
                break;
        }
        char cNextNonWhitespace5 = (char) nextNonWhitespace(true);
        if (cNextNonWhitespace5 == ']') {
            if (i3 == 1) {
                this.pos++;
                this.peeked = 4;
                return 4;
            }
            if (i3 != 2) {
                throw new JsonEncodingException("Unexpected value at path ".concat(getPath()));
            }
            checkLenient();
            this.peeked = 7;
            return 7;
        }
        if (cNextNonWhitespace5 == ';' || cNextNonWhitespace5 == ',') {
            if (i3 != 1 && i3 != 2) {
                throw new JsonEncodingException("Unexpected value at path ".concat(getPath()));
            }
            checkLenient();
            this.peeked = 7;
            return 7;
        }
        if (cNextNonWhitespace5 == '\'') {
            checkLenient();
            this.pos++;
            this.peeked = 8;
            return 8;
        }
        if (cNextNonWhitespace5 == '\"') {
            this.pos++;
            this.peeked = 9;
            return 9;
        }
        if (cNextNonWhitespace5 == '[') {
            this.pos++;
            this.peeked = 3;
            return 3;
        }
        if (cNextNonWhitespace5 == '{') {
            this.pos++;
            this.peeked = 1;
            return 1;
        }
        int iPeekKeyword = peekKeyword();
        if (iPeekKeyword != 0) {
            return iPeekKeyword;
        }
        int iPeekNumber = peekNumber();
        if (iPeekNumber != 0) {
            return iPeekNumber;
        }
        if (!isLiteral(this.buffer[this.pos])) {
            throw new JsonEncodingException("Expected value at path ".concat(getPath()));
        }
        checkLenient();
        this.peeked = 10;
        return 10;
    }

    private final boolean fillBuffer(int min) throws IOException {
        int i2 = this.limit;
        int i3 = this.pos;
        int i4 = i2 - i3;
        if (i4 > 0) {
            char[] cArr = this.buffer;
            System.arraycopy(cArr, i3, cArr, 0, i4);
        }
        this.limit = i4;
        this.pos = 0;
        while (true) {
            int i5 = this.limit;
            if (i5 >= min) {
                return true;
            }
            Reader reader = this.source;
            char[] cArr2 = this.buffer;
            int i6 = reader.read(cArr2, i5, cArr2.length - i5);
            int i7 = this.limit;
            if (i6 == -1) {
                return i7 >= min;
            }
            this.limit = i7 + i6;
        }
    }

    private final int findName(String name, JsonReader.Options options) {
        String[] strings = options.getStrings();
        int length = strings.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (Intrinsics.b(strings[i2], name)) {
                break;
            }
            i2++;
        }
        if (i2 <= -1) {
            return -1;
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = name;
        return i2;
    }

    private final int findString(String string, JsonReader.Options options) {
        String[] strings = options.getStrings();
        int length = strings.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (Intrinsics.b(strings[i2], string)) {
                break;
            }
            i2++;
        }
        if (i2 <= -1) {
            return -1;
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i3 = this.stackSize - 1;
        iArr[i3] = iArr[i3] + 1;
        return i2;
    }

    private final boolean isLiteral(int c) throws IOException {
        char c2 = (char) c;
        if (c2 != '/' && c2 != '\\' && c2 != ';' && c2 != '#' && c2 != '=') {
            return (c2 == '{' || c2 == '}' || c2 == '[' || c2 == ']' || c2 == ':' || c2 == ',' || c2 == ' ' || c2 == '\t' || c2 == '\f' || c2 == '\r' || c2 == '\n') ? false : true;
        }
        checkLenient();
        return false;
    }

    private final int nextNonWhitespace(boolean throwOnEof) throws JsonEncodingException {
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i2 = this.pos;
            char c = cArr[i2];
            if (c == '\n' || c == ' ' || c == '\r' || c == '\t') {
                this.pos = i2 + 1;
            } else if (c == '/') {
                checkLenient();
                if (!fillBuffer(2)) {
                    return 47;
                }
                char[] cArr2 = this.buffer;
                int i3 = this.pos;
                char c2 = cArr2[i3 + 1];
                if (c2 == '*') {
                    this.pos = i3 + 2;
                    if (!skipToEndOfBlockComment()) {
                        throw new JsonEncodingException("Unterminated comment at path ".concat(getPath()));
                    }
                } else {
                    if (c2 != '/') {
                        return 47;
                    }
                    this.pos = i3 + 2;
                    skipToEndOfLine();
                }
            } else {
                if (c != '#') {
                    return c;
                }
                checkLenient();
                this.pos++;
                skipToEndOfLine();
            }
        }
        if (throwOnEof) {
            throw new JsonEncodingException("End of input at path ".concat(getPath()));
        }
        return -1;
    }

    private final String nextQuotedValue(char quote) throws JsonEncodingException {
        StringBuilder sb = new StringBuilder();
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i2 = this.pos;
            this.pos = i2 + 1;
            char c = cArr[i2];
            if (c == quote) {
                return sb.toString();
            }
            if (c == '\\') {
                sb.append(readEscapeCharacter());
            } else {
                sb.append(c);
            }
        }
        throw new JsonEncodingException("Unterminated string at path ".concat(getPath()));
    }

    private final String nextUnquotedValue() {
        StringBuilder sb = new StringBuilder();
        while (fillBuffer(1)) {
            char c = this.buffer[this.pos];
            if (StringsKt.S(UNQUOTED_STRING_TERMINALS, c, 0, 6) != -1) {
                return sb.toString();
            }
            this.pos++;
            sb.append(c);
        }
        return sb.toString();
    }

    private final int peekIfNone() {
        int i2 = this.peeked;
        return i2 == 0 ? doPeek() : i2;
    }

    private final int peekKeyword() {
        String str;
        String str2;
        int i2;
        char c = this.buffer[this.pos];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i2 = 5;
        } else if (c == 'f' || c == 'F') {
            str = TJAdUnitConstants.String.FALSE;
            str2 = "FALSE";
            i2 = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i2 = 7;
        }
        int length = str.length();
        if (!fillBuffer(length)) {
            return 0;
        }
        for (int i3 = 1; i3 < length; i3++) {
            char c2 = this.buffer[this.pos + i3];
            if (c2 != str.charAt(i3) && c2 != str2.charAt(i3)) {
                return 0;
            }
        }
        if (fillBuffer(length + 1) && isLiteral(this.buffer[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.peeked = i2;
        return i2;
    }

    private final int peekNumber() {
        long j;
        int i2;
        boolean z = true;
        int i3 = 0;
        char c = 0;
        long j2 = 0;
        boolean z2 = false;
        while (true) {
            i3++;
            if (!fillBuffer(i3)) {
                j = 0;
                i2 = 0;
                break;
            }
            j = 0;
            char c2 = this.buffer[this.pos + i3];
            i2 = 0;
            if (c2 == '-') {
                if (c != 0) {
                    if (c != 5) {
                        return 0;
                    }
                    c = 6;
                } else {
                    c = 1;
                    z2 = true;
                }
            } else if (c2 == '+') {
                if (c != 5) {
                    return 0;
                }
                c = 6;
            } else if (c2 == 'e' || c2 == 'E') {
                if (c != 2 && c != 4) {
                    return 0;
                }
                c = 5;
            } else if (c2 == '.') {
                if (c != 2) {
                    return 0;
                }
                c = 3;
            } else {
                if ('0' > c2 || c2 >= ':') {
                    if (!isLiteral(c2)) {
                        break;
                    }
                    return 0;
                }
                if (c == 0 || c == 1) {
                    j2 = -(c2 - '0');
                    c = 2;
                } else if (c != 2) {
                    if (c == 3) {
                        c = 4;
                    } else if (c == 5 || c == 6) {
                        c = 7;
                    }
                } else {
                    if (j2 == 0) {
                        return 0;
                    }
                    long j3 = (10 * j2) - ((long) (c2 - '0'));
                    z = z && (j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2));
                    j2 = j3;
                }
            }
        }
        if (c == 2 && z && ((j2 != Long.MIN_VALUE || z2) && (j2 != j || !z2))) {
            if (!z2) {
                j2 = -j2;
            }
            this.peekedLong = j2;
            this.pos += i3;
            this.peeked = 16;
            return 16;
        }
        if (c != 2 && c != 4 && c != 7) {
            return i2;
        }
        this.peekedNumberLength = i3;
        this.peeked = 17;
        return 17;
    }

    private final char readChar() throws JsonEncodingException {
        if (!fillBuffer(1)) {
            throw new JsonEncodingException("Unexpected end of input at path ".concat(getPath()));
        }
        char[] cArr = this.buffer;
        int i2 = this.pos;
        this.pos = i2 + 1;
        return cArr[i2];
    }

    private final char readEscapeCharacter() throws JsonEncodingException {
        int i2;
        if (!fillBuffer(1)) {
            throw new JsonEncodingException("Unterminated escape sequence at path ".concat(getPath()));
        }
        char[] cArr = this.buffer;
        int i3 = this.pos;
        this.pos = i3 + 1;
        char c = cArr[i3];
        if (c != 'u') {
            if (c == 't') {
                return '\t';
            }
            if (c == 'b') {
                return '\b';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == '\n' || c == '\'' || c == '\"' || c == '\\' || c == '/' || getLenient()) {
                return c;
            }
            StringBuilder sbS = ij6.s(ij6.n("Invalid escape sequence: ", c), " at path ");
            sbS.append(getPath());
            throw new JsonEncodingException(sbS.toString());
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 4; i5++) {
            if (!fillBuffer(1)) {
                throw new JsonEncodingException("Unterminated escape sequence at path ".concat(getPath()));
            }
            char[] cArr2 = this.buffer;
            int i6 = this.pos;
            this.pos = i6 + 1;
            char c2 = cArr2[i6];
            int i7 = i4 << 4;
            if ('0' <= c2 && c2 < ':') {
                i2 = c2 - '0';
            } else if ('a' <= c2 && c2 < 'g') {
                i2 = c2 - 'W';
            } else {
                if ('A' > c2 || c2 >= 'G') {
                    StringBuilder sbS2 = ij6.s(ij6.n("\\u", c2), " at path ");
                    sbS2.append(getPath());
                    throw new JsonEncodingException(sbS2.toString());
                }
                i2 = c2 - '7';
            }
            i4 = i7 | i2;
        }
        return (char) i4;
    }

    private final String readFromBuffer(int length) throws JsonEncodingException {
        if (!fillBuffer(length)) {
            throw new JsonEncodingException("Unexpected end of input at path ".concat(getPath()));
        }
        String str = new String(this.buffer, this.pos, length);
        this.pos += length;
        return str;
    }

    private final int setPeeked(int peekedType) {
        this.peeked = peekedType;
        return peekedType;
    }

    private final void skipQuotedValue(char quote) throws JsonEncodingException {
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i2 = this.pos;
            this.pos = i2 + 1;
            char c = cArr[i2];
            if (c == quote) {
                return;
            }
            if (c == '\\') {
                readEscapeCharacter();
            }
        }
        throw new JsonEncodingException("Unterminated string at path ".concat(getPath()));
    }

    private final boolean skipToEndOfBlockComment() {
        while (fillBuffer(2)) {
            char[] cArr = this.buffer;
            int i2 = this.pos;
            if (cArr[i2] == '*' && cArr[i2 + 1] == '/') {
                this.pos = i2 + 2;
                return true;
            }
            this.pos = i2 + 1;
        }
        return false;
    }

    private final void skipToEndOfLine() {
        while (fillBuffer(1)) {
            char[] cArr = this.buffer;
            int i2 = this.pos;
            this.pos = i2 + 1;
            char c = cArr[i2];
            if (c == '\n' || c == '\r') {
                return;
            }
        }
    }

    private final void skipUnquotedValue() {
        while (fillBuffer(1) && StringsKt.S(UNQUOTED_STRING_TERMINALS, this.buffer[this.pos], 0, 6) == -1) {
            this.pos++;
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void beginArray() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 3) {
            pushScope(1);
            this.pathIndices[this.stackSize - 1] = 0;
            this.peeked = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(peek());
            kd4.o(sb, " at path ", getPath());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void beginObject() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 1) {
            pushScope(3);
            this.peeked = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(peek());
            kd4.o(sb, " at path ", getPath());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.peeked = 0;
        this.scopes[0] = 8;
        this.stackSize = 1;
        this.source.close();
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void endArray() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 4) {
            StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
            sb.append(peek());
            kd4.o(sb, " at path ", getPath());
        } else {
            int i2 = this.stackSize;
            this.stackSize = i2 - 1;
            int[] iArr = this.pathIndices;
            int i3 = i2 - 2;
            iArr[i3] = iArr[i3] + 1;
            this.peeked = 0;
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void endObject() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2) {
            StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
            sb.append(peek());
            kd4.o(sb, " at path ", getPath());
            return;
        }
        int i2 = this.stackSize;
        int i3 = i2 - 1;
        this.stackSize = i3;
        this.pathNames[i3] = null;
        int[] iArr = this.pathIndices;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.peeked = 0;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final boolean hasNext() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4 || iDoPeek == 18) ? false : true;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final boolean nextBoolean() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iDoPeek != 6) {
            StringBuilder sb = new StringBuilder("Expected a boolean but was ");
            sb.append(peek());
            kd4.o(sb, " at path ", getPath());
            return false;
        }
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i3 = this.stackSize - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final double nextDouble() throws JsonEncodingException {
        String fromBuffer;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.peekedLong;
        }
        if (iDoPeek != 17) {
            switch (iDoPeek) {
                case 8:
                    fromBuffer = nextQuotedValue('\'');
                    this.peekedString = fromBuffer;
                    break;
                case 9:
                    fromBuffer = nextQuotedValue('\"');
                    this.peekedString = fromBuffer;
                    break;
                case 10:
                    fromBuffer = nextUnquotedValue();
                    this.peekedString = fromBuffer;
                    break;
                case 11:
                    fromBuffer = this.peekedString;
                    break;
                default:
                    StringBuilder sb = new StringBuilder("Expected a double but was ");
                    sb.append(peek());
                    kd4.o(sb, " at path ", getPath());
                    return 0.0d;
            }
        } else {
            fromBuffer = readFromBuffer(this.peekedNumberLength);
            this.peekedString = fromBuffer;
        }
        this.peeked = 11;
        try {
            double d = Double.parseDouble(fromBuffer);
            if (getLenient() || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.peekedString = null;
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i3 = this.stackSize - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return d;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            StringBuilder sbO = js1.o("Expected a double but was ", fromBuffer, " at path ");
            sbO.append(getPath());
            throw new JsonDataException(sbO.toString());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final int nextInt() throws JsonEncodingException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            long j = this.peekedLong;
            int i2 = (int) j;
            if (j == i2) {
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i3 = this.stackSize - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new JsonDataException("Expected an int but was " + this.peekedLong + " at path " + getPath());
        }
        if (iDoPeek == 8 || iDoPeek == 9) {
            strNextQuotedValue = nextQuotedValue(iDoPeek == 9 ? '\"' : '\'');
            this.peekedString = strNextQuotedValue;
            try {
                int i4 = Integer.parseInt(strNextQuotedValue);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i5 = this.stackSize - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek == 11) {
            strNextQuotedValue = this.peekedString;
        } else {
            if (iDoPeek != 17) {
                StringBuilder sb = new StringBuilder("Expected an int but was ");
                sb.append(peek());
                kd4.o(sb, " at path ", getPath());
                return 0;
            }
            strNextQuotedValue = readFromBuffer(this.peekedNumberLength);
            this.peekedString = strNextQuotedValue;
        }
        this.peeked = 11;
        try {
            double d = Double.parseDouble(strNextQuotedValue);
            int i6 = (int) d;
            if (i6 != d) {
                StringBuilder sbO = js1.o("Expected an int but was ", strNextQuotedValue, " at path ");
                sbO.append(getPath());
                throw new JsonDataException(sbO.toString());
            }
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr3 = this.pathIndices;
            int i7 = this.stackSize - 1;
            iArr3[i7] = iArr3[i7] + 1;
            return i6;
        } catch (NumberFormatException unused2) {
            StringBuilder sbO2 = js1.o("Expected an int but was ", strNextQuotedValue, " at path ");
            sbO2.append(getPath());
            throw new JsonDataException(sbO2.toString());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final long nextLong() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 17) {
            this.peekedString = readFromBuffer(this.peekedNumberLength);
        } else if (iDoPeek == 9 || iDoPeek == 8) {
            String strNextQuotedValue = nextQuotedValue(iDoPeek == 9 ? '\"' : '\'');
            this.peekedString = strNextQuotedValue;
            try {
                long j = Long.parseLong(strNextQuotedValue);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i3 = this.stackSize - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        } else if (iDoPeek != 11) {
            StringBuilder sb = new StringBuilder("Expected a long but was ");
            sb.append(peek());
            kd4.o(sb, " at path ", getPath());
            return 0L;
        }
        this.peeked = 11;
        try {
            long jLongValueExact = new BigDecimal(this.peekedString).longValueExact();
            this.peekedString = null;
            this.peeked = 0;
            int[] iArr3 = this.pathIndices;
            int i4 = this.stackSize - 1;
            iArr3[i4] = iArr3[i4] + 1;
            return jLongValueExact;
        } catch (ArithmeticException unused2) {
            throw new JsonDataException("Expected a long but was " + this.peekedString + " at path " + getPath());
        } catch (NumberFormatException unused3) {
            throw new JsonDataException("Expected a long but was " + this.peekedString + " at path " + getPath());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 12:
                strNextQuotedValue = nextQuotedValue('\'');
                break;
            case 13:
                strNextQuotedValue = nextQuotedValue('\"');
                break;
            case 14:
                strNextQuotedValue = nextUnquotedValue();
                break;
            case 15:
                strNextQuotedValue = this.peekedString;
                strNextQuotedValue.getClass();
                this.peekedString = null;
                break;
            default:
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(peek());
                kd4.o(sb, " at path ", getPath());
                return null;
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    @Override // io.adjoe.joshi.JsonReader
    @Nullable
    public final <T> T nextNull() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 7) {
            StringBuilder sb = new StringBuilder("Expected null but was ");
            sb.append(peek());
            kd4.o(sb, " at path ", getPath());
            return null;
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final Reader nextSource() throws JsonEncodingException {
        StringBuilder sb = new StringBuilder();
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                captureCompositeRaw('{', sb);
                this.peeked = 0;
                int[] iArr = this.pathIndices;
                int i2 = this.stackSize - 1;
                iArr[i2] = iArr[i2] + 1;
                return new StringReader(sb.toString());
            case 2:
            case 4:
                StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                sb2.append(peek());
                kd4.o(sb2, " at path ", getPath());
                return null;
            case 3:
                captureCompositeRaw('[', sb);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i3 = this.stackSize - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return new StringReader(sb.toString());
            case 5:
                sb.append("true");
                this.peeked = 0;
                int[] iArr3 = this.pathIndices;
                int i4 = this.stackSize - 1;
                iArr3[i4] = iArr3[i4] + 1;
                return new StringReader(sb.toString());
            case 6:
                sb.append(TJAdUnitConstants.String.FALSE);
                this.peeked = 0;
                int[] iArr4 = this.pathIndices;
                int i5 = this.stackSize - 1;
                iArr4[i5] = iArr4[i5] + 1;
                return new StringReader(sb.toString());
            case 7:
                sb.append("null");
                this.peeked = 0;
                int[] iArr5 = this.pathIndices;
                int i6 = this.stackSize - 1;
                iArr5[i6] = iArr5[i6] + 1;
                return new StringReader(sb.toString());
            case 8:
                checkLenient();
                captureQuotedRaw('\'', sb);
                this.peeked = 0;
                int[] iArr6 = this.pathIndices;
                int i7 = this.stackSize - 1;
                iArr6[i7] = iArr6[i7] + 1;
                return new StringReader(sb.toString());
            case 9:
                captureQuotedRaw('\"', sb);
                this.peeked = 0;
                int[] iArr7 = this.pathIndices;
                int i8 = this.stackSize - 1;
                iArr7[i8] = iArr7[i8] + 1;
                return new StringReader(sb.toString());
            case 10:
                checkLenient();
                captureUnquotedRaw(sb);
                this.peeked = 0;
                int[] iArr8 = this.pathIndices;
                int i9 = this.stackSize - 1;
                iArr8[i9] = iArr8[i9] + 1;
                return new StringReader(sb.toString());
            default:
                switch (iDoPeek) {
                    case 16:
                        sb.append(String.valueOf(this.peekedLong));
                        break;
                    case 17:
                        sb.append(readFromBuffer(this.peekedNumberLength));
                        break;
                    case 18:
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(peek());
                        kd4.o(sb3, " at path ", getPath());
                        return null;
                    default:
                        StringBuilder sb4 = new StringBuilder("Expected a value but was ");
                        sb4.append(peek());
                        kd4.o(sb4, " at path ", getPath());
                        return null;
                }
                this.peeked = 0;
                int[] iArr9 = this.pathIndices;
                int i10 = this.stackSize - 1;
                iArr9[i10] = iArr9[i10] + 1;
                return new StringReader(sb.toString());
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final String nextString() throws JsonEncodingException {
        String strValueOf;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 16) {
            strValueOf = String.valueOf(this.peekedLong);
        } else if (iDoPeek != 17) {
            switch (iDoPeek) {
                case 8:
                    strValueOf = nextQuotedValue('\'');
                    break;
                case 9:
                    strValueOf = nextQuotedValue('\"');
                    break;
                case 10:
                    strValueOf = nextUnquotedValue();
                    break;
                case 11:
                    strValueOf = this.peekedString;
                    strValueOf.getClass();
                    this.peekedString = null;
                    break;
                default:
                    StringBuilder sb = new StringBuilder("Expected a string but was ");
                    sb.append(peek());
                    kd4.o(sb, " at path ", getPath());
                    return null;
            }
        } else {
            strValueOf = readFromBuffer(this.peekedNumberLength);
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return strValueOf;
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final JsonReader.Token peek() throws JsonEncodingException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                l2c.o();
                return null;
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    @NotNull
    public final JsonReader peekJson() {
        throw new UnsupportedOperationException("peekJson() is not supported by this JsonUtf8Reader");
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void promoteNameToValue() {
        if (hasNext()) {
            this.peekedString = nextName();
            this.peeked = 11;
        }
    }

    @Override // io.adjoe.joshi.JsonReader
    public final int selectName(@NotNull JsonReader.Options options) throws IOException {
        options.getClass();
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 12 || iDoPeek > 15) {
            return -1;
        }
        if (iDoPeek == 15) {
            return findName(this.peekedString, options);
        }
        String str = this.pathNames[this.stackSize - 1];
        String strNextName = nextName();
        int iFindName = findName(strNextName, options);
        if (iFindName == -1) {
            this.peeked = 15;
            this.peekedString = strNextName;
            this.pathNames[this.stackSize - 1] = str;
        }
        return iFindName;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final int selectString(@NotNull JsonReader.Options options) throws JsonEncodingException {
        options.getClass();
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek < 8 || iDoPeek > 11) {
            return -1;
        }
        if (iDoPeek == 11) {
            return findString(this.peekedString, options);
        }
        String strNextString = nextString();
        int iFindString = findString(strNextString, options);
        if (iFindString == -1) {
            this.peeked = 11;
            this.peekedString = strNextString;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] - 1;
        }
        return iFindString;
    }

    @Override // io.adjoe.joshi.JsonReader
    public final void skipName() throws IOException {
        if (getFailOnUnknown()) {
            JsonReader.Token tokenPeek = peek();
            nextName();
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(tokenPeek);
            kd4.o(sb, " at ", getPath());
            return;
        }
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            skipUnquotedValue();
        } else if (iDoPeek == 13) {
            skipQuotedValue('\"');
        } else if (iDoPeek == 12) {
            skipQuotedValue('\'');
        } else if (iDoPeek != 15) {
            StringBuilder sb2 = new StringBuilder("Expected a name but was ");
            sb2.append(peek());
            kd4.o(sb2, " at path ", getPath());
            return;
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = "null";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.adjoe.joshi.JsonReader
    public final void skipValue() throws JsonEncodingException {
        if (getFailOnUnknown()) {
            StringBuilder sb = new StringBuilder("Cannot skip unexpected ");
            sb.append(peek());
            kd4.o(sb, " at ", getPath());
            return;
        }
        int i2 = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            switch (iDoPeek) {
                case 1:
                    pushScope(3);
                    i2++;
                    this.peeked = 0;
                    break;
                case 2:
                    i2--;
                    if (i2 < 0) {
                        StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                        sb2.append(peek());
                        kd4.o(sb2, " at path ", getPath());
                    } else {
                        this.stackSize--;
                        this.peeked = 0;
                    }
                    break;
                case 3:
                    pushScope(1);
                    i2++;
                    this.peeked = 0;
                    break;
                case 4:
                    i2--;
                    if (i2 < 0) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(peek());
                        kd4.o(sb3, " at path ", getPath());
                    } else {
                        this.stackSize--;
                        this.peeked = 0;
                    }
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                case 16:
                default:
                    this.peeked = 0;
                    break;
                case 8:
                case 12:
                    skipQuotedValue('\'');
                    this.peeked = 0;
                    break;
                case 9:
                case 13:
                    skipQuotedValue('\"');
                    this.peeked = 0;
                    break;
                case 10:
                case 14:
                    skipUnquotedValue();
                    this.peeked = 0;
                    break;
                case 17:
                    skipUnquotedValue();
                    this.peeked = 0;
                    break;
                case 18:
                    StringBuilder sb4 = new StringBuilder("Expected a value but was ");
                    sb4.append(peek());
                    kd4.o(sb4, " at path ", getPath());
                    break;
            }
            return;
        } while (i2 != 0);
        int[] iArr = this.pathIndices;
        int i3 = this.stackSize;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.pathNames[i3 - 1] = "null";
    }

    @NotNull
    public final String toString() {
        return "JsonReader(" + this.source + ')';
    }
}
