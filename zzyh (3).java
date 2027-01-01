package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.js1;
import defpackage.l2c;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzyh extends zzabb {
    private static final Reader zzb = new zzyg();
    private static final Object zzc = new Object();
    private Object[] zzd;
    private int zze;
    private String[] zzf;
    private int[] zzg;

    public zzyh(zzvc zzvcVar) {
        super(zzb);
        this.zzd = new Object[32];
        this.zze = 0;
        this.zzf = new String[32];
        this.zzg = new int[32];
        zzB(zzvcVar);
    }

    private final String zzA(boolean z) throws IOException {
        zzE(5);
        Map.Entry entry = (Map.Entry) ((Iterator) zzy()).next();
        String str = (String) entry.getKey();
        this.zzf[this.zze - 1] = true != z ? str : "<skipped>";
        zzB(entry.getValue());
        return str;
    }

    private final void zzB(Object obj) {
        int i2 = this.zze;
        Object[] objArr = this.zzd;
        if (i2 == objArr.length) {
            int i3 = i2 + i2;
            this.zzd = Arrays.copyOf(objArr, i3);
            this.zzg = Arrays.copyOf(this.zzg, i3);
            this.zzf = (String[]) Arrays.copyOf(this.zzf, i3);
        }
        Object[] objArr2 = this.zzd;
        int i4 = this.zze;
        this.zze = i4 + 1;
        objArr2[i4] = obj;
    }

    private final String zzC(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i2 = 0;
        while (true) {
            int i3 = this.zze;
            if (i2 >= i3) {
                return sb.toString();
            }
            Object[] objArr = this.zzd;
            Object obj = objArr[i2];
            if (obj instanceof zzva) {
                i2++;
                if (i2 < i3 && (objArr[i2] instanceof Iterator)) {
                    int i4 = this.zzg[i2];
                    if (z && i4 > 0 && (i2 == i3 - 1 || i2 == i3 - 2)) {
                        i4--;
                    }
                    sb.append('[');
                    sb.append(i4);
                    sb.append(']');
                }
            } else if ((obj instanceof zzvf) && (i2 = i2 + 1) < i3 && (objArr[i2] instanceof Iterator)) {
                sb.append('.');
                String str = this.zzf[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
            i2++;
        }
    }

    private final String zzD() {
        return " at path ".concat(zzC(false));
    }

    private final void zzE(int i2) throws IOException {
        if (zzr() == i2) {
            return;
        }
        String strZza = zzabc.zza(zzr());
        String strZzD = zzD();
        String strZza2 = zzabc.zza(i2);
        StringBuilder sb = new StringBuilder(js1.d(strZza2.length() + 18, strZzD.length(), strZza));
        dv9.x(sb, "Expected ", strZza2, " but was ", strZza);
        l2c.m(sb, strZzD);
    }

    private final Object zzy() {
        return this.zzd[this.zze - 1];
    }

    private final Object zzz() {
        Object[] objArr = this.zzd;
        int i2 = this.zze - 1;
        this.zze = i2;
        Object obj = objArr[i2];
        objArr[i2] = null;
        return obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzd = new Object[]{zzc};
        this.zze = 1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final String toString() {
        return "zzyh".concat(zzD());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final void zza() throws IOException {
        zzE(1);
        zzB(((zzva) zzy()).iterator());
        this.zzg[this.zze - 1] = 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final void zzb() throws IOException {
        zzE(2);
        zzz();
        zzz();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final void zzc() throws IOException {
        zzE(3);
        zzB(((zzvf) zzy()).zzb().iterator());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final void zzd() throws IOException {
        zzE(4);
        this.zzf[this.zze - 1] = null;
        zzz();
        zzz();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final boolean zze() throws IOException {
        int iZzr = zzr();
        return (iZzr == 4 || iZzr == 2 || iZzr == 10) ? false : true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final String zzf() throws IOException {
        return zzA(false);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final String zzg() throws IOException {
        int iZzr = zzr();
        if (iZzr != 6 && iZzr != 7) {
            String strZzD = zzD();
            int length = strZzD.length();
            String strZza = zzabc.zza(iZzr);
            j2b.h(ij6.q(new StringBuilder(strZza.length() + 24 + length), "Expected STRING but was ", strZza, strZzD));
            return null;
        }
        String strZzf = ((zzvh) zzz()).zzf();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return strZzf;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final boolean zzh() throws IOException {
        zzE(8);
        boolean zZzb = ((zzvh) zzz()).zzb();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return zZzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final void zzi() throws IOException {
        zzE(9);
        zzz();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final double zzj() throws IOException {
        int iZzr = zzr();
        if (iZzr != 7 && iZzr != 6) {
            String strZzD = zzD();
            int length = strZzD.length();
            String strZza = zzabc.zza(iZzr);
            j2b.h(ij6.q(new StringBuilder(strZza.length() + 24 + length), "Expected NUMBER but was ", strZza, strZzD));
            return 0.0d;
        }
        double dZzg = ((zzvh) zzy()).zzg();
        if (!zzs() && (Double.isNaN(dZzg) || Double.isInfinite(dZzg))) {
            StringBuilder sb = new StringBuilder(String.valueOf(dZzg).length() + 33);
            sb.append("JSON forbids NaN and infinities: ");
            sb.append(dZzg);
            throw new zzabe(sb.toString());
        }
        zzz();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return dZzg;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final long zzk() throws IOException {
        int iZzr = zzr();
        if (iZzr != 7 && iZzr != 6) {
            String strZzD = zzD();
            int length = strZzD.length();
            String strZza = zzabc.zza(iZzr);
            j2b.h(ij6.q(new StringBuilder(strZza.length() + 24 + length), "Expected NUMBER but was ", strZza, strZzD));
            return 0L;
        }
        long jZzj = ((zzvh) zzy()).zzj();
        zzz();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return jZzj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final int zzl() throws IOException {
        int iZzr = zzr();
        if (iZzr != 7 && iZzr != 6) {
            String strZzD = zzD();
            int length = strZzD.length();
            String strZza = zzabc.zza(iZzr);
            j2b.h(ij6.q(new StringBuilder(strZza.length() + 24 + length), "Expected NUMBER but was ", strZza, strZzD));
            return 0;
        }
        int iZzk = ((zzvh) zzy()).zzk();
        zzz();
        int i2 = this.zze;
        if (i2 > 0) {
            int[] iArr = this.zzg;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return iZzk;
    }

    public final zzvc zzm() throws IOException {
        int iZzr = zzr();
        if (iZzr == 5 || iZzr == 2 || iZzr == 4 || iZzr == 10) {
            String strZza = zzabc.zza(iZzr);
            j2b.h(ij6.q(new StringBuilder(strZza.length() + 39), "Unexpected ", strZza, " when reading a JsonElement."));
            return null;
        }
        zzvc zzvcVar = (zzvc) zzy();
        zzn();
        return zzvcVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final void zzn() throws IOException {
        int iZzr = zzr() - 1;
        if (iZzr == 1) {
            zzb();
            return;
        }
        if (iZzr != 9) {
            if (iZzr == 3) {
                zzd();
                return;
            }
            if (iZzr == 4) {
                zzA(true);
                return;
            }
            zzz();
            int i2 = this.zze;
            if (i2 > 0) {
                int[] iArr = this.zzg;
                int i3 = i2 - 1;
                iArr[i3] = iArr[i3] + 1;
            }
        }
    }

    public final void zzo() throws IOException {
        zzE(5);
        Map.Entry entry = (Map.Entry) ((Iterator) zzy()).next();
        zzB(entry.getValue());
        zzB(new zzvh((String) entry.getKey()));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final String zzp() {
        return zzC(false);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final String zzq() {
        return zzC(true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabb
    public final int zzr() throws IOException {
        if (this.zze == 0) {
            return 10;
        }
        Object objZzy = zzy();
        if (objZzy instanceof Iterator) {
            boolean z = this.zzd[this.zze - 2] instanceof zzvf;
            Iterator it = (Iterator) objZzy;
            if (!it.hasNext()) {
                return z ? 4 : 2;
            }
            if (z) {
                return 5;
            }
            zzB(it.next());
            return zzr();
        }
        if (objZzy instanceof zzvf) {
            return 3;
        }
        if (objZzy instanceof zzva) {
            return 1;
        }
        if (!(objZzy instanceof zzvh)) {
            if (objZzy instanceof zzve) {
                return 9;
            }
            if (objZzy == zzc) {
                j2b.h("JsonReader is closed");
                return 0;
            }
            String name = objZzy.getClass().getName();
            throw new zzabe(ij6.q(new StringBuilder(name.length() + 45), "Custom JsonElement subclass ", name, " is not supported"));
        }
        zzvh zzvhVar = (zzvh) objZzy;
        if (zzvhVar.zze()) {
            return 6;
        }
        if (zzvhVar.zza()) {
            return 8;
        }
        if (zzvhVar.zzc()) {
            return 7;
        }
        l2c.o();
        return 0;
    }
}
