package defpackage;

import androidx.media.MediaBrowserServiceCompat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class eb6 extends x72 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f2672h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb6(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.f2672h = mediaBrowserServiceCompat;
    }

    @Override // defpackage.x72
    public final void g() {
        db6 db6Var = new db6(this, this.f2672h);
        this.c = db6Var;
        db6Var.onCreate();
    }
}
