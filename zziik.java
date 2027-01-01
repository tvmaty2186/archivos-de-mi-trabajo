package com.google.android.gms.internal.ads;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ij6;
import defpackage.v10;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziik {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zziii zziiiVar, String str) {
        StringBuilder sbS = ij6.s("# ", str);
        zzc(zziiiVar, sbS, 0);
        return sbS.toString();
    }

    public static void zzb(StringBuilder sb, int i2, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb, i2, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb, i2, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        zzd(i2, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(zzijg.zzb((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzifx) {
            sb.append(": \"");
            int i4 = zzijg.zza;
            sb.append(zzijg.zza(((zzifx) obj).zzA()));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzihc) {
            sb.append(" {");
            zzc((zzihc) obj, sb, i2 + 2);
            sb.append("\n");
            zzd(i2, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i5 = i2 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        zzb(sb, i5, TJKeyValueStorageKt.KEY, entry.getKey());
        zzb(sb, i5, "value", entry.getValue());
        sb.append("\n");
        zzd(i2, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    private static void zzc(zziii zziiiVar, StringBuilder sb, int i2) {
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zziiiVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i3 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i3);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 4), zzihc.zzbC(method2, zziiiVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 3), zzihc.zzbC(method, zziiiVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzbC = zzihc.zzbC(method4, zziiiVar, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) zzihc.zzbC(method5, zziiiVar, new Object[0])).booleanValue();
                    } else if (objZzbC instanceof Boolean) {
                        if (((Boolean) objZzbC).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objZzbC instanceof Integer) {
                        if (((Integer) objZzbC).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objZzbC instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objZzbC).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objZzbC instanceof Double)) {
                        if (objZzbC instanceof String) {
                            zEquals = objZzbC.equals("");
                        } else if (objZzbC instanceof zzifx) {
                            zEquals = objZzbC.equals(zzifx.zza);
                        } else if (!(objZzbC instanceof zziii) ? !((objZzbC instanceof Enum) && ((Enum) objZzbC).ordinal() == 0) : objZzbC != ((zziii) objZzbC).zzbw()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objZzbC).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        zzb(sb, i2, strSubstring, objZzbC);
                    }
                }
            }
            i3 = 3;
        }
        if (zziiiVar instanceof zzigy) {
            Iterator itZzc = ((zzigy) zziiiVar).zza.zzc();
            while (itZzc.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itZzc.next();
                int i5 = ((zzigz) entry2.getKey()).zza;
                zzb(sb, i2, v10.i(new StringBuilder(String.valueOf(i5).length() + 2), "[", i5, "]"), entry2.getValue());
            }
        }
        zzijl zzijlVar = ((zzihc) zziiiVar).zzt;
        if (zzijlVar != null) {
            zzijlVar.zzj(sb, i2);
        }
    }

    private static void zzd(int i2, StringBuilder sb) {
        while (i2 > 0) {
            int i3 = 80;
            if (i2 <= 80) {
                i3 = i2;
            }
            sb.append(zza, 0, i3);
            i2 -= i3;
        }
    }
}
