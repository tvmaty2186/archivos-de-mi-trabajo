package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.imagepipeline.core.DownsampleMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c88 {
    public final ContentResolver a;
    public final Resources b;
    public final AssetManager c;
    public final z64 d;
    public final gs4 e;
    public final ph6 f;
    public final DownsampleMode g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x72 f417i;
    public final ah6 j;
    public final l2a k;
    public final b72 l;
    public final b72 m;
    public final s62 n;
    public final pz o;
    public final opb p;
    public final int q;

    public c88(Context context, z64 z64Var, mna mnaVar, ph6 ph6Var, DownsampleMode downsampleMode, boolean z, x72 x72Var, ah6 ah6Var, b72 b72Var, b72 b72Var2, vv2 vv2Var, s62 s62Var, pz pzVar, opb opbVar) {
        this.a = context.getApplicationContext().getContentResolver();
        this.b = context.getApplicationContext().getResources();
        this.c = context.getApplicationContext().getAssets();
        this.d = z64Var;
        this.e = mnaVar;
        this.f = ph6Var;
        this.g = downsampleMode;
        this.f416h = z;
        this.f417i = x72Var;
        this.j = ah6Var;
        this.m = b72Var;
        this.l = b72Var2;
        this.k = vv2Var;
        this.n = s62Var;
        this.o = pzVar;
        new mf9();
        new mf9();
        this.q = VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        this.p = opbVar;
    }
}
