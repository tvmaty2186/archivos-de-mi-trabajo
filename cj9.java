package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.SharePhoto;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cj9 extends ve {
    public Bitmap c;
    public Uri d;
    public boolean e;
    public String f;

    public final void J(SharePhoto sharePhoto) {
        if (sharePhoto == null) {
            return;
        }
        Bundle bundle = ((ShareMedia) sharePhoto).params;
        bundle.getClass();
        ((Bundle) this.b).putAll(bundle);
        this.c = sharePhoto.getBitmap();
        this.d = sharePhoto.getImageUrl();
        this.e = sharePhoto.getUserGenerated();
        this.f = sharePhoto.getCaption();
    }
}
