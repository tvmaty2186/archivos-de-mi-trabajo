package com.google.protobuf;

import defpackage.hb8;
import defpackage.iwb;
import defpackage.j2b;
import defpackage.mh3;
import defpackage.o69;
import defpackage.x7c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends mh3 {
    @Override // defpackage.mh3
    public final int a(Map.Entry entry) {
        return ((v0) entry.getKey()).b;
    }

    @Override // defpackage.mh3
    public final GeneratedMessageLite.GeneratedExtension b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i2) {
        return extensionRegistryLite.findLiteExtensionByNumber(messageLite, i2);
    }

    @Override // defpackage.mh3
    public final q0 c(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // defpackage.mh3
    public final q0 d(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
    }

    @Override // defpackage.mh3
    public final boolean e(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // defpackage.mh3
    public final void f(Object obj) {
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions.o();
    }

    @Override // defpackage.mh3
    public final Object g(Object obj, s sVar, GeneratedMessageLite.GeneratedExtension generatedExtension, ExtensionRegistryLite extensionRegistryLite, q0 q0Var, Object obj2, k2 k2Var) throws IOException {
        Object objG;
        ArrayList arrayList;
        int number = generatedExtension.getNumber();
        v0 v0Var = generatedExtension.descriptor;
        Object objValueOf = null;
        if (v0Var.d && v0Var.e) {
            switch (g0.a[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    sVar.m(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    sVar.v(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    sVar.A(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    sVar.U(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    sVar.y(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    sVar.t(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    sVar.r(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    sVar.i(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    sVar.S(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    sVar.F(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    sVar.H(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    sVar.J(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    sVar.L(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    sVar.o(arrayList);
                    obj2 = z1.j(obj, number, arrayList, generatedExtension.descriptor.a, obj2, k2Var);
                    break;
                default:
                    x7c.j(generatedExtension.descriptor.c, "Type cannot be packed: ");
                    return null;
            }
            q0Var.r(generatedExtension.descriptor, arrayList);
            return obj2;
        }
        if (generatedExtension.getLiteType() != WireFormat.FieldType.ENUM) {
            switch (g0.a[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(sVar.l());
                    break;
                case 2:
                    objValueOf = Float.valueOf(sVar.u());
                    break;
                case 3:
                    objValueOf = Long.valueOf(sVar.z());
                    break;
                case 4:
                    objValueOf = Long.valueOf(sVar.T());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(sVar.x());
                    break;
                case 6:
                    objValueOf = Long.valueOf(sVar.s());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(sVar.q());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(sVar.h());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(sVar.R());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(sVar.E());
                    break;
                case 11:
                    objValueOf = Long.valueOf(sVar.G());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(sVar.I());
                    break;
                case 13:
                    objValueOf = Long.valueOf(sVar.K());
                    break;
                case 14:
                    j2b.h("Shouldn't reach here.");
                    return null;
                case 15:
                    objValueOf = sVar.j();
                    break;
                case 16:
                    objValueOf = sVar.M();
                    break;
                case 17:
                    if (!generatedExtension.isRepeated()) {
                        Object objG2 = q0Var.g(generatedExtension.descriptor);
                        if (objG2 instanceof GeneratedMessageLite) {
                            hb8 hb8Var = hb8.c;
                            hb8Var.getClass();
                            o69 o69VarA = hb8Var.a(objG2.getClass());
                            if (!((GeneratedMessageLite) objG2).isMutable()) {
                                Object objC = o69VarA.c();
                                o69VarA.a(objC, objG2);
                                q0Var.r(generatedExtension.descriptor, objC);
                                objG2 = objC;
                            }
                            sVar.d(objG2, o69VarA, extensionRegistryLite);
                            return obj2;
                        }
                    }
                    Class<?> cls = generatedExtension.getMessageDefaultInstance().getClass();
                    sVar.W(3);
                    o69 o69VarA2 = hb8.c.a(cls);
                    objValueOf = o69VarA2.c();
                    sVar.e(objValueOf, o69VarA2, extensionRegistryLite);
                    o69VarA2.b(objValueOf);
                    break;
                case 18:
                    if (!generatedExtension.isRepeated()) {
                        Object objG3 = q0Var.g(generatedExtension.descriptor);
                        if (objG3 instanceof GeneratedMessageLite) {
                            hb8 hb8Var2 = hb8.c;
                            hb8Var2.getClass();
                            o69 o69VarA3 = hb8Var2.a(objG3.getClass());
                            if (!((GeneratedMessageLite) objG3).isMutable()) {
                                Object objC2 = o69VarA3.c();
                                o69VarA3.a(objC2, objG3);
                                q0Var.r(generatedExtension.descriptor, objC2);
                                objG3 = objC2;
                            }
                            sVar.f(objG3, o69VarA3, extensionRegistryLite);
                            return obj2;
                        }
                    }
                    objValueOf = sVar.C(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                    break;
            }
        } else {
            int iX = sVar.x();
            if (generatedExtension.descriptor.a.findValueByNumber(iX) == null) {
                return z1.n(obj, number, iX, obj2, k2Var);
            }
            objValueOf = Integer.valueOf(iX);
        }
        if (generatedExtension.isRepeated()) {
            q0Var.a(generatedExtension.descriptor, objValueOf);
            return obj2;
        }
        int i2 = g0.a[generatedExtension.getLiteType().ordinal()];
        if ((i2 == 17 || i2 == 18) && (objG = q0Var.g(generatedExtension.descriptor)) != null) {
            objValueOf = Internal.mergeMessage(objG, objValueOf);
        }
        q0Var.r(generatedExtension.descriptor, objValueOf);
        return obj2;
    }

    @Override // defpackage.mh3
    public final void h(iwb iwbVar, Map.Entry entry) throws IOException {
        v0 v0Var = (v0) entry.getKey();
        boolean z = v0Var.d;
        WireFormat.FieldType fieldType = v0Var.c;
        boolean z2 = v0Var.e;
        int i2 = v0Var.b;
        if (z) {
            switch (g0.a[fieldType.ordinal()]) {
                case 1:
                    z1.q(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 2:
                    z1.u(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 3:
                    z1.x(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 4:
                    z1.F(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 5:
                    z1.w(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 6:
                    z1.t(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 7:
                    z1.s(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 8:
                    z1.o(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 9:
                    z1.E(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 10:
                    z1.z(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 11:
                    z1.A(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 12:
                    z1.B(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 13:
                    z1.C(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 14:
                    z1.w(i2, (List) entry.getValue(), iwbVar, z2);
                    break;
                case 15:
                    z1.p(i2, (List) entry.getValue(), iwbVar);
                    break;
                case 16:
                    z1.D(i2, (List) entry.getValue(), iwbVar);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        z1.v(i2, (List) entry.getValue(), iwbVar, hb8.c.a(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        z1.y(i2, (List) entry.getValue(), iwbVar, hb8.c.a(list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (g0.a[fieldType.ordinal()]) {
            case 1:
                ((z) iwbVar).a.writeDouble(i2, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                ((z) iwbVar).a.writeFloat(i2, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                ((z) iwbVar).f(i2, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((z) iwbVar).a.writeUInt64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                ((z) iwbVar).e(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                ((z) iwbVar).c(i2, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                ((z) iwbVar).b(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((z) iwbVar).a.writeBool(i2, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((z) iwbVar).a.writeUInt32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((z) iwbVar).a.writeSFixed32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((z) iwbVar).a.writeSFixed64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                ((z) iwbVar).a.writeSInt32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((z) iwbVar).a.writeSInt64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                ((z) iwbVar).e(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((z) iwbVar).a(i2, (ByteString) entry.getValue());
                break;
            case 16:
                ((z) iwbVar).a.writeString(i2, (String) entry.getValue());
                break;
            case 17:
                ((z) iwbVar).d(i2, entry.getValue(), hb8.c.a(entry.getValue().getClass()));
                break;
            case 18:
                ((z) iwbVar).g(i2, entry.getValue(), hb8.c.a(entry.getValue().getClass()));
                break;
        }
    }
}
