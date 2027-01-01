package com.explorestack.protobuf;

import defpackage.eub;
import defpackage.my5;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p5 {
    public static Object a(j jVar, WireFormat$FieldType wireFormat$FieldType, WireFormat$Utf8Validation wireFormat$Utf8Validation) {
        switch (eub.a[wireFormat$FieldType.ordinal()]) {
            case 1:
                return Double.valueOf(jVar.n());
            case 2:
                return Float.valueOf(jVar.r());
            case 3:
                return Long.valueOf(jVar.u());
            case 4:
                return Long.valueOf(jVar.H());
            case 5:
                return Integer.valueOf(jVar.t());
            case 6:
                return Long.valueOf(jVar.q());
            case 7:
                return Integer.valueOf(jVar.p());
            case 8:
                return Boolean.valueOf(jVar.l());
            case 9:
                return jVar.m();
            case 10:
                return Integer.valueOf(jVar.G());
            case 11:
                return Integer.valueOf(jVar.z());
            case 12:
                return Long.valueOf(jVar.A());
            case 13:
                return Integer.valueOf(jVar.B());
            case 14:
                return Long.valueOf(jVar.C());
            case 15:
                return wireFormat$Utf8Validation.readString(jVar);
            case 16:
                zg0.p("readPrimitiveField() cannot handle nested groups.");
                return null;
            case 17:
                zg0.p("readPrimitiveField() cannot handle embedded messages.");
                return null;
            case 18:
                zg0.p("readPrimitiveField() cannot handle enums.");
                return null;
            default:
                my5.h("There is no way to get here, but the compiler thinks otherwise.");
                return null;
        }
    }
}
