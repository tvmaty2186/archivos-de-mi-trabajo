package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.util.SparseArray;
import androidx.activity.result.IntentSenderRequest;
import com.facebook.imageutils.BitmapUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yu0 implements ln0, ol0 {
    public static final se7 e = new se7(7);
    public int a;
    public int b;
    public Object c;
    public Object d;

    public yu0(int i2, boolean z) {
        switch (i2) {
            case 7:
                this.b = 1;
                break;
            default:
                this.c = new ArrayList();
                this.d = new ArrayList(64);
                this.a = 0;
                this.b = 4096;
                break;
        }
    }

    public IntentSenderRequest a() {
        return new IntentSenderRequest((IntentSender) this.c, (Intent) this.d, this.a, this.b);
    }

    @Override // defpackage.ol0
    public ml0 b(ei3 ei3Var, long j) {
        long j2;
        long position = ei3Var.getPosition();
        int iMin = (int) Math.min(this.b, ei3Var.getLength() - position);
        hl7 hl7Var = (hl7) this.d;
        hl7Var.x(iMin);
        ei3Var.peekFully(hl7Var.a, 0, iMin);
        int i2 = hl7Var.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = C.TIME_UNSET;
        while (true) {
            if (hl7Var.a() < 188) {
                j2 = C.TIME_UNSET;
                break;
            }
            byte[] bArr = hl7Var.a;
            int i3 = hl7Var.b;
            while (true) {
                if (i3 >= i2) {
                    j2 = C.TIME_UNSET;
                    break;
                }
                byte b = bArr[i3];
                j2 = C.TIME_UNSET;
                if (b == 71) {
                    break;
                }
                i3++;
            }
            int i4 = i3 + 188;
            if (i4 > i2) {
                break;
            }
            long jY = jna.Y(hl7Var, i3, this.a);
            if (jY != j2) {
                long jB = ((tda) this.c).b(jY);
                if (jB > j) {
                    return j5 == j2 ? new ml0(-1, jB, position) : new ml0(0, C.TIME_UNSET, position + j4);
                }
                j5 = jB;
                if (100000 + j5 > j) {
                    return new ml0(0, C.TIME_UNSET, position + ((long) i3));
                }
                j4 = i3;
            }
            hl7Var.A(i4);
            j3 = i4;
        }
        return j5 != j2 ? new ml0(-2, j5, position + j3) : ml0.e;
    }

    @Override // defpackage.ol0
    public void c() {
        hl7 hl7Var = (hl7) this.d;
        byte[] bArr = iya.f;
        hl7Var.getClass();
        hl7Var.y(bArr, bArr.length);
    }

    @Override // defpackage.tw8
    public void d(Object obj) {
        boolean zAdd;
        Bitmap bitmap = (Bitmap) obj;
        ((j8c) this.c).getClass();
        bitmap.getClass();
        int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
        if (sizeInBytes <= this.a) {
            ((z28) this.d).getClass();
            j8c j8cVar = (j8c) this.c;
            j8cVar.getClass();
            bitmap.getClass();
            if (j8c.u(bitmap)) {
                synchronized (j8cVar) {
                    zAdd = ((HashSet) j8cVar.a).add(bitmap);
                }
                if (zAdd) {
                    mna mnaVar = (mna) j8cVar.b;
                    int sizeInBytes2 = BitmapUtil.getSizeInBytes(bitmap);
                    synchronized (mnaVar) {
                        try {
                            vs0 vs0Var = (vs0) ((SparseArray) mnaVar.c).get(sizeInBytes2);
                            if (vs0Var == null) {
                                LinkedList linkedList = new LinkedList();
                                vs0Var = new vs0();
                                vs0Var.a = null;
                                vs0Var.b = sizeInBytes2;
                                vs0Var.c = linkedList;
                                vs0Var.d = null;
                                ((SparseArray) mnaVar.c).put(sizeInBytes2, vs0Var);
                            }
                            vs0Var.c.addLast(bitmap);
                            if (((vs0) mnaVar.b) != vs0Var) {
                                mnaVar.E(vs0Var);
                                vs0 vs0Var2 = (vs0) mnaVar.b;
                                if (vs0Var2 == null) {
                                    mnaVar.b = vs0Var;
                                    mnaVar.d = vs0Var;
                                } else {
                                    vs0Var.d = vs0Var2;
                                    vs0Var2.a = vs0Var;
                                    mnaVar.b = vs0Var;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            synchronized (this) {
                this.b += sizeInBytes;
            }
        }
    }

    public synchronized byte[] e(int i2) {
        int i3 = 0;
        while (true) {
            if (i3 >= ((ArrayList) this.d).size()) {
                return new byte[i2];
            }
            byte[] bArr = (byte[]) ((ArrayList) this.d).get(i3);
            if (bArr.length >= i2) {
                this.a -= bArr.length;
                ((ArrayList) this.d).remove(i3);
                ((ArrayList) this.c).remove(bArr);
                return bArr;
            }
            i3++;
        }
    }

    public void f(int i2, int i3, int i4, int i5) {
        int i6 = this.b;
        if (i2 < 0) {
            int i7 = this.a;
            i2 += i7;
            i3 += 4 - ((i7 + 4) % 8);
        }
        if (i3 < 0) {
            i3 += i6;
            i2 += 4 - ((i6 + 4) % 8);
        }
        ((byte[]) this.d)[(i2 * i6) + i3] = (byte) ((((String) this.c).charAt(i4) & (1 << (8 - i5))) == 0 ? 0 : 1);
    }

    public synchronized void g(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.b) {
                ((ArrayList) this.c).add(bArr);
                int iBinarySearch = Collections.binarySearch((ArrayList) this.d, bArr, e);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                ((ArrayList) this.d).add(iBinarySearch, bArr);
                this.a += bArr.length;
                synchronized (this) {
                    while (this.a > this.b) {
                        byte[] bArr2 = (byte[]) ((ArrayList) this.c).remove(0);
                        ((ArrayList) this.d).remove(bArr2);
                        this.a -= bArr2.length;
                    }
                }
            }
        }
    }

    @Override // defpackage.w28
    public Object get(int i2) {
        synchronized (this) {
            try {
                if (this.b > 0) {
                    j();
                }
                Bitmap bitmapN = ((j8c) this.c).n(i2);
                if (bitmapN == null) {
                    ((z28) this.d).getClass();
                    return Bitmap.createBitmap(1, i2, Bitmap.Config.ALPHA_8);
                }
                ((j8c) this.c).getClass();
                this.b -= BitmapUtil.getSizeInBytes(bitmapN);
                ((z28) this.d).getClass();
                return bitmapN;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(Intent intent) {
        this.d = intent;
    }

    public void i(int i2, int i3) {
        this.b = i2;
        this.a = i3;
    }

    public synchronized void j() {
        Bitmap bitmap;
        while (this.b > 0 && (bitmap = (Bitmap) ((j8c) this.c).y()) != null) {
            ((j8c) this.c).getClass();
            this.b -= BitmapUtil.getSizeInBytes(bitmap);
            ((z28) this.d).getClass();
        }
    }

    public void k(int i2, int i3, int i4) {
        int i5 = i2 - 2;
        int i6 = i3 - 2;
        f(i5, i6, i4, 1);
        int i7 = i3 - 1;
        f(i5, i7, i4, 2);
        int i8 = i2 - 1;
        f(i8, i6, i4, 3);
        f(i8, i7, i4, 4);
        f(i8, i3, i4, 5);
        f(i2, i6, i4, 6);
        f(i2, i7, i4, 7);
        f(i2, i3, i4, 8);
    }

    public yu0(IntentSender intentSender) {
        intentSender.getClass();
        this.c = intentSender;
    }

    public yu0(int i2, ArrayList arrayList, int i3, cn4 cn4Var) {
        this.a = i2;
        this.c = arrayList;
        this.b = i3;
        this.d = cn4Var;
    }
}
