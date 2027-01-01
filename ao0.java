package defpackage;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ao0 implements f17 {
    public final /* synthetic */ BlobModule a;

    public ao0(BlobModule blobModule) {
        this.a = blobModule;
    }

    public final Pair a(Uri uri) {
        BlobModule blobModule = this.a;
        byte[] bytesFromUri = blobModule.getBytesFromUri(uri);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("blobId", blobModule.store(bytesFromUri));
        writableMapCreateMap.putInt("offset", 0);
        writableMapCreateMap.putInt(TJAdUnitConstants.String.SIZE, bytesFromUri.length);
        writableMapCreateMap.putString("type", blobModule.getMimeTypeFromUri(uri));
        writableMapCreateMap.putString("name", blobModule.getNameFromUri(uri));
        writableMapCreateMap.putDouble("lastModified", blobModule.getLastModifiedFromUri(uri));
        return new Pair(writableMapCreateMap, bytesFromUri);
    }
}
