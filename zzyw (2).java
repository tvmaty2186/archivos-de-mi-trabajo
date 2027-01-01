package com.google.ads.interactivemedia.v3.internal;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.dv9;
import defpackage.l2c;
import defpackage.v10;
import defpackage.x7c;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzyw extends zzys {
    static final Map zza;
    private final Constructor zzb;
    private final Object[] zzc;
    private final Map zzd;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        zza = map;
    }

    public zzyw(Class cls, zzyv zzyvVar, boolean z) {
        super(zzyvVar);
        this.zzd = new HashMap();
        Constructor constructorZzj = zzaap.zzj(cls);
        this.zzb = constructorZzj;
        if (z) {
            zzyx.zzb(null, constructorZzj);
        } else {
            zzaap.zza(constructorZzj);
        }
        String[] strArrZzh = zzaap.zzh(cls);
        for (int i2 = 0; i2 < strArrZzh.length; i2++) {
            this.zzd.put(strArrZzh[i2], Integer.valueOf(i2));
        }
        Class<?>[] parameterTypes = this.zzb.getParameterTypes();
        this.zzc = new Object[parameterTypes.length];
        for (int i3 = 0; i3 < parameterTypes.length; i3++) {
            this.zzc[i3] = zza.get(parameterTypes[i3]);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzys
    public final /* bridge */ /* synthetic */ Object zza() {
        return (Object[]) this.zzc.clone();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzys
    public final /* bridge */ /* synthetic */ void zzb(Object obj, zzabb zzabbVar, zzyt zzytVar) throws IllegalAccessException, IOException {
        Map map = this.zzd;
        String str = zzytVar.zzi;
        Object[] objArr = (Object[]) obj;
        Integer num = (Integer) map.get(str);
        if (num != null) {
            zzytVar.zzb(zzabbVar, num.intValue(), objArr);
            return;
        }
        String strZzd = zzaap.zzd(this.zzb);
        int length = strZzd.length();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + length + 68 + Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE);
        dv9.x(sb, "Could not find the index in the constructor '", strZzd, "' for field with name '", str);
        l2c.m(sb, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzys
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final Object zzc(Object[] objArr) {
        try {
            return this.zzb.newInstance(objArr);
        } catch (IllegalAccessException e) {
            throw zzaap.zzk(e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            String strZzd = zzaap.zzd(this.zzb);
            String string = Arrays.toString(objArr);
            x7c.o(v10.j(new StringBuilder(strZzd.length() + 42 + String.valueOf(string).length()), "Failed to invoke constructor '", strZzd, "' with args ", string), e);
            return null;
        } catch (InstantiationException e3) {
            e = e3;
            String strZzd2 = zzaap.zzd(this.zzb);
            String string2 = Arrays.toString(objArr);
            x7c.o(v10.j(new StringBuilder(strZzd2.length() + 42 + String.valueOf(string2).length()), "Failed to invoke constructor '", strZzd2, "' with args ", string2), e);
            return null;
        } catch (InvocationTargetException e4) {
            String strZzd3 = zzaap.zzd(this.zzb);
            String string3 = Arrays.toString(objArr);
            x7c.o(v10.j(new StringBuilder(strZzd3.length() + 42 + String.valueOf(string3).length()), "Failed to invoke constructor '", strZzd3, "' with args ", string3), e4.getCause());
            return null;
        }
    }
}
