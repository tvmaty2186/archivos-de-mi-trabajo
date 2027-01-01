package androidx.datastore.preferences.protobuf;

import defpackage.gj6;
import defpackage.gx8;
import defpackage.s64;
import defpackage.x7c;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class GeneratedMessageLite$SerializedForm implements Serializable {
    private static final long serialVersionUID = 0;
    private final byte[] asBytes;
    private final Class<?> messageClass;
    private final String messageClassName;

    public GeneratedMessageLite$SerializedForm(gj6 gj6Var) {
        this.messageClass = gj6Var.getClass();
        this.messageClassName = gj6Var.getClass().getName();
        a aVar = (a) gj6Var;
        try {
            int iA = ((n) aVar).a(null);
            byte[] bArr = new byte[iA];
            Logger logger = l.b;
            j jVar = new j(bArr, iA);
            ((n) aVar).k(jVar);
            if (jVar.E() != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            this.asBytes = bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + aVar.getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public static GeneratedMessageLite$SerializedForm of(gj6 gj6Var) {
        return new GeneratedMessageLite$SerializedForm(gj6Var);
    }

    private Class<?> resolveMessageClass() throws ClassNotFoundException {
        Class<?> cls = this.messageClass;
        return cls != null ? cls : Class.forName(this.messageClassName);
    }

    public Object readResolve() throws ObjectStreamException {
        try {
            Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
            declaredField.setAccessible(true);
            n nVar = (n) ((gj6) declaredField.get(null));
            nVar.getClass();
            s64 s64Var = (s64) nVar.b(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER);
            s64Var.d(this.asBytes);
            return s64Var.b();
        } catch (InvalidProtocolBufferException e) {
            x7c.o("Unable to understand proto buffer", e);
            return null;
        } catch (ClassNotFoundException e2) {
            gx8.h(this.messageClassName, e2, "Unable to find proto buffer class: ");
            return null;
        } catch (IllegalAccessException e3) {
            x7c.o("Unable to call parsePartialFrom", e3);
            return null;
        } catch (NoSuchFieldException e4) {
            gx8.h(this.messageClassName, e4, "Unable to find DEFAULT_INSTANCE in ");
            return null;
        } catch (SecurityException e5) {
            gx8.h(this.messageClassName, e5, "Unable to call DEFAULT_INSTANCE in ");
            return null;
        }
    }
}
