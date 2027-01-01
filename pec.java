package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.internal.measurement.zzbw;
import com.google.android.gms.internal.measurement.zzbx;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzap;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzop;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzpm;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class pec extends zzbx implements adc {
    public final b a;
    public Boolean b;
    public String c;

    public pec(b bVar) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        Preconditions.checkNotNull(bVar);
        this.a = bVar;
        this.c = null;
    }

    @Override // defpackage.adc
    public final void A(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        Preconditions.checkNotNull(zzpVar.zzt);
        qec qecVar = new qec(0);
        qecVar.b = this;
        qecVar.c = zzpVar;
        F(qecVar);
    }

    @Override // defpackage.adc
    public final void C(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        Preconditions.checkNotNull(zzpVar.zzt);
        F(new qec(this, zzpVar, 6));
    }

    @Override // defpackage.adc
    public final List D(String str, String str2, boolean z, zzp zzpVar) {
        H(zzpVar);
        String str3 = zzpVar.zza;
        Preconditions.checkNotNull(str3);
        b bVar = this.a;
        try {
            List<ihc> list = (List) bVar.zzl().N(new sec(this, str3, str, str2, 1)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (ihc ihcVar : list) {
                if (z || !hhc.M0(ihcVar.c)) {
                    arrayList.add(new zzpm(ihcVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            bVar.zzj().g.c("Failed to query user properties. appId", odc.O(zzpVar.zza), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            bVar.zzj().g.c("Failed to query user properties. appId", odc.O(zzpVar.zza), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.adc
    public final void E(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        Preconditions.checkNotNull(zzpVar.zzt);
        qec qecVar = new qec(1);
        qecVar.b = this;
        qecVar.c = zzpVar;
        F(qecVar);
    }

    public final void F(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        b bVar = this.a;
        if (bVar.zzl().T()) {
            runnable.run();
        } else {
            bVar.zzl().S(runnable);
        }
    }

    public final void G(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        b bVar = this.a;
        if (zIsEmpty) {
            bVar.zzj().g.a("Measurement Service called without app package");
            m53.i("Measurement Service called without app package");
            return;
        }
        if (z) {
            try {
                if (this.b == null) {
                    this.b = Boolean.valueOf("com.google.android.gms".equals(this.c) || UidVerifier.isGooglePlayServicesUid(bVar.l.a, Binder.getCallingUid()) || GoogleSignatureVerifier.getInstance(bVar.l.a).isUidGoogleSigned(Binder.getCallingUid()));
                }
                if (this.b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                bVar.zzj().g.b("Measurement Service called with invalid calling package. appId", odc.O(str));
                throw e;
            }
        }
        if (this.c == null && GooglePlayServicesUtilLight.uidHasPackageName(bVar.l.a, Binder.getCallingUid(), str)) {
            this.c = str;
        }
        if (str.equals(this.c)) {
            return;
        }
        throw new SecurityException("Unknown calling package name '" + str + "'.");
    }

    public final void H(zzp zzpVar) {
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        G(zzpVar.zza, false);
        this.a.d0().u0(zzpVar.zzb, zzpVar.zzp);
    }

    public final void I(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        b bVar = this.a;
        if (bVar.zzl().T()) {
            runnable.run();
        } else {
            bVar.zzl().R(runnable);
        }
    }

    public final void J(zzbl zzblVar, zzp zzpVar) {
        b bVar = this.a;
        bVar.e0();
        bVar.o(zzblVar, zzpVar);
    }

    @Override // defpackage.adc
    public final List a(Bundle bundle, zzp zzpVar) {
        H(zzpVar);
        Preconditions.checkNotNull(zzpVar.zza);
        b bVar = this.a;
        if (!bVar.T().R(null, vbc.c1)) {
            try {
                return (List) bVar.zzl().N(new uec(this, zzpVar, bundle, 1)).get();
            } catch (InterruptedException | ExecutionException e) {
                bVar.zzj().g.c("Failed to get trigger URIs. appId", odc.O(zzpVar.zza), e);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) bVar.zzl().Q(new uec(this, zzpVar, bundle, 0)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            bVar.zzj().g.c("Failed to get trigger URIs. appId", odc.O(zzpVar.zza), e2);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.adc
    public final List c(String str, String str2, zzp zzpVar) {
        H(zzpVar);
        String str3 = zzpVar.zza;
        Preconditions.checkNotNull(str3);
        b bVar = this.a;
        try {
            return (List) bVar.zzl().N(new sec(this, str3, str, str2, 3)).get();
        } catch (InterruptedException | ExecutionException e) {
            bVar.zzj().g.b("Failed to get conditional user properties", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.adc
    public final List d(String str, String str2, String str3, boolean z) {
        G(str, true);
        b bVar = this.a;
        try {
            List<ihc> list = (List) bVar.zzl().N(new sec(this, str, str2, str3, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (ihc ihcVar : list) {
                if (z || !hhc.M0(ihcVar.c)) {
                    arrayList.add(new zzpm(ihcVar));
                }
            }
            return arrayList;
        } catch (InterruptedException e) {
            e = e;
            bVar.zzj().g.c("Failed to get user properties as. appId", odc.O(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e2) {
            e = e2;
            bVar.zzj().g.c("Failed to get user properties as. appId", odc.O(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.adc
    public final void f(long j, String str, String str2, String str3) {
        I(new vfa(1, j, this, str2, str3, str));
    }

    @Override // defpackage.adc
    public final List g(String str, String str2, String str3) {
        G(str, true);
        b bVar = this.a;
        try {
            return (List) bVar.zzl().N(new sec(this, str, str2, str3, 2)).get();
        } catch (InterruptedException | ExecutionException e) {
            bVar.zzj().g.b("Failed to get conditional user properties as", e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // defpackage.adc
    public final byte[] i(zzbl zzblVar, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzblVar);
        G(str, true);
        b bVar = this.a;
        pdc pdcVar = bVar.zzj().n;
        oec oecVar = bVar.l;
        pdcVar.b("Log and bundle. event", oecVar.m.c(zzblVar.zza));
        long jNanoTime = bVar.zzb().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) bVar.zzl().Q(new wv2(this, zzblVar, str)).get();
            if (bArr == null) {
                bVar.zzj().g.b("Log and bundle returned null. appId", odc.O(str));
                bArr = new byte[0];
            }
            bVar.zzj().n.d("Log and bundle processed. event, size, time_ms", oecVar.m.c(zzblVar.zza), Integer.valueOf(bArr.length), Long.valueOf((bVar.zzb().nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e) {
            e = e;
            bVar.zzj().g.d("Failed to log and bundle. appId, event, error", odc.O(str), oecVar.m.c(zzblVar.zza), e);
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            bVar.zzj().g.d("Failed to log and bundle. appId, event, error", odc.O(str), oecVar.m.c(zzblVar.zza), e);
            return null;
        }
    }

    @Override // defpackage.adc
    public final void k(zzp zzpVar, zzae zzaeVar) {
        if (this.a.T().R(null, vbc.J0)) {
            H(zzpVar);
            ky0 ky0Var = new ky0(19);
            ky0Var.b = this;
            ky0Var.c = zzpVar;
            ky0Var.d = zzaeVar;
            I(ky0Var);
        }
    }

    @Override // defpackage.adc
    public final void l(zzpm zzpmVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzpmVar);
        H(zzpVar);
        I(new ky0(this, zzpmVar, zzpVar, false, 23));
    }

    @Override // defpackage.adc
    public final void m(zzp zzpVar, Bundle bundle, edc edcVar) {
        H(zzpVar);
        String str = (String) Preconditions.checkNotNull(zzpVar.zza);
        gec gecVarZzl = this.a.zzl();
        ns4 ns4Var = new ns4();
        ns4Var.b = this;
        ns4Var.c = zzpVar;
        ns4Var.d = bundle;
        ns4Var.e = edcVar;
        ns4Var.f = str;
        gecVarZzl.R(ns4Var);
    }

    @Override // defpackage.adc
    public final void p(zzag zzagVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzagVar);
        Preconditions.checkNotNull(zzagVar.zzc);
        H(zzpVar);
        zzag zzagVar2 = new zzag(zzagVar);
        zzagVar2.zza = zzpVar.zza;
        I(new ky0(this, zzagVar2, zzpVar, false, 20));
    }

    @Override // defpackage.adc
    public final void r(zzp zzpVar) {
        H(zzpVar);
        I(new qec(this, zzpVar, 4));
    }

    @Override // defpackage.adc
    public final void s(zzp zzpVar, zzop zzopVar, hdc hdcVar) {
        b bVar = this.a;
        if (bVar.T().R(null, vbc.J0)) {
            H(zzpVar);
            String str = (String) Preconditions.checkNotNull(zzpVar.zza);
            gec gecVarZzl = bVar.zzl();
            t01 t01Var = new t01(10);
            t01Var.b = this;
            t01Var.c = str;
            t01Var.d = zzopVar;
            t01Var.e = hdcVar;
            gecVarZzl.R(t01Var);
        }
    }

    @Override // defpackage.adc
    public final void t(zzp zzpVar) {
        H(zzpVar);
        I(new qec(this, zzpVar, 3));
    }

    @Override // defpackage.adc
    public final void u(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        G(zzpVar.zza, false);
        I(new qec(this, zzpVar, 5));
    }

    @Override // defpackage.adc
    public final zzap w(zzp zzpVar) {
        H(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        b bVar = this.a;
        try {
            return (zzap) bVar.zzl().Q(new rec(1, this, zzpVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            bVar.zzj().g.c("Failed to get consent. appId", odc.O(zzpVar.zza), e);
            return new zzap(null);
        }
    }

    @Override // defpackage.adc
    public final String x(zzp zzpVar) {
        H(zzpVar);
        b bVar = this.a;
        try {
            return (String) bVar.zzl().N(new rec(2, bVar, zzpVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            bVar.zzj().g.c("Failed to get app instance id. appId", odc.O(zzpVar.zza), e);
            return null;
        }
    }

    @Override // defpackage.adc
    public final void y(zzbl zzblVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzblVar);
        H(zzpVar);
        I(new ky0(this, zzblVar, zzpVar, false, 21));
    }

    @Override // defpackage.adc
    public final void z(zzp zzpVar) {
        H(zzpVar);
        I(new qec(this, zzpVar, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzbx
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
        boolean z = false;
        Object[] objArr = 0;
        ArrayList arrayList = null;
        edc gdcVar = null;
        hdc jdcVar = null;
        switch (i2) {
            case 1:
                zzbl zzblVar = (zzbl) zzbw.zza(parcel, zzbl.CREATOR);
                zzp zzpVar = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                y(zzblVar, zzpVar);
                parcel2.writeNoException();
                return true;
            case 2:
                zzpm zzpmVar = (zzpm) zzbw.zza(parcel, zzpm.CREATOR);
                zzp zzpVar2 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                l(zzpmVar, zzpVar2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                zzp zzpVar3 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                t(zzpVar3);
                parcel2.writeNoException();
                return true;
            case 5:
                zzbl zzblVar2 = (zzbl) zzbw.zza(parcel, zzbl.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                zzbw.zzb(parcel);
                Preconditions.checkNotNull(zzblVar2);
                Preconditions.checkNotEmpty(string);
                G(string, true);
                I(new ky0(this, zzblVar2, string, false, 22));
                parcel2.writeNoException();
                return true;
            case 6:
                zzp zzpVar4 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                z(zzpVar4);
                parcel2.writeNoException();
                return true;
            case 7:
                zzp zzpVar5 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                boolean zZzc = zzbw.zzc(parcel);
                zzbw.zzb(parcel);
                H(zzpVar5);
                String str = zzpVar5.zza;
                Preconditions.checkNotNull(str);
                b bVar = this.a;
                try {
                    List<ihc> list = (List) bVar.zzl().N(new rec(objArr == true ? 1 : 0, this, str)).get();
                    ArrayList arrayList2 = new ArrayList(list.size());
                    for (ihc ihcVar : list) {
                        if (zZzc || !hhc.M0(ihcVar.c)) {
                            arrayList2.add(new zzpm(ihcVar));
                        }
                        break;
                    }
                    arrayList = arrayList2;
                } catch (InterruptedException e) {
                    e = e;
                    bVar.zzj().g.c("Failed to get user properties. appId", odc.O(zzpVar5.zza), e);
                } catch (ExecutionException e2) {
                    e = e2;
                    bVar.zzj().g.c("Failed to get user properties. appId", odc.O(zzpVar5.zza), e);
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                zzbl zzblVar3 = (zzbl) zzbw.zza(parcel, zzbl.CREATOR);
                String string2 = parcel.readString();
                zzbw.zzb(parcel);
                byte[] bArrI = i(zzblVar3, string2);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrI);
                return true;
            case 10:
                long j = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                zzbw.zzb(parcel);
                f(j, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                zzp zzpVar6 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                String strX = x(zzpVar6);
                parcel2.writeNoException();
                parcel2.writeString(strX);
                return true;
            case 12:
                zzag zzagVar = (zzag) zzbw.zza(parcel, zzag.CREATOR);
                zzp zzpVar7 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                p(zzagVar, zzpVar7);
                parcel2.writeNoException();
                return true;
            case 13:
                zzag zzagVar2 = (zzag) zzbw.zza(parcel, zzag.CREATOR);
                zzbw.zzb(parcel);
                Preconditions.checkNotNull(zzagVar2);
                Preconditions.checkNotNull(zzagVar2.zzc);
                Preconditions.checkNotEmpty(zzagVar2.zza);
                G(zzagVar2.zza, true);
                I(new y7a(this, 15, new zzag(zzagVar2), z));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                boolean zZzc2 = zzbw.zzc(parcel);
                zzp zzpVar8 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                List listD = D(string6, string7, zZzc2, zzpVar8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD);
                return true;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                boolean zZzc3 = zzbw.zzc(parcel);
                zzbw.zzb(parcel);
                List listD2 = d(string8, string9, string10, zZzc3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD2);
                return true;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                zzp zzpVar9 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                List listC = c(string11, string12, zzpVar9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listC);
                return true;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                zzbw.zzb(parcel);
                List listG = g(string13, string14, string15);
                parcel2.writeNoException();
                parcel2.writeTypedList(listG);
                return true;
            case 18:
                zzp zzpVar10 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                u(zzpVar10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzp zzpVar11 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                mo2a(bundle, zzpVar11);
                parcel2.writeNoException();
                return true;
            case 20:
                zzp zzpVar12 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                C(zzpVar12);
                parcel2.writeNoException();
                return true;
            case 21:
                zzp zzpVar13 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                zzap zzapVarW = w(zzpVar13);
                parcel2.writeNoException();
                zzbw.zzb(parcel2, zzapVarW);
                return true;
            case 24:
                zzp zzpVar14 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                Bundle bundle2 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                zzbw.zzb(parcel);
                List listA = a(bundle2, zzpVar14);
                parcel2.writeNoException();
                parcel2.writeTypedList(listA);
                return true;
            case 25:
                zzp zzpVar15 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                A(zzpVar15);
                parcel2.writeNoException();
                return true;
            case 26:
                zzp zzpVar16 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                E(zzpVar16);
                parcel2.writeNoException();
                return true;
            case 27:
                zzp zzpVar17 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzbw.zzb(parcel);
                r(zzpVar17);
                parcel2.writeNoException();
                return true;
            case 29:
                zzp zzpVar18 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzop zzopVar = (zzop) zzbw.zza(parcel, zzop.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    jdcVar = iInterfaceQueryLocalInterface instanceof hdc ? (hdc) iInterfaceQueryLocalInterface : new jdc(strongBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                }
                zzbw.zzb(parcel);
                s(zzpVar18, zzopVar, jdcVar);
                parcel2.writeNoException();
                return true;
            case 30:
                zzp zzpVar19 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                zzae zzaeVar = (zzae) zzbw.zza(parcel, zzae.CREATOR);
                zzbw.zzb(parcel);
                k(zzpVar19, zzaeVar);
                parcel2.writeNoException();
                return true;
            case 31:
                zzp zzpVar20 = (zzp) zzbw.zza(parcel, zzp.CREATOR);
                Bundle bundle3 = (Bundle) zzbw.zza(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    gdcVar = iInterfaceQueryLocalInterface2 instanceof edc ? (edc) iInterfaceQueryLocalInterface2 : new gdc(strongBinder2, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                }
                zzbw.zzb(parcel);
                m(zzpVar20, bundle3, gdcVar);
                parcel2.writeNoException();
                return true;
        }
    }

    @Override // defpackage.adc
    /* JADX INFO: renamed from: a */
    public final void mo2a(Bundle bundle, zzp zzpVar) {
        H(zzpVar);
        String str = zzpVar.zza;
        Preconditions.checkNotNull(str);
        t01 t01Var = new t01(11);
        t01Var.b = this;
        t01Var.c = bundle;
        t01Var.d = str;
        t01Var.e = zzpVar;
        I(t01Var);
    }
}
