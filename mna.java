package defpackage;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.graphics.colorspace.b;
import androidx.compose.ui.node.c;
import androidx.compose.ui.node.f;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.facebook.imageformat.e;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.f1;
import com.google.firebase.installations.remote.TokenResult$ResponseCode;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a;
import io.bidmachine.media3.exoplayer.source.UnrecognizedInputFormatException;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class mna implements qw5, iv2, gs4, my2, ky2, qt0, ww8 {
    public static final Object e = new Object();
    public static final dw5 f = new dw5(2, C.TIME_UNSET, false);
    public static final dw5 g = new dw5(3, C.TIME_UNSET, false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final dw5 f3659h = new dw5(0, C.TIME_UNSET, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final dw5 f3660i = new dw5(2, C.TIME_UNSET, false);
    public static final dw5 j = new dw5(3, C.TIME_UNSET, false);
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Illegal instructions before constructor call */
    public mna(xd1 xd1Var, xd1 xd1Var2, int i2) {
        float[] fArr;
        int i3 = 16;
        this.a = 16;
        xd1 xd1VarG = gf8.t(xd1Var.b, 12884901888L) ? mq5.g(xd1Var) : xd1Var;
        xd1 xd1VarG2 = gf8.t(xd1Var2.b, 12884901888L) ? mq5.g(xd1Var2) : xd1Var2;
        float[] fArrA = c94.f418h;
        if (i2 == 3) {
            boolean zT = gf8.t(xd1Var.b, 12884901888L);
            boolean zT2 = gf8.t(xd1Var2.b, 12884901888L);
            if (!(zT && zT2) && (zT || zT2)) {
                xrb xrbVar = ((b) (zT ? xd1Var : xd1Var2)).d;
                float[] fArrA2 = zT ? xrbVar.a() : fArrA;
                fArrA = zT2 ? xrbVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            } else {
                fArr = null;
            }
        } else {
            fArr = null;
        }
        this(xd1VarG, i3, xd1VarG2, fArr);
    }

    public static void H(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    public static boolean q(Editable editable, KeyEvent keyEvent, boolean z) {
        cna[] cnaVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (cnaVarArr = (cna[]) editable.getSpans(selectionStart, selectionEnd, cna.class)) != null && cnaVarArr.length > 0) {
                for (cna cnaVar : cnaVarArr) {
                    int spanStart = editable.getSpanStart(cnaVar);
                    int spanEnd = editable.getSpanEnd(cnaVar);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean u(t73 t73Var, Editable editable, int i2, int i3, boolean z) {
        int iMin;
        if (editable != null && i2 >= 0 && i3 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i2, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i3, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i2, 0);
                    iMin = Math.min(selectionEnd + i3, editable.length());
                }
                cna[] cnaVarArr = (cna[]) editable.getSpans(selectionStart, iMin, cna.class);
                if (cnaVarArr != null && cnaVarArr.length > 0) {
                    for (cna cnaVar : cnaVarArr) {
                        int spanStart = editable.getSpanStart(cnaVar);
                        int spanEnd = editable.getSpanEnd(cnaVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    t73Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    t73Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public boolean A() {
        switch (this.a) {
            case 2:
                return ((mw5) this.b) != null;
            default:
                return ((mw5) this.b) != null;
        }
    }

    public boolean B(int i2, di0 di0Var, lo1 lo1Var) {
        ci0 ci0Var = (ci0) this.b;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
        int[] iArr = lo1Var.t;
        ci0Var.a = constraintWidget$DimensionBehaviourArr[0];
        ci0Var.b = constraintWidget$DimensionBehaviourArr[1];
        ci0Var.c = lo1Var.u();
        ci0Var.d = lo1Var.o();
        ci0Var.f448i = false;
        ci0Var.j = i2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ci0Var.a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z2 = ci0Var.b == constraintWidget$DimensionBehaviour2;
        boolean z3 = z && lo1Var.Y > 0.0f;
        boolean z4 = z2 && lo1Var.Y > 0.0f;
        if (z3 && iArr[0] == 4) {
            ci0Var.a = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (z4 && iArr[1] == 4) {
            ci0Var.b = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        ((androidx.constraintlayout.widget.b) di0Var).c(lo1Var, ci0Var);
        lo1Var.l0(ci0Var.e);
        lo1Var.T(ci0Var.f);
        lo1Var.E = ci0Var.f447h;
        lo1Var.M(ci0Var.g);
        ci0Var.j = 0;
        return ci0Var.f448i;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0056 A[Catch: all -> 0x0037, TryCatch #2 {all -> 0x0037, blocks: (B:7:0x000f, B:10:0x0014, B:12:0x0018, B:14:0x0025, B:22:0x0046, B:24:0x0050, B:26:0x0053, B:28:0x0056, B:30:0x0066, B:31:0x0069), top: B:64:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[Catch: all -> 0x0037, TryCatch #2 {all -> 0x0037, blocks: (B:7:0x000f, B:10:0x0014, B:12:0x0018, B:14:0x0025, B:22:0x0046, B:24:0x0050, B:26:0x0053, B:28:0x0056, B:30:0x0066, B:31:0x0069), top: B:64:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:? A[SYNTHETIC] */
    public CharSequence C(CharSequence charSequence, int i2, int i3, boolean z) throws Throwable {
        iva ivaVar;
        CharSequence charSequence2;
        Throwable th;
        int i4;
        int i5;
        zq9 zq9Var;
        cna[] cnaVarArr;
        int spanStart;
        boolean z2 = charSequence instanceof zq9;
        if (z2) {
            ((zq9) charSequence).a();
        }
        if (z2) {
            ivaVar = new iva((Spannable) charSequence);
            if (ivaVar != null) {
                for (cna cnaVar : cnaVarArr) {
                    spanStart = ivaVar.b.getSpanStart(cnaVar);
                    int spanEnd = ivaVar.b.getSpanEnd(cnaVar);
                    if (spanStart != i3) {
                        ivaVar.removeSpan(cnaVar);
                    }
                    i2 = Math.min(spanStart, i2);
                    i3 = Math.max(spanEnd, i3);
                }
            }
            i4 = i2;
            i5 = i3;
            if (i4 == i5) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
                zq9Var = (zq9) charSequence2;
                zq9Var.b();
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
                zq9Var = (zq9) charSequence2;
                zq9Var.b();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    ivaVar = new iva((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((zq9) charSequence2).b();
                    throw th;
                }
            } else if (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, cna.class) > i3) {
                ivaVar = null;
            } else {
                ivaVar = new iva();
                ivaVar.a = false;
                ivaVar.b = new SpannableString(charSequence);
            }
            if (ivaVar != null && (cnaVarArr = (cna[]) ivaVar.b.getSpans(i2, i3, cna.class)) != null && cnaVarArr.length > 0) {
                while (i < r4) {
                    spanStart = ivaVar.b.getSpanStart(cnaVar);
                    int spanEnd2 = ivaVar.b.getSpanEnd(cnaVar);
                    if (spanStart != i3) {
                        ivaVar.removeSpan(cnaVar);
                    }
                    i2 = Math.min(spanStart, i2);
                    i3 = Math.max(spanEnd2, i3);
                }
            }
            i4 = i2;
            i5 = i3;
            if (i4 == i5 && i4 < charSequence.length()) {
                j72 j72Var = new j72(9, ivaVar, (xj6) this.c);
                charSequence2 = charSequence;
                try {
                    iva ivaVar2 = (iva) D(charSequence2, i4, i5, Integer.MAX_VALUE, z, j72Var);
                    if (ivaVar2 == null) {
                        if (z2) {
                            zq9Var = (zq9) charSequence2;
                        }
                        return charSequence2;
                    }
                    Spannable spannable = ivaVar2.b;
                    if (z2) {
                        ((zq9) charSequence2).b();
                    }
                    return spannable;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((zq9) charSequence2).b();
                    throw th;
                }
            }
            charSequence2 = charSequence;
            if (!z2) {
                return charSequence2;
            }
            zq9Var = (zq9) charSequence2;
            zq9Var.b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((zq9) charSequence2).b();
        throw th;
    }

    public Object D(CharSequence charSequence, int i2, int i3, int i4, boolean z, x73 x73Var) {
        int i5;
        char c;
        y73 y73Var = new y73((ek6) ((ve9) this.b).d);
        int iCodePointAt = Character.codePointAt(charSequence, i2);
        int i6 = 0;
        boolean zA = true;
        int iCharCount = i2;
        loop0: while (true) {
            i5 = iCharCount;
            while (true) {
                if (iCharCount < i3 && i6 < i4 && zA) {
                    SparseArray sparseArray = ((ek6) y73Var.f).a;
                    ek6 ek6Var = sparseArray == null ? null : (ek6) sparseArray.get(iCodePointAt);
                    if (y73Var.b == 2) {
                        if (ek6Var != null) {
                            y73Var.f = ek6Var;
                            y73Var.d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                y73Var.e();
                            } else if (iCodePointAt != 65039) {
                                ek6 ek6Var2 = (ek6) y73Var.f;
                                if (ek6Var2.b != null) {
                                    if (y73Var.d != 1) {
                                        y73Var.g = ek6Var2;
                                        y73Var.e();
                                    } else if (y73Var.f()) {
                                        y73Var.g = (ek6) y73Var.f;
                                        y73Var.e();
                                    } else {
                                        y73Var.e();
                                    }
                                    c = 3;
                                } else {
                                    y73Var.e();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (ek6Var == null) {
                        y73Var.e();
                        c = 1;
                    } else {
                        y73Var.b = 2;
                        y73Var.f = ek6Var;
                        y73Var.d = 1;
                        c = 2;
                    }
                    y73Var.c = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i5)) + i5;
                        if (iCharCount >= i3) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i3) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && x(charSequence, i5, iCharCount, ((ek6) y73Var.g).b)) {
                            break;
                        }
                        zA = x73Var.a(charSequence, i5, iCharCount, ((ek6) y73Var.g).b);
                        i6++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (y73Var.b == 2 && ((ek6) y73Var.f).b != null && ((y73Var.d > 1 || y73Var.f()) && i6 < i4 && zA && (z || !x(charSequence, i5, iCharCount, ((ek6) y73Var.f).b)))) {
            x73Var.a(charSequence, i5, iCharCount, ((ek6) y73Var.f).b);
        }
        return x73Var.getResult();
    }

    public synchronized void E(vs0 vs0Var) {
        try {
            vs0 vs0Var2 = vs0Var.a;
            vs0 vs0Var3 = vs0Var.d;
            if (vs0Var2 != null) {
                vs0Var2.d = vs0Var3;
            }
            if (vs0Var3 != null) {
                vs0Var3.a = vs0Var2;
            }
            vs0Var.a = null;
            vs0Var.d = null;
            if (vs0Var == ((vs0) this.b)) {
                this.b = vs0Var3;
            }
            if (vs0Var == ((vs0) this.d)) {
                this.d = vs0Var2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void F(Field field, Class cls, Serializable serializable) {
        ty tyVar = (ty) this.b;
        hz hzVar = (hz) tyVar.get(field);
        if (hzVar == null) {
            hzVar = new hz(cls);
            tyVar.put(field, hzVar);
        }
        xz8.i(cls == hzVar.a);
        hzVar.b.add(serializable);
    }

    public void G(ow5 ow5Var) {
        pr8 pr8Var = (pr8) this.c;
        mw5 mw5Var = (mw5) this.b;
        if (mw5Var != null) {
            mw5Var.a(true);
        }
        if (ow5Var != null) {
            pr8Var.execute(new gi5(ow5Var, 3));
        }
        pr8Var.b.accept(pr8Var.a);
    }

    public void I(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null arch");
        }
    }

    public void J(String str) {
        if (str != null) {
            this.d = str;
        } else {
            j2b.o("Null buildId");
        }
    }

    public void K(String str) {
        if (str != null) {
            this.c = str;
        } else {
            j2b.o("Null libraryName");
        }
    }

    public void L(TokenResult$ResponseCode tokenResult$ResponseCode) {
        this.d = tokenResult$ResponseCode;
    }

    public void M(String str) {
        this.b = str;
    }

    public void N(long j2) {
        this.c = Long.valueOf(j2);
    }

    public void O() {
        Object obj = this.d;
        ty tyVar = (ty) this.c;
        tyVar.getClass();
        int i2 = 0;
        Iterator it = new oy(tyVar, i2).iterator();
        while (true) {
            ny nyVar = (ny) it;
            if (!nyVar.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) nyVar.next();
            Object key = entry.getKey();
            hz hzVar = (hz) entry.getValue();
            ((Map) obj).put(key, tv.g0(hzVar.b, hzVar.a));
        }
        ty tyVar2 = (ty) this.b;
        tyVar2.getClass();
        Iterator it2 = new oy(tyVar2, i2).iterator();
        while (true) {
            ny nyVar2 = (ny) it2;
            if (!nyVar2.hasNext()) {
                return;
            }
            Map.Entry entry2 = (Map.Entry) nyVar2.next();
            Field field = (Field) entry2.getKey();
            hz hzVar2 = (hz) entry2.getValue();
            yk3.d(obj, field, tv.g0(hzVar2.b, hzVar2.a));
        }
    }

    public void P(mo1 mo1Var, int i2, int i3, int i4) {
        int i5 = mo1Var.d0;
        int i6 = mo1Var.e0;
        mo1Var.d0(0);
        mo1Var.c0(0);
        mo1Var.l0(i3);
        mo1Var.T(i4);
        mo1Var.d0(i5);
        mo1Var.c0(i6);
        mo1 mo1Var2 = (mo1) this.d;
        mo1Var2.x0 = i2;
        mo1Var2.B0();
    }

    public void Q(nw5 nw5Var, kw5 kw5Var, int i2) {
        Looper looperMyLooper = Looper.myLooper();
        bxb.n(looperMyLooper);
        this.d = null;
        mw5 mw5Var = new mw5(this, looperMyLooper, nw5Var, kw5Var, i2, SystemClock.elapsedRealtime(), 0);
        bxb.m(((mw5) this.b) == null);
        this.b = mw5Var;
        mw5Var.c();
    }

    public FileOutputStream R() throws IOException {
        File file = (File) this.b;
        File file2 = (File) this.d;
        if (file2.exists()) {
            H(file2, (File) this.c);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                j2b.g(file, "Failed to create directory for ");
                return null;
            }
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException e2) {
                throw new IOException("Failed to create new file " + file, e2);
            }
        }
    }

    public void S(float[] fArr) {
        float[] fArrE = ((xd1) this.c).e(fArr);
        float[] fArr2 = (float[]) this.d;
        if (fArr2 != null) {
            fArrE[0] = fArrE[0] * fArr2[0];
            fArrE[1] = fArrE[1] * fArr2[1];
            fArrE[2] = fArrE[2] * fArr2[2];
        }
        ((xd1) this.b).a(fArrE);
    }

    public void T(mo1 mo1Var) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.clear();
        int size = mo1Var.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            lo1 lo1Var = (lo1) mo1Var.u0.get(i2);
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
            if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) {
                arrayList.add(lo1Var);
            }
        }
        mo1Var.w0.b = true;
    }

    @Override // defpackage.ky2
    public String a() {
        return ((a53) this.d).b;
    }

    @Override // defpackage.my2
    public boolean b() throws ProtocolException {
        URLConnection uRLConnection = (URLConnection) this.c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod("HEAD");
        return true;
    }

    @Override // defpackage.qt0
    public long c() {
        return w34.a0(((f) this.d).c);
    }

    @Override // defpackage.my2
    public Map d() {
        return ((URLConnection) this.c).getRequestProperties();
    }

    @Override // defpackage.ky2
    public Map e() {
        return ((URLConnection) this.c).getHeaderFields();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f A[RETURN, SYNTHETIC] */
    public boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                GenericDeclaration genericDeclaration = (GenericDeclaration) this.c;
                String str = (String) this.b;
                if (!lna.a) {
                    if (obj instanceof TypeVariable) {
                        TypeVariable typeVariable = (TypeVariable) obj;
                        if (str.equals(typeVariable.getName()) && genericDeclaration.equals(typeVariable.getGenericDeclaration())) {
                            return true;
                        }
                    }
                    return false;
                }
                if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof nna)) {
                    mna mnaVar = ((nna) Proxy.getInvocationHandler(obj)).a;
                    if (str.equals((String) mnaVar.b) && genericDeclaration.equals((GenericDeclaration) mnaVar.c) && ((ImmutableList) this.d).equals((ImmutableList) mnaVar.d)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // defpackage.my2
    public ky2 execute() throws IOException {
        Map<String, List<String>> requestProperties = ((URLConnection) this.c).getRequestProperties();
        ((URLConnection) this.c).connect();
        a53 a53Var = (a53) this.d;
        int iF = f();
        int i2 = 0;
        while (n39.r(iF)) {
            release();
            i2++;
            if (i2 > 10) {
                throw new ProtocolException(dv9.h("Too many redirect requests: ", i2));
            }
            String headerField = ((URLConnection) this.c).getHeaderField(HttpHeaders.LOCATION);
            if (headerField == null) {
                throw new ProtocolException(ij6.k(iF, "Response code is ", " but can't find Location field"));
            }
            a53Var.b = headerField;
            URL url = new URL(a53Var.b);
            this.b = url;
            Objects.toString(url);
            URLConnection uRLConnectionOpenConnection = ((URL) this.b).openConnection();
            this.c = uRLConnectionOpenConnection;
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnectionOpenConnection).setInstanceFollowRedirects(false);
            }
            for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                String key = entry.getKey();
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    g(key, it.next());
                }
            }
            ((URLConnection) this.c).connect();
            iF = f();
        }
        return this;
    }

    @Override // defpackage.ky2
    public int f() {
        URLConnection uRLConnection = (URLConnection) this.c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // defpackage.my2
    public void g(String str, String str2) {
        ((URLConnection) this.c).addRequestProperty(str, str2);
    }

    @Override // defpackage.qt0
    public xe2 getDensity() {
        return (xe2) this.c;
    }

    @Override // defpackage.qt0
    public LayoutDirection getLayoutDirection() {
        return ((c) this.b).a.e.q;
    }

    @Override // defpackage.ky2
    public String h(String str) {
        return ((URLConnection) this.c).getHeaderField(str);
    }

    public int hashCode() {
        switch (this.a) {
            case 0:
                return ((String) this.b).hashCode() ^ ((GenericDeclaration) this.c).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.iv2
    public boolean i(File file) {
        return ((u83) this.c).o(this.b, file, (ih7) this.d);
    }

    @Override // defpackage.ky2
    public InputStream j() {
        return ((URLConnection) this.c).getInputStream();
    }

    public e70 k() {
        String str;
        String str2;
        String str3 = (String) this.b;
        if (str3 != null && (str = (String) this.c) != null && (str2 = (String) this.d) != null) {
            return new e70(str3, str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (((String) this.b) == null) {
            sb.append(" arch");
        }
        if (((String) this.c) == null) {
            sb.append(" libraryName");
        }
        if (((String) this.d) == null) {
            sb.append(" buildId");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public w90 l() {
        if ("".isEmpty()) {
            return new w90((String) this.b, ((Long) this.c).longValue(), (TokenResult$ResponseCode) this.d);
        }
        j2b.h("Missing required properties:".concat(""));
        return null;
    }

    @Override // defpackage.ww8
    public fw8 m(fw8 fw8Var, ih7 ih7Var) {
        Drawable drawable = (Drawable) fw8Var.get();
        if (drawable instanceof BitmapDrawable) {
            return ((m10) this.b).m(nn0.b((mn0) this.c, ((BitmapDrawable) drawable).getBitmap()), ih7Var);
        }
        if (drawable instanceof q84) {
            return ((k05) this.d).m(fw8Var, ih7Var);
        }
        return null;
    }

    @Override // defpackage.qw5
    public void maybeThrowError() {
        IOException iOException = (IOException) this.d;
        if (iOException != null) {
            throw iOException;
        }
        mw5 mw5Var = (mw5) this.b;
        if (mw5Var != null) {
            int i2 = mw5Var.b;
            IOException iOException2 = mw5Var.d;
            if (iOException2 != null && mw5Var.e > i2) {
                throw iOException2;
            }
        }
    }

    public void n() {
        mw5 mw5Var = (mw5) this.b;
        bxb.n(mw5Var);
        mw5Var.a(false);
    }

    public v62 o(o83 o83Var, es4 es4Var) {
        u62 u62VarA = ((cs7) this.b).a(o83Var, es4Var.a);
        try {
            u62VarA.getClass();
            qv4 qv4Var = qv4.d;
            o83Var.s();
            int i2 = o83Var.c;
            o83Var.s();
            int i3 = o83Var.d;
            int i4 = v62.f4357i;
            v62 v62Var = new v62(u62VarA, qv4Var, i2, i3);
            Boolean bool = Boolean.FALSE;
            if (cd0.c.contains("is_rounded")) {
                v62Var.a.put("is_rounded", bool);
            }
            u62VarA.close();
            return v62Var;
        } catch (Throwable th) {
            u62.p(u62VarA);
            throw th;
        }
    }

    @Override // defpackage.gs4
    public za1 p(o83 o83Var, int i2, qv4 qv4Var, es4 es4Var) throws Throwable {
        InputStream inputStreamH;
        es4Var.getClass();
        o83Var.s();
        com.facebook.imageformat.c cVar = o83Var.b;
        if ((cVar == null || cVar == com.facebook.imageformat.c.c) && (inputStreamH = o83Var.h()) != null) {
            Lazy lazy = e.d;
            try {
                o83Var.b = a.s(inputStreamH);
            } catch (IOException e2) {
                c94.y(e2);
                throw null;
            }
        }
        return ((ab6) this.d).p(o83Var, i2, qv4Var, es4Var);
    }

    public void r(FileOutputStream fileOutputStream) {
        File file = (File) this.b;
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e2) {
            Log.e("AtomicFile", "Failed to close file output stream", e2);
        }
        if (file.delete()) {
            return;
        }
        Log.e("AtomicFile", "Failed to delete new file " + file);
    }

    @Override // defpackage.my2
    public void release() {
        try {
            InputStream inputStream = ((URLConnection) this.c).getInputStream();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
    }

    public void s(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            Log.e("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e2) {
            Log.e("AtomicFile", "Failed to close file output stream", e2);
        }
        H((File) this.b, (File) this.c);
    }

    public long t() {
        y72 y72Var = (y72) this.d;
        if (y72Var != null) {
            return y72Var.d;
        }
        return -1L;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return (String) this.b;
            default:
                return super.toString();
        }
    }

    public boolean v() {
        hs4 hs4Var;
        if (((iy4) this.d).R("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.b;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (!PlatformVersion.isAtLeastLollipop()) {
                SystemClock.sleep(10L);
            }
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strY = ((iy4) this.d).Y("gcm.n.image");
        IconCompat iconCompat = null;
        if (TextUtils.isEmpty(strY)) {
            hs4Var = null;
        } else {
            try {
                hs4Var = new hs4(new URL(strY));
            } catch (MalformedURLException unused) {
                hs4Var = null;
            }
        }
        if (hs4Var != null) {
            ExecutorService executorService = (ExecutorService) this.c;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            hs4Var.b = executorService.submit(new ld2(26, hs4Var, taskCompletionSource));
            hs4Var.c = taskCompletionSource.getTask();
        }
        pz pzVarA = ci1.a((FirebaseMessagingService) this.b, (iy4) this.d);
        r77 r77Var = (r77) pzVarA.a;
        if (hs4Var != null) {
            try {
                Bitmap bitmap = (Bitmap) Tasks.await((Task) Preconditions.checkNotNull(hs4Var.c), 5L, TimeUnit.SECONDS);
                r77Var.k(bitmap);
                k77 k77Var = new k77();
                if (bitmap != null) {
                    iconCompat = new IconCompat(1);
                    iconCompat.b = bitmap;
                }
                k77Var.e = iconCompat;
                k77Var.m();
                r77Var.q(k77Var);
            } catch (InterruptedException unused2) {
                hs4Var.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e2) {
                Objects.toString(e2.getCause());
            } catch (TimeoutException unused3) {
                hs4Var.close();
            }
        }
        ((NotificationManager) ((FirebaseMessagingService) this.b).getSystemService("notification")).notify((String) pzVarA.b, 0, ((r77) pzVarA.a).b());
        return true;
    }

    public boolean w() {
        return ((IOException) this.d) != null;
    }

    public boolean x(CharSequence charSequence, int i2, int i3, bna bnaVar) {
        if ((bnaVar.c & 3) == 0) {
            e82 e82Var = (e82) this.d;
            ak6 ak6VarB = bnaVar.b();
            int iA = ak6VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) ak6VarB.d).getShort(iA + ak6VarB.a);
            }
            e82Var.getClass();
            ThreadLocal threadLocal = e82.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i2 < i3) {
                sb.append(charSequence.charAt(i2));
                i2++;
            }
            TextPaint textPaint = e82Var.a;
            String string = sb.toString();
            int i4 = wj7.a;
            boolean zA = uj7.a(textPaint, string);
            int i5 = bnaVar.c & 4;
            bnaVar.c = zA ? i5 | 2 : i5 | 1;
        }
        return (bnaVar.c & 3) == 2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    public void y(b22 b22Var, Uri uri, Map map, long j2, long j3, z98 z98Var) throws UnrecognizedInputFormatException {
        y72 y72Var = new y72(b22Var, j2, j3);
        this.d = y72Var;
        if (((bi3) this.b) != null) {
            return;
        }
        bi3[] bi3VarArrA = ((hi3) this.c).a(uri, map);
        ev4 ev4VarBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(bi3VarArrA.length);
        boolean z = true;
        if (bi3VarArrA.length == 1) {
            this.b = bi3VarArrA[0];
        } else {
            for (bi3 bi3Var : bi3VarArrA) {
                try {
                    if (bi3Var.e(y72Var)) {
                        this.b = bi3Var;
                        y72Var.f = 0;
                        break;
                    }
                    ev4VarBuilderWithExpectedSize.f(bi3Var.c());
                    boolean z2 = ((bi3) this.b) != null || y72Var.d == j2;
                    bxb.m(z2);
                    y72Var.f = 0;
                } catch (EOFException unused) {
                    if (((bi3) this.b) != null || y72Var.d == j2) {
                    }
                } catch (Throwable th) {
                    if (((bi3) this.b) == null && y72Var.d != j2) {
                        z = false;
                    }
                    bxb.m(z);
                    y72Var.f = 0;
                    throw th;
                }
                bxb.m(z2);
                y72Var.f = 0;
            }
            if (((bi3) this.b) == null) {
                String str = "None of the available extractors (" + new a53(", ", 2).g(f1.c(ImmutableList.copyOf(bi3VarArrA), new zg0(14))) + ") could read the stream.";
                uri.getClass();
                throw new UnrecognizedInputFormatException(str, uri, ev4VarBuilderWithExpectedSize.b());
            }
        }
        ((bi3) this.b).b(z98Var);
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0220 A[Catch: all -> 0x0224, TRY_ENTER, TryCatch #1 {all -> 0x0224, blocks: (B:7:0x001c, B:9:0x0032, B:12:0x0039, B:162:0x0220, B:165:0x0227, B:168:0x022f, B:171:0x0235, B:174:0x023b, B:175:0x023e, B:176:0x0241, B:17:0x0047), top: B:227:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0235 A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:7:0x001c, B:9:0x0032, B:12:0x0039, B:162:0x0220, B:165:0x0227, B:168:0x022f, B:171:0x0235, B:174:0x023b, B:175:0x023e, B:176:0x0241, B:17:0x0047), top: B:227:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0279  */
    /* JADX WARN: switch over string: strings are not added: [[audio/midi]] */
    public void z(c22 c22Var, Uri uri, Map map, long j2, long j3, aa8 aa8Var) throws com.google.android.exoplayer2.source.UnrecognizedInputFormatException {
        int i2;
        boolean z;
        int i3;
        int iK;
        int i4;
        ci3[] ci3VarArr;
        int i5;
        z72 z72Var = new z72(c22Var, j2, j3);
        this.d = z72Var;
        if (((ci3) this.b) != null) {
            return;
        }
        synchronized (((b82) this.c)) {
            try {
                int[] iArr = b82.a;
                ArrayList arrayList = new ArrayList(16);
                List list = (List) map.get("Content-Type");
                String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                z = true;
                if (str != null) {
                    ArrayList arrayList2 = qk6.a;
                    switch (str) {
                        case "audio/x-flac":
                            str = MimeTypes.AUDIO_FLAC;
                            break;
                        case "audio/x-wav":
                            str = "audio/wav";
                            break;
                        case "audio/mp3":
                            str = MimeTypes.AUDIO_MPEG;
                            break;
                    }
                    i3 = 15;
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/eac3":
                            i3 = 0;
                            break;
                        case "video/mp2p":
                            i3 = 10;
                            break;
                        case "video/mp2t":
                            i3 = 11;
                            break;
                        case "video/webm":
                        case "audio/x-matroska":
                        case "application/webm":
                        case "audio/webm":
                        case "video/x-matroska":
                            i3 = 6;
                            break;
                        case "audio/amr-wb":
                        case "audio/amr":
                        case "audio/3gpp":
                            i3 = 3;
                            break;
                        case "image/jpeg":
                            i3 = 14;
                            break;
                        case "application/mp4":
                        case "audio/mp4":
                        case "video/mp4":
                            i3 = 8;
                            break;
                        case "video/x-msvideo":
                            i3 = 16;
                            break;
                        case "text/vtt":
                            i3 = 13;
                            break;
                        case "video/x-flv":
                            i3 = 5;
                            break;
                        case "audio/ac4":
                            i3 = 1;
                            break;
                        case "audio/ogg":
                            i3 = 9;
                            break;
                        case "audio/wav":
                            i3 = 12;
                            break;
                        case "audio/flac":
                            i3 = 4;
                            break;
                        case "audio/mpeg":
                            i3 = 7;
                            break;
                    }
                    if (i3 != -1) {
                        b82.a(i3, arrayList);
                    }
                    iK = mq5.K(uri);
                    if (iK != -1 && iK != i3) {
                        b82.a(iK, arrayList);
                    }
                    for (i4 = 0; i4 < 16; i4++) {
                        i5 = iArr[i4];
                        if (i5 == i3 && i5 != iK) {
                            b82.a(i5, arrayList);
                        }
                    }
                    ci3VarArr = (ci3[]) arrayList.toArray(new ci3[arrayList.size()]);
                }
                i3 = -1;
                if (i3 != -1) {
                    b82.a(i3, arrayList);
                }
                iK = mq5.K(uri);
                if (iK != -1) {
                    b82.a(iK, arrayList);
                }
                while (i4 < 16) {
                    i5 = iArr[i4];
                    if (i5 == i3) {
                    }
                }
                ci3VarArr = (ci3[]) arrayList.toArray(new ci3[arrayList.size()]);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ci3VarArr.length == 1) {
            this.b = ci3VarArr[0];
        } else {
            for (ci3 ci3Var : ci3VarArr) {
                try {
                    if (ci3Var.d(z72Var)) {
                        this.b = ci3Var;
                        z72Var.f = 0;
                        break;
                    }
                    boolean z2 = ((ci3) this.b) != null || z72Var.d == j2;
                    jna.h(z2);
                    z72Var.f = 0;
                } catch (EOFException unused) {
                    if (((ci3) this.b) != null || z72Var.d == j2) {
                    }
                } catch (Throwable th2) {
                    if (((ci3) this.b) == null && z72Var.d != j2) {
                        z = false;
                    }
                    jna.h(z);
                    z72Var.f = 0;
                    throw th2;
                }
                jna.h(z2);
                z72Var.f = 0;
            }
            if (((ci3) this.b) == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                int i6 = iya.a;
                StringBuilder sb2 = new StringBuilder();
                for (i2 = 0; i2 < ci3VarArr.length; i2++) {
                    sb2.append(ci3VarArr[i2].getClass().getSimpleName());
                    if (i2 < ci3VarArr.length - 1) {
                        sb2.append(", ");
                    }
                }
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                throw new com.google.android.exoplayer2.source.UnrecognizedInputFormatException(sb.toString(), uri);
            }
        }
        ((ci3) this.b).c(aa8Var);
    }

    public /* synthetic */ mna(Object obj, int i2) {
        this.a = i2;
        this.c = obj;
    }

    public /* synthetic */ mna(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public mna() {
        this.a = 10;
        this.c = new SparseArray();
    }

    public mna(Drawable.Callback callback, String str, Map map) {
        this.a = 1;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.b = str.concat("/");
        } else {
            this.b = str;
        }
        this.d = map;
        if (!(callback instanceof View)) {
            this.c = null;
        } else {
            this.c = ((View) callback).getContext().getApplicationContext();
        }
    }

    public mna(c cVar, f fVar) {
        this.a = 27;
        this.b = cVar;
        this.d = fVar;
        this.c = cVar.a.e.o;
    }

    public mna(FirebaseMessagingService firebaseMessagingService, iy4 iy4Var, ExecutorService executorService) {
        this.a = 25;
        this.c = executorService;
        this.b = firebaseMessagingService;
        this.d = iy4Var;
    }

    public mna(String str, HashSet hashSet, HashMap map) {
        this.a = 11;
        str.getClass();
        this.b = str;
        this.c = hashSet;
        this.d = map;
    }

    public mna(File file) {
        this.a = 6;
        this.c = file;
        this.b = new File(v10.e(file, new StringBuilder(), ".new"));
        this.d = new File(v10.e(file, new StringBuilder(), ".bak"));
    }

    public mna(mo1 mo1Var) {
        this.a = 9;
        this.c = new ArrayList();
        this.b = new ci0();
        this.d = mo1Var;
    }

    public mna(c74 c74Var) {
        this.a = 5;
        this.c = ty.b();
        this.b = ty.b();
        this.d = c74Var;
    }

    public mna(ah6 ah6Var, cs7 cs7Var) {
        this.a = 23;
        this.d = new ab6(this, 18);
        this.c = ah6Var;
        this.b = cs7Var;
    }

    public mna(f30[] f30VarArr) {
        this.a = 21;
        el9 el9Var = new el9();
        xp9 xp9Var = new xp9();
        xp9Var.c = 1.0f;
        xp9Var.d = 1.0f;
        b30 b30Var = b30.e;
        xp9Var.e = b30Var;
        xp9Var.f = b30Var;
        xp9Var.g = b30Var;
        xp9Var.f4578h = b30Var;
        ByteBuffer byteBuffer = f30.a;
        xp9Var.k = byteBuffer;
        xp9Var.l = byteBuffer.asShortBuffer();
        xp9Var.m = byteBuffer;
        xp9Var.b = -1;
        f30[] f30VarArr2 = new f30[f30VarArr.length + 2];
        this.c = f30VarArr2;
        System.arraycopy(f30VarArr, 0, f30VarArr2, 0, f30VarArr.length);
        this.b = el9Var;
        this.d = xp9Var;
        f30VarArr2[f30VarArr.length] = el9Var;
        f30VarArr2[f30VarArr.length + 1] = xp9Var;
    }

    public /* synthetic */ mna(int i2) {
        this.a = i2;
    }

    public mna(ve9 ve9Var, xj6 xj6Var, e82 e82Var, Set set) {
        this.a = 29;
        this.c = xj6Var;
        this.b = ve9Var;
        this.d = e82Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            D(str, 0, str.length(), 1, true, new nu3(str, 2));
        }
    }

    public mna(Context context) {
        this.a = 24;
        this.b = new bs8(7);
        this.d = context;
    }

    public mna(e30[] e30VarArr) {
        this.a = 20;
        dl9 dl9Var = new dl9();
        wp9 wp9Var = new wp9();
        wp9Var.c = 1.0f;
        wp9Var.d = 1.0f;
        c30 c30Var = c30.e;
        wp9Var.e = c30Var;
        wp9Var.f = c30Var;
        wp9Var.g = c30Var;
        wp9Var.f4512h = c30Var;
        ByteBuffer byteBuffer = e30.a;
        wp9Var.k = byteBuffer;
        wp9Var.l = byteBuffer.asShortBuffer();
        wp9Var.m = byteBuffer;
        wp9Var.b = -1;
        e30[] e30VarArr2 = new e30[e30VarArr.length + 2];
        this.c = e30VarArr2;
        System.arraycopy(e30VarArr, 0, e30VarArr2, 0, e30VarArr.length);
        this.b = dl9Var;
        this.d = wp9Var;
        e30VarArr2[e30VarArr.length] = dl9Var;
        e30VarArr2[e30VarArr.length + 1] = wp9Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public mna(String str, int i2) {
        this.a = i2;
        switch (i2) {
            case 3:
                String strConcat = "ExoPlayer:Loader:".concat(str);
                int i3 = jya.a;
                int i4 = 3;
                this(new pr8(Executors.newSingleThreadExecutor(new gm1(i4, strConcat)), new kd4(29)), i4);
                break;
            default:
                String strConcat2 = "ExoPlayer:Loader:".concat(str);
                int i5 = iya.a;
                this.c = Executors.newSingleThreadExecutor(new gm1(2, strConcat2));
                break;
        }
    }

    public mna(wt9 wt9Var) {
        this.a = 4;
        this.c = wt9Var;
        this.b = Choreographer.getInstance();
        this.d = new xn(this, 0);
    }

    public mna(GenericDeclaration genericDeclaration, String str, Type[] typeArr) {
        this.a = 0;
        com.google.common.reflect.c.b(typeArr, "bound for type variable");
        genericDeclaration.getClass();
        this.c = genericDeclaration;
        str.getClass();
        this.b = str;
        this.d = ImmutableList.copyOf(typeArr);
    }

    public mna(URL url, w60 w60Var, String str) {
        this.a = 15;
        this.c = url;
        this.d = w60Var;
        this.b = str;
    }

    public mna(AudioTrack audioTrack, o20 o20Var) {
        this.a = 22;
        this.c = audioTrack;
        this.b = o20Var;
        this.d = new AudioRouting.OnRoutingChangedListener() { // from class: d62
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                AudioDeviceInfo routedDevice;
                mna mnaVar = this.a;
                if (((d62) mnaVar.d) == null || (routedDevice = audioRouting.getRoutedDevice()) == null) {
                    return;
                }
                ((o20) mnaVar.b).b(routedDevice);
            }
        };
        audioTrack.addOnRoutingChangedListener((d62) this.d, new Handler(Looper.myLooper()));
    }
}
