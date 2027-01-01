package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.a;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xm0 implements iw8 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public xm0(Resources resources, iw8 iw8Var) {
        this.a = 0;
        this.c = resources;
        this.b = iw8Var;
    }

    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        boolean z;
        a aVar;
        md3 md3Var;
        switch (this.a) {
            case 0:
                fw8 fw8VarA = ((iw8) this.b).a(obj, i2, i3, ih7Var);
                Resources resources = (Resources) this.c;
                if (fw8VarA == null) {
                    return null;
                }
                return new nn0(resources, fw8VarA);
            case 1:
                fw8 fw8VarC = ((kw8) this.b).c((Uri) obj, ih7Var);
                if (fw8VarC == null) {
                    return null;
                }
                return bxb.p((mn0) this.c, (Drawable) ((r84) fw8VarC).get(), i2, i3);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof a) {
                    aVar = (a) inputStream;
                    z = false;
                } else {
                    z = true;
                    aVar = new a(inputStream, (a36) this.c);
                }
                ArrayDeque arrayDeque = md3.c;
                synchronized (arrayDeque) {
                    md3Var = (md3) arrayDeque.poll();
                    break;
                }
                if (md3Var == null) {
                    md3Var = new md3();
                }
                md3 md3Var2 = md3Var;
                md3Var2.a = aVar;
                t1 t1Var = new t1(md3Var2);
                ee6 ee6Var = new ee6(22, aVar, md3Var2);
                try {
                    wz2 wz2Var = (wz2) this.b;
                    nn0 nn0VarA = wz2Var.a(new i93(t1Var, wz2Var.d, wz2Var.c), i2, i3, ih7Var, ee6Var);
                    md3Var2.b = null;
                    md3Var2.a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(md3Var2);
                        break;
                    }
                    return nn0VarA;
                } finally {
                    md3Var2.b = null;
                    md3Var2.a = null;
                    ArrayDeque arrayDeque2 = md3.c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(md3Var2);
                        if (z) {
                            aVar.release();
                        }
                    }
                }
        }
    }

    @Override // defpackage.iw8
    public final boolean b(Object obj, ih7 ih7Var) {
        switch (this.a) {
            case 0:
                return ((iw8) this.b).b(obj, ih7Var);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    public /* synthetic */ xm0(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
