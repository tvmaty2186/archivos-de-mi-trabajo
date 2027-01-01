package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzbu;
import com.google.android.gms.internal.measurement.zzbw;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzap;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzog;
import com.google.android.gms.measurement.internal.zzop;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzpm;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fdc extends zzbu implements adc {
    public fdc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // defpackage.adc
    public final void A(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzb(25, parcelB_);
    }

    @Override // defpackage.adc
    public final void C(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzb(20, parcelB_);
    }

    @Override // defpackage.adc
    public final List D(String str, String str2, boolean z, zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        zzbw.zza(parcelB_, z);
        zzbw.zza(parcelB_, zzpVar);
        Parcel parcelZza = zza(14, parcelB_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzpm.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.adc
    public final void E(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzb(26, parcelB_);
    }

    @Override // defpackage.adc
    public final List a(Bundle bundle, zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzbw.zza(parcelB_, bundle);
        Parcel parcelZza = zza(24, parcelB_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzog.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.adc
    public final List c(String str, String str2, zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        zzbw.zza(parcelB_, zzpVar);
        Parcel parcelZza = zza(16, parcelB_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzag.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.adc
    public final List d(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel parcelB_ = b_();
        parcelB_.writeString(null);
        parcelB_.writeString(str2);
        parcelB_.writeString(str3);
        zzbw.zza(parcelB_, z);
        Parcel parcelZza = zza(15, parcelB_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzpm.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.adc
    public final void f(long j, String str, String str2, String str3) throws RemoteException {
        Parcel parcelB_ = b_();
        parcelB_.writeLong(j);
        parcelB_.writeString(str);
        parcelB_.writeString(str2);
        parcelB_.writeString(str3);
        zzb(10, parcelB_);
    }

    @Override // defpackage.adc
    public final List g(String str, String str2, String str3) throws RemoteException {
        Parcel parcelB_ = b_();
        parcelB_.writeString(null);
        parcelB_.writeString(str2);
        parcelB_.writeString(str3);
        Parcel parcelZza = zza(17, parcelB_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzag.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.adc
    public final byte[] i(zzbl zzblVar, String str) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzblVar);
        parcelB_.writeString(str);
        Parcel parcelZza = zza(9, parcelB_);
        byte[] bArrCreateByteArray = parcelZza.createByteArray();
        parcelZza.recycle();
        return bArrCreateByteArray;
    }

    @Override // defpackage.adc
    public final void k(zzp zzpVar, zzae zzaeVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzbw.zza(parcelB_, zzaeVar);
        zzb(30, parcelB_);
    }

    @Override // defpackage.adc
    public final void l(zzpm zzpmVar, zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpmVar);
        zzbw.zza(parcelB_, zzpVar);
        zzb(2, parcelB_);
    }

    @Override // defpackage.adc
    public final void m(zzp zzpVar, Bundle bundle, edc edcVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzbw.zza(parcelB_, bundle);
        zzbw.zza(parcelB_, edcVar);
        zzb(31, parcelB_);
    }

    @Override // defpackage.adc
    public final void p(zzag zzagVar, zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzagVar);
        zzbw.zza(parcelB_, zzpVar);
        zzb(12, parcelB_);
    }

    @Override // defpackage.adc
    public final void r(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzb(27, parcelB_);
    }

    @Override // defpackage.adc
    public final void s(zzp zzpVar, zzop zzopVar, hdc hdcVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzbw.zza(parcelB_, zzopVar);
        zzbw.zza(parcelB_, hdcVar);
        zzb(29, parcelB_);
    }

    @Override // defpackage.adc
    public final void t(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzb(4, parcelB_);
    }

    @Override // defpackage.adc
    public final void u(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzb(18, parcelB_);
    }

    @Override // defpackage.adc
    public final zzap w(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        Parcel parcelZza = zza(21, parcelB_);
        zzap zzapVar = (zzap) zzbw.zza(parcelZza, zzap.CREATOR);
        parcelZza.recycle();
        return zzapVar;
    }

    @Override // defpackage.adc
    public final String x(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        Parcel parcelZza = zza(11, parcelB_);
        String string = parcelZza.readString();
        parcelZza.recycle();
        return string;
    }

    @Override // defpackage.adc
    public final void y(zzbl zzblVar, zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzblVar);
        zzbw.zza(parcelB_, zzpVar);
        zzb(1, parcelB_);
    }

    @Override // defpackage.adc
    public final void z(zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, zzpVar);
        zzb(6, parcelB_);
    }

    @Override // defpackage.adc
    /* JADX INFO: renamed from: a */
    public final void mo2a(Bundle bundle, zzp zzpVar) throws RemoteException {
        Parcel parcelB_ = b_();
        zzbw.zza(parcelB_, bundle);
        zzbw.zza(parcelB_, zzpVar);
        zzb(19, parcelB_);
    }
}
