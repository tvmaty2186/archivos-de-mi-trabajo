package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.media.MediaBrowserServiceCompat;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzkp;
import com.google.android.gms.internal.playcore_hsdp.zzc;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzon;
import com.google.android.gms.measurement.internal.zzop;
import com.google.android.gms.measurement.internal.zzor;
import com.google.android.gms.measurement.internal.zzp;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.TargetGuideDialog;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.util.SharedPUtil$SerialBookFollowGuideScene;
import com.opensource.svgaplayer.SVGACache$Type;
import com.opensource.svgaplayer.b;
import com.opensource.svgaplayer.c;
import com.tiktok.util.TTConst;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class t01 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public t01(ed0 ed0Var, ll5 ll5Var, og1 og1Var, ng1 ng1Var) {
        this.a = 1;
        ed0Var.getClass();
        this.b = ed0Var;
        this.c = ll5Var;
        this.d = og1Var;
        this.e = ng1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d4 -> B:260:0x00db). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Integer numA;
        Integer numA2;
        zzor zzorVar;
        int i2 = 5;
        byte[] bArrI = null;
        int i3 = 1;
        int i4 = 0;
        Object[] objArr = 0;
        try {
            switch (this.a) {
                case 0:
                    v01 v01Var = (v01) ((oz6) this.e).b;
                    qh6 qh6Var = (qh6) this.c;
                    u01 u01Var = (u01) this.b;
                    if (u01Var != null) {
                        v01Var.z = true;
                        u01Var.b.d(false);
                        v01Var.z = false;
                    }
                    if (qh6Var.isEnabled() && qh6Var.hasSubMenu()) {
                        ((hh6) this.d).r(qh6Var, null, 4);
                        return;
                    }
                    return;
                case 1:
                    try {
                        String strG = ((ed0) this.b).g();
                        if (strG == null || strG.length() == 0) {
                            ConcurrentHashMap concurrentHashMap = sg1.a;
                            sg1.b().post(new qg1(this, 0));
                            sg1.c();
                        } else {
                            ConcurrentHashMap concurrentHashMap2 = sg1.a;
                            jv2 jv2Var = (jv2) sg1.f.getValue();
                            if (jv2Var != null) {
                                ll5 ll5Var = (ll5) this.c;
                                if (ll5Var != null) {
                                    jv2Var.b(ll5Var);
                                }
                                File fileA = jv2Var.a(new r94(strG));
                                if (fileA != null) {
                                    String path = fileA.getPath();
                                    path.getClass();
                                    int[] iArrD = sg1.d(path);
                                    sg1.b().post(new my0(this, fileA, (iArrD == null || (numA2 = oz.A(0, iArrD)) == null) ? 0 : numA2.intValue(), (iArrD == null || (numA = oz.A(1, iArrD)) == null) ? 0 : numA.intValue(), 3));
                                } else {
                                    sg1.a(strG, new fe(this, i2), new op0(this, 12));
                                }
                            } else {
                                sg1.b().post(new qg1(this, 1));
                            }
                        }
                    } catch (Exception e) {
                        ConcurrentHashMap concurrentHashMap3 = sg1.a;
                        sg1.b().post(new s5(this, 11, e, objArr == true ? 1 : 0));
                    }
                    return;
                case 2:
                    LinearLayout linearLayout = (LinearLayout) this.d;
                    EpisodeCatalogFragment episodeCatalogFragment = (EpisodeCatalogFragment) this.c;
                    if (!episodeCatalogFragment.l && episodeCatalogFragment.isAdded() && linearLayout.isShown()) {
                        w supportFragmentManager = episodeCatalogFragment.requireActivity().getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        if (supportFragmentManager.N() || supportFragmentManager.D("SerialBookFollowGuide") != null) {
                            return;
                        }
                        Rect rect = new Rect();
                        if (!linearLayout.getLocalVisibleRect(rect) || rect.isEmpty()) {
                            return;
                        }
                        int[] iArr = new int[2];
                        linearLayout.getLocationOnScreen(iArr);
                        rect.offset(iArr[0], iArr[1]);
                        episodeCatalogFragment.l = true;
                        String string = episodeCatalogFragment.getString(R.string.serial_book_follow_guide_message);
                        string.getClass();
                        FragmentActivity activity = episodeCatalogFragment.getActivity();
                        i3 = (activity == null || !u8b.n(activity)) ? 0 : 1;
                        TargetGuideDialog targetGuideDialog = new TargetGuideDialog();
                        targetGuideDialog.g = rect;
                        if (i3 != 0) {
                            targetGuideDialog.k = Integer.valueOf(rect.width());
                            TargetGuideDialog.Placement placement = TargetGuideDialog.Placement.ABOVE;
                            placement.getClass();
                            targetGuideDialog.j = placement;
                            targetGuideDialog.l = goa.e(10.0f);
                            targetGuideDialog.m = Integer.valueOf(goa.e(4.0f));
                        }
                        targetGuideDialog.f1961h = string;
                        targetGuideDialog.f1962i = 3;
                        targetGuideDialog.o = new ka3((SharedPUtil$SerialBookFollowGuideScene) this.e, i4);
                        targetGuideDialog.show(supportFragmentManager, "SerialBookFollowGuide");
                        return;
                    }
                    return;
                case 3:
                    bb6 bb6Var = (bb6) ((MediaBrowserServiceCompat) ((fo4) this.e).a).c.get(((Messenger) ((si5) this.b).b).getBinder());
                    if (bb6Var == null) {
                        return;
                    }
                    HashMap map = bb6Var.e;
                    String str = (String) this.c;
                    IBinder iBinder = (IBinder) this.d;
                    if (iBinder == null) {
                        map.remove(str);
                        return;
                    }
                    List list = (List) map.get(str);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (iBinder == ((xj7) it.next()).a) {
                                it.remove();
                            }
                        }
                        if (list.size() == 0) {
                            map.remove(str);
                            return;
                        }
                        return;
                    }
                    return;
                case 4:
                    if (((bb6) ((MediaBrowserServiceCompat) ((fo4) this.e).a).c.get(((Messenger) ((si5) this.b).b).getBinder())) == null) {
                        Objects.toString((Bundle) this.c);
                        return;
                    } else {
                        ((ResultReceiver) this.d).send(-1, null);
                        return;
                    }
                case 5:
                    FrameLayout frameLayout = (FrameLayout) this.d;
                    PlayingDetailFragment playingDetailFragment = (PlayingDetailFragment) this.c;
                    if (!playingDetailFragment.j && playingDetailFragment.isAdded() && frameLayout.isShown()) {
                        w supportFragmentManager2 = playingDetailFragment.requireActivity().getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (supportFragmentManager2.N() || supportFragmentManager2.D("SerialBookFollowGuide") != null) {
                            return;
                        }
                        Rect rect2 = new Rect();
                        if (!frameLayout.getLocalVisibleRect(rect2) || rect2.isEmpty()) {
                            return;
                        }
                        int[] iArr2 = new int[2];
                        frameLayout.getLocationOnScreen(iArr2);
                        rect2.offset(iArr2[0], iArr2[1]);
                        playingDetailFragment.j = true;
                        String string2 = playingDetailFragment.getString(R.string.serial_book_follow_guide_message);
                        string2.getClass();
                        TargetGuideDialog targetGuideDialog2 = new TargetGuideDialog();
                        targetGuideDialog2.g = rect2;
                        targetGuideDialog2.f1961h = string2;
                        targetGuideDialog2.f1962i = 3;
                        targetGuideDialog2.o = new ka3((SharedPUtil$SerialBookFollowGuideScene) this.e, i3);
                        targetGuideDialog2.show(supportFragmentManager2, "SerialBookFollowGuide");
                        return;
                    }
                    return;
                case 6:
                    String str2 = (String) this.e;
                    String str3 = (String) this.c;
                    i3 = q29.a != SVGACache$Type.DEFAULT ? 0 : 1;
                    c cVar = (c) this.b;
                    w29 w29Var = (w29) this.d;
                    if (i3 != 0) {
                        c.a(w29Var, cVar, str3, str2);
                        return;
                    } else {
                        c.e.execute(new b(w29Var, cVar, str2, str3));
                        return;
                    }
                case 7:
                    a aVar = (a) this.c;
                    View view = (View) this.d;
                    if (aVar.v(view, (Float) this.e)) {
                        view.setVisibility(0);
                        view.getLayoutParams();
                        return;
                    } else {
                        rv.C("PlayForYou", "ForYouLevelTag showWhenReady preDrawFailed keepInvisible");
                        view.getLayoutParams();
                        return;
                    }
                case 8:
                    ssb.h((View) this.b, (xsb) this.c, (ee6) this.d);
                    ((ValueAnimator) this.e).start();
                    return;
                case 9:
                    ((Activity) this.b).startActivityForResult(hya.x0((String) this.c, (String) this.d, (Map) this.e), 0);
                    return;
                case 10:
                    pec pecVar = (pec) this.b;
                    String str4 = (String) this.c;
                    zzop zzopVar = (zzop) this.d;
                    hdc hdcVar = (hdc) this.e;
                    com.google.android.gms.measurement.internal.b bVar = pecVar.a;
                    bVar.e0();
                    if (bVar.T().R(null, vbc.J0)) {
                        k5c.r(bVar);
                        kac kacVar = bVar.c;
                        com.google.android.gms.measurement.internal.b.w(kacVar);
                        List<fhc> listX = kacVar.X(str4, zzopVar, ((Integer) vbc.x.a(null)).intValue());
                        ArrayList arrayList = new ArrayList();
                        for (fhc fhcVar : listX) {
                            if (bVar.X(fhcVar.c)) {
                                Bundle bundle = new Bundle();
                                for (Map.Entry entry : fhcVar.d.entrySet()) {
                                    bundle.putString((String) entry.getKey(), (String) entry.getValue());
                                }
                                zzon zzonVar = new zzon(fhcVar.a, fhcVar.b.zzce(), fhcVar.c, bundle, fhcVar.e.zza(), fhcVar.f, "");
                                try {
                                    zzgf.zzj.zzb zzbVar = (zzgf.zzj.zzb) ghc.W(zzgf.zzj.zzb(), zzonVar.zzb);
                                    for (int i5 = 0; i5 < zzbVar.zza(); i5++) {
                                        zzbVar.zza(i5, zzbVar.zza(i5).zzch().zzl(bVar.zzb().currentTimeMillis()));
                                    }
                                    zzonVar.zzb = ((zzgf.zzj) ((zzkg) zzbVar.zzaj())).zzce();
                                    if (bVar.zzj().Q(2)) {
                                        ghc ghcVar = bVar.g;
                                        com.google.android.gms.measurement.internal.b.w(ghcVar);
                                        zzonVar.zzf = ghcVar.Z((zzgf.zzj) ((zzkg) zzbVar.zzaj()));
                                    }
                                    arrayList.add(zzonVar);
                                } catch (zzkp unused) {
                                    bVar.zzj().j.b("Failed to parse queued batch. appId", str4);
                                }
                            }
                        }
                        zzorVar = new zzor(arrayList);
                    } else {
                        zzorVar = new zzor(Collections.EMPTY_LIST);
                    }
                    try {
                        hdcVar.q(zzorVar);
                        return;
                    } catch (RemoteException e2) {
                        bVar.zzj().g.c("[sgtm] Failed to return upload batches for app", str4, e2);
                        return;
                    }
                case 11:
                    pec pecVar2 = (pec) this.b;
                    Bundle bundle2 = (Bundle) this.c;
                    String str5 = (String) this.d;
                    zzp zzpVar = (zzp) this.e;
                    com.google.android.gms.measurement.internal.b bVar2 = pecVar2.a;
                    boolean zR = bVar2.T().R(null, vbc.X0);
                    boolean zR2 = bVar2.T().R(null, vbc.Z0);
                    if (bundle2.isEmpty() && zR) {
                        kac kacVar2 = bVar2.c;
                        com.google.android.gms.measurement.internal.b.w(kacVar2);
                        kacVar2.I();
                        kacVar2.M();
                        try {
                            kacVar2.P().execSQL("delete from default_event_params where app_id=?", new String[]{str5});
                            return;
                        } catch (SQLiteException e3) {
                            kacVar2.zzj().g.b("Error clearing default event params", e3);
                            return;
                        }
                    }
                    kac kacVar3 = bVar2.c;
                    com.google.android.gms.measurement.internal.b.w(kacVar3);
                    kacVar3.I();
                    kacVar3.M();
                    byte[] bArrZzce = kacVar3.J().U(new y62((oec) kacVar3.b, "", str5, "dep", 0L, 0L, bundle2)).zzce();
                    kacVar3.zzj().o.c("Saving default event parameters, appId, data size", ((oec) kacVar3.b).m.c(str5), Integer.valueOf(bArrZzce.length));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(MBridgeConstans.APP_ID, str5);
                    contentValues.put("parameters", bArrZzce);
                    try {
                        if (kacVar3.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                            kacVar3.zzj().g.b("Failed to insert default event parameters (got -1). appId", odc.O(str5));
                        }
                        break;
                    } catch (SQLiteException e4) {
                        kacVar3.zzj().g.c("Error storing default event parameters. appId", odc.O(str5), e4);
                    }
                    kac kacVar4 = bVar2.c;
                    com.google.android.gms.measurement.internal.b.w(kacVar4);
                    long j = zzpVar.zzae;
                    oec oecVar = (oec) kacVar4.b;
                    if (oecVar.g.R(null, vbc.Z0) || oecVar.n.currentTimeMillis() <= 15000 + j) {
                        try {
                            if (kacVar4.R(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str5, String.valueOf(j)}) <= 0 && kacVar4.R(0L, "select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str5, String.valueOf(j)}) > 0) {
                                kac kacVar5 = bVar2.c;
                                if (zR2) {
                                    com.google.android.gms.measurement.internal.b.w(kacVar5);
                                    kacVar5.j0(str5, Long.valueOf(zzpVar.zzae), null, bundle2);
                                    return;
                                } else {
                                    com.google.android.gms.measurement.internal.b.w(kacVar5);
                                    kacVar5.j0(str5, null, null, bundle2);
                                    return;
                                }
                            }
                            return;
                        } catch (SQLiteException e5) {
                            kacVar4.zzj().g.b("Error checking backfill conditions", e5);
                            return;
                        }
                    }
                    return;
                case 12:
                    xfc xfcVarN = ((oec) ((bfc) this.e).b).n();
                    AtomicReference atomicReference = (AtomicReference) this.b;
                    String str6 = (String) this.c;
                    String str7 = (String) this.d;
                    xfcVarN.I();
                    xfcVarN.N();
                    xfcVarN.S(new ns4((Object) xfcVarN, (Object) atomicReference, str6, (Object) str7, (Object) xfcVarN.a0(false), 5));
                    return;
                case 13:
                    xfc xfcVarN2 = ((AppMeasurementDynamiteService) this.e).a.n();
                    zzdq zzdqVar = (zzdq) this.b;
                    zzbl zzblVar = (zzbl) this.c;
                    String str8 = (String) this.d;
                    xfcVarN2.I();
                    xfcVarN2.N();
                    if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(((oec) xfcVarN2.H().b).a, 12451000) == 0) {
                        xfcVarN2.S(new t01(xfcVarN2, zzblVar, str8, zzdqVar, 16));
                        return;
                    } else {
                        xfcVarN2.zzj().j.a("Not bundling data. Service unavailable or out of date");
                        xfcVarN2.H().h0(zzdqVar, new byte[0]);
                        return;
                    }
                case 14:
                    xfc xfcVarN3 = ((AppMeasurementDynamiteService) this.e).a.n();
                    zzdq zzdqVar2 = (zzdq) this.b;
                    String str9 = (String) this.c;
                    String str10 = (String) this.d;
                    xfcVarN3.I();
                    xfcVarN3.N();
                    xfcVarN3.S(new ns4((Object) xfcVarN3, (Object) str9, str10, (Object) xfcVarN3.a0(false), (Object) zzdqVar2, 6));
                    return;
                case 15:
                    xfc xfcVar = (xfc) this.b;
                    AtomicReference atomicReference2 = (AtomicReference) this.c;
                    zzp zzpVar2 = (zzp) this.d;
                    zzop zzopVar2 = (zzop) this.e;
                    synchronized (atomicReference2) {
                        try {
                            adc adcVar = xfcVar.e;
                            if (adcVar == null) {
                                xfcVar.zzj().g.a("[sgtm] Failed to get upload batches; not connected to service");
                                return;
                            }
                            Preconditions.checkNotNull(zzpVar2);
                            adcVar.s(zzpVar2, zzopVar2, new dgc(atomicReference2));
                            xfcVar.Z();
                            return;
                        } catch (RemoteException e6) {
                            xfcVar.zzj().g.b("[sgtm] Failed to get upload batches; remote exception", e6);
                            atomicReference2.notifyAll();
                        }
                    }
                    break;
                case 16:
                    zzdq zzdqVar3 = (zzdq) this.d;
                    xfc xfcVar2 = (xfc) this.e;
                    try {
                        try {
                            adc adcVar2 = xfcVar2.e;
                            if (adcVar2 == null) {
                                xfcVar2.zzj().g.a("Discarding data. Failed to send event to service to bundle");
                                xfcVar2.H().h0(zzdqVar3, null);
                            } else {
                                bArrI = adcVar2.i((zzbl) this.b, (String) this.c);
                                xfcVar2.Z();
                                xfcVar2.H().h0(zzdqVar3, bArrI);
                            }
                        } catch (Throwable th) {
                            xfcVar2.H().h0(zzdqVar3, bArrI);
                            throw th;
                        }
                    } catch (RemoteException e7) {
                        xfcVar2.zzj().g.b("Failed to send event to the service to bundle", e7);
                        xfcVar2.H().h0(zzdqVar3, bArrI);
                    }
                    return;
                case 17:
                    com.google.android.gms.measurement.internal.b bVar3 = (com.google.android.gms.measurement.internal.b) ((iqb) this.e).b;
                    bVar3.p((zzbl) Preconditions.checkNotNull(bVar3.d0().V((String) this.c, (Bundle) this.d, TTConst.TRACK_TYPE_AUTO, bVar3.zzb().currentTimeMillis(), false)), (String) this.b);
                    return;
                default:
                    eac eacVar = (eac) this.b;
                    String str11 = (String) this.c;
                    String str12 = (String) this.d;
                    Bundle bundle3 = (Bundle) this.e;
                    try {
                        wdc wdcVar = (wdc) eacVar.b.k;
                        if (wdcVar == null) {
                            return;
                        }
                        String packageName = eacVar.a.getPackageName();
                        x9c x9cVar = eacVar.d;
                        vcc vccVar = (vcc) wdcVar;
                        Parcel parcelZza = vccVar.zza();
                        parcelZza.writeString(packageName);
                        parcelZza.writeString(str11);
                        parcelZza.writeString(str12);
                        zzc.zzc(parcelZza, bundle3);
                        zzc.zzd(parcelZza, x9cVar);
                        vccVar.zzb(2, parcelZza);
                        return;
                    } catch (DeadObjectException e8) {
                        Log.e("HsdpClientImpl", "hsdpService is dead", e8);
                        return;
                    } catch (RemoteException e9) {
                        Log.e("HsdpClientImpl", "Failed to call hsdpService.show", e9);
                        return;
                    }
            }
        } finally {
            ConcurrentHashMap concurrentHashMap4 = sg1.a;
            sg1.c();
        }
        ConcurrentHashMap concurrentHashMap5 = sg1.a;
        sg1.c();
    }

    public /* synthetic */ t01(int i2, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ t01(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ t01(int i2) {
        this.a = i2;
    }

    public t01(fo4 fo4Var, si5 si5Var, String str, Bundle bundle, ResultReceiver resultReceiver) {
        this.a = 4;
        this.e = fo4Var;
        this.b = si5Var;
        this.c = bundle;
        this.d = resultReceiver;
    }
}
