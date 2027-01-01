package com.explorestack.protobuf;

import defpackage.eh3;
import defpackage.gx8;
import defpackage.il7;
import defpackage.kd4;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class GeneratedMessage extends AbstractMessage implements Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected k5 unknownFields;

    public GeneratedMessage() {
        this.unknownFields = k5.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends ExtendableMessage<MessageType>, T> w1 checkNotLite(eh3 eh3Var) {
        eh3Var.getClass();
        return (w1) eh3Var;
    }

    public static int computeStringSize(int i2, Object obj) {
        return obj instanceof String ? n.r(i2, (String) obj) : n.d(i2, (ByteString) obj);
    }

    public static int computeStringSizeNoTag(Object obj) {
        return obj instanceof String ? n.s((String) obj) : n.e((ByteString) obj);
    }

    public static void enableAlwaysUseFieldBuildersForTesting() {
        alwaysUseFieldBuilders = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<Descriptors.FieldDescriptor, Object> getAllFieldsMutable(boolean z) {
        new TreeMap();
        internalGetFieldAccessorTable();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            gx8.j("Generated message class \"", cls.getName(), "\" missing method \"", str, "\".", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object invokeOrDie(java.lang.reflect.Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            x7c.o("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            x7c.o("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static <ContainingType extends Message, Type> a3 newFileScopedGeneratedExtension(Class cls, Message message, String str, String str2) {
        r2 r2Var = new r2(str, str2, cls);
        Extension$ExtensionType extension$ExtensionType = Extension$ExtensionType.IMMUTABLE;
        return new a3(r2Var, cls, message);
    }

    public static <ContainingType extends Message, Type> a3 newMessageScopedGeneratedExtension(Message message, int i2, Class cls, Message message2) {
        p2 p2Var = new p2(message, i2);
        Extension$ExtensionType extension$ExtensionType = Extension$ExtensionType.IMMUTABLE;
        return new a3(p2Var, cls, message2);
    }

    public static <M extends Message> M parseDelimitedWithIOException(il7 il7Var, InputStream inputStream) throws IOException {
        try {
            return (M) il7Var.parseDelimitedFrom(inputStream);
        } catch (InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    public static <M extends Message> M parseWithIOException(il7 il7Var, InputStream inputStream) throws IOException {
        try {
            return (M) il7Var.parseFrom(inputStream);
        } catch (InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    public static void writeString(n nVar, int i2, Object obj) throws IOException {
        if (obj instanceof String) {
            nVar.R(i2, (String) obj);
        } else {
            nVar.D(i2, (ByteString) obj);
        }
    }

    public static void writeStringNoTag(n nVar, Object obj) throws IOException {
        if (obj instanceof String) {
            nVar.S((String) obj);
        } else {
            nVar.E((ByteString) obj);
        }
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        return Collections.unmodifiableMap(getAllFieldsMutable(false));
    }

    public Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
        return Collections.unmodifiableMap(getAllFieldsMutable(true));
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public abstract /* synthetic */ MessageLite mo387getDefaultInstanceForType();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.Descriptor getDescriptorForType() {
        internalGetFieldAccessorTable();
        throw null;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        throw null;
    }

    public Object getFieldRaw(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        throw null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        internalGetFieldAccessorTable();
        throw null;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        internalGetFieldAccessorTable();
        throw null;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        throw null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iC = i4.c(this, getAllFieldsRaw());
        this.memoizedSize = iC;
        return iC;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public k5 getUnknownFields() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        internalGetFieldAccessorTable();
        throw null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        internalGetFieldAccessorTable();
        throw null;
    }

    public abstract z2 internalGetFieldAccessorTable();

    public d4 internalGetMapField(int i2) {
        throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public boolean isInitialized() {
        for (Descriptors.FieldDescriptor fieldDescriptor : getDescriptorForType().getFields()) {
            if (fieldDescriptor.isRequired() && !hasField(fieldDescriptor)) {
                return false;
            }
            if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (fieldDescriptor.isRepeated()) {
                    Iterator it = ((List) getField(fieldDescriptor)).iterator();
                    while (it.hasNext()) {
                        if (!((Message) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(fieldDescriptor) && !((Message) getField(fieldDescriptor)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage
    public Message.Builder newBuilderForType(AbstractMessage.BuilderParent builderParent) {
        return newBuilderForType((u2) new o2(builderParent));
    }

    public abstract Message.Builder newBuilderForType(u2 u2Var);

    public boolean parseUnknownField(j jVar, i5 i5Var, a2 a2Var, int i2) throws IOException {
        return i5Var.e(i2, jVar);
    }

    public Object writeReplace() throws ObjectStreamException {
        return new GeneratedMessageLite$SerializedForm(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        i4.f(this, getAllFieldsRaw(), nVar);
    }

    public GeneratedMessage(t2 t2Var) {
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage> extends GeneratedMessage implements MessageOrBuilder {
        private static final long serialVersionUID = 1;
        private final l2 extensions;

        public ExtendableMessage() {
            this.extensions = new l2();
        }

        private void verifyContainingType(Descriptors.FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.getContainingType() == getDescriptorForType()) {
                return;
            }
            zg0.p("FieldDescriptor does not match message type.");
        }

        private void verifyExtensionContainingType(w1 w1Var) {
            if (w1Var.b().getContainingType() == getDescriptorForType()) {
                return;
            }
            kd4.i("Extension is for type \"", w1Var.b().getContainingType().getFullName(), "\" which does not match message type \"", getDescriptorForType().getFullName(), "\".");
        }

        public boolean extensionsAreInitialized() {
            return this.extensions.r();
        }

        public int extensionsSerializedSize() {
            return this.extensions.p();
        }

        public int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.l();
        }

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.MessageOrBuilder
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.explorestack.protobuf.GeneratedMessage
        public Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public abstract /* synthetic */ Message mo387getDefaultInstanceForType();

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public abstract /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        public final <Type> Type getExtension(eh3 eh3Var) {
            w1 w1VarCheckNotLite = GeneratedMessage.checkNotLite(eh3Var);
            verifyExtensionContainingType(w1VarCheckNotLite);
            Descriptors.FieldDescriptor fieldDescriptorB = w1VarCheckNotLite.b();
            Object objK = this.extensions.k(fieldDescriptorB);
            if (objK != null) {
                return (Type) w1VarCheckNotLite.a(objK);
            }
            if (fieldDescriptorB.isRepeated()) {
                return (Type) Collections.EMPTY_LIST;
            }
            return fieldDescriptorB.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? (Type) ((a3) w1VarCheckNotLite).c : (Type) w1VarCheckNotLite.a(fieldDescriptorB.getDefaultValue());
        }

        public final <Type> int getExtensionCount(eh3 eh3Var) {
            w1 w1VarCheckNotLite = GeneratedMessage.checkNotLite(eh3Var);
            verifyExtensionContainingType(w1VarCheckNotLite);
            return this.extensions.o(w1VarCheckNotLite.b());
        }

        public Map<Descriptors.FieldDescriptor, Object> getExtensionFields() {
            return this.extensions.j();
        }

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.MessageOrBuilder
        public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getField(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            Object objK = this.extensions.k(fieldDescriptor);
            if (objK != null) {
                return objK;
            }
            if (fieldDescriptor.isRepeated()) {
                return Collections.EMPTY_LIST;
            }
            return fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? r1.b(fieldDescriptor.getMessageType()) : fieldDescriptor.getDefaultValue();
        }

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.MessageOrBuilder
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedField(fieldDescriptor, i2);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.n(fieldDescriptor, i2);
        }

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedFieldCount(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.o(fieldDescriptor);
        }

        public final <Type> boolean hasExtension(eh3 eh3Var) {
            w1 w1VarCheckNotLite = GeneratedMessage.checkNotLite(eh3Var);
            verifyExtensionContainingType(w1VarCheckNotLite);
            return this.extensions.q(w1VarCheckNotLite.b());
        }

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.MessageOrBuilder
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.hasField(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.q(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessage, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.explorestack.protobuf.GeneratedMessage
        public void makeExtensionsImmutable() {
            this.extensions.v();
        }

        public x2 newExtensionWriter() {
            return new x2(this);
        }

        public x2 newMessageSetExtensionWriter() {
            return new x2(this);
        }

        @Override // com.explorestack.protobuf.GeneratedMessage
        public boolean parseUnknownField(j jVar, i5 i5Var, a2 a2Var, int i2) throws IOException {
            return i4.d(jVar, i5Var, a2Var, getDescriptorForType(), new g4(this.extensions), i2);
        }

        public ExtendableMessage(w2 w2Var) {
            super(w2Var);
            throw null;
        }

        public final <Type> int getExtensionCount(w1 w1Var) {
            return getExtensionCount((eh3) w1Var);
        }

        public final <Type> boolean hasExtension(w1 w1Var) {
            return hasExtension((eh3) w1Var);
        }

        public final <Type> int getExtensionCount(a3 a3Var) {
            return getExtensionCount((eh3) a3Var);
        }

        public final <Type> boolean hasExtension(a3 a3Var) {
            return hasExtension((eh3) a3Var);
        }

        public final <Type> Type getExtension(eh3 eh3Var, int i2) {
            w1 w1VarCheckNotLite = GeneratedMessage.checkNotLite(eh3Var);
            verifyExtensionContainingType(w1VarCheckNotLite);
            return (Type) w1VarCheckNotLite.c(this.extensions.n(w1VarCheckNotLite.b(), i2));
        }

        public final <Type> Type getExtension(w1 w1Var) {
            return (Type) getExtension((eh3) w1Var);
        }

        public final <Type> Type getExtension(a3 a3Var) {
            return (Type) getExtension((eh3) a3Var);
        }

        public final <Type> Type getExtension(w1 w1Var, int i2) {
            return (Type) getExtension((eh3) w1Var, i2);
        }

        public final <Type> Type getExtension(a3 a3Var, int i2) {
            return (Type) getExtension((eh3) a3Var, i2);
        }
    }

    public static <ContainingType extends Message, Type> a3 newFileScopedGeneratedExtension(Class cls, Message message) {
        Extension$ExtensionType extension$ExtensionType = Extension$ExtensionType.IMMUTABLE;
        return new a3(null, cls, message);
    }

    public static <ContainingType extends Message, Type> a3 newMessageScopedGeneratedExtension(Message message, String str, Class cls, Message message2) {
        q2 q2Var = new q2(message, str);
        Extension$ExtensionType extension$ExtensionType = Extension$ExtensionType.IMMUTABLE;
        return new a3(q2Var, cls, message2);
    }

    public static <M extends Message> M parseDelimitedWithIOException(il7 il7Var, InputStream inputStream, a2 a2Var) throws IOException {
        try {
            return (M) il7Var.parseDelimitedFrom(inputStream, a2Var);
        } catch (InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    public static <M extends Message> M parseWithIOException(il7 il7Var, InputStream inputStream, a2 a2Var) throws IOException {
        try {
            return (M) il7Var.parseFrom(inputStream, a2Var);
        } catch (InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    public static <M extends Message> M parseWithIOException(il7 il7Var, j jVar) throws IOException {
        try {
            return (M) il7Var.parseFrom(jVar);
        } catch (InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    public static <M extends Message> M parseWithIOException(il7 il7Var, j jVar, a2 a2Var) throws IOException {
        try {
            return (M) il7Var.parseFrom(jVar, a2Var);
        } catch (InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    public void makeExtensionsImmutable() {
    }
}
