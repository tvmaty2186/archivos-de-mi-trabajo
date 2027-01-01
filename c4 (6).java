package com.explorestack.protobuf;

import defpackage.my5;
import defpackage.u56;
import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c4 {
    public static AbstractMap.SimpleImmutableEntry a(j jVar, a2 a2Var, a4 a4Var) {
        Object objB = a4Var.b;
        WireFormat$FieldType wireFormat$FieldType = a4Var.c;
        WireFormat$FieldType wireFormat$FieldType2 = a4Var.a;
        Object objB2 = a4Var.d;
        while (true) {
            int iF = jVar.F();
            if (iF == 0) {
                break;
            }
            if (iF == (wireFormat$FieldType2.getWireType() | 8)) {
                objB = b(jVar, a2Var, wireFormat$FieldType2, objB);
            } else if (iF == (wireFormat$FieldType.getWireType() | 16)) {
                objB2 = b(jVar, a2Var, wireFormat$FieldType, objB2);
            } else if (!jVar.I(iF)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(objB, objB2);
    }

    public static Object b(j jVar, a2 a2Var, WireFormat$FieldType wireFormat$FieldType, Object obj) {
        int i2 = u56.a[wireFormat$FieldType.ordinal()];
        if (i2 == 1) {
            MessageLite.Builder builder = ((MessageLite) obj).toBuilder();
            jVar.w(builder, a2Var);
            return builder.buildPartial();
        }
        if (i2 == 2) {
            return Integer.valueOf(jVar.o());
        }
        if (i2 != 3) {
            l2 l2Var = l2.d;
            return p5.a(jVar, wireFormat$FieldType, WireFormat$Utf8Validation.STRICT);
        }
        my5.h("Groups are not allowed in maps.");
        return null;
    }
}
