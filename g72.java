package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import com.facebook.g0;
import com.facebook.imageformat.b;
import com.facebook.imageformat.c;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g72 implements cs7 {
    public static final byte[] d = {-1, -39};
    public final ln0 a;
    public final PreverificationHelper b;
    public final l38 c;

    public g72(ln0 ln0Var, l38 l38Var, ql4 ql4Var) {
        this.b = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.a = ln0Var;
        if (ln0Var instanceof y23) {
            ql4Var.getClass();
        }
        this.c = l38Var;
    }

    public static BitmapFactory.Options e(o83 o83Var, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = o83Var.g;
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z = Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
        if (!z) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        BitmapFactory.decodeStream(o83Var.h(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            gx8.c();
            return null;
        }
        if (z) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    @Override // defpackage.cs7
    public final u62 a(o83 o83Var, Bitmap.Config config) {
        BitmapFactory.Options optionsE = e(o83Var, config);
        boolean z = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            InputStream inputStreamH = o83Var.h();
            inputStreamH.getClass();
            return c(inputStreamH, optionsE, null);
        } catch (RuntimeException e) {
            if (z) {
                return a(o83Var, Bitmap.Config.ARGB_8888);
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    @Override // defpackage.cs7
    public final u62 b(o83 o83Var, Bitmap.Config config, int i2, ColorSpace colorSpace) {
        boolean z;
        u62 u62Var = o83Var.a;
        c cVar = o83Var.b;
        if (cVar == b.a || cVar == b.l) {
            u62Var.getClass();
            zg6 zg6Var = (zg6) u62Var.r();
            if (i2 >= 2 && zg6Var.h(i2 - 2) == -1 && zg6Var.h(i2 - 1) == -39) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        BitmapFactory.Options optionsE = e(o83Var, config);
        InputStream inputStreamH = o83Var.h();
        inputStreamH.getClass();
        if (o83Var.k() > i2) {
            inputStreamH = new ps5(inputStreamH, i2);
        }
        if (!z) {
            inputStreamH = new n7a(inputStreamH, d);
        }
        boolean z2 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                u62 u62VarC = c(inputStreamH, optionsE, colorSpace);
                try {
                    inputStreamH.close();
                    return u62VarC;
                } catch (IOException e) {
                    e.printStackTrace();
                    return u62VarC;
                }
            } catch (Throwable th) {
                try {
                    inputStreamH.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (RuntimeException e3) {
            if (!z2) {
                throw e3;
            }
            u62 u62VarB = b(o83Var, Bitmap.Config.ARGB_8888, i2, colorSpace);
            try {
                inputStreamH.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return u62VarB;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final u62 c(InputStream inputStream, BitmapFactory.Options options, ColorSpace colorSpace) {
        Bitmap bitmap;
        PreverificationHelper preverificationHelper;
        yy5 yy5Var = u62.f;
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        int i4 = Build.VERSION.SDK_INT;
        ln0 ln0Var = this.a;
        if (i4 < 26 || (preverificationHelper = this.b) == null || !preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig)) {
            bitmap = (Bitmap) ln0Var.get(d(i2, i3, options));
            if (bitmap == null) {
                j2b.o("BitmapPool.get returned null");
                return null;
            }
        } else {
            options.inMutable = false;
            bitmap = null;
        }
        options.inBitmap = bitmap;
        if (i4 >= 26) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
        l38 l38Var = this.c;
        ByteBuffer byteBufferAllocate = (ByteBuffer) l38Var.e();
        if (byteBufferAllocate == null) {
            jm jmVar = u32.a;
            byteBufferAllocate = ByteBuffer.allocate(16384);
        }
        try {
            try {
                options.inTempStorage = byteBufferAllocate.array();
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                l38Var.d(byteBufferAllocate);
                if (bitmap == null || bitmap == bitmapDecodeStream) {
                    return u62.Z(bitmapDecodeStream, ln0Var, yy5Var);
                }
                ln0Var.d(bitmap);
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                g0.e();
                return null;
            } catch (IllegalArgumentException e) {
                if (bitmap != null) {
                    ln0Var.d(bitmap);
                }
                try {
                    inputStream.reset();
                    Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStream);
                    if (bitmapDecodeStream2 == null) {
                        throw e;
                    }
                    if (ib9.f == null) {
                        ib9.f = new ib9(16);
                    }
                    u62 u62VarZ = u62.Z(bitmapDecodeStream2, ib9.f, yy5Var);
                    l38Var.d(byteBufferAllocate);
                    return u62VarZ;
                } catch (IOException unused) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                if (bitmap != null) {
                    ln0Var.d(bitmap);
                }
                throw e2;
            }
        } catch (Throwable th) {
            l38Var.d(byteBufferAllocate);
            throw th;
        }
    }

    public abstract int d(int i2, int i3, BitmapFactory.Options options);
}
