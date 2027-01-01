package io.bidmachine.iab.vast.activity;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import defpackage.d44;
import defpackage.eb0;
import defpackage.fra;
import defpackage.gb6;
import defpackage.jx6;
import defpackage.lp;
import defpackage.rza;
import defpackage.sya;
import defpackage.uza;
import defpackage.ve;
import defpackage.yna;
import defpackage.yq4;
import defpackage.yza;
import defpackage.zza;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.vast.VastPlaybackListener;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.internal.q;
import io.bidmachine.rendering.internal.AdActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class VastActivity extends AdActivity {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ConcurrentHashMap f3171i = new ConcurrentHashMap();
    public static final ConcurrentHashMap j = new ConcurrentHashMap();
    public static WeakReference k;
    public static WeakReference l;
    public static WeakReference m;
    public yza c;
    public VastView d;
    public rza e;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3172h;
    public final gb6 b = new gb6(this);
    public boolean f = false;

    @Override // io.bidmachine.rendering.internal.AdActivity
    public final void a() {
        VastView vastView = this.d;
        if (vastView != null) {
            vastView.x();
        }
    }

    public final void b(int i2) {
        int i3;
        if (i2 == 1) {
            i3 = 7;
        } else {
            i3 = i2 == 2 ? 6 : 4;
        }
        setRequestedOrientation(i3);
    }

    public final void c(yza yzaVar) {
        rza rzaVar = this.e;
        if (rzaVar != null && !this.f3172h) {
            q qVar = rzaVar.c;
            if (qVar != null) {
                qVar.a();
            }
            ((AdProcessCallback) ((d44) rzaVar.a).b).processClosed();
        }
        this.f3172h = true;
        try {
            getWindow().clearFlags(128);
        } catch (Exception e) {
            uza.b("VastActivity", e.getMessage(), new Object[0]);
        }
        if (yzaVar != null) {
            b(yzaVar.l);
        }
        yna ynaVar = fra.a;
        lp.e(this);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    @Override // io.bidmachine.rendering.internal.AdActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        rza rzaVar;
        VastView vastView;
        int i2;
        Integer numValueOf;
        super.onCreate(bundle);
        this.c = zza.a(getIntent().getStringExtra("vast_request_id"));
        if (bundle != null && bundle.getBoolean("isFinishedPerformed")) {
            finish();
            return;
        }
        yza yzaVar = this.c;
        if (yzaVar == null) {
            yq4 yq4VarA = yq4.a("VastRequest is null");
            rza rzaVar2 = this.e;
            if (rzaVar2 != null) {
                Object obj = rzaVar2.a;
                eb0 eb0VarJ = jx6.J(yq4VarA);
                ve veVar = (ve) obj;
                veVar.getClass();
                ((AdProcessCallback) veVar.b).processShowFail(eb0VarJ);
            }
            c(null);
            return;
        }
        if (bundle == null) {
            int i3 = yzaVar.r;
            if (i3 > -1) {
                numValueOf = Integer.valueOf(i3);
            } else {
                if (yzaVar.m) {
                    VastAd vastAd = yzaVar.d;
                    if (vastAd != null) {
                        MediaFileTag pickedMediaFileTag = vastAd.getPickedMediaFileTag();
                        int width = pickedMediaFileTag.getWidth();
                        int height = pickedMediaFileTag.getHeight();
                        Handler handler = sya.a;
                        if (width > height) {
                            i2 = 2;
                        } else {
                            i2 = 1;
                        }
                    } else {
                        i2 = 2;
                    }
                } else {
                    i2 = 0;
                }
                numValueOf = (i2 == 0 || i2 == getResources().getConfiguration().orientation) ? null : Integer.valueOf(i2);
            }
            if (numValueOf != null) {
                b(numValueOf.intValue());
                try {
                    if ((getPackageManager().getActivityInfo(getComponentName(), 65536).configChanges & 128) == 0) {
                        return;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
        }
        yza yzaVar2 = this.c;
        String str = yzaVar2.a;
        ConcurrentHashMap concurrentHashMap = f3171i;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(str);
        if (weakReference == null || weakReference.get() == null) {
            concurrentHashMap.remove(yzaVar2.a);
            rzaVar = null;
        } else {
            rzaVar = (rza) weakReference.get();
        }
        this.e = rzaVar;
        yza yzaVar3 = this.c;
        String str2 = yzaVar3.a;
        ConcurrentHashMap concurrentHashMap2 = j;
        WeakReference weakReference2 = (WeakReference) concurrentHashMap2.get(str2);
        if (weakReference2 == null || weakReference2.get() == null) {
            concurrentHashMap2.remove(yzaVar3.a);
            vastView = null;
        } else {
            vastView = (VastView) weakReference2.get();
        }
        this.d = vastView;
        if (vastView == null) {
            this.f = true;
            this.d = new VastView(this, null);
        }
        this.d.setId(1);
        this.d.setListener(this.b);
        WeakReference weakReference3 = k;
        if (weakReference3 != null) {
            this.d.setPlaybackListener((VastPlaybackListener) weakReference3.get());
        }
        WeakReference weakReference4 = l;
        if (weakReference4 != null) {
            this.d.setAdMeasurer((VastAdMeasurer) weakReference4.get());
        }
        WeakReference weakReference5 = m;
        if (weakReference5 != null) {
            this.d.setPostBannerAdMeasurer((MraidAdMeasurer) weakReference5.get());
        }
        if (bundle != null && bundle.getBoolean("isLoadPerformed")) {
            VastView vastView2 = this.d;
            yna ynaVar = fra.a;
            lp.g(this);
            sya.h(vastView2);
            setContentView(vastView2);
            lp.a(this);
            sya.a(this);
            return;
        }
        this.g = true;
        if (this.d.j(this.c, Boolean.TRUE, false)) {
            VastView vastView3 = this.d;
            yna ynaVar2 = fra.a;
            lp.g(this);
            sya.h(vastView3);
            setContentView(vastView3);
            lp.a(this);
            sya.a(this);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        yza yzaVar;
        VastView vastView;
        super.onDestroy();
        if (isChangingConfigurations() || (yzaVar = this.c) == null) {
            return;
        }
        VastView vastView2 = this.d;
        if (vastView2 != null) {
            vastView2.A();
        }
        c(yzaVar);
        if (this.f && (vastView = this.d) != null) {
            vastView.t();
        }
        f3171i.remove(this.c.a);
        j.remove(this.c.a);
        k = null;
        l = null;
        m = null;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("isLoadPerformed", this.g);
        bundle.putBoolean("isFinishedPerformed", this.f3172h);
    }
}
