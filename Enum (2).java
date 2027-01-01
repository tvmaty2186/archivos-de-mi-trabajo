package com.explorestack.protobuf;

import defpackage.ba3;
import defpackage.fh7;
import defpackage.ha3;
import defpackage.il7;
import defpackage.k5c;
import defpackage.lq9;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class Enum extends GeneratedMessageV3 implements MessageOrBuilder {
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private List<EnumValue> enumvalue_;
    private byte memoizedIsInitialized;
    private volatile Object name_;
    private List<Option> options_;
    private SourceContext sourceContext_;
    private int syntax_;
    private static final Enum DEFAULT_INSTANCE = new Enum();
    private static final il7 PARSER = new ba3();

    private Enum(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        int i2 = 0;
        while (!z) {
            try {
                try {
                    try {
                        int iF = jVar.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                this.name_ = jVar.E();
                            } else if (iF == 18) {
                                if ((i2 & 1) == 0) {
                                    this.enumvalue_ = new ArrayList();
                                    i2 |= 1;
                                }
                                this.enumvalue_.add((EnumValue) jVar.v(EnumValue.parser(), a2Var));
                            } else if (iF == 26) {
                                if ((i2 & 2) == 0) {
                                    this.options_ = new ArrayList();
                                    i2 |= 2;
                                }
                                this.options_.add((Option) jVar.v(Option.parser(), a2Var));
                            } else if (iF == 34) {
                                SourceContext sourceContext = this.sourceContext_;
                                z4 builder = sourceContext != null ? sourceContext.toBuilder() : null;
                                SourceContext sourceContext2 = (SourceContext) jVar.v(SourceContext.parser(), a2Var);
                                this.sourceContext_ = sourceContext2;
                                if (builder != null) {
                                    builder.d(sourceContext2);
                                    this.sourceContext_ = builder.buildPartial();
                                }
                            } else if (iF == 40) {
                                this.syntax_ = jVar.o();
                            } else if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                            }
                        }
                        z = true;
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    }
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                if ((i2 & 1) != 0) {
                    this.enumvalue_ = Collections.unmodifiableList(this.enumvalue_);
                }
                if ((i2 & 2) != 0) {
                    this.options_ = Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i2 & 1) != 0) {
            this.enumvalue_ = Collections.unmodifiableList(this.enumvalue_);
        }
        if ((i2 & 2) != 0) {
            this.options_ = Collections.unmodifiableList(this.options_);
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static Enum getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return f5.e;
    }

    public static u1 newBuilder(Enum r1) {
        u1 builder = DEFAULT_INSTANCE.toBuilder();
        builder.h(r1);
        return builder;
    }

    public static Enum parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Enum) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Enum) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Enum)) {
            return super.equals(obj);
        }
        Enum r5 = (Enum) obj;
        if (getName().equals(r5.getName()) && getEnumvalueList().equals(r5.getEnumvalueList()) && getOptionsList().equals(r5.getOptionsList()) && hasSourceContext() == r5.hasSourceContext()) {
            return (!hasSourceContext() || getSourceContext().equals(r5.getSourceContext())) && this.syntax_ == r5.syntax_ && this.unknownFields.equals(r5.unknownFields);
        }
        return false;
    }

    public EnumValue getEnumvalue(int i2) {
        return this.enumvalue_.get(i2);
    }

    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }

    public List<EnumValue> getEnumvalueList() {
        return this.enumvalue_;
    }

    public ha3 getEnumvalueOrBuilder(int i2) {
        return this.enumvalue_.get(i2);
    }

    public List<? extends ha3> getEnumvalueOrBuilderList() {
        return this.enumvalue_;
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
        for (int i3 = 0; i3 < this.enumvalue_.size(); i3++) {
            iComputeStringSize += n.o(2, this.enumvalue_.get(i3));
        }
        for (int i4 = 0; i4 < this.options_.size(); i4++) {
            iComputeStringSize += n.o(3, this.options_.get(i4));
        }
        if (this.sourceContext_ != null) {
            iComputeStringSize += n.o(4, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            iComputeStringSize += n.g(5, this.syntax_);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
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
        if (getEnumvalueCount() > 0) {
            iHashCode = getEnumvalueList().hashCode() + k5c.b(iHashCode, 37, 2, 53);
        }
        if (getOptionsCount() > 0) {
            iHashCode = getOptionsList().hashCode() + k5c.b(iHashCode, 37, 3, 53);
        }
        if (hasSourceContext()) {
            iHashCode = getSourceContext().hashCode() + k5c.b(iHashCode, 37, 4, 53);
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + ((k5c.b(iHashCode, 37, 5, 53) + this.syntax_) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = f5.f;
        t3Var.c(Enum.class, u1.class);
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
    public u1 newBuilderForType(e3 e3Var) {
        u1 u1Var = new u1(e3Var);
        u1Var.b = "";
        List list = Collections.EMPTY_LIST;
        u1Var.c = list;
        u1Var.e = list;
        u1Var.f879h = 0;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            u1Var.f();
            u1Var.g();
        }
        return u1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new Enum();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public u1 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new u1();
        }
        u1 u1Var = new u1();
        u1Var.h(this);
        return u1Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (!getNameBytes().isEmpty()) {
            GeneratedMessageV3.writeString(nVar, 1, this.name_);
        }
        for (int i2 = 0; i2 < this.enumvalue_.size(); i2++) {
            nVar.N(2, this.enumvalue_.get(i2));
        }
        for (int i3 = 0; i3 < this.options_.size(); i3++) {
            nVar.N(3, this.options_.get(i3));
        }
        if (this.sourceContext_ != null) {
            nVar.N(4, getSourceContext());
        }
        if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            nVar.L(5, this.syntax_);
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public Enum mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static Enum parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Enum) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static Enum parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (Enum) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static u1 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Enum parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Enum) PARSER.parseFrom(byteString);
    }

    public static Enum parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (Enum) PARSER.parseFrom(byteString, a2Var);
    }

    public static Enum parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Enum) PARSER.parseFrom(bArr);
    }

    public static Enum parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (Enum) PARSER.parseFrom(bArr, a2Var);
    }

    public static Enum parseFrom(InputStream inputStream) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Enum parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static Enum parseFrom(j jVar) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static Enum parseFrom(j jVar, a2 a2Var) throws IOException {
        return (Enum) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public u1 newBuilderForType() {
        return newBuilder();
    }

    public /* synthetic */ Enum(d3 d3Var, ba3 ba3Var) {
        this(d3Var);
    }

    private Enum(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Enum() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = "";
        List list = Collections.EMPTY_LIST;
        this.enumvalue_ = list;
        this.options_ = list;
        this.syntax_ = 0;
    }

    public /* synthetic */ Enum(j jVar, a2 a2Var, ba3 ba3Var) throws InvalidProtocolBufferException {
        this(jVar, a2Var);
    }
}
