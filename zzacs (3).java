package com.google.ads.interactivemedia.v3.internal;

import com.facebook.g0;
import com.google.ads.interactivemedia.v3.internal.zzaco;
import com.google.ads.interactivemedia.v3.internal.zzacs;
import defpackage.l2c;
import defpackage.v10;
import defpackage.x7c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzacs<MessageType extends zzacs<MessageType, BuilderType>, BuilderType extends zzaco<MessageType, BuilderType>> extends zzabg<MessageType, BuilderType> {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected zzaey zzc = zzaey.zza();

    private final int zza(zzaem zzaemVar) {
        return zzaee.zza().zzb(getClass()).zze(this);
    }

    public static zzacs zzaC(Class cls) {
        Map map = zzd;
        zzacs zzacsVar = (zzacs) map.get(cls);
        if (zzacsVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzacsVar = (zzacs) map.get(cls);
            } catch (ClassNotFoundException e) {
                l2c.q("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (zzacsVar != null) {
            return zzacsVar;
        }
        zzacs zzacsVar2 = (zzacs) ((zzacs) zzafe.zzc(cls)).zzm(6, null, null);
        if (zzacsVar2 != null) {
            map.put(cls, zzacsVar2);
            return zzacsVar2;
        }
        g0.e();
        return null;
    }

    public static void zzaD(Class cls, zzacs zzacsVar) {
        zzacsVar.zzat();
        zzd.put(cls, zzacsVar);
    }

    public static Object zzaE(zzadx zzadxVar, String str, Object[] objArr) {
        return new zzaeg(zzadxVar, str, objArr);
    }

    public static Object zzaF(Method method, Object obj, Object... objArr) {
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

    public static zzacy zzaG() {
        return zzact.zzd();
    }

    public static zzada zzaH() {
        return zzaef.zzd();
    }

    public static zzada zzaI(zzada zzadaVar) {
        int size = zzadaVar.size();
        return zzadaVar.zzg(size + size);
    }

    public static zzacs zzaJ(zzacs zzacsVar, zzabt zzabtVar) throws zzadd {
        int i2 = zzace.zzb;
        int i3 = zzabi.zza;
        zzace zzaceVar = zzace.zza;
        zzabv zzabvVarZzl = zzabtVar.zzl();
        zzacs zzacsVarZzau = zzacsVar.zzau();
        try {
            zzaem zzaemVarZzb = zzaee.zza().zzb(zzacsVarZzau.getClass());
            zzaemVarZzb.zzg(zzacsVarZzau, zzabw.zza(zzabvVarZzl), zzaceVar);
            zzaemVarZzb.zzk(zzacsVarZzau);
            zzabvVarZzl.zzb(0);
            zzd(zzacsVarZzau);
            zzd(zzacsVarZzau);
            return zzacsVarZzau;
        } catch (zzadd e) {
            throw e;
        } catch (zzaew e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzadd) {
                throw ((zzadd) e3.getCause());
            }
            throw new zzadd(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzadd) {
                throw ((zzadd) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzacs zzaK(zzacs zzacsVar, zzabt zzabtVar, zzace zzaceVar) throws zzadd {
        zzabv zzabvVarZzl = zzabtVar.zzl();
        zzacs zzacsVarZzau = zzacsVar.zzau();
        try {
            zzaem zzaemVarZzb = zzaee.zza().zzb(zzacsVarZzau.getClass());
            zzaemVarZzb.zzg(zzacsVarZzau, zzabw.zza(zzabvVarZzl), zzaceVar);
            zzaemVarZzb.zzk(zzacsVarZzau);
            zzabvVarZzl.zzb(0);
            zzd(zzacsVarZzau);
            return zzacsVarZzau;
        } catch (zzadd e) {
            throw e;
        } catch (zzaew e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzadd) {
                throw ((zzadd) e3.getCause());
            }
            throw new zzadd(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzadd) {
                throw ((zzadd) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzacs zzaL(zzacs zzacsVar, byte[] bArr, zzace zzaceVar) throws zzadd {
        zzacs zzacsVarZzc = zzc(zzacsVar, bArr, 0, bArr.length, zzaceVar);
        zzd(zzacsVarZzc);
        return zzacsVarZzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzb(zzacs zzacsVar, boolean z) {
        byte bByteValue = ((Byte) zzacsVar.zzm(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzaee.zza().zzb(zzacsVar.getClass()).zzl(zzacsVar);
        if (z) {
            zzacsVar.zzm(2, true != zZzl ? null : zzacsVar, null);
        }
        return zZzl;
    }

    private static zzacs zzc(zzacs zzacsVar, byte[] bArr, int i2, int i3, zzace zzaceVar) throws zzadd {
        if (i3 == 0) {
            return zzacsVar;
        }
        zzacs zzacsVarZzau = zzacsVar.zzau();
        try {
            zzaem zzaemVarZzb = zzaee.zza().zzb(zzacsVarZzau.getClass());
            zzaemVarZzb.zzj(zzacsVarZzau, bArr, 0, i3, new zzabj(zzaceVar));
            zzaemVarZzb.zzk(zzacsVarZzau);
            return zzacsVarZzau;
        } catch (zzadd e) {
            throw e;
        } catch (zzaew e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzadd) {
                throw ((zzadd) e3.getCause());
            }
            throw new zzadd(e3);
        } catch (IndexOutOfBoundsException unused) {
            x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    private static zzacs zzd(zzacs zzacsVar) throws zzadd {
        if (zzacsVar == null || zzb(zzacsVar, true)) {
            return zzacsVar;
        }
        throw new zzaew(zzacsVar).zza();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzaee.zza().zzb(getClass()).zzb(this, (zzacs) obj);
    }

    public final int hashCode() {
        if (zzas()) {
            return zzav();
        }
        int i2 = this.zza;
        if (i2 != 0) {
            return i2;
        }
        int iZzav = zzav();
        this.zza = iZzav;
        return iZzav;
    }

    public final String toString() {
        return zzadz.zza(this, super.toString());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final void zzaA(zzabz zzabzVar) throws IOException {
        zzaee.zza().zzb(getClass()).zzf(this, zzaca.zza(zzabzVar));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final int zzaB() {
        if (zzas()) {
            int iZza = zza(null);
            if (iZza >= 0) {
                return iZza;
            }
            x7c.f(v10.a(iZza, 42), iZza);
            return 0;
        }
        int i2 = this.zzb & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int iZza2 = zza(null);
        if (iZza2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        x7c.f(v10.a(iZza2, 42), iZza2);
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final /* synthetic */ zzadw zzaM() {
        return (zzaco) zzm(5, null, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzady
    public final boolean zzaP() {
        return zzb(this, true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzady
    public final /* synthetic */ zzadx zzap() {
        return (zzacs) zzm(6, null, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabg
    public final int zzar(zzaem zzaemVar) {
        if (zzas()) {
            int iZze = zzaemVar.zze(this);
            if (iZze >= 0) {
                return iZze;
            }
            x7c.f(v10.a(iZze, 42), iZze);
            return 0;
        }
        int i2 = this.zzb & Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        int iZze2 = zzaemVar.zze(this);
        if (iZze2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZze2;
            return iZze2;
        }
        x7c.f(v10.a(iZze2, 42), iZze2);
        return 0;
    }

    public final boolean zzas() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    public final void zzat() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final zzacs zzau() {
        return (zzacs) zzm(4, null, null);
    }

    public final int zzav() {
        return zzaee.zza().zzb(getClass()).zzc(this);
    }

    public final void zzaw() {
        zzaee.zza().zzb(getClass()).zzk(this);
        zzat();
    }

    public final zzaco zzax() {
        return (zzaco) zzm(5, null, null);
    }

    public final zzaco zzay() {
        zzaco zzacoVar = (zzaco) zzm(5, null, null);
        zzacoVar.zzam(this);
        return zzacoVar;
    }

    public final void zzaz(int i2) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public abstract Object zzm(int i2, Object obj, Object obj2);
}
