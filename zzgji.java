package com.google.android.gms.internal.ads;

import android.view.InputEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgji {

    @Nullable
    private InputEvent zzb;

    @Nullable
    private MotionEvent zzc;
    private final ArrayDeque zza = new ArrayDeque();
    private zzgjg zzd = new zzgjg();

    public final synchronized void zza(InputEvent inputEvent) {
        try {
            this.zzb = inputEvent;
            if (inputEvent instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) inputEvent;
                if (motionEvent.getAction() == 1) {
                    this.zzc = MotionEvent.obtain(motionEvent);
                }
                this.zzd.zza(motionEvent);
                ArrayDeque arrayDeque = this.zza;
                if (arrayDeque.size() >= 6) {
                    arrayDeque.remove();
                }
                arrayDeque.add(new zzgjh(motionEvent));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzb(Map map) {
        try {
            InputEvent inputEvent = this.zzb;
            if (inputEvent != null) {
                map.put("evt", inputEvent);
            }
            MotionEvent motionEvent = this.zzc;
            if (motionEvent != null) {
                map.put("nv", motionEvent);
            }
            map.put("oe", this.zzd);
            ArrayDeque arrayDeque = this.zza;
            map.put("ro", arrayDeque.toArray(new zzgjh[arrayDeque.size()]));
            this.zzd = new zzgjg();
            arrayDeque.clear();
            MotionEvent motionEvent2 = this.zzc;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
                this.zzc = null;
            }
            this.zzb = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
