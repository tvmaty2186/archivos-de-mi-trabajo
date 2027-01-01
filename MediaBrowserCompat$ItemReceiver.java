package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.os.ResultReceiver;
import defpackage.te6;
import defpackage.va6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class MediaBrowserCompat$ItemReceiver extends ResultReceiver {
    private final va6 mCallback;
    private final String mMediaId;

    @Override // android.support.v4.os.ResultReceiver
    public final void a(int i2, Bundle bundle) {
        if (bundle != null) {
            bundle = te6.I0(bundle);
        }
        if (i2 != 0 || bundle == null || !bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
