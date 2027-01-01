package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.zzdo;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.internal.measurement.zzdr;
import com.google.android.gms.internal.measurement.zzdw;
import com.google.android.gms.internal.measurement.zzdx;
import com.google.android.gms.internal.measurement.zzdz;
import com.google.android.gms.internal.measurement.zzeb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import defpackage.afc;
import defpackage.bfc;
import defpackage.efc;
import defpackage.fac;
import defpackage.gc1;
import defpackage.gec;
import defpackage.hec;
import defpackage.hfc;
import defpackage.hhc;
import defpackage.idc;
import defpackage.j2b;
import defpackage.jfc;
import defpackage.kec;
import defpackage.lp4;
import defpackage.lu8;
import defpackage.mfc;
import defpackage.n9c;
import defpackage.odc;
import defpackage.oec;
import defpackage.pfc;
import defpackage.pz;
import defpackage.sac;
import defpackage.sfc;
import defpackage.t01;
import defpackage.tdc;
import defpackage.tfc;
import defpackage.uy;
import defpackage.uz;
import defpackage.vb7;
import defpackage.vbc;
import defpackage.xdc;
import defpackage.xw;
import defpackage.y7a;
import defpackage.yec;
import defpackage.zcc;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends zzdo {
    public oec a = null;
    public final uy b = new uy(0);

    public static void $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdr zzdrVar) {
        try {
            zzdrVar.a_();
        } catch (RemoteException e) {
            odc odcVar = ((oec) Preconditions.checkNotNull(appMeasurementDynamiteService.a)).f3800i;
            oec.e(odcVar);
            odcVar.j.b("Failed to call IDynamiteUploadBatchesCallback", e);
        }
    }

    public final void F(String str, zzdq zzdqVar) {
        zza();
        hhc hhcVar = this.a.l;
        oec.b(hhcVar);
        hhcVar.i0(str, zzdqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void beginAdUnitExposure(@NonNull String str, long j) throws RemoteException {
        zza();
        n9c n9cVar = this.a.q;
        oec.d(n9cVar);
        n9cVar.O(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.V(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void clearMeasurementEnabled(long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.N();
        bfcVar.zzl().R(new y7a(bfcVar, 20, null, false));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void endAdUnitExposure(@NonNull String str, long j) throws RemoteException {
        zza();
        n9c n9cVar = this.a.q;
        oec.d(n9cVar);
        n9cVar.R(j, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void generateEventId(zzdq zzdqVar) throws RemoteException {
        zza();
        hhc hhcVar = this.a.l;
        oec.b(hhcVar);
        long jR0 = hhcVar.R0();
        zza();
        hhc hhcVar2 = this.a.l;
        oec.b(hhcVar2);
        hhcVar2.d0(zzdqVar, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getAppInstanceId(zzdq zzdqVar) throws RemoteException {
        zza();
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.R(new kec(this, zzdqVar, 0));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getCachedAppInstanceId(zzdq zzdqVar) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        F((String) bfcVar.f343h.get(), zzdqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getConditionalUserProperties(String str, String str2, zzdq zzdqVar) throws RemoteException {
        zza();
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.R(new t01(this, zzdqVar, str, str2, 14));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getCurrentScreenClass(zzdq zzdqVar) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        tfc tfcVar = ((oec) bfcVar.b).o;
        oec.c(tfcVar);
        sfc sfcVar = tfcVar.d;
        F(sfcVar != null ? sfcVar.b : null, zzdqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getCurrentScreenName(zzdq zzdqVar) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        tfc tfcVar = ((oec) bfcVar.b).o;
        oec.c(tfcVar);
        sfc sfcVar = tfcVar.d;
        F(sfcVar != null ? sfcVar.a : null, zzdqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getGmpAppId(zzdq zzdqVar) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        oec oecVar = (oec) bfcVar.b;
        String string = oecVar.b;
        if (string == null) {
            string = null;
            try {
                Context context = oecVar.a;
                String strA = oecVar.s;
                Preconditions.checkNotNull(context);
                Resources resources = context.getResources();
                if (TextUtils.isEmpty(strA)) {
                    strA = hec.a(context);
                }
                int identifier = resources.getIdentifier(AndroidGoogleAppIdDataSource.GOOGLE_APP_ID_RESOURCE_NAME, "string", strA);
                if (identifier != 0) {
                    try {
                        string = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            } catch (IllegalStateException e) {
                odc odcVar = oecVar.f3800i;
                oec.e(odcVar);
                odcVar.g.b("getGoogleAppId failed with exception", e);
            }
        }
        F(string, zzdqVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getMaxUserProperties(String str, zzdq zzdqVar) throws RemoteException {
        zza();
        oec.c(this.a.p);
        Preconditions.checkNotEmpty(str);
        zza();
        hhc hhcVar = this.a.l;
        oec.b(hhcVar);
        hhcVar.c0(zzdqVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getSessionId(zzdq zzdqVar) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.zzl().R(new y7a(bfcVar, 18, zzdqVar, false));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getTestFlag(zzdq zzdqVar, int i2) throws RemoteException {
        zza();
        int i3 = 3;
        if (i2 == 0) {
            hhc hhcVar = this.a.l;
            oec.b(hhcVar);
            bfc bfcVar = this.a.p;
            oec.c(bfcVar);
            AtomicReference atomicReference = new AtomicReference();
            hhcVar.i0((String) bfcVar.zzl().M(atomicReference, 15000L, "String test flag value", new efc(bfcVar, atomicReference, i3)), zzdqVar);
            return;
        }
        int i4 = 4;
        if (i2 == 1) {
            hhc hhcVar2 = this.a.l;
            oec.b(hhcVar2);
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            AtomicReference atomicReference2 = new AtomicReference();
            hhcVar2.d0(zzdqVar, ((Long) bfcVar2.zzl().M(atomicReference2, 15000L, "long test flag value", new efc(bfcVar2, atomicReference2, i4))).longValue());
            return;
        }
        int i5 = 2;
        if (i2 == 2) {
            hhc hhcVar3 = this.a.l;
            oec.b(hhcVar3);
            bfc bfcVar3 = this.a.p;
            oec.c(bfcVar3);
            AtomicReference atomicReference3 = new AtomicReference();
            double dDoubleValue = ((Double) bfcVar3.zzl().M(atomicReference3, 15000L, "double test flag value", new efc(bfcVar3, atomicReference3, 5))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                zzdqVar.zza(bundle);
                return;
            } catch (RemoteException e) {
                odc odcVar = ((oec) hhcVar3.b).f3800i;
                oec.e(odcVar);
                odcVar.j.b("Error returning double value to wrapper", e);
                return;
            }
        }
        if (i2 == 3) {
            hhc hhcVar4 = this.a.l;
            oec.b(hhcVar4);
            bfc bfcVar4 = this.a.p;
            oec.c(bfcVar4);
            AtomicReference atomicReference4 = new AtomicReference();
            hhcVar4.c0(zzdqVar, ((Integer) bfcVar4.zzl().M(atomicReference4, 15000L, "int test flag value", new efc(bfcVar4, atomicReference4, 6))).intValue());
            return;
        }
        if (i2 != 4) {
            return;
        }
        hhc hhcVar5 = this.a.l;
        oec.b(hhcVar5);
        bfc bfcVar5 = this.a.p;
        oec.c(bfcVar5);
        AtomicReference atomicReference5 = new AtomicReference();
        hhcVar5.g0(zzdqVar, ((Boolean) bfcVar5.zzl().M(atomicReference5, 15000L, "boolean test flag value", new efc(bfcVar5, atomicReference5, i5))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void getUserProperties(String str, String str2, boolean z, zzdq zzdqVar) throws RemoteException {
        zza();
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.R(new xdc(this, zzdqVar, str, str2, z, 1));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void initForTests(@NonNull Map map) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void initialize(lp4 lp4Var, zzdz zzdzVar, long j) throws RemoteException {
        oec oecVar = this.a;
        if (oecVar == null) {
            this.a = oec.a((Context) Preconditions.checkNotNull((Context) vb7.G(lp4Var)), zzdzVar, Long.valueOf(j));
            return;
        }
        odc odcVar = oecVar.f3800i;
        oec.e(odcVar);
        odcVar.j.a("Attempting to initialize multiple times");
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void isDataCollectionEnabled(zzdq zzdqVar) throws RemoteException {
        zza();
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.R(new kec(this, zzdqVar, 1));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.W(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzdq zzdqVar, long j) throws RemoteException {
        zza();
        Preconditions.checkNotEmpty(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        zzbl zzblVar = new zzbl(str2, new zzbg(bundle), MBridgeConstans.DYNAMIC_VIEW_WX_APP, j);
        gec gecVar = this.a.j;
        oec.e(gecVar);
        gecVar.R(new t01(this, zzdqVar, zzblVar, str, 13));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void logHealthData(int i2, @NonNull String str, @NonNull lp4 lp4Var, @NonNull lp4 lp4Var2, @NonNull lp4 lp4Var3) throws RemoteException {
        zza();
        Object objG = lp4Var == null ? null : vb7.G(lp4Var);
        Object objG2 = lp4Var2 == null ? null : vb7.G(lp4Var2);
        Object objG3 = lp4Var3 != null ? vb7.G(lp4Var3) : null;
        odc odcVar = this.a.f3800i;
        oec.e(odcVar);
        odcVar.P(i2, true, false, str, objG, objG2, objG3);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityCreated(@NonNull lp4 lp4Var, @NonNull Bundle bundle, long j) throws RemoteException {
        zza();
        onActivityCreatedByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityCreatedByScionActivityInfo(zzeb zzebVar, Bundle bundle, long j) {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        mfc mfcVar = bfcVar.d;
        if (mfcVar != null) {
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            bfcVar2.f0();
            mfcVar.b(zzebVar, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityDestroyed(@NonNull lp4 lp4Var, long j) throws RemoteException {
        zza();
        onActivityDestroyedByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityDestroyedByScionActivityInfo(zzeb zzebVar, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        mfc mfcVar = bfcVar.d;
        if (mfcVar != null) {
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            bfcVar2.f0();
            mfcVar.a(zzebVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityPaused(@NonNull lp4 lp4Var, long j) throws RemoteException {
        zza();
        onActivityPausedByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityPausedByScionActivityInfo(zzeb zzebVar, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        mfc mfcVar = bfcVar.d;
        if (mfcVar != null) {
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            bfcVar2.f0();
            mfcVar.c(zzebVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityResumed(@NonNull lp4 lp4Var, long j) throws RemoteException {
        zza();
        onActivityResumedByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityResumedByScionActivityInfo(zzeb zzebVar, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        mfc mfcVar = bfcVar.d;
        if (mfcVar != null) {
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            bfcVar2.f0();
            mfcVar.e(zzebVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivitySaveInstanceState(lp4 lp4Var, zzdq zzdqVar, long j) throws RemoteException {
        zza();
        onActivitySaveInstanceStateByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), zzdqVar, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivitySaveInstanceStateByScionActivityInfo(zzeb zzebVar, zzdq zzdqVar, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        mfc mfcVar = bfcVar.d;
        Bundle bundle = new Bundle();
        if (mfcVar != null) {
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            bfcVar2.f0();
            mfcVar.d(zzebVar, bundle);
        }
        try {
            zzdqVar.zza(bundle);
        } catch (RemoteException e) {
            odc odcVar = this.a.f3800i;
            oec.e(odcVar);
            odcVar.j.b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStarted(@NonNull lp4 lp4Var, long j) throws RemoteException {
        zza();
        onActivityStartedByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStartedByScionActivityInfo(zzeb zzebVar, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        if (bfcVar.d != null) {
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            bfcVar2.f0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStopped(@NonNull lp4 lp4Var, long j) throws RemoteException {
        zza();
        onActivityStoppedByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void onActivityStoppedByScionActivityInfo(zzeb zzebVar, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        if (bfcVar.d != null) {
            bfc bfcVar2 = this.a.p;
            oec.c(bfcVar2);
            bfcVar2.f0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void performAction(Bundle bundle, zzdq zzdqVar, long j) throws RemoteException {
        zza();
        zzdqVar.zza(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void registerOnMeasurementEventListener(zzdw zzdwVar) throws RemoteException {
        Object xwVar;
        zza();
        synchronized (this.b) {
            try {
                xwVar = (afc) this.b.get(Integer.valueOf(zzdwVar.zza()));
                if (xwVar == null) {
                    xwVar = new xw(this, zzdwVar);
                    this.b.put(Integer.valueOf(zzdwVar.zza()), xwVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.N();
        Preconditions.checkNotNull(xwVar);
        if (bfcVar.f.add(xwVar)) {
            return;
        }
        bfcVar.zzj().j.a("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void resetAnalyticsData(long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.k0(null);
        bfcVar.zzl().R(new jfc(bfcVar, j, 1));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void retrieveAndUploadBatches(zzdr zzdrVar) {
        zza();
        fac facVar = this.a.g;
        zcc zccVar = vbc.L0;
        if (facVar.R(null, zccVar)) {
            bfc bfcVar = this.a.p;
            oec.c(bfcVar);
            if (((oec) bfcVar.b).g.R(null, zccVar)) {
                bfcVar.N();
                if (bfcVar.zzl().T()) {
                    bfcVar.zzj().g.a("Cannot retrieve and upload batches from analytics worker thread");
                    return;
                }
                if (Thread.currentThread() == bfcVar.zzl().e) {
                    bfcVar.zzj().g.a("Cannot retrieve and upload batches from analytics network thread");
                    return;
                }
                if (gc1.p()) {
                    bfcVar.zzj().g.a("Cannot retrieve and upload batches from main thread");
                    return;
                }
                bfcVar.zzj().o.a("[sgtm] Started client-side batch upload work.");
                int i2 = 0;
                boolean z = false;
                int i3 = 0;
                while (!z) {
                    bfcVar.zzj().o.a("[sgtm] Getting upload batches from service (FE)");
                    AtomicReference atomicReference = new AtomicReference();
                    gec gecVarZzl = bfcVar.zzl();
                    efc efcVar = new efc(1);
                    efcVar.b = bfcVar;
                    efcVar.c = atomicReference;
                    gecVarZzl.M(atomicReference, 10000L, "[sgtm] Getting upload batches", efcVar);
                    zzor zzorVar = (zzor) atomicReference.get();
                    if (zzorVar == null || zzorVar.zza.isEmpty()) {
                        break;
                    }
                    bfcVar.zzj().o.b("[sgtm] Retrieved upload batches. count", Integer.valueOf(zzorVar.zza.size()));
                    int size = zzorVar.zza.size() + i2;
                    for (zzon zzonVar : zzorVar.zza) {
                        try {
                            URL url = new URI(zzonVar.zzc).toURL();
                            AtomicReference atomicReference2 = new AtomicReference();
                            idc idcVarJ = ((oec) bfcVar.b).j();
                            idcVarJ.N();
                            Preconditions.checkNotNull(idcVarJ.f3016h);
                            String str = idcVarJ.f3016h;
                            bfcVar.zzj().o.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", Long.valueOf(zzonVar.zza), zzonVar.zzc, Integer.valueOf(zzonVar.zzb.length));
                            if (!TextUtils.isEmpty(zzonVar.zzf)) {
                                bfcVar.zzj().o.c("[sgtm] Uploading data from app. row_id", Long.valueOf(zzonVar.zza), zzonVar.zzf);
                            }
                            HashMap map = new HashMap();
                            for (String str2 : zzonVar.zzd.keySet()) {
                                String string = zzonVar.zzd.getString(str2);
                                if (!TextUtils.isEmpty(string)) {
                                    map.put(str2, string);
                                }
                            }
                            pfc pfcVar = ((oec) bfcVar.b).r;
                            oec.e(pfcVar);
                            byte[] bArr = zzonVar.zzb;
                            sac sacVar = new sac();
                            sacVar.b = bfcVar;
                            sacVar.c = atomicReference2;
                            sacVar.d = zzonVar;
                            pfcVar.J();
                            Preconditions.checkNotNull(url);
                            Preconditions.checkNotNull(bArr);
                            Preconditions.checkNotNull(sacVar);
                            pfcVar.zzl().O(new tdc(pfcVar, str, url, bArr, map, sacVar));
                            try {
                                hhc hhcVarH = bfcVar.H();
                                long jCurrentTimeMillis = ((oec) hhcVarH.b).n.currentTimeMillis();
                                long j = jCurrentTimeMillis + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                                synchronized (atomicReference2) {
                                    for (long jCurrentTimeMillis2 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = j - ((oec) hhcVarH.b).n.currentTimeMillis()) {
                                        try {
                                            atomicReference2.wait(jCurrentTimeMillis2);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } catch (InterruptedException unused) {
                                bfcVar.zzj().j.a("[sgtm] Interrupted waiting for uploading batch");
                            }
                            if (atomicReference2.get() != Boolean.TRUE) {
                                z = true;
                                break;
                            }
                            i3++;
                        } catch (MalformedURLException | URISyntaxException e) {
                            bfcVar.zzj().g.d("[sgtm] Bad upload url for row_id", zzonVar.zzc, Long.valueOf(zzonVar.zza), e);
                        }
                    }
                    i2 = size;
                }
                bfcVar.zzj().o.c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(i2), Integer.valueOf(i3));
                $r8$lambda$W3cgi1t5N0SU6fYxM9Fsh5qQfPc(this, zzdrVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j) throws RemoteException {
        zza();
        oec oecVar = this.a;
        if (bundle == null) {
            odc odcVar = oecVar.f3800i;
            oec.e(odcVar);
            odcVar.g.a("Conditional user property must not be null");
        } else {
            bfc bfcVar = oecVar.p;
            oec.c(bfcVar);
            bfcVar.R(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setConsent(@NonNull Bundle bundle, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        gec gecVarZzl = bfcVar.zzl();
        lu8 lu8Var = new lu8();
        lu8Var.c = bfcVar;
        lu8Var.d = bundle;
        lu8Var.b = j;
        gecVarZzl.S(lu8Var);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setConsentThirdParty(@NonNull Bundle bundle, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.Q(bundle, -20, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setCurrentScreen(@NonNull lp4 lp4Var, @NonNull String str, @NonNull String str2, long j) throws RemoteException {
        zza();
        setCurrentScreenByScionActivityInfo(zzeb.zza((Activity) Preconditions.checkNotNull((Activity) vb7.G(lp4Var))), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r7 > 500) goto L27;
     */
    @Override // com.google.android.gms.internal.measurement.zzdl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb r3, java.lang.String r4, java.lang.String r5, long r6) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzeb, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.N();
        bfcVar.zzl().R(new uz(bfcVar, z, 4));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        gec gecVarZzl = bfcVar.zzl();
        hfc hfcVar = new hfc();
        hfcVar.c = bfcVar;
        hfcVar.b = bundle2;
        gecVarZzl.R(hfcVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setEventInterceptor(zzdw zzdwVar) throws RemoteException {
        zza();
        boolean z = false;
        pz pzVar = new pz(this, zzdwVar, z);
        gec gecVar = this.a.j;
        oec.e(gecVar);
        boolean zT = gecVar.T();
        oec oecVar = this.a;
        if (!zT) {
            gec gecVar2 = oecVar.j;
            oec.e(gecVar2);
            gecVar2.R(new y7a(this, 22, pzVar, z));
            return;
        }
        bfc bfcVar = oecVar.p;
        oec.c(bfcVar);
        bfcVar.I();
        bfcVar.N();
        yec yecVar = bfcVar.e;
        if (pzVar != yecVar) {
            Preconditions.checkState(yecVar == null, "EventInterceptor already set.");
        }
        bfcVar.e = pzVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setInstanceIdProvider(zzdx zzdxVar) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        Boolean boolValueOf = Boolean.valueOf(z);
        bfcVar.N();
        bfcVar.zzl().R(new y7a(bfcVar, 20, boolValueOf, false));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setMinimumSessionDuration(long j) throws RemoteException {
        zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.zzl().R(new jfc(bfcVar, j, 0));
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setSgtmDebugInfo(@NonNull Intent intent) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        oec oecVar = (oec) bfcVar.b;
        Uri data = intent.getData();
        if (data == null) {
            bfcVar.zzj().m.a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            bfcVar.zzj().m.a("Preview Mode was not enabled.");
            oecVar.g.d = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        bfcVar.zzj().m.b("Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
        oecVar.g.d = queryParameter2;
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setUserId(@NonNull String str, long j) throws RemoteException {
        zza();
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        if (str != null && TextUtils.isEmpty(str)) {
            odc odcVar = ((oec) bfcVar.b).f3800i;
            oec.e(odcVar);
            odcVar.j.a("User ID must be non-empty or null");
        } else {
            gec gecVarZzl = bfcVar.zzl();
            y7a y7aVar = new y7a(16);
            y7aVar.b = bfcVar;
            y7aVar.c = str;
            gecVarZzl.R(y7aVar);
            bfcVar.X(null, DynamicRoomEventStore.ID_COLUMN, str, true, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull lp4 lp4Var, boolean z, long j) throws RemoteException {
        zza();
        Object objG = vb7.G(lp4Var);
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.X(str, str2, objG, z, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzdl
    public void unregisterOnMeasurementEventListener(zzdw zzdwVar) throws RemoteException {
        Object xwVar;
        zza();
        synchronized (this.b) {
            xwVar = (afc) this.b.remove(Integer.valueOf(zzdwVar.zza()));
        }
        if (xwVar == null) {
            xwVar = new xw(this, zzdwVar);
        }
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.N();
        Preconditions.checkNotNull(xwVar);
        if (bfcVar.f.remove(xwVar)) {
            return;
        }
        bfcVar.zzj().j.a("OnEventListener had not been registered");
    }

    public final void zza() {
        if (this.a != null) {
            return;
        }
        j2b.h("Attempting to perform action before initialize.");
    }
}
