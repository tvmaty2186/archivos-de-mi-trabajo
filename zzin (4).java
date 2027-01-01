package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzin;
import com.google.android.gms.internal.measurement.zzio;
import defpackage.a06;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.x7c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzin<MessageType extends zzio<MessageType, BuilderType>, BuilderType extends zzin<MessageType, BuilderType>> implements zzlp {
    public static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zzkj.zza(iterable);
        if (iterable instanceof zzkx) {
            List<?> listZza = ((zzkx) iterable).zza();
            zzkx zzkxVar = (zzkx) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    String strK = ij6.k(zzkxVar.size() - size, "Element at index ", " is null.");
                    for (int size2 = zzkxVar.size() - 1; size2 >= size; size2--) {
                        zzkxVar.remove(size2);
                    }
                    j2b.o(strK);
                    return;
                }
                if (obj instanceof zziy) {
                    zzkxVar.zza((zziy) obj);
                } else if (obj instanceof byte[]) {
                    zzkxVar.zza(zziy.zza((byte[]) obj));
                } else {
                    zzkxVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzly) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size3 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size3);
            } else if (list instanceof zzmd) {
                ((zzmd) list).zzb(list.size() + size3);
            }
        }
        int size4 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    zza(list, size4);
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size5 = list2.size();
        for (int i2 = 0; i2 < size5; i2++) {
            a06 a06Var = (Object) list2.get(i2);
            if (a06Var == null) {
                zza(list, size4);
            }
            list.add(a06Var);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType zzb(zzjk zzjkVar, zzjt zzjtVar) throws IOException;

    @Override // 
    /* JADX INFO: renamed from: zzag, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    public BuilderType zza(byte[] bArr, int i2, int i3) throws zzkp {
        try {
            zzjk zzjkVarZza = zzjk.zza(bArr, 0, i3, false);
            zzb(zzjkVarZza, zzjt.zza);
            zzjkVarZza.zzb(0);
            return this;
        } catch (zzkp e) {
            throw e;
        } catch (IOException e2) {
            x7c.o(zza("byte array"), e2);
            return null;
        }
    }

    public BuilderType zza(byte[] bArr, int i2, int i3, zzjt zzjtVar) throws zzkp {
        try {
            zzjk zzjkVarZza = zzjk.zza(bArr, 0, i3, false);
            zzb(zzjkVarZza, zzjtVar);
            zzjkVarZza.zzb(0);
            return this;
        } catch (zzkp e) {
            throw e;
        } catch (IOException e2) {
            x7c.o(zza("byte array"), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlp
    public final /* synthetic */ zzlp zza(byte[] bArr) throws zzkp {
        return zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.measurement.zzlp
    public final /* synthetic */ zzlp zza(byte[] bArr, zzjt zzjtVar) throws zzkp {
        return zza(bArr, 0, bArr.length, zzjtVar);
    }

    private final String zza(String str) {
        return jl5.i("Reading ", getClass().getName(), " from a ", str, " threw an IOException (should never happen).");
    }

    private static void zza(List<?> list, int i2) {
        String strK = ij6.k(list.size() - i2, "Element at index ", " is null.");
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        throw new NullPointerException(strK);
    }
}
