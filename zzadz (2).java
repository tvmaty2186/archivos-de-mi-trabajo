package com.google.ads.interactivemedia.v3.internal;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ij6;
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
/* JADX INFO: loaded from: classes5.dex */
final class zzadz {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zzadx zzadxVar, String str) {
        StringBuilder sbS = ij6.s("# ", str);
        zzc(zzadxVar, sbS, 0);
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
            zzabt zzabtVar = zzabt.zzb;
            sb.append(zzaev.zza(new zzabs(((String) obj).getBytes(zzadb.zza))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzabt) {
            sb.append(": \"");
            sb.append(zzaev.zza((zzabt) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzacs) {
            sb.append(" {");
            zzc((zzacs) obj, sb, i2 + 2);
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
        int i4 = i2 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        zzb(sb, i4, TJKeyValueStorageKt.KEY, entry.getKey());
        zzb(sb, i4, "value", entry.getValue());
        sb.append("\n");
        zzd(i2, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f6  */
    private static void zzc(zzadx zzadxVar, StringBuilder sb, int i2) {
        int i3;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzadxVar.getClass().getDeclaredMethods();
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
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 4), zzacs.zzaF(method2, zzadxVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 3), zzacs.zzaF(method, zzadxVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzaF = zzacs.zzaF(method4, zzadxVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzaF instanceof Boolean) {
                            if (((Boolean) objZzaF).booleanValue()) {
                                zzb(sb, i2, strSubstring, objZzaF);
                            }
                        } else if (objZzaF instanceof Integer) {
                            if (((Integer) objZzaF).intValue() != 0) {
                                zzb(sb, i2, strSubstring, objZzaF);
                            }
                        } else if (objZzaF instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzaF).floatValue()) != 0) {
                                zzb(sb, i2, strSubstring, objZzaF);
                            }
                        } else if (!(objZzaF instanceof Double)) {
                            if (objZzaF instanceof String) {
                                zEquals = objZzaF.equals("");
                            } else if (objZzaF instanceof zzabt) {
                                zEquals = objZzaF.equals(zzabt.zzb);
                            } else if (objZzaF instanceof zzadx) {
                                if (objZzaF != ((zzadx) objZzaF).zzap()) {
                                    zzb(sb, i2, strSubstring, objZzaF);
                                }
                            } else if (!(objZzaF instanceof Enum) || ((Enum) objZzaF).ordinal() != 0) {
                                zzb(sb, i2, strSubstring, objZzaF);
                            }
                            if (!zEquals) {
                                zzb(sb, i2, strSubstring, objZzaF);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzaF).doubleValue()) != 0) {
                            zzb(sb, i2, strSubstring, objZzaF);
                        }
                    } else if (((Boolean) zzacs.zzaF(method5, zzadxVar, new Object[0])).booleanValue()) {
                        zzb(sb, i2, strSubstring, objZzaF);
                    }
                }
            }
            i3 = 3;
        }
        if (zzadxVar instanceof zzacp) {
            Iterator itZzc = ((zzacp) zzadxVar).zzb.zzc();
            if (itZzc.hasNext()) {
                throw null;
            }
        }
        zzaey zzaeyVar = ((zzacs) zzadxVar).zzc;
        if (zzaeyVar != null) {
            zzaeyVar.zzj(sb, i2);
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
