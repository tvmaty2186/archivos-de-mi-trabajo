package defpackage;

import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jn0 implements a88 {
    public final /* synthetic */ int a;
    public final qg6 b;
    public final s62 c;
    public final a88 d;

    public /* synthetic */ jn0(b72 b72Var, s62 s62Var, a88 a88Var, int i2) {
        this.a = i2;
        this.b = b72Var;
        this.c = s62Var;
        this.d = a88Var;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0149 A[Catch: all -> 0x01ae, TRY_ENTER, TryCatch #2 {all -> 0x01ae, blocks: (B:48:0x00d1, B:50:0x00ee, B:55:0x00f8, B:57:0x0113, B:59:0x0121, B:61:0x0127, B:62:0x013d, B:65:0x0149, B:67:0x0157, B:69:0x0165, B:71:0x016b, B:72:0x0182, B:74:0x019a, B:76:0x01a0), top: B:85:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0157 A[Catch: all -> 0x01ae, TryCatch #2 {all -> 0x01ae, blocks: (B:48:0x00d1, B:50:0x00ee, B:55:0x00f8, B:57:0x0113, B:59:0x0121, B:61:0x0127, B:62:0x013d, B:65:0x0149, B:67:0x0157, B:69:0x0165, B:71:0x016b, B:72:0x0182, B:74:0x019a, B:76:0x01a0), top: B:85:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0165 A[Catch: all -> 0x01ae, TryCatch #2 {all -> 0x01ae, blocks: (B:48:0x00d1, B:50:0x00ee, B:55:0x00f8, B:57:0x0113, B:59:0x0121, B:61:0x0127, B:62:0x013d, B:65:0x0149, B:67:0x0157, B:69:0x0165, B:71:0x016b, B:72:0x0182, B:74:0x019a, B:76:0x01a0), top: B:85:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0182 A[Catch: all -> 0x01ae, TryCatch #2 {all -> 0x01ae, blocks: (B:48:0x00d1, B:50:0x00ee, B:55:0x00f8, B:57:0x0113, B:59:0x0121, B:61:0x0127, B:62:0x013d, B:65:0x0149, B:67:0x0157, B:69:0x0165, B:71:0x016b, B:72:0x0182, B:74:0x019a, B:76:0x01a0), top: B:85:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019a A[Catch: all -> 0x01ae, TryCatch #2 {all -> 0x01ae, blocks: (B:48:0x00d1, B:50:0x00ee, B:55:0x00f8, B:57:0x0113, B:59:0x0121, B:61:0x0127, B:62:0x013d, B:65:0x0149, B:67:0x0157, B:69:0x0165, B:71:0x016b, B:72:0x0182, B:74:0x019a, B:76:0x01a0), top: B:85:0x00d1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x019f  */
    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        Map mapOf;
        Map mapOf2;
        int i2 = this.a;
        a88 a88Var = this.d;
        s62 s62Var = this.c;
        qg6 qg6Var = this.b;
        switch (i2) {
            case 0:
                try {
                    w34.y();
                    d88 d88Var = og0Var.c;
                    ut4 ut4Var = og0Var.a;
                    d88Var.a(og0Var, d());
                    Object obj = og0Var.d;
                    s62Var.getClass();
                    gn0 gn0VarV = s62.v(ut4Var, obj);
                    u62 u62Var = ut4Var.c(1) ? qg6Var.get(gn0VarV) : null;
                    if (u62Var != null) {
                        og0Var.i(((os4) u62Var.r()).getExtras());
                        boolean z = ((za1) u62Var.r()).s0().c;
                        if (z) {
                            d88Var.c(og0Var, d(), d88Var.i(og0Var, d()) ? ImmutableMap.of("cached_value_found", "true") : null);
                            d88Var.d(og0Var, d(), true);
                            og0Var.j("memory_bitmap", c());
                            jd0Var.i(1.0f);
                        }
                        jd0Var.g(z ? 1 : 0, u62Var);
                        u62Var.close();
                        if (!z) {
                            if (og0Var.e.getValue() >= ImageRequest$RequestLevel.BITMAP_MEMORY_CACHE.getValue()) {
                                String strD = d();
                                if (d88Var.i(og0Var, d())) {
                                    mapOf2 = ImmutableMap.of("cached_value_found", TJAdUnitConstants.String.FALSE);
                                } else {
                                    mapOf2 = null;
                                }
                                d88Var.c(og0Var, strD, mapOf2);
                                d88Var.d(og0Var, d(), false);
                                og0Var.j("memory_bitmap", c());
                                jd0Var.g(1, null);
                            } else {
                                jd0 jd0VarE = e(jd0Var, gn0VarV, ut4Var.c(2));
                                String strD2 = d();
                                if (d88Var.i(og0Var, d())) {
                                    mapOf = ImmutableMap.of("cached_value_found", TJAdUnitConstants.String.FALSE);
                                } else {
                                    mapOf = null;
                                }
                                d88Var.c(og0Var, strD2, mapOf);
                                w34.y();
                                a88Var.b(jd0VarE, og0Var);
                                w34.y();
                            }
                        }
                    } else if (og0Var.e.getValue() >= ImageRequest$RequestLevel.BITMAP_MEMORY_CACHE.getValue()) {
                        String strD3 = d();
                        if (d88Var.i(og0Var, d())) {
                            mapOf2 = ImmutableMap.of("cached_value_found", TJAdUnitConstants.String.FALSE);
                        } else {
                            mapOf2 = null;
                        }
                        d88Var.c(og0Var, strD3, mapOf2);
                        d88Var.d(og0Var, d(), false);
                        og0Var.j("memory_bitmap", c());
                        jd0Var.g(1, null);
                    } else {
                        jd0 jd0VarE2 = e(jd0Var, gn0VarV, ut4Var.c(2));
                        String strD4 = d();
                        if (d88Var.i(og0Var, d())) {
                            mapOf = ImmutableMap.of("cached_value_found", TJAdUnitConstants.String.FALSE);
                        } else {
                            mapOf = null;
                        }
                        d88Var.c(og0Var, strD4, mapOf);
                        w34.y();
                        a88Var.b(jd0VarE2, og0Var);
                        w34.y();
                    }
                    return;
                } finally {
                    w34.y();
                }
            default:
                try {
                    w34.y();
                    d88 d88Var2 = og0Var.c;
                    ut4 ut4Var2 = og0Var.a;
                    d88Var2.a(og0Var, "EncodedMemoryCacheProducer");
                    s62Var.getClass();
                    jl9 jl9VarW = s62.w(ut4Var2.b);
                    u62 u62Var2 = ut4Var2.c(4) ? qg6Var.get(jl9VarW) : null;
                    try {
                        if (u62Var2 != null) {
                            o83 o83Var = new o83(u62Var2);
                            try {
                                d88Var2.c(og0Var, "EncodedMemoryCacheProducer", d88Var2.i(og0Var, "EncodedMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", "true") : null);
                                d88Var2.d(og0Var, "EncodedMemoryCacheProducer", true);
                                og0Var.j("memory_encoded", BuildConfig.FLAVOR);
                                jd0Var.i(1.0f);
                                jd0Var.g(1, o83Var);
                                o83Var.close();
                                u62Var2.close();
                            } catch (Throwable th) {
                                o83Var.close();
                                throw th;
                            }
                        } else {
                            if (og0Var.e.getValue() >= ImageRequest$RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
                                d88Var2.c(og0Var, "EncodedMemoryCacheProducer", d88Var2.i(og0Var, "EncodedMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", TJAdUnitConstants.String.FALSE) : null);
                                d88Var2.d(og0Var, "EncodedMemoryCacheProducer", false);
                                og0Var.j("memory_encoded", "nil-result");
                                jd0Var.g(1, null);
                            } else {
                                boolean zC = ut4Var2.c(8);
                                og0Var.l.t.getClass();
                                p83 p83Var = new p83(jd0Var, qg6Var, jl9VarW, zC);
                                d88Var2.c(og0Var, "EncodedMemoryCacheProducer", d88Var2.i(og0Var, "EncodedMemoryCacheProducer") ? ImmutableMap.of("cached_value_found", TJAdUnitConstants.String.FALSE) : null);
                                a88Var.b(p83Var, og0Var);
                            }
                            u62.p(u62Var2);
                        }
                        w34.y();
                        return;
                    } catch (Throwable th2) {
                        u62.p(u62Var2);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    w34.y();
                    throw th3;
                }
        }
    }

    public String c() {
        return "pipe_bg";
    }

    public String d() {
        return "BitmapMemoryCacheProducer";
    }

    public jd0 e(jd0 jd0Var, gn0 gn0Var, boolean z) {
        return new in0(this, jd0Var, gn0Var, z);
    }
}
