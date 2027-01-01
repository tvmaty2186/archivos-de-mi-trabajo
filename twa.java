package defpackage;

import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class twa implements ub7 {
    public static final String a;

    static {
        em4 em4Var = new em4("application/x-www-form-urlencoded");
        Charset charset = StandardCharsets.UTF_8;
        em4Var.c("charset", charset == null ? null : charset.name());
        a = em4Var.a();
    }

    public static void a(StringReader stringReader, k74 k74Var, boolean z) {
        Class<?> cls = k74Var.getClass();
        a81 a81VarB = a81.b(cls, false);
        List listAsList = Arrays.asList(cls);
        c74 c74Var = c74.class.isAssignableFrom(cls) ? k74Var : null;
        Map map = Map.class.isAssignableFrom(cls) ? k74Var : null;
        mna mnaVar = new mna(k74Var);
        StringWriter stringWriter = new StringWriter();
        StringWriter stringWriter2 = new StringWriter();
        boolean z2 = true;
        while (true) {
            int i2 = stringReader.read();
            if (i2 == -1 || i2 == 38) {
                String strA = z ? f51.a(stringWriter.toString()) : stringWriter.toString();
                if (strA.length() != 0) {
                    String strA2 = z ? f51.a(stringWriter2.toString()) : stringWriter2.toString();
                    yk3 yk3VarA = a81VarB.a(strA);
                    if (yk3VarA != null) {
                        Field field = yk3VarA.b;
                        Type typeJ = m02.j(listAsList, field.getGenericType());
                        if (tv.G(typeJ)) {
                            Class clsB = tv.B(listAsList, tv.s(typeJ));
                            mnaVar.F(field, clsB, m02.i(m02.j(listAsList, clsB), strA2));
                        } else if (tv.H(tv.B(listAsList, typeJ), Iterable.class)) {
                            Collection collectionF = (Collection) yk3.a(field, k74Var);
                            if (collectionF == null) {
                                collectionF = m02.f(typeJ);
                                yk3VarA.e(k74Var, collectionF);
                            }
                            collectionF.add(m02.i(m02.j(listAsList, typeJ == Object.class ? null : tv.r(typeJ, Iterable.class, 0)), strA2));
                        } else {
                            yk3VarA.e(k74Var, m02.i(m02.j(listAsList, typeJ), strA2));
                        }
                    } else if (map != null) {
                        ArrayList arrayList = (ArrayList) map.get(strA);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            if (c74Var != null) {
                                c74Var.set(strA, arrayList);
                            } else {
                                map.put(strA, arrayList);
                            }
                        }
                        arrayList.add(strA2);
                    }
                }
                StringWriter stringWriter3 = new StringWriter();
                StringWriter stringWriter4 = new StringWriter();
                if (i2 == -1) {
                    mnaVar.O();
                    return;
                } else {
                    stringWriter2 = stringWriter4;
                    z2 = true;
                    stringWriter = stringWriter3;
                }
            } else if (i2 != 61) {
                if (z2) {
                    stringWriter.write(i2);
                } else {
                    stringWriter2.write(i2);
                }
            } else if (z2) {
                z2 = false;
            } else {
                stringWriter2.write(i2);
            }
        }
    }
}
