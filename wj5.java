package defpackage;

import com.google.api.client.util.DateTime;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class wj5 implements Closeable, Flushable {
    public final void a(Object obj, boolean z) {
        boolean z2;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        if (m02.c(obj)) {
            writeNull();
            return;
        }
        if (obj instanceof String) {
            writeString((String) obj);
            return;
        }
        if (obj instanceof Number) {
            if (z) {
                writeString(obj.toString());
                return;
            }
            if (obj instanceof BigDecimal) {
                writeNumber((BigDecimal) obj);
                return;
            }
            if (obj instanceof BigInteger) {
                writeNumber((BigInteger) obj);
                return;
            }
            if (obj instanceof Long) {
                writeNumber(((Long) obj).longValue());
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Number) obj).floatValue();
                xz8.i((Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue)) ? false : true);
                writeNumber(fFloatValue);
                return;
            } else {
                if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                    writeNumber(((Number) obj).intValue());
                    return;
                }
                double dDoubleValue = ((Number) obj).doubleValue();
                xz8.i((Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? false : true);
                writeNumber(dDoubleValue);
                return;
            }
        }
        if (obj instanceof Boolean) {
            writeBoolean(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof DateTime) {
            writeString(((DateTime) obj).toStringRfc3339());
            return;
        }
        if (((obj instanceof Iterable) || cls.isArray()) && !(obj instanceof Map) && !(obj instanceof c74)) {
            writeStartArray();
            Iterator it = tv.K(obj).iterator();
            while (it.hasNext()) {
                a(it.next(), z);
            }
            writeEndArray();
            return;
        }
        if (cls.isEnum()) {
            String str = yk3.b((Enum) obj).d;
            if (str == null) {
                writeNull();
                return;
            } else {
                writeString(str);
                return;
            }
        }
        writeStartObject();
        boolean z3 = (obj instanceof Map) && !(obj instanceof c74);
        a81 a81VarB = z3 ? null : a81.b(cls, false);
        for (Map.Entry entry : m02.e(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String str2 = (String) entry.getKey();
                if (z3) {
                    z2 = z;
                } else {
                    yk3 yk3VarA = a81VarB.a(str2);
                    Field field = yk3VarA == null ? null : yk3VarA.b;
                    z2 = (field == null || field.getAnnotation(nk5.class) == null) ? false : true;
                }
                writeFieldName(str2);
                a(value, z2);
            }
        }
        writeEndObject();
    }

    public abstract void enablePrettyPrint();

    public abstract void flush();

    public final void serialize(Object obj) throws IOException {
        a(obj, false);
    }

    public abstract void writeBoolean(boolean z);

    public abstract void writeEndArray();

    public abstract void writeEndObject();

    public abstract void writeFieldName(String str);

    public abstract void writeNull();

    public abstract void writeNumber(double d);

    public abstract void writeNumber(float f);

    public abstract void writeNumber(int i2);

    public abstract void writeNumber(long j);

    public abstract void writeNumber(BigDecimal bigDecimal);

    public abstract void writeNumber(BigInteger bigInteger);

    public abstract void writeStartArray();

    public abstract void writeStartObject();

    public abstract void writeString(String str);
}
