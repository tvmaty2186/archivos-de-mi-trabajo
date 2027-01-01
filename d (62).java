package androidx.compose.ui.platform;

import defpackage.haa;
import defpackage.ls7;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final Function1 a = new Function1<ls7, haa>() { // from class: androidx.compose.ui.platform.AndroidComposeView_androidKt$textInputServiceFactory$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final haa invoke(@NotNull ls7 ls7Var) {
            ls7Var.getClass();
            ls7Var.getClass();
            haa haaVar = new haa();
            new AtomicReference(null);
            return haaVar;
        }
    };

    public static final void a(float[] fArr, float[] fArr2) {
        float fB = b(fArr2, 0, fArr, 0);
        float fB2 = b(fArr2, 0, fArr, 1);
        float fB3 = b(fArr2, 0, fArr, 2);
        float fB4 = b(fArr2, 0, fArr, 3);
        float fB5 = b(fArr2, 1, fArr, 0);
        float fB6 = b(fArr2, 1, fArr, 1);
        float fB7 = b(fArr2, 1, fArr, 2);
        float fB8 = b(fArr2, 1, fArr, 3);
        float fB9 = b(fArr2, 2, fArr, 0);
        float fB10 = b(fArr2, 2, fArr, 1);
        float fB11 = b(fArr2, 2, fArr, 2);
        float fB12 = b(fArr2, 2, fArr, 3);
        float fB13 = b(fArr2, 3, fArr, 0);
        float fB14 = b(fArr2, 3, fArr, 1);
        float fB15 = b(fArr2, 3, fArr, 2);
        float fB16 = b(fArr2, 3, fArr, 3);
        fArr[0] = fB;
        fArr[1] = fB2;
        fArr[2] = fB3;
        fArr[3] = fB4;
        fArr[4] = fB5;
        fArr[5] = fB6;
        fArr[6] = fB7;
        fArr[7] = fB8;
        fArr[8] = fB9;
        fArr[9] = fB10;
        fArr[10] = fB11;
        fArr[11] = fB12;
        fArr[12] = fB13;
        fArr[13] = fB14;
        fArr[14] = fB15;
        fArr[15] = fB16;
    }

    public static final float b(float[] fArr, int i2, float[] fArr2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }
}
