package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gy4 implements hy4 {
    public final InputContentInfo a;

    public gy4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // defpackage.hy4
    public final Object f() {
        return this.a;
    }

    @Override // defpackage.hy4
    public final ClipDescription getDescription() {
        return this.a.getDescription();
    }

    @Override // defpackage.hy4
    public final Uri j() {
        return this.a.getContentUri();
    }

    @Override // defpackage.hy4
    public final void l() {
        this.a.requestPermission();
    }

    @Override // defpackage.hy4
    public final Uri r() {
        return this.a.getLinkUri();
    }

    public gy4(Object obj) {
        this.a = (InputContentInfo) obj;
    }
}
