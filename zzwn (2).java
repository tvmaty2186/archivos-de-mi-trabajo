package com.google.ads.interactivemedia.v3.internal;

import com.explorestack.protobuf.openrtb.LossReason;
import defpackage.ij6;
import defpackage.x7c;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzwn {
    private final Map zza;
    private final List zzb;

    public zzwn(Map map, boolean z, List list) {
        this.zza = map;
        this.zzb = list;
    }

    public static String zza(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        String name = cls.getName();
        return ij6.q(new StringBuilder(name.length() + 225), "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: ", name, "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#r8-abstract-class");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object zzd(Constructor constructor) {
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            throw zzaap.zzk(e);
        } catch (InstantiationException e2) {
            String strZzd = zzaap.zzd(constructor);
            StringBuilder sb = new StringBuilder(strZzd.length() + 44);
            sb.append("Failed to invoke constructor '");
            sb.append(strZzd);
            sb.append("' with no args");
            throw new RuntimeException(sb.toString(), e2);
        } catch (InvocationTargetException e3) {
            String strZzd2 = zzaap.zzd(constructor);
            StringBuilder sb2 = new StringBuilder(strZzd2.length() + 44);
            sb2.append("Failed to invoke constructor '");
            sb2.append(strZzd2);
            sb2.append("' with no args");
            x7c.o(sb2.toString(), e3.getCause());
            return null;
        }
    }

    public final String toString() {
        return this.zza.toString();
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0103  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x010e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:72:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    public final zzxg zzb(zzaaz zzaazVar, boolean z) {
        zzxg zzxgVar;
        zzxg zzxgVar2;
        Map map = this.zza;
        final Type typeZzb = zzaazVar.zzb();
        final Class clsZza = zzaazVar.zza();
        final zzuz zzuzVar = (zzuz) map.get(typeZzb);
        if (zzuzVar != null) {
            return new zzxg(typeZzb) { // from class: com.google.ads.interactivemedia.v3.internal.zzwm
                @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                public final /* synthetic */ Object zza() {
                    return this.zza.zza();
                }
            };
        }
        final zzuz zzuzVar2 = (zzuz) map.get(clsZza);
        if (zzuzVar2 != null) {
            return new zzxg(typeZzb) { // from class: com.google.ads.interactivemedia.v3.internal.zzvt
                @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                public final /* synthetic */ Object zza() {
                    return this.zza.zza();
                }
            };
        }
        zzxg zzxgVar3 = null;
        if (EnumSet.class.isAssignableFrom(clsZza)) {
            zzxgVar = new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwg
                @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                public final /* synthetic */ Object zza() {
                    Type type = typeZzb;
                    if (!(type instanceof ParameterizedType)) {
                        throw new zzvd("Invalid EnumSet type: ".concat(String.valueOf(type.toString())));
                    }
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return EnumSet.noneOf((Class) type2);
                    }
                    throw new zzvd("Invalid EnumSet type: ".concat(String.valueOf(type.toString())));
                }
            };
        } else {
            zzxgVar = clsZza == EnumMap.class ? new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwh
                @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                public final /* synthetic */ Object zza() {
                    Type type = typeZzb;
                    if (!(type instanceof ParameterizedType)) {
                        throw new zzvd("Invalid EnumMap type: ".concat(String.valueOf(type.toString())));
                    }
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return new EnumMap((Class) type2);
                    }
                    throw new zzvd("Invalid EnumMap type: ".concat(String.valueOf(type.toString())));
                }
            } : null;
        }
        if (zzxgVar != null) {
            return zzxgVar;
        }
        int iZzb = zzxk.zzb(this.zzb, clsZza);
        if (Modifier.isAbstract(clsZza.getModifiers())) {
            zzxgVar2 = null;
        } else {
            try {
                final Constructor declaredConstructor = clsZza.getDeclaredConstructor(null);
                if (iZzb != 1 && (!zzxj.zzb.zza(declaredConstructor, null) || (iZzb == 4 && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                    String strValueOf = String.valueOf(clsZza);
                    final String strQ = ij6.q(new StringBuilder(strValueOf.length() + 266), "Unable to invoke no-args constructor of ", strValueOf, "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
                    zzxgVar2 = new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwi
                        @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                        public final /* synthetic */ Object zza() {
                            throw new zzvd(strQ);
                        }
                    };
                } else if (iZzb != 1) {
                    zzxgVar2 = new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwj
                        @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                        public final /* synthetic */ Object zza() {
                            return zzwn.zzd(declaredConstructor);
                        }
                    };
                } else {
                    final String strZzf = zzaap.zzf(declaredConstructor);
                    if (strZzf != null) {
                        zzxgVar2 = new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwk
                            @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                            public final /* synthetic */ Object zza() {
                                throw new zzvd(strZzf);
                            }
                        };
                    } else {
                        iZzb = 1;
                        zzxgVar2 = new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwj
                            @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                            public final /* synthetic */ Object zza() {
                                return zzwn.zzd(declaredConstructor);
                            }
                        };
                    }
                }
            } catch (NoSuchMethodException unused) {
                zzxgVar2 = null;
            }
        }
        if (zzxgVar2 != null) {
            return zzxgVar2;
        }
        if (Collection.class.isAssignableFrom(clsZza)) {
            if (clsZza.isAssignableFrom(ArrayList.class)) {
                zzxgVar3 = zzwl.zza;
            } else if (clsZza.isAssignableFrom(LinkedHashSet.class)) {
                zzxgVar3 = zzvu.zza;
            } else if (clsZza.isAssignableFrom(TreeSet.class)) {
                zzxgVar3 = zzvv.zza;
            } else if (clsZza.isAssignableFrom(ArrayDeque.class)) {
                zzxgVar3 = zzvw.zza;
            }
        } else if (Map.class.isAssignableFrom(clsZza)) {
            if (clsZza.isAssignableFrom(zzxe.class)) {
                if (typeZzb instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) typeZzb).getActualTypeArguments();
                    if (actualTypeArguments.length == 0 || zzwt.zzb(actualTypeArguments[0]) != String.class) {
                        if (clsZza.isAssignableFrom(LinkedHashMap.class)) {
                            zzxgVar3 = zzvy.zza;
                        } else if (clsZza.isAssignableFrom(TreeMap.class)) {
                            zzxgVar3 = zzvz.zza;
                        } else if (clsZza.isAssignableFrom(ConcurrentHashMap.class)) {
                            zzxgVar3 = zzwa.zza;
                        } else if (clsZza.isAssignableFrom(ConcurrentSkipListMap.class)) {
                            zzxgVar3 = zzwb.zza;
                        }
                    }
                }
                zzxgVar3 = zzvx.zza;
            } else if (clsZza.isAssignableFrom(LinkedHashMap.class)) {
                zzxgVar3 = zzvy.zza;
            } else if (clsZza.isAssignableFrom(TreeMap.class)) {
                zzxgVar3 = zzvz.zza;
            } else if (clsZza.isAssignableFrom(ConcurrentHashMap.class)) {
                zzxgVar3 = zzwa.zza;
            } else if (clsZza.isAssignableFrom(ConcurrentSkipListMap.class)) {
                zzxgVar3 = zzwb.zza;
            }
        }
        if (zzxgVar3 != null) {
            return zzxgVar3;
        }
        final String strZza = zza(clsZza);
        if (strZza != null) {
            return new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwd
                @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                public final /* synthetic */ Object zza() {
                    throw new zzvd(strZza);
                }
            };
        }
        if (!z) {
            String strValueOf2 = String.valueOf(clsZza);
            final String strQ2 = ij6.q(new StringBuilder(strValueOf2.length() + 90), "Unable to create instance of ", strValueOf2, "; Register an InstanceCreator or a TypeAdapter for this type.");
            return new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwe
                @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                public final /* synthetic */ Object zza() {
                    throw new zzvd(strQ2);
                }
            };
        }
        if (iZzb == 1) {
            return new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwc
                @Override // com.google.ads.interactivemedia.v3.internal.zzxg
                public final /* synthetic */ Object zza() {
                    Class cls = clsZza;
                    try {
                        return zzxs.zzc.zza(cls);
                    } catch (Exception e) {
                        String strValueOf3 = String.valueOf(cls);
                        x7c.o(ij6.q(new StringBuilder(strValueOf3.length() + 147), "Unable to create instance of ", strValueOf3, ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem."), e);
                        return null;
                    }
                }
            };
        }
        String strValueOf3 = String.valueOf(clsZza);
        final String strQ3 = ij6.q(new StringBuilder(strValueOf3.length() + LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE), "Unable to create instance of ", strValueOf3, "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
        return new zzxg() { // from class: com.google.ads.interactivemedia.v3.internal.zzwf
            @Override // com.google.ads.interactivemedia.v3.internal.zzxg
            public final /* synthetic */ Object zza() {
                throw new zzvd(strQ3);
            }
        };
    }
}
