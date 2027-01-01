package com.bytedance.adsdk.zb.sya.zb;

import android.graphics.Paint;
import com.bytedance.adsdk.zb.ycx.ycx.htf;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class pmi implements sya {
    private final com.bytedance.adsdk.zb.sya.ycx.ycx dj;
    private final zb fby;
    private final boolean jc;
    private final float jw;
    private final com.bytedance.adsdk.zb.sya.ycx.zb lt;
    private final com.bytedance.adsdk.zb.sya.ycx.dj lud;
    private final List<com.bytedance.adsdk.zb.sya.ycx.zb> sya;
    private final ycx ul;
    private final String ycx;
    private final com.bytedance.adsdk.zb.sya.ycx.zb zb;

    /* JADX INFO: renamed from: com.bytedance.adsdk.zb.sya.zb.pmi$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ycx;
        static final /* synthetic */ int[] zb;

        static {
            int[] iArr = new int[zb.values().length];
            zb = iArr;
            try {
                iArr[zb.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                zb[zb.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                zb[zb.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ycx.values().length];
            ycx = iArr2;
            try {
                iArr2[ycx.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ycx[ycx.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ycx[ycx.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap ycx() {
            int i2 = AnonymousClass1.ycx[ordinal()];
            if (i2 != 1) {
                return i2 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum zb {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join ycx() {
            int i2 = AnonymousClass1.zb[ordinal()];
            if (i2 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i2 == 2) {
                return Paint.Join.MITER;
            }
            if (i2 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public pmi(String str, com.bytedance.adsdk.zb.sya.ycx.zb zbVar, List<com.bytedance.adsdk.zb.sya.ycx.zb> list, com.bytedance.adsdk.zb.sya.ycx.ycx ycxVar, com.bytedance.adsdk.zb.sya.ycx.dj djVar, com.bytedance.adsdk.zb.sya.ycx.zb zbVar2, ycx ycxVar2, zb zbVar3, float f, boolean z) {
        this.ycx = str;
        this.zb = zbVar;
        this.sya = list;
        this.dj = ycxVar;
        this.lud = djVar;
        this.lt = zbVar2;
        this.ul = ycxVar2;
        this.fby = zbVar3;
        this.jw = f;
        this.jc = z;
    }

    public com.bytedance.adsdk.zb.sya.ycx.zb dj() {
        return this.lt;
    }

    public zb fby() {
        return this.fby;
    }

    public boolean jc() {
        return this.jc;
    }

    public float jw() {
        return this.jw;
    }

    public com.bytedance.adsdk.zb.sya.ycx.zb lt() {
        return this.zb;
    }

    public List<com.bytedance.adsdk.zb.sya.ycx.zb> lud() {
        return this.sya;
    }

    public com.bytedance.adsdk.zb.sya.ycx.dj sya() {
        return this.lud;
    }

    public ycx ul() {
        return this.ul;
    }

    @Override // com.bytedance.adsdk.zb.sya.zb.sya
    public com.bytedance.adsdk.zb.ycx.ycx.sya ycx(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar) {
        return new htf(jwVar, ycxVar, this);
    }

    public com.bytedance.adsdk.zb.sya.ycx.ycx zb() {
        return this.dj;
    }

    public String ycx() {
        return this.ycx;
    }
}
