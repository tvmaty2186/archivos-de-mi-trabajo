package com.google.android.gms.internal.ads;

import com.facebook.g0;
import com.google.android.gms.internal.ads.zzigw;
import com.google.android.gms.internal.ads.zzihc;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzihc<MessageT extends zzihc<MessageT, BuilderT>, BuilderT extends zzigw<MessageT, BuilderT>> extends zzifg<MessageT, BuilderT> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static final ConcurrentMap<Class<?>, Object> zzd = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzc = -1;
    protected zzijl zzt = zzijl.zza();

    public static <ContainingType extends zziii, ExtensionT> zziha<ContainingType, ExtensionT> zzbA(ContainingType containingtype, zziii zziiiVar, zzihh zzihhVar, int i2, zzijx zzijxVar, boolean z, Class cls) {
        return new zziha<>(containingtype, zziit.zzd(), zziiiVar, new zzigz(zzihhVar, i2, zzijxVar, true, z), cls);
    }

    public static Method zzbB(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            int length = name.length();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + length + 43 + 2);
            dv9.x(sb, "Generated message class \"", name, "\" missing method \"", str);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public static Object zzbC(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            x7c.o("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            x7c.o("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static zzihk zzbD() {
        return zzihd.zzd();
    }

    public static zzihk zzbE(zzihk zzihkVar) {
        int size = zzihkVar.size();
        return zzihkVar.zzh(size + size);
    }

    public static zzihn zzbF() {
        return zziia.zzg();
    }

    public static zzihn zzbG(zzihn zzihnVar) {
        int size = zzihnVar.size();
        return zzihnVar.zzh(size + size);
    }

    public static zzihj zzbH() {
        return zzigt.zzd();
    }

    public static zzihj zzbI(zzihj zzihjVar) {
        int size = zzihjVar.size();
        return zzihjVar.zzh(size + size);
    }

    public static zzihf zzbJ() {
        return zzigj.zzd();
    }

    public static zzihf zzbK(zzihf zzihfVar) {
        int size = zzihfVar.size();
        return zzihfVar.zzh(size + size);
    }

    public static zzihe zzbL() {
        return zzifn.zzd();
    }

    public static zzihe zzbM(zzihe zziheVar) {
        int size = zziheVar.size();
        return zziheVar.zzh(size + size);
    }

    public static <E> zziho<E> zzbN() {
        return zziit.zzd();
    }

    public static <E> zziho<E> zzbO(zziho<E> zzihoVar) {
        int size = zzihoVar.size();
        return zzihoVar.zzh(size + size);
    }

    public static <T extends zzihc<T, ?>> T zzbP(T t, zzigb zzigbVar, zzigm zzigmVar) throws zzihu {
        T t2 = (T) t.zzbg();
        try {
            zziiz zziizVarZzb = zziis.zza().zzb(t2.getClass());
            zziizVarZzb.zzg(t2, zzigc.zza(zzigbVar), zzigmVar);
            zziizVarZzb.zzk(t2);
            return t2;
        } catch (zzihu e) {
            if (e.zzb()) {
                throw new zzihu(e);
            }
            throw e;
        } catch (zzijj e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzihu) {
                throw ((zzihu) e3.getCause());
            }
            throw new zzihu(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzihu) {
                throw ((zzihu) e4.getCause());
            }
            throw e4;
        }
    }

    public static <T extends zzihc<T, ?>> T zzbQ(T t, zzigb zzigbVar) throws zzihu {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        return (T) zzbP(t, zzigbVar, zzigm.zza);
    }

    public static <T extends zzihc<T, ?>> T zzbR(T t, ByteBuffer byteBuffer, zzigm zzigmVar) throws zzihu {
        zzigb zzigbVarZzJ;
        if (byteBuffer.hasArray()) {
            zzigbVarZzJ = zzigb.zzJ(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            zzigbVarZzJ = zzigb.zzJ(bArr, 0, iRemaining, true);
        }
        T t2 = (T) zzca(t, zzigbVarZzJ, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbS(T t, ByteBuffer byteBuffer) throws zzihu {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        return (T) zzbR(t, byteBuffer, zzigm.zza);
    }

    public static <T extends zzihc<T, ?>> T zzbT(T t, zzifx zzifxVar) throws zzihu {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        T t2 = (T) zzbU(t, zzifxVar, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbU(T t, zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzj(t, zzifxVar, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbV(T t, byte[] bArr) throws zzihu {
        int length = bArr.length;
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        T t2 = (T) zzh(t, bArr, 0, length, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbW(T t, byte[] bArr, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzh(t, bArr, 0, bArr.length, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbX(T t, InputStream inputStream) throws zzihu {
        zzigb zzigbVarZzI = zzigb.zzI(inputStream, 4096);
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        T t2 = (T) zzbP(t, zzigbVarZzI, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbY(T t, InputStream inputStream, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzbP(t, zzigb.zzI(inputStream, 4096), zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzbZ(T t, zzigb zzigbVar) throws zzihu {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        return (T) zzca(t, zzigbVar, zzigm.zza);
    }

    public static <T extends zzihc<T, ?>> zziiq<T> zzbt(Class<T> cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            zzbu(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            j2b.h("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof zziiq) {
            return (zziiq) obj;
        }
        zzigx zzigxVar = new zzigx((zzihc) obj);
        return concurrentMap.replace((Class<?>) cls, obj, zzigxVar) ? zzigxVar : (zziiq) concurrentMap.get(cls);
    }

    public static <T extends zzihc> T zzbu(Class<T> cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object objZzbx = concurrentMap.get(cls);
        if (objZzbx == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                objZzbx = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                l2c.q("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (objZzbx == null) {
            objZzbx = ((zzigw) ((zzihc) zzijr.zza(cls)).zzde(zzihb.NEW_BUILDER, null, null)).zzbx();
            if (objZzbx == null) {
                g0.e();
                return null;
            }
            concurrentMap.put(cls, objZzbx);
        }
        return objZzbx instanceof zzihc ? (T) objZzbx : (T) ((zzigx) objZzbx).zzc();
    }

    public static <T extends zzihc<T, ?>> void zzbv(Class<T> cls, T t) {
        t.zzaY();
        zzd.put(cls, t);
    }

    public static Object zzbx(zziii zziiiVar, String str, Object[] objArr) {
        return new zziiu(zziiiVar, str, objArr);
    }

    public static <ContainingType extends zziii, ExtensionT> zziha<ContainingType, ExtensionT> zzbz(ContainingType containingtype, ExtensionT extensiont, zziii zziiiVar, zzihh zzihhVar, int i2, zzijx zzijxVar, Class cls) {
        return new zziha<>(containingtype, extensiont, zziiiVar, new zzigz(zzihhVar, i2, zzijxVar, false, false), cls);
    }

    private void zzc() {
        if (this.zzt == zzijl.zza()) {
            this.zzt = zzijl.zzb();
        }
    }

    public static <T extends zzihc<T, ?>> T zzca(T t, zzigb zzigbVar, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzbP(t, zzigbVar, zzigmVar);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzcb(T t, InputStream inputStream) throws zzihu {
        int i2 = zzigm.zzb;
        int i3 = zzifk.zza;
        T t2 = (T) zzk(t, inputStream, zzigm.zza);
        zzi(t2);
        return t2;
    }

    public static <T extends zzihc<T, ?>> T zzcc(T t, InputStream inputStream, zzigm zzigmVar) throws zzihu {
        T t2 = (T) zzk(t, inputStream, zzigmVar);
        zzi(t2);
        return t2;
    }

    private int zzd(zziiz<?> zziizVar) {
        if (zziizVar != null) {
            return zziizVar.zze(this);
        }
        return zziis.zza().zzb(getClass()).zze(this);
    }

    private static <MessageT extends zzigy<MessageT, BuilderT>, BuilderT, T> zziha<MessageT, T> zze(zzigk<MessageT, T> zzigkVar) {
        return (zziha) zzigkVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzihc<T, ?>> boolean zzg(T t, boolean z) {
        Object objZzde = t.zzde(zzihb.GET_MEMOIZED_IS_INITIALIZED, null, null);
        if (objZzde == null) {
            return true;
        }
        if (objZzde instanceof Byte) {
            byte bByteValue = ((Byte) objZzde).byteValue();
            if (bByteValue == 1) {
                return true;
            }
            if (bByteValue == 0) {
                return false;
            }
        }
        boolean zZzl = zziis.zza().zzb(t.getClass()).zzl(t);
        if (z) {
            t.zzde(zzihb.SET_MEMOIZED_IS_INITIALIZED, true != zZzl ? null : t, null);
        }
        return zZzl;
    }

    private static <T extends zzihc<T, ?>> T zzh(T t, byte[] bArr, int i2, int i3, zzigm zzigmVar) throws zzihu {
        if (i3 == 0) {
            return t;
        }
        T t2 = (T) t.zzbg();
        try {
            zziiz zziizVarZzb = zziis.zza().zzb(t2.getClass());
            zziizVarZzb.zzj(t2, bArr, i2, i2 + i3, new zzifl(zzigmVar));
            zziizVarZzb.zzk(t2);
            return t2;
        } catch (zzihu e) {
            if (e.zzb()) {
                throw new zzihu(e);
            }
            throw e;
        } catch (zzijj e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzihu) {
                throw ((zzihu) e3.getCause());
            }
            throw new zzihu(e3);
        } catch (IndexOutOfBoundsException unused) {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    private static <T extends zzihc<T, ?>> T zzi(T t) throws zzihu {
        if (t == null || t.zzbi()) {
            return t;
        }
        throw t.zzaU().zza();
    }

    private static <T extends zzihc<T, ?>> T zzj(T t, zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        zzigb zzigbVarZzm = zzifxVar.zzm();
        T t2 = (T) zzbP(t, zzigbVarZzm, zzigmVar);
        zzigbVarZzm.zzb(0);
        return t2;
    }

    private static <T extends zzihc<T, ?>> T zzk(T t, InputStream inputStream, zzigm zzigmVar) throws zzihu {
        try {
            int i2 = inputStream.read();
            if (i2 == -1) {
                return null;
            }
            zzigb zzigbVarZzI = zzigb.zzI(new zzife(inputStream, zzigb.zzN(i2, inputStream)), 4096);
            T t2 = (T) zzbP(t, zzigbVarZzI, zzigmVar);
            zzigbVarZzI.zzb(0);
            return t2;
        } catch (zzihu e) {
            if (e.zzb()) {
                throw new zzihu(e);
            }
            throw e;
        } catch (IOException e2) {
            throw new zzihu(e2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zziis.zza().zzb(getClass()).zzb(this, (zzihc) obj);
    }

    public int hashCode() {
        if (zzaX()) {
            return zzbh();
        }
        if (zzbc()) {
            zzba(zzbh());
        }
        return zzaZ();
    }

    public String toString() {
        return zziik.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzifg
    public final int zzaQ() {
        return this.zzc & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzifg
    public void zzaR(int i2) {
        if (i2 >= 0) {
            this.zzc = i2 | (this.zzc & Integer.MIN_VALUE);
        } else {
            j2b.h(jl5.j(new StringBuilder(String.valueOf(i2).length() + 42), "serialized size must be non-negative, was ", i2));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzifg
    public int zzaT(zziiz zziizVar) {
        if (zzaX()) {
            int iZzd = zzd(zziizVar);
            if (iZzd >= 0) {
                return iZzd;
            }
            j2b.h(jl5.j(new StringBuilder(String.valueOf(iZzd).length() + 42), "serialized size must be non-negative, was ", iZzd));
            return 0;
        }
        if (zzaQ() != Integer.MAX_VALUE) {
            return zzaQ();
        }
        int iZzd2 = zzd(zziizVar);
        zzaR(iZzd2);
        return iZzd2;
    }

    public final boolean zzaX() {
        return this.zzc < 0;
    }

    public final void zzaY() {
        this.zzc &= Integer.MAX_VALUE;
    }

    public final int zzaZ() {
        return this.zzq;
    }

    public final void zzba(int i2) {
        this.zzq = i2;
    }

    public final void zzbb() {
        this.zzq = 0;
    }

    public final boolean zzbc() {
        return zzaZ() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public final zziiq<MessageT> zzbd() {
        return zzbt(getClass());
    }

    @Override // com.google.android.gms.internal.ads.zziij
    /* JADX INFO: renamed from: zzbe, reason: merged with bridge method [inline-methods] */
    public final MessageT zzbw() {
        return (MessageT) zzbu(getClass());
    }

    @Override // com.google.android.gms.internal.ads.zziii
    /* JADX INFO: renamed from: zzbf, reason: merged with bridge method [inline-methods] */
    public final BuilderT zzcZ() {
        return (BuilderT) zzde(zzihb.NEW_BUILDER, null, null);
    }

    public final MessageT zzbg() {
        return (MessageT) zzde(zzihb.NEW_MUTABLE_INSTANCE, null, null);
    }

    public final int zzbh() {
        return zziis.zza().zzb(getClass()).zzc(this);
    }

    @Override // com.google.android.gms.internal.ads.zziij
    public final boolean zzbi() {
        return zzg(this, true);
    }

    public final boolean zzbj(int i2, zzigb zzigbVar) throws IOException {
        if ((i2 & 7) == 4) {
            return false;
        }
        zzc();
        return this.zzt.zzl(i2, zzigbVar);
    }

    public final void zzbk(int i2, int i3) {
        zzc();
        zzijl zzijlVar = this.zzt;
        zzijlVar.zze();
        if (i2 != 0) {
            zzijlVar.zzk(i2 << 3, Long.valueOf(i3));
        } else {
            zg0.p("Zero is not a valid field number.");
        }
    }

    public final void zzbl(int i2, zzifx zzifxVar) {
        zzc();
        zzijl zzijlVar = this.zzt;
        zzijlVar.zze();
        if (i2 != 0) {
            zzijlVar.zzk((i2 << 3) | 2, zzifxVar);
        } else {
            zg0.p("Zero is not a valid field number.");
        }
    }

    public final void zzbm() {
        zziis.zza().zzb(getClass()).zzk(this);
        zzaY();
    }

    public final <Message2T extends zzihc<Message2T, Builder2T>, Builder2T extends zzigw<Message2T, Builder2T>> Builder2T zzbn() {
        return (Builder2T) zzde(zzihb.NEW_BUILDER, null, null);
    }

    public final <Message2T extends zzihc<Message2T, Builder2T>, Builder2T extends zzigw<Message2T, Builder2T>> Builder2T zzbo(Message2T message2t) {
        Builder2T builder2t = (Builder2T) zzbn();
        builder2t.zzbo(message2t);
        return builder2t;
    }

    /* JADX INFO: renamed from: zzbp, reason: merged with bridge method [inline-methods] */
    public final BuilderT zzcd() {
        BuilderT buildert = (BuilderT) zzde(zzihb.NEW_BUILDER, null, null);
        buildert.zzbo(this);
        return buildert;
    }

    public final void zzbq() {
        zzaR(Integer.MAX_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public int zzbr() {
        return zzaT(null);
    }

    public final Object zzbs() throws Exception {
        return zzde(zzihb.BUILD_MESSAGE_INFO, null, null);
    }

    public final void zzby(zzijl zzijlVar) {
        this.zzt = zzijl.zzc(this.zzt, zzijlVar);
    }

    @Override // com.google.android.gms.internal.ads.zziii
    public void zzcY(zzigh zzighVar) throws IOException {
        zziis.zza().zzb(getClass()).zzf(this, zzigi.zza(zzighVar));
    }

    public abstract Object zzde(zzihb zzihbVar, Object obj, Object obj2);
}
