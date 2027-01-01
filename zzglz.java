package com.google.android.gms.internal.ads;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzglz extends zzglw {
    private final Map zza;
    private final zzgko zzb;
    private final DisplayMetrics zzc;

    public zzglz(zzayj zzayjVar, zzgko zzgkoVar, Map map, DisplayMetrics displayMetrics, zzgsw zzgswVar) {
        super("c0TU4lHC6C/bYaxtEE8QAGFBQIOX7tyE0z3SjGdPT1bW1Qfj9M5EcfzuP8CVO/cl", "GjUHf8W4qgMpLi/PmWNPmz4KkSyD9W0awPw3Lg5XxT0=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
        this.zzb = zzgkoVar;
        this.zza = map;
        this.zzc = displayMetrics;
    }

    private static long zzb(double d, DisplayMetrics displayMetrics) {
        return Math.round(d / ((double) displayMetrics.density));
    }

    private static boolean zzc(DisplayMetrics displayMetrics) {
        return (displayMetrics == null || displayMetrics.density == 0.0f) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr;
        Map map = this.zza;
        MotionEvent motionEvent = (MotionEvent) map.get("nv");
        try {
            DisplayMetrics displayMetrics = this.zzc;
            Object[] objArr2 = (Object[]) method.invoke("", motionEvent, displayMetrics);
            if (objArr2 == null) {
                throw null;
            }
            zzazg zzazgVarZza = zzazh.zza();
            Object obj = objArr2[0];
            if (obj != null && objArr2[1] != null) {
                zzazgVarZza.zza(((Long) obj).longValue());
                zzazgVarZza.zzb(((Long) objArr2[1]).longValue());
            }
            Object obj2 = objArr2[2];
            if (obj2 != null) {
                zzazgVarZza.zzi(((Long) obj2).longValue());
            }
            Object obj3 = objArr2[3];
            if (obj3 != null) {
                zzazgVarZza.zzf(((Long) obj3).longValue());
            }
            Object obj4 = objArr2[4];
            if (obj4 != null) {
                zzazgVarZza.zzc(((Long) obj4).longValue());
            }
            Object obj5 = objArr2[5];
            if (obj5 != null) {
                zzazgVarZza.zzh(((Long) obj5).longValue() != 0 ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
            }
            Object obj6 = objArr2[6];
            if (obj6 != null) {
                zzazgVarZza.zzk(((Long) obj6).longValue());
            }
            Object obj7 = objArr2[7];
            if (obj7 != null) {
                zzazgVarZza.zzj(((Long) obj7).longValue());
            }
            Object obj8 = objArr2[8];
            if (obj8 != null) {
                zzazgVarZza.zzl(((Long) obj8).longValue() != 0 ? zzazv.ENUM_TRUE : zzazv.ENUM_FALSE);
            }
            synchronized (zzayjVar) {
                try {
                    Method methodZzc = this.zzb.zzc("pDhnvyaBDukinBXEI62QosMjGrhZA5oC5BLbshq7BPBaZdUQ+Zk6vmntKPHVJRvU", "qKXwzXGF9Ij9Y7Vc/UEAIoTV3WJcIgBae3Cihs9xPIc=");
                    if (methodZzc == null || (objArr = (Object[]) methodZzc.invoke("", (MotionEvent) map.get("nv"), displayMetrics)) == null) {
                        throw null;
                    }
                    Object obj9 = objArr[0];
                    if (obj9 != null) {
                        zzayjVar.zzh(((Long) obj9).longValue());
                    }
                    Object obj10 = objArr[1];
                    if (obj10 != null) {
                        zzayjVar.zzi(((Long) obj10).longValue());
                    }
                    Object obj11 = objArr[2];
                    if (obj11 != null) {
                        zzayjVar.zzj(((Long) obj11).longValue());
                    }
                    Object obj12 = objArr[3];
                    if (obj12 != null) {
                        zzayjVar.zzv(((Long) obj12).longValue());
                    }
                    Object obj13 = objArr[4];
                    if (obj13 != null) {
                        zzayjVar.zzw(((Long) obj13).longValue());
                    }
                    zzgjg zzgjgVar = (zzgjg) map.get("oe");
                    if (zzgjgVar != null) {
                        long j = zzgjgVar.zza;
                        if (j > 0) {
                            zzayjVar.zzz(j);
                        }
                        long j2 = zzgjgVar.zzb;
                        if (j2 > 0) {
                            zzayjVar.zzy(j2);
                        }
                        long j3 = zzgjgVar.zzc;
                        if (j3 > 0) {
                            zzayjVar.zzx(j3);
                        }
                        long j4 = zzgjgVar.zzd;
                        if (j4 > 0) {
                            zzayjVar.zzA(j4);
                        }
                    }
                    zzgjg zzgjgVar2 = (zzgjg) map.get("oe");
                    if (zzgjgVar2 != null && zzgjgVar2.zza != 0 && zzc(displayMetrics)) {
                        double d = zzgjgVar2.zze;
                        if (displayMetrics == null) {
                            throw null;
                        }
                        zzazgVarZza.zzn(zzb(d, displayMetrics));
                        zzazgVarZza.zzo(zzb(zzgjgVar2.zzh - zzgjgVar2.zzf, displayMetrics));
                        zzazgVarZza.zzp(zzb(zzgjgVar2.zzi - zzgjgVar2.zzg, displayMetrics));
                        zzazgVarZza.zzs(zzb(zzgjgVar2.zzf, displayMetrics));
                        zzazgVarZza.zzt(zzb(zzgjgVar2.zzg, displayMetrics));
                        MotionEvent motionEvent2 = (MotionEvent) map.get("nv");
                        if (motionEvent2 != null) {
                            long jZzb = zzb(((zzgjgVar2.zzf - zzgjgVar2.zzh) + motionEvent2.getRawX()) - motionEvent2.getX(), displayMetrics);
                            if (jZzb != 0) {
                                zzazgVarZza.zzq(jZzb);
                            }
                            long jZzb2 = zzb(((zzgjgVar2.zzg - zzgjgVar2.zzi) + motionEvent2.getRawY()) - motionEvent2.getY(), displayMetrics);
                            if (jZzb2 != 0) {
                                zzazgVarZza.zzr(jZzb2);
                            }
                        }
                    }
                    zzayjVar.zzM(zzazgVarZza);
                    zzgjh[] zzgjhVarArr = (zzgjh[]) map.get("ro");
                    if (zzgjhVarArr != null && zzc(displayMetrics)) {
                        for (int i2 = 0; i2 <= zzgjhVarArr.length - 2; i2++) {
                            zzgjh zzgjhVar = zzgjhVarArr[i2];
                            zzazg zzazgVarZza2 = zzazh.zza();
                            double d2 = zzgjhVar.zza;
                            if (displayMetrics == null) {
                                throw null;
                            }
                            zzazgVarZza2.zza(zzb(d2, displayMetrics));
                            zzazgVarZza2.zzb(zzb(zzgjhVar.zzb, displayMetrics));
                            zzayjVar.zzN((zzazh) zzazgVarZza2.zzbu());
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } catch (Throwable th2) {
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            throw th2;
        }
    }
}
