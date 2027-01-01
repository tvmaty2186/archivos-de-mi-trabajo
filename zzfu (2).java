package com.google.android.gms.internal.play_billing;

import com.facebook.g0;
import com.google.android.gms.internal.play_billing.zzfq;
import com.google.android.gms.internal.play_billing.zzfu;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.x7c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfu<MessageType extends zzfu<MessageType, BuilderType>, BuilderType extends zzfq<MessageType, BuilderType>> extends zzeg<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzic zzc = zzic.zzc();

    public static void zzB(Class cls, zzfu zzfuVar) {
        zzfuVar.zzA();
        zzb.put(cls, zzfuVar);
    }

    private final int zza(zzhl zzhlVar) {
        return zzhi.zza().zzb(getClass()).zza(this);
    }

    private static zzfu zzb(zzfu zzfuVar, byte[] bArr, int i2, int i3, zzfh zzfhVar) throws zzgc {
        if (i3 == 0) {
            return zzfuVar;
        }
        zzfu zzfuVarZzs = zzfuVar.zzs();
        try {
            zzhl zzhlVarZzb = zzhi.zza().zzb(zzfuVarZzs.getClass());
            zzhlVarZzb.zzh(zzfuVarZzs, bArr, 0, i3, new zzej(zzfhVar));
            zzhlVarZzb.zzf(zzfuVarZzs);
            return zzfuVarZzs;
        } catch (zzgc e) {
            throw e;
        } catch (zzia e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzgc) {
                throw ((zzgc) e3.getCause());
            }
            throw new zzgc(e3);
        } catch (IndexOutOfBoundsException unused) {
            x7c.s("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzc(zzfu zzfuVar, boolean z) {
        byte bByteValue = ((Byte) zzfuVar.zzd(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzk = zzhi.zza().zzb(zzfuVar.getClass()).zzk(zzfuVar);
        if (z) {
            zzfuVar.zzd(2, true != zZzk ? null : zzfuVar, null);
        }
        return zZzk;
    }

    public static zzfu zzr(Class cls) {
        Map map = zzb;
        zzfu zzfuVar = (zzfu) map.get(cls);
        if (zzfuVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzfuVar = (zzfu) map.get(cls);
            } catch (ClassNotFoundException e) {
                l2c.q("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (zzfuVar != null) {
            return zzfuVar;
        }
        zzfu zzfuVar2 = (zzfu) ((zzfu) zzii.zze(cls)).zzd(6, null, null);
        if (zzfuVar2 != null) {
            map.put(cls, zzfuVar2);
            return zzfuVar2;
        }
        g0.e();
        return null;
    }

    public static zzfu zzt(zzfu zzfuVar, byte[] bArr) throws zzgc {
        int length = bArr.length;
        int i2 = zzfh.zzb;
        int i3 = zzei.zza;
        zzfu zzfuVarZzb = zzb(zzfuVar, bArr, 0, length, zzfh.zza);
        if (zzfuVarZzb == null || zzc(zzfuVarZzb, true)) {
            return zzfuVarZzb;
        }
        throw new zzia(zzfuVarZzb).zza();
    }

    public static zzfy zzu() {
        return zzfv.zzf();
    }

    public static zzfz zzv() {
        return zzhj.zze();
    }

    public static Object zzx(Method method, Object obj, Object... objArr) {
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

    public static Object zzy(zzhb zzhbVar, String str, Object[] objArr) {
        return new zzhk(zzhbVar, str, objArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzhi.zza().zzb(getClass()).zzj(this, (zzfu) obj);
    }

    public final int hashCode() {
        if (zzF()) {
            return zzm();
        }
        int i2 = this.zza;
        if (i2 != 0) {
            return i2;
        }
        int iZzm = zzm();
        this.zza = iZzm;
        return iZzm;
    }

    public final String toString() {
        return zzhd.zza(this, super.toString());
    }

    public final void zzA() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void zzC(int i2) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhb
    public final void zzD(zzfc zzfcVar) throws IOException {
        zzhi.zza().zzb(getClass()).zzi(this, zzfd.zza(zzfcVar));
    }

    public final boolean zzF() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public abstract Object zzd(int i2, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.play_billing.zzeg
    public final int zzi(zzhl zzhlVar) {
        if (zzF()) {
            int iZza = zzhlVar.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            j2b.h(dv9.h("serialized size must be non-negative, was ", iZza));
            return 0;
        }
        int i2 = this.zzd & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int iZza2 = zzhlVar.zza(this);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        j2b.h(dv9.h("serialized size must be non-negative, was ", iZza2));
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhc
    public final /* synthetic */ zzhb zzl() {
        return (zzfu) zzd(6, null, null);
    }

    public final int zzm() {
        return zzhi.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhb
    public final int zzn() {
        if (zzF()) {
            int iZza = zza(null);
            if (iZza >= 0) {
                return iZza;
            }
            j2b.h(dv9.h("serialized size must be non-negative, was ", iZza));
            return 0;
        }
        int i2 = this.zzd & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int iZza2 = zza(null);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        j2b.h(dv9.h("serialized size must be non-negative, was ", iZza2));
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhc
    public final boolean zzo() {
        return zzc(this, true);
    }

    public final zzfq zzp() {
        return (zzfq) zzd(5, null, null);
    }

    public final zzfq zzq() {
        zzfq zzfqVar = (zzfq) zzd(5, null, null);
        zzfqVar.zzh(this);
        return zzfqVar;
    }

    public final zzfu zzs() {
        return (zzfu) zzd(4, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzhb
    public final /* synthetic */ zzha zzw() {
        return (zzfq) zzd(5, null, null);
    }

    public final void zzz() {
        zzhi.zza().zzb(getClass()).zzf(this);
        zzA();
    }
}
