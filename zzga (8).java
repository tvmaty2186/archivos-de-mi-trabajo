package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import com.google.ads.interactivemedia.v3.impl.data.InstrumentationData;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.newleaf.app.android.victor.config.ExtrasKt;
import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzga {
    private final Context zza;
    private final zzub zzb;
    private final zzet zzc;
    private final zu5 zzd;

    public zzga(Context context, zzub zzubVar, TestingConfiguration testingConfiguration, zzet zzetVar, zu5 zu5Var) {
        this.zza = context;
        this.zzb = zzubVar;
        this.zzc = zzetVar;
        this.zzd = zu5Var;
    }

    public static zzga zza(final Context context, final zzub zzubVar, final TestingConfiguration testingConfiguration, final zzet zzetVar) {
        return new zzga(context, zzubVar, testingConfiguration, zzetVar, zzubVar.submit(new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzfz
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzj zzjVarZzg = zzk.zzg();
                zzjVarZzg.zze(3);
                zzjVarZzg.zza("a.3.38.0");
                zzjVarZzg.zzb(false);
                zzjVarZzg.zzc(false);
                int i2 = Build.VERSION.SDK_INT;
                Context context2 = context;
                zzub zzubVar2 = zzubVar;
                if (i2 < 30 && zzdy.zza(context2, testingConfiguration)) {
                    zzz zzzVarZzf = zzaa.zzf();
                    zzzVarZzf.zza(true);
                    zzjVarZzg.zzd((zzaa) zzzVarZzf.zzal());
                }
                try {
                    return zzpl.zzg(new zzku(context2, zzubVar2, (zzk) zzjVarZzg.zzal()));
                } catch (RuntimeException e) {
                    zzetVar.zzh(InstrumentationData.Component.SPAM_MS_PARAMETER_LOADER, InstrumentationData.Method.SETUP_AD_SHIELD, e);
                    return zzpl.zzf();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final String zze() {
        zzpl zzplVarZzf = zzpl.zzf();
        try {
            zzplVarZzf = (zzpl) this.zzd.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        if (!zzplVarZzf.zza()) {
            return ExtrasKt.KISS_TYPE_COMIC_STR;
        }
        try {
            return ((zzku) zzplVarZzf.zzb()).zza(this.zza);
        } catch (Throwable th) {
            this.zzc.zzh(InstrumentationData.Component.SPAM_MS_PARAMETER_LOADER, InstrumentationData.Method.GET_SPAM_MS_PARAMETER_FROM_ADSHIELD, th);
            return ExtrasKt.KISS_TYPE_COMIC_STR;
        }
    }

    public final String zzb(Integer num) {
        if (num == null || num.intValue() <= 0) {
            return zze();
        }
        zu5 zu5VarSubmit = this.zzb.submit(new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzfy
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zze();
            }
        });
        try {
            return (String) zu5VarSubmit.get(num.intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            this.zzc.zzh(InstrumentationData.Component.SPAM_MS_PARAMETER_LOADER, InstrumentationData.Method.GET_SPAM_MS_PARAMETER, e);
            String str = true != (e instanceof TimeoutException) ? ExtrasKt.KISS_TYPE_COMIC_STR : "17";
            zu5VarSubmit.cancel(false);
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String zzc(String str, View view, zzdx zzdxVar) {
        zzpl zzplVarZzf = zzpl.zzf();
        try {
            zzplVarZzf = (zzpl) this.zzd.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        if (!zzplVarZzf.zza()) {
            return ExtrasKt.KISS_TYPE_COMIC_STR;
        }
        try {
            zzsb zzsbVarListIterator = zzdxVar.zzb().listIterator(0);
            while (zzsbVarListIterator.hasNext()) {
                ((zzku) zzplVarZzf.zzb()).zzc((MotionEvent) zzsbVarListIterator.next());
            }
            return ((zzku) zzplVarZzf.zzb()).zzd(this.zza, "", view, null);
        } catch (Exception e) {
            zzfc.zzd("Failed to get click signal: ".concat(e.toString()));
            return true != (e instanceof TimeoutException) ? ExtrasKt.KISS_TYPE_COMIC_STR : "17";
        }
    }

    public final String zzd(View view) {
        zzpl zzplVarZzf = zzpl.zzf();
        try {
            zzplVarZzf = (zzpl) this.zzd.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        if (!zzplVarZzf.zza()) {
            return ExtrasKt.KISS_TYPE_COMIC_STR;
        }
        try {
            return ((zzku) zzplVarZzf.zzb()).zzb(this.zza, view, null);
        } catch (Exception e) {
            zzfc.zzd("Failed to get view signal: ".concat(e.toString()));
            return true != (e instanceof TimeoutException) ? ExtrasKt.KISS_TYPE_COMIC_STR : "17";
        }
    }
}
