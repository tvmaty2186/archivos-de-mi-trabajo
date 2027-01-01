package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zziff;
import com.google.android.gms.internal.ads.zzifg;
import defpackage.a06;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.v10;
import defpackage.x7c;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zziff<MessageType extends zzifg<MessageType, BuilderType>, BuilderType extends zziff<MessageType, BuilderType>> implements zziih {
    private String zza(String str) {
        String name = getClass().getName();
        StringBuilder sb = new StringBuilder(name.length() + 16 + String.valueOf(str).length() + 44);
        dv9.x(sb, "Reading ", name, " from a ", str);
        sb.append(" threw an IOException (should never happen).");
        return sb.toString();
    }

    public static zzijj zzaR(zziii zziiiVar) {
        return new zzijj(zziiiVar);
    }

    @Deprecated
    public static <T> void zzaS(Iterable<T> iterable, Collection<? super T> collection) {
        zzaT(iterable, (List) collection);
    }

    public static <T> void zzaT(Iterable<T> iterable, List<? super T> list) {
        iterable.getClass();
        if (!(iterable instanceof zzihx)) {
            if (iterable instanceof zziir) {
                list.addAll((Collection) iterable);
                return;
            } else {
                zzb(iterable, list);
                return;
            }
        }
        List listZza = ((zzihx) iterable).zza();
        zzihx zzihxVar = (zzihx) list;
        int size = list.size();
        for (Object obj : listZza) {
            if (obj == null) {
                int size2 = zzihxVar.size() - size;
                String strI = v10.i(new StringBuilder(String.valueOf(size2).length() + 26), "Element at index ", size2, " is null.");
                int size3 = zzihxVar.size();
                while (true) {
                    size3--;
                    if (size3 < size) {
                        j2b.o(strI);
                        return;
                    }
                    zzihxVar.remove(size3);
                }
            } else if (obj instanceof zzifx) {
                zzihxVar.zzb();
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                zzifx.zzt(bArr, 0, bArr.length);
                zzihxVar.zzb();
            } else {
                zzihxVar.add((String) obj);
            }
        }
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof zziit) {
                ((zziit) list).zze(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    zzc(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i2 = 0; i2 < size3; i2++) {
            a06 a06Var = (Object) list2.get(i2);
            if (a06Var == null) {
                zzc(list, size2);
            }
            list.add(a06Var);
        }
    }

    private static void zzc(List<?> list, int i2) {
        int size = list.size() - i2;
        String strI = v10.i(new StringBuilder(String.valueOf(size).length() + 26), "Element at index ", size, " is null.");
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i2) {
                throw new NullPointerException(strI);
            }
            list.remove(size2);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaC, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract BuilderType zzbf();

    /* JADX INFO: renamed from: zzaD, reason: merged with bridge method [inline-methods] */
    public BuilderType zzbe(zzigb zzigbVar) throws IOException {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        return (BuilderType) zzbd(zzigbVar, zzigm.zza);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaE, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType zzbd(zzigb zzigbVar, zzigm zzigmVar) throws IOException;

    public BuilderType zzaF(zzifx zzifxVar) throws zzihu {
        try {
            zzigb zzigbVarZzm = zzifxVar.zzm();
            zzbe(zzigbVarZzm);
            zzigbVarZzm.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            x7c.o(zza("ByteString"), e2);
            return null;
        }
    }

    public BuilderType zzaG(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        try {
            zzigb zzigbVarZzm = zzifxVar.zzm();
            zzbd(zzigbVarZzm, zzigmVar);
            zzigbVarZzm.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            x7c.o(zza("ByteString"), e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: zzaH, reason: merged with bridge method [inline-methods] */
    public BuilderType zzba(byte[] bArr) throws zzihu {
        return (BuilderType) zzaZ(bArr, 0, bArr.length);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaI, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaZ(byte[] bArr, int i2, int i3) throws zzihu {
        try {
            zzigb zzigbVarZzJ = zzigb.zzJ(bArr, i2, i3, false);
            zzbe(zzigbVarZzJ);
            zzigbVarZzJ.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            x7c.o(zza("byte array"), e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: zzaJ, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaY(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (BuilderType) zzaX(bArr, 0, bArr.length, zzigmVar);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaK, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaX(byte[] bArr, int i2, int i3, zzigm zzigmVar) throws zzihu {
        try {
            zzigb zzigbVarZzJ = zzigb.zzJ(bArr, i2, i3, false);
            zzbd(zzigbVarZzJ, zzigmVar);
            zzigbVarZzJ.zzb(0);
            return this;
        } catch (zzihu e) {
            throw e;
        } catch (IOException e2) {
            x7c.o(zza("byte array"), e2);
            return null;
        }
    }

    public BuilderType zzaL(InputStream inputStream) throws IOException {
        zzigb zzigbVarZzI = zzigb.zzI(inputStream, 4096);
        zzbe(zzigbVarZzI);
        zzigbVarZzI.zzb(0);
        return this;
    }

    public BuilderType zzaM(InputStream inputStream, zzigm zzigmVar) throws IOException {
        zzigb zzigbVarZzI = zzigb.zzI(inputStream, 4096);
        zzbd(zzigbVarZzI, zzigmVar);
        zzigbVarZzI.zzb(0);
        return this;
    }

    public boolean zzaN(InputStream inputStream, zzigm zzigmVar) throws IOException {
        int i2 = inputStream.read();
        if (i2 == -1) {
            return false;
        }
        int iZzN = zzigb.zzN(i2, inputStream);
        if (iZzN >= 0) {
            zzaM(new zzife(inputStream, iZzN), zzigmVar);
            return true;
        }
        x7c.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return false;
    }

    public boolean zzaO(InputStream inputStream) throws IOException {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        return zzaN(inputStream, zzigm.zza);
    }

    /* JADX INFO: renamed from: zzaP, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaU(zziii zziiiVar) {
        return (BuilderType) zzaQ((zzifg) zziiiVar);
    }

    public abstract BuilderType zzaQ(MessageType messagetype);

    public /* bridge */ /* synthetic */ zziih zzaV(InputStream inputStream, zzigm zzigmVar) throws IOException {
        zzaM(inputStream, zzigmVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zziih zzaW(InputStream inputStream) throws IOException {
        zzaL(inputStream);
        return this;
    }

    public /* bridge */ /* synthetic */ zziih zzbb(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        zzaG(zzifxVar, zzigmVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zziih zzbc(zzifx zzifxVar) throws zzihu {
        zzaF(zzifxVar);
        return this;
    }
}
