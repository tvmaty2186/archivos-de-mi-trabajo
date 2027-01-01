package com.google.api.client.json.gson;

import com.google.gson.stream.JsonWriter;
import defpackage.vj5;
import defpackage.wj5;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class GsonGenerator extends wj5 {
    private final GsonFactory factory;
    private final JsonWriter writer;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class StringNumber extends Number {
        private static final long serialVersionUID = 1;
        private final String encodedValue;

        public StringNumber(String str) {
            this.encodedValue = str;
        }

        @Override // java.lang.Number
        public double doubleValue() {
            return 0.0d;
        }

        @Override // java.lang.Number
        public float floatValue() {
            return 0.0f;
        }

        @Override // java.lang.Number
        public int intValue() {
            return 0;
        }

        @Override // java.lang.Number
        public long longValue() {
            return 0L;
        }

        public String toString() {
            return this.encodedValue;
        }
    }

    public GsonGenerator(GsonFactory gsonFactory, JsonWriter jsonWriter) {
        this.factory = gsonFactory;
        this.writer = jsonWriter;
        jsonWriter.setLenient(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.writer.close();
    }

    @Override // defpackage.wj5
    public void enablePrettyPrint() throws IOException {
        this.writer.setIndent("  ");
    }

    @Override // defpackage.wj5, java.io.Flushable
    public void flush() throws IOException {
        this.writer.flush();
    }

    public vj5 getFactory() {
        return this.factory;
    }

    @Override // defpackage.wj5
    public void writeBoolean(boolean z) throws IOException {
        this.writer.value(z);
    }

    @Override // defpackage.wj5
    public void writeEndArray() throws IOException {
        this.writer.endArray();
    }

    @Override // defpackage.wj5
    public void writeEndObject() throws IOException {
        this.writer.endObject();
    }

    @Override // defpackage.wj5
    public void writeFieldName(String str) throws IOException {
        this.writer.name(str);
    }

    @Override // defpackage.wj5
    public void writeNull() throws IOException {
        this.writer.nullValue();
    }

    public void writeNumber(String str) throws IOException {
        this.writer.value(new StringNumber(str));
    }

    @Override // defpackage.wj5
    public void writeStartArray() throws IOException {
        this.writer.beginArray();
    }

    @Override // defpackage.wj5
    public void writeStartObject() throws IOException {
        this.writer.beginObject();
    }

    @Override // defpackage.wj5
    public void writeString(String str) throws IOException {
        this.writer.value(str);
    }

    @Override // defpackage.wj5
    public void writeNumber(long j) throws IOException {
        this.writer.value(j);
    }

    @Override // defpackage.wj5
    public void writeNumber(BigInteger bigInteger) throws IOException {
        this.writer.value(bigInteger);
    }

    @Override // defpackage.wj5
    public void writeNumber(double d) throws IOException {
        this.writer.value(d);
    }

    @Override // defpackage.wj5
    public void writeNumber(float f) throws IOException {
        this.writer.value(f);
    }

    @Override // defpackage.wj5
    public void writeNumber(BigDecimal bigDecimal) throws IOException {
        this.writer.value(bigDecimal);
    }

    @Override // defpackage.wj5
    public void writeNumber(int i2) throws IOException {
        this.writer.value(i2);
    }
}
