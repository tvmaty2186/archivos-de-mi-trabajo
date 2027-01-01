package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.sdk.AppLovinSdkUtils;
import defpackage.s20;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class j extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f649h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Float f650i = Float.valueOf(15.0f);
    private final AudioManager a;
    private final Context b;
    private final l c;
    private final Set d = new HashSet();
    private final Object e = new Object();
    private boolean f;
    private int g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface a {
        void a(int i2);
    }

    public j(l lVar) {
        this.c = lVar;
        Context contextP = l.p();
        this.b = contextP;
        this.a = (AudioManager) contextP.getSystemService("audio");
    }

    private Float a() {
        AudioManager audioManager = this.a;
        if (audioManager == null) {
            return f650i;
        }
        try {
            return Float.valueOf(audioManager.getStreamMaxVolume(3));
        } catch (Throwable th) {
            this.c.Q();
            if (p.a()) {
                this.c.Q().a("AudioSessionManager", "Unable to collect the maximum device volume", th);
            }
            return f650i;
        }
    }

    private void b(int i2) {
        if (this.f) {
            return;
        }
        this.c.Q();
        if (p.a()) {
            this.c.Q().a("AudioSessionManager", "Ringer mode is " + i2);
        }
        synchronized (this.e) {
            try {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    AppLovinSdkUtils.runOnUiThread(new s20((a) it.next(), i2, 27));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d() {
        this.c.Q();
        if (p.a()) {
            this.c.Q().a("AudioSessionManager", "Observing ringer mode...");
        }
        this.g = f649h;
        this.b.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    private void e() {
        this.c.Q();
        if (p.a()) {
            this.c.Q().a("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.b.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public int c() {
        return this.a.getRingerMode();
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f = true;
            this.g = this.a.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f = false;
            if (this.g != this.a.getRingerMode()) {
                this.g = f649h;
                b(this.a.getRingerMode());
            }
        }
    }

    public static boolean a(int i2) {
        return i2 == 0 || i2 == 1;
    }

    public void a(a aVar) {
        synchronized (this.e) {
            try {
                if (this.d.contains(aVar)) {
                    return;
                }
                this.d.add(aVar);
                if (this.d.size() == 1) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            b(this.a.getRingerMode());
        }
    }

    public Float b() {
        AudioManager audioManager = this.a;
        if (audioManager == null) {
            return null;
        }
        try {
            return Float.valueOf(audioManager.getStreamVolume(3) / a().floatValue());
        } catch (Throwable th) {
            this.c.Q();
            if (p.a()) {
                this.c.Q().a("AudioSessionManager", "Unable to collect device volume", th);
            }
            return null;
        }
    }

    public void b(a aVar) {
        synchronized (this.e) {
            try {
                if (this.d.contains(aVar)) {
                    this.d.remove(aVar);
                    if (this.d.isEmpty()) {
                        e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
