package com.google.protobuf;

import defpackage.iwb;
import defpackage.o69;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z1 {
    public static final Class a;
    public static final k2 b;
    public static final l2 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        k2 k2Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                k2Var = (k2) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = k2Var;
        c = new l2();
    }

    public static void A(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeSFixed64(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeSFixed64SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeSFixed64SizeNoTag += CodedOutputStream.computeSFixed64SizeNoTag(((Long) list.get(i4)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSFixed64SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeSFixed64NoTag(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static void B(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeSInt32(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeSInt32SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(((Integer) list.get(i4)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSInt32SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeSInt32NoTag(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void C(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeSInt64(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeSInt64SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(((Long) list.get(i4)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSInt64SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeSInt64NoTag(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static void D(int i2, List list, iwb iwbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!(list instanceof LazyStringList)) {
            while (i3 < list.size()) {
                codedOutputStream.writeString(i2, (String) list.get(i3));
                i3++;
            }
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        while (i3 < list.size()) {
            Object raw = lazyStringList.getRaw(i3);
            if (raw instanceof String) {
                codedOutputStream.writeString(i2, (String) raw);
            } else {
                codedOutputStream.writeBytes(i2, (ByteString) raw);
            }
            i3++;
        }
    }

    public static void E(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeUInt32(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeUInt32SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(((Integer) list.get(i4)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeUInt32SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeUInt32NoTag(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void F(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeUInt64(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeUInt64SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(((Long) list.get(i4)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeUInt64SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeUInt64NoTag(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static int a(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0)) {
            int iComputeEnumSizeNoTag = 0;
            while (i2 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iComputeEnumSizeNoTag;
        }
        y0 y0Var = (y0) list;
        int iComputeEnumSizeNoTag2 = 0;
        while (i2 < size) {
            iComputeEnumSizeNoTag2 += CodedOutputStream.computeEnumSizeNoTag(y0Var.getInt(i2));
            i2++;
        }
        return iComputeEnumSizeNoTag2;
    }

    public static int b(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.computeFixed32Size(i2, 0) * size;
    }

    public static int c(int i2, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return CodedOutputStream.computeFixed64Size(i2, 0L) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0)) {
            int iComputeInt32SizeNoTag = 0;
            while (i2 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iComputeInt32SizeNoTag;
        }
        y0 y0Var = (y0) list;
        int iComputeInt32SizeNoTag2 = 0;
        while (i2 < size) {
            iComputeInt32SizeNoTag2 += CodedOutputStream.computeInt32SizeNoTag(y0Var.getInt(i2));
            i2++;
        }
        return iComputeInt32SizeNoTag2;
    }

    public static int e(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof h1)) {
            int iComputeInt64SizeNoTag = 0;
            while (i2 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iComputeInt64SizeNoTag;
        }
        h1 h1Var = (h1) list;
        int iComputeInt64SizeNoTag2 = 0;
        while (i2 < size) {
            iComputeInt64SizeNoTag2 += CodedOutputStream.computeInt64SizeNoTag(h1Var.getLong(i2));
            i2++;
        }
        return iComputeInt64SizeNoTag2;
    }

    public static int f(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0)) {
            int iComputeSInt32SizeNoTag = 0;
            while (i2 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iComputeSInt32SizeNoTag;
        }
        y0 y0Var = (y0) list;
        int iComputeSInt32SizeNoTag2 = 0;
        while (i2 < size) {
            iComputeSInt32SizeNoTag2 += CodedOutputStream.computeSInt32SizeNoTag(y0Var.getInt(i2));
            i2++;
        }
        return iComputeSInt32SizeNoTag2;
    }

    public static int g(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof h1)) {
            int iComputeSInt64SizeNoTag = 0;
            while (i2 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iComputeSInt64SizeNoTag;
        }
        h1 h1Var = (h1) list;
        int iComputeSInt64SizeNoTag2 = 0;
        while (i2 < size) {
            iComputeSInt64SizeNoTag2 += CodedOutputStream.computeSInt64SizeNoTag(h1Var.getLong(i2));
            i2++;
        }
        return iComputeSInt64SizeNoTag2;
    }

    public static int h(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof y0)) {
            int iComputeUInt32SizeNoTag = 0;
            while (i2 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return iComputeUInt32SizeNoTag;
        }
        y0 y0Var = (y0) list;
        int iComputeUInt32SizeNoTag2 = 0;
        while (i2 < size) {
            iComputeUInt32SizeNoTag2 += CodedOutputStream.computeUInt32SizeNoTag(y0Var.getInt(i2));
            i2++;
        }
        return iComputeUInt32SizeNoTag2;
    }

    public static int i(List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof h1)) {
            int iComputeUInt64SizeNoTag = 0;
            while (i2 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(((Long) list.get(i2)).longValue());
                i2++;
            }
            return iComputeUInt64SizeNoTag;
        }
        h1 h1Var = (h1) list;
        int iComputeUInt64SizeNoTag2 = 0;
        while (i2 < size) {
            iComputeUInt64SizeNoTag2 += CodedOutputStream.computeUInt64SizeNoTag(h1Var.getLong(i2));
            i2++;
        }
        return iComputeUInt64SizeNoTag2;
    }

    public static Object j(Object obj, int i2, AbstractList abstractList, Internal.EnumLiteMap enumLiteMap, Object obj2, k2 k2Var) {
        if (enumLiteMap == null) {
            return obj2;
        }
        int size = abstractList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) abstractList.get(i4);
            int iIntValue = num.intValue();
            if (enumLiteMap.findValueByNumber(iIntValue) != null) {
                if (i4 != i3) {
                    abstractList.set(i3, num);
                }
                i3++;
            } else {
                obj2 = n(obj, i2, iIntValue, obj2, k2Var);
            }
        }
        if (i3 != size) {
            abstractList.subList(i3, size).clear();
        }
        return obj2;
    }

    public static Object k(Object obj, int i2, List list, Internal.EnumVerifier enumVerifier, Object obj2, k2 k2Var) {
        if (enumVerifier == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!enumVerifier.isInRange(iIntValue)) {
                    obj2 = n(obj, i2, iIntValue, obj2, k2Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) list.get(i4);
            int iIntValue2 = num.intValue();
            if (enumVerifier.isInRange(iIntValue2)) {
                if (i4 != i3) {
                    list.set(i3, num);
                }
                i3++;
            } else {
                obj2 = n(obj, i2, iIntValue2, obj2, k2Var);
            }
        }
        if (i3 != size) {
            list.subList(i3, size).clear();
        }
        return obj2;
    }

    public static void l(k2 k2Var, Object obj, Object obj2) {
        ((l2) k2Var).getClass();
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLiteMutableCopyOf = generatedMessageLite.unknownFields;
        UnknownFieldSetLite unknownFieldSetLite = ((GeneratedMessageLite) obj2).unknownFields;
        if (!UnknownFieldSetLite.getDefaultInstance().equals(unknownFieldSetLite)) {
            unknownFieldSetLiteMutableCopyOf = UnknownFieldSetLite.getDefaultInstance().equals(unknownFieldSetLiteMutableCopyOf) ? UnknownFieldSetLite.mutableCopyOf(unknownFieldSetLiteMutableCopyOf, unknownFieldSetLite) : unknownFieldSetLiteMutableCopyOf.mergeFrom(unknownFieldSetLite);
        }
        generatedMessageLite.unknownFields = unknownFieldSetLiteMutableCopyOf;
    }

    public static boolean m(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object n(Object obj, int i2, int i3, Object obj2, k2 k2Var) {
        if (obj2 == null) {
            obj2 = k2Var.a(obj);
        }
        ((l2) k2Var).getClass();
        ((UnknownFieldSetLite) obj2).storeField(WireFormat.makeTag(i2, 0), Long.valueOf(i3));
        return obj2;
    }

    public static void o(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeBool(i2, ((Boolean) list.get(i3)).booleanValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeBoolSizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeBoolSizeNoTag += CodedOutputStream.computeBoolSizeNoTag(((Boolean) list.get(i4)).booleanValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeBoolSizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeBoolNoTag(((Boolean) list.get(i3)).booleanValue());
            i3++;
        }
    }

    public static void p(int i2, List list, iwb iwbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        z zVar = (z) iwbVar;
        zVar.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zVar.a.writeBytes(i2, (ByteString) list.get(i3));
        }
    }

    public static void q(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeDouble(i2, ((Double) list.get(i3)).doubleValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeDoubleSizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeDoubleSizeNoTag += CodedOutputStream.computeDoubleSizeNoTag(((Double) list.get(i4)).doubleValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeDoubleSizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeDoubleNoTag(((Double) list.get(i3)).doubleValue());
            i3++;
        }
    }

    public static void r(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeEnum(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeEnumSizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(((Integer) list.get(i4)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeEnumSizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeEnumNoTag(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void s(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeFixed32(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeFixed32SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeFixed32SizeNoTag += CodedOutputStream.computeFixed32SizeNoTag(((Integer) list.get(i4)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeFixed32SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeFixed32NoTag(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void t(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeFixed64(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeFixed64SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeFixed64SizeNoTag += CodedOutputStream.computeFixed64SizeNoTag(((Long) list.get(i4)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeFixed64SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeFixed64NoTag(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static void u(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeFloat(i2, ((Float) list.get(i3)).floatValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeFloatSizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeFloatSizeNoTag += CodedOutputStream.computeFloatSizeNoTag(((Float) list.get(i4)).floatValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeFloatSizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeFloatNoTag(((Float) list.get(i3)).floatValue());
            i3++;
        }
    }

    public static void v(int i2, List list, iwb iwbVar, o69 o69Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        z zVar = (z) iwbVar;
        zVar.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zVar.d(i2, list.get(i3), o69Var);
        }
    }

    public static void w(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeInt32(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeInt32SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(((Integer) list.get(i4)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeInt32SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeInt32NoTag(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }

    public static void x(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeInt64(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeInt64SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(((Long) list.get(i4)).longValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeInt64SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeInt64NoTag(((Long) list.get(i3)).longValue());
            i3++;
        }
    }

    public static void y(int i2, List list, iwb iwbVar, o69 o69Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        z zVar = (z) iwbVar;
        zVar.getClass();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zVar.g(i2, list.get(i3), o69Var);
        }
    }

    public static void z(int i2, List list, iwb iwbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        CodedOutputStream codedOutputStream = ((z) iwbVar).a;
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                codedOutputStream.writeSFixed32(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
            return;
        }
        codedOutputStream.writeTag(i2, 2);
        int iComputeSFixed32SizeNoTag = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            iComputeSFixed32SizeNoTag += CodedOutputStream.computeSFixed32SizeNoTag(((Integer) list.get(i4)).intValue());
        }
        codedOutputStream.writeUInt32NoTag(iComputeSFixed32SizeNoTag);
        while (i3 < list.size()) {
            codedOutputStream.writeSFixed32NoTag(((Integer) list.get(i3)).intValue());
            i3++;
        }
    }
}
