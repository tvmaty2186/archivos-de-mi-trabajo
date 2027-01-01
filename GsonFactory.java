package com.google.api.client.json.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import defpackage.hk5;
import defpackage.vj5;
import defpackage.wj5;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class GsonFactory extends vj5 {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class InstanceHolder {
        static final GsonFactory INSTANCE = new GsonFactory();
    }

    public static GsonFactory getDefaultInstance() {
        return InstanceHolder.INSTANCE;
    }

    public wj5 createJsonGenerator(Writer writer) {
        return new GsonGenerator(this, new JsonWriter(writer));
    }

    @Override // defpackage.vj5
    public hk5 createJsonParser(InputStream inputStream, Charset charset) {
        return charset == null ? createJsonParser(inputStream) : createJsonParser(new InputStreamReader(inputStream, charset));
    }

    @Override // defpackage.vj5
    public wj5 createJsonGenerator(OutputStream outputStream, Charset charset) {
        return createJsonGenerator(new OutputStreamWriter(outputStream, charset));
    }

    @Override // defpackage.vj5
    public hk5 createJsonParser(InputStream inputStream) {
        return createJsonParser(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
    }

    @Override // defpackage.vj5
    public hk5 createJsonParser(String str) {
        return createJsonParser(new StringReader(str));
    }

    @Override // defpackage.vj5
    public hk5 createJsonParser(Reader reader) {
        return new GsonParser(this, new JsonReader(reader));
    }
}
