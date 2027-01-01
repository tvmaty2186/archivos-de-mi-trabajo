package defpackage;

import com.facebook.drawee.controller.AbstractDraweeControllerBuilder$CacheLevel;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 implements l2a {
    public final /* synthetic */ pq7 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ AbstractDraweeControllerBuilder$CacheLevel e;
    public final /* synthetic */ t0 f;

    public s0(t0 t0Var, pq7 pq7Var, String str, Object obj, Object obj2, AbstractDraweeControllerBuilder$CacheLevel abstractDraweeControllerBuilder$CacheLevel) {
        this.f = t0Var;
        this.a = pq7Var;
        this.b = str;
        this.c = obj;
        this.d = obj2;
        this.e = abstractDraweeControllerBuilder$CacheLevel;
    }

    @Override // defpackage.l2a
    public final Object get() {
        ImageRequest$RequestLevel imageRequest$RequestLevel;
        t0 t0Var = this.f;
        pq7 pq7Var = this.a;
        String str = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        AbstractDraweeControllerBuilder$CacheLevel abstractDraweeControllerBuilder$CacheLevel = this.e;
        ut4 ut4Var = (ut4) obj;
        ht4 ht4Var = ((rq7) t0Var).k;
        int i2 = qq7.a[abstractDraweeControllerBuilder$CacheLevel.ordinal()];
        if (i2 == 1) {
            imageRequest$RequestLevel = ImageRequest$RequestLevel.FULL_FETCH;
        } else if (i2 == 2) {
            imageRequest$RequestLevel = ImageRequest$RequestLevel.DISK_CACHE;
        } else {
            if (i2 != 3) {
                throw new RuntimeException("Cache level" + abstractDraweeControllerBuilder$CacheLevel + "is not supported. ");
            }
            imageRequest$RequestLevel = ImageRequest$RequestLevel.BITMAP_MEMORY_CACHE;
        }
        ImageRequest$RequestLevel imageRequest$RequestLevel2 = imageRequest$RequestLevel;
        synchronized (pq7Var) {
        }
        return ht4Var.a(ut4Var, obj2, imageRequest$RequestLevel2, null, str);
    }

    public final String toString() {
        i93 i93VarJ0 = tv.j0(this);
        i93VarJ0.y(this.c.toString(), "request");
        return i93VarJ0.toString();
    }
}
