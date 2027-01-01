package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoOptions;
import com.vungle.ads.NativeAd;
import com.vungle.ads.internal.ui.view.MediaView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wkb implements okb {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ VideoOptions d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ykb f;

    public wkb(ykb ykbVar, Context context, String str, int i2, VideoOptions videoOptions, String str2) {
        this.f = ykbVar;
        this.a = context;
        this.b = str;
        this.c = i2;
        this.d = videoOptions;
        this.e = str2;
    }

    @Override // defpackage.okb
    public final void a() {
        ykb ykbVar = this.f;
        ykbVar.f.getClass();
        Context context = this.a;
        context.getClass();
        String str = this.b;
        str.getClass();
        NativeAd nativeAd = new NativeAd(context, str);
        ykbVar.c = nativeAd;
        nativeAd.setAdOptionsPosition(this.c);
        ykbVar.c.setAdListener(ykbVar);
        ykbVar.c.setAdapterAdFormat("VungleRtbNativeAd");
        VideoOptions videoOptions = this.d;
        if (videoOptions != null) {
            ykbVar.c.getVideoOptions().setStartMuted(Boolean.valueOf(videoOptions.getStartMuted()));
        }
        ykbVar.d = new MediaView(context);
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2)) {
            ykbVar.c.getAdConfig().setWatermark(str2);
        }
        ykbVar.c.load(ykbVar.e);
    }

    @Override // defpackage.okb
    public final void b(AdError adError) {
        adError.toString();
        this.f.a.onFailure(adError);
    }
}
