package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class vj5 {
    public abstract wj5 createJsonGenerator(OutputStream outputStream, Charset charset);

    public final dk5 createJsonObjectParser() {
        return new dk5(this);
    }

    public abstract hk5 createJsonParser(InputStream inputStream);

    public abstract hk5 createJsonParser(InputStream inputStream, Charset charset);

    public abstract hk5 createJsonParser(Reader reader);

    public abstract hk5 createJsonParser(String str);

    public final <T> T fromInputStream(InputStream inputStream, Class<T> cls) throws IOException {
        return (T) createJsonParser(inputStream).parseAndClose((Class) cls);
    }

    public final <T> T fromReader(Reader reader, Class<T> cls) throws IOException {
        return (T) createJsonParser(reader).parseAndClose((Class) cls);
    }

    public final <T> T fromString(String str, Class<T> cls) throws IOException {
        return (T) createJsonParser(str).parse((Class) cls);
    }

    public final byte[] toByteArray(Object obj) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wj5 wj5VarCreateJsonGenerator = createJsonGenerator(byteArrayOutputStream, StandardCharsets.UTF_8);
        wj5VarCreateJsonGenerator.serialize(obj);
        wj5VarCreateJsonGenerator.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public final String toPrettyString(Object obj) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wj5 wj5VarCreateJsonGenerator = createJsonGenerator(byteArrayOutputStream, StandardCharsets.UTF_8);
        wj5VarCreateJsonGenerator.enablePrettyPrint();
        wj5VarCreateJsonGenerator.serialize(obj);
        wj5VarCreateJsonGenerator.flush();
        return byteArrayOutputStream.toString(C.UTF8_NAME);
    }

    public final String toString(Object obj) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wj5 wj5VarCreateJsonGenerator = createJsonGenerator(byteArrayOutputStream, StandardCharsets.UTF_8);
        wj5VarCreateJsonGenerator.serialize(obj);
        wj5VarCreateJsonGenerator.flush();
        return byteArrayOutputStream.toString(C.UTF8_NAME);
    }

    public final <T> T fromInputStream(InputStream inputStream, Charset charset, Class<T> cls) throws IOException {
        return (T) createJsonParser(inputStream, charset).parseAndClose((Class) cls);
    }
}
