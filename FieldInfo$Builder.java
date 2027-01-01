package com.google.protobuf;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.jf7;
import defpackage.wk3;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class FieldInfo$Builder {
    private java.lang.reflect.Field cachedSizeField;
    private boolean enforceUtf8;
    private Internal.EnumVerifier enumVerifier;
    private java.lang.reflect.Field field;
    private int fieldNumber;
    private Object mapDefaultEntry;
    private jf7 oneof;
    private Class<?> oneofStoredType;
    private java.lang.reflect.Field presenceField;
    private int presenceMask;
    private boolean required;
    private FieldType type;

    public /* synthetic */ FieldInfo$Builder(wk3 wk3Var) {
        this();
    }

    public n0 build() {
        Object obj = this.mapDefaultEntry;
        if (obj != null) {
            java.lang.reflect.Field field = this.field;
            int i2 = this.fieldNumber;
            Internal.EnumVerifier enumVerifier = this.enumVerifier;
            Internal.checkNotNull(obj, "mapDefaultEntry");
            n0.a(i2);
            Internal.checkNotNull(field, "field");
            return new n0(field, i2, FieldType.MAP, null, 0, false, true, obj, enumVerifier, null);
        }
        java.lang.reflect.Field field2 = this.presenceField;
        if (field2 != null) {
            boolean z = this.required;
            java.lang.reflect.Field field3 = this.field;
            int i3 = this.fieldNumber;
            if (z) {
                FieldType fieldType = this.type;
                int i4 = this.presenceMask;
                boolean z2 = this.enforceUtf8;
                Internal.EnumVerifier enumVerifier2 = this.enumVerifier;
                n0.a(i3);
                Internal.checkNotNull(field3, "field");
                Internal.checkNotNull(fieldType, "fieldType");
                Internal.checkNotNull(field2, "presenceField");
                if (i4 != 0 && ((i4 - 1) & i4) == 0) {
                    return new n0(field3, i3, fieldType, field2, i4, true, z2, null, enumVerifier2, null);
                }
                zg0.p(dv9.h("presenceMask must have exactly one bit set: ", i4));
                return null;
            }
            FieldType fieldType2 = this.type;
            int i5 = this.presenceMask;
            boolean z3 = this.enforceUtf8;
            Internal.EnumVerifier enumVerifier3 = this.enumVerifier;
            n0.a(i3);
            Internal.checkNotNull(field3, "field");
            Internal.checkNotNull(fieldType2, "fieldType");
            Internal.checkNotNull(field2, "presenceField");
            if (i5 != 0 && ((i5 - 1) & i5) == 0) {
                return new n0(field3, i3, fieldType2, field2, i5, false, z3, null, enumVerifier3, null);
            }
            zg0.p(dv9.h("presenceMask must have exactly one bit set: ", i5));
            return null;
        }
        Internal.EnumVerifier enumVerifier4 = this.enumVerifier;
        java.lang.reflect.Field field4 = this.cachedSizeField;
        java.lang.reflect.Field field5 = this.field;
        if (enumVerifier4 != null) {
            int i6 = this.fieldNumber;
            if (field4 == null) {
                FieldType fieldType3 = this.type;
                n0.a(i6);
                Internal.checkNotNull(field5, "field");
                return new n0(field5, i6, fieldType3, null, 0, false, false, null, enumVerifier4, null);
            }
            FieldType fieldType4 = this.type;
            n0.a(i6);
            Internal.checkNotNull(field5, "field");
            return new n0(field5, i6, fieldType4, null, 0, false, false, null, enumVerifier4, field4);
        }
        int i7 = this.fieldNumber;
        if (field4 != null) {
            FieldType fieldType5 = this.type;
            n0.a(i7);
            Internal.checkNotNull(field5, "field");
            Internal.checkNotNull(fieldType5, "fieldType");
            if (fieldType5 != FieldType.MESSAGE_LIST && fieldType5 != FieldType.GROUP_LIST) {
                return new n0(field5, i7, fieldType5, null, 0, false, false, null, null, field4);
            }
            j2b.h("Shouldn't be called for repeated message fields.");
            return null;
        }
        FieldType fieldType6 = this.type;
        boolean z4 = this.enforceUtf8;
        n0.a(i7);
        Internal.checkNotNull(field5, "field");
        Internal.checkNotNull(fieldType6, "fieldType");
        if (fieldType6 != FieldType.MESSAGE_LIST && fieldType6 != FieldType.GROUP_LIST) {
            return new n0(field5, i7, fieldType6, null, 0, false, z4, null, null, null);
        }
        j2b.h("Shouldn't be called for repeated message fields.");
        return null;
    }

    public FieldInfo$Builder withCachedSizeField(java.lang.reflect.Field field) {
        this.cachedSizeField = field;
        return this;
    }

    public FieldInfo$Builder withEnforceUtf8(boolean z) {
        this.enforceUtf8 = z;
        return this;
    }

    public FieldInfo$Builder withEnumVerifier(Internal.EnumVerifier enumVerifier) {
        this.enumVerifier = enumVerifier;
        return this;
    }

    public FieldInfo$Builder withField(java.lang.reflect.Field field) {
        this.field = field;
        return this;
    }

    public FieldInfo$Builder withFieldNumber(int i2) {
        this.fieldNumber = i2;
        return this;
    }

    public FieldInfo$Builder withMapDefaultEntry(Object obj) {
        this.mapDefaultEntry = obj;
        return this;
    }

    public FieldInfo$Builder withOneof(jf7 jf7Var, Class<?> cls) {
        if (this.field == null && this.presenceField == null) {
            this.oneofStoredType = cls;
            return this;
        }
        j2b.h("Cannot set oneof when field or presenceField have been provided");
        return null;
    }

    public FieldInfo$Builder withPresence(java.lang.reflect.Field field, int i2) {
        this.presenceField = (java.lang.reflect.Field) Internal.checkNotNull(field, "presenceField");
        this.presenceMask = i2;
        return this;
    }

    public FieldInfo$Builder withRequired(boolean z) {
        this.required = z;
        return this;
    }

    public FieldInfo$Builder withType(FieldType fieldType) {
        this.type = fieldType;
        return this;
    }

    private FieldInfo$Builder() {
    }
}
