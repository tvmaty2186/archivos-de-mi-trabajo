package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.newleaf.app.android.victor.bean.SkuDetail;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class tm9 {
    public static fr5 a;
    public static final ArrayList b = new ArrayList();
    public static final Lazy c = a.b(new ue9(9));

    public static void a(SkuDetail skuDetail) {
        if (skuDetail.getCount_down() <= 0) {
            return;
        }
        d(new u58(skuDetail, 29));
    }

    public static void b() {
        d(new ue9(10));
    }

    public static SkuDetail c(SkuDetail skuDetail) {
        Object obj;
        skuDetail.getClass();
        ArrayList arrayList = b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            obj = arrayList.get(i2);
            i2++;
            SkuDetail skuDetail2 = (SkuDetail) obj;
            if (skuDetail2.getGid() == skuDetail.getGid() && skuDetail2.getType() == skuDetail.getType() && Intrinsics.b(skuDetail2.getProduct_id(), skuDetail.getProduct_id())) {
                return (SkuDetail) obj;
            }
        }
        obj = null;
        return (SkuDetail) obj;
    }

    public static void d(Function0 function0) {
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            ((Handler) c.getValue()).post(new oc(26, function0));
        }
    }
}
