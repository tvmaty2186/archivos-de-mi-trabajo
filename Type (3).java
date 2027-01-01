package com.explorestack.protobuf;

import defpackage.fh7;
import defpackage.hq5;
import defpackage.il7;
import defpackage.iq5;
import defpackage.k5c;
import defpackage.lq9;
import defpackage.ob8;
import defpackage.v64;
import defpackage.vla;
import defpackage.y02;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class Type extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private List<Field> fields_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private iq5 oneofs_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;
    private static final Type DEFAULT_INSTANCE = new Type();
    private static final il7 PARSER = new vla();

    private Type(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            this.name_ = jVar.E();
                        } else if (iF == 18) {
                            if ((i2 & 1) == 0) {
                                this.fields_ = new ArrayList();
                                i2 |= 1;
                            }
                            this.fields_.add((Field) jVar.v(Field.parser(), a2Var));
                        } else if (iF == 26) {
                            String strE = jVar.E();
                            if ((i2 & 2) == 0) {
                                this.oneofs_ = new hq5();
                                i2 |= 2;
                            }
                            this.oneofs_.add(strE);
                        } else if (iF == 34) {
                            if ((i2 & 4) == 0) {
                                this.options_ = new ArrayList();
                                i2 |= 4;
                            }
                            this.options_.add((Option) jVar.v(Option.parser(), a2Var));
                        } else if (iF == 42) {
                            SourceContext sourceContext = this.sourceContext_;
                            z4 builder = sourceContext != null ? sourceContext.toBuilder() : null;
                            SourceContext sourceContext2 = (SourceContext) jVar.v(SourceContext.parser(), a2Var);
                            this.sourceContext_ = sourceContext2;
                            if (builder != null) {
                                builder.d(sourceContext2);
                                this.sourceContext_ = builder.buildPartial();
                            }
                        } else if (iF == 48) {
                            this.syntax_ = jVar.o();
                        } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((i2 & 1) != 0) {
                    this.fields_ = Collections.unmodifiableList(this.fields_);
                }
                if ((i2 & 2) != 0) {
                    this.oneofs_ = this.oneofs_.getUnmodifiableView();
                }
                if ((i2 & 4) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i2 & 1) != 0) {
            this.fields_ = Collections.unmodifiableList(this.fields_);
        }
        if ((i2 & 2) != 0) {
            this.oneofs_ = this.oneofs_.getUnmodifiableView();
        }
        if ((i2 & 4) != 0) {
            this.options_ = Collections.unmodifiableList(this.options_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static Type getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return f5.a;
    }

    public static e5 newBuilder(Type type) {
        e5 builder = DEFAULT_INSTANCE.toBuilder();
        builder.h(type);
        return builder;
    }

    public static Type parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Type) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Type parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Type) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Type)) {
            return super.equals(obj);
        }
        Type type = (Type) obj;
        if (getName().equals(type.getName()) && getFieldsList().equals(type.getFieldsList()) && getOneofsList().equals(type.getOneofsList()) && getOptionsList().equals(type.getOptionsList()) && hasSourceContext() == type.hasSourceContext()) {
            return (!hasSourceContext() || getSourceContext().equals(type.getSourceContext())) && this.syntax_ == type.syntax_ && this.unknownFields.equals(type.unknownFields);
        }
        return false;
    }

    public Field getFields(int i2) {
        return this.fields_.get(i2);
    }

    public int getFieldsCount() {
        return this.fields_.size();
    }

    public List<Field> getFieldsList() {
        return this.fields_;
    }

    public i2 getFieldsOrBuilder(int i2) {
        return this.fields_.get(i2);
    }

    public List<? extends i2> getFieldsOrBuilderList() {
        return this.fields_;
    }

    public String getName() {
        Object obj = this.name_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.name_ = stringUtf8;
        return stringUtf8;
    }

    public ByteString getNameBytes() {
        Object obj = this.name_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.name_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    public String getOneofs(int i2) {
        return (String) this.oneofs_.get(i2);
    }

    public ByteString getOneofsBytes(int i2) {
        return this.oneofs_.getByteString(i2);
    }

    public int getOneofsCount() {
        return this.oneofs_.size();
    }

    public Option getOptions(int i2) {
        return this.options_.get(i2);
    }

    public int getOptionsCount() {
        return this.options_.size();
    }

    public List<Option> getOptionsList() {
        return this.options_;
    }

    public fh7 getOptionsOrBuilder(int i2) {
        return this.options_.get(i2);
    }

    public List<? extends fh7> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeStringSize = !getNameBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
        for (int i3 = 0; i3 < this.fields_.size(); i3++) {
            iComputeStringSize += n.o(2, this.fields_.get(i3));
        }
        int iE = 0;
        for (int i4 = 0; i4 < this.oneofs_.size(); i4++) {
            iE = y02.e(this.oneofs_, i4, iE);
        }
        int size = getOneofsList().size() + iComputeStringSize + iE;
        for (int i5 = 0; i5 < this.options_.size(); i5++) {
            size += n.o(4, this.options_.get(i5));
        }
        if (this.sourceContext_ != null) {
            size += n.o(5, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            size += n.g(6, this.syntax_);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public SourceContext getSourceContext() {
        SourceContext sourceContext = this.sourceContext_;
        return sourceContext == null ? SourceContext.getDefaultInstance() : sourceContext;
    }

    public lq9 getSourceContextOrBuilder() {
        return getSourceContext();
    }

    public Syntax getSyntax() {
        Syntax syntaxValueOf = Syntax.valueOf(this.syntax_);
        return syntaxValueOf == null ? Syntax.UNRECOGNIZED : syntaxValueOf;
    }

    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasSourceContext() {
        return this.sourceContext_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getName().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (getFieldsCount() > 0) {
            iHashCode = getFieldsList().hashCode() + k5c.b(iHashCode, 37, 2, 53);
        }
        if (getOneofsCount() > 0) {
            iHashCode = getOneofsList().hashCode() + k5c.b(iHashCode, 37, 3, 53);
        }
        if (getOptionsCount() > 0) {
            iHashCode = getOptionsList().hashCode() + k5c.b(iHashCode, 37, 4, 53);
        }
        if (hasSourceContext()) {
            iHashCode = getSourceContext().hashCode() + k5c.b(iHashCode, 37, 5, 53);
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + ((k5c.b(iHashCode, 37, 6, 53) + this.syntax_) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = f5.b;
        t3Var.c(Type.class, e5.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public e5 newBuilderForType(e3 e3Var) {
        e5 e5Var = new e5(e3Var);
        e5Var.b = "";
        List list = Collections.EMPTY_LIST;
        e5Var.c = list;
        e5Var.e = hq5.c;
        e5Var.f = list;
        e5Var.f842i = 0;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            e5Var.f();
            e5Var.g();
        }
        return e5Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new Type();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public e5 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new e5();
        }
        e5 e5Var = new e5();
        e5Var.h(this);
        return e5Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        for (int i2 = 0; i2 < this.fields_.size(); i2++) {
            nVar.N(2, this.fields_.get(i2));
        }
        int iF = 0;
        while (iF < this.oneofs_.size()) {
            iF = y02.f(this.oneofs_, iF, nVar, 3, iF, 1);
        }
        for (int i3 = 0; i3 < this.options_.size(); i3++) {
            nVar.N(4, this.options_.get(i3));
        }
        if (this.sourceContext_ != null) {
            nVar.N(5, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            nVar.L(6, this.syntax_);
        }
        this.unknownFields.writeTo(nVar);
    }

    public ob8 getOneofsList() {
        return this.oneofs_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Type mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static Type parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Type) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Type parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Type) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static e5 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Type parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Type) PARSER.parseFrom(byteString);
    }

    public static Type parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Type) PARSER.parseFrom(byteString, a2Var);
    }

    public static Type parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Type) PARSER.parseFrom(bArr);
    }

    public static Type parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Type) PARSER.parseFrom(bArr, a2Var);
    }

    public static Type parseFrom(InputStream inputStream) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Type parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Type parseFrom(j jVar) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Type parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Type) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public e5 newBuilderForType() {
        return newBuilder();
    }

    public /* synthetic */ Type(d3 d3Var, vla vlaVar) {
        this(d3Var);
    }

    private Type(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Type() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        List list = Collections.EMPTY_LIST;
        this.fields_ = list;
        this.oneofs_ = hq5.c;
        this.options_ = list;
        this.syntax_ = 0;
    }

    public /* synthetic */ Type(j jVar, a2 a2Var, vla vlaVar) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}
