package com.bytedance.adsdk.ugeno.ycx.zb;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.ycx.lud;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends ycx {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.ycx.zb.zb$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ycx;

        static {
            int[] iArr = new int[lud.values().length];
            ycx = iArr;
            try {
                iArr[lud.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ycx[lud.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ycx[lud.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ycx[lud.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ycx[lud.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ycx[lud.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ycx[lud.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ycx[lud.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ycx[lud.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public zb(Context context, com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, TreeMap<Float, String> treeMap) {
        super(context, syaVar, str, treeMap);
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.zb.ycx
    public TypeEvaluator lt() {
        return new FloatEvaluator();
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.zb.ycx
    public void ycx(float f, String str) {
        this.lud.add(Keyframe.ofFloat(f, (this.zb.startsWith(lud.TRANSLATE.ycx()) || this.dj == lud.BORDER_RADIUS) ? fby.ycx(this.ycx, com.bytedance.adsdk.ugeno.fby.sya.ycx(str, 0.0f)) : com.bytedance.adsdk.ugeno.fby.sya.ycx(str, 0.0f)));
    }

    @Override // com.bytedance.adsdk.ugeno.ycx.zb.ycx
    public void zb() {
        float fSyc;
        switch (AnonymousClass1.ycx[this.dj.ordinal()]) {
            case 1:
                fSyc = this.ul.syc();
                break;
            case 2:
                fSyc = this.ul.dy();
                break;
            case 3:
                fSyc = this.ul.wie();
                break;
            case 4:
                fSyc = this.ul.pmi();
                break;
            case 5:
                fSyc = this.ul.uh();
                if (this.ul.ea() != null) {
                    this.ul.ea().setCameraDistance(10000.0f);
                }
                break;
            case 6:
                fSyc = this.ul.htf();
                if (this.ul.ea() != null) {
                    this.ul.ea().setCameraDistance(10000.0f);
                }
                break;
            case 7:
                fSyc = this.ul.thx();
                break;
            case 8:
                fSyc = this.ul.wwx();
                break;
            case 9:
                fSyc = this.ul.tn();
                break;
            default:
                fSyc = 0.0f;
                break;
        }
        this.lud.add(Keyframe.ofFloat(0.0f, fSyc));
    }
}
