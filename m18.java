package defpackage;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.DescriptorProtos$FileDescriptorProto;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.a;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.compiler.PluginProtos$CodeGeneratorRequest;
import com.explorestack.protobuf.compiler.PluginProtos$Version;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.t4;
import com.explorestack.protobuf.y4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class m18 extends d3 implements MessageOrBuilder {
    public int a;
    public iq5 b;
    public Object c;
    public List d;
    public t4 e;
    public PluginProtos$Version f;
    public y4 g;

    public m18() {
        super(null);
        this.b = hq5.c;
        this.c = "";
        this.d = Collections.EMPTY_LIST;
        g();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequestBuildPartial = buildPartial();
        if (pluginProtos$CodeGeneratorRequestBuildPartial.isInitialized()) {
            return pluginProtos$CodeGeneratorRequestBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) pluginProtos$CodeGeneratorRequestBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final PluginProtos$CodeGeneratorRequest buildPartial() {
        PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequest = new PluginProtos$CodeGeneratorRequest(this);
        int i2 = this.a;
        if ((i2 & 1) != 0) {
            this.b = this.b.getUnmodifiableView();
            this.a &= -2;
        }
        pluginProtos$CodeGeneratorRequest.fileToGenerate_ = this.b;
        int i3 = (i2 & 2) != 0 ? 1 : 0;
        pluginProtos$CodeGeneratorRequest.parameter_ = this.c;
        t4 t4Var = this.e;
        if (t4Var == null) {
            if ((this.a & 4) != 0) {
                this.d = Collections.unmodifiableList(this.d);
                this.a &= -5;
            }
            pluginProtos$CodeGeneratorRequest.protoFile_ = this.d;
        } else {
            pluginProtos$CodeGeneratorRequest.protoFile_ = t4Var.f();
        }
        if ((i2 & 8) != 0) {
            y4 y4Var = this.g;
            if (y4Var == null) {
                pluginProtos$CodeGeneratorRequest.compilerVersion_ = this.f;
            } else {
                pluginProtos$CodeGeneratorRequest.compilerVersion_ = (PluginProtos$Version) y4Var.a();
            }
            i3 |= 2;
        }
        pluginProtos$CodeGeneratorRequest.bitField0_ = i3;
        onBuilt();
        return pluginProtos$CodeGeneratorRequest;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
        clearField(fieldDescriptor);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final AbstractMessage.Builder mo379clone() {
        return (m18) mo379clone();
    }

    public final void e() {
        clear();
        this.b = hq5.c;
        int i2 = this.a;
        this.c = "";
        this.a = i2 & (-4);
        t4 t4Var = this.e;
        if (t4Var == null) {
            this.d = Collections.EMPTY_LIST;
            this.a = i2 & (-8);
        } else {
            t4Var.g();
        }
        y4 y4Var = this.g;
        if (y4Var == null) {
            this.f = null;
        } else {
            y4Var.b();
        }
        this.a &= -9;
    }

    public final t4 f() {
        if (this.e == null) {
            this.e = new t4(this.d, (this.a & 4) != 0, getParentForChildren(), isClean());
            this.d = null;
        }
        return this.e;
    }

    public final void g() {
        PluginProtos$Version defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            f();
            y4 y4Var = this.g;
            if (y4Var == null) {
                if (y4Var == null) {
                    defaultInstance = this.f;
                    if (defaultInstance == null) {
                        defaultInstance = PluginProtos$Version.getDefaultInstance();
                    }
                } else {
                    defaultInstance = (PluginProtos$Version) y4Var.d();
                }
                this.g = new y4(defaultInstance, getParentForChildren(), isClean());
                this.f = null;
            }
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return PluginProtos$CodeGeneratorRequest.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return s18.c;
    }

    public final void h(PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequest) {
        PluginProtos$Version pluginProtos$Version;
        if (pluginProtos$CodeGeneratorRequest == PluginProtos$CodeGeneratorRequest.getDefaultInstance()) {
            return;
        }
        if (!pluginProtos$CodeGeneratorRequest.fileToGenerate_.isEmpty()) {
            if (this.b.isEmpty()) {
                this.b = pluginProtos$CodeGeneratorRequest.fileToGenerate_;
                this.a &= -2;
            } else {
                if ((this.a & 1) == 0) {
                    this.b = new hq5(this.b);
                    this.a |= 1;
                }
                this.b.addAll(pluginProtos$CodeGeneratorRequest.fileToGenerate_);
            }
            onChanged();
        }
        if (pluginProtos$CodeGeneratorRequest.hasParameter()) {
            this.a |= 2;
            this.c = pluginProtos$CodeGeneratorRequest.parameter_;
            onChanged();
        }
        if (this.e == null) {
            if (!pluginProtos$CodeGeneratorRequest.protoFile_.isEmpty()) {
                if (this.d.isEmpty()) {
                    this.d = pluginProtos$CodeGeneratorRequest.protoFile_;
                    this.a &= -5;
                } else {
                    if ((this.a & 4) == 0) {
                        this.d = new ArrayList(this.d);
                        this.a |= 4;
                    }
                    this.d.addAll(pluginProtos$CodeGeneratorRequest.protoFile_);
                }
                onChanged();
            }
        } else if (!pluginProtos$CodeGeneratorRequest.protoFile_.isEmpty()) {
            boolean zIsEmpty = this.e.b.isEmpty();
            t4 t4Var = this.e;
            if (zIsEmpty) {
                t4Var.a = null;
                this.e = null;
                this.d = pluginProtos$CodeGeneratorRequest.protoFile_;
                this.a &= -5;
                this.e = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var.a(pluginProtos$CodeGeneratorRequest.protoFile_);
            }
        }
        if (pluginProtos$CodeGeneratorRequest.hasCompilerVersion()) {
            PluginProtos$Version compilerVersion = pluginProtos$CodeGeneratorRequest.getCompilerVersion();
            y4 y4Var = this.g;
            if (y4Var == null) {
                if ((this.a & 8) == 0 || (pluginProtos$Version = this.f) == null || pluginProtos$Version == PluginProtos$Version.getDefaultInstance()) {
                    this.f = compilerVersion;
                } else {
                    q18 q18VarNewBuilder = PluginProtos$Version.newBuilder(this.f);
                    q18VarNewBuilder.f(compilerVersion);
                    this.f = q18VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(compilerVersion);
            }
            this.a |= 8;
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void i(j jVar, a2 a2Var) throws Throwable {
        PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequest = null;
        try {
            try {
                PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequest2 = (PluginProtos$CodeGeneratorRequest) PluginProtos$CodeGeneratorRequest.PARSER.parsePartialFrom(jVar, a2Var);
                if (pluginProtos$CodeGeneratorRequest2 != null) {
                    h(pluginProtos$CodeGeneratorRequest2);
                }
            } catch (InvalidProtocolBufferException e) {
                PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequest3 = (PluginProtos$CodeGeneratorRequest) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    pluginProtos$CodeGeneratorRequest = pluginProtos$CodeGeneratorRequest3;
                    if (pluginProtos$CodeGeneratorRequest != null) {
                        h(pluginProtos$CodeGeneratorRequest);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (pluginProtos$CodeGeneratorRequest != null) {
                h(pluginProtos$CodeGeneratorRequest);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = s18.d;
        t3Var.c(PluginProtos$CodeGeneratorRequest.class, m18.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        int i2 = 0;
        while (true) {
            t4 t4Var = this.e;
            if (i2 >= (t4Var == null ? this.d.size() : t4Var.b.size())) {
                return true;
            }
            t4 t4Var2 = this.e;
            if (!(t4Var2 == null ? (DescriptorProtos$FileDescriptorProto) this.d.get(i2) : (DescriptorProtos$FileDescriptorProto) t4Var2.l(i2, false)).isInitialized()) {
                return false;
            }
            i2++;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof PluginProtos$CodeGeneratorRequest) {
            h((PluginProtos$CodeGeneratorRequest) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (m18) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        setField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
        setRepeatedField(fieldDescriptor, i2, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
    public final d3 setUnknownFields(k5 k5Var) {
        super.setUnknownFields(k5Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
        clearOneof(oneofDescriptor);
        return this;
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder setUnknownFields(k5 k5Var) {
        super.setUnknownFields(k5Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder clear() {
        e();
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final MessageLite mo387getDefaultInstanceForType() {
        return PluginProtos$CodeGeneratorRequest.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (m18) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (m18) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (m18) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (m18) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (m18) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        PluginProtos$CodeGeneratorRequest pluginProtos$CodeGeneratorRequestBuildPartial = buildPartial();
        if (pluginProtos$CodeGeneratorRequestBuildPartial.isInitialized()) {
            return pluginProtos$CodeGeneratorRequestBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) pluginProtos$CodeGeneratorRequestBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        i(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof PluginProtos$CodeGeneratorRequest) {
            h((PluginProtos$CodeGeneratorRequest) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
