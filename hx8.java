package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Unit;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hx8 extends Reader {
    public final lt0 a;
    public final Charset b;
    public boolean c;
    public InputStreamReader d;

    public hx8(lt0 lt0Var, Charset charset) {
        lt0Var.getClass();
        charset.getClass();
        this.a = lt0Var;
        this.b = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Unit unit;
        this.c = true;
        InputStreamReader inputStreamReader = this.d;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.a.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i2, int i3) throws IOException {
        cArr.getClass();
        if (this.c) {
            ho3.h("Stream closed");
            return 0;
        }
        InputStreamReader inputStreamReader = this.d;
        if (inputStreamReader == null) {
            lt0 lt0Var = this.a;
            inputStreamReader = new InputStreamReader(lt0Var.inputStream(), Util.readBomAsCharset(lt0Var, this.b));
            this.d = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i2, i3);
    }
}
