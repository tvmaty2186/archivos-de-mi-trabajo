package com.explorestack.protobuf;

import defpackage.gx8;
import defpackage.x7c;
import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class GeneratedMessageLite$SerializedForm implements Serializable {
    private static final long serialVersionUID = 0;
    private final byte[] asBytes;
    private final Class<?> messageClass;
    private final String messageClassName;

    public GeneratedMessageLite$SerializedForm(MessageLite messageLite) {
        Class<?> cls = messageLite.getClass();
        this.messageClass = cls;
        this.messageClassName = cls.getName();
        this.asBytes = messageLite.toByteArray();
    }

    public static GeneratedMessageLite$SerializedForm of(MessageLite messageLite) {
        return new GeneratedMessageLite$SerializedForm(messageLite);
    }

    @Deprecated
    private Object readResolveFallback() throws ObjectStreamException {
        try {
            java.lang.reflect.Field declaredField = resolveMessageClass().getDeclaredField("defaultInstance");
            declaredField.setAccessible(true);
            return ((MessageLite) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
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
            gx8.h(this.messageClassName, e4, "Unable to find defaultInstance in ");
            return null;
        } catch (SecurityException e5) {
            gx8.h(this.messageClassName, e5, "Unable to call defaultInstance in ");
            return null;
        }
    }

    private Class<?> resolveMessageClass() throws ClassNotFoundException {
        Class<?> cls = this.messageClass;
        return cls != null ? cls : Class.forName(this.messageClassName);
    }

    public Object readResolve() throws ObjectStreamException {
        try {
            java.lang.reflect.Field declaredField = resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
            declaredField.setAccessible(true);
            return ((MessageLite) declaredField.get(null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
        } catch (InvalidProtocolBufferException e) {
            x7c.o("Unable to understand proto buffer", e);
            return null;
        } catch (ClassNotFoundException e2) {
            gx8.h(this.messageClassName, e2, "Unable to find proto buffer class: ");
            return null;
        } catch (IllegalAccessException e3) {
            x7c.o("Unable to call parsePartialFrom", e3);
            return null;
        } catch (NoSuchFieldException unused) {
            return readResolveFallback();
        } catch (SecurityException e4) {
            gx8.h(this.messageClassName, e4, "Unable to call DEFAULT_INSTANCE in ");
            return null;
        }
    }
}
