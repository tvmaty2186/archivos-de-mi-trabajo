package com.explorestack.protobuf;

import defpackage.hq5;
import defpackage.iq5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends d3 implements v {
    public int a;
    public Object b;
    public List c;
    public t4 d;
    public List e;
    public t4 f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t4 f874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f875i;
    public t4 j;
    public List k;
    public t4 l;
    public List m;
    public t4 n;
    public DescriptorProtos$MessageOptions o;
    public y4 p;
    public List q;
    public t4 r;
    public iq5 s;

    public q() {
        super(null);
        this.b = "";
        List list = Collections.EMPTY_LIST;
        this.c = list;
        this.e = list;
        this.g = list;
        this.f875i = list;
        this.k = list;
        this.m = list;
        this.q = list;
        this.s = hq5.c;
        n();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$DescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$DescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$DescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$DescriptorProto buildPartial() {
        DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto = new DescriptorProtos$DescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$DescriptorProto.name_ = this.b;
        t4 t4Var = this.d;
        if (t4Var == null) {
            if ((this.a & 2) != 0) {
                this.c = Collections.unmodifiableList(this.c);
                this.a &= -3;
            }
            descriptorProtos$DescriptorProto.field_ = this.c;
        } else {
            descriptorProtos$DescriptorProto.field_ = t4Var.f();
        }
        t4 t4Var2 = this.f;
        if (t4Var2 == null) {
            if ((this.a & 4) != 0) {
                this.e = Collections.unmodifiableList(this.e);
                this.a &= -5;
            }
            descriptorProtos$DescriptorProto.extension_ = this.e;
        } else {
            descriptorProtos$DescriptorProto.extension_ = t4Var2.f();
        }
        t4 t4Var3 = this.f874h;
        if (t4Var3 == null) {
            if ((this.a & 8) != 0) {
                this.g = Collections.unmodifiableList(this.g);
                this.a &= -9;
            }
            descriptorProtos$DescriptorProto.nestedType_ = this.g;
        } else {
            descriptorProtos$DescriptorProto.nestedType_ = t4Var3.f();
        }
        t4 t4Var4 = this.j;
        if (t4Var4 == null) {
            if ((this.a & 16) != 0) {
                this.f875i = Collections.unmodifiableList(this.f875i);
                this.a &= -17;
            }
            descriptorProtos$DescriptorProto.enumType_ = this.f875i;
        } else {
            descriptorProtos$DescriptorProto.enumType_ = t4Var4.f();
        }
        t4 t4Var5 = this.l;
        if (t4Var5 == null) {
            if ((this.a & 32) != 0) {
                this.k = Collections.unmodifiableList(this.k);
                this.a &= -33;
            }
            descriptorProtos$DescriptorProto.extensionRange_ = this.k;
        } else {
            descriptorProtos$DescriptorProto.extensionRange_ = t4Var5.f();
        }
        t4 t4Var6 = this.n;
        if (t4Var6 == null) {
            if ((this.a & 64) != 0) {
                this.m = Collections.unmodifiableList(this.m);
                this.a &= -65;
            }
            descriptorProtos$DescriptorProto.oneofDecl_ = this.m;
        } else {
            descriptorProtos$DescriptorProto.oneofDecl_ = t4Var6.f();
        }
        if ((i2 & 128) != 0) {
            y4 y4Var = this.p;
            if (y4Var == null) {
                descriptorProtos$DescriptorProto.options_ = this.o;
            } else {
                descriptorProtos$DescriptorProto.options_ = (DescriptorProtos$MessageOptions) y4Var.a();
            }
            i3 |= 2;
        }
        t4 t4Var7 = this.r;
        if (t4Var7 == null) {
            if ((this.a & 256) != 0) {
                this.q = Collections.unmodifiableList(this.q);
                this.a &= -257;
            }
            descriptorProtos$DescriptorProto.reservedRange_ = this.q;
        } else {
            descriptorProtos$DescriptorProto.reservedRange_ = t4Var7.f();
        }
        if ((this.a & 512) != 0) {
            this.s = this.s.getUnmodifiableView();
            this.a &= -513;
        }
        descriptorProtos$DescriptorProto.reservedName_ = this.s;
        descriptorProtos$DescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$DescriptorProto;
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
        return (q) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        int i2 = this.a;
        this.a = i2 & (-2);
        t4 t4Var = this.d;
        if (t4Var == null) {
            this.c = Collections.EMPTY_LIST;
            this.a = i2 & (-4);
        } else {
            t4Var.g();
        }
        t4 t4Var2 = this.f;
        if (t4Var2 == null) {
            this.e = Collections.EMPTY_LIST;
            this.a &= -5;
        } else {
            t4Var2.g();
        }
        t4 t4Var3 = this.f874h;
        if (t4Var3 == null) {
            this.g = Collections.EMPTY_LIST;
            this.a &= -9;
        } else {
            t4Var3.g();
        }
        t4 t4Var4 = this.j;
        if (t4Var4 == null) {
            this.f875i = Collections.EMPTY_LIST;
            this.a &= -17;
        } else {
            t4Var4.g();
        }
        t4 t4Var5 = this.l;
        if (t4Var5 == null) {
            this.k = Collections.EMPTY_LIST;
            this.a &= -33;
        } else {
            t4Var5.g();
        }
        t4 t4Var6 = this.n;
        if (t4Var6 == null) {
            this.m = Collections.EMPTY_LIST;
            this.a &= -65;
        } else {
            t4Var6.g();
        }
        y4 y4Var = this.p;
        if (y4Var == null) {
            this.o = null;
        } else {
            y4Var.b();
        }
        int i3 = this.a;
        this.a = i3 & (-129);
        t4 t4Var7 = this.r;
        if (t4Var7 == null) {
            this.q = Collections.EMPTY_LIST;
            this.a = i3 & (-385);
        } else {
            t4Var7.g();
        }
        this.s = hq5.c;
        this.a &= -513;
    }

    public final t4 f() {
        if (this.j == null) {
            this.j = new t4(this.f875i, (this.a & 16) != 0, getParentForChildren(), isClean());
            this.f875i = null;
        }
        return this.j;
    }

    public final t4 g() {
        if (this.f == null) {
            this.f = new t4(this.e, (this.a & 4) != 0, getParentForChildren(), isClean());
            this.e = null;
        }
        return this.f;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$DescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.e;
    }

    public final t4 i() {
        if (this.l == null) {
            this.l = new t4(this.k, (this.a & 32) != 0, getParentForChildren(), isClean());
            this.k = null;
        }
        return this.l;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.f;
        t3Var.c(DescriptorProtos$DescriptorProto.class, q.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$MessageOptions defaultInstance;
        int i2 = 0;
        while (true) {
            t4 t4Var = this.d;
            if (i2 < (t4Var == null ? this.c.size() : t4Var.b.size())) {
                t4 t4Var2 = this.d;
                if (!(t4Var2 == null ? (DescriptorProtos$FieldDescriptorProto) this.c.get(i2) : (DescriptorProtos$FieldDescriptorProto) t4Var2.l(i2, false)).isInitialized()) {
                    break;
                }
                i2++;
            } else {
                int i3 = 0;
                while (true) {
                    t4 t4Var3 = this.f;
                    if (i3 < (t4Var3 == null ? this.e.size() : t4Var3.b.size())) {
                        t4 t4Var4 = this.f;
                        if (!(t4Var4 == null ? (DescriptorProtos$FieldDescriptorProto) this.e.get(i3) : (DescriptorProtos$FieldDescriptorProto) t4Var4.l(i3, false)).isInitialized()) {
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 0;
                        while (true) {
                            t4 t4Var5 = this.f874h;
                            if (i4 < (t4Var5 == null ? this.g.size() : t4Var5.b.size())) {
                                t4 t4Var6 = this.f874h;
                                if (!(t4Var6 == null ? (DescriptorProtos$DescriptorProto) this.g.get(i4) : (DescriptorProtos$DescriptorProto) t4Var6.l(i4, false)).isInitialized()) {
                                    break;
                                }
                                i4++;
                            } else {
                                int i5 = 0;
                                while (true) {
                                    t4 t4Var7 = this.j;
                                    if (i5 < (t4Var7 == null ? this.f875i.size() : t4Var7.b.size())) {
                                        t4 t4Var8 = this.j;
                                        if (!(t4Var8 == null ? (DescriptorProtos$EnumDescriptorProto) this.f875i.get(i5) : (DescriptorProtos$EnumDescriptorProto) t4Var8.l(i5, false)).isInitialized()) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        int i6 = 0;
                                        while (true) {
                                            t4 t4Var9 = this.l;
                                            if (i6 < (t4Var9 == null ? this.k.size() : t4Var9.b.size())) {
                                                t4 t4Var10 = this.l;
                                                if (!(t4Var10 == null ? (DescriptorProtos$DescriptorProto.ExtensionRange) this.k.get(i6) : (DescriptorProtos$DescriptorProto.ExtensionRange) t4Var10.l(i6, false)).isInitialized()) {
                                                    break;
                                                }
                                                i6++;
                                            } else {
                                                int i7 = 0;
                                                while (true) {
                                                    t4 t4Var11 = this.n;
                                                    if (i7 >= (t4Var11 == null ? this.m.size() : t4Var11.b.size())) {
                                                        if ((this.a & 128) == 0) {
                                                            return true;
                                                        }
                                                        y4 y4Var = this.p;
                                                        if (y4Var == null) {
                                                            defaultInstance = this.o;
                                                            if (defaultInstance == null) {
                                                                defaultInstance = DescriptorProtos$MessageOptions.getDefaultInstance();
                                                            }
                                                        } else {
                                                            defaultInstance = (DescriptorProtos$MessageOptions) y4Var.d();
                                                        }
                                                        if (!defaultInstance.isInitialized()) {
                                                            break;
                                                        }
                                                        return true;
                                                    }
                                                    t4 t4Var12 = this.n;
                                                    if (!(t4Var12 == null ? (DescriptorProtos$OneofDescriptorProto) this.m.get(i7) : (DescriptorProtos$OneofDescriptorProto) t4Var12.l(i7, false)).isInitialized()) {
                                                        break;
                                                    }
                                                    i7++;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final t4 j() {
        if (this.d == null) {
            this.d = new t4(this.c, (this.a & 2) != 0, getParentForChildren(), isClean());
            this.c = null;
        }
        return this.d;
    }

    public final t4 k() {
        if (this.f874h == null) {
            this.f874h = new t4(this.g, (this.a & 8) != 0, getParentForChildren(), isClean());
            this.g = null;
        }
        return this.f874h;
    }

    public final t4 l() {
        if (this.n == null) {
            this.n = new t4(this.m, (this.a & 64) != 0, getParentForChildren(), isClean());
            this.m = null;
        }
        return this.n;
    }

    public final t4 m() {
        if (this.r == null) {
            this.r = new t4(this.q, (this.a & 256) != 0, getParentForChildren(), isClean());
            this.q = null;
        }
        return this.r;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$DescriptorProto) {
            o((DescriptorProtos$DescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (q) mergeUnknownFields(k5Var);
    }

    public final void n() {
        DescriptorProtos$MessageOptions defaultInstance;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            j();
            g();
            k();
            f();
            i();
            l();
            y4 y4Var = this.p;
            if (y4Var == null) {
                if (y4Var == null) {
                    defaultInstance = this.o;
                    if (defaultInstance == null) {
                        defaultInstance = DescriptorProtos$MessageOptions.getDefaultInstance();
                    }
                } else {
                    defaultInstance = (DescriptorProtos$MessageOptions) y4Var.d();
                }
                this.p = new y4(defaultInstance, getParentForChildren(), isClean());
                this.o = null;
            }
            m();
        }
    }

    public final void o(DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto) {
        DescriptorProtos$MessageOptions descriptorProtos$MessageOptions;
        if (descriptorProtos$DescriptorProto == DescriptorProtos$DescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$DescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$DescriptorProto.name_;
            onChanged();
        }
        if (this.d == null) {
            if (!descriptorProtos$DescriptorProto.field_.isEmpty()) {
                if (this.c.isEmpty()) {
                    this.c = descriptorProtos$DescriptorProto.field_;
                    this.a &= -3;
                } else {
                    if ((this.a & 2) == 0) {
                        this.c = new ArrayList(this.c);
                        this.a |= 2;
                    }
                    this.c.addAll(descriptorProtos$DescriptorProto.field_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$DescriptorProto.field_.isEmpty()) {
            boolean zIsEmpty = this.d.b.isEmpty();
            t4 t4Var = this.d;
            if (zIsEmpty) {
                t4Var.a = null;
                this.d = null;
                this.c = descriptorProtos$DescriptorProto.field_;
                this.a &= -3;
                this.d = GeneratedMessageV3.alwaysUseFieldBuilders ? j() : null;
            } else {
                t4Var.a(descriptorProtos$DescriptorProto.field_);
            }
        }
        if (this.f == null) {
            if (!descriptorProtos$DescriptorProto.extension_.isEmpty()) {
                if (this.e.isEmpty()) {
                    this.e = descriptorProtos$DescriptorProto.extension_;
                    this.a &= -5;
                } else {
                    if ((this.a & 4) == 0) {
                        this.e = new ArrayList(this.e);
                        this.a |= 4;
                    }
                    this.e.addAll(descriptorProtos$DescriptorProto.extension_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$DescriptorProto.extension_.isEmpty()) {
            boolean zIsEmpty2 = this.f.b.isEmpty();
            t4 t4Var2 = this.f;
            if (zIsEmpty2) {
                t4Var2.a = null;
                this.f = null;
                this.e = descriptorProtos$DescriptorProto.extension_;
                this.a &= -5;
                this.f = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
            } else {
                t4Var2.a(descriptorProtos$DescriptorProto.extension_);
            }
        }
        if (this.f874h == null) {
            if (!descriptorProtos$DescriptorProto.nestedType_.isEmpty()) {
                if (this.g.isEmpty()) {
                    this.g = descriptorProtos$DescriptorProto.nestedType_;
                    this.a &= -9;
                } else {
                    if ((this.a & 8) == 0) {
                        this.g = new ArrayList(this.g);
                        this.a |= 8;
                    }
                    this.g.addAll(descriptorProtos$DescriptorProto.nestedType_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$DescriptorProto.nestedType_.isEmpty()) {
            boolean zIsEmpty3 = this.f874h.b.isEmpty();
            t4 t4Var3 = this.f874h;
            if (zIsEmpty3) {
                t4Var3.a = null;
                this.f874h = null;
                this.g = descriptorProtos$DescriptorProto.nestedType_;
                this.a &= -9;
                this.f874h = GeneratedMessageV3.alwaysUseFieldBuilders ? k() : null;
            } else {
                t4Var3.a(descriptorProtos$DescriptorProto.nestedType_);
            }
        }
        if (this.j == null) {
            if (!descriptorProtos$DescriptorProto.enumType_.isEmpty()) {
                if (this.f875i.isEmpty()) {
                    this.f875i = descriptorProtos$DescriptorProto.enumType_;
                    this.a &= -17;
                } else {
                    if ((this.a & 16) == 0) {
                        this.f875i = new ArrayList(this.f875i);
                        this.a |= 16;
                    }
                    this.f875i.addAll(descriptorProtos$DescriptorProto.enumType_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$DescriptorProto.enumType_.isEmpty()) {
            boolean zIsEmpty4 = this.j.b.isEmpty();
            t4 t4Var4 = this.j;
            if (zIsEmpty4) {
                t4Var4.a = null;
                this.j = null;
                this.f875i = descriptorProtos$DescriptorProto.enumType_;
                this.a &= -17;
                this.j = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var4.a(descriptorProtos$DescriptorProto.enumType_);
            }
        }
        if (this.l == null) {
            if (!descriptorProtos$DescriptorProto.extensionRange_.isEmpty()) {
                if (this.k.isEmpty()) {
                    this.k = descriptorProtos$DescriptorProto.extensionRange_;
                    this.a &= -33;
                } else {
                    if ((this.a & 32) == 0) {
                        this.k = new ArrayList(this.k);
                        this.a |= 32;
                    }
                    this.k.addAll(descriptorProtos$DescriptorProto.extensionRange_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$DescriptorProto.extensionRange_.isEmpty()) {
            boolean zIsEmpty5 = this.l.b.isEmpty();
            t4 t4Var5 = this.l;
            if (zIsEmpty5) {
                t4Var5.a = null;
                this.l = null;
                this.k = descriptorProtos$DescriptorProto.extensionRange_;
                this.a &= -33;
                this.l = GeneratedMessageV3.alwaysUseFieldBuilders ? i() : null;
            } else {
                t4Var5.a(descriptorProtos$DescriptorProto.extensionRange_);
            }
        }
        if (this.n == null) {
            if (!descriptorProtos$DescriptorProto.oneofDecl_.isEmpty()) {
                if (this.m.isEmpty()) {
                    this.m = descriptorProtos$DescriptorProto.oneofDecl_;
                    this.a &= -65;
                } else {
                    if ((this.a & 64) == 0) {
                        this.m = new ArrayList(this.m);
                        this.a |= 64;
                    }
                    this.m.addAll(descriptorProtos$DescriptorProto.oneofDecl_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$DescriptorProto.oneofDecl_.isEmpty()) {
            boolean zIsEmpty6 = this.n.b.isEmpty();
            t4 t4Var6 = this.n;
            if (zIsEmpty6) {
                t4Var6.a = null;
                this.n = null;
                this.m = descriptorProtos$DescriptorProto.oneofDecl_;
                this.a &= -65;
                this.n = GeneratedMessageV3.alwaysUseFieldBuilders ? l() : null;
            } else {
                t4Var6.a(descriptorProtos$DescriptorProto.oneofDecl_);
            }
        }
        if (descriptorProtos$DescriptorProto.hasOptions()) {
            DescriptorProtos$MessageOptions options = descriptorProtos$DescriptorProto.getOptions();
            y4 y4Var = this.p;
            if (y4Var == null) {
                if ((this.a & 128) == 0 || (descriptorProtos$MessageOptions = this.o) == null || descriptorProtos$MessageOptions == DescriptorProtos$MessageOptions.getDefaultInstance()) {
                    this.o = options;
                } else {
                    v0 v0VarNewBuilder = DescriptorProtos$MessageOptions.newBuilder(this.o);
                    v0VarNewBuilder.q(options);
                    this.o = v0VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 128;
        }
        if (this.r == null) {
            if (!descriptorProtos$DescriptorProto.reservedRange_.isEmpty()) {
                if (this.q.isEmpty()) {
                    this.q = descriptorProtos$DescriptorProto.reservedRange_;
                    this.a &= -257;
                } else {
                    if ((this.a & 256) == 0) {
                        this.q = new ArrayList(this.q);
                        this.a |= 256;
                    }
                    this.q.addAll(descriptorProtos$DescriptorProto.reservedRange_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$DescriptorProto.reservedRange_.isEmpty()) {
            boolean zIsEmpty7 = this.r.b.isEmpty();
            t4 t4Var7 = this.r;
            if (zIsEmpty7) {
                t4Var7.a = null;
                this.r = null;
                this.q = descriptorProtos$DescriptorProto.reservedRange_;
                this.a &= -257;
                this.r = GeneratedMessageV3.alwaysUseFieldBuilders ? m() : null;
            } else {
                t4Var7.a(descriptorProtos$DescriptorProto.reservedRange_);
            }
        }
        if (!descriptorProtos$DescriptorProto.reservedName_.isEmpty()) {
            if (this.s.isEmpty()) {
                this.s = descriptorProtos$DescriptorProto.reservedName_;
                this.a &= -513;
            } else {
                if ((this.a & 512) == 0) {
                    this.s = new hq5(this.s);
                    this.a |= 512;
                }
                this.s.addAll(descriptorProtos$DescriptorProto.reservedName_);
            }
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void p(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto = null;
        try {
            try {
                DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto2 = (DescriptorProtos$DescriptorProto) DescriptorProtos$DescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$DescriptorProto2 != null) {
                    o(descriptorProtos$DescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProto3 = (DescriptorProtos$DescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$DescriptorProto = descriptorProtos$DescriptorProto3;
                    if (descriptorProtos$DescriptorProto != null) {
                        o(descriptorProtos$DescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$DescriptorProto != null) {
                o(descriptorProtos$DescriptorProto);
            }
            throw th;
        }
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
        return DescriptorProtos$DescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (q) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (q) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (q) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (q) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (q) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        p(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        p(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$DescriptorProto descriptorProtos$DescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$DescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$DescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$DescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        p(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        p(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$DescriptorProto) {
            o((DescriptorProtos$DescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
