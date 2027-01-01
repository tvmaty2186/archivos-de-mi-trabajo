package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Base64;
import com.airbnb.lottie.b;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qs4 extends ue0 {
    public final vm5 D;
    public final Rect E;
    public final Rect F;
    public final RectF G;
    public final m26 H;
    public hza I;
    public hza J;
    public final p23 K;
    public uc7 L;
    public m10 M;

    public qs4(b bVar, co5 co5Var) {
        super(bVar, co5Var);
        this.D = new vm5(3, 0);
        this.E = new Rect();
        this.F = new Rect();
        this.G = new RectF();
        String str = co5Var.g;
        v16 v16Var = bVar.a;
        this.H = v16Var == null ? null : (m26) ((HashMap) v16Var.c()).get(str);
        x72 x72Var = this.p.x;
        if (x72Var != null) {
            this.K = new p23(this, this, x72Var);
        }
    }

    @Override // defpackage.ue0, defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        m26 m26Var = this.H;
        if (m26Var != null) {
            float fC = tya.c();
            if (this.o.p) {
                rectF.set(0.0f, 0.0f, m26Var.a * fC, m26Var.b * fC);
            } else {
                rectF.set(0.0f, 0.0f, r().getWidth() * fC, r().getHeight() * fC);
            }
            this.n.mapRect(rectF);
        }
    }

    @Override // defpackage.ue0, defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        super.c(j72Var, obj);
        if (obj == q26.F) {
            this.I = new hza(j72Var, null);
            return;
        }
        if (obj == q26.I) {
            this.J = new hza(j72Var, null);
            return;
        }
        p23 p23Var = this.K;
        if (obj == 5 && p23Var != null) {
            p23Var.c.k(j72Var);
            return;
        }
        if (obj == q26.B && p23Var != null) {
            p23Var.b(j72Var);
            return;
        }
        if (obj == q26.C && p23Var != null) {
            p23Var.e.k(j72Var);
            return;
        }
        if (obj == q26.D && p23Var != null) {
            p23Var.f.k(j72Var);
        } else {
            if (obj != q26.E || p23Var == null) {
                return;
            }
            p23Var.g.k(j72Var);
        }
    }

    @Override // defpackage.ue0
    public final void j(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        m26 m26Var;
        Bitmap bitmapR = r();
        if (bitmapR == null || bitmapR.isRecycled() || (m26Var = this.H) == null) {
            return;
        }
        float fC = tya.c();
        vm5 vm5Var = this.D;
        vm5Var.setAlpha(i2);
        hza hzaVar = this.I;
        if (hzaVar != null) {
            vm5Var.setColorFilter((ColorFilter) hzaVar.f());
        }
        p23 p23Var = this.K;
        if (p23Var != null) {
            m23Var = p23Var.a(matrix, i2);
        }
        int width = bitmapR.getWidth();
        int height = bitmapR.getHeight();
        Rect rect = this.E;
        rect.set(0, 0, width, height);
        boolean z = this.o.p;
        Rect rect2 = this.F;
        if (z) {
            rect2.set(0, 0, (int) (m26Var.a * fC), (int) (m26Var.b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmapR.getWidth() * fC), (int) (bitmapR.getHeight() * fC));
        }
        boolean z2 = m23Var != null;
        if (z2) {
            if (this.L == null) {
                this.L = new uc7();
            }
            if (this.M == null) {
                this.M = new m10(12);
            }
            m10 m10Var = this.M;
            m10Var.b = 255;
            m10Var.c = null;
            m23Var.getClass();
            m23 m23Var2 = new m23(m23Var);
            m10Var.c = m23Var2;
            m23Var2.b(i2);
            float f = rect2.left;
            float f2 = rect2.top;
            float f3 = rect2.right;
            float f4 = rect2.bottom;
            RectF rectF = this.G;
            rectF.set(f, f2, f3, f4);
            matrix.mapRect(rectF);
            canvas = this.L.e(canvas, rectF, this.M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapR, rect, rect2, vm5Var);
        if (z2) {
            this.L.c();
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    public final Bitmap r() {
        Bitmap bitmapD;
        Bitmap bitmap;
        hza hzaVar = this.J;
        if (hzaVar != null && (bitmap = (Bitmap) hzaVar.f()) != null) {
            return bitmap;
        }
        String str = this.p.g;
        b bVar = this.o;
        mna mnaVar = bVar.f477h;
        if (mnaVar != null) {
            Context contextH = bVar.h();
            Context context = (Context) mnaVar.c;
            if (contextH != null) {
                if (context instanceof Application) {
                    contextH = contextH.getApplicationContext();
                }
                if (contextH != context) {
                    bVar.f477h = null;
                }
            } else if (context != null) {
                bVar.f477h = null;
            }
        }
        if (bVar.f477h == null) {
            bVar.f477h = new mna(bVar.getCallback(), bVar.f478i, bVar.a.c());
        }
        mna mnaVar2 = bVar.f477h;
        if (mnaVar2 != null) {
            String str2 = (String) mnaVar2.b;
            m26 m26Var = (m26) ((Map) mnaVar2.d).get(str);
            if (m26Var == null) {
                bitmapD = null;
            } else {
                int i2 = m26Var.b;
                int i3 = m26Var.a;
                bitmapD = m26Var.f;
                if (bitmapD == null) {
                    Context context2 = (Context) mnaVar2.c;
                    if (context2 == null) {
                        bitmapD = null;
                    } else {
                        String str3 = m26Var.d;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = true;
                        options.inDensity = 160;
                        if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                            try {
                                if (TextUtils.isEmpty(str2)) {
                                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                }
                                try {
                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context2.getAssets().open(str2 + str3), null, options);
                                    if (bitmapDecodeStream == null) {
                                        dz5.b("Decoded image `" + str + "` is null.");
                                        bitmapD = null;
                                    } else {
                                        bitmapD = tya.d(bitmapDecodeStream, i3, i2);
                                        synchronized (mna.e) {
                                            ((m26) ((Map) mnaVar2.d).get(str)).f = bitmapD;
                                        }
                                    }
                                } catch (IllegalArgumentException unused) {
                                    dz5.c("Unable to decode image `" + str + "`.");
                                }
                            } catch (IOException unused2) {
                                dz5.c("Unable to open asset.");
                            }
                        } else {
                            try {
                                byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                bitmapD = tya.d(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), i3, i2);
                                synchronized (mna.e) {
                                    ((m26) ((Map) mnaVar2.d).get(str)).f = bitmapD;
                                }
                            } catch (IllegalArgumentException unused3) {
                                dz5.c("data URL did not have correct base64 format.");
                                bitmapD = null;
                            }
                        }
                    }
                }
            }
        } else {
            bitmapD = null;
        }
        if (bitmapD != null) {
            return bitmapD;
        }
        m26 m26Var2 = this.H;
        if (m26Var2 != null) {
            return m26Var2.f;
        }
        return null;
    }
}
