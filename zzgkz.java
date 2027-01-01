package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import defpackage.zu5;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgkz extends zzglw {
    private final Map zza;
    private final Context zzb;
    private final zzggx zzc;
    private final zzgsw zzd;
    private final long zze;
    private final long zzf;

    public zzgkz(zzayj zzayjVar, zzgko zzgkoVar, Map map, Context context, zzggx zzggxVar, zzgfx zzgfxVar, zzgsw zzgswVar) {
        super("kXv0ENGOypCSvw/QoVNHw70O+PaytBAWRDd5U4noknAjfuV1QTZ/52HgaGUZXFee", "O9fx1nhHvikvIrQ//tjUB0SSdZu8nQq/4KiqLm3acrQ=", zzayjVar, zzgkoVar, zzgswVar.zza(113));
        this.zzb = context;
        this.zza = map;
        this.zzc = zzggxVar;
        this.zzd = zzgswVar;
        this.zze = zzgfxVar.zzl();
        this.zzf = zzgfxVar.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        String strEncodeToString;
        zzazk zzazkVar;
        Object[] objArr = (Object[]) method.invoke("", this.zzb, Integer.valueOf(this.zzc.ordinal()));
        objArr.getClass();
        String strZzd = "E";
        try {
            zu5 zu5Var = (zu5) this.zza.get("gs");
            if (zu5Var != null && ((Build.VERSION.SDK_INT < 31 || zu5Var.isDone()) && (zzazkVar = (zzazk) zu5Var.get(this.zze, TimeUnit.MILLISECONDS)) != null && zzazkVar.zzd().length() > 1)) {
                strZzd = zzazkVar.zzd();
            }
        } catch (ClassCastException | ExecutionException unused) {
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
        } catch (TimeoutException unused3) {
            this.zzd.zzb(128);
        }
        if (strZzd.equals("E")) {
            try {
                zu5 zu5Var2 = (zu5) this.zza.get("ai");
                if (zu5Var2 != null) {
                    String str = (String) zu5Var2.get(this.zzf, TimeUnit.MILLISECONDS);
                    if (!zzgwq.zzc(str)) {
                        strZzd = str;
                    }
                }
            } catch (ClassCastException | ExecutionException unused4) {
            } catch (InterruptedException unused5) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused6) {
                this.zzd.zzb(129);
            }
        }
        Boolean bool = (Boolean) objArr[5];
        Long l = (Long) objArr[6];
        synchronized (zzayjVar) {
            try {
                Object obj = objArr[4];
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    strEncodeToString = Base64.encodeToString(zzhbw.zzn().zzi().zzj(bArr, 0, bArr.length).getBytes(StandardCharsets.UTF_8), 11);
                } else {
                    strEncodeToString = (String) obj;
                }
                zzayjVar.zzu(((Long) objArr[0]).longValue());
                zzayjVar.zzt((String) objArr[1]);
                zzayjVar.zzD((String) objArr[2]);
                zzayjVar.zzE((String) objArr[3]);
                zzayjVar.zzp(strEncodeToString);
                zzayjVar.zzo(strZzd);
                if (bool != null) {
                    zzayjVar.zzZ(bool.booleanValue() ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
                }
                if (l != null) {
                    zzazv zzazvVarZzb = zzazv.zzb(l.intValue());
                    if (zzazvVarZzb == null) {
                        throw null;
                    }
                    zzayjVar.zzal(zzazvVarZzb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
