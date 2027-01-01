package defpackage;

import android.graphics.BitmapFactory;
import android.os.Handler;
import android.widget.ImageView;
import com.bumptech.glide.load.DecodeFormat;
import com.newleaf.app.android.victor.R;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sg1 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static final Lazy c = a.b(new ba1(13));
    public static final Lazy d = a.b(new ba1(14));
    public static final Lazy e = a.b(new ba1(15));
    public static final Lazy f = a.b(new ba1(16));

    public static final void a(String str, u44 u44Var, Function1 function1) {
        Integer numA;
        Integer numA2;
        jv2 jv2Var = (jv2) f.getValue();
        if (jv2Var == null) {
            function1.invoke(new IOException("disk cache is null"));
            return;
        }
        Boolean bool = Boolean.TRUE;
        ConcurrentHashMap concurrentHashMap = a;
        concurrentHashMap.put(str, bool);
        try {
            r94 r94Var = new r94(str);
            jv2Var.c(r94Var, new qf(str, 7));
            File fileA = jv2Var.a(r94Var);
            if (fileA != null && fileA.exists()) {
                String path = fileA.getPath();
                path.getClass();
                int[] iArrD = d(path);
                int iIntValue = 0;
                int iIntValue2 = (iArrD == null || (numA2 = oz.A(0, iArrD)) == null) ? 0 : numA2.intValue();
                if (iArrD != null && (numA = oz.A(1, iArrD)) != null) {
                    iIntValue = numA.intValue();
                }
                String path2 = fileA.getPath();
                path2.getClass();
                u44Var.invoke(path2, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
            } else if (!Thread.interrupted()) {
                function1.invoke(new IOException(str + ", download fail"));
            }
        } catch (Exception e2) {
            function1.invoke(e2);
        } finally {
            concurrentHashMap.remove(str);
        }
    }

    public static final Handler b() {
        return (Handler) c.getValue();
    }

    public static final void c() {
        if (h()) {
            for (cg1 cg1Var : b) {
                if (!cg1Var.a().isShutdown()) {
                    cg1Var.a().execute(new u81(cg1Var, 4));
                }
            }
        }
    }

    public static int[] d(String str) {
        int i2;
        str.getClass();
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inSampleSize = 1;
            BitmapFactory.decodeFile(str, options);
            int i3 = options.outWidth;
            if (i3 <= 0 || (i2 = options.outHeight) <= 0) {
                return null;
            }
            return new int[]{i3, i2};
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void e(ImageView imageView, String str, Function0 function0, Function1 function1) {
        try {
            ((wu8) ((wu8) ((wu8) ((wu8) ((wu8) com.bumptech.glide.a.d(imageView.getContext()).r(str).i()).h(pv2.b)).m(DecodeFormat.PREFER_ARGB_8888)).u(R.drawable.bg_comic_pre)).l(R.drawable.bg_comic_pre)).G(new rg1(0, function1, function0)).M(imageView);
        } catch (Exception e2) {
            function1.invoke(e2);
        }
    }

    public static void f(ed0 ed0Var, ImageView imageView, r94 r94Var, rn4 rn4Var) {
        ed0Var.getClass();
        imageView.getClass();
        String strG = ed0Var.g();
        if (strG == null || strG.length() == 0) {
            rn4Var.onError(new IOException("preload url is empty"));
            return;
        }
        int i2 = 0;
        if (ed0Var.i()) {
            rn4Var.b();
            rn4Var.a();
            String str = ed0Var.a;
            str.getClass();
            e(imageView, str, new mg1(rn4Var, 0), new ng1(ed0Var, imageView, rn4Var));
            return;
        }
        rn4Var.b();
        Object tag = imageView.getTag(R.id.comic_key_tag_download_future);
        Future future = tag instanceof Future ? (Future) tag : null;
        if (future != null && !future.isDone()) {
            imageView.setTag(R.id.comic_key_tag_load_id, null);
            future.cancel(true);
        }
        imageView.setTag(R.id.comic_key_tag_load_id, ed0Var.e());
        imageView.setTag(R.id.comic_key_tag_download_future, ((ThreadPoolExecutor) e.getValue()).submit(new t01(ed0Var, r94Var, new og1(imageView, i2, ed0Var, rn4Var), new ng1(imageView, ed0Var, rn4Var))));
    }

    public static void g(ed0 ed0Var) {
        ed0Var.getClass();
        String strG = ed0Var.g();
        if (strG == null || strG.length() == 0 || a.get(strG) != null) {
            return;
        }
        ((ThreadPoolExecutor) e.getValue()).execute(new c6(ed0Var));
    }

    public static boolean h() {
        return ((ThreadPoolExecutor) e.getValue()).getActiveCount() < ((Number) d.getValue()).intValue();
    }
}
