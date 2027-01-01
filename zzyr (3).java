package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;
import defpackage.k5c;
import defpackage.v10;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzyr extends zzyt {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Method zzb;
    final /* synthetic */ zzvp zzc;
    final /* synthetic */ zzvp zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzyr(zzyx zzyxVar, String str, Field field, boolean z, Method method, zzvp zzvpVar, zzvp zzvpVar2, boolean z2, boolean z3) {
        super(str, field);
        this.zza = z;
        this.zzb = method;
        this.zzc = zzvpVar;
        this.zzd = zzvpVar2;
        this.zze = z2;
        this.zzf = z3;
        Objects.requireNonNull(zzyxVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzyt
    public final void zza(zzabd zzabdVar, Object obj) throws IllegalAccessException, IOException {
        Object objInvoke;
        if (this.zza) {
            Method method = this.zzb;
            if (method == null) {
                zzyx.zzb(obj, this.zzh);
            } else {
                zzyx.zzb(obj, method);
            }
        }
        Method method2 = this.zzb;
        if (method2 != null) {
            try {
                objInvoke = method2.invoke(obj, null);
            } catch (InvocationTargetException e) {
                String strZzb = zzaap.zzb(this.zzb, false);
                throw new zzvd(ij6.q(new StringBuilder(strZzb.length() + 25), "Accessor ", strZzb, " threw exception"), e.getCause());
            }
        } else {
            objInvoke = this.zzh.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        zzabdVar.zzf(this.zzg);
        this.zzc.write(zzabdVar, objInvoke);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzyt
    public final void zzb(zzabb zzabbVar, int i2, Object[] objArr) throws IOException, zzvg {
        Object obj = this.zzd.read(zzabbVar);
        if (obj != null || !this.zze) {
            objArr[i2] = obj;
        } else {
            String str = this.zzi;
            String strZzp = zzabbVar.zzp();
            throw new zzvg(v10.j(new StringBuilder(k5c.d(80, str) + strZzp.length()), "null is not allowed as value for record component '", str, "' of primitive type; at path ", strZzp));
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzyt
    public final void zzc(zzabb zzabbVar, Object obj) throws IllegalAccessException, IOException {
        Object obj2 = this.zzd.read(zzabbVar);
        if (obj2 == null && this.zze) {
            return;
        }
        if (this.zza) {
            zzyx.zzb(obj, this.zzh);
        } else if (this.zzf) {
            throw new zzvd("Cannot set value of 'static final' ".concat(zzaap.zzb(this.zzh, false)));
        }
        this.zzh.set(obj, obj2);
    }
}
