package com.google.ads.interactivemedia.v3.internal;

import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaap {
    private static final zzaam zza;

    static {
        zzaam zzaanVar;
        try {
            zzaanVar = new zzaao(null);
        } catch (ReflectiveOperationException unused) {
            zzaanVar = new zzaan(null);
        }
        zza = zzaanVar;
    }

    public static void zza(AccessibleObject accessibleObject) throws zzvd {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            String strZzb = zzb(accessibleObject, false);
            int length = strZzb.length();
            String strZzm = zzm(e);
            throw new zzvd(v10.j(new StringBuilder(length + 111 + strZzm.length()), "Failed making ", strZzb, " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", strZzm), e);
        }
    }

    public static String zzb(AccessibleObject accessibleObject, boolean z) {
        String strConcat;
        if (accessibleObject instanceof Field) {
            String strZzc = zzc((Field) accessibleObject);
            strConcat = ij6.q(new StringBuilder(strZzc.length() + 8), "field '", strZzc, "'");
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            zzn(method, sb);
            String string = sb.toString();
            String name = method.getDeclaringClass().getName();
            StringBuilder sb2 = new StringBuilder(js1.d(name.length() + 9, 1, string));
            sb2.append("method '");
            sb2.append(name);
            sb2.append(SubSlotAdStatusManager.SPLIT_S);
            sb2.append(string);
            sb2.append("'");
            strConcat = sb2.toString();
        } else if (accessibleObject instanceof Constructor) {
            String strZzd = zzd((Constructor) accessibleObject);
            strConcat = ij6.q(new StringBuilder(strZzd.length() + 14), "constructor '", strZzd, "'");
        } else {
            strConcat = "<unknown AccessibleObject> ".concat(String.valueOf(accessibleObject.toString()));
        }
        if (!z || !Character.isLowerCase(strConcat.charAt(0))) {
            return strConcat;
        }
        char upperCase = Character.toUpperCase(strConcat.charAt(0));
        String strSubstring = strConcat.substring(1);
        StringBuilder sb3 = new StringBuilder(String.valueOf(upperCase).length() + strSubstring.length());
        sb3.append(upperCase);
        sb3.append(strSubstring);
        return sb3.toString();
    }

    public static String zzc(Field field) {
        String name = field.getDeclaringClass().getName();
        String name2 = field.getName();
        return ij6.q(new StringBuilder(name.length() + 1 + String.valueOf(name2).length()), name, SubSlotAdStatusManager.SPLIT_S, name2);
    }

    public static String zzd(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        zzn(constructor, sb);
        return sb.toString();
    }

    public static boolean zze(Class cls) {
        if (Modifier.isStatic(cls.getModifiers())) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public static String zzf(Constructor constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e) {
            String strZzd = zzd(constructor);
            int length = strZzd.length();
            String message = e.getMessage();
            String strZzm = zzm(e);
            StringBuilder sb = new StringBuilder(length + 145 + String.valueOf(message).length() + strZzm.length());
            dv9.x(sb, "Failed making constructor '", strZzd, "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: ", message);
            sb.append(strZzm);
            return sb.toString();
        }
    }

    public static boolean zzg(Class cls) {
        return zza.zza(cls);
    }

    public static String[] zzh(Class cls) {
        return zza.zzb(cls);
    }

    public static Method zzi(Class cls, Field field) {
        return zza.zzd(cls, field);
    }

    public static Constructor zzj(Class cls) {
        return zza.zzc(cls);
    }

    public static RuntimeException zzk(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    public static /* synthetic */ RuntimeException zzl(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.2). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    private static String zzm(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee ".concat("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson"));
    }

    private static void zzn(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i2].getSimpleName());
        }
        sb.append(')');
    }
}
