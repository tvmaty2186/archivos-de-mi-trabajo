package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ydc extends wec {
    public static final Pair B = new Pair("", 0L);
    public final geb A;
    public SharedPreferences d;
    public final Object e;
    public SharedPreferences f;
    public eu7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zt9 f4622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h20 f4623i;
    public String j;
    public boolean k;
    public long l;
    public final zt9 m;
    public final zdc n;
    public final h20 o;
    public final geb p;
    public final zdc q;
    public final zt9 r;
    public final zt9 s;
    public boolean t;
    public final zdc u;
    public final zdc v;
    public final zt9 w;
    public final h20 x;
    public final h20 y;
    public final zt9 z;

    public ydc(oec oecVar) {
        super(oecVar);
        this.e = new Object();
        this.m = new zt9(this, "session_timeout", 1800000L);
        this.n = new zdc(this, "start_new_session", true);
        this.r = new zt9(this, "last_pause_time", 0L);
        this.s = new zt9(this, "session_id", 0L);
        this.o = new h20(this, "non_personalized_ads");
        this.p = new geb(this, "last_received_uri_timestamps_by_source");
        this.q = new zdc(this, "allow_remote_dynamite", false);
        this.f4622h = new zt9(this, "first_open_time", 0L);
        Preconditions.checkNotEmpty("app_install_time");
        this.f4623i = new h20(this, "app_instance_id");
        this.u = new zdc(this, "app_backgrounded", false);
        this.v = new zdc(this, "deep_link_retrieval_complete", false);
        this.w = new zt9(this, "deep_link_retrieval_attempts", 0L);
        this.x = new h20(this, "firebase_feature_rollouts");
        this.y = new h20(this, "deferred_attribution_cache");
        this.z = new zt9(this, "deferred_attribution_cache_timestamp", 0L);
        this.A = new geb(this, "default_event_parameters");
    }

    @Override // defpackage.wec
    public final boolean L() {
        return true;
    }

    public final boolean M(long j) {
        return j - this.m.f() > this.r.f();
    }

    public final void N(boolean z) {
        I();
        zzj().o.b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = P().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final SharedPreferences O() {
        I();
        J();
        if (this.f == null) {
            synchronized (this.e) {
                try {
                    if (this.f == null) {
                        String str = ((oec) this.b).a.getPackageName() + "_preferences";
                        zzj().o.b("Default prefs file", str);
                        this.f = ((oec) this.b).a.getSharedPreferences(str, 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f;
    }

    public final SharedPreferences P() {
        I();
        J();
        Preconditions.checkNotNull(this.d);
        return this.d;
    }

    public final SparseArray Q() {
        Bundle bundleB = this.p.b();
        int[] intArray = bundleB.getIntArray("uriSources");
        long[] longArray = bundleB.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            zzj().g.a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i2 = 0; i2 < intArray.length; i2++) {
            sparseArray.put(intArray[i2], Long.valueOf(longArray[i2]));
        }
        return sparseArray;
    }

    public final xec R() {
        I();
        return xec.f(P().getInt("consent_source", 100), P().getString("consent_settings", "G1"));
    }
}
