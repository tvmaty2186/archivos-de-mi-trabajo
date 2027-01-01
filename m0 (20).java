package com.explorestack.protobuf;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.b45;
import defpackage.bg2;
import defpackage.hq5;
import defpackage.iq5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends d3 implements bg2 {
    public int a;
    public Object b;
    public Object c;
    public iq5 d;
    public b45 e;
    public b45 f;
    public List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t4 f865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f866i;
    public t4 j;
    public List k;
    public t4 l;
    public List m;
    public t4 n;
    public DescriptorProtos$FileOptions o;
    public y4 p;
    public DescriptorProtos$SourceCodeInfo q;
    public y4 r;
    public Object s;

    public m0() {
        super(null);
        this.b = "";
        this.c = "";
        this.d = hq5.c;
        this.e = GeneratedMessageV3.emptyIntList();
        this.f = GeneratedMessageV3.emptyIntList();
        List list = Collections.EMPTY_LIST;
        this.g = list;
        this.f866i = list;
        this.k = list;
        this.m = list;
        this.s = "";
        k();
    }

    @Override // com.explorestack.protobuf.Message.Builder
    public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
        addRepeatedField(fieldDescriptor, obj);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final Message build() {
        DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$FileDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$FileDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FileDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final DescriptorProtos$FileDescriptorProto buildPartial() {
        DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto = new DescriptorProtos$FileDescriptorProto(this);
        int i2 = this.a;
        int i3 = (i2 & 1) != 0 ? 1 : 0;
        descriptorProtos$FileDescriptorProto.name_ = this.b;
        if ((i2 & 2) != 0) {
            i3 |= 2;
        }
        descriptorProtos$FileDescriptorProto.package_ = this.c;
        if ((this.a & 4) != 0) {
            this.d = this.d.getUnmodifiableView();
            this.a &= -5;
        }
        descriptorProtos$FileDescriptorProto.dependency_ = this.d;
        int i4 = this.a;
        if ((i4 & 8) != 0) {
            ((defpackage.n2) this.e).a = false;
            this.a = i4 & (-9);
        }
        descriptorProtos$FileDescriptorProto.publicDependency_ = this.e;
        int i5 = this.a;
        if ((i5 & 16) != 0) {
            ((defpackage.n2) this.f).a = false;
            this.a = i5 & (-17);
        }
        descriptorProtos$FileDescriptorProto.weakDependency_ = this.f;
        t4 t4Var = this.f865h;
        if (t4Var == null) {
            if ((this.a & 32) != 0) {
                this.g = Collections.unmodifiableList(this.g);
                this.a &= -33;
            }
            descriptorProtos$FileDescriptorProto.messageType_ = this.g;
        } else {
            descriptorProtos$FileDescriptorProto.messageType_ = t4Var.f();
        }
        t4 t4Var2 = this.j;
        if (t4Var2 == null) {
            if ((this.a & 64) != 0) {
                this.f866i = Collections.unmodifiableList(this.f866i);
                this.a &= -65;
            }
            descriptorProtos$FileDescriptorProto.enumType_ = this.f866i;
        } else {
            descriptorProtos$FileDescriptorProto.enumType_ = t4Var2.f();
        }
        t4 t4Var3 = this.l;
        if (t4Var3 == null) {
            if ((this.a & 128) != 0) {
                this.k = Collections.unmodifiableList(this.k);
                this.a &= -129;
            }
            descriptorProtos$FileDescriptorProto.service_ = this.k;
        } else {
            descriptorProtos$FileDescriptorProto.service_ = t4Var3.f();
        }
        t4 t4Var4 = this.n;
        if (t4Var4 == null) {
            if ((this.a & 256) != 0) {
                this.m = Collections.unmodifiableList(this.m);
                this.a &= -257;
            }
            descriptorProtos$FileDescriptorProto.extension_ = this.m;
        } else {
            descriptorProtos$FileDescriptorProto.extension_ = t4Var4.f();
        }
        if ((i2 & 512) != 0) {
            y4 y4Var = this.p;
            if (y4Var == null) {
                descriptorProtos$FileDescriptorProto.options_ = this.o;
            } else {
                descriptorProtos$FileDescriptorProto.options_ = (DescriptorProtos$FileOptions) y4Var.a();
            }
            i3 |= 4;
        }
        if ((i2 & 1024) != 0) {
            y4 y4Var2 = this.r;
            if (y4Var2 == null) {
                descriptorProtos$FileDescriptorProto.sourceCodeInfo_ = this.q;
            } else {
                descriptorProtos$FileDescriptorProto.sourceCodeInfo_ = (DescriptorProtos$SourceCodeInfo) y4Var2.a();
            }
            i3 |= 8;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            i3 |= 16;
        }
        descriptorProtos$FileDescriptorProto.syntax_ = this.s;
        descriptorProtos$FileDescriptorProto.bitField0_ = i3;
        onBuilt();
        return descriptorProtos$FileDescriptorProto;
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
        return (m0) mo379clone();
    }

    public final void e() {
        clear();
        this.b = "";
        int i2 = this.a;
        this.c = "";
        this.a = i2 & (-4);
        this.d = hq5.c;
        this.a = i2 & (-8);
        this.e = GeneratedMessageV3.emptyIntList();
        this.a &= -9;
        this.f = GeneratedMessageV3.emptyIntList();
        int i3 = this.a;
        this.a = i3 & (-17);
        t4 t4Var = this.f865h;
        if (t4Var == null) {
            this.g = Collections.EMPTY_LIST;
            this.a = i3 & (-49);
        } else {
            t4Var.g();
        }
        t4 t4Var2 = this.j;
        if (t4Var2 == null) {
            this.f866i = Collections.EMPTY_LIST;
            this.a &= -65;
        } else {
            t4Var2.g();
        }
        t4 t4Var3 = this.l;
        if (t4Var3 == null) {
            this.k = Collections.EMPTY_LIST;
            this.a &= -129;
        } else {
            t4Var3.g();
        }
        t4 t4Var4 = this.n;
        if (t4Var4 == null) {
            this.m = Collections.EMPTY_LIST;
            this.a &= -257;
        } else {
            t4Var4.g();
        }
        y4 y4Var = this.p;
        if (y4Var == null) {
            this.o = null;
        } else {
            y4Var.b();
        }
        this.a &= -513;
        y4 y4Var2 = this.r;
        if (y4Var2 == null) {
            this.q = null;
        } else {
            y4Var2.b();
        }
        int i4 = this.a;
        this.s = "";
        this.a = i4 & (-3073);
    }

    public final t4 f() {
        if (this.j == null) {
            this.j = new t4(this.f866i, (this.a & 64) != 0, getParentForChildren(), isClean());
            this.f866i = null;
        }
        return this.j;
    }

    public final t4 g() {
        if (this.n == null) {
            this.n = new t4(this.m, (this.a & 256) != 0, getParentForChildren(), isClean());
            this.m = null;
        }
        return this.n;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public final Message mo387getDefaultInstanceForType() {
        return DescriptorProtos$FileDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return m1.c;
    }

    public final t4 i() {
        if (this.f865h == null) {
            this.f865h = new t4(this.g, (this.a & 32) != 0, getParentForChildren(), isClean());
            this.g = null;
        }
        return this.f865h;
    }

    @Override // com.explorestack.protobuf.d3
    public final t3 internalGetFieldAccessorTable() {
        t3 t3Var = m1.d;
        t3Var.c(DescriptorProtos$FileDescriptorProto.class, m0.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        DescriptorProtos$FileOptions defaultInstance;
        int i2 = 0;
        while (true) {
            t4 t4Var = this.f865h;
            if (i2 < (t4Var == null ? this.g.size() : t4Var.b.size())) {
                t4 t4Var2 = this.f865h;
                if (!(t4Var2 == null ? (DescriptorProtos$DescriptorProto) this.g.get(i2) : (DescriptorProtos$DescriptorProto) t4Var2.l(i2, false)).isInitialized()) {
                    break;
                }
                i2++;
            } else {
                int i3 = 0;
                while (true) {
                    t4 t4Var3 = this.j;
                    if (i3 < (t4Var3 == null ? this.f866i.size() : t4Var3.b.size())) {
                        t4 t4Var4 = this.j;
                        if (!(t4Var4 == null ? (DescriptorProtos$EnumDescriptorProto) this.f866i.get(i3) : (DescriptorProtos$EnumDescriptorProto) t4Var4.l(i3, false)).isInitialized()) {
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 0;
                        while (true) {
                            t4 t4Var5 = this.l;
                            if (i4 < (t4Var5 == null ? this.k.size() : t4Var5.b.size())) {
                                t4 t4Var6 = this.l;
                                if (!(t4Var6 == null ? (DescriptorProtos$ServiceDescriptorProto) this.k.get(i4) : (DescriptorProtos$ServiceDescriptorProto) t4Var6.l(i4, false)).isInitialized()) {
                                    break;
                                }
                                i4++;
                            } else {
                                int i5 = 0;
                                while (true) {
                                    t4 t4Var7 = this.n;
                                    if (i5 >= (t4Var7 == null ? this.m.size() : t4Var7.b.size())) {
                                        if ((this.a & 512) == 0) {
                                            return true;
                                        }
                                        y4 y4Var = this.p;
                                        if (y4Var == null) {
                                            defaultInstance = this.o;
                                            if (defaultInstance == null) {
                                                defaultInstance = DescriptorProtos$FileOptions.getDefaultInstance();
                                            }
                                        } else {
                                            defaultInstance = (DescriptorProtos$FileOptions) y4Var.d();
                                        }
                                        if (!defaultInstance.isInitialized()) {
                                            break;
                                        }
                                        return true;
                                    }
                                    t4 t4Var8 = this.n;
                                    if (!(t4Var8 == null ? (DescriptorProtos$FieldDescriptorProto) this.m.get(i5) : (DescriptorProtos$FieldDescriptorProto) t4Var8.l(i5, false)).isInitialized()) {
                                        break;
                                    }
                                    i5++;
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
        if (this.l == null) {
            this.l = new t4(this.k, (this.a & 128) != 0, getParentForChildren(), isClean());
            this.k = null;
        }
        return this.l;
    }

    public final void k() {
        DescriptorProtos$SourceCodeInfo defaultInstance;
        DescriptorProtos$FileOptions defaultInstance2;
        if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            i();
            f();
            j();
            g();
            y4 y4Var = this.p;
            if (y4Var == null) {
                if (y4Var == null) {
                    defaultInstance2 = this.o;
                    if (defaultInstance2 == null) {
                        defaultInstance2 = DescriptorProtos$FileOptions.getDefaultInstance();
                    }
                } else {
                    defaultInstance2 = (DescriptorProtos$FileOptions) y4Var.d();
                }
                this.p = new y4(defaultInstance2, getParentForChildren(), isClean());
                this.o = null;
            }
            y4 y4Var2 = this.r;
            if (y4Var2 == null) {
                if (y4Var2 == null) {
                    defaultInstance = this.q;
                    if (defaultInstance == null) {
                        defaultInstance = DescriptorProtos$SourceCodeInfo.getDefaultInstance();
                    }
                } else {
                    defaultInstance = (DescriptorProtos$SourceCodeInfo) y4Var2.d();
                }
                this.r = new y4(defaultInstance, getParentForChildren(), isClean());
                this.q = null;
            }
        }
    }

    public final void l(DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto) {
        DescriptorProtos$SourceCodeInfo descriptorProtos$SourceCodeInfo;
        DescriptorProtos$FileOptions descriptorProtos$FileOptions;
        if (descriptorProtos$FileDescriptorProto == DescriptorProtos$FileDescriptorProto.getDefaultInstance()) {
            return;
        }
        if (descriptorProtos$FileDescriptorProto.hasName()) {
            this.a |= 1;
            this.b = descriptorProtos$FileDescriptorProto.name_;
            onChanged();
        }
        if (descriptorProtos$FileDescriptorProto.hasPackage()) {
            this.a |= 2;
            this.c = descriptorProtos$FileDescriptorProto.package_;
            onChanged();
        }
        if (!descriptorProtos$FileDescriptorProto.dependency_.isEmpty()) {
            if (this.d.isEmpty()) {
                this.d = descriptorProtos$FileDescriptorProto.dependency_;
                this.a &= -5;
            } else {
                if ((this.a & 4) == 0) {
                    this.d = new hq5(this.d);
                    this.a |= 4;
                }
                this.d.addAll(descriptorProtos$FileDescriptorProto.dependency_);
            }
            onChanged();
        }
        if (!descriptorProtos$FileDescriptorProto.publicDependency_.isEmpty()) {
            if (this.e.isEmpty()) {
                this.e = descriptorProtos$FileDescriptorProto.publicDependency_;
                this.a &= -9;
            } else {
                if ((this.a & 8) == 0) {
                    this.e = GeneratedMessageV3.mutableCopy(this.e);
                    this.a |= 8;
                }
                this.e.addAll(descriptorProtos$FileDescriptorProto.publicDependency_);
            }
            onChanged();
        }
        if (!descriptorProtos$FileDescriptorProto.weakDependency_.isEmpty()) {
            if (this.f.isEmpty()) {
                this.f = descriptorProtos$FileDescriptorProto.weakDependency_;
                this.a &= -17;
            } else {
                if ((this.a & 16) == 0) {
                    this.f = GeneratedMessageV3.mutableCopy(this.f);
                    this.a |= 16;
                }
                this.f.addAll(descriptorProtos$FileDescriptorProto.weakDependency_);
            }
            onChanged();
        }
        if (this.f865h == null) {
            if (!descriptorProtos$FileDescriptorProto.messageType_.isEmpty()) {
                if (this.g.isEmpty()) {
                    this.g = descriptorProtos$FileDescriptorProto.messageType_;
                    this.a &= -33;
                } else {
                    if ((this.a & 32) == 0) {
                        this.g = new ArrayList(this.g);
                        this.a |= 32;
                    }
                    this.g.addAll(descriptorProtos$FileDescriptorProto.messageType_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$FileDescriptorProto.messageType_.isEmpty()) {
            boolean zIsEmpty = this.f865h.b.isEmpty();
            t4 t4Var = this.f865h;
            if (zIsEmpty) {
                t4Var.a = null;
                this.f865h = null;
                this.g = descriptorProtos$FileDescriptorProto.messageType_;
                this.a &= -33;
                this.f865h = GeneratedMessageV3.alwaysUseFieldBuilders ? i() : null;
            } else {
                t4Var.a(descriptorProtos$FileDescriptorProto.messageType_);
            }
        }
        if (this.j == null) {
            if (!descriptorProtos$FileDescriptorProto.enumType_.isEmpty()) {
                if (this.f866i.isEmpty()) {
                    this.f866i = descriptorProtos$FileDescriptorProto.enumType_;
                    this.a &= -65;
                } else {
                    if ((this.a & 64) == 0) {
                        this.f866i = new ArrayList(this.f866i);
                        this.a |= 64;
                    }
                    this.f866i.addAll(descriptorProtos$FileDescriptorProto.enumType_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$FileDescriptorProto.enumType_.isEmpty()) {
            boolean zIsEmpty2 = this.j.b.isEmpty();
            t4 t4Var2 = this.j;
            if (zIsEmpty2) {
                t4Var2.a = null;
                this.j = null;
                this.f866i = descriptorProtos$FileDescriptorProto.enumType_;
                this.a &= -65;
                this.j = GeneratedMessageV3.alwaysUseFieldBuilders ? f() : null;
            } else {
                t4Var2.a(descriptorProtos$FileDescriptorProto.enumType_);
            }
        }
        if (this.l == null) {
            if (!descriptorProtos$FileDescriptorProto.service_.isEmpty()) {
                if (this.k.isEmpty()) {
                    this.k = descriptorProtos$FileDescriptorProto.service_;
                    this.a &= -129;
                } else {
                    if ((this.a & 128) == 0) {
                        this.k = new ArrayList(this.k);
                        this.a |= 128;
                    }
                    this.k.addAll(descriptorProtos$FileDescriptorProto.service_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$FileDescriptorProto.service_.isEmpty()) {
            boolean zIsEmpty3 = this.l.b.isEmpty();
            t4 t4Var3 = this.l;
            if (zIsEmpty3) {
                t4Var3.a = null;
                this.l = null;
                this.k = descriptorProtos$FileDescriptorProto.service_;
                this.a &= -129;
                this.l = GeneratedMessageV3.alwaysUseFieldBuilders ? j() : null;
            } else {
                t4Var3.a(descriptorProtos$FileDescriptorProto.service_);
            }
        }
        if (this.n == null) {
            if (!descriptorProtos$FileDescriptorProto.extension_.isEmpty()) {
                if (this.m.isEmpty()) {
                    this.m = descriptorProtos$FileDescriptorProto.extension_;
                    this.a &= -257;
                } else {
                    if ((this.a & 256) == 0) {
                        this.m = new ArrayList(this.m);
                        this.a |= 256;
                    }
                    this.m.addAll(descriptorProtos$FileDescriptorProto.extension_);
                }
                onChanged();
            }
        } else if (!descriptorProtos$FileDescriptorProto.extension_.isEmpty()) {
            boolean zIsEmpty4 = this.n.b.isEmpty();
            t4 t4Var4 = this.n;
            if (zIsEmpty4) {
                t4Var4.a = null;
                this.n = null;
                this.m = descriptorProtos$FileDescriptorProto.extension_;
                this.a &= -257;
                this.n = GeneratedMessageV3.alwaysUseFieldBuilders ? g() : null;
            } else {
                t4Var4.a(descriptorProtos$FileDescriptorProto.extension_);
            }
        }
        if (descriptorProtos$FileDescriptorProto.hasOptions()) {
            DescriptorProtos$FileOptions options = descriptorProtos$FileDescriptorProto.getOptions();
            y4 y4Var = this.p;
            if (y4Var == null) {
                if ((this.a & 512) == 0 || (descriptorProtos$FileOptions = this.o) == null || descriptorProtos$FileOptions == DescriptorProtos$FileOptions.getDefaultInstance()) {
                    this.o = options;
                } else {
                    o0 o0VarNewBuilder = DescriptorProtos$FileOptions.newBuilder(this.o);
                    o0VarNewBuilder.q(options);
                    this.o = o0VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var.f(options);
            }
            this.a |= 512;
        }
        if (descriptorProtos$FileDescriptorProto.hasSourceCodeInfo()) {
            DescriptorProtos$SourceCodeInfo sourceCodeInfo = descriptorProtos$FileDescriptorProto.getSourceCodeInfo();
            y4 y4Var2 = this.r;
            if (y4Var2 == null) {
                if ((this.a & 1024) == 0 || (descriptorProtos$SourceCodeInfo = this.q) == null || descriptorProtos$SourceCodeInfo == DescriptorProtos$SourceCodeInfo.getDefaultInstance()) {
                    this.q = sourceCodeInfo;
                } else {
                    e1 e1VarNewBuilder = DescriptorProtos$SourceCodeInfo.newBuilder(this.q);
                    e1VarNewBuilder.g(sourceCodeInfo);
                    this.q = e1VarNewBuilder.buildPartial();
                }
                onChanged();
            } else {
                y4Var2.f(sourceCodeInfo);
            }
            this.a |= 1024;
        }
        if (descriptorProtos$FileDescriptorProto.hasSyntax()) {
            this.a |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
            this.s = descriptorProtos$FileDescriptorProto.syntax_;
            onChanged();
        }
        onChanged();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final void m(j jVar, a2 a2Var) throws Throwable {
        DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto = null;
        try {
            try {
                DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto2 = (DescriptorProtos$FileDescriptorProto) DescriptorProtos$FileDescriptorProto.PARSER.parsePartialFrom(jVar, a2Var);
                if (descriptorProtos$FileDescriptorProto2 != null) {
                    l(descriptorProtos$FileDescriptorProto2);
                }
            } catch (InvalidProtocolBufferException e) {
                DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProto3 = (DescriptorProtos$FileDescriptorProto) e.getUnfinishedMessage();
                try {
                    throw e.unwrapIOException();
                } catch (Throwable th) {
                    th = th;
                    descriptorProtos$FileDescriptorProto = descriptorProtos$FileDescriptorProto3;
                    if (descriptorProtos$FileDescriptorProto != null) {
                        l(descriptorProtos$FileDescriptorProto);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (descriptorProtos$FileDescriptorProto != null) {
                l(descriptorProtos$FileDescriptorProto);
            }
            throw th;
        }
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$FileDescriptorProto) {
            l((DescriptorProtos$FileDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final AbstractMessage.Builder mergeUnknownFields(k5 k5Var) {
        return (m0) mergeUnknownFields(k5Var);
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
        return DescriptorProtos$FileDescriptorProto.getDefaultInstance();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final a mo379clone() {
        return (m0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeUnknownFields(k5 k5Var) {
        return (m0) mergeUnknownFields(k5Var);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final Message.Builder mo379clone() {
        return (m0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    /* JADX INFO: renamed from: clone */
    public final MessageLite.Builder mo379clone() {
        return (m0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder
    /* JADX INFO: renamed from: clone */
    public final Object mo379clone() {
        return (m0) mo379clone();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ a mergeFrom(j jVar, a2 a2Var) throws Throwable {
        m(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ Message.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        m(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final MessageLite build() {
        DescriptorProtos$FileDescriptorProto descriptorProtos$FileDescriptorProtoBuildPartial = buildPartial();
        if (descriptorProtos$FileDescriptorProtoBuildPartial.isInitialized()) {
            return descriptorProtos$FileDescriptorProtoBuildPartial;
        }
        throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtos$FileDescriptorProtoBuildPartial);
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        m(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public final /* bridge */ /* synthetic */ AbstractMessage.Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
        m(jVar, a2Var);
        return this;
    }

    @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
    public final Message.Builder mergeFrom(Message message) {
        if (message instanceof DescriptorProtos$FileDescriptorProto) {
            l((DescriptorProtos$FileDescriptorProto) message);
            return this;
        }
        super.mergeFrom(message);
        return this;
    }
}
