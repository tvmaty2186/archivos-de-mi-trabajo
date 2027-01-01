package defpackage;

import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.image.ImageLoaderModule;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zs4 extends GuardedAsyncTask {
    public final /* synthetic */ Promise a;
    public final /* synthetic */ ImageLoaderModule b;
    public final /* synthetic */ ReadableArray c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs4(Promise promise, ImageLoaderModule imageLoaderModule, ReadableArray readableArray, ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.a = promise;
        this.b = imageLoaderModule;
        this.c = readableArray;
        reactApplicationContext.getClass();
    }

    @Override // com.facebook.react.bridge.GuardedAsyncTask
    public final void doInBackgroundGuarded(Object[] objArr) {
        ((Void[]) objArr).getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        ht4 imagePipeline = this.b.getImagePipeline();
        ReadableArray readableArray = this.c;
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            String string = readableArray.getString(i2);
            if (string != null && string.length() != 0) {
                Uri uri = Uri.parse(string);
                imagePipeline.getClass();
                if (uri == null ? false : imagePipeline.f.e(new kw3(uri, 5))) {
                    readableMapBuilder.put(string, "memory");
                } else if (imagePipeline.b(uri, ImageRequest$CacheChoice.SMALL) || imagePipeline.b(uri, ImageRequest$CacheChoice.DEFAULT) || imagePipeline.b(uri, ImageRequest$CacheChoice.DYNAMIC)) {
                    readableMapBuilder.put(string, "disk");
                }
            }
        }
        this.a.resolve(writableMapCreateMap);
    }
}
