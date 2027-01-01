package io.adjoe.foundation;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import io.adjoe.internal.imageloader.DefaultImageLoader;
import java.net.URL;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3025j extends Lambda implements Function0 {
    public final /* synthetic */ DefaultImageLoader a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3025j(DefaultImageLoader defaultImageLoader, String str, Integer num, Integer num2, Function1 function1, Function1 function2) {
        super(0);
        this.a = defaultImageLoader;
        this.b = str;
        this.c = num;
        this.d = num2;
        this.e = function1;
        this.f = function2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            String cacheKey = this.a.getCacheKey(this.b, this.c, this.d);
            Bitmap bitmapDecodeStream = (Bitmap) DefaultImageLoader.memoryCache.get(cacheKey);
            if (bitmapDecodeStream == null) {
                String str = this.b;
                Integer num = this.c;
                Integer num2 = this.d;
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str).openStream());
                if (num == null || num2 == null) {
                    DefaultImageLoader.memoryCache.put(cacheKey, bitmapDecodeStream);
                } else {
                    bitmapDecodeStream.getClass();
                    bitmapDecodeStream = Bitmap.createScaledBitmap(bitmapDecodeStream, num.intValue(), num2.intValue(), true);
                    bitmapDecodeStream.getClass();
                    DefaultImageLoader.memoryCache.put(cacheKey, bitmapDecodeStream);
                }
            }
            this.a.exec.cpu(new C3023i(this.f, bitmapDecodeStream));
        } catch (Exception e) {
            this.e.invoke(e);
        }
        return Unit.a;
    }
}
