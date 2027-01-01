package com.google.ads.interactivemedia.v3.internal;

import com.facebook.g0;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.zg0;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzyj extends zzabd {
    private static final Writer zza = new zzyi();
    private static final zzvh zzb = new zzvh("closed");
    private final List zzc;
    private String zzd;
    private zzvc zze;

    public zzyj() {
        super(zza);
        this.zzc = new ArrayList();
        this.zze = zzve.zza;
    }

    private final zzvc zzv() {
        List list = this.zzc;
        return (zzvc) list.get(list.size() - 1);
    }

    private final void zzw(zzvc zzvcVar) {
        if (this.zzd != null) {
            if (!(zzvcVar instanceof zzve) || zzu()) {
                ((zzvf) zzv()).zza(this.zzd, zzvcVar);
            }
            this.zzd = null;
            return;
        }
        if (this.zzc.isEmpty()) {
            this.zze = zzvcVar;
            return;
        }
        zzvc zzvcVarZzv = zzv();
        if (zzvcVarZzv instanceof zzva) {
            ((zzva) zzvcVarZzv).zza(zzvcVar);
        } else {
            g0.e();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        List list = this.zzc;
        if (list.isEmpty()) {
            list.add(zzb);
        } else {
            ho3.h("Incomplete document");
        }
    }

    public final zzvc zza() {
        List list = this.zzc;
        if (list.isEmpty()) {
            return this.zze;
        }
        j2b.h("Expected one JSON element but was ".concat(list.toString()));
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzb() throws IOException {
        zzva zzvaVar = new zzva();
        zzw(zzvaVar);
        this.zzc.add(zzvaVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzc() throws IOException {
        List list = this.zzc;
        if (list.isEmpty() || this.zzd != null) {
            g0.e();
            return null;
        }
        if (zzv() instanceof zzva) {
            list.remove(list.size() - 1);
            return this;
        }
        g0.e();
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzd() throws IOException {
        zzvf zzvfVar = new zzvf();
        zzw(zzvfVar);
        this.zzc.add(zzvfVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zze() throws IOException {
        List list = this.zzc;
        if (list.isEmpty() || this.zzd != null) {
            g0.e();
            return null;
        }
        if (zzv() instanceof zzvf) {
            list.remove(list.size() - 1);
            return this;
        }
        g0.e();
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzf(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.zzc.isEmpty() || this.zzd != null) {
            j2b.h("Did not expect a name");
            return null;
        }
        if (zzv() instanceof zzvf) {
            this.zzd = str;
            return this;
        }
        j2b.h("Please begin an object before writing a name.");
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzg(String str) throws IOException {
        if (str == null) {
            zzw(zzve.zza);
            return this;
        }
        zzw(new zzvh(str));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzh(boolean z) throws IOException {
        zzw(new zzvh(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzi(Boolean bool) throws IOException {
        if (bool == null) {
            zzw(zzve.zza);
            return this;
        }
        zzw(new zzvh(bool));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzj(double d) throws IOException {
        if (zzo() || !(Double.isNaN(d) || Double.isInfinite(d))) {
            zzw(new zzvh(Double.valueOf(d)));
            return this;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 33);
        sb.append("JSON forbids NaN and infinities: ");
        sb.append(d);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzk(long j) throws IOException {
        zzw(new zzvh(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzl(Number number) throws IOException {
        if (number == null) {
            zzw(zzve.zza);
            return this;
        }
        if (!zzo()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                zg0.p("JSON forbids NaN and infinities: ".concat(number.toString()));
                return null;
            }
        }
        zzw(new zzvh(number));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd
    public final zzabd zzm() throws IOException {
        zzw(zzve.zza);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabd, java.io.Flushable
    public final void flush() throws IOException {
    }
}
