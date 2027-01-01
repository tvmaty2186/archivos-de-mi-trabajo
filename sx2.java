package defpackage;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;
import com.airbnb.lottie.parser.moshi.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sx2 implements nza {
    public static final sx2 a = new sx2();
    public static final j72 b = j72.v("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    @Override // defpackage.nza
    public final Object k(a aVar, float f) {
        DocumentData$Justification documentData$Justification = DocumentData$Justification.CENTER;
        aVar.h();
        String strY = null;
        float fS = 0.0f;
        float fS2 = 0.0f;
        float fS3 = 0.0f;
        float fS4 = 0.0f;
        int iU = 0;
        int iA = 0;
        int iA2 = 0;
        boolean zR = true;
        String strY2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        while (aVar.p()) {
            switch (aVar.g0(b)) {
                case 0:
                    strY = aVar.Y();
                    break;
                case 1:
                    strY2 = aVar.Y();
                    break;
                case 2:
                    fS = (float) aVar.s();
                    break;
                case 3:
                    int iU2 = aVar.U();
                    DocumentData$Justification documentData$Justification2 = DocumentData$Justification.CENTER;
                    documentData$Justification = (iU2 <= documentData$Justification2.ordinal() && iU2 >= 0) ? DocumentData$Justification.values()[iU2] : documentData$Justification2;
                    break;
                case 4:
                    iU = aVar.U();
                    break;
                case 5:
                    fS2 = (float) aVar.s();
                    break;
                case 6:
                    fS3 = (float) aVar.s();
                    break;
                case 7:
                    iA = uk5.a(aVar);
                    break;
                case 8:
                    iA2 = uk5.a(aVar);
                    break;
                case 9:
                    fS4 = (float) aVar.s();
                    break;
                case 10:
                    zR = aVar.r();
                    break;
                case 11:
                    aVar.d();
                    pointF = new PointF(((float) aVar.s()) * f, ((float) aVar.s()) * f);
                    aVar.k();
                    break;
                case 12:
                    aVar.d();
                    pointF2 = new PointF(((float) aVar.s()) * f, ((float) aVar.s()) * f);
                    aVar.k();
                    break;
                default:
                    aVar.h0();
                    aVar.m0();
                    break;
            }
        }
        aVar.m();
        rx2 rx2Var = new rx2();
        rx2Var.a = strY;
        rx2Var.b = strY2;
        rx2Var.c = fS;
        rx2Var.d = documentData$Justification;
        rx2Var.e = iU;
        rx2Var.f = fS2;
        rx2Var.g = fS3;
        rx2Var.f4080h = iA;
        rx2Var.f4081i = iA2;
        rx2Var.j = fS4;
        rx2Var.k = zR;
        rx2Var.l = pointF;
        rx2Var.m = pointF2;
        return rx2Var;
    }
}
