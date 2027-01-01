package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class o20 {
    public final Context a;
    public final l52 b;
    public final Handler c;
    public final m20 d;
    public final au e;
    public final n20 f;
    public k20 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public opb f3774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d20 f3775i;
    public boolean j;

    public o20(Context context, l52 l52Var, d20 d20Var, opb opbVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = l52Var;
        this.f3775i = d20Var;
        this.f3774h = opbVar;
        int i2 = jya.a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.c = handler;
        this.d = jya.a >= 23 ? new m20(this) : null;
        this.e = new au(this, 1);
        k20 k20Var = k20.c;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f = uriFor != null ? new n20(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final void a(k20 k20Var) {
        cc2 cc2Var;
        if (!this.j || k20Var.equals(this.g)) {
            return;
        }
        this.g = k20Var;
        i62 i62Var = (i62) this.b.b;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = i62Var.f0;
        if (looper != looperMyLooper) {
            j2b.h(jl5.i("Current looper (", looperMyLooper == null ? "null" : looperMyLooper.getThread().getName(), ") is not the playback looper (", looper == null ? "null" : looper.getThread().getName(), ")"));
            return;
        }
        k20 k20Var2 = i62Var.w;
        if (k20Var2 == null || k20Var.equals(k20Var2)) {
            return;
        }
        i62Var.w = k20Var;
        du4 du4Var = i62Var.r;
        if (du4Var != null) {
            ub6 ub6Var = (ub6) du4Var.a;
            synchronized (ub6Var.a) {
                cc2Var = ub6Var.q;
            }
            if (cc2Var != null) {
                synchronized (cc2Var.c) {
                    cc2Var.f.getClass();
                }
            }
        }
    }

    public final void b(AudioDeviceInfo audioDeviceInfo) {
        opb opbVar = this.f3774h;
        if (Objects.equals(audioDeviceInfo, opbVar == null ? null : (AudioDeviceInfo) opbVar.b)) {
            return;
        }
        opb opbVar2 = audioDeviceInfo != null ? new opb(audioDeviceInfo, 6) : null;
        this.f3774h = opbVar2;
        a(k20.b(this.a, this.f3775i, opbVar2));
    }
}
