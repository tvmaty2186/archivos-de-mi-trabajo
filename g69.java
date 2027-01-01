package defpackage;

import android.graphics.SurfaceTexture;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g69 implements SurfaceTexture.OnFrameAvailableListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g69(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((h69) obj).a.set(true);
                break;
            default:
                ((i69) obj).a.set(true);
                break;
        }
    }
}
