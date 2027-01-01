package defpackage;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.airbnb.lottie.parser.moshi.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b26 {
    public static final j72 a = j72.v("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final j72 b = j72.v("id", "layers", "w", "h", "p", "u");
    public static final j72 c = j72.v("list");
    public static final j72 d = j72.v("cm", "tm", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE);

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0046. Please report as an issue. */
    public static v16 a(c cVar) throws JsonEncodingException, EOFException {
        float f;
        float f2;
        float f3;
        float f4;
        float fC = tya.c();
        w06 w06Var = new w06();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        gr9 gr9Var = new gr9();
        v16 v16Var = new v16();
        cVar.h();
        float fS = 0.0f;
        int iU = 0;
        int iU2 = 0;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        while (cVar.p()) {
            fC = fC;
            switch (cVar.g0(a)) {
                case 0:
                    iU = cVar.U();
                    fC = fC;
                    break;
                case 1:
                    iU2 = cVar.U();
                    fC = fC;
                    break;
                case 2:
                    fS2 = (float) cVar.s();
                    fS = fS;
                    break;
                case 3:
                    fS3 = ((float) cVar.s()) - 0.01f;
                    fS = fS;
                    break;
                case 4:
                    fS = (float) cVar.s();
                    fC = fC;
                    break;
                case 5:
                    fS = fS;
                    f = fS2;
                    f2 = fS3;
                    String[] strArrSplit = cVar.Y().split("\\.");
                    int i2 = Integer.parseInt(strArrSplit[0]);
                    int i3 = Integer.parseInt(strArrSplit[1]);
                    int i4 = Integer.parseInt(strArrSplit[2]);
                    if (i2 < 4 || (i2 <= 4 && (i3 < 4 || (i3 <= 4 && i4 < 0)))) {
                        v16Var.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fS2 = f;
                    fS3 = f2;
                    fS = fS;
                    break;
                case 6:
                    fS = fS;
                    f = fS2;
                    f2 = fS3;
                    cVar.d();
                    int i5 = 0;
                    while (cVar.p()) {
                        co5 co5VarA = fo5.a(cVar, v16Var);
                        if (co5VarA.e == Layer$LayerType.IMAGE) {
                            i5++;
                        }
                        arrayList.add(co5VarA);
                        w06Var.e(co5VarA.d, co5VarA);
                        if (i5 > 4) {
                            dz5.b("You have " + i5 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    cVar.k();
                    fS2 = f;
                    fS3 = f2;
                    fS = fS;
                    break;
                case 7:
                    fS = fS;
                    f = fS2;
                    f2 = fS3;
                    cVar.d();
                    while (cVar.p()) {
                        ArrayList arrayList3 = new ArrayList();
                        w06 w06Var2 = new w06();
                        cVar.h();
                        String strY = null;
                        String strY2 = null;
                        String strY3 = null;
                        int iU3 = 0;
                        int iU4 = 0;
                        while (cVar.p()) {
                            int iG0 = cVar.g0(b);
                            if (iG0 == 0) {
                                strY = cVar.Y();
                            } else if (iG0 == 1) {
                                cVar.d();
                                while (cVar.p()) {
                                    co5 co5VarA2 = fo5.a(cVar, v16Var);
                                    w06Var2.e(co5VarA2.d, co5VarA2);
                                    arrayList3.add(co5VarA2);
                                }
                                cVar.k();
                            } else if (iG0 == 2) {
                                iU3 = cVar.U();
                            } else if (iG0 == 3) {
                                iU4 = cVar.U();
                            } else if (iG0 == 4) {
                                strY2 = cVar.Y();
                            } else if (iG0 != 5) {
                                cVar.h0();
                                cVar.m0();
                            } else {
                                strY3 = cVar.Y();
                            }
                        }
                        cVar.m();
                        if (strY2 != null) {
                            map2.put(strY, new m26(iU3, iU4, strY, strY2, strY3));
                        } else {
                            map.put(strY, arrayList3);
                        }
                    }
                    cVar.k();
                    fS2 = f;
                    fS3 = f2;
                    fS = fS;
                    break;
                case 8:
                    fS = fS;
                    f = fS2;
                    float f5 = fS3;
                    cVar.h();
                    while (cVar.p()) {
                        if (cVar.g0(c) != 0) {
                            cVar.h0();
                            cVar.m0();
                        } else {
                            cVar.d();
                            while (cVar.p()) {
                                j72 j72Var = zu3.a;
                                cVar.h();
                                String strY4 = null;
                                String strY5 = null;
                                String strY6 = null;
                                while (cVar.p()) {
                                    int iG1 = cVar.g0(zu3.a);
                                    if (iG1 != 0) {
                                        float f6 = f5;
                                        if (iG1 == 1) {
                                            strY5 = cVar.Y();
                                        } else if (iG1 == 2) {
                                            strY6 = cVar.Y();
                                        } else if (iG1 != 3) {
                                            cVar.h0();
                                            cVar.m0();
                                        } else {
                                            cVar.s();
                                        }
                                        f5 = f6;
                                    } else {
                                        strY4 = cVar.Y();
                                    }
                                }
                                cVar.m();
                                map3.put(strY5, new pu3(strY4, strY5, strY6));
                                f5 = f5;
                            }
                            cVar.k();
                        }
                    }
                    f2 = f5;
                    cVar.m();
                    fS2 = f;
                    fS3 = f2;
                    fS = fS;
                    break;
                case 9:
                    fS = fS;
                    f = fS2;
                    f3 = fS3;
                    cVar.d();
                    while (cVar.p()) {
                        j72 j72Var2 = su3.a;
                        ArrayList arrayList4 = new ArrayList();
                        cVar.h();
                        double dS = 0.0d;
                        String strY7 = null;
                        String strY8 = null;
                        char cCharAt = 0;
                        while (cVar.p()) {
                            int iG2 = cVar.g0(su3.a);
                            if (iG2 == 0) {
                                cCharAt = cVar.Y().charAt(0);
                            } else if (iG2 == 1) {
                                cVar.s();
                            } else if (iG2 == 2) {
                                dS = cVar.s();
                            } else if (iG2 == 3) {
                                strY7 = cVar.Y();
                            } else if (iG2 == 4) {
                                strY8 = cVar.Y();
                            } else if (iG2 != 5) {
                                cVar.h0();
                                cVar.m0();
                            } else {
                                cVar.h();
                                while (cVar.p()) {
                                    if (cVar.g0(su3.b) != 0) {
                                        cVar.h0();
                                        cVar.m0();
                                    } else {
                                        cVar.d();
                                        while (cVar.p()) {
                                            arrayList4.add((ih9) vp1.a(cVar, v16Var));
                                        }
                                        cVar.k();
                                    }
                                }
                                cVar.m();
                            }
                        }
                        cVar.m();
                        ru3 ru3Var = new ru3(arrayList4, cCharAt, dS, strY7, strY8);
                        gr9Var.d(ru3Var.hashCode(), ru3Var);
                    }
                    cVar.k();
                    f2 = f3;
                    fS2 = f;
                    fS3 = f2;
                    fS = fS;
                    break;
                case 10:
                    cVar.d();
                    while (cVar.p()) {
                        cVar.h();
                        String strY9 = null;
                        float fS4 = 0.0f;
                        float fS5 = 0.0f;
                        while (cVar.p()) {
                            int iG3 = cVar.g0(d);
                            if (iG3 != 0) {
                                f4 = fS;
                                if (iG3 == 1) {
                                    fS3 = fS3;
                                    fS4 = (float) cVar.s();
                                } else if (iG3 != 2) {
                                    cVar.h0();
                                    cVar.m0();
                                } else {
                                    fS3 = fS3;
                                    fS5 = (float) cVar.s();
                                }
                                fS = f4;
                                fS2 = fS2;
                            } else {
                                f4 = fS;
                                strY9 = cVar.Y();
                            }
                            fS = f4;
                        }
                        cVar.m();
                        arrayList2.add(new w76(strY9, fS4, fS5));
                        fS3 = fS3;
                        fS2 = fS2;
                        fS = fS;
                    }
                    fS = fS;
                    f = fS2;
                    f3 = fS3;
                    cVar.k();
                    f2 = f3;
                    fS2 = f;
                    fS3 = f2;
                    fS = fS;
                    break;
                default:
                    cVar.h0();
                    cVar.m0();
                    fS = fS;
                    f = fS2;
                    f2 = fS3;
                    fS2 = f;
                    fS3 = f2;
                    fS = fS;
                    break;
            }
        }
        float f7 = fC;
        float f8 = fS;
        Rect rect = new Rect(0, 0, (int) (iU * f7), (int) (iU2 * f7));
        float fC2 = tya.c();
        v16Var.k = rect;
        v16Var.l = fS2;
        v16Var.m = fS3;
        v16Var.n = f8;
        v16Var.j = arrayList;
        v16Var.f4334i = w06Var;
        v16Var.c = map;
        v16Var.d = map2;
        v16Var.e = fC2;
        v16Var.f4333h = gr9Var;
        v16Var.f = map3;
        v16Var.g = arrayList2;
        return v16Var;
    }
}
