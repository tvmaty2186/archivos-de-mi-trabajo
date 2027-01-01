package com.google.protobuf;

import defpackage.fy;
import defpackage.hb8;
import defpackage.iwb;
import defpackage.j2b;
import defpackage.mh3;
import defpackage.o69;
import defpackage.sp5;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 implements o69 {
    public final MessageLite a;
    public final k2 b;
    public final boolean c;
    public final mh3 d;

    public n1(k2 k2Var, mh3 mh3Var, MessageLite messageLite) {
        this.b = k2Var;
        ((h0) mh3Var).getClass();
        this.c = messageLite instanceof GeneratedMessageLite.ExtendableMessage;
        this.d = mh3Var;
        this.a = messageLite;
    }

    public static n1 k(k2 k2Var, mh3 mh3Var, MessageLite messageLite) {
        return new n1(k2Var, mh3Var, messageLite);
    }

    @Override // defpackage.o69
    public final void a(Object obj, Object obj2) {
        z1.l(this.b, obj, obj2);
        if (this.c) {
            mh3 mh3Var = this.d;
            q0 q0VarC = mh3Var.c(obj2);
            if (q0VarC.k()) {
                return;
            }
            mh3Var.d(obj).p(q0VarC);
        }
    }

    @Override // defpackage.o69
    public final void b(Object obj) {
        ((l2) this.b).getClass();
        ((GeneratedMessageLite) obj).unknownFields.makeImmutable();
        this.d.f(obj);
    }

    @Override // defpackage.o69
    public final Object c() {
        MessageLite messageLite = this.a;
        return messageLite instanceof GeneratedMessageLite ? ((GeneratedMessageLite) messageLite).newMutableInstance() : messageLite.newBuilderForType().buildPartial();
    }

    @Override // defpackage.o69
    public final boolean d(Object obj) {
        ((h0) this.d).getClass();
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions.l();
    }

    @Override // defpackage.o69
    public final void e(MessageLite messageLite, iwb iwbVar) throws IOException {
        ((h0) this.d).getClass();
        Iterator itN = ((GeneratedMessageLite.ExtendableMessage) messageLite).extensions.n();
        while (itN.hasNext()) {
            Map.Entry entry = (Map.Entry) itN.next();
            FieldSet$FieldDescriptorLite fieldSet$FieldDescriptorLite = (FieldSet$FieldDescriptorLite) entry.getKey();
            if (fieldSet$FieldDescriptorLite.getLiteJavaType() != WireFormat.JavaType.MESSAGE || fieldSet$FieldDescriptorLite.isRepeated() || fieldSet$FieldDescriptorLite.isPacked()) {
                j2b.h("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof sp5) {
                ((z) iwbVar).h(fieldSet$FieldDescriptorLite.getNumber(), ((LazyField) ((sp5) entry).a.getValue()).toByteString());
            } else {
                ((z) iwbVar).h(fieldSet$FieldDescriptorLite.getNumber(), entry.getValue());
            }
        }
        ((l2) this.b).getClass();
        ((GeneratedMessageLite) messageLite).unknownFields.writeAsMessageSetTo(iwbVar);
    }

    @Override // defpackage.o69
    public final int f(AbstractMessageLite abstractMessageLite) {
        ((l2) this.b).getClass();
        int serializedSizeAsMessageSet = ((GeneratedMessageLite) abstractMessageLite).unknownFields.getSerializedSizeAsMessageSet();
        if (!this.c) {
            return serializedSizeAsMessageSet;
        }
        ((h0) this.d).getClass();
        return ((GeneratedMessageLite.ExtendableMessage) abstractMessageLite).extensions.h() + serializedSizeAsMessageSet;
    }

    @Override // defpackage.o69
    public final int g(GeneratedMessageLite generatedMessageLite) {
        ((l2) this.b).getClass();
        int iHashCode = generatedMessageLite.unknownFields.hashCode();
        if (!this.c) {
            return iHashCode;
        }
        ((h0) this.d).getClass();
        return ((GeneratedMessageLite.ExtendableMessage) generatedMessageLite).extensions.a.hashCode() + (iHashCode * 53);
    }

    @Override // defpackage.o69
    public final void h(Object obj, s sVar, ExtensionRegistryLite extensionRegistryLite) {
        k2 k2Var = this.b;
        UnknownFieldSetLite unknownFieldSetLiteA = k2Var.a(obj);
        mh3 mh3Var = this.d;
        ((h0) mh3Var).getClass();
        q0 q0VarEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
        while (sVar.b() != Integer.MAX_VALUE) {
            try {
                n1 n1Var = this;
                s sVar2 = sVar;
                ExtensionRegistryLite extensionRegistryLite2 = extensionRegistryLite;
                if (!n1Var.l(sVar2, extensionRegistryLite2, mh3Var, q0VarEnsureExtensionsAreMutable, k2Var, unknownFieldSetLiteA)) {
                    break;
                }
                this = n1Var;
                sVar = sVar2;
                extensionRegistryLite = extensionRegistryLite2;
            } finally {
                ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLiteA;
            }
        }
    }

    @Override // defpackage.o69
    public final boolean i(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
        l2 l2Var = (l2) this.b;
        l2Var.getClass();
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        l2Var.getClass();
        if (!unknownFieldSetLite.equals(generatedMessageLite2.unknownFields)) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        h0 h0Var = (h0) this.d;
        h0Var.getClass();
        q0 q0Var = ((GeneratedMessageLite.ExtendableMessage) generatedMessageLite).extensions;
        h0Var.getClass();
        return q0Var.equals(((GeneratedMessageLite.ExtendableMessage) generatedMessageLite2).extensions);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5 A[EDGE_INSN: B:48:0x00d5->B:36:0x00d5 BREAK  A[LOOP:1: B:18:0x0076->B:26:0x00a7], SYNTHETIC] */
    @Override // defpackage.o69
    public final void j(Object obj, byte[] bArr, int i2, int i3, fy fyVar) throws InvalidProtocolBufferException {
        n1 n1Var = this;
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = generatedMessageLite.unknownFields;
        if (unknownFieldSetLiteNewInstance == UnknownFieldSetLite.getDefaultInstance()) {
            unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
            generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        }
        UnknownFieldSetLite unknownFieldSetLite = unknownFieldSetLiteNewInstance;
        q0 q0VarEnsureExtensionsAreMutable = ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
        int iW = i2;
        GeneratedMessageLite.GeneratedExtension generatedExtension = null;
        while (iW < i3) {
            GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = generatedExtension;
            int iR = f.r(bArr, iW, fyVar);
            int i4 = fyVar.a;
            ExtensionRegistryLite extensionRegistryLite = fyVar.d;
            int i5 = WireFormat.MESSAGE_SET_ITEM_TAG;
            MessageLite messageLite = n1Var.a;
            mh3 mh3Var = n1Var.d;
            int i6 = 2;
            if (i4 == i5) {
                int i7 = 0;
                ByteString byteString = null;
                while (iR < i3) {
                    iR = f.r(bArr, iR, fyVar);
                    int i8 = fyVar.a;
                    int tagFieldNumber = WireFormat.getTagFieldNumber(i8);
                    int tagWireType = WireFormat.getTagWireType(i8);
                    if (tagFieldNumber != i6) {
                        if (tagFieldNumber == 3) {
                            if (generatedExtensionFindLiteExtensionByNumber != null) {
                                iR = f.e(hb8.c.a(generatedExtensionFindLiteExtensionByNumber.getMessageDefaultInstance().getClass()), bArr, iR, i3, fyVar);
                                q0VarEnsureExtensionsAreMutable.r(generatedExtensionFindLiteExtensionByNumber.descriptor, fyVar.c);
                            } else if (tagWireType == 2) {
                                iR = f.a(bArr, iR, fyVar);
                                byteString = (ByteString) fyVar.c;
                            } else if (i8 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                                break;
                            } else {
                                iR = f.w(i8, bArr, iR, i3, fyVar);
                            }
                        } else {
                            if (i8 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                                break;
                                break;
                            }
                            iR = f.w(i8, bArr, iR, i3, fyVar);
                        }
                    } else if (tagWireType == 0) {
                        iR = f.r(bArr, iR, fyVar);
                        i7 = fyVar.a;
                        ((h0) mh3Var).getClass();
                        generatedExtensionFindLiteExtensionByNumber = extensionRegistryLite.findLiteExtensionByNumber(messageLite, i7);
                    } else {
                        if (i8 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                            break;
                            break;
                        }
                        iR = f.w(i8, bArr, iR, i3, fyVar);
                    }
                    i6 = 2;
                }
                if (byteString != null) {
                    unknownFieldSetLite.storeField(WireFormat.makeTag(i7, 2), byteString);
                }
                n1Var = this;
                iW = iR;
            } else if (WireFormat.getTagWireType(i4) == 2) {
                int tagFieldNumber2 = WireFormat.getTagFieldNumber(i4);
                ((h0) mh3Var).getClass();
                generatedExtensionFindLiteExtensionByNumber = extensionRegistryLite.findLiteExtensionByNumber(messageLite, tagFieldNumber2);
                if (generatedExtensionFindLiteExtensionByNumber != null) {
                    iW = f.e(hb8.c.a(generatedExtensionFindLiteExtensionByNumber.getMessageDefaultInstance().getClass()), bArr, iR, i3, fyVar);
                    q0VarEnsureExtensionsAreMutable.r(generatedExtensionFindLiteExtensionByNumber.descriptor, fyVar.c);
                } else {
                    iW = f.p(i4, bArr, iR, i3, unknownFieldSetLite, fyVar);
                }
            } else {
                iW = f.w(i4, bArr, iR, i3, fyVar);
            }
            generatedExtension = generatedExtensionFindLiteExtensionByNumber;
        }
        if (iW != i3) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public final boolean l(s sVar, ExtensionRegistryLite extensionRegistryLite, mh3 mh3Var, q0 q0Var, k2 k2Var, UnknownFieldSetLite unknownFieldSetLite) throws IOException {
        int i2 = sVar.b;
        int i3 = WireFormat.MESSAGE_SET_ITEM_TAG;
        MessageLite messageLite = this.a;
        if (i2 != i3) {
            if (WireFormat.getTagWireType(i2) != 2) {
                return sVar.X();
            }
            int tagFieldNumber = WireFormat.getTagFieldNumber(i2);
            ((h0) mh3Var).getClass();
            GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber = extensionRegistryLite.findLiteExtensionByNumber(messageLite, tagFieldNumber);
            if (generatedExtensionFindLiteExtensionByNumber == null) {
                return k2Var.b(unknownFieldSetLite, sVar, 0);
            }
            q0Var.r(generatedExtensionFindLiteExtensionByNumber.descriptor, sVar.C(generatedExtensionFindLiteExtensionByNumber.getMessageDefaultInstance().getClass(), extensionRegistryLite));
            return true;
        }
        GeneratedMessageLite.GeneratedExtension generatedExtensionFindLiteExtensionByNumber2 = null;
        ByteString byteStringJ = null;
        int iR = 0;
        while (sVar.b() != Integer.MAX_VALUE) {
            int i4 = sVar.b;
            if (i4 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                iR = sVar.R();
                ((h0) mh3Var).getClass();
                generatedExtensionFindLiteExtensionByNumber2 = extensionRegistryLite.findLiteExtensionByNumber(messageLite, iR);
            } else if (i4 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (generatedExtensionFindLiteExtensionByNumber2 != null) {
                    ((h0) mh3Var).getClass();
                    q0Var.r(generatedExtensionFindLiteExtensionByNumber2.descriptor, sVar.C(generatedExtensionFindLiteExtensionByNumber2.getMessageDefaultInstance().getClass(), extensionRegistryLite));
                } else {
                    byteStringJ = sVar.j();
                }
            } else if (!sVar.X()) {
                break;
            }
        }
        if (sVar.b != WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (byteStringJ != null) {
            if (generatedExtensionFindLiteExtensionByNumber2 != null) {
                ((h0) mh3Var).getClass();
                MessageLite.Builder builderNewBuilderForType = generatedExtensionFindLiteExtensionByNumber2.getMessageDefaultInstance().newBuilderForType();
                CodedInputStream codedInputStreamNewCodedInput = byteStringJ.newCodedInput();
                builderNewBuilderForType.mergeFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
                q0Var.r(generatedExtensionFindLiteExtensionByNumber2.descriptor, builderNewBuilderForType.buildPartial());
                codedInputStreamNewCodedInput.checkLastTagWas(0);
                return true;
            }
            ((l2) k2Var).getClass();
            unknownFieldSetLite.storeField(WireFormat.makeTag(iR, 2), byteStringJ);
        }
        return true;
    }
}
