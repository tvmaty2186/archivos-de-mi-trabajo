package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import com.opensource.svgaplayer.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t29 extends Drawable {
    public boolean a;
    public int b;
    public ImageView.ScaleType c;
    public final tv8 d;
    public final d e;
    public final tv8 f;

    public t29(d dVar, tv8 tv8Var) {
        dVar.getClass();
        this.e = dVar;
        this.f = tv8Var;
        this.a = true;
        this.c = ImageView.ScaleType.MATRIX;
        this.d = new tv8(dVar, tv8Var);
    }

    public final void a(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0284  */
    /* JADX WARN: Code duplicated, block: B:117:0x028a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0293 A[LOOP:3: B:118:0x0291->B:119:0x0293, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:137:0x02da  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:148:0x0306  */
    /* JADX WARN: Code duplicated, block: B:154:0x0319  */
    /* JADX WARN: Code duplicated, block: B:156:0x031c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0335  */
    /* JADX WARN: Code duplicated, block: B:160:0x0345  */
    /* JADX WARN: Code duplicated, block: B:162:0x034e A[LOOP:5: B:161:0x034c->B:162:0x034e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:165:0x035d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0367  */
    /* JADX WARN: Code duplicated, block: B:178:0x0393  */
    /* JADX WARN: Code duplicated, block: B:179:0x0398  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:183:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:189:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:200:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:212:0x043c  */
    /* JADX WARN: Code duplicated, block: B:241:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x03be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f1  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) throws Throwable {
        Throwable th;
        f29 f29Var;
        Throwable th2;
        Boolean[] boolArr;
        boolean zBooleanValue;
        Canvas canvas2;
        int i2;
        Boolean[] boolArr2;
        boolean zBooleanValue2;
        f29 f29Var2;
        Boolean bool;
        int size;
        Boolean[] boolArr3;
        int i3;
        int size2;
        int i4;
        int i5;
        Object obj;
        int i6;
        int i7;
        String str;
        String str2;
        f29 f29Var3;
        String str3;
        Boolean bool2;
        int size3;
        Boolean[] boolArr4;
        int i8;
        int size4;
        int i9;
        int i10;
        Object obj2;
        int i11;
        String str4;
        String str5;
        f29 f29Var4;
        String str6;
        f29 f29Var5;
        Object obj3;
        Integer num;
        Canvas canvas3 = canvas;
        if (this.a || canvas3 == null) {
            return;
        }
        int i12 = this.b;
        ImageView.ScaleType scaleType = this.c;
        tv8 tv8Var = this.d;
        kfa kfaVar = (kfa) tv8Var.d;
        m38 m38Var = (m38) tv8Var.b;
        scaleType.getClass();
        b39 b39Var = (b39) tv8Var.a;
        float width = canvas3.getWidth();
        float height = canvas3.getHeight();
        d dVar = (d) tv8Var.c;
        z29 z29Var = dVar.c;
        float f = (float) z29Var.a;
        float f2 = (float) z29Var.b;
        if (width != 0.0f && height != 0.0f && f != 0.0f && f2 != 0.0f) {
            b39Var.b = 0.0f;
            b39Var.c = 0.0f;
            b39Var.d = 1.0f;
            b39Var.e = 1.0f;
            b39Var.a = false;
            float f3 = (width - f) / 2.0f;
            float f4 = (height - f2) / 2.0f;
            float f5 = f / f2;
            float f6 = width / height;
            float f7 = height / f2;
            float f8 = width / f;
            switch (a39.$EnumSwitchMapping$0[scaleType.ordinal()]) {
                case 1:
                    b39Var.b = f3;
                    b39Var.c = f4;
                    break;
                case 2:
                    if (f5 > f6) {
                        b39Var.a = false;
                        b39Var.d = f7;
                        b39Var.e = f7;
                        b39Var.b = (width - (f * f7)) / 2.0f;
                    } else {
                        b39Var.a = true;
                        b39Var.d = f8;
                        b39Var.e = f8;
                        b39Var.c = (height - (f2 * f8)) / 2.0f;
                    }
                    break;
                case 3:
                    if (f < width && f2 < height) {
                        b39Var.b = f3;
                        b39Var.c = f4;
                    } else if (f5 > f6) {
                        b39Var.a = true;
                        b39Var.d = f8;
                        b39Var.e = f8;
                        b39Var.c = (height - (f2 * f8)) / 2.0f;
                    } else {
                        b39Var.a = false;
                        b39Var.d = f7;
                        b39Var.e = f7;
                        b39Var.b = (width - (f * f7)) / 2.0f;
                    }
                    break;
                case 4:
                    if (f5 > f6) {
                        b39Var.a = true;
                        b39Var.d = f8;
                        b39Var.e = f8;
                        b39Var.c = (height - (f2 * f8)) / 2.0f;
                    } else {
                        b39Var.a = false;
                        b39Var.d = f7;
                        b39Var.e = f7;
                        b39Var.b = (width - (f * f7)) / 2.0f;
                    }
                    break;
                case 5:
                    if (f5 > f6) {
                        b39Var.a = true;
                        b39Var.d = f8;
                        b39Var.e = f8;
                    } else {
                        b39Var.a = false;
                        b39Var.d = f7;
                        b39Var.e = f7;
                    }
                    break;
                case 6:
                    if (f5 > f6) {
                        b39Var.a = true;
                        b39Var.d = f8;
                        b39Var.e = f8;
                        b39Var.c = height - (f2 * f8);
                    } else {
                        b39Var.a = false;
                        b39Var.d = f7;
                        b39Var.e = f7;
                        b39Var.b = width - (f * f7);
                    }
                    break;
                case 7:
                    Math.max(f8, f7);
                    b39Var.a = f8 > f7;
                    b39Var.d = f8;
                    b39Var.e = f7;
                    break;
                default:
                    b39Var.a = true;
                    b39Var.d = f8;
                    b39Var.e = f8;
                    break;
            }
        }
        Iterator it = dVar.g.iterator();
        while (true) {
            th = null;
            if (!it.hasNext()) {
                break;
            }
            o29 o29Var = (o29) it.next();
            if (o29Var.a == i12) {
                int i13 = c39.a;
                SoundPool soundPool = dVar.f2432h;
                if (soundPool != null && (num = o29Var.c) != null) {
                    o29Var.d = Integer.valueOf(soundPool.play(num.intValue(), 1.0f, 1.0f, 1, 0, 1.0f));
                }
            }
            if (o29Var.b <= i12) {
                Integer num2 = o29Var.d;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    int i14 = c39.a;
                    SoundPool soundPool2 = dVar.f2432h;
                    if (soundPool2 != null) {
                        soundPool2.stop(iIntValue);
                    }
                }
                o29Var.d = null;
            }
        }
        ad7 ad7Var = (ad7) tv8Var.f;
        ad7Var.getClass();
        if (ad7Var.b != canvas3.getWidth() || ad7Var.c != canvas3.getHeight()) {
            ((HashMap) ad7Var.d).clear();
        }
        ad7Var.b = canvas3.getWidth();
        ad7Var.c = canvas3.getHeight();
        List<i39> list = dVar.f;
        ArrayList arrayList = new ArrayList();
        for (i39 i39Var : list) {
            if (i12 >= 0) {
                List list2 = i39Var.c;
                String str7 = i39Var.a;
                if (i12 >= list2.size() || str7 == null || (!kotlin.text.d.o(str7, ".matte", false) && ((j39) list2.get(i12)).a <= 0.0d)) {
                    f29Var5 = null;
                } else {
                    int i15 = m38Var.b;
                    if (i15 > 0) {
                        int i16 = i15 - 1;
                        Object[] objArr = m38Var.a;
                        obj3 = objArr[i16];
                        objArr[i16] = null;
                        m38Var.b = i15 - 1;
                    } else {
                        obj3 = null;
                    }
                    f29Var5 = (f29) obj3;
                    if (f29Var5 == null) {
                        f29Var5 = new f29();
                        f29Var5.a = null;
                        f29Var5.b = null;
                        f29Var5.c = null;
                    }
                    f29Var5.a = i39Var.b;
                    f29Var5.b = str7;
                    f29Var5.c = (j39) list2.get(i12);
                }
            } else {
                f29Var5 = null;
            }
            if (f29Var5 != null) {
                arrayList.add(f29Var5);
            }
        }
        if (arrayList.size() <= 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        tv8Var.g = null;
        tv8Var.f4235h = null;
        String str8 = ((f29) arrayList.get(0)).b;
        boolean zO = str8 != null ? kotlin.text.d.o(str8, ".matte", false) : false;
        int size5 = arrayList.size();
        int i17 = 0;
        int iSaveLayer = -1;
        int i18 = 0;
        while (i17 < size5) {
            Object obj4 = arrayList.get(i17);
            int i19 = i17 + 1;
            int i20 = i18 + 1;
            if (i18 < 0) {
                Throwable th3 = th;
                cd1.n();
                throw th3;
            }
            f29 f29Var6 = (f29) obj4;
            String str9 = f29Var6.b;
            if (str9 == null) {
                if (((Boolean[]) tv8Var.g) == null) {
                    size3 = arrayList.size();
                    boolArr4 = new Boolean[size3];
                    for (i8 = 0; i8 < size3; i8++) {
                        boolArr4[i8] = Boolean.FALSE;
                    }
                    size4 = arrayList.size();
                    th2 = th;
                    i9 = 0;
                    i10 = 0;
                    while (i10 < size4) {
                        obj2 = arrayList.get(i10);
                        i10++;
                        i11 = i9 + 1;
                        if (i9 >= 0) {
                            cd1.n();
                            throw th2;
                        }
                        int i21 = size4;
                        f29 f29Var7 = (f29) obj2;
                        str4 = f29Var7.b;
                        f29 f29Var8 = f29Var6;
                        if ((str4 != null || !kotlin.text.d.o(str4, ".matte", false)) && (str5 = f29Var7.a) != null && str5.length() > 0 && (f29Var4 = (f29) arrayList.get(i9 - 1)) != null) {
                            str6 = f29Var4.a;
                            if (str6 != null || str6.length() == 0) {
                                boolArr4[i9] = Boolean.TRUE;
                            } else if (!Intrinsics.b(f29Var4.a, f29Var7.a)) {
                                boolArr4[i9] = Boolean.TRUE;
                            }
                        }
                        f29Var6 = f29Var8;
                        i9 = i11;
                        size4 = i21;
                    }
                    f29Var = f29Var6;
                    tv8Var.g = boolArr4;
                } else {
                    f29Var = f29Var6;
                    th2 = th;
                }
                boolArr = (Boolean[]) tv8Var.g;
                if (boolArr != null || (bool2 = boolArr[i18]) == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = bool2.booleanValue();
                }
                if (zBooleanValue) {
                    canvas2 = canvas;
                    iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                } else {
                    canvas2 = canvas;
                }
                tv8Var.a(f29Var, canvas2, i12);
                if (((Boolean[]) tv8Var.f4235h) == null) {
                    size = arrayList.size();
                    boolArr3 = new Boolean[size];
                    for (i3 = 0; i3 < size; i3++) {
                        boolArr3[i3] = Boolean.FALSE;
                    }
                    size2 = arrayList.size();
                    i4 = 0;
                    i5 = 0;
                    while (i5 < size2) {
                        obj = arrayList.get(i5);
                        i6 = i5 + 1;
                        i7 = i4 + 1;
                        if (i4 >= 0) {
                            cd1.n();
                            throw th2;
                        }
                        int i22 = size2;
                        f29 f29Var9 = (f29) obj;
                        str = f29Var9.b;
                        int i23 = size5;
                        if ((str != null || !kotlin.text.d.o(str, ".matte", false)) && (str2 = f29Var9.a) != null && str2.length() > 0) {
                            if (i4 == arrayList.size() - 1) {
                                boolArr3[i4] = Boolean.TRUE;
                            } else {
                                f29Var3 = (f29) arrayList.get(i7);
                                if (f29Var3 != null) {
                                    str3 = f29Var3.a;
                                    if (str3 != null || str3.length() == 0) {
                                        boolArr3[i4] = Boolean.TRUE;
                                    } else if (!Intrinsics.b(f29Var3.a, f29Var9.a)) {
                                        boolArr3[i4] = Boolean.TRUE;
                                    }
                                }
                            }
                        }
                        i4 = i7;
                        i5 = i6;
                        size2 = i22;
                        size5 = i23;
                    }
                    i2 = size5;
                    tv8Var.f4235h = boolArr3;
                } else {
                    i2 = size5;
                }
                boolArr2 = (Boolean[]) tv8Var.f4235h;
                if (boolArr2 != null || (bool = boolArr2[i18]) == null) {
                    zBooleanValue2 = false;
                } else {
                    zBooleanValue2 = bool.booleanValue();
                }
                if (!zBooleanValue2 && (f29Var2 = (f29) linkedHashMap.get(f29Var.a)) != null) {
                    int width2 = canvas2.getWidth();
                    int height2 = canvas2.getHeight();
                    kfaVar.getClass();
                    kfaVar.g = Bitmap.createBitmap(width2, height2, Bitmap.Config.ALPHA_8);
                    tv8Var.a(f29Var2, new Canvas((Bitmap) kfaVar.g), i12);
                    Bitmap bitmap = (Bitmap) kfaVar.g;
                    if (bitmap == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                    Paint paint = (Paint) kfaVar.f;
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                    canvas2.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    if (iSaveLayer != -1) {
                        canvas2.restoreToCount(iSaveLayer);
                    } else {
                        canvas2.restore();
                    }
                }
            } else {
                if (!zO) {
                    tv8Var.a(f29Var6, canvas3, i12);
                } else if (kotlin.text.d.o(str9, ".matte", false)) {
                    linkedHashMap.put(str9, f29Var6);
                } else {
                    if (((Boolean[]) tv8Var.g) == null) {
                        size3 = arrayList.size();
                        boolArr4 = new Boolean[size3];
                        while (i8 < size3) {
                            boolArr4[i8] = Boolean.FALSE;
                        }
                        size4 = arrayList.size();
                        th2 = th;
                        i9 = 0;
                        i10 = 0;
                        while (i10 < size4) {
                            obj2 = arrayList.get(i10);
                            i10++;
                            i11 = i9 + 1;
                            if (i9 >= 0) {
                                cd1.n();
                                throw th2;
                            }
                            int i24 = size4;
                            f29 f29Var10 = (f29) obj2;
                            str4 = f29Var10.b;
                            f29 f29Var11 = f29Var6;
                            if (str4 != null) {
                                str6 = f29Var4.a;
                                if (str6 != null) {
                                    boolArr4[i9] = Boolean.TRUE;
                                } else {
                                    boolArr4[i9] = Boolean.TRUE;
                                }
                            } else {
                                str6 = f29Var4.a;
                                if (str6 != null) {
                                    boolArr4[i9] = Boolean.TRUE;
                                } else {
                                    boolArr4[i9] = Boolean.TRUE;
                                }
                            }
                            f29Var6 = f29Var11;
                            i9 = i11;
                            size4 = i24;
                        }
                        f29Var = f29Var6;
                        tv8Var.g = boolArr4;
                    } else {
                        f29Var = f29Var6;
                        th2 = th;
                    }
                    boolArr = (Boolean[]) tv8Var.g;
                    if (boolArr != null) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        canvas2 = canvas;
                        iSaveLayer = canvas2.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
                    } else {
                        canvas2 = canvas;
                    }
                    tv8Var.a(f29Var, canvas2, i12);
                    if (((Boolean[]) tv8Var.f4235h) == null) {
                        size = arrayList.size();
                        boolArr3 = new Boolean[size];
                        while (i3 < size) {
                            boolArr3[i3] = Boolean.FALSE;
                        }
                        size2 = arrayList.size();
                        i4 = 0;
                        i5 = 0;
                        while (i5 < size2) {
                            obj = arrayList.get(i5);
                            i6 = i5 + 1;
                            i7 = i4 + 1;
                            if (i4 >= 0) {
                                cd1.n();
                                throw th2;
                            }
                            int i25 = size2;
                            f29 f29Var12 = (f29) obj;
                            str = f29Var12.b;
                            int i26 = size5;
                            if (str != null) {
                                if (i4 == arrayList.size() - 1) {
                                    boolArr3[i4] = Boolean.TRUE;
                                } else {
                                    f29Var3 = (f29) arrayList.get(i7);
                                    if (f29Var3 != null) {
                                        str3 = f29Var3.a;
                                        if (str3 != null) {
                                            boolArr3[i4] = Boolean.TRUE;
                                        } else {
                                            boolArr3[i4] = Boolean.TRUE;
                                        }
                                    }
                                }
                            } else if (i4 == arrayList.size() - 1) {
                                boolArr3[i4] = Boolean.TRUE;
                            } else {
                                f29Var3 = (f29) arrayList.get(i7);
                                if (f29Var3 != null) {
                                    str3 = f29Var3.a;
                                    if (str3 != null) {
                                        boolArr3[i4] = Boolean.TRUE;
                                    } else {
                                        boolArr3[i4] = Boolean.TRUE;
                                    }
                                }
                            }
                            i4 = i7;
                            i5 = i6;
                            size2 = i25;
                            size5 = i26;
                        }
                        i2 = size5;
                        tv8Var.f4235h = boolArr3;
                    } else {
                        i2 = size5;
                    }
                    boolArr2 = (Boolean[]) tv8Var.f4235h;
                    if (boolArr2 != null) {
                        zBooleanValue2 = false;
                    } else {
                        zBooleanValue2 = false;
                    }
                    if (!zBooleanValue2) {
                    }
                }
                canvas2 = canvas3;
                th2 = th;
                zO = zO;
                i2 = size5;
            }
            canvas3 = canvas2;
            i17 = i19;
            i18 = i20;
            zO = zO;
            th = th2;
            size5 = i2;
        }
        int size6 = arrayList.size();
        int i27 = 0;
        while (i27 < size6) {
            Object obj5 = arrayList.get(i27);
            i27++;
            f29 f29Var13 = (f29) obj5;
            Object[] objArr2 = m38Var.a;
            int i28 = m38Var.b;
            for (int i29 = 0; i29 < i28; i29++) {
                if (objArr2[i29] == f29Var13) {
                    j2b.h("Already in the pool!");
                    return;
                }
            }
            int i30 = m38Var.b;
            if (i30 < objArr2.length) {
                objArr2[i30] = f29Var13;
                m38Var.b = i30 + 1;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t29(d dVar) {
        this(dVar, new tv8());
        dVar.getClass();
    }
}
