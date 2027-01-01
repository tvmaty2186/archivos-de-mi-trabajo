package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzioq implements Iterator, Closeable, zzavm {
    private static final zzavl zza = new zziop("eof ");
    protected zzavi zzb;
    protected zzior zzc;
    zzavl zzd = null;
    long zze = 0;
    long zzf = 0;
    private final List zzg = new ArrayList();

    static {
        zziox.zzb(zzioq.class);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzavl zzavlVar = this.zzd;
        if (zzavlVar == zza) {
            return false;
        }
        if (zzavlVar != null) {
            return true;
        }
        try {
            this.zzd = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.zzd = zza;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("[");
        int i2 = 0;
        while (true) {
            List list = this.zzg;
            if (i2 >= list.size()) {
                sb.append("]");
                return sb.toString();
            }
            if (i2 > 0) {
                sb.append(";");
            }
            sb.append(((zzavl) list.get(i2)).toString());
            i2++;
        }
    }

    public final List zzc() {
        return (this.zzc == null || this.zzd == zza) ? this.zzg : new zziow(this.zzg, this);
    }

    public final void zzd(zzior zziorVar, long j, zzavi zzaviVar) throws IOException {
        this.zzc = zziorVar;
        this.zze = zziorVar.zzc();
        zziorVar.zzd(zziorVar.zzc() + j);
        this.zzf = zziorVar.zzc();
        this.zzb = zzaviVar;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzavl next() {
        zzavl zzavlVarZzb;
        zzavl zzavlVar = this.zzd;
        if (zzavlVar != null && zzavlVar != zza) {
            this.zzd = null;
            return zzavlVar;
        }
        zzior zziorVar = this.zzc;
        if (zziorVar == null || this.zze >= this.zzf) {
            this.zzd = zza;
            gha.e();
            return null;
        }
        try {
            synchronized (zziorVar) {
                this.zzc.zzd(this.zze);
                zzavlVarZzb = this.zzb.zzb(this.zzc, this);
                this.zze = this.zzc.zzc();
            }
            return zzavlVarZzb;
        } catch (EOFException unused) {
            gha.e();
            return null;
        } catch (IOException unused2) {
            gha.e();
            return null;
        }
    }

    public void close() throws IOException {
    }
}
