package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.Handler;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.vast.activity.VastView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hm9 implements tg9 {
    public static volatile hm9 e;
    public final /* synthetic */ int a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Code duplicated, block: B:27:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    public hm9(RectF rectF, int[] iArr) {
        Bitmap bitmapCreateBitmap;
        rk0 rk0Var;
        int i2;
        float f;
        this.a = 2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int i3 = 1;
        boolean z = Build.VERSION.SDK_INT >= 33;
        rectF.getClass();
        config.getClass();
        this.b = z;
        try {
            int iWidth = (int) rectF.width();
            int iHeight = (int) rectF.height();
            bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, config);
            boolean zHasAlpha = bitmapCreateBitmap.hasAlpha();
            int iWidth2 = (int) rectF.width();
            int iHeight2 = (int) rectF.height();
            int[] iArr2 = new int[iWidth2 * iHeight2];
            int i4 = 0;
            while (i4 < iHeight2) {
                if (iHeight2 == i3) {
                    f = 0.0f;
                    i2 = 0;
                } else {
                    i2 = 0;
                    f = i4 / (iHeight2 - 1);
                }
                int i5 = i2;
                while (i5 < iWidth2) {
                    float f2 = iWidth2 == i3 ? 0.0f : i5 / (iWidth2 - 1);
                    int i6 = i4;
                    try {
                        iArr2[(i4 * iWidth2) + i5] = x20.D(zHasAlpha, x20.D(zHasAlpha, iArr[i2], f2, iArr[i3]), f, x20.D(zHasAlpha, iArr[2], f2, iArr[3]));
                        i5++;
                        i3 = i3;
                        i4 = i6;
                        iHeight = iHeight;
                    } catch (Throwable unused) {
                        bitmapCreateBitmap = null;
                        if (bitmapCreateBitmap == null) {
                            int i7 = i3;
                            bitmapCreateBitmap = Bitmap.createBitmap(i7, i7, config);
                            bitmapCreateBitmap.getClass();
                        }
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        this.c = new qk0(bitmapCreateBitmap, tileMode, tileMode);
                        if (this.b) {
                            rk0Var = null;
                        } else {
                            rk0Var = null;
                        }
                        this.d = rk0Var;
                    }
                }
                i4++;
            }
            i3 = i3;
            bitmapCreateBitmap.setPixels(iArr2, 0, iWidth, 0, 0, iWidth, iHeight);
        } catch (Throwable unused2) {
            i3 = 1;
        }
        if (bitmapCreateBitmap == null) {
            int i8 = i3;
            bitmapCreateBitmap = Bitmap.createBitmap(i8, i8, config);
            bitmapCreateBitmap.getClass();
        }
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        this.c = new qk0(bitmapCreateBitmap, tileMode2, tileMode2);
        if (this.b || Build.VERSION.SDK_INT < 33) {
            rk0Var = null;
        } else {
            rk0Var = new rk0(rectF, iArr);
        }
        this.d = rk0Var;
    }

    public static hm9 b(Context context) {
        if (e == null) {
            synchronized (hm9.class) {
                try {
                    if (e == null) {
                        e = new hm9(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public boolean a(nu8 nu8Var) {
        boolean z = true;
        if (nu8Var == null) {
            return true;
        }
        boolean zRemove = ((Set) this.c).remove(nu8Var);
        if (!((HashSet) this.d).remove(nu8Var) && !zRemove) {
            z = false;
        }
        if (z) {
            nu8Var.clear();
        }
        return z;
    }

    @Override // defpackage.tg9
    public Shader c(boolean z) {
        rk0 rk0Var;
        return (this.b && (rk0Var = (rk0) this.d) != null && z) ? rk0Var : (qk0) this.c;
    }

    public boolean d(long j) {
        Object obj;
        List list = (List) ((ee6) this.d).b;
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (((f28) obj).a == j) {
                break;
            }
            i2++;
        }
        f28 f28Var = (f28) obj;
        if (f28Var != null) {
            return f28Var.g;
        }
        return false;
    }

    public void e() {
        g20 g20Var = (g20) this.d;
        Context context = (Context) this.c;
        if (this.b) {
            context.unregisterReceiver(g20Var);
            this.b = false;
        }
    }

    public String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder();
                sb.append(super.toString());
                sb.append("{numRequests=");
                sb.append(((Set) this.c).size());
                sb.append(", isPaused=");
                return js1.l(sb, this.b, "}");
            default:
                return super.toString();
        }
    }

    public hm9(VastView vastView, boolean z, CacheControl cacheControl) {
        this.a = 8;
        this.d = vastView;
        this.b = z;
        this.c = cacheControl;
    }

    public hm9(int i2) {
        this.a = i2;
        switch (i2) {
            case 6:
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            case 7:
                this.c = Collections.newSetFromMap(new WeakHashMap());
                this.d = new HashSet();
                break;
        }
    }

    public hm9(LinkedHashMap linkedHashMap, ee6 ee6Var) {
        this.a = 4;
        this.c = linkedHashMap;
        this.d = ee6Var;
    }

    public hm9(Context context, Handler handler, mf3 mf3Var) {
        this.a = 1;
        this.c = context.getApplicationContext();
        this.d = new g20(this, handler, mf3Var);
    }

    public hm9(Context context) {
        this.a = 0;
        this.d = new HashSet();
        this.c = new h20(new h93(new ul(context, false)), new gm9(this));
    }

    public hm9(boolean z, ArrayList arrayList, ArrayList arrayList2) {
        this.a = 5;
        this.b = z;
        this.c = arrayList;
        this.d = arrayList2;
    }
}
