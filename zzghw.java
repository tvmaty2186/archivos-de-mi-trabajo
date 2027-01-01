package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzghw extends zzgho {
    private final ExecutorService zzb;
    private final zzghv zzc;
    private final zzgvq zzd;

    public zzghw(File file, ExecutorService executorService, zzghv zzghvVar, zzgvq zzgvqVar) {
        super(file);
        this.zzb = executorService;
        this.zzc = zzghvVar;
        this.zzd = zzgvqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgho
    public final zu5 zza() {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzght
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzgho
    public final zu5 zzb(final Object obj) {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzghs
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.zza.zzd(obj);
                return null;
            }
        }, this.zzb);
    }

    public final /* synthetic */ Object zzc() {
        Object objApply;
        Object objZzb;
        synchronized (this) {
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.zza);
                        try {
                            objZzb = this.zzc.zzb(fileInputStream);
                            fileInputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IOException e) {
                        objApply = this.zzd.apply(new zzghr(e));
                        return objApply;
                    }
                } catch (FileNotFoundException unused) {
                    objApply = this.zzc.zzc();
                    return objApply;
                }
            } catch (zzghr e2) {
                objApply = this.zzd.apply(e2);
                return objApply;
            }
        }
        return objZzb;
    }

    public final /* synthetic */ Void zzd(Object obj) {
        synchronized (this) {
            File file = this.zza;
            zzhcd.zzb(file);
            String parent = file.getParent();
            String name = file.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 5);
            sb.append(name);
            sb.append(".temp");
            File file2 = new File(parent, sb.toString());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    this.zzc.zza(obj, fileOutputStream);
                    fileOutputStream.close();
                    if (!file2.renameTo(this.zza)) {
                        throw new IOException("Failed to rename file.");
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                file2.delete();
                throw e;
            }
        }
        return null;
    }
}
