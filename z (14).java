package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.x7c;
import defpackage.yz0;
import defpackage.zg0;
import java.io.Closeable;
import java.io.IOException;
import java.io.StringWriter;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z implements Closeable {
    public final StringWriter a;
    public final ArrayList b;
    public final String c;

    public z(StringWriter stringWriter) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(w.f);
        this.c = ":";
        this.a = stringWriter;
    }

    public final void a(Object obj) {
        if (obj == null) {
            a(false);
            this.a.write("null");
            return;
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            a(false);
            this.a.write(zBooleanValue ? "true" : TJAdUnitConstants.String.FALSE);
            return;
        }
        if (obj instanceof Number) {
            if (obj instanceof Long) {
                long jLongValue = ((Number) obj).longValue();
                a(false);
                this.a.write(Long.toString(jLongValue));
                return;
            }
            if (obj instanceof Double) {
                double dDoubleValue = ((Number) obj).doubleValue();
                if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                    x7c.l("Numeric values must be finite, but was ", dDoubleValue);
                    return;
                } else {
                    a(false);
                    this.a.append((CharSequence) Double.toString(dDoubleValue));
                    return;
                }
            }
            Number number = (Number) obj;
            String string = number.toString();
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                ho3.g(number, "Numeric values must be finite, but was ");
                return;
            } else {
                a(false);
                this.a.append((CharSequence) string);
                return;
            }
        }
        if (obj instanceof String) {
            a(false);
            a((String) obj);
            return;
        }
        if (obj instanceof r) {
            a(false);
            throw null;
        }
        if (obj instanceof Collection) {
            w wVar = w.a;
            a(true);
            this.b.add(wVar);
            this.a.write("[");
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            a(w.a, w.b, "]");
            return;
        }
        if (obj instanceof Map) {
            w wVar2 = w.c;
            a(true);
            this.b.add(wVar2);
            this.a.write("{");
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String strValueOf = String.valueOf(entry.getKey());
                w wVar3 = (w) yz0.e(1, this.b);
                if (wVar3 == w.e) {
                    this.a.write(44);
                } else if (wVar3 != w.c) {
                    x7c.j(this.b, "Nesting problem: ");
                    return;
                }
                w wVar4 = w.d;
                ArrayList arrayList = this.b;
                arrayList.set(arrayList.size() - 1, wVar4);
                a(strValueOf);
                a(entry.getValue());
            }
            a(w.c, w.e, "}");
            return;
        }
        if (obj instanceof Date) {
            String str = ((DateFormat) l.a.get()).format((Date) obj);
            if (str == null) {
                a(false);
                this.a.write("null");
                return;
            } else {
                a(false);
                a(str);
                return;
            }
        }
        if (!(obj instanceof Object[])) {
            zg0.p("Unknown type: ".concat(obj.getClass().getName()));
            return;
        }
        w wVar5 = w.a;
        a(true);
        this.b.add(wVar5);
        this.a.write("[");
        for (Object obj2 : (Object[]) obj) {
            a(obj2);
        }
        a(w.a, w.b, "]");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        if (((w) yz0.e(1, this.b)) == w.g) {
            return;
        }
        ho3.h("Incomplete document");
    }

    public final z a(w wVar, w wVar2, String str) throws IOException {
        w wVar3 = (w) yz0.e(1, this.b);
        if (wVar3 != wVar2 && wVar3 != wVar) {
            x7c.j(this.b, "Nesting problem: ");
            return null;
        }
        ArrayList arrayList = this.b;
        arrayList.remove(arrayList.size() - 1);
        this.a.write(str);
        return this;
    }

    public final void a(boolean z) throws IOException {
        int iOrdinal = ((w) yz0.e(1, this.b)).ordinal();
        if (iOrdinal == 0) {
            w wVar = w.b;
            ArrayList arrayList = this.b;
            arrayList.set(arrayList.size() - 1, wVar);
            return;
        }
        if (iOrdinal == 1) {
            this.a.append(',');
            return;
        }
        if (iOrdinal == 3) {
            this.a.append((CharSequence) this.c);
            w wVar2 = w.e;
            ArrayList arrayList2 = this.b;
            arrayList2.set(arrayList2.size() - 1, wVar2);
            return;
        }
        if (iOrdinal != 5) {
            if (iOrdinal != 6) {
                x7c.j(this.b, "Nesting problem: ");
                return;
            } else {
                j2b.h("JSON must have only one top-level value.");
                return;
            }
        }
        if (z) {
            w wVar3 = w.g;
            ArrayList arrayList3 = this.b;
            arrayList3.set(arrayList3.size() - 1, wVar3);
            return;
        }
        j2b.h("JSON must start with an array or an object.");
    }

    public final void a(String str) throws IOException {
        this.a.write("\"");
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\f') {
                this.a.write("\\f");
            } else if (cCharAt == '\r') {
                this.a.write("\\r");
            } else if (cCharAt == '\"' || cCharAt == '\\') {
                this.a.write(92);
                this.a.write(cCharAt);
            } else if (cCharAt != 8232 && cCharAt != 8233) {
                switch (cCharAt) {
                    case '\b':
                        this.a.write("\\b");
                        break;
                    case '\t':
                        this.a.write("\\t");
                        break;
                    case '\n':
                        this.a.write("\\n");
                        break;
                    default:
                        StringWriter stringWriter = this.a;
                        if (cCharAt <= 31) {
                            stringWriter.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                        } else {
                            stringWriter.write(cCharAt);
                        }
                        break;
                }
            } else {
                this.a.write(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            }
        }
        this.a.write("\"");
    }
}
