package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.common.internal.ImmutableList;
import com.facebook.imageformat.b;
import com.facebook.imageformat.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ol9 implements fu4 {
    public final boolean a;

    public ol9(boolean z) {
        this.a = z;
    }

    @Override // defpackage.fu4
    public final boolean a(o83 o83Var, l09 l09Var, dw8 dw8Var) {
        o83Var.getClass();
        if (l09Var == null) {
            l09Var = l09.c;
        }
        return this.a && bh7.o(l09Var, dw8Var, o83Var, VttCssStyle.STYLE_HAS_SHADOW_WIDTH) > 1;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.fu4
    public final a0b b(o83 o83Var, bh6 bh6Var, l09 l09Var, dw8 dw8Var, ColorSpace colorSpace) throws Throwable {
        Matrix matrix;
        Bitmap bitmapCreateBitmap;
        Integer num = 85;
        o83Var.getClass();
        l09 l09Var2 = l09Var == null ? l09.c : l09Var;
        int iO = !this.a ? 1 : bh7.o(l09Var2, dw8Var, o83Var, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iO;
        if (colorSpace != null && Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Matrix matrix2 = null;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(o83Var.h(), null, options);
            if (bitmapDecodeStream == null) {
                xi3.f("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new a0b(2, 3);
            }
            ImmutableList immutableList = wi5.a;
            o83Var.s();
            try {
                try {
                    if (immutableList.contains(Integer.valueOf(o83Var.d))) {
                        int iA = wi5.a(l09Var2, o83Var);
                        Matrix matrix3 = new Matrix();
                        if (iA == 2) {
                            matrix3.setScale(-1.0f, 1.0f);
                        } else if (iA == 7) {
                            matrix3.setRotate(-90.0f);
                            matrix3.postScale(-1.0f, 1.0f);
                        } else {
                            if (iA != 4) {
                                if (iA == 5) {
                                    matrix3.setRotate(90.0f);
                                    matrix3.postScale(-1.0f, 1.0f);
                                }
                                if (matrix != null) {
                                    try {
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, false);
                                    } catch (OutOfMemoryError e) {
                                        e = e;
                                        bitmapCreateBitmap = bitmapDecodeStream;
                                        xi3.g("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                                        a0b a0bVar = new a0b(2, 3);
                                        bitmapCreateBitmap.recycle();
                                        bitmapDecodeStream.recycle();
                                        return a0bVar;
                                    } catch (Throwable th) {
                                        th = th;
                                        bitmapCreateBitmap = bitmapDecodeStream;
                                        bitmapCreateBitmap.recycle();
                                        bitmapDecodeStream.recycle();
                                        throw th;
                                    }
                                } else {
                                    bitmapCreateBitmap = bitmapDecodeStream;
                                }
                                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, num.intValue(), bh6Var);
                                a0b a0bVar2 = new a0b(iO > 1 ? 0 : 1, 3);
                                bitmapCreateBitmap.recycle();
                                bitmapDecodeStream.recycle();
                                return a0bVar2;
                            }
                            matrix3.setRotate(180.0f);
                            matrix3.postScale(-1.0f, 1.0f);
                        }
                        matrix = matrix3;
                        if (matrix != null) {
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, false);
                        } else {
                            bitmapCreateBitmap = bitmapDecodeStream;
                        }
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, num.intValue(), bh6Var);
                        a0b a0bVar3 = new a0b(iO > 1 ? 0 : 1, 3);
                        bitmapCreateBitmap.recycle();
                        bitmapDecodeStream.recycle();
                        return a0bVar3;
                    }
                    int iB = wi5.b(l09Var2, o83Var);
                    if (iB != 0) {
                        matrix2 = new Matrix();
                        matrix2.setRotate(iB);
                    }
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, num.intValue(), bh6Var);
                    a0b a0bVar4 = new a0b(iO > 1 ? 0 : 1, 3);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return a0bVar4;
                } catch (OutOfMemoryError e2) {
                    e = e2;
                    xi3.g("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    a0b a0bVar5 = new a0b(2, 3);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return a0bVar5;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
            matrix = matrix2;
            if (matrix != null) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, false);
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
        } catch (OutOfMemoryError e3) {
            xi3.g("SimpleImageTranscoder", "Out-Of-Memory during transcode", e3);
            return new a0b(2, 3);
        }
    }

    @Override // defpackage.fu4
    public final boolean c(c cVar) {
        cVar.getClass();
        return cVar == b.k || cVar == b.a;
    }

    @Override // defpackage.fu4
    public final String getIdentifier() {
        return "SimpleImageTranscoder";
    }
}
