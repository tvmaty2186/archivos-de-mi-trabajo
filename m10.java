package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.util.Xml;
import android.view.View;
import androidx.compose.animation.core.f;
import coil.memory.MemoryCache$Key;
import com.facebook.soloader.u;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.encoders.proto.Protobuf$IntEncoding;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m10 implements ww8, w4, yo8, iq3, d1b {
    public final /* synthetic */ int a;
    public int b;
    public Object c;

    public m10(Context context, XmlResourceParser xmlResourceParser) {
        this.a = 17;
        this.b = -1;
        this.c = new SparseArray();
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), we8.y);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            mv9 mv9Var = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                mv9Var = new mv9(context, xmlResourceParser);
                                ((SparseArray) this.c).put(mv9Var.a, mv9Var);
                            }
                            break;
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                nv9 nv9Var = new nv9(context, xmlResourceParser);
                                if (mv9Var != null) {
                                    mv9Var.b.add(nv9Var);
                                }
                            }
                            break;
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public static m10 j() {
        m10 m10Var = new m10(0, false);
        m10Var.c = Protobuf$IntEncoding.DEFAULT;
        return m10Var;
    }

    @Override // defpackage.d1b
    public long A(lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return ((long) this.b) * 1000000;
    }

    @Override // defpackage.iq3
    public float b(long j, float f, float f2, float f3) {
        long jE = jg8.e(j / 1000000, 0L, this.b);
        if (jE < 0) {
            return 0.0f;
        }
        if (jE == 0) {
            return f3;
        }
        return (f(jE * 1000000, f, f2, f3) - f((jE - 1) * 1000000, f, f2, f3)) * 1000.0f;
    }

    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        int i2;
        yo8[] yo8VarArr;
        do {
            i2 = this.b;
            yo8VarArr = (yo8[]) this.c;
            if (i2 >= 8) {
                return false;
            }
            this.b = i2 + 1;
        } while (!yo8VarArr[i2].c(unsatisfiedLinkError, uVarArr));
        return true;
    }

    @Override // defpackage.iq3
    public long d(float f, float f2, float f3) {
        return ((long) this.b) * 1000000;
    }

    @Override // defpackage.iq3
    public float f(long j, float f, float f2, float f3) {
        long j2 = j / 1000000;
        int i2 = this.b;
        float fI = ((b53) this.c).i(jg8.c(i2 == 0 ? 1.0f : jg8.e(j2, 0L, i2) / i2, 0.0f, 1.0f));
        ah6 ah6Var = f.a;
        return (f2 * fI) + ((1.0f - fI) * f);
    }

    public l10 h() {
        return new l10(this.b, (Protobuf$IntEncoding) this.c);
    }

    @Override // defpackage.w4
    public boolean i(View view) {
        ((BottomSheetBehavior) this.c).N(this.b);
        return true;
    }

    public void k() {
        this.b = 0;
        Iterator it = ((LinkedHashMap) this.c).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                rn8 rn8Var = (rn8) CollectionsKt.firstOrNull(arrayList);
                if ((rn8Var != null ? (Bitmap) rn8Var.b.get() : null) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    int i4 = i3 - i2;
                    if (((rn8) arrayList.get(i4)).b.get() == null) {
                        arrayList.remove(i4);
                        i2++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // defpackage.d1b
    public lo l(long j, lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return ((ve9) this.c).l(j, loVar, loVar2, loVar3);
    }

    @Override // defpackage.ww8
    public fw8 m(fw8 fw8Var, ih7 ih7Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) fw8Var.get()).compress((Bitmap.CompressFormat) this.c, this.b, byteArrayOutputStream);
        fw8Var.recycle();
        return new ew0(byteArrayOutputStream.toByteArray());
    }

    public void n(InputStream inputStream, OutputStream outputStream) {
        z64 z64Var = (z64) this.c;
        int i2 = this.b;
        byte[] bArr = (byte[]) z64Var.get(i2);
        while (true) {
            try {
                int i3 = inputStream.read(bArr, 0, i2);
                if (i3 == -1) {
                    z64Var.d(bArr);
                    return;
                }
                outputStream.write(bArr, 0, i3);
            } catch (Throwable th) {
                z64Var.d(bArr);
                throw th;
            }
        }
    }

    @Override // defpackage.d1b
    public lo o(long j, lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return ((ve9) this.c).o(j, loVar, loVar2, loVar3);
    }

    public void p(int i2, int i3) {
        int i4 = i3 + i2;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i4) {
            int i5 = i2 * 2;
            if (i4 < i5) {
                i4 = i5;
            }
            this.c = Arrays.copyOf(cArr, i4);
        }
    }

    public boolean q() {
        return ((m23) this.c) != null;
    }

    public int r() {
        int[] iArr = (int[]) this.c;
        int i2 = this.b - 1;
        this.b = i2;
        return iArr[i2];
    }

    public void s(int i2) {
        int i3 = this.b;
        int[] iArr = (int[]) this.c;
        if (i3 >= iArr.length) {
            this.c = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = (int[]) this.c;
        int i4 = this.b;
        this.b = i4 + 1;
        iArr2[i4] = i2;
    }

    public long t(y72 y72Var) {
        gl7 gl7Var = (gl7) this.c;
        int i2 = 0;
        y72Var.peekFully(gl7Var.a, 0, 1, false);
        int i3 = gl7Var.a[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while ((i3 & i4) == 0) {
            i4 >>= 1;
            i5++;
        }
        int i6 = i3 & (~i4);
        y72Var.peekFully(gl7Var.a, 1, i5, false);
        while (i2 < i5) {
            i2++;
            i6 = (gl7Var.a[i2] & 255) + (i6 << 8);
        }
        this.b = i5 + 1 + this.b;
        return i6;
    }

    public String toString() {
        switch (this.a) {
            case 9:
                return new String((char[]) this.c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public long u(z72 z72Var) {
        hl7 hl7Var = (hl7) this.c;
        int i2 = 0;
        z72Var.peekFully(hl7Var.a, 0, 1, false);
        int i3 = hl7Var.a[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while ((i3 & i4) == 0) {
            i4 >>= 1;
            i5++;
        }
        int i6 = i3 & (~i4);
        z72Var.peekFully(hl7Var.a, 1, i5, false);
        while (i2 < i5) {
            i2++;
            i6 = (hl7Var.a[i2] & 255) + (i6 << 8);
        }
        this.b = i5 + 1 + this.b;
        return i6;
    }

    public synchronized boolean v(String str) {
        String[] strArr = (String[]) this.c;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                StringBuilder sb = new StringBuilder("Recording new base apk path: ");
                sb.append(str);
                sb.append("\n");
                w(sb);
                String[] strArr2 = (String[]) this.c;
                int i3 = this.b;
                strArr2[i3 % strArr2.length] = str;
                this.b = i3 + 1;
                return true;
            }
            if (str.equals(strArr[i2])) {
                return false;
            }
            i2++;
        }
    }

    public synchronized void w(StringBuilder sb) {
        try {
            sb.append("Previously recorded ");
            sb.append(this.b);
            sb.append(" base apk paths.");
            if (this.b > 0) {
                sb.append(" Most recent ones:");
            }
            int i2 = 0;
            while (true) {
                String[] strArr = (String[]) this.c;
                if (i2 < strArr.length) {
                    int i3 = (this.b - i2) - 1;
                    if (i3 >= 0) {
                        String str = strArr[i3 % strArr.length];
                        sb.append("\n");
                        sb.append(str);
                        sb.append(" (");
                        sb.append(new File(str).exists() ? "exists" : "does not exist");
                        sb.append(")");
                    }
                    i2++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void x(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map, int i2) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
            Object arrayList = linkedHashMap.get(memoryCache$Key);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(memoryCache$Key, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            rn8 rn8Var = new rn8(iIdentityHashCode, new WeakReference(bitmap), map, i2);
            int size = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList2.add(rn8Var);
                    break;
                }
                rn8 rn8Var2 = (rn8) arrayList2.get(i3);
                if (i2 >= rn8Var2.d) {
                    if (rn8Var2.a != iIdentityHashCode || rn8Var2.b.get() != bitmap) {
                        arrayList2.add(i3, rn8Var);
                        break;
                    } else {
                        arrayList2.set(i3, rn8Var);
                        break;
                    }
                }
                i3++;
            }
            int i4 = this.b;
            this.b = i4 + 1;
            if (i4 >= 10) {
                k();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    public int y(int i2) {
        SparseArray sparseArray = (SparseArray) this.c;
        int i3 = 0;
        if (-1 == i2) {
            mv9 mv9Var = i2 == -1 ? (mv9) sparseArray.valueAt(0) : (mv9) sparseArray.get(-1);
            if (mv9Var != null) {
                ArrayList arrayList = mv9Var.b;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        i3 = -1;
                        break;
                    }
                    if (((nv9) arrayList.get(i3)).a(-1.0f, -1.0f)) {
                        break;
                    }
                    i3++;
                }
                if (-1 != i3) {
                    return i3 == -1 ? mv9Var.c : ((nv9) arrayList.get(i3)).e;
                }
            }
        } else {
            mv9 mv9Var2 = (mv9) sparseArray.get(i2);
            if (mv9Var2 != null) {
                ArrayList arrayList2 = mv9Var2.b;
                while (i3 < arrayList2.size()) {
                    if (((nv9) arrayList2.get(i3)).a(-1.0f, -1.0f)) {
                        return i3 == -1 ? mv9Var2.c : ((nv9) arrayList2.get(i3)).e;
                    }
                    i3++;
                }
                i3 = -1;
                if (i3 == -1) {
                }
            }
        }
        return -1;
    }

    public void z(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        p(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    public /* synthetic */ m10(Object obj, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
    }

    public /* synthetic */ m10(Object[] objArr, int i2, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = objArr;
    }

    public m10(yo8[] yo8VarArr) {
        this.a = 4;
        this.c = yo8VarArr;
        this.b = 0;
    }

    public m10(int i2) {
        this.a = i2;
        switch (i2) {
            case 2:
                this.c = Bitmap.CompressFormat.JPEG;
                this.b = 100;
                break;
            case 8:
                this.c = new int[10];
                break;
            case 12:
                this.b = 255;
                this.c = null;
                break;
            case 14:
                this.c = new LinkedHashMap();
                break;
            case 15:
                this.c = new gl7(8);
                break;
            case 16:
                this.c = new hl7(8);
                break;
            default:
                this.c = new String[5];
                this.b = 0;
                break;
        }
    }

    public m10(z64 z64Var) {
        this.a = 13;
        gf8.h(true);
        this.b = 16384;
        this.c = z64Var;
    }

    public /* synthetic */ m10(int i2, boolean z) {
        this.a = i2;
    }

    public m10(String str) {
        this.a = 5;
        LinkedHashSet linkedHashSet = new LinkedHashSet(t76.b(1));
        oz.M(new String[]{str}, linkedHashSet);
        this.c = linkedHashSet;
    }

    public m10(int i2, b53 b53Var, int i3) {
        this.a = i3;
        b53Var.getClass();
        switch (i3) {
            case 19:
                this.b = i2;
                this.c = new ve9(new m10(i2, b53Var, 6));
                break;
            default:
                this.b = i2;
                this.c = b53Var;
                break;
        }
    }
}
