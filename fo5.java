package defpackage;

import android.graphics.Color;
import android.view.animation.Interpolator;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.airbnb.lottie.parser.moshi.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fo5 {
    public static final j72 a = j72.v("nm", "ind", "refId", "ty", "parent", "sw", b.JSON_KEY_SH, "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    public static final j72 b = j72.v(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a");
    public static final j72 c = j72.v("ty", "nm");

    /* JADX WARN: Code duplicated, block: B:196:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:198:0x03b0  */
    public static co5 a(c cVar, v16 v16Var) {
        boolean z;
        String str;
        boolean z2;
        float f;
        Float f2;
        TextRangeUnits textRangeUnits;
        Float f3;
        xm xmVar;
        xm xmVar2;
        xm xmVar3;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Layer$MatteType layer$MatteType = Layer$MatteType.NONE;
        LBlendMode lBlendMode = LBlendMode.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.h();
        boolean z3 = false;
        Layer$MatteType layer$MatteType2 = layer$MatteType;
        LBlendMode lBlendMode2 = lBlendMode;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        float fS5 = 0.0f;
        boolean z4 = false;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        boolean zR = false;
        dn dnVarA = null;
        Layer$LayerType layer$LayerType = null;
        String strY = null;
        ab6 ab6Var = null;
        x72 x72Var = null;
        wm wmVar = null;
        j8c j8cVar = null;
        xm xmVarN = null;
        float fS6 = 1.0f;
        long jU = 0;
        String strY2 = null;
        String strY3 = "UNSET";
        long jU2 = -1;
        while (cVar.p()) {
            boolean z5 = true;
            switch (cVar.g0(a)) {
                case 0:
                    strY3 = cVar.Y();
                    strY2 = strY2;
                    break;
                case 1:
                    jU = cVar.U();
                    strY2 = strY2;
                    fValueOf = fValueOf;
                    break;
                case 2:
                    strY = cVar.Y();
                    strY2 = strY2;
                    break;
                case 3:
                    fValueOf = fValueOf;
                    str = strY2;
                    z2 = z3;
                    f = fS6;
                    int iU = cVar.U();
                    layer$LayerType = Layer$LayerType.UNKNOWN;
                    if (iU < layer$LayerType.ordinal()) {
                        layer$LayerType = Layer$LayerType.values()[iU];
                    }
                    z3 = z2;
                    strY2 = str;
                    fS6 = f;
                    fValueOf = fValueOf;
                    break;
                case 4:
                    jU2 = cVar.U();
                    strY2 = strY2;
                    fValueOf = fValueOf;
                    break;
                case 5:
                    iC = (int) (tya.c() * cVar.U());
                    strY2 = strY2;
                    fValueOf = fValueOf;
                    break;
                case 6:
                    iC2 = (int) (tya.c() * cVar.U());
                    strY2 = strY2;
                    fValueOf = fValueOf;
                    break;
                case 7:
                    color = Color.parseColor(cVar.Y());
                    strY2 = strY2;
                    fValueOf = fValueOf;
                    break;
                case 8:
                    dnVarA = en.a(cVar, v16Var);
                    strY2 = strY2;
                    break;
                case 9:
                    fValueOf = fValueOf;
                    str = strY2;
                    z2 = z3;
                    f = fS6;
                    int iU2 = cVar.U();
                    if (iU2 >= Layer$MatteType.values().length) {
                        v16Var.a("Unsupported matte type: " + iU2);
                    } else {
                        layer$MatteType2 = Layer$MatteType.values()[iU2];
                        int i2 = eo5.a[layer$MatteType2.ordinal()];
                        if (i2 == 1) {
                            v16Var.a("Unsupported matte type: Luma");
                        } else if (i2 == 2) {
                            v16Var.a("Unsupported matte type: Luma Inverted");
                        }
                        v16Var.p++;
                    }
                    z3 = z2;
                    strY2 = str;
                    fS6 = f;
                    fValueOf = fValueOf;
                    break;
                case 10:
                    fValueOf = fValueOf;
                    f = fS6;
                    cVar.d();
                    while (cVar.p()) {
                        cVar.h();
                        Mask$MaskMode mask$MaskMode = null;
                        wm wmVar2 = null;
                        wm wmVarP = null;
                        boolean zR2 = false;
                        while (cVar.p()) {
                            String strB0 = cVar.B0();
                            strB0.getClass();
                            switch (strB0) {
                                case "o":
                                    strY2 = strY2;
                                    wmVarP = ju1.P(cVar, v16Var);
                                    break;
                                case "pt":
                                    strY2 = strY2;
                                    wmVar2 = new wm(km5.a(cVar, v16Var, tya.c(), fh9.a, false), 5);
                                    break;
                                case "inv":
                                    zR2 = cVar.r();
                                    break;
                                case "mode":
                                    String strY4 = cVar.Y();
                                    strY4.getClass();
                                    switch (strY4) {
                                        case "a":
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                        case "i":
                                            v16Var.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_INTERSECT;
                                            break;
                                        case "n":
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_NONE;
                                            break;
                                        case "s":
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_SUBTRACT;
                                            break;
                                        default:
                                            dz5.b("Unknown mask mode " + strB0 + ". Defaulting to Add.");
                                            mask$MaskMode = Mask$MaskMode.MASK_MODE_ADD;
                                            break;
                                    }
                                    break;
                                default:
                                    cVar.m0();
                                    break;
                            }
                            strY2 = strY2;
                        }
                        cVar.m();
                        arrayList.add(new b86(mask$MaskMode, wmVar2, wmVarP, zR2));
                        strY2 = strY2;
                    }
                    str = strY2;
                    z2 = false;
                    v16Var.p += arrayList.size();
                    cVar.k();
                    z3 = z2;
                    strY2 = str;
                    fS6 = f;
                    fValueOf = fValueOf;
                    break;
                case 11:
                    fValueOf = fValueOf;
                    f = fS6;
                    cVar.d();
                    while (cVar.p()) {
                        up1 up1VarA = vp1.a(cVar, v16Var);
                        if (up1VarA != null) {
                            arrayList2.add(up1VarA);
                        }
                    }
                    cVar.k();
                    str = strY2;
                    z2 = false;
                    z3 = z2;
                    strY2 = str;
                    fS6 = f;
                    fValueOf = fValueOf;
                    break;
                case 12:
                    f2 = fValueOf;
                    cVar.h();
                    while (cVar.p()) {
                        int iG0 = cVar.g0(b);
                        if (iG0 == 0) {
                            wmVar = new wm(km5.a(cVar, v16Var, tya.c(), sx2.a, false), 6);
                        } else if (iG0 != 1) {
                            cVar.h0();
                            cVar.m0();
                        } else {
                            cVar.d();
                            if (cVar.p()) {
                                j72 j72Var = cn.a;
                                cVar.h();
                                x72 x72Var2 = null;
                                ve9 ve9Var = null;
                                while (cVar.p()) {
                                    int iG1 = cVar.g0(cn.a);
                                    if (iG1 != 0) {
                                        boolean z6 = true;
                                        if (iG1 != 1) {
                                            cVar.h0();
                                            cVar.m0();
                                        } else {
                                            cVar.h();
                                            wm wmVarK = null;
                                            wm wmVarK2 = null;
                                            xm xmVarN2 = null;
                                            xm xmVarN3 = null;
                                            wm wmVarP2 = null;
                                            while (cVar.p()) {
                                                int iG2 = cVar.g0(cn.c);
                                                if (iG2 == 0) {
                                                    wmVarK = ju1.K(cVar, v16Var);
                                                } else if (iG2 == z6) {
                                                    wmVarK2 = ju1.K(cVar, v16Var);
                                                } else if (iG2 == 2) {
                                                    xmVarN2 = ju1.N(cVar, v16Var, z6);
                                                } else if (iG2 == 3) {
                                                    xmVarN3 = ju1.N(cVar, v16Var, z6);
                                                } else if (iG2 != 4) {
                                                    cVar.h0();
                                                    cVar.m0();
                                                } else {
                                                    wmVarP2 = ju1.P(cVar, v16Var);
                                                }
                                                z6 = true;
                                            }
                                            cVar.m();
                                            x72Var2 = new x72(wmVarK, wmVarK2, xmVarN2, xmVarN3, wmVarP2, 1);
                                        }
                                    } else {
                                        cVar.h();
                                        wm wmVar3 = null;
                                        wm wmVarP3 = null;
                                        wm wmVarP4 = null;
                                        TextRangeUnits textRangeUnits2 = null;
                                        while (cVar.p()) {
                                            int iG3 = cVar.g0(cn.b);
                                            if (iG3 != 0) {
                                                int i3 = 1;
                                                if (iG3 == 1) {
                                                    wmVarP3 = ju1.P(cVar, v16Var);
                                                } else if (iG3 == 2) {
                                                    wmVarP4 = ju1.P(cVar, v16Var);
                                                } else if (iG3 != 3) {
                                                    cVar.h0();
                                                    cVar.m0();
                                                } else {
                                                    int iU3 = cVar.U();
                                                    if (iU3 == 1) {
                                                        if (iU3 == i3) {
                                                            textRangeUnits = TextRangeUnits.PERCENT;
                                                        } else {
                                                            textRangeUnits = TextRangeUnits.INDEX;
                                                        }
                                                        textRangeUnits2 = textRangeUnits;
                                                    } else if (iU3 != 2) {
                                                        v16Var.a("Unsupported text range units: " + iU3);
                                                        textRangeUnits2 = TextRangeUnits.INDEX;
                                                    } else {
                                                        i3 = 1;
                                                        if (iU3 == i3) {
                                                            textRangeUnits = TextRangeUnits.PERCENT;
                                                        } else {
                                                            textRangeUnits = TextRangeUnits.INDEX;
                                                        }
                                                        textRangeUnits2 = textRangeUnits;
                                                    }
                                                }
                                            } else {
                                                wmVar3 = ju1.P(cVar, v16Var);
                                            }
                                        }
                                        cVar.m();
                                        if (wmVar3 == null && wmVarP3 != null) {
                                            wmVar3 = new wm(Collections.singletonList(new hm5(0)), 2);
                                        }
                                        ve9Var = new ve9(wmVar3, wmVarP3, wmVarP4, textRangeUnits2, 5);
                                    }
                                }
                                cVar.m();
                                j8cVar = new j8c(x72Var2, ve9Var, false);
                            }
                            while (cVar.p()) {
                                cVar.m0();
                            }
                            cVar.k();
                        }
                    }
                    cVar.m();
                    fS6 = fS6;
                    fValueOf = f2;
                    z3 = false;
                    break;
                case 13:
                    cVar.d();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.p()) {
                        cVar.h();
                        while (cVar.p()) {
                            int iG4 = cVar.g0(c);
                            if (iG4 == 0) {
                                int iU4 = cVar.U();
                                if (iU4 == 29) {
                                    j72 j72Var2 = mo0.a;
                                    ab6Var = null;
                                    while (cVar.p()) {
                                        if (cVar.g0(mo0.a) != 0) {
                                            cVar.h0();
                                            cVar.m0();
                                        } else {
                                            cVar.d();
                                            while (cVar.p()) {
                                                cVar.h();
                                                boolean z7 = false;
                                                ab6 ab6Var2 = null;
                                                while (cVar.p()) {
                                                    int iG5 = cVar.g0(mo0.b);
                                                    if (iG5 == 0) {
                                                        z7 = cVar.U() == 0;
                                                    } else if (iG5 != z5) {
                                                        cVar.h0();
                                                        cVar.m0();
                                                    } else if (z7) {
                                                        ab6Var2 = new ab6(ju1.N(cVar, v16Var, z5), 9);
                                                    } else {
                                                        cVar.m0();
                                                    }
                                                    z5 = true;
                                                }
                                                cVar.m();
                                                if (ab6Var2 != null) {
                                                    ab6Var = ab6Var2;
                                                }
                                                z5 = true;
                                            }
                                            cVar.k();
                                            z5 = true;
                                        }
                                    }
                                } else {
                                    if (iU4 == 25) {
                                        n23 n23Var = new n23();
                                        while (cVar.p()) {
                                            if (cVar.g0(n23.f) != 0) {
                                                cVar.h0();
                                                cVar.m0();
                                            } else {
                                                cVar.d();
                                                while (cVar.p()) {
                                                    cVar.h();
                                                    String strY5 = "";
                                                    while (cVar.p()) {
                                                        int iG6 = cVar.g0(n23.g);
                                                        if (iG6 == 0) {
                                                            strY5 = cVar.Y();
                                                        } else if (iG6 == 1) {
                                                            strY5.getClass();
                                                            switch (strY5) {
                                                                case "Distance":
                                                                    n23Var.d = ju1.N(cVar, v16Var, true);
                                                                    break;
                                                                case "Opacity":
                                                                    n23Var.b = ju1.N(cVar, v16Var, false);
                                                                    break;
                                                                case "Direction":
                                                                    n23Var.c = ju1.N(cVar, v16Var, false);
                                                                    break;
                                                                case "Shadow Color":
                                                                    n23Var.a = ju1.K(cVar, v16Var);
                                                                    break;
                                                                case "Softness":
                                                                    n23Var.e = ju1.N(cVar, v16Var, true);
                                                                    break;
                                                                default:
                                                                    cVar.m0();
                                                                    break;
                                                            }
                                                        } else {
                                                            cVar.h0();
                                                            cVar.m0();
                                                        }
                                                    }
                                                    cVar.m();
                                                }
                                                cVar.k();
                                            }
                                        }
                                        wm wmVar4 = n23Var.a;
                                        if (wmVar4 == null || (xmVar = n23Var.b) == null || (xmVar2 = n23Var.c) == null) {
                                            f3 = fValueOf;
                                        } else {
                                            f3 = fValueOf;
                                            xm xmVar4 = n23Var.d;
                                            if (xmVar4 != null && (xmVar3 = n23Var.e) != null) {
                                                x72Var = new x72(wmVar4, xmVar, xmVar2, xmVar4, xmVar3, 6);
                                            }
                                        }
                                        x72Var = null;
                                    }
                                    fValueOf = f3;
                                    z5 = true;
                                }
                            } else if (iG4 != z5) {
                                cVar.h0();
                                cVar.m0();
                            } else {
                                arrayList3.add(cVar.Y());
                            }
                            f3 = fValueOf;
                            fValueOf = f3;
                            z5 = true;
                        }
                        cVar.m();
                        z5 = true;
                    }
                    f2 = fValueOf;
                    cVar.k();
                    v16Var.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fS6 = fS6;
                    fValueOf = f2;
                    z3 = false;
                    break;
                case 14:
                    fS6 = (float) cVar.s();
                    z3 = false;
                    break;
                case 15:
                    fS5 = (float) cVar.s();
                    z3 = false;
                    break;
                case 16:
                    fS3 = (float) (cVar.s() * ((double) tya.c()));
                    fS6 = fS6;
                    z3 = false;
                    break;
                case 17:
                    fS4 = (float) (cVar.s() * ((double) tya.c()));
                    fS6 = fS6;
                    z3 = false;
                    break;
                case 18:
                    fS = (float) cVar.s();
                    break;
                case 19:
                    fS2 = (float) cVar.s();
                    break;
                case 20:
                    xmVarN = ju1.N(cVar, v16Var, z3);
                    break;
                case 21:
                    strY2 = cVar.Y();
                    break;
                case 22:
                    zR = cVar.r();
                    break;
                case 23:
                    z4 = cVar.U() != 1 ? z3 : true;
                    break;
                case 24:
                    int iU5 = cVar.U();
                    if (iU5 < LBlendMode.values().length) {
                        lBlendMode2 = LBlendMode.values()[iU5];
                    } else {
                        v16Var.a("Unsupported Blend Mode: " + iU5);
                        lBlendMode2 = LBlendMode.NORMAL;
                    }
                    break;
                default:
                    cVar.h0();
                    cVar.m0();
                    fValueOf = fValueOf;
                    str = strY2;
                    z2 = z3;
                    f = fS6;
                    z3 = z2;
                    strY2 = str;
                    fS6 = f;
                    fValueOf = fValueOf;
                    break;
            }
        }
        Float f4 = fValueOf;
        String str2 = strY2;
        float f5 = fS6;
        cVar.m();
        ArrayList arrayList4 = new ArrayList();
        if (fS > 0.0f) {
            z = z4;
            arrayList4.add(new hm5(v16Var, f4, f4, (Interpolator) null, 0.0f, Float.valueOf(fS)));
        } else {
            z = z4;
        }
        if (fS2 <= 0.0f) {
            fS2 = v16Var.m;
        }
        arrayList4.add(new hm5(v16Var, fValueOf2, fValueOf2, (Interpolator) null, fS, Float.valueOf(fS2)));
        arrayList4.add(new hm5(v16Var, f4, f4, (Interpolator) null, fS2, Float.valueOf(Float.MAX_VALUE)));
        if (strY3.endsWith(".ai") || "ai".equals(str2)) {
            v16Var.a("Convert your Illustrator layers to shape layers.");
        }
        if (z) {
            dn dnVar = dnVarA == null ? new dn() : dnVarA;
            dnVar.j = z;
            dnVarA = dnVar;
        }
        return new co5(arrayList2, v16Var, strY3, jU, layer$LayerType, jU2, strY, arrayList, dnVarA, iC, iC2, color, f5, fS5, fS3, fS4, wmVar, j8cVar, arrayList4, layer$MatteType2, xmVarN, zR, ab6Var, x72Var, lBlendMode2);
    }
}
