package defpackage;

import android.graphics.Bitmap;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.imagepipeline.producers.c;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b42 extends yc2 {
    public final og0 c;
    public final String d;
    public final d88 e;
    public final es4 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f313i;
    public final /* synthetic */ c42 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b42(c42 c42Var, jd0 jd0Var, og0 og0Var, int i2) {
        super(jd0Var);
        jd0Var.getClass();
        this.j = c42Var;
        this.c = og0Var;
        this.d = "ProgressiveDecoder";
        this.e = og0Var.c;
        es4 es4Var = og0Var.a.g;
        es4Var.getClass();
        this.f = es4Var;
        int i3 = 0;
        this.f312h = new c(c42Var.b, new z32(this, c42Var, i2, i3));
        og0Var.a(new a42(this, i3));
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void d() {
        p(true);
        this.b.c();
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void f(Throwable th) {
        th.getClass();
        p(true);
        this.b.e(th);
    }

    @Override // defpackage.jd0
    public final void h(int i2, Object obj) {
        o83 o83Var = (o83) obj;
        w34.y();
        boolean zA = jd0.a(i2);
        og0 og0Var = this.c;
        if (zA) {
            jd0 jd0Var = this.b;
            if (o83Var == null) {
                Intrinsics.b(og0Var.f.get("cached_value_found"), Boolean.TRUE);
                og0Var.l.t.getClass();
                ExceptionWithNoStacktrace exceptionWithNoStacktrace = new ExceptionWithNoStacktrace("Encoded image is null.");
                p(true);
                jd0Var.e(exceptionWithNoStacktrace);
                return;
            }
            if (!o83Var.n()) {
                ExceptionWithNoStacktrace exceptionWithNoStacktrace2 = new ExceptionWithNoStacktrace("Encoded image is not valid.");
                p(true);
                jd0Var.e(exceptionWithNoStacktrace2);
                return;
            }
        }
        if (r(o83Var, i2)) {
            boolean zL = jd0.l(i2, 4);
            if (zA || zL || og0Var.f()) {
                this.f312h.c();
            }
        }
    }

    @Override // defpackage.yc2, defpackage.jd0
    public final void j(float f) {
        super.j(f * 0.99f);
    }

    public final ImmutableMap m(za1 za1Var, long j, qv4 qv4Var, boolean z, String str, String str2, String str3, String str4) {
        HashMap map;
        Object obj;
        String string = null;
        if (!this.e.i(this.c, "DecodeProducer")) {
            return null;
        }
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(qv4Var.b);
        String strValueOf3 = String.valueOf(z);
        if (za1Var != null && (map = ((cd0) za1Var).a) != null && (obj = map.get("non_fatal_decode_error")) != null) {
            string = obj.toString();
        }
        if (!(za1Var instanceof v62)) {
            String str5 = string;
            HashMap map2 = new HashMap(7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            if (str5 != null) {
                map2.put("non_fatal_decode_error", str5);
            }
            return ImmutableMap.copyOf((Map) map2);
        }
        String str6 = string;
        Bitmap bitmap = ((v62) za1Var).e;
        bitmap.getClass();
        String str7 = bitmap.getWidth() + "x" + bitmap.getHeight();
        HashMap map3 = new HashMap(8);
        map3.put("bitmapSize", str7);
        map3.put("queueTime", strValueOf);
        map3.put("hasGoodQuality", strValueOf2);
        map3.put("isFinal", strValueOf3);
        map3.put("encodedImageSize", str2);
        map3.put("imageFormat", str);
        map3.put("requestedImageSize", str3);
        map3.put("sampleSize", str4);
        int byteCount = bitmap.getByteCount();
        StringBuilder sb = new StringBuilder();
        sb.append(byteCount);
        map3.put("byteCount", sb.toString());
        if (str6 != null) {
            map3.put("non_fatal_decode_error", str6);
        }
        return ImmutableMap.copyOf((Map) map3);
    }

    public abstract int n(o83 o83Var);

    public abstract qv4 o();

    public final void p(boolean z) {
        o83 o83Var;
        synchronized (this) {
            if (z) {
                if (!this.g) {
                    this.b.i(1.0f);
                    this.g = true;
                    Unit unit = Unit.a;
                    c cVar = this.f312h;
                    synchronized (cVar) {
                        o83Var = cVar.e;
                        cVar.e = null;
                        cVar.f = 0;
                    }
                    o83.b(o83Var);
                }
            }
        }
    }

    public final void q(o83 o83Var, za1 za1Var, int i2) {
        og0 og0Var = this.c;
        o83Var.s();
        og0Var.h(Integer.valueOf(o83Var.e), "encoded_width");
        og0 og0Var2 = this.c;
        o83Var.s();
        og0Var2.h(Integer.valueOf(o83Var.f), "encoded_height");
        this.c.h(Integer.valueOf(o83Var.k()), "encoded_size");
        og0 og0Var3 = this.c;
        o83Var.s();
        og0Var3.h(o83Var.j, "image_color_space");
        if (za1Var instanceof v62) {
            this.c.h(String.valueOf(((v62) za1Var).e.getConfig()), "bitmap_config");
        }
        if (za1Var != null) {
            ((cd0) za1Var).a(this.c.f);
        }
        this.c.h(Integer.valueOf(i2), "last_scan_num");
    }

    public abstract boolean r(o83 o83Var, int i2);
}
