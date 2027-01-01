package com.explorestack.protobuf;

import defpackage.du4;
import defpackage.js1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i4 {
    public static String a(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static void b(MessageOrBuilder messageOrBuilder, String str, ArrayList arrayList) {
        for (Descriptors.FieldDescriptor fieldDescriptor : messageOrBuilder.getDescriptorForType().getFields()) {
            if (fieldDescriptor.isRequired() && !messageOrBuilder.hasField(fieldDescriptor)) {
                StringBuilder sbN = js1.n(str);
                sbN.append(fieldDescriptor.getName());
                arrayList.add(sbN.toString());
            }
        }
        for (Map.Entry<Descriptors.FieldDescriptor, Object> entry : messageOrBuilder.getAllFields().entrySet()) {
            Descriptors.FieldDescriptor key = entry.getKey();
            Object value = entry.getValue();
            if (key.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (key.isRepeated()) {
                    Iterator it = ((List) value).iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        b((MessageOrBuilder) it.next(), e(str, key, i2), arrayList);
                        i2++;
                    }
                } else if (messageOrBuilder.hasField(key)) {
                    b((MessageOrBuilder) value, e(str, key, -1), arrayList);
                }
            }
        }
    }

    public static int c(AbstractMessage abstractMessage, Map map) {
        boolean messageSetWireFormat = abstractMessage.getDescriptorForType().getOptions().getMessageSetWireFormat();
        int iO = 0;
        for (Map.Entry entry : map.entrySet()) {
            Descriptors.FieldDescriptor fieldDescriptor = (Descriptors.FieldDescriptor) entry.getKey();
            Object value = entry.getValue();
            iO = ((messageSetWireFormat && fieldDescriptor.isExtension() && fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && !fieldDescriptor.isRepeated()) ? n.o(3, (Message) value) + n.u(2, fieldDescriptor.getNumber()) + (n.t(1) * 2) : l2.i(fieldDescriptor, value)) + iO;
        }
        k5 unknownFields = abstractMessage.getUnknownFields();
        return (messageSetWireFormat ? unknownFields.a() : unknownFields.getSerializedSize()) + iO;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(j jVar, i5 i5Var, a2 a2Var, Descriptors.Descriptor descriptor, h4 h4Var, int i2) {
        Object[] objArr;
        Object objC;
        int i3 = 0;
        Descriptors.FieldDescriptor fieldDescriptorFindFieldByNumber = null;
        ByteString byteStringM = null;
        fieldDescriptorFindFieldByNumber = null;
        fieldDescriptorFindFieldByNumber = null;
        if (!descriptor.getOptions().getMessageSetWireFormat() || i2 != 11) {
            int i4 = i2 & 7;
            int i5 = i2 >>> 3;
            if (descriptor.isExtensionNumber(i5)) {
                if (a2Var instanceof z1) {
                    h4Var.a((z1) a2Var, descriptor, i5);
                }
            } else if (h4Var.d() == MessageReflection$MergeTarget$ContainerType.MESSAGE) {
                fieldDescriptorFindFieldByNumber = descriptor.findFieldByNumber(i5);
            }
            if (fieldDescriptorFindFieldByNumber == null) {
                objArr = false;
                i3 = 1;
            } else {
                WireFormat$FieldType liteType = fieldDescriptorFindFieldByNumber.getLiteType();
                l2 l2Var = l2.d;
                if (i4 == liteType.getWireType()) {
                    objArr = false;
                } else if (fieldDescriptorFindFieldByNumber.isPackable()) {
                    fieldDescriptorFindFieldByNumber.getLiteType();
                    if (i4 == 2) {
                        objArr = true;
                    } else {
                        objArr = false;
                        i3 = 1;
                    }
                } else {
                    objArr = false;
                    i3 = 1;
                }
            }
            if (i3 != 0) {
                return i5Var != null ? i5Var.e(i2, jVar) : jVar.I(i2);
            }
            if (objArr == true) {
                int iK = jVar.k(jVar.x());
                if (fieldDescriptorFindFieldByNumber.getLiteType() == WireFormat$FieldType.ENUM) {
                    while (jVar.d() > 0) {
                        int iO = jVar.o();
                        if (fieldDescriptorFindFieldByNumber.getFile().supportsUnknownEnumValue()) {
                            h4Var.addRepeatedField(fieldDescriptorFindFieldByNumber, fieldDescriptorFindFieldByNumber.m385getEnumType().findValueByNumberCreatingIfUnknown(iO));
                        } else {
                            Descriptors.EnumValueDescriptor enumValueDescriptorM384findValueByNumber = fieldDescriptorFindFieldByNumber.m385getEnumType().m384findValueByNumber(iO);
                            if (enumValueDescriptorM384findValueByNumber != null) {
                                h4Var.addRepeatedField(fieldDescriptorFindFieldByNumber, enumValueDescriptorM384findValueByNumber);
                            } else if (i5Var != null) {
                                i5Var.k(i5, iO);
                            }
                        }
                    }
                } else {
                    while (jVar.d() > 0) {
                        h4Var.addRepeatedField(fieldDescriptorFindFieldByNumber, p5.a(jVar, fieldDescriptorFindFieldByNumber.getLiteType(), h4Var.h(fieldDescriptorFindFieldByNumber)));
                    }
                }
                jVar.j(iK);
                return true;
            }
            int i6 = e4.a[fieldDescriptorFindFieldByNumber.getType().ordinal()];
            if (i6 == 1) {
                objC = h4Var.c(jVar, a2Var, fieldDescriptorFindFieldByNumber);
            } else if (i6 == 2) {
                objC = h4Var.e(jVar, a2Var, fieldDescriptorFindFieldByNumber);
            } else if (i6 != 3) {
                objC = p5.a(jVar, fieldDescriptorFindFieldByNumber.getLiteType(), h4Var.h(fieldDescriptorFindFieldByNumber));
            } else {
                int iO2 = jVar.o();
                if (fieldDescriptorFindFieldByNumber.getFile().supportsUnknownEnumValue()) {
                    objC = fieldDescriptorFindFieldByNumber.m385getEnumType().findValueByNumberCreatingIfUnknown(iO2);
                } else {
                    Descriptors.EnumValueDescriptor enumValueDescriptorM384findValueByNumber2 = fieldDescriptorFindFieldByNumber.m385getEnumType().m384findValueByNumber(iO2);
                    if (enumValueDescriptorM384findValueByNumber2 != null) {
                        objC = enumValueDescriptorM384findValueByNumber2;
                    } else if (i5Var != null) {
                        i5Var.k(i5, iO2);
                    }
                }
            }
            if (fieldDescriptorFindFieldByNumber.isRepeated()) {
                h4Var.addRepeatedField(fieldDescriptorFindFieldByNumber, objC);
                return true;
            }
            h4Var.setField(fieldDescriptorFindFieldByNumber, objC);
            return true;
        }
        while (true) {
            int iF = jVar.F();
            if (iF == 0) {
                break;
            }
            if (iF == 16) {
                int iG = jVar.G();
                if (iG != 0 && (a2Var instanceof z1)) {
                    h4Var.a((z1) a2Var, descriptor, iG);
                }
                i3 = iG;
            } else if (iF == 26) {
                byteStringM = jVar.m();
            } else if (!jVar.I(iF)) {
                break;
            }
        }
        jVar.a(12);
        if (byteStringM != null && i3 != 0 && i5Var != null) {
            du4 du4Var = new du4();
            j5 j5Var = new j5();
            du4Var.a = j5Var;
            if (j5Var.d == null) {
                j5Var.d = new ArrayList();
            }
            ((j5) du4Var.a).d.add(byteStringM);
            i5Var.d(i3, du4Var.o());
            return true;
        }
        return true;
    }

    public static String e(String str, Descriptors.FieldDescriptor fieldDescriptor, int i2) {
        StringBuilder sb = new StringBuilder(str);
        if (fieldDescriptor.isExtension()) {
            sb.append('(');
            sb.append(fieldDescriptor.getFullName());
            sb.append(')');
        } else {
            sb.append(fieldDescriptor.getName());
        }
        if (i2 != -1) {
            sb.append('[');
            sb.append(i2);
            sb.append(']');
        }
        sb.append('.');
        return sb.toString();
    }

    public static void f(AbstractMessage abstractMessage, Map map, n nVar) {
        boolean messageSetWireFormat = abstractMessage.getDescriptorForType().getOptions().getMessageSetWireFormat();
        for (Map.Entry entry : map.entrySet()) {
            Descriptors.FieldDescriptor fieldDescriptor = (Descriptors.FieldDescriptor) entry.getKey();
            Object value = entry.getValue();
            if (messageSetWireFormat && fieldDescriptor.isExtension() && fieldDescriptor.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && !fieldDescriptor.isRepeated()) {
                nVar.P(fieldDescriptor.getNumber(), (Message) value);
            } else {
                l2.C(fieldDescriptor, value, nVar);
            }
        }
        k5 unknownFields = abstractMessage.getUnknownFields();
        if (messageSetWireFormat) {
            unknownFields.c(nVar);
        } else {
            unknownFields.writeTo(nVar);
        }
    }
}
