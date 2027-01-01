package io.bidmachine.util;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import defpackage.p20;
import defpackage.x7c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final AudioManager a;
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final p20 d;
    public final Lazy e;

    public a(Context context) {
        context.getClass();
        AudioManager audioManager = null;
        try {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            Object systemService = applicationContext.getSystemService("audio");
            audioManager = (AudioManager) (systemService instanceof AudioManager ? systemService : null);
        } catch (Throwable unused) {
        }
        this.a = audioManager;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
        this.d = new p20(0);
        this.e = kotlin.a.b(new Function0<AudioFocusRequest>() { // from class: io.bidmachine.util.AudioFocusManager$audioFocusRequest$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AudioFocusRequest invoke() {
                return a.a(this.this$0);
            }
        });
    }

    public static final AudioFocusRequest a(a aVar) {
        aVar.getClass();
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setOnAudioFocusChangeListener(aVar.d).build();
        audioFocusRequestBuild.getClass();
        return audioFocusRequestBuild;
    }

    public final void b() {
        AudioManager audioManager = this.a;
        if (audioManager != null && this.b.compareAndSet(true, false)) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    audioManager.abandonAudioFocusRequest(x7c.c(this.e.getValue()));
                } else {
                    audioManager.abandonAudioFocus(this.d);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean c() {
        Integer numValueOf;
        AudioManager audioManager = this.a;
        if (audioManager == null) {
            return false;
        }
        AtomicBoolean atomicBoolean = this.b;
        if (!atomicBoolean.compareAndSet(false, true)) {
            return true;
        }
        try {
            numValueOf = Integer.valueOf(Build.VERSION.SDK_INT >= 26 ? audioManager.requestAudioFocus(x7c.c(this.e.getValue())) : audioManager.requestAudioFocus(this.d, 3, 2));
        } catch (Throwable unused) {
            numValueOf = null;
        }
        boolean z = (numValueOf != null ? numValueOf.intValue() : 0) == 1;
        if (!z) {
            atomicBoolean.set(false);
        }
        return z;
    }
}
