package com.explorestack.protobuf;

import defpackage.gp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends d3 implements MessageOrBuilder {
    public int a;
    public Object b;
    public List c;
    public t4 d;
    public List e;
    public t4 f;
    public Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SourceContext f835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f836i;
    public t4 j;
    public int k;

    public d() {
        super(null);
        this.b = "";
        List list = Collections.EMPTY_LIST;
        this.c = list;
        this.e = list;
        this.g = "";
        this.f836i = list;
        this.k = 0;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            getMethodsFieldBuilder();
            g();
            f();
        }
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        Api apiBuildPartial = buildPartial();
        if (apiBuildPartial.isInitialized()) {
            return apiBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) apiBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Api buildPartial() {
        Api api = new Api(this, (gp) null);
        api.name_ = this.b;
        t4 t4Var = this.d;
        if (t4Var == null) {
            if ((this.a & 1) != 0) {
                this.c = Collections.unmodifiableList(this.c);
                this.a &= -2;
            }
            api.methods_ = this.c;
        } else {
            api.methods_ = t4Var.f();
        }
        t4 t4Var2 = this.f;
        if (t4Var2 == null) {
            if ((this.a & 2) != 0) {
                this.e = Collections.unmodifiableList(this.e);
                this.a &= -3;
            }
            api.options_ = this.e;
        } else {
            api.options_ = t4Var2.f();
        }
        api.version_ = this.g;
        api.sourceContext_ = this.f835h;
        t4 t4Var3 = this.j;
        if (t4Var3 == null) {
            if ((this.a & 4) != 0) {
                this.f836i = Collections.unmodifiableList(this.f836i);
                this.a &= -5;
            }
            api.mixins_ = this.f836i;
        } else {
            api.mixins_ = t4Var3.f();
        }
        api.syntax_ = this.k;
        onBuilt();
        return api;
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
        return (d) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        t4 t4Var = this.d;
        if (t4Var == null) {
            this.c = Collections.EMPTY_LIST;
            this.a &= -2;
        } else {
            t4Var.g();
        }
        t4 t4Var2 = this.f;
        if (t4Var2 == null) {
            this.e = Collections.EMPTY_LIST;
            this.a &= -3;
        } else {
            t4Var2.g();
        }
        this.g = "";
        this.f835h = null;
        t4 t4Var3 = this.j;
        if (t4Var3 == null) {
            this.f836i = Collections.EMPTY_LIST;
            this.a &= -5;
        } else {
            t4Var3.g();
        }
        this.k = 0;
    }

    public final t4 f() {
        if (this.j == null) {
            this.j = new t4(this.f836i, (this.a & 4) != 0, getParentForChildren(), isClean());
            this.f836i = null;
        }
        return this.j;
    }

    public final t4 g() {
        if (this.f == null) {
            this.f = new t4(this.e, (this.a & 2) != 0, getParentForChildren(), isClean());
            this.e = null;
        }
        return this.f;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return Api.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return e.a;
    }

    public final t4 getMethodsFieldBuilder() {
        if (this.d == null) {
            this.d = new t4(this.c, (this.a & 1) != 0, getParentForChildren(), isClean());
            this.c = null;
        }
        return this.d;
    }

    public final void h(Api api) {
        if (api == Api.getDefaultInstance()) {
            return;
        }
        if (!api.getName().isEmpty()) {
            this.b = api.name_;
            onChanged();
        }
        if (this.d == null) {
            if (!api.methods_.isEmpty()) {
                if (this.c.isEmpty()) {
                    this.c = api.methods_;
                    this.a &= -2;
                } else {
                    if ((this.a & 1) == 0) {
                        this.c = new ArrayList(this.c);
                        this.a |= 1;
                    }
                    this.c.addAll(api.methods_);
                }
                onChanged();
            }
        } else if (!api.methods_.isEmpty()) {
            boolean zIsEmpty = this.d.b.isEmpty();
            t4 t4Var = this.d;
            if (zIsEmpty) {
                t4Var.a = null;
                this.d = null;
                this.c = api.methods_;
                this.a &= -2;
                this.d = GeneratedMessageV3.alwaysUseFieldBuilders ? getMethodsFieldBuilder() : null;
            } else {
                t4Var.a(api.methods_);
            }
        }
        if (this.f == null) {
            if (!api.options_.isEmpty()) {
                if (this.e.isEmpty()) {
                    this.e = api.options_;
                    this.a &= -3;
                } else {
                    if ((this.a & 2) == 0) {
                        this.e = new ArrayList(this.e);
                        this.a |= 2;
                    }
                    this.e.addAll(api.options_);
                }
                onChanged();
            }
        } else if (!api.options_.isEmpty()) {
            boolean zIsEmpty2 = this.f.b.isEmpty();
            t4 t4Var2 = this.f;
            if (zIsEmpty2) {
                t4Var2.a = null;
                this.f = null;
                this.e = api.options_;
                this.a &= -3;
                this.f = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
            } else {
                t4Var2.a(api.options_);
            }
        }
        if (!api.getVersion().isEmpty()) {
            this.g = api.version_;
            onChanged();
        }
        if (api.hasSourceContext()) {
            SourceContext sourceContext = api.getSourceContext();
            SourceContext sourceContext2 = this.f835h;
            if (sourceContext2 != null) {
                z4 z4VarNewBuilder = SourceContext.newBuilder(sourceContext2);
                z4VarNewBuilder.d(sourceContext);
                this.f835h = z4VarNewBuilder.buildPartial();
            } else {
                this.f835h = sourceContext;
            }
            onChanged();
        }
        if (this.j == null) {
            if (!api.mixins_.isEmpty()) {
                if (this.f836i.isEmpty()) {
                    this.f836i = api.mixins_;
                    this.a &= -5;
                } else {
                    if ((this.a & 4) == 0) {
                        this.f836i = new ArrayList(this.f836i);
                        this.a |= 4;
                    }
                    this.f836i.addAll(api.mixins_);
                }
                onChanged();
            }
        } else if (!api.mixins_.isEmpty()) {
            boolean zIsEmpty3 = this.j.b.isEmpty();
            t4 t4Var3 = this.j;
            if (zIsEmpty3) {
                t4Var3.a = null;
                this.j = null;
                this.f836i = api.mixins_;
                this.a &= -5;
                this.j = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var3.a(api.mixins_);
            }
        }
        if (api.syntax_ != 0) {
            this.k = api.getSyntaxValue();
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public final void i(j jVar, a2 a2Var) throws Throwable {
        Api api = null;
        try {
            try {
                Api api2 = (Api) Api.PARSER.parsePartialFrom(jVar, a2Var);
                if (api2 != null) {
                    h(api2);
                }
            } catch (InvalidProtocolBufferException e) {
                Api api3 = (Api) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    api = api3;
                    if (api != null) {
                        h(api);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (api != null) {
                h(api);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = e.b;
        t3Var.c(Api.class, d.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof Api) {
            h((Api) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (d) mergeUnknownFields(k5Var);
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
        return Api.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (d) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (d) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (d) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (d) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (d) mo379clone();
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
        Api apiBuildPartial = buildPartial();
        if (apiBuildPartial.isInitialized()) {
            return apiBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) apiBuildPartial);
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
        if (message instanceof Api) {
            h((Api) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
