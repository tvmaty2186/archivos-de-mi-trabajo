package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.text.Charsets;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kx8 implements Closeable {

    @NotNull
    public static final jx8 Companion = new jx8();

    @Nullable
    private Reader reader;

    @ff2
    @NotNull
    public static final kx8 create(@Nullable cg6 cg6Var, @NotNull ByteString byteString) {
        Companion.getClass();
        byteString.getClass();
        bt0 bt0Var = new bt0();
        bt0Var.h0(byteString);
        return new ix8(cg6Var, byteString.size(), bt0Var);
    }

    @NotNull
    public final InputStream byteStream() {
        return source().inputStream();
    }

    @NotNull
    public final ByteString byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            ho3.h(y02.i(jContentLength, "Cannot buffer entire body for content length: "));
            return null;
        }
        lt0 lt0VarSource = source();
        try {
            ByteString byteString = lt0VarSource.readByteString();
            l8c.b(lt0VarSource, null);
            int size = byteString.size();
            if (jContentLength == -1 || jContentLength == size) {
                return byteString;
            }
            gx8.d(size, jContentLength);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(lt0VarSource, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            ho3.h(y02.i(jContentLength, "Cannot buffer entire body for content length: "));
            return null;
        }
        lt0 lt0VarSource = source();
        try {
            byte[] byteArray = lt0VarSource.readByteArray();
            l8c.b(lt0VarSource, null);
            int length = byteArray.length;
            if (jContentLength == -1 || jContentLength == length) {
                return byteArray;
            }
            gx8.d(length, jContentLength);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(lt0VarSource, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final Reader charStream() {
        Charset charsetA;
        Reader hx8Var = this.reader;
        if (hx8Var == null) {
            lt0 lt0VarSource = source();
            cg6 cg6VarContentType = contentType();
            if (cg6VarContentType == null || (charsetA = cg6VarContentType.a(Charsets.UTF_8)) == null) {
                charsetA = Charsets.UTF_8;
            }
            hx8Var = new hx8(lt0VarSource, charsetA);
            this.reader = hx8Var;
        }
        return hx8Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public abstract long contentLength();

    public abstract cg6 contentType();

    public abstract lt0 source();

    @NotNull
    public final String string() throws IOException {
        Charset charsetA;
        lt0 lt0VarSource = source();
        try {
            lt0 lt0Var = lt0VarSource;
            cg6 cg6VarContentType = contentType();
            if (cg6VarContentType == null || (charsetA = cg6VarContentType.a(Charsets.UTF_8)) == null) {
                charsetA = Charsets.UTF_8;
            }
            String string = lt0Var.readString(Util.readBomAsCharset(lt0Var, charsetA));
            l8c.b(lt0VarSource, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(lt0VarSource, th);
                throw th2;
            }
        }
    }

    @ff2
    @NotNull
    public static final kx8 create(@Nullable cg6 cg6Var, @NotNull String str) {
        Companion.getClass();
        str.getClass();
        return jx8.a(str, cg6Var);
    }

    @ff2
    @NotNull
    public static final kx8 create(@Nullable cg6 cg6Var, @NotNull byte[] bArr) {
        Companion.getClass();
        bArr.getClass();
        return jx8.b(bArr, cg6Var);
    }

    @NotNull
    public static final kx8 create(@NotNull String str, @Nullable cg6 cg6Var) {
        Companion.getClass();
        return jx8.a(str, cg6Var);
    }

    @NotNull
    public static final kx8 create(@NotNull byte[] bArr, @Nullable cg6 cg6Var) {
        Companion.getClass();
        return jx8.b(bArr, cg6Var);
    }

    @NotNull
    public static final kx8 create(@NotNull ByteString byteString, @Nullable cg6 cg6Var) {
        Companion.getClass();
        byteString.getClass();
        bt0 bt0Var = new bt0();
        bt0Var.h0(byteString);
        return new ix8(cg6Var, byteString.size(), bt0Var);
    }

    @NotNull
    public static final kx8 create(@NotNull lt0 lt0Var, @Nullable cg6 cg6Var, long j) {
        Companion.getClass();
        lt0Var.getClass();
        return new ix8(cg6Var, j, lt0Var);
    }

    @ff2
    @NotNull
    public static final kx8 create(@Nullable cg6 cg6Var, long j, @NotNull lt0 lt0Var) {
        Companion.getClass();
        lt0Var.getClass();
        return new ix8(cg6Var, j, lt0Var);
    }
}
