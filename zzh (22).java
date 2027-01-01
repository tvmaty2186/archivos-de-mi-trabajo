package com.google.ads.interactivemedia.v3.impl;

import android.app.Activity;
import android.app.Application;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.impl.data.ActivityMonitorData;
import com.google.ads.interactivemedia.v3.impl.data.BoundingRectData;
import com.google.ads.interactivemedia.v3.impl.data.JavaScriptMsgData;
import com.google.ads.interactivemedia.v3.internal.zzdy;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.google.ads.interactivemedia.v3.internal.zzpg;
import com.google.ads.interactivemedia.v3.internal.zzts;
import com.google.ads.interactivemedia.v3.internal.zzub;
import defpackage.dv9;
import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzh implements zzby {
    private final zzbz zza;
    private final String zzb;
    private final View zzc;
    private final zzub zzg;

    @Nullable
    private Activity zze = null;

    @Nullable
    private zzc zzd = null;
    private boolean zzf = false;

    public zzh(String str, zzbz zzbzVar, View view, zzub zzubVar) {
        this.zzb = str;
        this.zza = zzbzVar;
        this.zzc = view;
        this.zzg = zzubVar;
    }

    private static BoundingRectData zzl(BoundingRectData boundingRectData, float f) {
        BoundingRectData.Builder builder = BoundingRectData.builder();
        builder.left((int) Math.ceil(boundingRectData.left() / f));
        builder.top((int) Math.ceil(boundingRectData.top() / f));
        builder.height((int) Math.ceil(boundingRectData.height() / f));
        builder.width((int) Math.ceil(boundingRectData.width() / f));
        return builder.build();
    }

    private final DisplayMetrics zzm() {
        return this.zzc.getContext().getResources().getDisplayMetrics();
    }

    private final zu5 zzn(String str, String str2, String str3) {
        zu5 zu5VarZze;
        BoundingRectData.Builder builder = BoundingRectData.builder();
        View view = this.zzc;
        BoundingRectData boundingRectDataZzl = zzl(builder.locationOnScreenOfView(view).build(), zzm().density);
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        IBinder windowToken = view.getWindowToken();
        if (!globalVisibleRect || windowToken == null || !view.isShown()) {
            rect.set(0, 0, 0, 0);
        }
        BoundingRectData.Builder builder2 = BoundingRectData.builder();
        builder2.left(rect.left);
        builder2.top(rect.top);
        builder2.height(rect.height());
        builder2.width(rect.width());
        BoundingRectData boundingRectDataZzl2 = zzl(builder2.build(), zzm().density);
        boolean z = (view.getGlobalVisibleRect(new Rect()) && view.isShown()) ? false : true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final ActivityMonitorData.Builder builder3 = ActivityMonitorData.builder();
        builder3.queryId(str);
        builder3.eventId(str2);
        builder3.appState(str3);
        builder3.nativeTime(jCurrentTimeMillis);
        builder3.nativeViewHidden(z);
        builder3.nativeViewBounds(boundingRectDataZzl);
        builder3.nativeViewVisibleBounds(boundingRectDataZzl2);
        final AudioManager audioManager = (AudioManager) view.getContext().getSystemService("audio");
        if (audioManager == null) {
            zu5VarZze = zzts.zza(Double.valueOf(0.0d));
        } else {
            zzub zzubVar = this.zzg;
            zu5VarZze = zzts.zze(zzubVar.submit(new Callable() { // from class: com.google.ads.interactivemedia.v3.impl.zzg
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    AudioManager audioManager2 = audioManager;
                    int streamVolume = audioManager2.getStreamVolume(3);
                    int streamMaxVolume = audioManager2.getStreamMaxVolume(3);
                    return streamMaxVolume == 0 ? Double.valueOf(0.0d) : Double.valueOf(((double) streamVolume) / ((double) streamMaxVolume));
                }
            }), Throwable.class, zzd.zza, zzubVar);
        }
        return zzts.zzg(zu5VarZze, new zzpg() { // from class: com.google.ads.interactivemedia.v3.impl.zze
            @Override // com.google.ads.interactivemedia.v3.internal.zzpg
            public final /* synthetic */ Object apply(Object obj) {
                double dDoubleValue = ((Double) obj).doubleValue();
                ActivityMonitorData.Builder builder4 = builder3;
                builder4.nativeVolume(dDoubleValue);
                return builder4.build();
            }
        }, this.zzg);
    }

    public final void zza(boolean z) {
        this.zzf = z;
    }

    public final void zzb() {
        Application applicationZzc;
        if (!this.zzf || (applicationZzc = zzdy.zzc(this.zzc.getContext())) == null) {
            return;
        }
        zzc zzcVar = new zzc(this);
        this.zzd = zzcVar;
        applicationZzc.registerActivityLifecycleCallbacks(zzcVar);
    }

    public final void zzc() {
        zzc zzcVar;
        Application applicationZzc = zzdy.zzc(this.zzc.getContext());
        if (applicationZzc == null || (zzcVar = this.zzd) == null) {
            return;
        }
        applicationZzc.unregisterActivityLifecycleCallbacks(zzcVar);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzby
    public final void zzd(JavaScriptMessage javaScriptMessage) {
        JavaScriptMsgData javaScriptMsgData = (JavaScriptMsgData) javaScriptMessage.zzc();
        JavaScriptMessage.MsgType msgTypeZzb = javaScriptMessage.zzb();
        final String strZzd = javaScriptMessage.zzd();
        if (javaScriptMsgData != null) {
            JavaScriptMessage.MsgType msgType = JavaScriptMessage.MsgType.activate;
            if (msgTypeZzb.ordinal() != 40) {
                return;
            }
            zzts.zzg(zzn(javaScriptMsgData.queryId, javaScriptMsgData.eventId, ""), new zzpg() { // from class: com.google.ads.interactivemedia.v3.impl.zzf
                @Override // com.google.ads.interactivemedia.v3.internal.zzpg
                public final /* synthetic */ Object apply(Object obj) {
                    this.zza.zze(strZzd, (ActivityMonitorData) obj);
                    return null;
                }
            }, this.zzg);
            return;
        }
        String strValueOf = String.valueOf(msgTypeZzb);
        int length = strValueOf.length();
        StringBuilder sb = new StringBuilder(String.valueOf(strZzd).length() + length + 43 + 13);
        dv9.x(sb, "Received monitor message: ", strValueOf, " for session id: ", strZzd);
        sb.append(" with no data");
        zzfc.zzb(sb.toString());
    }

    public final /* synthetic */ Object zze(String str, ActivityMonitorData activityMonitorData) {
        this.zza.zzj(new JavaScriptMessage(JavaScriptMessage.MsgChannel.activityMonitor, JavaScriptMessage.MsgType.viewability, str, activityMonitorData, null));
        return null;
    }

    public final /* synthetic */ zu5 zzf(String str, String str2, String str3) {
        return zzn("", "", str3);
    }

    public final /* synthetic */ zzbz zzg() {
        return this.zza;
    }

    public final /* synthetic */ String zzh() {
        return this.zzb;
    }

    public final /* synthetic */ Activity zzi() {
        return this.zze;
    }

    public final /* synthetic */ void zzj(Activity activity) {
        this.zze = activity;
    }

    public final /* synthetic */ zzub zzk() {
        return this.zzg;
    }
}
