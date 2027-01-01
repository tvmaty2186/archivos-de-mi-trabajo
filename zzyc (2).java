package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzyc extends zzvp {
    static final zzvq zza = new zzyb();
    private final Map zzb = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();

    public /* synthetic */ zzyc(Class cls, byte[] bArr) {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i2 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i2] = field;
                    i2++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i2);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r4 = (Enum) field2.get(null);
                String strName = r4.name();
                String string = r4.toString();
                zzvs zzvsVar = (zzvs) field2.getAnnotation(zzvs.class);
                if (zzvsVar != null) {
                    strName = zzvsVar.zza();
                    for (String str : zzvsVar.zzb()) {
                        this.zzb.put(str, r4);
                    }
                }
                this.zzb.put(strName, r4);
                this.zzc.put(string, r4);
                this.zzd.put(r4, strName);
            }
        } catch (IllegalAccessException e) {
            zg0.o(e);
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ Object read(zzabb zzabbVar) throws IOException {
        if (zzabbVar.zzr() == 9) {
            zzabbVar.zzi();
            return null;
        }
        String strZzg = zzabbVar.zzg();
        Enum r0 = (Enum) this.zzb.get(strZzg);
        return r0 != null ? r0 : (Enum) this.zzc.get(strZzg);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzvp
    public final /* bridge */ /* synthetic */ void write(zzabd zzabdVar, Object obj) throws IOException {
        Enum r2 = (Enum) obj;
        zzabdVar.zzg(r2 == null ? null : (String) this.zzd.get(r2));
    }
}
