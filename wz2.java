package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$SampleSizeRounding;
import com.bumptech.glide.load.resource.bitmap.a;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wz2 {
    public static final eh7 f = eh7.a(DecodeFormat.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final eh7 g = new eh7("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, eh7.e);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final eh7 f4529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final eh7 f4530i;
    public static final h36 j;
    public static final ArrayDeque k;
    public final mn0 a;
    public final DisplayMetrics b;
    public final a36 c;
    public final ArrayList d;
    public final ch4 e = ch4.a();

    static {
        uz2 uz2Var = uz2.b;
        Boolean bool = Boolean.FALSE;
        f4529h = eh7.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f4530i = eh7.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        j = new h36(9);
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        k = new ArrayDeque(0);
    }

    public wz2(ArrayList arrayList, DisplayMetrics displayMetrics, mn0 mn0Var, a36 a36Var) {
        this.d = arrayList;
        in7.q(displayMetrics, "Argument must not be null");
        this.b = displayMetrics;
        in7.q(mn0Var, "Argument must not be null");
        this.a = mn0Var;
        in7.q(a36Var, "Argument must not be null");
        this.c = a36Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap c(defpackage.i93 r8, android.graphics.BitmapFactory.Options r9, defpackage.vz2 r10, defpackage.mn0 r11) {
        /*
            boolean r0 = r9.inJustDecodeBounds
            if (r0 != 0) goto L20
            r10.i()
            int r0 = r8.a
            switch(r0) {
                case 8: goto L20;
                case 9: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L20
        Ld:
            java.lang.Object r0 = r8.b
            gz6 r0 = (defpackage.gz6) r0
            java.lang.Object r0 = r0.b
            com.bumptech.glide.load.resource.bitmap.a r0 = (com.bumptech.glide.load.resource.bitmap.a) r0
            monitor-enter(r0)
            byte[] r1 = r0.a     // Catch: java.lang.Throwable -> L1d
            int r1 = r1.length     // Catch: java.lang.Throwable -> L1d
            r0.c = r1     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            goto L20
        L1d:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r8
        L20:
            int r0 = r9.outWidth
            int r1 = r9.outHeight
            java.lang.String r2 = r9.outMimeType
            java.util.concurrent.locks.Lock r3 = defpackage.xia.d
            r3.lock()
            android.graphics.Bitmap r8 = r8.D(r9)     // Catch: java.lang.IllegalArgumentException -> L33 java.lang.Throwable -> L6e
            r3.unlock()
            return r8
        L33:
            r3 = move-exception
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = "Exception decoding bitmap, outWidth: "
            java.lang.String r6 = ", outHeight: "
            java.lang.String r7 = ", outMimeType: "
            java.lang.StringBuilder r0 = defpackage.jl5.m(r0, r1, r5, r6, r7)     // Catch: java.lang.Throwable -> L6e
            r0.append(r2)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r1 = ", inBitmap: "
            r0.append(r1)     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r1 = r9.inBitmap     // Catch: java.lang.Throwable -> L6e
            java.lang.String r1 = d(r1)     // Catch: java.lang.Throwable -> L6e
            r0.append(r1)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6e
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r0 = r9.inBitmap     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L6d
            r11.c(r0)     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L6e
            r0 = 0
            r9.inBitmap = r0     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L6e
            android.graphics.Bitmap r8 = c(r8, r9, r10, r11)     // Catch: java.io.IOException -> L6c java.lang.Throwable -> L6e
            java.util.concurrent.locks.Lock r9 = defpackage.xia.d
            r9.unlock()
            return r8
        L6c:
            throw r4     // Catch: java.lang.Throwable -> L6e
        L6d:
            throw r4     // Catch: java.lang.Throwable -> L6e
        L6e:
            r8 = move-exception
            java.util.concurrent.locks.Lock r9 = defpackage.xia.d
            r9.unlock()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz2.c(i93, android.graphics.BitmapFactory$Options, vz2, mn0):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final nn0 a(i93 i93Var, int i2, int i3, ih7 ih7Var, vz2 vz2Var) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) this.c.d(65536, byte[].class);
        synchronized (wz2.class) {
            arrayDeque = k;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) ih7Var.a(f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) ih7Var.a(g);
        uz2 uz2Var = (uz2) ih7Var.a(uz2.f4327h);
        boolean zBooleanValue = ((Boolean) ih7Var.a(f4529h)).booleanValue();
        eh7 eh7Var = f4530i;
        try {
            nn0 nn0VarB = nn0.b(this.a, b(i93Var, options, uz2Var, decodeFormat, preferredColorSpace, ih7Var.a(eh7Var) != null && ((Boolean) ih7Var.a(eh7Var)).booleanValue(), i2, i3, zBooleanValue, vz2Var));
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            return nn0VarB;
        } finally {
            e(options);
            ArrayDeque arrayDeque2 = k;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                this.c.h(bArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:166:0x0303  */
    /* JADX WARN: Code duplicated, block: B:170:0x030d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0339  */
    /* JADX WARN: Code duplicated, block: B:180:0x0342  */
    /* JADX WARN: Code duplicated, block: B:182:0x0346  */
    /* JADX WARN: Code duplicated, block: B:185:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x0356  */
    /* JADX WARN: Code duplicated, block: B:194:0x036d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0379 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x037b  */
    /* JADX WARN: Code duplicated, block: B:200:0x0394  */
    /* JADX WARN: Code duplicated, block: B:202:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:209:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:210:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:211:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:212:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:214:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:217:0x041c  */
    /* JADX WARN: Code duplicated, block: B:218:0x0421  */
    /* JADX WARN: Code duplicated, block: B:222:0x0441  */
    /* JADX WARN: Code duplicated, block: B:223:0x0445  */
    /* JADX WARN: Code duplicated, block: B:227:0x02cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r38v0, types: [vz2] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [android.graphics.Bitmap$Config] */
    /* JADX WARN: Type inference failed for: r4v25, types: [android.graphics.Bitmap$Config] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r7v0, types: [mn0] */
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
    public final Bitmap b(i93 i93Var, BitmapFactory.Options options, uz2 uz2Var, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i2, int i3, boolean z2, vz2 vz2Var) throws Throwable {
        Bitmap bitmap;
        int iP0;
        char c;
        boolean z3;
        float f2;
        int i4;
        boolean zB;
        boolean z4;
        int i5;
        float f3;
        int i6;
        ?? C;
        Matrix matrix;
        Bitmap.Config config;
        ?? r14;
        int i7;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        ?? r4;
        Bitmap.Config config2;
        boolean zHasAlpha;
        Bitmap.Config config3;
        int i8;
        int i9;
        int iFloor;
        int iFloor2;
        a aVar;
        int i10 = sy5.a;
        SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        ?? r7 = this.a;
        c(i93Var, options, vz2Var, r7);
        int i11 = 0;
        options.inJustDecodeBounds = false;
        int[] iArr = {options.outWidth, options.outHeight};
        int i12 = iArr[0];
        int i13 = iArr[1];
        boolean z5 = (i12 == -1 || i13 == -1) ? false : z;
        switch (i93Var.a) {
            case 8:
                bitmap = null;
                List list = (List) i93Var.c;
                ByteBuffer byteBufferC = hv0.c((ByteBuffer) i93Var.b);
                a36 a36Var = (a36) i93Var.d;
                if (byteBufferC != null) {
                    int size = list.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            iP0 = -1;
                        } else {
                            try {
                                int iB = ((ms4) list.get(i14)).b(byteBufferC, a36Var);
                                List list2 = list;
                                if (iB != -1) {
                                    iP0 = iB;
                                } else {
                                    i14++;
                                    list = list2;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } else {
                    iP0 = -1;
                }
                break;
            case 9:
                bitmap = null;
                List list3 = (List) i93Var.d;
                a aVar2 = (a) ((gz6) i93Var.b).b;
                aVar2.reset();
                iP0 = in7.p0(list3, aVar2, (a36) i93Var.c);
                break;
            default:
                List list4 = (List) i93Var.c;
                com.bumptech.glide.load.data.a aVar3 = (com.bumptech.glide.load.data.a) i93Var.d;
                bitmap = null;
                a36 a36Var2 = (a36) i93Var.b;
                int size2 = list4.size();
                while (true) {
                    if (i11 >= size2) {
                        iP0 = -1;
                        break;
                    }
                    ms4 ms4Var = (ms4) list4.get(i11);
                    int i15 = size2;
                    try {
                        int i16 = i11;
                        List list5 = list4;
                        a aVar4 = new a(new FileInputStream(aVar3.a().getFileDescriptor()), a36Var2);
                        try {
                            int iA = ms4Var.a(aVar4, a36Var2);
                            aVar4.release();
                            aVar3.a();
                            if (iA != -1) {
                                iP0 = iA;
                                break;
                            }
                            i11 = i16 + 1;
                            size2 = i15;
                            list4 = list5;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar = aVar4;
                            if (aVar != null) {
                                aVar.release();
                            }
                            aVar3.a();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        aVar = null;
                    }
                }
                break;
        }
        switch (iP0) {
            case 3:
            case 4:
                c = 180;
                break;
            case 5:
            case 6:
                c = 'Z';
                break;
            case 7:
            case 8:
                c = 270;
                break;
            default:
                c = 0;
                break;
        }
        switch (iP0) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z3 = true;
                break;
            default:
                z3 = false;
                break;
        }
        int i17 = i2;
        if (i17 == Integer.MIN_VALUE) {
            i17 = (c == 'Z' || c == 270) ? i13 : i12;
        }
        int i18 = iP0;
        int iRound = i3;
        if (iRound == Integer.MIN_VALUE) {
            iRound = (c == 'Z' || c == 270) ? i12 : i13;
        }
        ImageHeaderParser$ImageType imageHeaderParser$ImageTypeH = i93Var.H();
        if (i12 > 0) {
            if (i13 <= 0) {
                i4 = 3;
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
                if (c == 'Z' || c == 270) {
                    i8 = i13;
                    i9 = i12;
                } else {
                    i9 = i13;
                    i8 = i12;
                }
                z5 = z5;
                float fB = uz2Var.b(i8, i9, i17, iRound);
                if (fB <= 0.0f) {
                    StringBuilder sb = new StringBuilder("Cannot scale with factor: ");
                    sb.append(fB);
                    sb.append(" from: ");
                    sb.append(uz2Var);
                    sb.append(", source: [");
                    dv9.r(i12, i13, "x", "], target: [", sb);
                    zg0.p(js1.h(i17, iRound, "x", "]", sb));
                    return bitmap;
                }
                z3 = z3;
                DownsampleStrategy$SampleSizeRounding downsampleStrategy$SampleSizeRoundingA = uz2Var.a(i8, i9, i17, iRound);
                if (downsampleStrategy$SampleSizeRoundingA == null) {
                    zg0.p("Cannot round with null rounding");
                    return bitmap;
                }
                float f4 = i8;
                float f5 = i9;
                int i19 = i8 / ((int) (((double) (fB * f4)) + 0.5d));
                int i20 = i9 / ((int) (((double) (fB * f5)) + 0.5d));
                DownsampleStrategy$SampleSizeRounding downsampleStrategy$SampleSizeRounding = DownsampleStrategy$SampleSizeRounding.MEMORY;
                int iMax = Math.max(1, Integer.highestOneBit(downsampleStrategy$SampleSizeRoundingA == downsampleStrategy$SampleSizeRounding ? Math.max(i19, i20) : Math.min(i19, i20)));
                if (downsampleStrategy$SampleSizeRoundingA == downsampleStrategy$SampleSizeRounding && iMax < 1.0f / fB) {
                    iMax <<= 1;
                }
                options.inSampleSize = iMax;
                if (imageHeaderParser$ImageTypeH == ImageHeaderParser$ImageType.JPEG) {
                    float fMin = Math.min(iMax, 8);
                    iFloor = (int) Math.ceil(f4 / fMin);
                    iFloor2 = (int) Math.ceil(f5 / fMin);
                    int i21 = iMax / 8;
                    if (i21 > 0) {
                        iFloor /= i21;
                        iFloor2 /= i21;
                    }
                } else if (imageHeaderParser$ImageTypeH == ImageHeaderParser$ImageType.PNG || imageHeaderParser$ImageTypeH == ImageHeaderParser$ImageType.PNG_A) {
                    float f6 = iMax;
                    iFloor = (int) Math.floor(f4 / f6);
                    iFloor2 = (int) Math.floor(f5 / f6);
                } else if (imageHeaderParser$ImageTypeH.isWebp()) {
                    float f7 = iMax;
                    iFloor = Math.round(f4 / f7);
                    iFloor2 = Math.round(f5 / f7);
                } else if (i8 % iMax == 0 && i9 % iMax == 0) {
                    iFloor = i8 / iMax;
                    iFloor2 = i9 / iMax;
                } else {
                    options.inJustDecodeBounds = true;
                    c(i93Var, options, vz2Var, r7);
                    options.inJustDecodeBounds = false;
                    int[] iArr2 = {options.outWidth, options.outHeight};
                    iFloor = iArr2[0];
                    iFloor2 = iArr2[1];
                }
                double dB = uz2Var.b(iFloor, iFloor2, i17, iRound);
                int iRound2 = (int) Math.round((dB <= 1.0d ? dB : 1.0d / dB) * 2.147483647E9d);
                int i22 = (int) ((((double) iRound2) * dB) + 0.5d);
                options.inTargetDensity = (int) (((dB / ((double) (i22 / iRound2))) * ((double) i22)) + 0.5d);
                if (dB > 1.0d) {
                    dB = 1.0d / dB;
                }
                int iRound3 = (int) Math.round(dB * 2.147483647E9d);
                options.inDensity = iRound3;
                int i23 = options.inTargetDensity;
                if (i23 <= 0 || iRound3 <= 0 || i23 == iRound3) {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                } else {
                    options.inScaled = true;
                }
                i12 = i12;
                i13 = i13;
            }
            zB = this.e.b(i17, iRound, z5, z3);
            if (zB) {
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                z4 = false;
                options.inMutable = false;
            } else {
                z4 = false;
            }
            if (!zB) {
                if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
                    try {
                        zHasAlpha = i93Var.H().hasAlpha();
                    } catch (IOException unused) {
                        if (Log.isLoggable("Downsampler", 3)) {
                            Objects.toString(decodeFormat);
                        }
                        zHasAlpha = z4;
                    }
                    if (zHasAlpha) {
                        config3 = Bitmap.Config.ARGB_8888;
                    } else {
                        config3 = Bitmap.Config.RGB_565;
                    }
                    options.inPreferredConfig = config3;
                    if (config3 == Bitmap.Config.RGB_565) {
                        options.inDither = true;
                    }
                } else {
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                }
            }
            if (i12 >= 0 || i13 < 0 || !z2) {
                i5 = options.inTargetDensity;
                if (i5 > 0 || (i6 = options.inDensity) <= 0 || i5 == i6) {
                    f3 = f2;
                } else {
                    f3 = i5 / i6;
                }
                float f8 = options.inSampleSize;
                int iCeil = (int) Math.ceil(i12 / f8);
                int iCeil2 = (int) Math.ceil(i13 / f8);
                int iRound4 = Math.round(iCeil * f3);
                iRound = Math.round(iCeil2 * f3);
                i17 = iRound4;
            }
            if (i17 > 0 && iRound > 0) {
                if (Build.VERSION.SDK_INT >= 26) {
                    config2 = options.inPreferredConfig;
                    if (config2 != Bitmap.Config.HARDWARE) {
                    }
                } else {
                    r4 = bitmap;
                }
                if (r4 == 0) {
                    r4 = options.inPreferredConfig;
                }
                options.inBitmap = r7.d(i17, iRound, r4);
            }
            if (preferredColorSpace != null) {
                i7 = Build.VERSION.SDK_INT;
                if (i7 >= 28) {
                    if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3 || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) {
                        named = ColorSpace.Named.SRGB;
                    } else {
                        named = ColorSpace.Named.DISPLAY_P3;
                    }
                    options.inPreferredColorSpace = ColorSpace.get(named);
                } else if (i7 >= 26) {
                    options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
            }
            C = c(i93Var, options, vz2Var, r7);
            vz2Var.m(r7, C);
            if (Log.isLoggable("Downsampler", 2)) {
                d(C);
                d(options.inBitmap);
                Thread.currentThread().getName();
                SystemClock.elapsedRealtimeNanos();
            }
            if (C != 0) {
                return bitmap;
            }
            C.setDensity(this.b.densityDpi);
            switch (i18) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    matrix = new Matrix();
                    switch (i18) {
                        case 2:
                            matrix.setScale(-1.0f, f2);
                            break;
                        case 3:
                            matrix.setRotate(180.0f);
                            break;
                        case 4:
                            matrix.setRotate(180.0f);
                            matrix.postScale(-1.0f, f2);
                            break;
                        case 5:
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, f2);
                            break;
                        case 6:
                            matrix.setRotate(90.0f);
                            break;
                        case 7:
                            matrix.setRotate(-90.0f);
                            matrix.postScale(-1.0f, f2);
                            break;
                        case 8:
                            matrix.setRotate(-90.0f);
                            break;
                    }
                    RectF rectF = new RectF(0.0f, 0.0f, C.getWidth(), C.getHeight());
                    matrix.mapRect(rectF);
                    int iRound5 = Math.round(rectF.width());
                    int iRound6 = Math.round(rectF.height());
                    if (C.getConfig() != null) {
                        config = C.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    Bitmap bitmapG = r7.g(iRound5, iRound6, config);
                    matrix.postTranslate(-rectF.left, -rectF.top);
                    bitmapG.setHasAlpha(C.hasAlpha());
                    xia.a(C, bitmapG, matrix);
                    r14 = bitmapG;
                    break;
                default:
                    r14 = C;
                    break;
            }
            if (!C.equals(r14)) {
                return r14;
            }
            r7.c(C);
            return r14;
        }
        f2 = 1.0f;
        i4 = 3;
        if (Log.isLoggable("Downsampler", i4)) {
            Objects.toString(imageHeaderParser$ImageTypeH);
        }
        zB = this.e.b(i17, iRound, z5, z3);
        if (zB) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            z4 = false;
            options.inMutable = false;
        } else {
            z4 = false;
        }
        if (!zB) {
            if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
                zHasAlpha = i93Var.H().hasAlpha();
                if (zHasAlpha) {
                    config3 = Bitmap.Config.ARGB_8888;
                } else {
                    config3 = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config3;
                if (config3 == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                }
            } else {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
        }
        if (i12 >= 0) {
            i5 = options.inTargetDensity;
            if (i5 > 0) {
                f3 = f2;
            } else {
                f3 = f2;
            }
            float f9 = options.inSampleSize;
            int iCeil3 = (int) Math.ceil(i12 / f9);
            int iCeil4 = (int) Math.ceil(i13 / f9);
            int iRound7 = Math.round(iCeil3 * f3);
            iRound = Math.round(iCeil4 * f3);
            i17 = iRound7;
        } else {
            i5 = options.inTargetDensity;
            if (i5 > 0) {
                f3 = f2;
            } else {
                f3 = f2;
            }
            float f10 = options.inSampleSize;
            int iCeil5 = (int) Math.ceil(i12 / f10);
            int iCeil6 = (int) Math.ceil(i13 / f10);
            int iRound8 = Math.round(iCeil5 * f3);
            iRound = Math.round(iCeil6 * f3);
            i17 = iRound8;
        }
        if (i17 > 0) {
            if (Build.VERSION.SDK_INT >= 26) {
                config2 = options.inPreferredConfig;
                if (config2 != Bitmap.Config.HARDWARE) {
                }
            } else {
                r4 = bitmap;
            }
            if (r4 == 0) {
                r4 = options.inPreferredConfig;
            }
            options.inBitmap = r7.d(i17, iRound, r4);
        }
        if (preferredColorSpace != null) {
            i7 = Build.VERSION.SDK_INT;
            if (i7 >= 28) {
                if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3) {
                    named = ColorSpace.Named.SRGB;
                } else {
                    named = ColorSpace.Named.SRGB;
                }
                options.inPreferredColorSpace = ColorSpace.get(named);
            } else if (i7 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        C = c(i93Var, options, vz2Var, r7);
        vz2Var.m(r7, C);
        if (Log.isLoggable("Downsampler", 2)) {
            d(C);
            d(options.inBitmap);
            Thread.currentThread().getName();
            SystemClock.elapsedRealtimeNanos();
        }
        if (C != 0) {
            return bitmap;
        }
        C.setDensity(this.b.densityDpi);
        switch (i18) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                matrix = new Matrix();
                switch (i18) {
                    case 2:
                        matrix.setScale(-1.0f, f2);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, f2);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, f2);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, f2);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF2 = new RectF(0.0f, 0.0f, C.getWidth(), C.getHeight());
                matrix.mapRect(rectF2);
                int iRound9 = Math.round(rectF2.width());
                int iRound10 = Math.round(rectF2.height());
                if (C.getConfig() != null) {
                    config = C.getConfig();
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                Bitmap bitmapG2 = r7.g(iRound9, iRound10, config);
                matrix.postTranslate(-rectF2.left, -rectF2.top);
                bitmapG2.setHasAlpha(C.hasAlpha());
                xia.a(C, bitmapG2, matrix);
                r14 = bitmapG2;
                break;
            default:
                r14 = C;
                break;
        }
        if (!C.equals(r14)) {
            return r14;
        }
        r7.c(C);
        return r14;
    }
}
