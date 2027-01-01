package com.google.android.gms.internal.measurement;

import com.facebook.g0;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzkg.zza;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzkg<MessageType extends zzkg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzio<MessageType, BuilderType> {
    private static Map<Class<?>, zzkg<?, ?>> zzc = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzmx zzb = zzmx.zzc();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class zzb<MessageType extends zzb<MessageType, BuilderType>, BuilderType> extends zzkg<MessageType, BuilderType> implements zzlo {
        protected zzjw<zze> zzc = zzjw.zzb();

        public final zzjw<zze> zza() {
            if (this.zzc.zzf()) {
                this.zzc = (zzjw) this.zzc.clone();
            }
            return this.zzc;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zzc<T extends zzkg<T, ?>> extends zzip<T> {
        public zzc(T t) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zzd<ContainingType extends zzlm, Type> extends zzjr<ContainingType, Type> {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final enum zzf {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        private static final /* synthetic */ int[] zzh = {1, 2, 3, 4, 5, 6, 7};

        public static int[] zza() {
            return (int[]) zzh.clone();
        }
    }

    public static <T extends zzkg<?, ?>> T zza(Class<T> cls) {
        T t = (T) zzc.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzc.get(cls);
            } catch (ClassNotFoundException e) {
                l2c.q("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((zzkg) zzmz.zza(cls)).zza(zzf.zzf, (Object) null, (Object) null);
        if (t2 != null) {
            zzc.put((Class<?>) cls, t2);
            return t2;
        }
        g0.e();
        return null;
    }

    private static final <T extends zzkg<T, ?>> boolean zzb(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zzf.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZze = zzma.zza().zza(t).zze(t);
        if (z) {
            t.zza(zzf.zzb, zZze ? t : null, null);
        }
        return zZze;
    }

    public static zzkk zzcj() {
        return zzkh.zzd();
    }

    public static zzkn zzck() {
        return zzlb.zzd();
    }

    public static <E> zzkm<E> zzcl() {
        return zzmd.zzd();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzma.zza().zza(this).zzb(this, (zzkg) obj);
        }
        return false;
    }

    public int hashCode() {
        if (zzcq()) {
            return zza();
        }
        if (this.zza == 0) {
            this.zza = zza();
        }
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlo
    public final boolean j_() {
        return zzb(this, true);
    }

    public String toString() {
        return zzlr.zza(this, super.toString());
    }

    public abstract Object zza(int i2, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.zzlo
    public final /* synthetic */ zzlm zzal() {
        return (zzkg) zza(zzf.zzf, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzio
    public final void zzc(int i2) {
        if (i2 < 0) {
            j2b.h(dv9.h("serialized size must be non-negative, was ", i2));
        } else {
            this.zzd = (i2 & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzio
    public final int zzcc() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final int zzcf() {
        return zza((zzme) null);
    }

    public final <MessageType extends zzkg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> BuilderType zzcg() {
        return (BuilderType) zza(zzf.zze, (Object) null, (Object) null);
    }

    public final BuilderType zzch() {
        return (BuilderType) ((zza) zza(zzf.zze, (Object) null, (Object) null)).zza(this);
    }

    public final MessageType zzci() {
        return (MessageType) zza(zzf.zzd, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final /* synthetic */ zzlp zzcm() {
        return (zza) zza(zzf.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final /* synthetic */ zzlp zzcn() {
        return ((zza) zza(zzf.zze, (Object) null, (Object) null)).zza(this);
    }

    public final void zzco() {
        zzma.zza().zza(this).zzd(this);
        zzcp();
    }

    public final void zzcp() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final boolean zzcq() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class zze implements zzjy<zze> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzjy
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzjy
        public final zzng zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzjy
        public final zznj zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzjy
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzjy
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzjy
        public final zzlp zza(zzlp zzlpVar, zzlm zzlmVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.measurement.zzjy
        public final zzlv zza(zzlv zzlvVar, zzlv zzlvVar2) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class zza<MessageType extends zzkg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzin<MessageType, BuilderType> {
        protected MessageType zza;
        private final MessageType zzb;

        public zza(MessageType messagetype) {
            this.zzb = messagetype;
            if (messagetype.zzcq()) {
                zg0.p("Default instance must be immutable.");
                throw null;
            }
            this.zza = (MessageType) messagetype.zzci();
        }

        private final BuilderType zzb(byte[] bArr, int i2, int i3, zzjt zzjtVar) throws zzkp {
            if (!this.zza.zzcq()) {
                zzan();
            }
            try {
                zzma.zza().zza(this.zza).zza(this.zza, bArr, 0, i3, new zzit(zzjtVar));
                return this;
            } catch (zzkp e) {
                throw e;
            } catch (IOException e2) {
                x7c.o("Reading from byte array should not throw IOException.", e2);
                return null;
            } catch (IndexOutOfBoundsException unused) {
                throw zzkp.zzi();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.google.android.gms.internal.measurement.zzin
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public final BuilderType zzb(zzjk zzjkVar, zzjt zzjtVar) throws IOException {
            if (!this.zza.zzcq()) {
                zzan();
            }
            try {
                zzma.zza().zza(this.zza).zza(this.zza, zzjl.zza(zzjkVar), zzjtVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzin
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzb.zza(zzf.zze, null, null);
            zzaVar.zza = (MessageType) zzak();
            return zzaVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzlo
        public final boolean j_() {
            return zzkg.zza((zzkg) this.zza, false);
        }

        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb.equals(messagetype)) {
                return this;
            }
            if (!this.zza.zzcq()) {
                zzan();
            }
            zza(this.zza, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.measurement.zzin
        /* JADX INFO: renamed from: zzag */
        public final /* synthetic */ zzin clone() {
            return (zza) clone();
        }

        @Override // com.google.android.gms.internal.measurement.zzlp
        /* JADX INFO: renamed from: zzah, reason: merged with bridge method [inline-methods] */
        public final MessageType zzaj() {
            MessageType messagetype = (MessageType) zzak();
            if (messagetype.j_()) {
                return messagetype;
            }
            throw new zzmv(messagetype);
        }

        @Override // com.google.android.gms.internal.measurement.zzlp
        /* JADX INFO: renamed from: zzai, reason: merged with bridge method [inline-methods] */
        public MessageType zzak() {
            boolean zZzcq = this.zza.zzcq();
            MessageType messagetype = this.zza;
            if (!zZzcq) {
                return messagetype;
            }
            messagetype.zzco();
            return this.zza;
        }

        @Override // com.google.android.gms.internal.measurement.zzlo
        public final /* synthetic */ zzlm zzal() {
            return this.zzb;
        }

        public final void zzam() {
            if (this.zza.zzcq()) {
                return;
            }
            zzan();
        }

        public void zzan() {
            MessageType messagetype = (MessageType) this.zzb.zzci();
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.measurement.zzin
        public final /* synthetic */ zzin zza(byte[] bArr, int i2, int i3) throws zzkp {
            return zzb(bArr, 0, i3, zzjt.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzin
        public final /* synthetic */ zzin zza(byte[] bArr, int i2, int i3, zzjt zzjtVar) throws zzkp {
            return zzb(bArr, 0, i3, zzjtVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzin
        /* JADX INFO: renamed from: zza */
        public final /* synthetic */ zzin zzb(zzjk zzjkVar, zzjt zzjtVar) throws IOException {
            return (zza) zzb(zzjkVar, zzjtVar);
        }

        private static <MessageType> void zza(MessageType messagetype, MessageType messagetype2) {
            zzma.zza().zza(messagetype).zza(messagetype, messagetype2);
        }
    }

    private final int zzb(zzme<?> zzmeVar) {
        if (zzmeVar == null) {
            return zzma.zza().zza(this).zza(this);
        }
        return zzmeVar.zza(this);
    }

    public static /* synthetic */ boolean zza(zzkg zzkgVar, boolean z) {
        return zzb(zzkgVar, false);
    }

    private final int zza() {
        return zzma.zza().zza(this).zzb(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzio
    public final int zza(zzme zzmeVar) {
        if (zzcq()) {
            int iZzb = zzb(zzmeVar);
            if (iZzb >= 0) {
                return iZzb;
            }
            j2b.h(dv9.h("serialized size must be non-negative, was ", iZzb));
            return 0;
        }
        if (zzcc() != Integer.MAX_VALUE) {
            return zzcc();
        }
        int iZzb2 = zzb(zzmeVar);
        zzc(iZzb2);
        return iZzb2;
    }

    public final <MessageType extends zzkg<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> BuilderType zza(MessageType messagetype) {
        return (BuilderType) zzcg().zza(messagetype);
    }

    public static zzkn zza(zzkn zzknVar) {
        return zzknVar.zza(zzknVar.size() << 1);
    }

    public static <E> zzkm<E> zza(zzkm<E> zzkmVar) {
        return zzkmVar.zza(zzkmVar.size() << 1);
    }

    public static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            x7c.o("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (!(cause instanceof Error)) {
                    x7c.o("Unexpected exception thrown by generated accessor method.", cause);
                    return null;
                }
                throw ((Error) cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static Object zza(zzlm zzlmVar, String str, Object[] objArr) {
        return new zzmc(zzlmVar, str, objArr);
    }

    public static <T extends zzkg<?, ?>> void zza(Class<T> cls, T t) {
        t.zzcp();
        zzc.put(cls, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final void zza(zzjn zzjnVar) throws IOException {
        zzma.zza().zza(this).zza(this, zzjp.zza(zzjnVar));
    }
}
