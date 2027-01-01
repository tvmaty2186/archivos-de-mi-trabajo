package com.explorestack.protobuf.compiler;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import defpackage.il7;
import defpackage.k5c;
import defpackage.p18;
import defpackage.q18;
import defpackage.r18;
import defpackage.s18;
import defpackage.v64;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class PluginProtos$Version extends GeneratedMessageV3 implements r18 {
    public static final int MAJOR_FIELD_NUMBER = 1;
    public static final int MINOR_FIELD_NUMBER = 2;
    public static final int PATCH_FIELD_NUMBER = 3;
    public static final int SUFFIX_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int major_;
    private byte memoizedIsInitialized;
    private int minor_;
    private int patch_;
    private volatile Object suffix_;
    private static final PluginProtos$Version DEFAULT_INSTANCE = new PluginProtos$Version();

    @Deprecated
    public static final il7 PARSER = new p18();

    private PluginProtos$Version(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            this.bitField0_ |= 1;
                            this.major_ = jVar.t();
                        } else if (iF == 16) {
                            this.bitField0_ |= 2;
                            this.minor_ = jVar.t();
                        } else if (iF == 24) {
                            this.bitField0_ |= 4;
                            this.patch_ = jVar.t();
                        } else if (iF == 34) {
                            ByteString byteStringM = jVar.m();
                            this.bitField0_ |= 8;
                            this.suffix_ = byteStringM;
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
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static PluginProtos$Version getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return s18.a;
    }

    public static q18 newBuilder(PluginProtos$Version pluginProtos$Version) {
        q18 builder = DEFAULT_INSTANCE.toBuilder();
        builder.f(pluginProtos$Version);
        return builder;
    }

    public static PluginProtos$Version parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PluginProtos$Version) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PluginProtos$Version parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PluginProtos$Version) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PluginProtos$Version)) {
            return super.equals(obj);
        }
        PluginProtos$Version pluginProtos$Version = (PluginProtos$Version) obj;
        if (hasMajor() != pluginProtos$Version.hasMajor()) {
            return false;
        }
        if ((hasMajor() && getMajor() != pluginProtos$Version.getMajor()) || hasMinor() != pluginProtos$Version.hasMinor()) {
            return false;
        }
        if ((hasMinor() && getMinor() != pluginProtos$Version.getMinor()) || hasPatch() != pluginProtos$Version.hasPatch()) {
            return false;
        }
        if ((!hasPatch() || getPatch() == pluginProtos$Version.getPatch()) && hasSuffix() == pluginProtos$Version.hasSuffix()) {
            return (!hasSuffix() || getSuffix().equals(pluginProtos$Version.getSuffix())) && this.unknownFields.equals(pluginProtos$Version.unknownFields);
        }
        return false;
    }

    public int getMajor() {
        return this.major_;
    }

    public int getMinor() {
        return this.minor_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    public int getPatch() {
        return this.patch_;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iL = (this.bitField0_ & 1) != 0 ? n.l(1, this.major_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iL += n.l(2, this.minor_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iL += n.l(3, this.patch_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iL += GeneratedMessageV3.computeStringSize(4, this.suffix_);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iL;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    public String getSuffix() {
        Object obj = this.suffix_;
        if (obj instanceof String) {
            return (String) obj;
        }
        ByteString byteString = (ByteString) obj;
        String stringUtf8 = byteString.toStringUtf8();
        if (byteString.isValidUtf8()) {
            this.suffix_ = stringUtf8;
        }
        return stringUtf8;
    }

    public ByteString getSuffixBytes() {
        Object obj = this.suffix_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.suffix_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    public boolean hasMajor() {
        return (this.bitField0_ & 1) != 0;
    }

    public boolean hasMinor() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean hasPatch() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean hasSuffix() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasMajor()) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getMajor();
        }
        if (hasMinor()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getMinor();
        }
        if (hasPatch()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getPatch();
        }
        if (hasSuffix()) {
            iHashCode = k5c.b(iHashCode, 37, 4, 53) + getSuffix().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = s18.b;
        t3Var.c(PluginProtos$Version.class, q18.class);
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
    public q18 newBuilderForType(e3 e3Var) {
        q18 q18Var = new q18(e3Var);
        q18Var.e = "";
        boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        return q18Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new PluginProtos$Version();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public q18 toBuilder() {
        if (this == DEFAULT_INSTANCE) {
            return new q18();
        }
        q18 q18Var = new q18();
        q18Var.f(this);
        return q18Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            nVar.L(1, this.major_);
        }
        if ((this.bitField0_ & 2) != 0) {
            nVar.L(2, this.minor_);
        }
        if ((this.bitField0_ & 4) != 0) {
            nVar.L(3, this.patch_);
        }
        if ((this.bitField0_ & 8) != 0) {
            GeneratedMessageV3.writeString(nVar, 4, this.suffix_);
        }
        this.unknownFields.writeTo(nVar);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public PluginProtos$Version mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static PluginProtos$Version parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (PluginProtos$Version) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static PluginProtos$Version parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$Version) PARSER.parseFrom(byteBuffer, a2Var);
    }

    public static q18 newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PluginProtos$Version parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PluginProtos$Version) PARSER.parseFrom(byteString);
    }

    public static PluginProtos$Version parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$Version) PARSER.parseFrom(byteString, a2Var);
    }

    public static PluginProtos$Version parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PluginProtos$Version) PARSER.parseFrom(bArr);
    }

    public static PluginProtos$Version parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (PluginProtos$Version) PARSER.parseFrom(bArr, a2Var);
    }

    public static PluginProtos$Version parseFrom(InputStream inputStream) throws IOException {
        return (PluginProtos$Version) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public q18 newBuilderForType() {
        return newBuilder();
    }

    public static PluginProtos$Version parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (PluginProtos$Version) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static PluginProtos$Version parseFrom(j jVar) throws IOException {
        return (PluginProtos$Version) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static PluginProtos$Version parseFrom(j jVar, a2 a2Var) throws IOException {
        return (PluginProtos$Version) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private PluginProtos$Version(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private PluginProtos$Version() {
        this.memoizedIsInitialized = (byte) -1;
        this.suffix_ = "";
    }
}
