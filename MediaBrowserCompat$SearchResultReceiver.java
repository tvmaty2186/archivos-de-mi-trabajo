package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.os.ResultReceiver;
import defpackage.te6;
import defpackage.za6;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class MediaBrowserCompat$SearchResultReceiver extends ResultReceiver {
    private final za6 mCallback;
    private final Bundle mExtras;
    private final String mQuery;

    @Override // android.support.v4.os.ResultReceiver
    public final void a(int i2, Bundle bundle) {
        if (bundle != null) {
            bundle = te6.I0(bundle);
        }
        if (i2 != 0 || bundle == null || !bundle.containsKey("search_results")) {
            throw null;
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
        parcelableArray.getClass();
        ArrayList arrayList = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            arrayList.add((MediaBrowserCompat$MediaItem) parcelable);
        }
        throw null;
    }
}
