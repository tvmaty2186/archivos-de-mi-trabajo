package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.ij6;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzyx implements zzvq {
    private final zzwn zza;
    private final zzwp zzb;
    private final zzye zzc;
    private final List zzd;
    private final int zze;

    public zzyx(zzwn zzwnVar, int i2, zzwp zzwpVar, zzye zzyeVar, List list) {
        this.zza = zzwnVar;
        this.zze = i2;
        this.zzb = zzwpVar;
        this.zzc = zzyeVar;
        this.zzd = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void zzb(Object obj, AccessibleObject accessibleObject) {
        if (true == Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!zzxk.zza(accessibleObject, obj)) {
            throw new zzvd(zzaap.zzb(accessibleObject, true).concat(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    private final boolean zzc(Field field, boolean z) {
        return !this.zzb.zzc(field, z);
    }

    private static IllegalArgumentException zzd(Class cls, String str, Field field, Field field2) {
        String name = cls.getName();
        String strZzc = zzaap.zzc(field);
        String strZzc2 = zzaap.zzc(field2);
        int length = name.length();
        int length2 = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 32 + strZzc.length() + 5 + strZzc2.length() + 81);
        dv9.x(sb, "Class ", name, " declares multiple JSON fields named '", str);
        dv9.x(sb, "'; conflict is caused by fields ", strZzc, " and ", strZzc2);
        sb.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#duplicate-fields");
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[LOOP:2: B:89:0x01ca->B:118:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:72:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x019d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.ads.interactivemedia.v3.internal.zzvp] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [com.google.ads.interactivemedia.v3.internal.zzvp] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.google.ads.interactivemedia.v3.internal.zzvp] */
    private final zzyv zze(zzux zzuxVar, zzaaz zzaazVar, Class cls, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Method method;
        boolean z3;
        zzvs zzvsVar;
        List listAsList;
        String name;
        List<String> listSingletonList;
        zzaaz zzaazVarZzc;
        Class clsZza;
        boolean z4;
        int modifiers;
        zzvr zzvrVar;
        int i2;
        zzux zzuxVar2;
        Object obj;
        ?? r3;
        ?? zzzcVar;
        boolean z5;
        zzyr zzyrVar;
        boolean z6;
        zzyt zzytVar;
        zzyt zzytVar2;
        zzvp zzvpVarZzb;
        zzvp zzvpVarZzb2;
        int i3;
        Method methodZzi;
        if (cls.isInterface()) {
            return zzyv.zza;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        zzaaz zzaazVarZzc2 = zzaazVar;
        boolean z7 = z;
        Class clsZza2 = cls;
        while (clsZza2 != Object.class) {
            Field[] declaredFields = clsZza2.getDeclaredFields();
            boolean z8 = true;
            boolean z9 = false;
            if (clsZza2 != cls && declaredFields.length > 0) {
                int iZzb = zzxk.zzb(this.zzd, clsZza2);
                if (iZzb == 4) {
                    String strValueOf = String.valueOf(clsZza2);
                    String strValueOf2 = String.valueOf(cls);
                    StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 75 + 68);
                    dv9.x(sb, "ReflectionAccessFilter does not permit using reflection for ", strValueOf, " (supertype of ", strValueOf2);
                    sb.append("). Register a TypeAdapter for this type or adjust the access filter.");
                    throw new zzvd(sb.toString());
                }
                z7 = iZzb == 3;
            }
            int length = declaredFields.length;
            int i4 = 0;
            while (i4 < length) {
                Field field = declaredFields[i4];
                boolean zZzc = this.zzc(field, z8);
                boolean zZzc2 = this.zzc(field, z9);
                if (zZzc) {
                    if (z2) {
                        th = null;
                        method = null;
                        z3 = zZzc2;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z3 = z9 ? 1 : 0;
                        th = null;
                        method = null;
                    } else {
                        th = null;
                        methodZzi = zzaap.zzi(clsZza2, field);
                        if (!z7) {
                            zzaap.zza(methodZzi);
                        }
                        if (methodZzi.getAnnotation(zzvs.class) == null && field.getAnnotation(zzvs.class) == null) {
                            String strZzb = zzaap.zzb(methodZzi, z9);
                            throw new zzvd(ij6.q(new StringBuilder(strZzb.length() + 36), "@SerializedName on ", strZzb, " is not supported"));
                        }
                        z3 = zZzc2;
                        method = methodZzi;
                    }
                    if (!z7 && method == null) {
                        zzaap.zza(field);
                    }
                    Type typeZzg = zzwt.zzg(zzaazVarZzc2.zzb(), clsZza2, field.getGenericType());
                    zzvsVar = (zzvs) field.getAnnotation(zzvs.class);
                    if (zzvsVar == null) {
                        i3 = this.zze;
                        if (i3 != 0) {
                            throw th;
                        }
                        if (i3 - 1 == 0) {
                            throw th;
                        }
                        name = field.getName();
                        listAsList = Collections.EMPTY_LIST;
                    } else {
                        String strZza = zzvsVar.zza();
                        listAsList = Arrays.asList(zzvsVar.zzb());
                        name = strZza;
                    }
                    if (listAsList.isEmpty()) {
                        listSingletonList = Collections.singletonList(name);
                    } else {
                        ArrayList arrayList = new ArrayList(listAsList.size() + 1);
                        arrayList.add(name);
                        arrayList.addAll(listAsList);
                        z9 = false;
                        listSingletonList = arrayList;
                    }
                    String str = (String) listSingletonList.get(z9 ? 1 : 0);
                    zzaazVarZzc = zzaaz.zzc(typeZzg);
                    clsZza = zzaazVarZzc.zza();
                    if (clsZza == null && clsZza.isPrimitive()) {
                        z4 = z8;
                    } else {
                        z4 = z9 ? 1 : 0;
                    }
                    modifiers = field.getModifiers();
                    if (!Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                        z9 = z8;
                    }
                    zzvrVar = (zzvr) field.getAnnotation(zzvr.class);
                    if (zzvrVar != null) {
                        i2 = length;
                        zzvpVarZzb2 = this.zzc.zzb(this.zza, zzuxVar, zzaazVarZzc, zzvrVar, false);
                        zzuxVar2 = zzuxVar;
                    } else {
                        i2 = length;
                        zzuxVar2 = zzuxVar;
                        obj = th;
                    }
                    if (obj == null) {
                        zzvpVarZzb = zzuxVar2.zzb(zzaazVarZzc);
                    } else {
                        r3 = obj;
                    }
                    if (zZzc || obj != null) {
                        obj = zzvpVarZzb2;
                        obj = zzvpVarZzb2;
                        r3 = zzvpVarZzb;
                        zzzcVar = r3;
                    } else {
                        zzzcVar = new zzzc(zzuxVar2, r3, zzaazVarZzc.zzb());
                    }
                    z5 = z7;
                    Method method2 = method;
                    z6 = z8;
                    zzyrVar = new zzyr(this, str, field, z5, method2, zzzcVar, r3, z4, z9);
                    if (z3) {
                        for (String str2 : listSingletonList) {
                            zzytVar2 = (zzyt) linkedHashMap.put(str2, zzyrVar);
                            if (zzytVar2 == null) {
                                throw zzd(cls, str2, zzytVar2.zzh, field);
                            }
                        }
                    }
                    if (zZzc && (zzytVar = (zzyt) linkedHashMap2.put(str, zzyrVar)) != null) {
                        throw zzd(cls, str, zzytVar.zzh, field);
                    }
                } else if (zZzc2) {
                    zZzc2 = z8;
                    if (z2) {
                        th = null;
                        method = null;
                        z3 = zZzc2;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z3 = z9 ? 1 : 0;
                        th = null;
                        method = null;
                    } else {
                        th = null;
                        methodZzi = zzaap.zzi(clsZza2, field);
                        if (!z7) {
                            zzaap.zza(methodZzi);
                        }
                        if (methodZzi.getAnnotation(zzvs.class) == null) {
                        }
                        z3 = zZzc2;
                        method = methodZzi;
                    }
                    if (!z7) {
                        zzaap.zza(field);
                    }
                    Type typeZzg2 = zzwt.zzg(zzaazVarZzc2.zzb(), clsZza2, field.getGenericType());
                    zzvsVar = (zzvs) field.getAnnotation(zzvs.class);
                    if (zzvsVar == null) {
                        i3 = this.zze;
                        if (i3 != 0) {
                            throw th;
                        }
                        if (i3 - 1 == 0) {
                            throw th;
                        }
                        name = field.getName();
                        listAsList = Collections.EMPTY_LIST;
                    } else {
                        String strZza2 = zzvsVar.zza();
                        listAsList = Arrays.asList(zzvsVar.zzb());
                        name = strZza2;
                    }
                    if (listAsList.isEmpty()) {
                        listSingletonList = Collections.singletonList(name);
                    } else {
                        ArrayList arrayList2 = new ArrayList(listAsList.size() + 1);
                        arrayList2.add(name);
                        arrayList2.addAll(listAsList);
                        z9 = false;
                        listSingletonList = arrayList2;
                    }
                    String str3 = (String) listSingletonList.get(z9 ? 1 : 0);
                    zzaazVarZzc = zzaaz.zzc(typeZzg2);
                    clsZza = zzaazVarZzc.zza();
                    if (clsZza == null) {
                        z4 = z9 ? 1 : 0;
                    } else {
                        z4 = z9 ? 1 : 0;
                    }
                    modifiers = field.getModifiers();
                    if (!Modifier.isStatic(modifiers)) {
                    }
                    zzvrVar = (zzvr) field.getAnnotation(zzvr.class);
                    if (zzvrVar != null) {
                        i2 = length;
                        zzvpVarZzb2 = this.zzc.zzb(this.zza, zzuxVar, zzaazVarZzc, zzvrVar, false);
                        zzuxVar2 = zzuxVar;
                    } else {
                        i2 = length;
                        zzuxVar2 = zzuxVar;
                        obj = th;
                    }
                    if (obj == null) {
                        zzvpVarZzb = zzuxVar2.zzb(zzaazVarZzc);
                    } else {
                        r3 = obj;
                    }
                    if (zZzc) {
                        obj = zzvpVarZzb2;
                        obj = zzvpVarZzb2;
                        r3 = zzvpVarZzb;
                        zzzcVar = r3;
                    } else {
                        obj = zzvpVarZzb2;
                        obj = zzvpVarZzb2;
                        r3 = zzvpVarZzb;
                        zzzcVar = r3;
                    }
                    z5 = z7;
                    Method method3 = method;
                    z6 = z8;
                    zzyrVar = new zzyr(this, str3, field, z5, method3, zzzcVar, r3, z4, z9);
                    if (z3) {
                        while (r1.hasNext()) {
                            zzytVar2 = (zzyt) linkedHashMap.put(str2, zzyrVar);
                            if (zzytVar2 == null) {
                                throw zzd(cls, str2, zzytVar2.zzh, field);
                            }
                        }
                    }
                    if (zZzc) {
                        continue;
                    }
                } else {
                    z5 = z7;
                    i2 = length;
                    i4 = i4;
                    z6 = z8;
                    z9 = z9 ? 1 : 0;
                }
                i4++;
                this = this;
                z7 = z5;
                z8 = z6;
                z9 = z9;
                length = i2;
            }
            zzaazVarZzc2 = zzaaz.zzc(zzwt.zzg(zzaazVarZzc2.zzb(), clsZza2, clsZza2.getGenericSuperclass()));
            clsZza2 = zzaazVarZzc2.zza();
            z7 = z7;
        }
        return new zzyv(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvq
    public final zzvp zza(zzux zzuxVar, zzaaz zzaazVar) {
        Class clsZza = zzaazVar.zza();
        if (!Object.class.isAssignableFrom(clsZza)) {
            return null;
        }
        if (zzaap.zze(clsZza)) {
            return new zzyq(this);
        }
        int iZzb = zzxk.zzb(this.zzd, clsZza);
        if (iZzb != 4) {
            boolean z = iZzb == 3;
            return zzaap.zzg(clsZza) ? new zzyw(clsZza, zze(zzuxVar, zzaazVar, clsZza, z, true), z) : new zzyu(this.zza.zzb(zzaazVar, true), zze(zzuxVar, zzaazVar, clsZza, z, false));
        }
        String strValueOf = String.valueOf(clsZza);
        throw new zzvd(ij6.q(new StringBuilder(strValueOf.length() + 127), "ReflectionAccessFilter does not permit using reflection for ", strValueOf, ". Register a TypeAdapter for this type or adjust the access filter."));
    }
}
