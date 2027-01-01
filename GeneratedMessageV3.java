package com.explorestack.protobuf;

import defpackage.a45;
import defpackage.b45;
import defpackage.dq0;
import defpackage.e45;
import defpackage.eh3;
import defpackage.fb8;
import defpackage.gx8;
import defpackage.i06;
import defpackage.il7;
import defpackage.kd4;
import defpackage.lq3;
import defpackage.n69;
import defpackage.s35;
import defpackage.sn9;
import defpackage.t35;
import defpackage.u35;
import defpackage.v64;
import defpackage.vz4;
import defpackage.wx2;
import defpackage.x7c;
import defpackage.zg0;
import defpackage.zva;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class GeneratedMessageV3 extends AbstractMessage implements Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected k5 unknownFields;

    public GeneratedMessageV3(d3 d3Var) {
        this.unknownFields = d3Var.getUnknownFields();
    }

    public static boolean canUseUnsafe() {
        return zva.e && zva.d;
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

    public static s35 emptyBooleanList() {
        return dq0.d;
    }

    public static t35 emptyDoubleList() {
        return wx2.d;
    }

    public static a45 emptyFloatList() {
        return lq3.d;
    }

    public static b45 emptyIntList() {
        return vz4.d;
    }

    public static e45 emptyLongList() {
        return i06.d;
    }

    public static void enableAlwaysUseFieldBuildersForTesting() {
        setAlwaysUseFieldBuildersForTesting(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    public Map<Descriptors.FieldDescriptor, Object> getAllFieldsMutable(boolean z) {
        TreeMap treeMap = new TreeMap();
        List<Descriptors.FieldDescriptor> fields = internalGetFieldAccessorTable().a.getFields();
        int fieldCount = 0;
        while (fieldCount < fields.size()) {
            Descriptors.FieldDescriptor oneofFieldDescriptor = fields.get(fieldCount);
            Descriptors.OneofDescriptor containingOneof = oneofFieldDescriptor.getContainingOneof();
            if (containingOneof != null) {
                fieldCount += containingOneof.getFieldCount() - 1;
                if (hasOneof(containingOneof)) {
                    oneofFieldDescriptor = getOneofFieldDescriptor(containingOneof);
                    if (z || oneofFieldDescriptor.getJavaType() != Descriptors.FieldDescriptor.JavaType.STRING) {
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    } else {
                        treeMap.put(oneofFieldDescriptor, getFieldRaw(oneofFieldDescriptor));
                    }
                }
            } else if (oneofFieldDescriptor.isRepeated()) {
                List list = (List) getField(oneofFieldDescriptor);
                if (!list.isEmpty()) {
                    treeMap.put(oneofFieldDescriptor, list);
                }
            } else if (hasField(oneofFieldDescriptor)) {
                if (z) {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                } else {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
            }
            fieldCount++;
        }
        return treeMap;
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

    private static <V> void maybeSerializeBooleanEntryTo(n nVar, Map<Boolean, V> map, b4 b4Var, int i2, boolean z) throws IOException {
        if (map.containsKey(Boolean.valueOf(z))) {
            y3 y3VarD = b4Var.newBuilderForType();
            y3VarD.b = Boolean.valueOf(z);
            y3VarD.d = true;
            y3VarD.c = map.get(Boolean.valueOf(z));
            y3VarD.e = true;
            nVar.N(i2, y3VarD.build());
        }
    }

    public static b45 mutableCopy(b45 b45Var) {
        int size = b45Var.size();
        int i2 = size == 0 ? 10 : size * 2;
        vz4 vz4Var = (vz4) b45Var;
        if (i2 >= vz4Var.c) {
            return new vz4(Arrays.copyOf(vz4Var.b, i2), vz4Var.c);
        }
        gx8.c();
        return null;
    }

    public static s35 newBooleanList() {
        return new dq0(new boolean[10], 0);
    }

    public static t35 newDoubleList() {
        return new wx2(new double[10], 0);
    }

    public static a45 newFloatList() {
        return new lq3(new float[10], 0);
    }

    public static b45 newIntList() {
        return new vz4(new int[10], 0);
    }

    public static e45 newLongList() {
        return new i06(new long[10], 0);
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

    public static <V> void serializeBooleanMapTo(n nVar, d4 d4Var, b4 b4Var, int i2) throws IOException {
        Map mapH = d4Var.h();
        nVar.getClass();
        serializeMapTo(nVar, mapH, b4Var, i2);
    }

    public static <V> void serializeIntegerMapTo(n nVar, d4 d4Var, b4 b4Var, int i2) throws IOException {
        Map mapH = d4Var.h();
        nVar.getClass();
        serializeMapTo(nVar, mapH, b4Var, i2);
    }

    public static <V> void serializeLongMapTo(n nVar, d4 d4Var, b4 b4Var, int i2) throws IOException {
        Map mapH = d4Var.h();
        nVar.getClass();
        serializeMapTo(nVar, mapH, b4Var, i2);
    }

    private static <K, V> void serializeMapTo(n nVar, Map<K, V> map, b4 b4Var, int i2) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            y3 y3VarD = b4Var.newBuilderForType();
            y3VarD.b = entry.getKey();
            y3VarD.d = true;
            y3VarD.c = entry.getValue();
            y3VarD.e = true;
            nVar.N(i2, y3VarD.build());
        }
    }

    public static <V> void serializeStringMapTo(n nVar, d4 d4Var, b4 b4Var, int i2) throws IOException {
        Map mapH = d4Var.h();
        nVar.getClass();
        serializeMapTo(nVar, mapH, b4Var, i2);
    }

    public static void setAlwaysUseFieldBuildersForTesting(boolean z) {
        alwaysUseFieldBuilders = z;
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
        return internalGetFieldAccessorTable().a;
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).k(this);
    }

    public Object getFieldRaw(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).l(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor) {
        j3 j3VarA = t3.a(internalGetFieldAccessorTable(), oneofDescriptor);
        Descriptors.FieldDescriptor fieldDescriptor = j3VarA.e;
        if (fieldDescriptor != null) {
            if (hasField(fieldDescriptor)) {
                return fieldDescriptor;
            }
            return null;
        }
        int number = ((u35) invokeOrDie(j3VarA.b, this, new Object[0])).getNumber();
        if (number > 0) {
            return j3VarA.a.findFieldByNumber(number);
        }
        return null;
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).d(i2, this);
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).g(this);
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

    public k5 getUnknownFields() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    @Override // com.explorestack.protobuf.MessageOrBuilder
    public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        return t3.b(internalGetFieldAccessorTable(), fieldDescriptor).e(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageOrBuilder
    public boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        j3 j3VarA = t3.a(internalGetFieldAccessorTable(), oneofDescriptor);
        Descriptors.FieldDescriptor fieldDescriptor = j3VarA.e;
        if (fieldDescriptor != null) {
            return hasField(fieldDescriptor);
        }
        return ((u35) invokeOrDie(j3VarA.b, this, new Object[0])).getNumber() != 0;
    }

    public abstract t3 internalGetFieldAccessorTable();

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

    public void mergeFromAndMakeImmutableInternal(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        fb8 fb8Var = fb8.c;
        fb8Var.getClass();
        n69 n69VarA = fb8Var.a(getClass());
        try {
            k kVar = jVar.b;
            if (kVar == null) {
                kVar = new k(jVar);
            }
            n69VarA.d(this, kVar, a2Var);
            n69VarA.b(this);
            throw null;
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(this);
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage
    public Message.Builder newBuilderForType(AbstractMessage.BuilderParent builderParent) {
        return newBuilderForType((e3) new c3(builderParent));
    }

    public abstract Message.Builder newBuilderForType(e3 e3Var);

    public Object newInstance(v64 v64Var) {
        throw new UnsupportedOperationException("This method must be overridden by the subclass.");
    }

    public boolean parseUnknownField(j jVar, i5 i5Var, a2 a2Var, int i2) throws IOException {
        jVar.getClass();
        return i5Var.e(i2, jVar);
    }

    public boolean parseUnknownFieldProto3(j jVar, i5 i5Var, a2 a2Var, int i2) throws IOException {
        return parseUnknownField(jVar, i5Var, a2Var, i2);
    }

    public Object writeReplace() throws ObjectStreamException {
        return new GeneratedMessageLite$SerializedForm(this);
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        i4.f(this, getAllFieldsRaw(), nVar);
    }

    public GeneratedMessageV3() {
        this.unknownFields = k5.c;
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

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage> extends GeneratedMessageV3 implements MessageOrBuilder {
        private static final long serialVersionUID = 1;
        private final l2 extensions;

        public ExtendableMessage(f3 f3Var) {
            l2 l2Var;
            super(f3Var);
            j2 j2Var = f3Var.a;
            if (j2Var == null || j2Var.a.isEmpty()) {
                l2Var = l2.d;
            } else {
                j2Var.c = false;
                sn9 sn9VarD = j2Var.a;
                if (j2Var.d) {
                    sn9VarD = l2.d(sn9VarD, false);
                    j2.f(sn9VarD);
                }
                l2 l2Var2 = new l2(sn9VarD);
                l2Var2.c = j2Var.b;
                l2Var = l2Var2;
            }
            this.extensions = l2Var;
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

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(getExtensionFields());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public abstract /* synthetic */ Message mo387getDefaultInstanceForType();

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public abstract /* synthetic */ MessageLite mo387getDefaultInstanceForType();

        public final <Type> Type getExtension(eh3 eh3Var) {
            w1 w1VarCheckNotLite = GeneratedMessageV3.checkNotLite(eh3Var);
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
            w1 w1VarCheckNotLite = GeneratedMessageV3.checkNotLite(eh3Var);
            verifyExtensionContainingType(w1VarCheckNotLite);
            return this.extensions.o(w1VarCheckNotLite.b());
        }

        public Map<Descriptors.FieldDescriptor, Object> getExtensionFields() {
            return this.extensions.j();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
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

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedField(fieldDescriptor, i2);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.n(fieldDescriptor, i2);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.getRepeatedFieldCount(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.o(fieldDescriptor);
        }

        public final <Type> boolean hasExtension(eh3 eh3Var) {
            w1 w1VarCheckNotLite = GeneratedMessageV3.checkNotLite(eh3Var);
            verifyExtensionContainingType(w1VarCheckNotLite);
            return this.extensions.q(w1VarCheckNotLite.b());
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
        public boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            if (!fieldDescriptor.isExtension()) {
                return super.hasField(fieldDescriptor);
            }
            verifyContainingType(fieldDescriptor);
            return this.extensions.q(fieldDescriptor);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public void makeExtensionsImmutable() {
            this.extensions.v();
        }

        public g3 newExtensionWriter() {
            return new g3(this, false);
        }

        public g3 newMessageSetExtensionWriter() {
            return new g3(this, true);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public boolean parseUnknownField(j jVar, i5 i5Var, a2 a2Var, int i2) throws IOException {
            jVar.getClass();
            return i4.d(jVar, i5Var, a2Var, getDescriptorForType(), new g4(this.extensions), i2);
        }

        @Override // com.explorestack.protobuf.GeneratedMessageV3
        public boolean parseUnknownFieldProto3(j jVar, i5 i5Var, a2 a2Var, int i2) throws IOException {
            return parseUnknownField(jVar, i5Var, a2Var, i2);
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

        public ExtendableMessage() {
            this.extensions = new l2();
        }

        public final <Type> Type getExtension(eh3 eh3Var, int i2) {
            w1 w1VarCheckNotLite = GeneratedMessageV3.checkNotLite(eh3Var);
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

    public static <M extends Message> M parseWithIOException(il7 il7Var, j jVar, a2 a2Var) throws IOException {
        try {
            return (M) il7Var.parseFrom(jVar, a2Var);
        } catch (InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    public void makeExtensionsImmutable() {
    }

    public static e45 mutableCopy(e45 e45Var) {
        int size = e45Var.size();
        int i2 = size == 0 ? 10 : size * 2;
        i06 i06Var = (i06) e45Var;
        if (i2 >= i06Var.c) {
            return new i06(Arrays.copyOf(i06Var.b, i2), i06Var.c);
        }
        gx8.c();
        return null;
    }

    public static a45 mutableCopy(a45 a45Var) {
        int size = a45Var.size();
        int i2 = size == 0 ? 10 : size * 2;
        lq3 lq3Var = (lq3) a45Var;
        if (i2 >= lq3Var.c) {
            return new lq3(Arrays.copyOf(lq3Var.b, i2), lq3Var.c);
        }
        gx8.c();
        return null;
    }

    public static t35 mutableCopy(t35 t35Var) {
        int size = t35Var.size();
        int i2 = size == 0 ? 10 : size * 2;
        wx2 wx2Var = (wx2) t35Var;
        if (i2 >= wx2Var.c) {
            return new wx2(Arrays.copyOf(wx2Var.b, i2), wx2Var.c);
        }
        gx8.c();
        return null;
    }

    public static s35 mutableCopy(s35 s35Var) {
        int size = s35Var.size();
        int i2 = size == 0 ? 10 : size * 2;
        dq0 dq0Var = (dq0) s35Var;
        if (i2 >= dq0Var.c) {
            return new dq0(Arrays.copyOf(dq0Var.b, i2), dq0Var.c);
        }
        gx8.c();
        return null;
    }
}
