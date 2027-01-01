package com.explorestack.protobuf;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class t3 {
    public final Descriptors.Descriptor a;
    public final h3[] b;
    public String[] c;
    public final j3[] d;
    public volatile boolean e = false;

    public t3(Descriptors.Descriptor descriptor, String[] strArr) {
        this.a = descriptor;
        this.c = strArr;
        this.b = new h3[descriptor.getFields().size()];
        this.d = new j3[descriptor.getOneofs().size()];
    }

    public static j3 a(t3 t3Var, Descriptors.OneofDescriptor oneofDescriptor) {
        t3Var.getClass();
        if (oneofDescriptor.getContainingType() == t3Var.a) {
            return t3Var.d[oneofDescriptor.getIndex()];
        }
        zg0.p("OneofDescriptor does not match message type.");
        return null;
    }

    public static h3 b(t3 t3Var, Descriptors.FieldDescriptor fieldDescriptor) {
        t3Var.getClass();
        if (fieldDescriptor.getContainingType() != t3Var.a) {
            zg0.p("FieldDescriptor does not match message type.");
            return null;
        }
        if (!fieldDescriptor.isExtension()) {
            return t3Var.b[fieldDescriptor.getIndex()];
        }
        zg0.p("This type does not have extensions.");
        return null;
    }

    public final void c(Class cls, Class cls2) {
        if (this.e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                int length = this.b.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Descriptors.FieldDescriptor fieldDescriptor = this.a.getFields().get(i2);
                    String str = fieldDescriptor.getContainingOneof() != null ? this.c[fieldDescriptor.getContainingOneof().getIndex() + length] : null;
                    if (fieldDescriptor.isRepeated()) {
                        if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                            boolean zIsMapField = fieldDescriptor.isMapField();
                            h3[] h3VarArr = this.b;
                            if (zIsMapField) {
                                String str2 = this.c[i2];
                                h3VarArr[i2] = new i3(fieldDescriptor, cls);
                            } else {
                                h3VarArr[i2] = new n3(cls, this.c[i2], cls2);
                            }
                        } else {
                            Descriptors.FieldDescriptor.JavaType javaType = fieldDescriptor.getJavaType();
                            Descriptors.FieldDescriptor.JavaType javaType2 = Descriptors.FieldDescriptor.JavaType.ENUM;
                            h3[] h3VarArr2 = this.b;
                            if (javaType == javaType2) {
                                h3VarArr2[i2] = new k3(fieldDescriptor, this.c[i2], cls, cls2);
                            } else {
                                h3VarArr2[i2] = new m3(cls, this.c[i2], cls2);
                            }
                        }
                    } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        this.b[i2] = new r3(fieldDescriptor, this.c[i2], cls, cls2, str);
                    } else if (fieldDescriptor.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                        this.b[i2] = new o3(fieldDescriptor, this.c[i2], cls, cls2, str);
                    } else {
                        Descriptors.FieldDescriptor.JavaType javaType3 = fieldDescriptor.getJavaType();
                        Descriptors.FieldDescriptor.JavaType javaType4 = Descriptors.FieldDescriptor.JavaType.STRING;
                        h3[] h3VarArr3 = this.b;
                        if (javaType3 == javaType4) {
                            h3VarArr3[i2] = new s3(fieldDescriptor, this.c[i2], cls, cls2, str);
                        } else {
                            h3VarArr3[i2] = new q3(fieldDescriptor, this.c[i2], cls, cls2, str);
                        }
                    }
                    i2++;
                }
                int length2 = this.d.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    this.d[i3] = new j3(this.a, i3, this.c[i3 + length], cls, cls2);
                }
                this.e = true;
                this.c = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
