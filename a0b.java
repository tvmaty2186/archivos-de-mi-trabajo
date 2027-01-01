package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.a;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.b;
import com.facebook.soloader.e;
import com.facebook.soloader.u;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a0b implements nza, yo8, o43 {
    public static final a0b c;
    public static final a0b d;
    public static final a0b e;
    public static final a0b f;
    public static final a0b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0b f14h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a0b f15i;
    public static final a0b j;
    public static final a0b k;
    public static final a0b l;
    public final /* synthetic */ int a;
    public int b;

    static {
        int i2 = 0;
        c = new a0b(100, i2);
        d = new a0b(101, i2);
        e = new a0b(300, i2);
        f = new a0b(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, i2);
        g = new a0b(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, i2);
        f14h = new a0b(303, i2);
        f15i = new a0b(TTAdConstant.DEEPLINK_UNAVAILABLE_CODE, i2);
        j = new a0b(TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE, i2);
        k = new a0b(600, i2);
        l = new a0b(DescriptorProtos$Edition.EDITION_LEGACY_VALUE, i2);
    }

    public /* synthetic */ a0b(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // defpackage.o43
    public int a(Context context, String str) {
        return this.b;
    }

    @Override // defpackage.o43
    public int b(Context context, String str, boolean z) {
        return 0;
    }

    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        if (unsatisfiedLinkError instanceof SoLoaderULError) {
            SoLoaderULError soLoaderULError = (SoLoaderULError) unsatisfiedLinkError;
            String soName = soLoaderULError.getSoName();
            String message = soLoaderULError.getMessage();
            if (soName == null) {
                Log.e("SoLoader", "No so name provided in ULE, cannot recover");
                return false;
            }
            if (!(soLoaderULError instanceof SoLoaderDSONotFoundError)) {
                if (message != null && (message.contains("/app/") || message.contains("/mnt/"))) {
                    Log.e("SoLoader", "Reunpacking BackupSoSources due to " + soLoaderULError + ", retrying for specific library " + soName);
                    int length = uVarArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        u uVar = uVarArr[i2];
                        if (uVar instanceof b) {
                            b bVar = (b) uVar;
                            try {
                                Log.e("SoLoader", "Preparing BackupSoSource for the first time BackupSoSource");
                                bVar.d(0);
                                for (u uVar2 : uVarArr) {
                                    if ((uVar2 instanceof e) && !(uVar2 instanceof b)) {
                                        ((e) uVar2).b |= 1;
                                    }
                                }
                                return true;
                            } catch (Exception e2) {
                                Log.e("SoLoader", "Encountered an exception while reunpacking BackupSoSource BackupSoSource for library " + soName + ": ", e2);
                                break;
                            }
                        }
                    }
                }
            } else if ((this.b & 1) != 0) {
                Log.e("SoLoader", "Reunpacking BackupSoSources due to " + soLoaderULError + ", retrying for specific library " + soName);
                try {
                    for (u uVar3 : uVarArr) {
                        if ((uVar3 instanceof b) && ((b) uVar3).j(soName)) {
                            return true;
                        }
                    }
                } catch (IOException e3) {
                    Log.e("SoLoader", "Failed to run recovery for backup so source due to: " + e3);
                    return false;
                }
            }
        }
        return false;
    }

    public int d(int i2, int i3, int i4) {
        return jg8.d((int) (i4 * (Math.min(i2, i3) / this.b)), 1, Math.max(1, i4));
    }

    public void e(String str, String str2) {
        str.getClass();
        int i2 = this.b;
        if (str2 == null) {
            xi3.p("BridgelessReact", "ReactHost{%d}.%s", Integer.valueOf(i2), str);
        } else {
            xi3.p("BridgelessReact", "ReactHost{%d}.%s: %s", Integer.valueOf(i2), str, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d5  */
    @Override // defpackage.nza
    public Object k(a aVar, float f2) {
        int i2;
        int iArgb;
        float f3;
        int iArgb2;
        float f4;
        float f5;
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        int i4 = 0;
        boolean z = aVar.Z() == JsonReader$Token.BEGIN_ARRAY;
        if (z) {
            aVar.d();
        }
        while (aVar.p()) {
            arrayList.add(Float.valueOf((float) aVar.s()));
        }
        int i5 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.b = 2;
        }
        if (z) {
            aVar.k();
        }
        if (this.b == -1) {
            this.b = arrayList.size() / 4;
        }
        int i6 = this.b;
        float[] fArr = new float[i6];
        int[] iArr = new int[i6];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = this.b * 4;
            if (i7 >= i2) {
                break;
            }
            int i10 = i7 / 4;
            double dFloatValue = ((Float) arrayList.get(i7)).floatValue();
            int i11 = i4;
            int i12 = i7 % 4;
            if (i12 != 0) {
                if (i12 == i3) {
                    i8 = (int) (dFloatValue * 255.0d);
                } else if (i12 == 2) {
                    i9 = (int) (dFloatValue * 255.0d);
                } else if (i12 == 3) {
                    iArr[i10] = Color.argb(255, i8, i9, (int) (dFloatValue * 255.0d));
                }
            } else if (i10 > 0) {
                float f6 = (float) dFloatValue;
                if (fArr[i10 - 1] >= f6) {
                    fArr[i10] = f6 + 0.01f;
                } else {
                    fArr[i10] = (float) dFloatValue;
                }
            } else {
                fArr[i10] = (float) dFloatValue;
            }
            i7++;
            i4 = i11;
            i3 = 1;
        }
        int i13 = i4;
        ab4 ab4Var = new ab4(fArr, iArr);
        if (arrayList.size() <= i2) {
            return ab4Var;
        }
        int size = (arrayList.size() - i2) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i14 = i13;
        while (i2 < arrayList.size()) {
            if (i2 % 2 == 0) {
                fArr2[i14] = ((Float) arrayList.get(i2)).floatValue();
            } else {
                fArr3[i14] = ((Float) arrayList.get(i2)).floatValue();
                i14++;
            }
            i2++;
        }
        float[] fArrCopyOf = ab4Var.a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size != 0) {
            int length = fArrCopyOf.length + size;
            float[] fArr4 = new float[length];
            int i15 = i13;
            int i16 = i15;
            int i17 = i16;
            int i18 = i17;
            while (i15 < length) {
                float f7 = i17 < fArrCopyOf.length ? fArrCopyOf[i17] : Float.NaN;
                float f8 = i18 < size ? fArr2[i18] : Float.NaN;
                if (Float.isNaN(f8) || f7 < f8) {
                    fArr4[i15] = f7;
                    i17++;
                } else if (Float.isNaN(f7) || f8 < f7) {
                    fArr4[i15] = f8;
                    i18++;
                } else {
                    fArr4[i15] = f7;
                    i17++;
                    i18++;
                    i16++;
                }
                i15++;
            }
            fArrCopyOf = i16 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i16);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i19 = i13;
        while (i19 < length2) {
            float f9 = fArrCopyOf[i19];
            int iBinarySearch = Arrays.binarySearch(fArr, f9);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f9);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f10 = fArr3[iBinarySearch2];
                if (i6 < i5 || f9 == fArr[i13]) {
                    iArgb = iArr[i13];
                } else {
                    int i20 = 1;
                    while (true) {
                        if (i20 >= i6) {
                            zg0.p("Unreachable code.");
                            return null;
                        }
                        f3 = fArr[i20];
                        if (f3 >= f9 || i20 == i6 - 1) {
                            break;
                        }
                        i20++;
                    }
                    if (i20 != i6 - 1 || f9 < f3) {
                        int i21 = i20 - 1;
                        float f11 = fArr[i21];
                        int iB0 = hw6.b0((f9 - f11) / (f3 - f11), iArr[i21], iArr[i20]);
                        iArgb = Color.argb((int) (f10 * 255.0f), Color.red(iB0), Color.green(iB0), Color.blue(iB0));
                    } else {
                        iArgb = Color.argb((int) (f10 * 255.0f), Color.red(iArr[i20]), Color.green(iArr[i20]), Color.blue(iArr[i20]));
                    }
                }
                iArr2[i19] = iArgb;
            } else {
                int i22 = iArr[iBinarySearch];
                if (size < i5 || f9 <= fArr2[i13]) {
                    iArgb2 = Color.argb((int) (fArr3[i13] * 255.0f), Color.red(i22), Color.green(i22), Color.blue(i22));
                } else {
                    int i23 = 1;
                    while (true) {
                        if (i23 >= size) {
                            zg0.p("Unreachable code.");
                            return null;
                        }
                        f4 = fArr2[i23];
                        if (f4 >= f9 || i23 == size - 1) {
                            break;
                        }
                        i23++;
                    }
                    if (f4 <= f9) {
                        f5 = fArr3[i23];
                    } else {
                        int i24 = i23 - 1;
                        float f12 = fArr2[i24];
                        f5 = fl6.f(fArr3[i24], fArr3[i23], (f9 - f12) / (f4 - f12));
                    }
                    iArgb2 = Color.argb((int) (f5 * 255.0f), Color.red(i22), Color.green(i22), Color.blue(i22));
                }
                iArr2[i19] = iArgb2;
            }
            i19++;
            i5 = 2;
        }
        return new ab4(fArrCopyOf, iArr2);
    }

    public String toString() {
        switch (this.a) {
            case 0:
                int i2 = this.b;
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                return sb.toString();
            case 3:
                return String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.b)}, 1));
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a0b(int i2) {
        this.a = i2;
    }
}
