package defpackage;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.parser.moshi.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vp1 {
    public static final j72 a = j72.v("ty", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:117:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    public static up1 a(c cVar, v16 v16Var) {
        String strY;
        up1 c71Var;
        up1 gh9Var;
        up1 hb4Var;
        up1 ih9Var;
        cVar.h();
        int iU = 2;
        while (true) {
            if (!cVar.p()) {
                strY = null;
                break;
            }
            int iG0 = cVar.g0(a);
            if (iG0 == 0) {
                strY = cVar.Y();
                break;
            }
            if (iG0 != 1) {
                cVar.h0();
                cVar.m0();
            } else {
                iU = cVar.U();
            }
        }
        if (strY == null) {
            return null;
        }
        boolean zR = false;
        switch (strY) {
            case "el":
                j72 j72Var = d71.a;
                boolean z = iU == 3;
                boolean zR2 = false;
                String strY2 = null;
                fn fnVarB = null;
                wm wmVarS = null;
                while (cVar.p()) {
                    int iG1 = cVar.g0(d71.a);
                    if (iG1 == 0) {
                        strY2 = cVar.Y();
                    } else if (iG1 == 1) {
                        fnVarB = zm.b(cVar, v16Var);
                    } else if (iG1 == 2) {
                        wmVarS = ju1.S(cVar, v16Var);
                    } else if (iG1 == 3) {
                        zR2 = cVar.r();
                    } else if (iG1 != 4) {
                        cVar.h0();
                        cVar.m0();
                    } else {
                        z = cVar.U() == 3;
                    }
                }
                c71Var = new c71(strY2, fnVarB, wmVarS, z, zR2);
                gh9Var = c71Var;
                break;
            case "fl":
                j72 j72Var2 = hh9.a;
                int iU2 = 1;
                boolean zR3 = false;
                boolean zR4 = false;
                wm wmVar = null;
                String strY3 = null;
                wm wmVarK = null;
                while (cVar.p()) {
                    int iG2 = cVar.g0(hh9.a);
                    if (iG2 == 0) {
                        strY3 = cVar.Y();
                    } else if (iG2 == 1) {
                        wmVarK = ju1.K(cVar, v16Var);
                    } else if (iG2 == 2) {
                        wmVar = ju1.P(cVar, v16Var);
                    } else if (iG2 == 3) {
                        zR3 = cVar.r();
                    } else if (iG2 == 4) {
                        iU2 = cVar.U();
                    } else if (iG2 != 5) {
                        cVar.h0();
                        cVar.m0();
                    } else {
                        zR4 = cVar.r();
                    }
                }
                if (wmVar == null) {
                    wmVar = new wm(Collections.singletonList(new hm5(100)), 2);
                }
                gh9Var = new gh9(strY3, zR3, iU2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, wmVarK, wmVar, zR4);
                break;
            case "gf":
                j72 j72Var3 = jb4.a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zR5 = false;
                wm wmVar2 = null;
                String strY4 = null;
                GradientType gradientType = null;
                wm wmVarO = null;
                wm wmVarS2 = null;
                wm wmVarS3 = null;
                while (cVar.p()) {
                    switch (cVar.g0(jb4.a)) {
                        case 0:
                            strY4 = cVar.Y();
                            break;
                        case 1:
                            cVar.h();
                            int iU3 = -1;
                            while (cVar.p()) {
                                int iG3 = cVar.g0(jb4.b);
                                if (iG3 == 0) {
                                    iU3 = cVar.U();
                                } else if (iG3 != 1) {
                                    cVar.h0();
                                    cVar.m0();
                                } else {
                                    wmVarO = ju1.O(cVar, v16Var, iU3);
                                }
                            }
                            cVar.m();
                            break;
                        case 2:
                            wmVar2 = ju1.P(cVar, v16Var);
                            break;
                        case 3:
                            gradientType = cVar.U() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            wmVarS2 = ju1.S(cVar, v16Var);
                            break;
                        case 5:
                            wmVarS3 = ju1.S(cVar, v16Var);
                            break;
                        case 6:
                            fillType = cVar.U() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zR5 = cVar.r();
                            break;
                        default:
                            cVar.h0();
                            cVar.m0();
                            break;
                    }
                }
                if (wmVar2 == null) {
                    wmVar2 = new wm(Collections.singletonList(new hm5(100)), 2);
                }
                hb4Var = new hb4(strY4, gradientType, fillType, wmVarO, wmVar2, wmVarS2, wmVarS3, zR5);
                gh9Var = hb4Var;
                break;
            case "gr":
                j72 j72Var4 = jh9.a;
                ArrayList arrayList = new ArrayList();
                String strY5 = null;
                while (cVar.p()) {
                    int iG4 = cVar.g0(jh9.a);
                    if (iG4 == 0) {
                        strY5 = cVar.Y();
                    } else if (iG4 == 1) {
                        zR = cVar.r();
                    } else if (iG4 != 2) {
                        cVar.m0();
                    } else {
                        cVar.d();
                        while (cVar.p()) {
                            up1 up1VarA = a(cVar, v16Var);
                            if (up1VarA != null) {
                                arrayList.add(up1VarA);
                            }
                        }
                        cVar.k();
                    }
                }
                ih9Var = new ih9(strY5, arrayList, zR);
                gh9Var = ih9Var;
                break;
            case "gs":
                j72 j72Var5 = mb4.a;
                ArrayList arrayList2 = new ArrayList();
                boolean zR6 = false;
                float fS = 0.0f;
                wm wmVar3 = null;
                String strY6 = null;
                GradientType gradientType2 = null;
                wm wmVarO2 = null;
                wm wmVarS4 = null;
                wm wmVarS5 = null;
                xm xmVarN = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType = null;
                xm xmVar = null;
                while (cVar.p()) {
                    switch (cVar.g0(mb4.a)) {
                        case 0:
                            strY6 = cVar.Y();
                            break;
                        case 1:
                            cVar.h();
                            int iU4 = -1;
                            while (cVar.p()) {
                                int iG5 = cVar.g0(mb4.b);
                                if (iG5 == 0) {
                                    iU4 = cVar.U();
                                } else if (iG5 != 1) {
                                    cVar.h0();
                                    cVar.m0();
                                } else {
                                    wmVarO2 = ju1.O(cVar, v16Var, iU4);
                                }
                            }
                            cVar.m();
                            break;
                        case 2:
                            wmVar3 = ju1.P(cVar, v16Var);
                            break;
                        case 3:
                            gradientType2 = cVar.U() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        case 4:
                            wmVarS4 = ju1.S(cVar, v16Var);
                            break;
                        case 5:
                            wmVarS5 = ju1.S(cVar, v16Var);
                            break;
                        case 6:
                            xmVarN = ju1.N(cVar, v16Var, true);
                            break;
                        case 7:
                            shapeStroke$LineCapType = ShapeStroke$LineCapType.values()[cVar.U() - 1];
                            break;
                        case 8:
                            shapeStroke$LineJoinType = ShapeStroke$LineJoinType.values()[cVar.U() - 1];
                            break;
                        case 9:
                            fS = (float) cVar.s();
                            break;
                        case 10:
                            zR6 = cVar.r();
                            break;
                        case 11:
                            cVar.d();
                            while (cVar.p()) {
                                cVar.h();
                                String strY7 = null;
                                xm xmVarN2 = null;
                                while (cVar.p()) {
                                    int iG6 = cVar.g0(mb4.c);
                                    if (iG6 == 0) {
                                        strY7 = cVar.Y();
                                    } else if (iG6 != 1) {
                                        cVar.h0();
                                        cVar.m0();
                                    } else {
                                        xmVarN2 = ju1.N(cVar, v16Var, true);
                                    }
                                }
                                cVar.m();
                                if (strY7.equals("o")) {
                                    xmVar = xmVarN2;
                                } else if (strY7.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D) || strY7.equals("g")) {
                                    v16Var.o = true;
                                    arrayList2.add(xmVarN2);
                                }
                            }
                            cVar.k();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((xm) arrayList2.get(0));
                            }
                            break;
                        default:
                            cVar.h0();
                            cVar.m0();
                            break;
                    }
                }
                if (wmVar3 == null) {
                    wmVar3 = new wm(Collections.singletonList(new hm5(100)), 2);
                }
                hb4Var = new kb4(strY6, gradientType2, wmVarO2, wmVar3, wmVarS4, wmVarS5, xmVarN, shapeStroke$LineCapType, shapeStroke$LineJoinType, fS, arrayList2, xmVar, zR6);
                gh9Var = hb4Var;
                break;
            case "mm":
                j72 j72Var6 = mi6.a;
                MergePaths$MergePathsMode mergePaths$MergePathsModeForId = null;
                String strY8 = null;
                while (cVar.p()) {
                    int iG7 = cVar.g0(mi6.a);
                    if (iG7 == 0) {
                        strY8 = cVar.Y();
                    } else if (iG7 == 1) {
                        mergePaths$MergePathsModeForId = MergePaths$MergePathsMode.forId(cVar.U());
                    } else if (iG7 != 2) {
                        cVar.h0();
                        cVar.m0();
                    } else {
                        zR = cVar.r();
                    }
                }
                ji6 ji6Var = new ji6(strY8, mergePaths$MergePathsModeForId, zR);
                v16Var.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                gh9Var = ji6Var;
                break;
            case "rc":
                j72 j72Var7 = fp8.a;
                boolean zR7 = false;
                String strY9 = null;
                fn fnVarB2 = null;
                wm wmVarS6 = null;
                xm xmVarN3 = null;
                while (cVar.p()) {
                    int iG8 = cVar.g0(fp8.a);
                    if (iG8 == 0) {
                        strY9 = cVar.Y();
                    } else if (iG8 == 1) {
                        fnVarB2 = zm.b(cVar, v16Var);
                    } else if (iG8 == 2) {
                        wmVarS6 = ju1.S(cVar, v16Var);
                    } else if (iG8 == 3) {
                        xmVarN3 = ju1.N(cVar, v16Var, true);
                    } else if (iG8 != 4) {
                        cVar.m0();
                    } else {
                        zR7 = cVar.r();
                    }
                }
                c71Var = new ep8(strY9, fnVarB2, wmVarS6, xmVarN3, zR7);
                gh9Var = c71Var;
                break;
            case "rd":
                j72 j72Var8 = d19.a;
                String strY10 = null;
                xm xmVarN4 = null;
                while (cVar.p()) {
                    int iG9 = cVar.g0(d19.a);
                    if (iG9 == 0) {
                        strY10 = cVar.Y();
                    } else if (iG9 == 1) {
                        xmVarN4 = ju1.N(cVar, v16Var, true);
                    } else if (iG9 != 2) {
                        cVar.m0();
                    } else {
                        zR = cVar.r();
                    }
                }
                if (zR) {
                    gh9Var = null;
                    break;
                } else {
                    gh9Var = new z09(strY10, xmVarN4);
                    break;
                }
                break;
            case "rp":
                j72 j72Var9 = ts8.a;
                boolean zR8 = false;
                String strY11 = null;
                xm xmVarN5 = null;
                xm xmVarN6 = null;
                dn dnVarA = null;
                while (cVar.p()) {
                    int iG10 = cVar.g0(ts8.a);
                    if (iG10 == 0) {
                        strY11 = cVar.Y();
                    } else if (iG10 == 1) {
                        xmVarN5 = ju1.N(cVar, v16Var, false);
                    } else if (iG10 == 2) {
                        xmVarN6 = ju1.N(cVar, v16Var, false);
                    } else if (iG10 == 3) {
                        dnVarA = en.a(cVar, v16Var);
                    } else if (iG10 != 4) {
                        cVar.m0();
                    } else {
                        zR8 = cVar.r();
                    }
                }
                c71Var = new ep8(strY11, xmVarN5, xmVarN6, dnVarA, zR8);
                gh9Var = c71Var;
                break;
            case "sh":
                j72 j72Var10 = vh9.a;
                int iU5 = 0;
                boolean zR9 = false;
                wm wmVar4 = null;
                String strY12 = null;
                while (cVar.p()) {
                    int iG11 = cVar.g0(vh9.a);
                    if (iG11 == 0) {
                        strY12 = cVar.Y();
                    } else if (iG11 == 1) {
                        iU5 = cVar.U();
                    } else if (iG11 == 2) {
                        wmVar4 = new wm(km5.a(cVar, v16Var, tya.c(), fh9.a, false), 5);
                    } else if (iG11 != 3) {
                        cVar.m0();
                    } else {
                        zR9 = cVar.r();
                    }
                }
                ih9Var = new uh9(strY12, iU5, wmVar4, zR9);
                gh9Var = ih9Var;
                break;
            case "sr":
                j72 j72Var11 = v28.a;
                boolean z2 = iU == 3;
                boolean zR10 = false;
                String strY13 = null;
                PolystarShape$Type polystarShape$TypeForValue = null;
                xm xmVarN7 = null;
                fn fnVarB3 = null;
                xm xmVarN8 = null;
                xm xmVarN9 = null;
                xm xmVarN10 = null;
                xm xmVarN11 = null;
                xm xmVarN12 = null;
                while (cVar.p()) {
                    switch (cVar.g0(v28.a)) {
                        case 0:
                            strY13 = cVar.Y();
                            break;
                        case 1:
                            polystarShape$TypeForValue = PolystarShape$Type.forValue(cVar.U());
                            break;
                        case 2:
                            xmVarN7 = ju1.N(cVar, v16Var, false);
                            break;
                        case 3:
                            fnVarB3 = zm.b(cVar, v16Var);
                            break;
                        case 4:
                            xmVarN8 = ju1.N(cVar, v16Var, false);
                            break;
                        case 5:
                            xmVarN10 = ju1.N(cVar, v16Var, true);
                            break;
                        case 6:
                            xmVarN12 = ju1.N(cVar, v16Var, false);
                            break;
                        case 7:
                            xmVarN9 = ju1.N(cVar, v16Var, true);
                            break;
                        case 8:
                            xmVarN11 = ju1.N(cVar, v16Var, false);
                            break;
                        case 9:
                            zR10 = cVar.r();
                            break;
                        case 10:
                            z2 = cVar.U() == 3;
                            break;
                        default:
                            cVar.h0();
                            cVar.m0();
                            break;
                    }
                }
                c71Var = new u28(strY13, polystarShape$TypeForValue, xmVarN7, fnVarB3, xmVarN8, xmVarN9, xmVarN10, xmVarN11, xmVarN12, zR10, z2);
                gh9Var = c71Var;
                break;
            case "st":
                j72 j72Var12 = xh9.a;
                ArrayList arrayList3 = new ArrayList();
                boolean zR11 = false;
                float fS2 = 0.0f;
                wm wmVar5 = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType2 = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType2 = null;
                String strY14 = null;
                xm xmVar2 = null;
                wm wmVarK2 = null;
                xm xmVarN13 = null;
                while (cVar.p()) {
                    switch (cVar.g0(xh9.a)) {
                        case 0:
                            strY14 = cVar.Y();
                            break;
                        case 1:
                            wmVarK2 = ju1.K(cVar, v16Var);
                            break;
                        case 2:
                            xmVarN13 = ju1.N(cVar, v16Var, true);
                            break;
                        case 3:
                            wmVar5 = ju1.P(cVar, v16Var);
                            break;
                        case 4:
                            shapeStroke$LineCapType2 = ShapeStroke$LineCapType.values()[cVar.U() - 1];
                            break;
                        case 5:
                            shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.values()[cVar.U() - 1];
                            break;
                        case 6:
                            fS2 = (float) cVar.s();
                            break;
                        case 7:
                            zR11 = cVar.r();
                            break;
                        case 8:
                            cVar.d();
                            while (cVar.p()) {
                                cVar.h();
                                String strY15 = null;
                                xm xmVarN14 = null;
                                while (cVar.p()) {
                                    int iG12 = cVar.g0(xh9.b);
                                    if (iG12 == 0) {
                                        strY15 = cVar.Y();
                                    } else if (iG12 != 1) {
                                        cVar.h0();
                                        cVar.m0();
                                    } else {
                                        xmVarN14 = ju1.N(cVar, v16Var, true);
                                    }
                                }
                                cVar.m();
                                strY15.getClass();
                                switch (strY15) {
                                    case "d":
                                    case "g":
                                        v16Var.o = true;
                                        arrayList3.add(xmVarN14);
                                        break;
                                    case "o":
                                        xmVar2 = xmVarN14;
                                        break;
                                }
                            }
                            cVar.k();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((xm) arrayList3.get(0));
                            }
                            break;
                        default:
                            cVar.m0();
                            break;
                    }
                }
                if (wmVar5 == null) {
                    wmVar5 = new wm(Collections.singletonList(new hm5(100)), 2);
                }
                wm wmVar6 = wmVar5;
                if (shapeStroke$LineCapType2 == null) {
                    shapeStroke$LineCapType2 = ShapeStroke$LineCapType.BUTT;
                }
                ShapeStroke$LineCapType shapeStroke$LineCapType3 = shapeStroke$LineCapType2;
                if (shapeStroke$LineJoinType2 == null) {
                    shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.MITER;
                }
                gh9Var = new wh9(strY14, xmVar2, arrayList3, wmVarK2, wmVar6, xmVarN13, shapeStroke$LineCapType3, shapeStroke$LineJoinType2, fS2, zR11);
                break;
            case "tm":
                j72 j72Var13 = yh9.a;
                boolean zR12 = false;
                String strY16 = null;
                ShapeTrimPath$Type shapeTrimPath$TypeForId = null;
                xm xmVarN15 = null;
                xm xmVarN16 = null;
                xm xmVarN17 = null;
                while (cVar.p()) {
                    int iG13 = cVar.g0(yh9.a);
                    if (iG13 == 0) {
                        xmVarN15 = ju1.N(cVar, v16Var, false);
                    } else if (iG13 == 1) {
                        xmVarN16 = ju1.N(cVar, v16Var, false);
                    } else if (iG13 == 2) {
                        xmVarN17 = ju1.N(cVar, v16Var, false);
                    } else if (iG13 == 3) {
                        strY16 = cVar.Y();
                    } else if (iG13 == 4) {
                        shapeTrimPath$TypeForId = ShapeTrimPath$Type.forId(cVar.U());
                    } else if (iG13 != 5) {
                        cVar.m0();
                    } else {
                        zR12 = cVar.r();
                    }
                }
                c71Var = new ep8(strY16, shapeTrimPath$TypeForId, xmVarN15, xmVarN16, xmVarN17, zR12);
                gh9Var = c71Var;
                break;
            case "tr":
                gh9Var = en.a(cVar, v16Var);
                break;
            default:
                dz5.b("Unknown shape type ".concat(strY));
                gh9Var = null;
                break;
        }
        while (cVar.p()) {
            cVar.m0();
        }
        cVar.m();
        return gh9Var;
    }
}
