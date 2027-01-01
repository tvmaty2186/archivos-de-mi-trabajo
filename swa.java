package defpackage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class swa implements iy9 {
    public final em4 a;
    public long b;
    public final AbstractMap c;

    public swa(AbstractMap abstractMap) {
        String str = twa.a;
        em4 em4Var = str == null ? null : new em4(str);
        this.b = -1L;
        this.a = em4Var;
        this.c = abstractMap;
    }

    public static boolean a(boolean z, BufferedWriter bufferedWriter, String str, Object obj) throws IOException {
        if (obj != null && !m02.c(obj)) {
            if (z) {
                z = false;
            } else {
                bufferedWriter.write("&");
            }
            bufferedWriter.write(str);
            String strA = f51.a.a(obj instanceof Enum ? yk3.b((Enum) obj).d : obj.toString());
            if (strA.length() != 0) {
                bufferedWriter.write("=");
                bufferedWriter.write(strA);
            }
        }
        return z;
    }

    @Override // defpackage.iy9
    public final void writeTo(OutputStream outputStream) throws IOException {
        em4 em4Var = this.a;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, (em4Var == null || em4Var.b() == null) ? StandardCharsets.ISO_8859_1 : em4Var.b()));
        boolean zA = true;
        for (Map.Entry entry : m02.e(this.c).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String strA = f51.a.a((String) entry.getKey());
                Class<?> cls = value.getClass();
                if ((value instanceof Iterable) || cls.isArray()) {
                    Iterator it = tv.K(value).iterator();
                    while (it.hasNext()) {
                        zA = a(zA, bufferedWriter, strA, it.next());
                    }
                } else {
                    zA = a(zA, bufferedWriter, strA, value);
                }
            }
        }
        bufferedWriter.flush();
    }
}
