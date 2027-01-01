package defpackage;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.w;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import com.facebook.common.file.FileUtils$FileDeleteException;
import com.facebook.common.file.FileUtils$RenameException;
import com.google.android.exoplayer2.ParserException;
import com.google.android.flexbox.FlexItem;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.paylib.iap.b;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.internal.WriteMode;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class n39 {
    public static final se7 a = new se7(13);
    public static final String[] b = {"sms", "tel", "inlineVideo", "calendar", "storePicture"};
    public static final int[] c = {R.attr.interpolator, R.attr.duration, R.attr.startDelay, R.attr.matchOrder};
    public static final int[] d = {R.attr.resizeClip};
    public static final int[] e = {R.attr.transitionVisibilityMode};
    public static final int[] f = {R.attr.fadingMode};
    public static final int[] g = {R.attr.reparent, R.attr.reparentWithOverlay};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f3698h = {R.attr.slideEdge};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3699i = {R.attr.transitionOrdering};
    public static final int[] j = {R.attr.minimumHorizontalAngle, R.attr.minimumVerticalAngle, R.attr.maximumAngle};
    public static final int[] k = {R.attr.patternPathData};

    public static baa A(int i2, gl7 gl7Var, String str) {
        int iG = gl7Var.g();
        if (gl7Var.g() == 1684108385) {
            gl7Var.G(8);
            return new baa(str, null, ImmutableList.of(gl7Var.p(iG - 16)));
        }
        te6.J0("Failed to parse text attribute: ".concat(p10.d(i2)));
        return null;
    }

    public static void B(File file, File file2) throws FileUtils$RenameException {
        Throwable fileUtils$FileDeleteException;
        file.getClass();
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        if (file2.exists()) {
            fileUtils$FileDeleteException = new FileUtils$FileDeleteException(file2.getAbsolutePath());
        } else if (file.getParentFile().exists()) {
            fileUtils$FileDeleteException = !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null;
        } else {
            final String absolutePath = file.getAbsolutePath();
            fileUtils$FileDeleteException = new FileNotFoundException(absolutePath) { // from class: com.facebook.common.file.FileUtils$ParentDirNotFoundException
            };
        }
        throw new FileUtils$RenameException("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath(), fileUtils$FileDeleteException);
    }

    public static Object[] C(int i2, Object[] objArr) {
        if (objArr.length < i2) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        }
        if (objArr.length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }

    public static Float D(vq5 vq5Var, float f2) {
        if (vq5Var == null) {
            return null;
        }
        int i2 = ae1.$EnumSwitchMapping$0[vq5Var.b.ordinal()];
        if (i2 == 1) {
            return Float.valueOf(jr0.U(vq5Var.a(0.0f)) / f2);
        }
        if (i2 == 2) {
            return Float.valueOf(vq5Var.a(1.0f));
        }
        l2c.g();
        return null;
    }

    public static final void F(int i2, long j2, byte[] bArr) {
        int i3 = 7;
        while (-1 < i3) {
            bArr[i2] = (byte) (j2 >> (i3 << 3));
            i3--;
            i2++;
        }
    }

    public static final void G(BookCoverView bookCoverView, LibraryBookBean libraryBookBean, boolean z) {
        String strP;
        String strP2;
        bookCoverView.getClass();
        libraryBookBean.getClass();
        if (libraryBookBean.getDisplay_type() == 2) {
            int iMax = Math.max((int) Math.ceil(((double) libraryBookBean.getRead_sec()) / 60.0d), 1);
            int iMax2 = Math.max((int) Math.ceil(((double) libraryBookBean.getDuration()) / 60.0d), 1);
            strP = ji1.p(com.newleaf.app.android.victor.R.string.d_min, Integer.valueOf(iMax));
            strP.getClass();
            strP2 = ji1.p(com.newleaf.app.android.victor.R.string.d_min, Integer.valueOf(iMax2));
            strP2.getClass();
        } else {
            strP = ji1.p(com.newleaf.app.android.victor.R.string.ep_d, Integer.valueOf(libraryBookBean.getRead_episode()));
            strP.getClass();
            strP2 = ji1.p(com.newleaf.app.android.victor.R.string.ep_d, Integer.valueOf(libraryBookBean.getChapter_count()));
            strP2.getClass();
        }
        float read_progress = libraryBookBean.getRead_progress() / 100.0f;
        if (z && read_progress < 0.03f) {
            read_progress = 0.03f;
        }
        bookCoverView.y(strP, strP2, read_progress, z);
    }

    public static void H(w wVar, String str, String str2, String str3, TagBean tagBean, sp4 sp4Var, int i2, Integer num, Function0 function0) {
        wVar.getClass();
        str.getClass();
        tagBean.getClass();
        if (sp4Var == null || wVar.J || wVar.N()) {
            function0.invoke();
            return;
        }
        SameTagDialog sameTagDialog = new SameTagDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("tagBean", tagBean);
        bundle.putString("_pre_page_name", str);
        bundle.putString("curPageName", str3);
        bundle.putString("_scene_name", str2);
        bundle.putInt("enterType", i2);
        bundle.putSerializable("playletEntity", (Serializable) sp4Var);
        if (num != null) {
            bundle.putInt("book_type", num.intValue());
        }
        sameTagDialog.setArguments(bundle);
        sameTagDialog.m = function0;
        try {
            sameTagDialog.show(wVar, "SameTagDialog");
        } catch (IllegalStateException e2) {
            function0.invoke();
            e2.printStackTrace();
        }
    }

    public static dw5 I(int i2, ei3 ei3Var, hl7 hl7Var) throws ParserException {
        dw5 dw5VarC = dw5.c(ei3Var, hl7Var);
        while (true) {
            int i3 = dw5VarC.a;
            if (i3 == i2) {
                return dw5VarC;
            }
            hw6.u0();
            long j2 = dw5VarC.b + 8;
            if (j2 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + i3);
            }
            ei3Var.skipFully((int) j2);
            dw5VarC = dw5.c(ei3Var, hl7Var);
        }
    }

    public static final void J(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void K(String str) {
        throw new IllegalStateException(str);
    }

    public static final void L(int i2, String str, String str2) {
        StringBuilder sbL = v10.l(i2, "Expected ", str2, " at index ", ", but was '");
        sbL.append(str.charAt(i2));
        sbL.append('\'');
        throw new IllegalArgumentException(sbL.toString());
    }

    public static int M(Activity activity, int i2) {
        return (int) ((i2 * activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int N(Activity activity) {
        return M(activity, activity.getResources().getConfiguration().screenHeightDp);
    }

    public static e29 a(JSONObject jSONObject) {
        try {
            l1b l1bVarI = bxb.I(jSONObject.getString("ver"));
            if (l1bVarI != null) {
                return new e29(l1bVarI, jSONObject.getInt("scn"), jSONObject.getLong("fst"), jSONObject.getLong("lst"), jSONObject.getLong("csd"), jSONObject.getLong("lsd"));
            }
            throw new IllegalArgumentException("Required value was null.");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int b(Double d2) {
        if (d2 == null) {
            return 0;
        }
        try {
            return new BigDecimal(String.valueOf(d2.doubleValue())).multiply(new BigDecimal(100)).setScale(0, 1).intValue();
        } catch (Exception e2) {
            int iDoubleValue = (int) (d2.doubleValue() * 100.0d);
            e2.printStackTrace();
            return iDoubleValue;
        }
    }

    public static on2 c(lu0 lu0Var, boolean z) {
        int[] iArr;
        int[] iArr2;
        int i2;
        rn2 rn2Var;
        int i3;
        qn2 qn2Var;
        nn2 nn2Var;
        int i4;
        rn2 rn2Var2;
        rn2 rn2Var3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iH = lu0Var.H();
        int iG = lu0Var.G();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        qn2 qn2Var2 = new qn2();
        int i12 = 0;
        qn2Var2.a = 0;
        qn2Var2.b = iH;
        qn2Var2.c = 0;
        qn2Var2.d = iG;
        arrayList2.add(qn2Var2);
        int i13 = iH + iG;
        int i14 = 1;
        int i15 = (((i13 + 1) / 2) * 2) + 1;
        int[] iArr3 = new int[i15];
        int i16 = i15 / 2;
        int[] iArr4 = new int[i15];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            qn2 qn2Var3 = (qn2) arrayList2.remove(arrayList2.size() - i14);
            if (qn2Var3.b() >= i14 && qn2Var3.a() >= i14) {
                int iA = ((qn2Var3.a() + qn2Var3.b()) + i14) / 2;
                int i17 = i14 + i16;
                iArr3[i17] = qn2Var3.a;
                iArr4[i17] = qn2Var3.b;
                int i18 = i12;
                while (true) {
                    if (i18 >= iA) {
                        iArr = iArr4;
                        iArr2 = iArr3;
                        i2 = i16;
                        rn2Var = null;
                        break;
                    }
                    int i19 = Math.abs(qn2Var3.b() - qn2Var3.a()) % 2 == i14 ? i14 : i12;
                    int iB = qn2Var3.b() - qn2Var3.a();
                    int i20 = -i18;
                    int i21 = i20;
                    while (true) {
                        if (i21 > i18) {
                            iArr = iArr4;
                            iArr2 = iArr3;
                            i4 = i12;
                            i2 = i16;
                            rn2Var2 = null;
                            break;
                        }
                        if (i21 == i20 || (i21 != i18 && iArr3[i21 + 1 + i16] > iArr3[(i21 - 1) + i16])) {
                            i9 = iArr3[i21 + 1 + i16];
                            i10 = i9;
                        } else {
                            i9 = iArr3[(i21 - 1) + i16];
                            i10 = i9 + 1;
                        }
                        iArr = iArr4;
                        int i22 = ((i10 - qn2Var3.a) + qn2Var3.c) - i21;
                        if (i18 != 0 && i10 == i9) {
                            i22--;
                        }
                        iArr2 = iArr3;
                        int i23 = i10;
                        int i24 = i22;
                        i2 = i16;
                        while (i23 < qn2Var3.b && i24 < qn2Var3.d && lu0Var.g(i23, i24)) {
                            i23++;
                            i24++;
                        }
                        iArr2[i21 + i2] = i23;
                        if (i19 != 0) {
                            int i25 = iB - i21;
                            i11 = i21;
                            if (i25 >= i20 + 1 && i25 <= i18 - 1 && iArr[i25 + i2] <= i23) {
                                rn2Var2 = new rn2();
                                rn2Var2.a = i9;
                                rn2Var2.b = i22;
                                rn2Var2.c = i23;
                                rn2Var2.d = i24;
                                i4 = 0;
                                rn2Var2.e = false;
                                break;
                            }
                        } else {
                            i11 = i21;
                        }
                        i21 = i11 + 2;
                        i12 = 0;
                        iArr4 = iArr;
                        iArr3 = iArr2;
                        i16 = i2;
                    }
                    if (rn2Var2 != null) {
                        rn2Var = rn2Var2;
                        break;
                    }
                    int i26 = (qn2Var3.b() - qn2Var3.a()) % 2 == 0 ? 1 : i4;
                    int iB2 = qn2Var3.b() - qn2Var3.a();
                    int i27 = i20;
                    while (true) {
                        if (i27 > i18) {
                            rn2Var3 = null;
                            break;
                        }
                        if (i27 == i20 || (i27 != i18 && iArr[i27 + 1 + i2] < iArr[(i27 - 1) + i2])) {
                            i5 = iArr[i27 + 1 + i2];
                            i6 = i5;
                        } else {
                            i5 = iArr[(i27 - 1) + i2];
                            i6 = i5 - 1;
                        }
                        int i28 = qn2Var3.d - ((qn2Var3.b - i6) - i27);
                        int i29 = (i18 == 0 || i6 != i5) ? i28 : i28 + 1;
                        while (true) {
                            if (i6 > qn2Var3.a && i28 > qn2Var3.c) {
                                i7 = i26;
                                if (!lu0Var.g(i6 - 1, i28 - 1)) {
                                    break;
                                }
                                i6--;
                                i28--;
                                i26 = i7;
                            } else {
                                i7 = i26;
                                break;
                            }
                        }
                        iArr[i27 + i2] = i6;
                        if (i7 != 0 && (i8 = iB2 - i27) >= i20 && i8 <= i18 && iArr2[i8 + i2] >= i6) {
                            rn2Var3 = new rn2();
                            rn2Var3.a = i6;
                            rn2Var3.b = i28;
                            rn2Var3.c = i5;
                            rn2Var3.d = i29;
                            rn2Var3.e = true;
                            break;
                        }
                        i27 += 2;
                        i26 = i7;
                    }
                    if (rn2Var3 != null) {
                        rn2Var = rn2Var3;
                        break;
                    }
                    i18++;
                    iArr4 = iArr;
                    iArr3 = iArr2;
                    i16 = i2;
                    i14 = 1;
                    i12 = 0;
                }
            } else {
                iArr = iArr4;
                iArr2 = iArr3;
                i2 = i16;
                rn2Var = null;
                break;
            }
            if (rn2Var != null) {
                if (rn2Var.a() > 0) {
                    int i30 = rn2Var.d;
                    int i31 = rn2Var.b;
                    int i32 = i30 - i31;
                    int i33 = rn2Var.c;
                    int i34 = rn2Var.a;
                    int i35 = i33 - i34;
                    if (i32 == i35) {
                        nn2Var = new nn2(i34, i31, i35);
                    } else if (rn2Var.e) {
                        nn2Var = new nn2(i34, i31, rn2Var.a());
                    } else {
                        nn2Var = i32 > i35 ? new nn2(i34, i31 + 1, rn2Var.a()) : new nn2(i34 + 1, i31, rn2Var.a());
                    }
                    arrayList.add(nn2Var);
                }
                if (arrayList3.isEmpty()) {
                    qn2Var = new qn2();
                    i3 = 1;
                } else {
                    i3 = 1;
                    qn2Var = (qn2) arrayList3.remove(arrayList3.size() - 1);
                }
                qn2Var.a = qn2Var3.a;
                qn2Var.c = qn2Var3.c;
                qn2Var.b = rn2Var.a;
                qn2Var.d = rn2Var.b;
                arrayList2.add(qn2Var);
                qn2Var3.b = qn2Var3.b;
                qn2Var3.d = qn2Var3.d;
                qn2Var3.a = rn2Var.c;
                qn2Var3.c = rn2Var.d;
                arrayList2.add(qn2Var3);
            } else {
                i3 = 1;
                arrayList3.add(qn2Var3);
            }
            iArr4 = iArr;
            i14 = i3;
            iArr3 = iArr2;
            i16 = i2;
            i12 = 0;
        }
        int[] iArr5 = iArr4;
        Collections.sort(arrayList, a);
        return new on2(lu0Var, arrayList, iArr3, iArr5, z);
    }

    public static boolean d(ei3 ei3Var) {
        hl7 hl7Var = new hl7(8);
        int i2 = dw5.c(ei3Var, hl7Var).a;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        ei3Var.peekFully(hl7Var.a, 0, 4);
        hl7Var.A(0);
        int iD = hl7Var.d();
        if (iD == 1463899717) {
            return true;
        }
        hw6.W("WavHeaderReader", "Unsupported form type: " + iD);
        return false;
    }

    public static void e(b22 b22Var) {
        if (b22Var != null) {
            try {
                b22Var.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (defpackage.yzb.i(r9, r1, kotlin.jvm.internal.Intrinsics.b(r7, r2) ? r0.getWidth() : defpackage.i.e(r7.a, r8), kotlin.jvm.internal.Intrinsics.b(r7, r2) ? r0.getHeight() : defpackage.i.e(r7.b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap f(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, defpackage.jm9 r7, coil.size.Scale r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n39.f(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, jm9, coil.size.Scale, boolean):android.graphics.Bitmap");
    }

    public static float[] g(float[] fArr, int i2) {
        if (i2 < 0) {
            gx8.c();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    public static xm7[] h(String str) {
        int i2;
        float[] fArrG;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') <= 0) {
                        if (cCharAt != 'e' && cCharAt != 'E') {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i5++;
            }
            String strTrim = str.substring(i4, i5).trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(i3) == 'z' || strTrim.charAt(i3) == 'Z') {
                    fArrG = new float[i3];
                } else {
                    try {
                        float[] fArr = new float[strTrim.length()];
                        int length = strTrim.length();
                        int i6 = i3;
                        int i7 = 1;
                        while (i7 < length) {
                            int i8 = i3;
                            int i9 = i8;
                            int i10 = i9;
                            int i11 = i10;
                            for (int i12 = i7; i12 < strTrim.length(); i12++) {
                                char cCharAt2 = strTrim.charAt(i12);
                                if (cCharAt2 == ' ') {
                                    i8 = 0;
                                    i10 = 1;
                                } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                    switch (cCharAt2) {
                                        case ',':
                                            i8 = 0;
                                            i10 = 1;
                                            break;
                                        case '-':
                                            if (i12 == i7 || i8 != 0) {
                                                i8 = 0;
                                            } else {
                                                i8 = 0;
                                                i10 = 1;
                                                i11 = 1;
                                            }
                                            break;
                                        case '.':
                                            if (i9 == 0) {
                                                i8 = 0;
                                                i9 = 1;
                                            } else {
                                                i8 = 0;
                                                i10 = 1;
                                                i11 = 1;
                                            }
                                            break;
                                        default:
                                            i8 = 0;
                                            break;
                                    }
                                } else {
                                    i8 = 1;
                                }
                                if (i10 != 0) {
                                    if (i7 < i12) {
                                        fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                        i6++;
                                    }
                                    if (i11 != 0) {
                                        i7 = i12;
                                    } else {
                                        i7 = i12 + 1;
                                    }
                                    i3 = 0;
                                }
                            }
                            if (i7 < i12) {
                                fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                i6++;
                            }
                            if (i11 != 0) {
                                i7 = i12;
                            } else {
                                i7 = i12 + 1;
                            }
                            i3 = 0;
                        }
                        fArrG = g(fArr, i6);
                        i3 = 0;
                    } catch (NumberFormatException e2) {
                        x7c.o(yz0.h("error in parsing \"", strTrim, "\""), e2);
                        return null;
                    }
                }
                arrayList.add(new xm7(strTrim.charAt(i3), fArrG));
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i2 = 0;
        } else {
            i2 = 0;
            arrayList.add(new xm7(str.charAt(i4), new float[0]));
        }
        return (xm7[]) arrayList.toArray(new xm7[i2]);
    }

    public static final void i(fj5 fj5Var, m10 m10Var, KSerializer kSerializer, Object obj) {
        kSerializer.getClass();
        WriteMode writeMode = WriteMode.OBJ;
        uj5[] uj5VarArr = new uj5[WriteMode.getEntries().size()];
        writeMode.getClass();
        new my9(fj5Var.a.e ? new hl1(m10Var, fj5Var) : new eg0(m10Var), fj5Var, writeMode, uj5VarArr).w(kSerializer, obj);
    }

    public static void j(Bundle bundle, String str) {
        if (bundle.containsKey(str)) {
            return;
        }
        zg0.p("Bundle must contain ".concat(str));
    }

    public static ga6 k(uj6 uj6Var, String str) {
        int i2 = 0;
        while (true) {
            tj6[] tj6VarArr = uj6Var.a;
            if (i2 >= tj6VarArr.length) {
                return null;
            }
            tj6 tj6Var = tj6VarArr[i2];
            if (tj6Var instanceof ga6) {
                ga6 ga6Var = (ga6) tj6Var;
                if (ga6Var.a.equals(str)) {
                    return ga6Var;
                }
            }
            i2++;
        }
    }

    public static final void l(long j2, byte[] bArr, int i2, int i3, int i4) {
        int i5 = 7 - i3;
        int i6 = 8 - i4;
        if (i6 > i5) {
            return;
        }
        while (true) {
            int i7 = vi4.a[(int) ((j2 >> (i5 << 3)) & 255)];
            int i8 = i2 + 1;
            bArr[i2] = (byte) (i7 >> 8);
            i2 += 2;
            bArr[i8] = (byte) i7;
            if (i5 == i6) {
                return;
            } else {
                i5--;
            }
        }
    }

    public static pl9 m(HallBookBean hallBookBean) {
        HallBannerInfo hallPic;
        hallBookBean.getClass();
        if (hallBookBean.getItem_type() != 4 || (hallPic = hallBookBean.getHallPic()) == null) {
            return null;
        }
        String pic = hallPic.getPic();
        int jump_type = hallPic.getJump_type();
        int app_page = hallPic.getApp_page();
        BannerJumpParam jump_param = hallPic.getJump_param();
        return new pl9(pic, jump_type, app_page, jump_param != null ? BannerJumpParam.copy$default(jump_param, 0, null, null, null, null, null, null, 0L, 0L, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, 4194303, null) : null);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0135 A[PHI: r4
      0x0135: PHI (r4v3 int) = (r4v2 int), (r4v2 int), (r4v2 int), (r4v2 int), (r4v2 int), (r4v2 int), (r4v2 int), (r4v6 int) binds: [B:43:0x00d2, B:46:0x00d7, B:49:0x00f6, B:50:0x00f8, B:51:0x00fa, B:62:0x0151, B:59:0x0142, B:55:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    public static ArrayList n(ArrayList arrayList, float f2) {
        int i2;
        int i3;
        int i4;
        v78[] v78VarArr;
        int i5;
        int size = arrayList.size();
        v78[] v78VarArr2 = new v78[size];
        for (int i6 = 0; i6 < size; i6++) {
            v78VarArr2[i6] = new v78(null, null);
        }
        Float fD = D(((zd1) arrayList.get(0)).b, f2);
        float f3 = 0.0f;
        float fFloatValue = fD != null ? fD.floatValue() : 0.0f;
        int size2 = arrayList.size();
        int i7 = 0;
        boolean z = false;
        while (true) {
            i2 = 1;
            if (i7 >= size2) {
                break;
            }
            zd1 zd1Var = (zd1) arrayList.get(i7);
            Float fD2 = D(zd1Var.b, f2);
            if (fD2 == null) {
                fD2 = i7 == 0 ? Float.valueOf(0.0f) : i7 == arrayList.size() - 1 ? Float.valueOf(1.0f) : null;
            }
            if (fD2 != null) {
                fFloatValue = Math.max(fD2.floatValue(), fFloatValue);
                v78VarArr2[i7] = new v78(zd1Var.a, Float.valueOf(fFloatValue));
            } else {
                z = true;
            }
            i7++;
        }
        if (z) {
            int i8 = 0;
            for (int i9 = 1; i9 < size; i9++) {
                Float f4 = v78VarArr2[i9].b;
                Float f5 = v78VarArr2[i8].b;
                int i10 = i9 - i8;
                int i11 = i10 - 1;
                if (f4 != null && f5 != null && i11 > 0) {
                    float fFloatValue2 = (f4.floatValue() - f5.floatValue()) / i10;
                    if (1 <= i11) {
                        int i12 = 1;
                        while (true) {
                            int i13 = i8 + i12;
                            v78VarArr2[i13] = new v78(((zd1) arrayList.get(i13)).a, Float.valueOf((i12 * fFloatValue2) + f5.floatValue()));
                            if (i12 == i11) {
                                break;
                            }
                            i12++;
                        }
                    }
                    i8 = i9;
                }
            }
        }
        ArrayList arrayListO = oz.O(v78VarArr2);
        int i14 = size - 1;
        int i15 = 1;
        int i16 = 0;
        while (i15 < i14) {
            if (v78VarArr2[i15].a == null && (i5 = i15 + i16) >= i2) {
                int i17 = i5 - 1;
                Float f6 = ((v78) arrayListO.get(i17)).b;
                int i18 = i5 + 1;
                Float f7 = ((v78) arrayListO.get(i18)).b;
                Float f8 = ((v78) arrayListO.get(i5)).b;
                if (f6 == null || f7 == null || f8 == null) {
                    i3 = i15;
                    i4 = i14;
                    v78VarArr = v78VarArr2;
                } else {
                    float fFloatValue3 = f8.floatValue() - f6.floatValue();
                    float fFloatValue4 = f7.floatValue() - f8.floatValue();
                    float fFloatValue5 = f7.floatValue() - f6.floatValue();
                    Integer num = ((v78) arrayListO.get(i17)).a;
                    Integer num2 = ((v78) arrayListO.get(i18)).a;
                    if (tv.o(fFloatValue3, fFloatValue4)) {
                        arrayListO.remove(i5);
                        i16--;
                    } else if (tv.o(fFloatValue3, f3)) {
                        ((v78) arrayListO.get(i5)).a = num2;
                    } else if (tv.o(fFloatValue4, f3)) {
                        ((v78) arrayListO.get(i5)).a = num;
                    } else {
                        ArrayList arrayList2 = new ArrayList(9);
                        if (fFloatValue3 > fFloatValue4) {
                            int i19 = 0;
                            for (int i20 = 7; i19 < i20; i20 = 7) {
                                arrayList2.add(new v78(null, Float.valueOf((((i19 + 7.0f) / 13.0f) * fFloatValue3) + f6.floatValue())));
                                i19++;
                                i15 = i15;
                                i14 = i14;
                            }
                            i3 = i15;
                            i4 = i14;
                            arrayList2.add(new v78(null, Float.valueOf((0.33333334f * fFloatValue4) + f8.floatValue())));
                            arrayList2.add(new v78(null, Float.valueOf((fFloatValue4 * 0.6666667f) + f8.floatValue())));
                        } else {
                            i3 = i15;
                            i4 = i14;
                            arrayList2.add(new v78(null, Float.valueOf((0.33333334f * fFloatValue3) + f6.floatValue())));
                            arrayList2.add(new v78(null, Float.valueOf((0.6666667f * fFloatValue3) + f6.floatValue())));
                            for (int i21 = 0; i21 < 7; i21++) {
                                arrayList2.add(new v78(null, Float.valueOf(((i21 / 13.0f) * fFloatValue4) + f8.floatValue())));
                            }
                        }
                        double dLog = Math.log(0.5d) / ((double) ((float) Math.log(fFloatValue3 / fFloatValue5)));
                        Iterator it = arrayList2.iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            Object next = it.next();
                            next.getClass();
                            v78 v78Var = (v78) next;
                            Float f9 = v78Var.b;
                            if (f9 != null) {
                                v78[] v78VarArr3 = v78VarArr2;
                                float fPow = (float) Math.pow((f9.floatValue() - f6.floatValue()) / fFloatValue5, dLog);
                                if (Math.abs(fPow) <= Float.MAX_VALUE && !Float.isNaN(fPow) && num != null) {
                                    int iIntValue = num.intValue();
                                    if (num2 != null) {
                                        v78Var.a = Integer.valueOf(ce1.b(fPow, iIntValue, num2.intValue()));
                                    }
                                }
                                v78VarArr2 = v78VarArr3;
                            }
                        }
                        v78VarArr = v78VarArr2;
                        arrayListO.remove(i5);
                        arrayListO.addAll(i5, arrayList2);
                        i16 += 8;
                    }
                    i3 = i15;
                    i4 = i14;
                    v78VarArr = v78VarArr2;
                }
            } else {
                i3 = i15;
                i4 = i14;
                v78VarArr = v78VarArr2;
            }
            i15 = i3 + 1;
            v78VarArr2 = v78VarArr;
            i14 = i4;
            f3 = 0.0f;
            i2 = 1;
        }
        return arrayListO;
    }

    public static g o() {
        return (g) g.u.getValue();
    }

    public static b p() {
        return na4.a;
    }

    public static void q() {
        p06 p06Var = p06.d;
    }

    public static boolean r(int i2) {
        return i2 == 301 || i2 == 302 || i2 == 303 || i2 == 300 || i2 == 307 || i2 == 308;
    }

    public static boolean s(String str) {
        str.getClass();
        return au0.d.matches(str);
    }

    public static void t(File file) throws FileUtils$CreateDirectoryException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                throw new FileUtils$CreateDirectoryException(file.getAbsolutePath(), new FileUtils$FileDeleteException(file.getAbsolutePath()));
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new FileUtils$CreateDirectoryException(file.getAbsolutePath());
        }
    }

    public static String u(String str, String str2) {
        str.getClass();
        str2.getClass();
        Regex regex = au0.d;
        return (regex.matches(str) && regex.matches(str2)) ? do3.j("rn_", str, "_", str2) : "";
    }

    public static sp v(gl7 gl7Var) {
        String str;
        int iG = gl7Var.g();
        if (gl7Var.g() != 1684108385) {
            te6.J0("Failed to parse cover art attribute");
            return null;
        }
        int iG2 = gl7Var.g();
        byte[] bArr = or0.a;
        int i2 = iG2 & FlexItem.MAX_SIZE;
        if (i2 == 13) {
            str = "image/jpeg";
        } else {
            str = i2 == 14 ? "image/png" : null;
        }
        if (str == null) {
            ij6.t(i2, "Unrecognized cover art flags: ");
            return null;
        }
        gl7Var.G(4);
        int i3 = iG - 16;
        byte[] bArr2 = new byte[i3];
        gl7Var.e(bArr2, 0, i3);
        return new sp(str, null, 3, bArr2);
    }

    public static baa w(int i2, gl7 gl7Var, String str) {
        int iG = gl7Var.g();
        if (gl7Var.g() == 1684108385 && iG >= 22) {
            gl7Var.G(10);
            int iZ = gl7Var.z();
            if (iZ > 0) {
                String strH = dv9.h("", iZ);
                int iZ2 = gl7Var.z();
                if (iZ2 > 0) {
                    strH = do3.e(iZ2, strH, "/");
                }
                return new baa(str, null, ImmutableList.of(strH));
            }
        }
        te6.J0("Failed to parse index/count attribute: ".concat(p10.d(i2)));
        return null;
    }

    public static int x(gl7 gl7Var) {
        int iG = gl7Var.g();
        if (gl7Var.g() == 1684108385) {
            gl7Var.G(8);
            int i2 = iG - 16;
            if (i2 == 1) {
                return gl7Var.t();
            }
            if (i2 == 2) {
                return gl7Var.z();
            }
            if (i2 == 3) {
                return gl7Var.w();
            }
            if (i2 == 4 && (gl7Var.a[gl7Var.b] & 128) == 0) {
                return gl7Var.x();
            }
        }
        te6.J0("Failed to parse data atom to int");
        return -1;
    }

    public static rr4 y(int i2, String str, gl7 gl7Var, boolean z, boolean z2) {
        int iX = x(gl7Var);
        if (z2) {
            iX = Math.min(1, iX);
        }
        if (iX >= 0) {
            return z ? new baa(str, null, ImmutableList.of(Integer.toString(iX))) : new ph1(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iX));
        }
        te6.J0("Failed to parse uint8 attribute: ".concat(p10.d(i2)));
        return null;
    }

    public static Pair z(String str) {
        String strA0;
        int iS;
        str.getClass();
        if (!d.y(str, "rn_", false) || (iS = StringsKt.S((strA0 = StringsKt.a0(str, "rn_")), '_', 0, 6)) <= 0 || iS >= strA0.length() - 1) {
            return null;
        }
        int i2 = iS + 1;
        if (StringsKt.S(strA0, '_', i2, 4) >= 0) {
            return null;
        }
        String strSubstring = strA0.substring(0, iS);
        String strSubstring2 = strA0.substring(i2);
        Regex regex = au0.d;
        if (regex.matches(strSubstring) && regex.matches(strSubstring2)) {
            return new Pair(strSubstring, strSubstring2);
        }
        return null;
    }

    public abstract void E(boolean z);
}
