package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl;
import com.facebook.soloader.y;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.measurement.internal.zzbg;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzjl;
import com.google.android.gms.measurement.internal.zzjm;
import com.google.android.gms.measurement.internal.zzog;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzpm;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.util.TTConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bfc extends ucc {
    public mfc d;
    public yec e;
    public final CopyOnWriteArraySet f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f344i;
    public boolean j;
    public int k;
    public ifc l;
    public ifc m;
    public PriorityQueue n;
    public boolean o;
    public xec p;
    public final AtomicLong q;
    public long r;
    public final cfc s;
    public boolean t;
    public ifc u;
    public r6c v;
    public ifc w;
    public final y0c x;

    public bfc(oec oecVar) {
        super(oecVar);
        this.f = new CopyOnWriteArraySet();
        this.f344i = new Object();
        this.j = false;
        this.k = 1;
        this.t = true;
        this.x = new y0c(this);
        this.f343h = new AtomicReference();
        this.p = xec.c;
        this.r = -1L;
        this.q = new AtomicLong(0L);
        this.s = new cfc(oecVar);
    }

    public static /* synthetic */ void b0(bfc bfcVar, List list) {
        bfcVar.I();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray sparseArrayQ = bfcVar.G().Q();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzog zzogVar = (zzog) it.next();
                if (!sparseArrayQ.contains(zzogVar.zzc) || ((Long) sparseArrayQ.get(zzogVar.zzc)).longValue() < zzogVar.zzb) {
                    bfcVar.d0().add(zzogVar);
                }
            }
            bfcVar.i0();
        }
    }

    public static void c0(bfc bfcVar, xec xecVar, long j, boolean z, boolean z2) {
        int i2 = xecVar.b;
        bfcVar.I();
        oec oecVar = (oec) bfcVar.b;
        bfcVar.N();
        xec xecVarR = bfcVar.G().R();
        if (j <= bfcVar.r && xec.h(xecVarR.b, i2)) {
            bfcVar.zzj().m.b("Dropped out-of-date consent setting, proposed settings", xecVar);
            return;
        }
        ydc ydcVarG = bfcVar.G();
        ydcVarG.I();
        if (!xec.h(i2, ydcVarG.P().getInt("consent_source", 100))) {
            bfcVar.zzj().m.b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i2));
            return;
        }
        SharedPreferences.Editor editorEdit = ydcVarG.P().edit();
        editorEdit.putString("consent_settings", xecVar.l());
        editorEdit.putInt("consent_source", i2);
        editorEdit.apply();
        bfcVar.zzj().o.b("Setting storage consent(FE)", xecVar);
        bfcVar.r = j;
        xfc xfcVarN = oecVar.n();
        xfcVarN.I();
        xfcVarN.N();
        if (xfcVarN.X() && xfcVarN.H().N0() < 241200) {
            xfc xfcVarN2 = oecVar.n();
            xfcVarN2.I();
            xfcVarN2.N();
            if (xfcVarN2.W()) {
                xfcVarN2.S(new egc(xfcVarN2, xfcVarN2.a0(false), 4));
            }
        } else {
            xfc xfcVarN3 = oecVar.n();
            xfcVarN3.I();
            xfcVarN3.N();
            yfc yfcVar = new yfc(1);
            yfcVar.b = xfcVarN3;
            xfcVarN3.S(yfcVar);
        }
        if (z2) {
            oecVar.n().Q(new AtomicReference());
        }
    }

    @Override // defpackage.ucc
    public final boolean M() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public final void P(long j, Object obj, String str, String str2) {
        oec oecVar = (oec) this.b;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        I();
        N();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    String lowerCase = str3.toLowerCase(Locale.ENGLISH);
                    String str4 = TJAdUnitConstants.String.FALSE;
                    long j2 = TJAdUnitConstants.String.FALSE.equals(lowerCase) ? 1L : 0L;
                    obj = Long.valueOf(j2);
                    h20 h20Var = G().o;
                    if (j2 == 1) {
                        str4 = "true";
                    }
                    h20Var.k(str4);
                } else if (obj == null) {
                    G().o.k("unset");
                }
                str2 = "_npa";
            } else if (obj == null) {
                G().o.k("unset");
                str2 = "_npa";
            }
            zzj().o.c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
        }
        Object obj2 = obj;
        String str5 = str2;
        if (!oecVar.f()) {
            zzj().o.a("User property not set since app measurement is disabled");
            return;
        }
        if (oecVar.g()) {
            zzpm zzpmVar = new zzpm(j, obj2, str5, str);
            xfc xfcVarN = oecVar.n();
            xfcVarN.I();
            xfcVarN.N();
            kdc kdcVarK = ((oec) xfcVarN.b).k();
            kdcVarK.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean zQ = false;
            zzpmVar.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                kdcVarK.zzj().f3792h.a("User property too long for local database. Sending directly to service");
            } else {
                zQ = kdcVarK.Q(1, bArrMarshall);
            }
            xfcVarN.S(new y(xfcVarN, xfcVarN.a0(true), zQ, zzpmVar, 1));
        }
    }

    public final void Q(Bundle bundle, int i2, long j) {
        Object obj;
        String string;
        N();
        xec xecVar = xec.c;
        zzjj$zza[] zzjj_zzaArr = zzjl.STORAGE.zzd;
        int length = zzjj_zzaArr.length;
        int i3 = 0;
        while (true) {
            obj = null;
            if (i3 >= length) {
                break;
            }
            zzjj$zza zzjj_zza = zzjj_zzaArr[i3];
            if (bundle.containsKey(zzjj_zza.zze) && (string = bundle.getString(zzjj_zza.zze)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i3++;
        }
        if (obj != null) {
            zzj().l.b("Ignoring invalid consent setting", obj);
            zzj().l.a("Valid consent values are 'granted', 'denied'");
        }
        boolean zT = zzl().T();
        xec xecVarE = xec.e(i2, bundle);
        Iterator it = xecVarE.a.values().iterator();
        while (it.hasNext()) {
            if (((zzjm) it.next()) != zzjm.UNINITIALIZED) {
                a0(xecVarE, zT);
                break;
            }
        }
        mbc mbcVarB = mbc.b(i2, bundle);
        Iterator it2 = mbcVarB.e.values().iterator();
        while (it2.hasNext()) {
            if (((zzjm) it2.next()) != zzjm.UNINITIALIZED) {
                Y(mbcVarB, zT);
                break;
            }
        }
        Boolean boolA = mbc.a(bundle);
        if (boolA != null) {
            String str = i2 == -30 ? "tcf" : MBridgeConstans.DYNAMIC_VIEW_WX_APP;
            if (zT) {
                P(j, boolA.toString(), str, "allow_personalized_ads");
            } else {
                X(str, "allow_personalized_ads", boolA.toString(), false, j);
            }
        }
    }

    public final void R(Bundle bundle, long j) {
        oec oecVar = (oec) this.b;
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(MBridgeConstans.APP_ID))) {
            zzj().j.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(MBridgeConstans.APP_ID);
        Preconditions.checkNotNull(bundle2);
        f6c.Q(bundle2, MBridgeConstans.APP_ID, String.class, null);
        f6c.Q(bundle2, "origin", String.class, null);
        f6c.Q(bundle2, "name", String.class, null);
        f6c.Q(bundle2, "value", Object.class, null);
        f6c.Q(bundle2, "trigger_event_name", String.class, null);
        f6c.Q(bundle2, "trigger_timeout", Long.class, 0L);
        f6c.Q(bundle2, "timed_out_event_name", String.class, null);
        f6c.Q(bundle2, "timed_out_event_params", Bundle.class, null);
        f6c.Q(bundle2, "triggered_event_name", String.class, null);
        f6c.Q(bundle2, "triggered_event_params", Bundle.class, null);
        f6c.Q(bundle2, "time_to_live", Long.class, 0L);
        f6c.Q(bundle2, "expired_event_name", String.class, null);
        f6c.Q(bundle2, "expired_event_params", Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString("name"));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (H().A0(string) != 0) {
            zzj().g.b("Invalid conditional user property name", oecVar.m.g(string));
            return;
        }
        if (H().M(obj, string) != 0) {
            zzj().g.c("Invalid conditional user property value", oecVar.m.g(string), obj);
            return;
        }
        Object objG0 = H().G0(obj, string);
        if (objG0 == null) {
            zzj().g.c("Unable to normalize conditional user property value", oecVar.m.g(string), obj);
            return;
        }
        f6c.R(bundle2, objG0);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            zzj().g.c("Invalid conditional user property timeout", oecVar.m.g(string), Long.valueOf(j2));
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            zzj().g.c("Invalid conditional user property time to live", oecVar.m.g(string), Long.valueOf(j3));
        } else {
            zzl().R(new hfc(this, bundle2, 1));
        }
    }

    public final void S(Bundle bundle, String str, String str2, long j) {
        I();
        U(str, str2, j, bundle, true, this.e == null || hhc.M0(str2), true);
    }

    public final void T(Boolean bool, boolean z) {
        I();
        N();
        zzj().n.b("Setting app measurement enabled (FE)", bool);
        ydc ydcVarG = G();
        ydcVarG.I();
        SharedPreferences.Editor editorEdit = ydcVarG.P().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            ydc ydcVarG2 = G();
            ydcVarG2.I();
            SharedPreferences.Editor editorEdit2 = ydcVarG2.P().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        oec oecVar = (oec) this.b;
        gec gecVar = oecVar.j;
        oec.e(gecVar);
        gecVar.I();
        if (oecVar.E || !(bool == null || bool.booleanValue())) {
            j0();
        }
    }

    public final void U(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        boolean zB;
        bfc bfcVar;
        long j2;
        Bundle[] bundleArr;
        Clock clock;
        long j3;
        boolean zQ;
        Bundle[] bundleArr2;
        int length;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(bundle);
        I();
        N();
        oec oecVar = (oec) this.b;
        boolean zF = oecVar.f();
        Context context = oecVar.a;
        ldc ldcVar = oecVar.m;
        Clock clock2 = oecVar.n;
        if (!zF) {
            zzj().n.a("Event not sent since app measurement is disabled");
            return;
        }
        List list = oecVar.j().k;
        if (list != null && !list.contains(str2)) {
            zzj().n.c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.g) {
            this.g = true;
            try {
                try {
                    (!oecVar.e ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e) {
                    zzj().j.b("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                zzj().m.a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            P(clock2.currentTimeMillis(), bundle.getString("gclid"), TTConst.TRACK_TYPE_AUTO, "_lgclid");
        }
        if (z && !hhc.k[0].equals(str2)) {
            H().b0(bundle, G().A.b());
        }
        y0c y0cVar = this.x;
        if (!z3 && !"_iap".equals(str2)) {
            hhc hhcVar = oecVar.l;
            oec.b(hhcVar);
            int i2 = 2;
            if (hhcVar.I0(NotificationCompat.CATEGORY_EVENT, str2)) {
                if (!hhcVar.x0(NotificationCompat.CATEGORY_EVENT, c94.m, c94.n, str2)) {
                    i2 = 13;
                } else if (hhcVar.o0(40, NotificationCompat.CATEGORY_EVENT, str2)) {
                    i2 = 0;
                }
            }
            if (i2 != 0) {
                zzj().f3793i.b("Invalid public event name. Event will not be logged (FE)", ldcVar.c(str2));
                oecVar.o();
                String strX = hhc.X(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                oecVar.o();
                hhc.m0(y0cVar, null, i2, "_ev", strX, length);
                return;
            }
        }
        sfc sfcVarP = K().P(false);
        if (sfcVarP != null && !bundle.containsKey("_sc")) {
            sfcVarP.d = true;
        }
        hhc.l0(sfcVarP, bundle, z && !z3);
        boolean zEquals = "am".equals(str);
        boolean zM0 = hhc.M0(str2);
        if (z && this.e != null && !zM0 && !zEquals) {
            zzj().n.c("Passing event to registered event handler (FE)", ldcVar.c(str2), ldcVar.a(bundle));
            Preconditions.checkNotNull(this.e);
            ((pz) this.e).b0(bundle, str, str2, j);
            return;
        }
        if (oecVar.g()) {
            int iN = H().N(str2);
            if (iN != 0) {
                zzj().f3793i.b("Invalid event name. Event will not be logged (FE)", ldcVar.c(str2));
                H();
                String strX2 = hhc.X(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                oecVar.o();
                hhc.m0(y0cVar, null, iN, "_ev", strX2, length);
                return;
            }
            Bundle bundleT = H().T(str2, bundle, CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"}), z3);
            Preconditions.checkNotNull(bundleT);
            if (K().P(false) != null && "_ae".equals(str2)) {
                tp3 tp3Var = L().g;
                long jElapsedRealtime = ((oec) ((ngc) tp3Var.e).b).n.elapsedRealtime();
                long j4 = jElapsedRealtime - tp3Var.c;
                tp3Var.c = jElapsedRealtime;
                if (j4 > 0) {
                    H().a0(bundleT, j4);
                }
            }
            if (!TTConst.TRACK_TYPE_AUTO.equals(str) && "_ssr".equals(str2)) {
                hhc hhcVarH = H();
                String string = bundleT.getString("_ffr");
                if (Strings.isEmptyOrWhitespace(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (Objects.equals(string, hhcVarH.G().x.j())) {
                    hhcVarH.zzj().n.a("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                hhcVarH.G().x.k(string);
            } else if ("_ae".equals(str2)) {
                String strJ = H().G().x.j();
                if (!TextUtils.isEmpty(strJ)) {
                    bundleT.putString("_ffr", strJ);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleT);
            if (oecVar.g.R(null, vbc.V0)) {
                ngc ngcVarL = L();
                ngcVarL.I();
                zB = ngcVarL.e;
            } else {
                zB = G().u.b();
            }
            if (G().r.f() <= 0) {
                bfcVar = this;
                j2 = 0;
                bundleArr = null;
                clock = clock2;
                j3 = j;
            } else if (G().M(j) && zB) {
                zzj().o.a("Current session is expired, remove the session number, ID, and engagement time");
                long jCurrentTimeMillis = clock2.currentTimeMillis();
                clock = clock2;
                j2 = 0;
                bundleArr = null;
                j3 = j;
                P(jCurrentTimeMillis, null, TTConst.TRACK_TYPE_AUTO, "_sid");
                P(clock.currentTimeMillis(), null, TTConst.TRACK_TYPE_AUTO, "_sno");
                P(clock.currentTimeMillis(), null, TTConst.TRACK_TYPE_AUTO, "_se");
                bfcVar = this;
                bfcVar.G().s.g(0L);
            } else {
                bfcVar = this;
                clock = clock2;
                j2 = 0;
                bundleArr = null;
                j3 = j;
            }
            if (bundleT.getLong("extend_session", j2) == 1) {
                bfcVar.zzj().o.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                ngc ngcVar = oecVar.k;
                oec.c(ngcVar);
                ngcVar.f.c(j3);
            }
            ArrayList arrayList2 = new ArrayList(bundleT.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                String str3 = (String) obj;
                if (str3 != null) {
                    bfcVar.H();
                    Object obj2 = bundleT.get(str3);
                    if (obj2 instanceof Bundle) {
                        bundleArr2 = new Bundle[]{(Bundle) obj2};
                    } else if (obj2 instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj2;
                        bundleArr2 = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj2 instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj2;
                        bundleArr2 = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr2 = bundleArr;
                    }
                    if (bundleArr2 != null) {
                        bundleT.putParcelableArray(str3, bundleArr2);
                    }
                }
            }
            int i4 = 0;
            while (i4 < arrayList.size()) {
                Bundle bundleS = (Bundle) arrayList.get(i4);
                String str4 = i4 != 0 ? "_ep" : str2;
                bundleS.putString("_o", str);
                if (z2) {
                    bundleS = bfcVar.H().S(bundleS);
                }
                Bundle bundle2 = bundleS;
                long j5 = j3;
                ArrayList arrayList4 = arrayList;
                zzbl zzblVar = new zzbl(str4, new zzbg(bundle2), str, j5);
                xfc xfcVarN = oecVar.n();
                xfcVarN.getClass();
                Preconditions.checkNotNull(zzblVar);
                xfcVarN.I();
                xfcVarN.N();
                kdc kdcVarK = ((oec) xfcVarN.b).k();
                kdcVarK.getClass();
                Parcel parcelObtain = Parcel.obtain();
                zzblVar.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    kdcVarK.zzj().f3792h.a("Event is too long for local database. Sending event directly to service");
                    zQ = false;
                } else {
                    zQ = kdcVarK.Q(0, bArrMarshall);
                }
                xfcVarN.S(new y(xfcVarN, xfcVarN.a0(true), zQ, zzblVar, 2));
                if (!zEquals) {
                    Iterator it = bfcVar.f.iterator();
                    while (it.hasNext()) {
                        ((afc) it.next()).a(new Bundle(bundle2), str, str2, j);
                    }
                }
                i4++;
                arrayList = arrayList4;
                j3 = j;
            }
            if (bfcVar.K().P(false) == null || !"_ae".equals(str2)) {
                return;
            }
            bfcVar.L().g.a(clock.elapsedRealtime(), true, true);
        }
    }

    public final void V(String str, String str2, Bundle bundle) {
        long jCurrentTimeMillis = ((oec) this.b).n.currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        zzl().R(new hfc(this, bundle2, 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r4 > 500) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r6 > 500) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(java.lang.String r15, java.lang.String r16, android.os.Bundle r17, boolean r18, boolean r19, long r20) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bfc.W(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long):void");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    public final void X(String str, String str2, Object obj, boolean z, long j) {
        int iA0;
        int length;
        oec oecVar = (oec) this.b;
        String str3 = str == null ? MBridgeConstans.DYNAMIC_VIEW_WX_APP : str;
        if (z) {
            iA0 = H().A0(str2);
        } else {
            hhc hhcVarH = H();
            if (!hhcVarH.I0("user property", str2)) {
                iA0 = 6;
            } else if (!hhcVarH.x0("user property", ki1.k, null, str2)) {
                iA0 = 15;
            } else if (hhcVarH.o0(24, "user property", str2)) {
                iA0 = 0;
            } else {
                iA0 = 6;
            }
        }
        y0c y0cVar = this.x;
        if (iA0 != 0) {
            H();
            String strX = hhc.X(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            oecVar.o();
            hhc.m0(y0cVar, null, iA0, "_ev", strX, length);
            return;
        }
        if (obj == null) {
            zzl().R(new vfa(2, j, this, str3, str2, null));
            return;
        }
        int iM = H().M(obj, str2);
        if (iM == 0) {
            Object objG0 = H().G0(obj, str2);
            if (objG0 != null) {
                zzl().R(new vfa(2, j, this, str3, str2, objG0));
                return;
            }
            return;
        }
        H();
        String strX2 = hhc.X(24, str2, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
        oecVar.o();
        hhc.m0(y0cVar, null, iM, "_ev", strX2, length);
    }

    public final void Y(mbc mbcVar, boolean z) {
        y7a y7aVar = new y7a(this, 19, mbcVar, false);
        if (!z) {
            zzl().R(y7aVar);
        } else {
            I();
            y7aVar.run();
        }
    }

    public final void Z(xec xecVar) {
        I();
        boolean z = (xecVar.i(zzjj$zza.ANALYTICS_STORAGE) && xecVar.i(zzjj$zza.AD_STORAGE)) || ((oec) this.b).n().W();
        oec oecVar = (oec) this.b;
        gec gecVar = oecVar.j;
        oec.e(gecVar);
        gecVar.I();
        if (z != oecVar.E) {
            oec oecVar2 = (oec) this.b;
            gec gecVar2 = oecVar2.j;
            oec.e(gecVar2);
            gecVar2.I();
            oecVar2.E = z;
            ydc ydcVarG = G();
            ydcVarG.I();
            Boolean boolValueOf = ydcVarG.P().contains("measurement_enabled_from_api") ? Boolean.valueOf(ydcVarG.P().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                T(Boolean.valueOf(z), false);
            }
        }
    }

    public final void a0(xec xecVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        xec xecVar2;
        N();
        int i2 = xecVar.b;
        if (i2 != -10) {
            zzjm zzjmVar = (zzjm) xecVar.a.get(zzjj$zza.AD_STORAGE);
            if (zzjmVar == null) {
                zzjmVar = zzjm.UNINITIALIZED;
            }
            zzjm zzjmVar2 = zzjm.UNINITIALIZED;
            if (zzjmVar == zzjmVar2) {
                zzjm zzjmVar3 = (zzjm) xecVar.a.get(zzjj$zza.ANALYTICS_STORAGE);
                if (zzjmVar3 == null) {
                    zzjmVar3 = zzjmVar2;
                }
                if (zzjmVar3 == zzjmVar2) {
                    zzj().l.a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.f344i) {
            try {
                z2 = false;
                if (xec.h(i2, this.p.b)) {
                    xec xecVar3 = this.p;
                    EnumMap enumMap = xecVar.a;
                    zzjj$zza[] zzjj_zzaArr = (zzjj$zza[]) enumMap.keySet().toArray(new zzjj$zza[0]);
                    int length = zzjj_zzaArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z3 = false;
                            break;
                        }
                        zzjj$zza zzjj_zza = zzjj_zzaArr[i3];
                        zzjm zzjmVar4 = (zzjm) enumMap.get(zzjj_zza);
                        zzjm zzjmVar5 = (zzjm) xecVar3.a.get(zzjj_zza);
                        zzjm zzjmVar6 = zzjm.DENIED;
                        if (zzjmVar4 == zzjmVar6 && zzjmVar5 != zzjmVar6) {
                            z3 = true;
                            break;
                        }
                        i3++;
                    }
                    zzjj$zza zzjj_zza2 = zzjj$zza.ANALYTICS_STORAGE;
                    if (xecVar.i(zzjj_zza2)) {
                        xec xecVar4 = this.p;
                        xecVar4.getClass();
                        if (!xecVar4.i(zzjj_zza2)) {
                            z2 = true;
                        }
                    }
                    xecVar = xecVar.j(this.p);
                    this.p = xecVar;
                    z4 = z2;
                    z2 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                xecVar2 = xecVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            zzj().m.b("Ignoring lower-priority consent settings, proposed settings", xecVar2);
            return;
        }
        long andIncrement = this.q.getAndIncrement();
        if (z3) {
            k0(null);
            lfc lfcVar = new lfc(this, xecVar2, andIncrement, z4, 1);
            if (!z) {
                zzl().S(lfcVar);
                return;
            } else {
                I();
                lfcVar.run();
                return;
            }
        }
        lfc lfcVar2 = new lfc(this, xecVar2, andIncrement, z4, 0);
        if (z) {
            I();
            lfcVar2.run();
        } else if (i2 == 30 || i2 == -10) {
            zzl().S(lfcVar2);
        } else {
            zzl().R(lfcVar2);
        }
    }

    public final PriorityQueue d0() {
        if (this.n == null) {
            this.n = new PriorityQueue(Comparator.comparing(new dfc(), new c79(10)));
        }
        return this.n;
    }

    public final void e0() {
        I();
        N();
        oec oecVar = (oec) this.b;
        if (oecVar.g()) {
            Boolean boolQ = oecVar.g.Q("google_analytics_deferred_deep_link_enabled");
            int i2 = 1;
            if (boolQ != null && boolQ.booleanValue()) {
                zzj().n.a("Deferred Deep Link feature enabled.");
                gec gecVarZzl = zzl();
                nec necVar = new nec(i2);
                necVar.b = this;
                gecVarZzl.R(necVar);
            }
            xfc xfcVarN = oecVar.n();
            xfcVarN.I();
            xfcVarN.N();
            zzp zzpVarA0 = xfcVarN.a0(true);
            ((oec) xfcVarN.b).k().Q(3, new byte[0]);
            xfcVarN.S(new egc(xfcVarN, zzpVarA0, i2));
            this.t = false;
            ydc ydcVarG = G();
            ydcVarG.I();
            String string = ydcVarG.P().getString("previous_os_version", null);
            ((oec) ydcVarG.b).i().J();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = ydcVarG.P().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            oecVar.i().J();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            l0(bundle, TTConst.TRACK_TYPE_AUTO, "_ou");
        }
    }

    public final void f0() {
        oec oecVar = (oec) this.b;
        if (!(oecVar.a.getApplicationContext() instanceof Application) || this.d == null) {
            return;
        }
        ((Application) oecVar.a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.d);
    }

    public final void g0() {
        if (zzoy.zza() && ((oec) this.b).g.R(null, vbc.Q0)) {
            if (zzl().T()) {
                zzj().g.a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (gc1.p()) {
                zzj().g.a("Cannot get trigger URIs from main thread");
                return;
            }
            N();
            zzj().o.a("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            gec gecVarZzl = zzl();
            efc efcVar = new efc(0);
            efcVar.b = this;
            efcVar.c = atomicReference;
            gecVarZzl.M(atomicReference, 10000L, "get trigger URIs", efcVar);
            List list = (List) atomicReference.get();
            if (list == null) {
                zzj().g.a("Timed out waiting for get trigger URIs");
                return;
            }
            gec gecVarZzl2 = zzl();
            y7a y7aVar = new y7a(17);
            y7aVar.b = this;
            y7aVar.c = list;
            gecVarZzl2.R(y7aVar);
        }
    }

    public final void h0() {
        String string;
        int i2;
        int i3;
        int i4;
        String string2;
        int i5;
        int i6;
        int i7;
        Bundle bundle;
        int i8;
        Bundle bundle2;
        I();
        zzj().n.a("Handle tcf update.");
        SharedPreferences sharedPreferencesO = G().O();
        HashMap map = new HashMap();
        try {
            string = sharedPreferencesO.getString("IABTCF_VendorConsents", "\u0000");
        } catch (ClassCastException unused) {
            string = "\u0000";
        }
        if (!"\u0000".equals(string) && string.length() > 754) {
            map.put("GoogleConsent", String.valueOf(string.charAt(754)));
        }
        try {
            i2 = sharedPreferencesO.getInt("IABTCF_gdprApplies", -1);
        } catch (ClassCastException unused2) {
            i2 = -1;
        }
        if (i2 != -1) {
            map.put("gdprApplies", String.valueOf(i2));
        }
        try {
            i3 = sharedPreferencesO.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        } catch (ClassCastException unused3) {
            i3 = -1;
        }
        if (i3 != -1) {
            map.put("EnableAdvertiserConsentMode", String.valueOf(i3));
        }
        try {
            i4 = sharedPreferencesO.getInt("IABTCF_PolicyVersion", -1);
        } catch (ClassCastException unused4) {
            i4 = -1;
        }
        if (i4 != -1) {
            map.put("PolicyVersion", String.valueOf(i4));
        }
        try {
            string2 = sharedPreferencesO.getString("IABTCF_PurposeConsents", "\u0000");
        } catch (ClassCastException unused5) {
            string2 = "\u0000";
        }
        if (!"\u0000".equals(string2)) {
            map.put("PurposeConsents", string2);
        }
        try {
            i5 = sharedPreferencesO.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused6) {
            i5 = -1;
        }
        if (i5 != -1) {
            map.put("CmpSdkID", String.valueOf(i5));
        }
        qgc qgcVar = new qgc(map);
        zzj().o.b("Tcf preferences read", qgcVar);
        ydc ydcVarG = G();
        ydcVarG.I();
        String string3 = ydcVarG.P().getString("stored_tcf_param", "");
        String strA = qgcVar.a();
        if (strA.equals(string3)) {
            return;
        }
        SharedPreferences.Editor editorEdit = ydcVarG.P().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        HashMap map2 = qgcVar.a;
        if ("1".equals(map2.get("GoogleConsent")) && "1".equals(map2.get("gdprApplies")) && "1".equals(map2.get("EnableAdvertiserConsentMode"))) {
            int iB = qgcVar.b();
            if (iB < 0) {
                bundle2 = Bundle.EMPTY;
            } else {
                String str = (String) map2.get("PurposeConsents");
                if (TextUtils.isEmpty(str)) {
                    bundle2 = Bundle.EMPTY;
                } else {
                    bundle = new Bundle();
                    String str2 = "denied";
                    if (str.length() > 0) {
                        bundle.putString(zzjj$zza.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
                    }
                    if (str.length() > 3) {
                        i7 = 2;
                        bundle.putString(zzjj$zza.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
                    } else {
                        i7 = 2;
                    }
                    if (str.length() <= 6 || iB < 4) {
                        i6 = 0;
                    } else {
                        String str3 = zzjj$zza.AD_USER_DATA.zze;
                        i6 = 0;
                        if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                            str2 = "granted";
                        }
                        bundle.putString(str3, str2);
                    }
                }
            }
            qgcVar = qgcVar;
            bundle = bundle2;
            i6 = 0;
            i7 = 2;
        } else {
            qgcVar = qgcVar;
            i6 = 0;
            i7 = 2;
            bundle = Bundle.EMPTY;
        }
        zzj().o.b("Consent generated from Tcf", bundle);
        if (bundle != Bundle.EMPTY) {
            Q(bundle, -30, ((oec) this.b).n.currentTimeMillis());
        }
        Bundle bundle3 = new Bundle();
        StringBuilder sb = new StringBuilder("1");
        try {
            String str4 = (String) map2.get("CmpSdkID");
            i8 = !TextUtils.isEmpty(str4) ? Integer.parseInt(str4) : -1;
        } catch (NumberFormatException unused7) {
        }
        if (i8 < 0 || i8 > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((i8 >> 6) & 63));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i8 & 63));
        }
        int iB2 = qgcVar.b();
        if (iB2 < 0 || iB2 > 63) {
            sb.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iB2));
        }
        Preconditions.checkArgument(true);
        if ("1".equals(map2.get("gdprApplies"))) {
            i6 = i7;
        }
        int i9 = i6 | 4;
        if ("1".equals(map2.get("EnableAdvertiserConsentMode"))) {
            i9 = i6 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9));
        bundle3.putString("_tcfd", sb.toString());
        l0(bundle3, TTConst.TRACK_TYPE_AUTO, "_tcf");
    }

    public final void i0() {
        zzog zzogVar;
        I();
        boolean z = false;
        this.o = false;
        if (d0().isEmpty() || this.j || (zzogVar = (zzog) d0().poll()) == null) {
            return;
        }
        hhc hhcVarH = H();
        if (hhcVarH.g == null) {
            hhcVarH.g = ra6.a(((oec) hhcVarH.b).a);
        }
        MeasurementManagerFutures$Api33Ext5JavaImpl measurementManagerFutures$Api33Ext5JavaImpl = hhcVarH.g;
        if (measurementManagerFutures$Api33Ext5JavaImpl == null) {
            return;
        }
        this.j = true;
        zzj().o.b("Registering trigger URI", zzogVar.zza);
        zu5 zu5VarF = measurementManagerFutures$Api33Ext5JavaImpl.f(Uri.parse(zzogVar.zza));
        if (zu5VarF != null) {
            zu5VarF.addListener(new s5(zu5VarF, 17, new byb(this, zzogVar, z), z), new qo0(this));
        } else {
            this.j = false;
            d0().add(zzogVar);
        }
    }

    public final void j0() {
        bfc bfcVar;
        oec oecVar = (oec) this.b;
        I();
        String strJ = G().o.j();
        if (strJ == null) {
            bfcVar = this;
        } else if ("unset".equals(strJ)) {
            bfcVar = this;
            bfcVar.P(oecVar.n.currentTimeMillis(), null, MBridgeConstans.DYNAMIC_VIEW_WX_APP, "_npa");
        } else {
            bfcVar = this;
            bfcVar.P(oecVar.n.currentTimeMillis(), Long.valueOf("true".equals(strJ) ? 1L : 0L), MBridgeConstans.DYNAMIC_VIEW_WX_APP, "_npa");
        }
        if (oecVar.f() && bfcVar.t) {
            bfcVar.zzj().n.a("Recording app launch after enabling measurement for the first time (FE)");
            bfcVar.e0();
            bfcVar.L().f.b();
            bfcVar.zzl().R(new nec(bfcVar));
            return;
        }
        bfcVar.zzj().n.a("Updating Scion state (FE)");
        xfc xfcVarN = oecVar.n();
        xfcVarN.I();
        xfcVarN.N();
        xfcVarN.S(new egc(xfcVarN, xfcVarN.a0(true), 3));
    }

    public final void k0(String str) {
        this.f343h.set(str);
    }

    public final void l0(Bundle bundle, String str, String str2) {
        I();
        S(bundle, str, str2, ((oec) this.b).n.currentTimeMillis());
    }
}
