package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.d;
import androidx.room.RoomDatabase;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.facebook.soloader.NoBaseApkException;
import com.facebook.soloader.u;
import com.google.android.datatransport.cct.internal.ClientInfo$ClientType;
import io.bidmachine.nativead.a;
import io.bidmachine.nativead.tasks.b;
import java.io.File;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class j8c implements bm4, sz2, qb6, h29, yx0, yo8, rn4, a6b, lc9, z12 {
    public static volatile j8c c;
    public Object a;
    public Object b;

    public j8c(int i2, boolean z) {
        switch (i2) {
            case 3:
                this.a = new ConcurrentHashMap();
                this.b = new ConcurrentHashMap();
                break;
            case 6:
                this.a = new Rect();
                this.b = new Rect();
                break;
            case 17:
                this.a = new HashSet();
                this.b = new mna();
                break;
            case 18:
                this.a = new int[2];
                this.b = c94.j();
                break;
            default:
                this.a = new Object();
                this.b = new HashMap();
                break;
        }
    }

    public static j8c h() {
        j8c j8cVar;
        j8c j8cVar2 = c;
        if (j8cVar2 != null) {
            return j8cVar2;
        }
        synchronized (j8c.class) {
            try {
                j8cVar = c;
                if (j8cVar == null) {
                    j8cVar = new j8c(0, false);
                    c = j8cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j8cVar;
    }

    public static boolean u(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            xi3.q("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        xi3.q("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }

    public void A(e6 e6Var) {
        ((ConcurrentHashMap) this.a).put(e6Var.a.b(), e6Var);
        ((ConcurrentHashMap) this.b).put(Integer.valueOf(e6Var.c), e6Var);
    }

    public j8c B(int i2) {
        sr1[] sr1VarArr = (sr1[]) this.a;
        int length = sr1VarArr.length;
        if (i2 >= length) {
            kd4.l();
            return null;
        }
        sr1[] sr1VarArr2 = new sr1[length - 1];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (i4 != i2) {
                sr1VarArr2[i3] = sr1VarArr[i4];
                i3++;
            }
        }
        return new j8c(sr1VarArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0010, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0109, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.sr1 C(java.lang.Class r14) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j8c.C(java.lang.Class):sr1");
    }

    public void D(t60 t60Var) {
        this.b = t60Var;
    }

    public void E(byte[] bArr) {
        this.a = bArr;
    }

    public void F(ClientInfo$ClientType clientInfo$ClientType) {
        this.a = clientInfo$ClientType;
    }

    public void G(boolean z) {
        c83 c83Var = (c83) ((b72) ((oz6) this.b).b).c;
        if (c83Var.c != z) {
            if (c83Var.b != null) {
                m73 m73VarA = m73.a();
                b83 b83Var = c83Var.b;
                m73VarA.getClass();
                abc.q(b83Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = m73VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    m73VarA.b.remove(b83Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            c83Var.c = z;
            if (z) {
                c83.a(c83Var.a, m73.a().b());
            }
        }
    }

    public void H(byte[] bArr) {
        this.b = bArr;
    }

    public void I(int i2, int i3, int i4, int i5) {
        CardView cardView = (CardView) this.b;
        cardView.d.set(i2, i3, i4, i5);
        Rect rect = cardView.c;
        super/*android.view.View*/.setPadding(i2 + rect.left, i3 + rect.top, i4 + rect.right, i5 + rect.bottom);
    }

    public void J(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            J((View) parent, fArr);
            z(fArr, -view.getScrollX(), -view.getScrollY());
            z(fArr, view.getLeft(), view.getTop());
        } else {
            int[] iArr = (int[]) this.a;
            view.getLocationInWindow(iArr);
            z(fArr, -view.getScrollX(), -view.getScrollY());
            z(fArr, iArr[0], iArr[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        float[] fArr2 = (float[]) this.b;
        hya.o0(fArr2, matrix);
        d.a(fArr, fArr2);
    }

    @Override // defpackage.rn4
    public void a() {
        ag1 ag1Var = (ag1) this.b;
        View view = ((wf1) this.a).c.d;
        view.getClass();
        fh1.b(ag1Var, view);
    }

    @Override // defpackage.rn4
    public void b() {
        wf1 wf1Var = (wf1) this.a;
        ComicImageView comicImageView = wf1Var.c.q;
        comicImageView.getClass();
        fh1.e(comicImageView);
        ag1 ag1Var = (ag1) this.b;
        ag1Var.f63i = true;
        ag1Var.f62h = false;
        wf1Var.f(ag1Var);
    }

    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        String str = ((Context) this.a).getApplicationInfo().sourceDir;
        if (new File(str).exists()) {
            return false;
        }
        StringBuilder sbO = js1.o("Base apk does not exist: ", str, ". ");
        ((m10) this.b).w(sbO);
        throw new NoBaseApkException(sbO.toString(), unsatisfiedLinkError);
    }

    @Override // defpackage.z12
    public b22 createDataSource() {
        return new c72((Context) this.a, ((ad7) this.b).createDataSource());
    }

    @Override // defpackage.lc9
    public KSerializer d(KClass kClass) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        Class clsH = rv.H(kClass);
        Object ox0Var = concurrentHashMap.get(clsH);
        if (ox0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsH, (ox0Var = new ox0((KSerializer) ((Function1) this.a).invoke(kClass))))) != null) {
            ox0Var = objPutIfAbsent;
        }
        return ((ox0) ox0Var).a;
    }

    @Override // defpackage.h29
    public boolean e() {
        return ((h29) this.a).e();
    }

    @Override // defpackage.yx0
    public void f(View view, float[] fArr) {
        fArr.getClass();
        c94.C(fArr);
        J(view, fArr);
    }

    public void i(String str) {
        synchronized (this.a) {
        }
    }

    @Override // defpackage.bm4
    public void intercept(jm4 jm4Var) {
        bm4 bm4Var = (bm4) this.a;
        if (bm4Var != null) {
            bm4Var.intercept(jm4Var);
        }
        bm4 bm4Var2 = ((uea) ((opb) this.b).b).clientAuthentication;
        if (bm4Var2 != null) {
            bm4Var2.intercept(jm4Var);
        }
    }

    public x60 j() {
        return new x60((ClientInfo$ClientType) this.a, (t60) this.b);
    }

    public y80 k() {
        return new y80((byte[]) this.a, (byte[]) this.b);
    }

    public boolean l(int i2) {
        return ((yp3) this.a).a.get(i2);
    }

    @Override // defpackage.qb6
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a17 g(ob6 ob6Var) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        String str = ob6Var.a.a;
        a17 a17Var = null;
        try {
            iw6.i("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                a17 a17Var2 = new a17(mediaCodecCreateByCodecName, (HandlerThread) ((d10) this.a).get(), (HandlerThread) ((d10) this.b).get());
                try {
                    iw6.t();
                    a17.a(a17Var2, ob6Var.b, ob6Var.d, ob6Var.e);
                    return a17Var2;
                } catch (Exception e) {
                    e = e;
                    a17Var = a17Var2;
                    if (a17Var != null) {
                        a17Var.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    public Bitmap n(int i2) {
        Object objPollFirst;
        mna mnaVar = (mna) this.b;
        synchronized (mnaVar) {
            vs0 vs0Var = (vs0) ((SparseArray) mnaVar.c).get(i2);
            if (vs0Var == null) {
                objPollFirst = null;
            } else {
                objPollFirst = vs0Var.c.pollFirst();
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
            }
        }
        if (objPollFirst != null) {
            synchronized (this) {
                ((HashSet) this.a).remove(objPollFirst);
            }
        }
        Bitmap bitmap = (Bitmap) objPollFirst;
        if (bitmap == null || !u(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    @Override // defpackage.sz2
    public void o(b bVar, Uri uri, yza yzaVar) {
        bVar.getClass();
        uri.getClass();
        yzaVar.getClass();
        a aVar = (a) this.a;
        io.bidmachine.nativead.b bVar2 = aVar.e;
        bVar2.n = yzaVar;
        bVar2.m = uri;
        a.a(aVar, (Context) this.b, uri);
        aVar.g.remove(bVar);
        aVar.b();
    }

    @Override // defpackage.rn4
    public void onError(Throwable th) {
        wf1 wf1Var = (wf1) this.a;
        ag1 ag1Var = (ag1) this.b;
        yz0.q("loadImage onError ", ag1Var.d, " e:", th != null ? th.getMessage() : null, "RS_COMIC");
        ComicImageView comicImageView = wf1Var.c.q;
        comicImageView.getClass();
        fh1.e(comicImageView);
        ag1Var.f63i = false;
        ag1Var.f62h = true;
        wf1Var.f(ag1Var);
    }

    @Override // defpackage.rn4
    public void onSuccess() {
        ag1 ag1Var = (ag1) this.b;
        ag1Var.f62h = false;
        ag1Var.f63i = false;
        ((wf1) this.a).f(ag1Var);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00b6 A[Catch: all -> 0x00b7, TRY_ENTER, TryCatch #3 {all -> 0x00b7, blocks: (B:60:0x00b6, B:63:0x00b9, B:64:0x00d1), top: B:72:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9 A[Catch: all -> 0x00b7, TryCatch #3 {all -> 0x00b7, blocks: (B:60:0x00b6, B:63:0x00b9, B:64:0x00d1), top: B:72:0x00b4 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x00b9, please report this as an issue */
    @Override // defpackage.h29
    public g29 open(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        rz8 rz8Var = (rz8) this.b;
        if (!str.equals(":memory:")) {
            str = rz8Var.c.a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        td3 td3Var = new td3(str, (rz8Var.a || rz8Var.b || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = td3Var.a;
        reentrantLock.lock();
        j72 j72Var = td3Var.b;
        if (j72Var != null) {
            try {
                j72Var.u();
            } catch (Throwable th) {
                th = th;
                z = false;
                try {
                    if (z) {
                        throw th;
                    }
                    throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
        }
        try {
            try {
                if (rz8Var.b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                g29 g29VarOpen = ((h29) this.a).open(str);
                if (rz8Var.a) {
                    if (rz8Var.c.g == RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING) {
                        l8c.h("PRAGMA synchronous = NORMAL", g29VarOpen);
                    } else {
                        l8c.h("PRAGMA synchronous = FULL", g29VarOpen);
                    }
                    rz8.b(g29VarOpen);
                    rz8Var.d.onOpen(g29VarOpen);
                } else {
                    try {
                        rz8Var.b = true;
                        rz8.a(rz8Var, g29VarOpen);
                        rz8Var.b = false;
                    } catch (Throwable th3) {
                        rz8Var.b = false;
                        throw th3;
                    }
                }
                if (j72Var != null && (fileChannel2 = (FileChannel) j72Var.c) != null) {
                    try {
                        fileChannel2.close();
                        j72Var.c = null;
                    } catch (Throwable th4) {
                        j72Var.c = null;
                        throw th4;
                    }
                }
                reentrantLock.unlock();
                return g29VarOpen;
            } catch (Throwable th5) {
                th = th5;
                if (z) {
                    throw th;
                }
                throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
            }
        } catch (Throwable th6) {
            if (j72Var != null && (fileChannel = (FileChannel) j72Var.c) != null) {
                try {
                    fileChannel.close();
                } finally {
                    j72Var.c = null;
                }
            }
            throw th6;
        }
    }

    public e6 p(int i2) {
        return (e6) ((ConcurrentHashMap) this.b).get(Integer.valueOf(i2));
    }

    public ImageView q() {
        rf5 rf5Var = (rf5) this.b;
        if (rf5Var != null) {
            return rf5Var.q.t;
        }
        return null;
    }

    public LottieAnimationView r() {
        rf5 rf5Var = (rf5) this.b;
        if (rf5Var != null) {
            return rf5Var.t;
        }
        return null;
    }

    public KeyListener s(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((b72) ((oz6) this.b).b).getClass();
        if (keyListener instanceof w73) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new w73(keyListener);
    }

    @Override // defpackage.sz2
    public void t(b bVar) {
        bVar.getClass();
        a aVar = (a) this.a;
        aVar.g.remove(bVar);
        aVar.b();
    }

    public void v(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.a).getContext().obtainStyledAttributes(attributeSet, ef8.j, i2, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            G(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public t73 w(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        oz6 oz6Var = (oz6) this.b;
        if (inputConnection == null) {
            oz6Var.getClass();
            inputConnection2 = null;
        } else {
            b72 b72Var = (b72) oz6Var.b;
            b72Var.getClass();
            if (!(inputConnection instanceof t73)) {
                inputConnection = new t73(editorInfo, inputConnection, (EditText) b72Var.b);
            }
            inputConnection2 = inputConnection;
        }
        return (t73) inputConnection2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x(ev3 ev3Var) {
        Handler handler = (Handler) this.b;
        iy4 iy4Var = (iy4) this.a;
        int i2 = ev3Var.b;
        boolean z = false;
        Object[] objArr = 0;
        if (i2 != 0) {
            handler.post(new sy0((Object) iy4Var, i2, (int) (objArr == true ? 1 : 0)));
        } else {
            handler.post(new s5(iy4Var, 10, ev3Var.a, z));
        }
    }

    public Object y() {
        Object obj;
        mna mnaVar = (mna) this.b;
        synchronized (mnaVar) {
            vs0 vs0Var = (vs0) mnaVar.d;
            if (vs0Var == null) {
                obj = null;
            } else {
                Object objPollLast = vs0Var.c.pollLast();
                if (vs0Var.c.isEmpty()) {
                    mnaVar.E(vs0Var);
                    ((SparseArray) mnaVar.c).remove(vs0Var.b);
                }
                obj = objPollLast;
            }
        }
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            ((HashSet) this.a).remove(obj);
        }
        return obj;
    }

    public void z(float[] fArr, float f, float f2) {
        float[] fArr2 = (float[]) this.b;
        c94.C(fArr2);
        c94.K(fArr2, f, f2);
        d.a(fArr, fArr2);
    }

    public /* synthetic */ j8c(Object obj, Object obj2, boolean z) {
        this.a = obj;
        this.b = obj2;
    }

    public /* synthetic */ j8c(Object obj, Object obj2) {
        this.b = obj;
        this.a = obj2;
    }

    public j8c(sr1[] sr1VarArr) {
        this.a = sr1VarArr;
        this.b = new j8c[16];
    }

    public j8c(EditText editText) {
        this.a = editText;
        this.b = new oz6(editText);
    }

    public j8c(rz8 rz8Var, h29 h29Var) {
        h29Var.getClass();
        this.b = rz8Var;
        this.a = h29Var;
    }

    public j8c(Function1 function1) {
        this.a = function1;
        this.b = new ConcurrentHashMap();
    }
}
