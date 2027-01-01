package defpackage;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.util.Pools$SimplePool;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import com.bumptech.glide.load.engine.c;
import com.facebook.react.h;
import com.facebook.react.o;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.style.RadialGradient$GradientSize$KeywordType;
import com.facebook.react.uimanager.style.RadialGradient$Shape;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.rendering.RenderingTaskPermission;
import io.bidmachine.rendering.model.EventType;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ve9 implements lf6, x13, b07, z1a, za4, nab, w5, av9, d1b {
    public static ve9 f;
    public static final nl4 g = new nl4(13);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final zra f4381h = new zra(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static ve9 f4382i;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public ve9(int i2) {
        this.a = i2;
        cg6 cg6VarE = null;
        int i3 = 1;
        int i4 = 0;
        switch (i2) {
            case 3:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new v29(i3));
                this.c = new HashMap();
                this.d = new ReferenceQueue();
                this.b = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new c6(this, i4));
                break;
            case 6:
                j8c j8cVar = new j8c();
                j8cVar.a = "https://proj-xtrace-11267653def45730d450c2c832d128d5-ap-southeast-1.ap-southeast-1.log.aliyuncs.com/rum/web/v2?workspace=default-cms-5270080652696429-ap-southeast-1&service_id=1fw35mn5y7h@516e4dc3cbb17d996bdf2";
                j8cVar.b = new ConcurrentHashMap();
                this.b = j8cVar;
                this.c = new vx();
                Pattern pattern = cg6.e;
                try {
                    cg6VarE = xz8.E("text/plain");
                    break;
                } catch (IllegalArgumentException unused) {
                }
                this.d = cg6VarE;
                this.e = a.b(new qr(18));
                break;
            case 7:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 10:
                this.b = new Pools$SimplePool(10);
                this.c = new hl9(0);
                this.d = new ArrayList();
                this.e = new HashSet();
                break;
            case 15:
                this.b = new gl7();
                this.c = new gl7();
                this.d = new vp7(1);
                break;
            case 21:
                this.b = new Object();
                this.c = new Handler(Looper.getMainLooper(), new v84(this, i3));
                break;
            case 25:
                this.b = new uy(0);
                this.c = new SparseArray();
                this.d = new w06();
                this.e = new uy(0);
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }

    public static synchronized ve9 F() {
        try {
            if (f == null) {
                f = new ve9(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    public static ve9 H() {
        if (f4382i == null) {
            f4382i = new ve9(21);
        }
        return f4382i;
    }

    public static ve9 O(Throwable th, py5 py5Var) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        ve9 ve9Var = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            ve9Var = new ve9(th2.getLocalizedMessage(), th2.getClass().getName(), py5Var.p(th2.getStackTrace()), ve9Var, 26);
        }
        return ve9Var;
    }

    public static void W(long j, HashMap map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            map.remove(arrayList.get(i2));
        }
    }

    @Override // defpackage.d1b
    public long A(lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        e05 e05VarB = jg8.j(0, loVar.b()).iterator();
        long jMax = 0;
        while (e05VarB.c) {
            int iNextInt = e05VarB.nextInt();
            jMax = Math.max(jMax, ((mo) this.b).get(iNextInt).d(loVar.a(iNextInt), loVar2.a(iNextInt), loVar3.a(iNextInt)));
        }
        return jMax;
    }

    public n2a B(x5 x5Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            n2a n2aVar = (n2a) arrayList.get(i2);
            if (n2aVar != null && n2aVar.b == x5Var) {
                return n2aVar;
            }
        }
        n2a n2aVar2 = new n2a((Context) this.c, x5Var);
        arrayList.add(n2aVar2);
        return n2aVar2;
    }

    public byte[] C() {
        Rendering.Phase.Event.EventName eventName;
        RenderingTaskPermission.Request.Builder builderNewBuilder = RenderingTaskPermission.Request.newBuilder();
        EventType eventType = (EventType) this.c;
        eventType.getClass();
        switch (r4c.a[eventType.ordinal()]) {
            case 1:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_IMPRESSION;
                break;
            case 2:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_BILLABLE_IMPRESSION;
                break;
            case 3:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_CLICK;
                break;
            case 4:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_MUTE;
                break;
            case 5:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_UNMUTE;
                break;
            case 6:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_PAUSE;
                break;
            case 7:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_RESUME;
                break;
            case 8:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_SKIP;
                break;
            case 9:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_CLOSE;
                break;
            case 10:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_START;
                break;
            case 11:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_FIRST_QUARTILE;
                break;
            case 12:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_MIDPOINT;
                break;
            case 13:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_THIRD_QUARTILE;
                break;
            case 14:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_COMPLETE;
                break;
            case 15:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_PROGRESS;
                break;
            case 16:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_USE_CUSTOM_CLOSE;
                break;
            case 17:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_SCHEDULED;
                break;
            case 18:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_NAVIGATE;
                break;
            case 19:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_EXPAND;
                break;
            case 20:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_COLLAPSE;
                break;
            case 21:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_CLICK_RESOLVED;
                break;
            case 22:
                eventName = Rendering.Phase.Event.EventName.EVENT_NAME_ON_LAYOUT_CHANGED;
                break;
            default:
                l2c.g();
                return null;
        }
        RenderingTaskPermission.Request.Builder eventSource = builderNewBuilder.setEventName(eventName).setEventSource((String) this.b);
        List<ed3> list = (List) this.e;
        list.getClass();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        for (ed3 ed3Var : list) {
            ed3Var.getClass();
            Rendering.Phase.Event.TaskBucket taskBucketBuild = Rendering.Phase.Event.TaskBucket.newBuilder().setMode(ed3Var.a.name()).setAnimationTiming(ed3Var.f).addAllStateGroups(ed3Var.b).addAllBeforeTasks(bh7.h(ed3Var.c)).addAllTasks(bh7.h(ed3Var.d)).addAllAfterTasks(bh7.h(ed3Var.e)).build();
            taskBucketBuild.getClass();
            arrayList.add(taskBucketBuild);
        }
        RenderingTaskPermission.Request.Builder builderAddAllTaskBuckets = eventSource.addAllTaskBuckets(arrayList);
        builderAddAllTaskBuckets.getClass();
        String str = (String) this.d;
        if (str != null) {
            builderAddAllTaskBuckets.setEventValue(str);
        }
        return RenderingTaskPermission.newBuilder().setRequest(builderAddAllTaskBuckets).build().toByteArray();
    }

    public synchronized ArrayList D(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.b;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            dq6 dq6Var = (dq6) obj;
            if (!arrayList.contains(dq6Var.b) && dq6Var.a.isAssignableFrom(cls)) {
                arrayList.add(dq6Var.b);
            }
        }
        return arrayList;
    }

    public synchronized Map E() {
        try {
            HashMap map = (HashMap) this.e;
            if (map != null) {
                return map;
            }
            HashMap map2 = new HashMap();
            ArrayList arrayList = (ArrayList) this.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                h hVar = (h) obj;
                if (!(hVar instanceof o)) {
                    for (ViewManager viewManager : hVar.a((es0) this.c)) {
                        map2.put(viewManager.getName(), viewManager);
                    }
                }
            }
            this.e = map2;
            return map2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized HashSet I() {
        HashSet hashSet;
        try {
            hashSet = new HashSet();
            ArrayList arrayList = (ArrayList) this.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                h hVar = (h) obj;
                if (hVar instanceof o) {
                    Collection collectionC = ((o) hVar).c((es0) this.c);
                    if (collectionC == null) {
                        r34.R((es0) this.c, "The ReactPackage called: `" + hVar.getClass().getSimpleName() + "` is returning null for getViewManagerNames(). This is violating the signature of the method. That method should be updated to return an empty collection.");
                    } else {
                        hashSet.addAll(collectionC);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return hashSet;
    }

    public ViewManager J(String str) {
        ViewManager viewManager;
        ViewManager viewManagerD;
        str.getClass();
        synchronized (this) {
            if (!((HashMap) this.d).containsKey(str)) {
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        viewManager = null;
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    h hVar = (h) obj;
                    if ((hVar instanceof o) && (viewManagerD = ((o) hVar).d((es0) this.c, str)) != null) {
                        ((HashMap) this.d).put(str, viewManagerD);
                        viewManager = viewManagerD;
                        break;
                    }
                }
            } else {
                viewManager = (ViewManager) ((HashMap) this.d).get(str);
            }
        }
        return viewManager != null ? viewManager : (ViewManager) ((HashMap) E()).get(str);
    }

    public HashSet K() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(I());
        hashSet.addAll(((HashMap) E()).keySet());
        return hashSet;
    }

    public boolean L(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        ((Boolean) this.c).booleanValue();
        return ((Boolean) this.d).booleanValue();
    }

    public boolean M(Context context) {
        if (((Boolean) this.c) == null) {
            this.c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        ((Boolean) this.c).booleanValue();
        return ((Boolean) this.c).booleanValue();
    }

    public boolean N(kh0 kh0Var) {
        so9 so9Var = (so9) this.d;
        return (so9Var == null || kh0Var == null || so9Var.a.get() != kh0Var) ? false : true;
    }

    public boolean P(int i2, ye6 ye6Var) {
        yf6 yf6Var = (yf6) this.e;
        xf6 xf6Var = (xf6) this.b;
        ye6 ye6VarB = null;
        if (ye6Var != null) {
            for (int i3 = 0; i3 < xf6Var.c.size(); i3++) {
                if (((ye6) xf6Var.c.get(i3)).d == ye6Var.d) {
                    ye6VarB = ye6Var.b(Pair.create(xf6Var.b, ye6Var.a));
                    break;
                }
            }
            if (ye6VarB == null) {
                return false;
            }
        }
        int i4 = i2 + xf6Var.d;
        v13 v13Var = (v13) this.c;
        if (v13Var.a != i4 || !iya.a(v13Var.b, ye6VarB)) {
            this.c = new v13(((v13) yf6Var.j).c, i4, ye6VarB);
        }
        v13 v13Var2 = (v13) this.d;
        if (v13Var2.a == i4 && iya.a(v13Var2.b, ye6VarB)) {
            return true;
        }
        this.d = new v13(((v13) yf6Var.k).c, i4, ye6VarB);
        return true;
    }

    public boolean Q(int i2, ye6 ye6Var) {
        ye6 ye6VarR;
        Object obj = this.b;
        ul1 ul1Var = (ul1) this.e;
        if (ye6Var != null) {
            ye6VarR = ul1Var.r(obj, ye6Var);
            if (ye6VarR == null) {
                return false;
            }
        } else {
            ye6VarR = null;
        }
        int iT = ul1Var.t(obj, i2);
        v13 v13Var = (v13) this.c;
        if (v13Var.a != iT || !iya.a(v13Var.b, ye6VarR)) {
            this.c = new v13(ul1Var.c.c, iT, ye6VarR);
        }
        v13 v13Var2 = (v13) this.d;
        if (v13Var2.a == iT && iya.a(v13Var2.b, ye6VarR)) {
            return true;
        }
        this.d = new v13(ul1Var.d.c, iT, ye6VarR);
        return true;
    }

    public yd6 R(yd6 yd6Var) {
        ul1 ul1Var = (ul1) this.e;
        Object obj = this.b;
        long j = yd6Var.c;
        long jS = ul1Var.s(obj, j);
        long j2 = yd6Var.d;
        long jS2 = ul1Var.s(obj, j2);
        return (jS == j && jS2 == j2) ? yd6Var : new yd6(yd6Var.a, yd6Var.b, jS, jS2);
    }

    public void S(kh0 kh0Var) {
        synchronized (this.b) {
            try {
                if (N(kh0Var)) {
                    so9 so9Var = (so9) this.d;
                    if (!so9Var.c) {
                        so9Var.c = true;
                        ((Handler) this.c).removeCallbacksAndMessages(so9Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a6  */
    public kotlin.Pair T(float f2, float f3, float f4, float f5, RadialGradient$GradientSize$KeywordType radialGradient$GradientSize$KeywordType) {
        Float fValueOf = Float.valueOf(0.0f);
        kotlin.Pair[] pairArr = {new kotlin.Pair(fValueOf, fValueOf), new kotlin.Pair(Float.valueOf(f4), fValueOf), new kotlin.Pair(Float.valueOf(f4), Float.valueOf(f5)), new kotlin.Pair(fValueOf, Float.valueOf(f5))};
        int i2 = 0;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(f2 - ((Number) pairArr[0].getFirst()).floatValue(), 2.0d)) + ((float) Math.pow(f3 - ((Number) pairArr[0].getSecond()).floatValue(), 2.0d)));
        boolean z = radialGradient$GradientSize$KeywordType == RadialGradient$GradientSize$KeywordType.CLOSEST_CORNER;
        for (int i3 = 1; i3 < 4; i3++) {
            float fSqrt2 = (float) Math.sqrt(((float) Math.pow(f2 - ((Number) pairArr[i3].getFirst()).floatValue(), 2.0d)) + ((float) Math.pow(f3 - ((Number) pairArr[i3].getSecond()).floatValue(), 2.0d)));
            if (z) {
                if (fSqrt2 < fSqrt) {
                    i2 = i3;
                    fSqrt = fSqrt2;
                }
            } else if (fSqrt2 > fSqrt) {
                i2 = i3;
                fSqrt = fSqrt2;
            }
        }
        if (((RadialGradient$Shape) this.b) == RadialGradient$Shape.CIRCLE) {
            return new kotlin.Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt));
        }
        kotlin.Pair pairU = U(f2, f3, f4, f5, z ? RadialGradient$GradientSize$KeywordType.CLOSEST_SIDE : RadialGradient$GradientSize$KeywordType.FARTHEST_SIDE);
        float fFloatValue = ((Number) pairArr[i2].getFirst()).floatValue() - f2;
        float fFloatValue2 = ((Number) pairArr[i2].getSecond()).floatValue() - f3;
        float fFloatValue3 = ((Number) pairU.getFirst()).floatValue() / ((Number) pairU.getSecond()).floatValue();
        if (fFloatValue3 == 0.0f || Math.abs(fFloatValue3) > Float.MAX_VALUE) {
            return new kotlin.Pair(fValueOf, fValueOf);
        }
        float fSqrt3 = (float) Math.sqrt((fFloatValue2 * fFloatValue2 * fFloatValue3 * fFloatValue3) + (fFloatValue * fFloatValue));
        return new kotlin.Pair(Float.valueOf(fSqrt3), Float.valueOf(fSqrt3 / fFloatValue3));
    }

    public kotlin.Pair U(float f2, float f3, float f4, float f5, RadialGradient$GradientSize$KeywordType radialGradient$GradientSize$KeywordType) {
        float fMax;
        float fMax2;
        float f6 = f4 - f2;
        float f7 = f5 - f3;
        RadialGradient$GradientSize$KeywordType radialGradient$GradientSize$KeywordType2 = RadialGradient$GradientSize$KeywordType.CLOSEST_SIDE;
        if (radialGradient$GradientSize$KeywordType == radialGradient$GradientSize$KeywordType2) {
            fMax = Math.min(f2, f6);
            fMax2 = Math.min(f3, f7);
        } else {
            fMax = Math.max(f2, f6);
            fMax2 = Math.max(f3, f7);
        }
        if (((RadialGradient$Shape) this.b) != RadialGradient$Shape.CIRCLE) {
            return new kotlin.Pair(Float.valueOf(fMax), Float.valueOf(fMax2));
        }
        float fMin = radialGradient$GradientSize$KeywordType == radialGradient$GradientSize$KeywordType2 ? Math.min(fMax, fMax2) : Math.max(fMax, fMax2);
        return new kotlin.Pair(Float.valueOf(fMin), Float.valueOf(fMin));
    }

    public synchronized ArrayList V() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            dq6 dq6Var = (dq6) it.next();
            if (dq6Var.a.isAssignableFrom(r94.class) && dq6Var.b.isAssignableFrom(InputStream.class)) {
                it.remove();
                arrayList.add(dq6Var.c);
            }
        }
        return arrayList;
    }

    public void X(kh0 kh0Var) {
        synchronized (this.b) {
            try {
                if (N(kh0Var)) {
                    so9 so9Var = (so9) this.d;
                    if (so9Var.c) {
                        so9Var.c = false;
                        Y(so9Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Y(so9 so9Var) {
        Handler handler = (Handler) this.c;
        int i2 = so9Var.b;
        if (i2 == -2) {
            return;
        }
        if (i2 <= 0) {
            i2 = i2 == -1 ? 1500 : 2750;
        }
        handler.removeCallbacksAndMessages(so9Var);
        handler.sendMessageDelayed(Message.obtain(handler, 0, so9Var), i2);
    }

    public nh0 Z(List list) {
        nh0 nh0Var;
        HashMap map = (HashMap) this.d;
        ArrayList arrayListK = k(list);
        if (arrayListK.size() < 2) {
            return (nh0) te6.i0(arrayListK.iterator(), null);
        }
        Collections.sort(arrayListK, new u(3));
        ArrayList arrayList = new ArrayList();
        int i2 = ((nh0) arrayListK.get(0)).c;
        for (int i3 = 0; i3 < arrayListK.size(); i3++) {
            nh0 nh0Var2 = (nh0) arrayListK.get(i3);
            if (i2 != nh0Var2.c) {
                if (arrayList.size() != 1) {
                    break;
                }
                return (nh0) arrayListK.get(0);
            }
            arrayList.add(new Pair(nh0Var2.b, Integer.valueOf(nh0Var2.d)));
        }
        nh0 nh0Var3 = (nh0) map.get(arrayList);
        if (nh0Var3 != null) {
            return nh0Var3;
        }
        List listSubList = arrayListK.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < listSubList.size(); i5++) {
            i4 += ((nh0) listSubList.get(i5)).d;
        }
        int iNextInt = ((Random) this.e).nextInt(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < listSubList.size(); i7++) {
            nh0Var = (nh0) listSubList.get(i7);
            i6 += nh0Var.d;
            if (iNextInt < i6) {
                map.put(arrayList, nh0Var);
                return nh0Var;
            }
        }
        nh0Var = (nh0) l55.E(listSubList);
        map.put(arrayList, nh0Var);
        return nh0Var;
    }

    @Override // defpackage.b07
    public void a(mz6 mz6Var) {
        zz0 zz0Var = (zz0) this.b;
        if (zz0Var.t() instanceof g67) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(((Function2) this.d).invoke((i07) this.e, mz6Var)));
        }
    }

    public void a0(String str) {
        this.b = str;
    }

    public synchronized void b(ll5 ll5Var, p93 p93Var) {
        d6 d6Var = (d6) ((HashMap) this.c).put(ll5Var, new d6(ll5Var, p93Var, (ReferenceQueue) this.d));
        if (d6Var != null) {
            d6Var.c = null;
            d6Var.clear();
        }
    }

    public void b0(String str) {
        this.c = str;
    }

    @Override // defpackage.lf6
    public void c(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var, IOException iOException, boolean z) {
        switch (this.a) {
            case 9:
                if (Q(i2, ye6Var)) {
                    ((v13) this.c).e(fw5Var, R(yd6Var), iOException, z);
                }
                break;
            default:
                if (P(i2, ye6Var)) {
                    ((v13) this.c).e(fw5Var, yd6Var, iOException, z);
                }
                break;
        }
    }

    public void c0(String str) {
        this.d = str;
    }

    @Override // defpackage.lf6
    public void d(int i2, ye6 ye6Var, yd6 yd6Var) {
        switch (this.a) {
            case 9:
                if (Q(i2, ye6Var)) {
                    ((v13) this.c).b(R(yd6Var));
                }
                break;
            default:
                if (P(i2, ye6Var)) {
                    ((v13) this.c).b(yd6Var);
                }
                break;
        }
    }

    public void d0(String str) {
        this.e = str;
    }

    @Override // defpackage.w5
    public boolean e(x5 x5Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(B(x5Var), new vh6((Context) this.c, (r2a) menuItem));
    }

    public void e0() {
        so9 so9Var = (so9) this.e;
        if (so9Var != null) {
            this.d = so9Var;
            this.e = null;
            kh0 kh0Var = (kh0) so9Var.a.get();
            if (kh0Var == null) {
                this.d = null;
            } else {
                Handler handler = mh0.z;
                handler.sendMessage(handler.obtainMessage(0, kh0Var.a));
            }
        }
    }

    @Override // defpackage.w5
    public void f(x5 x5Var) {
        ((ActionMode.Callback) this.b).onDestroyActionMode(B(x5Var));
    }

    public void f0(jja jjaVar) {
        lja ljaVar = (lja) this.b;
        jjaVar.getClass();
        kja kjaVar = (kja) jjaVar;
        Object objInvoke = ((Function1) this.d).invoke(kjaVar.b);
        if (((fja) this.e).d.d()) {
            ljaVar.d(((Function1) this.d).invoke(kjaVar.a), objInvoke, (bo3) ((Function1) this.c).invoke(jjaVar));
        } else {
            ljaVar.e(objInvoke, (bo3) ((Function1) this.c).invoke(jjaVar));
        }
    }

    @Override // defpackage.d1b
    public lo g(lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        if (((lo) this.e) == null) {
            this.e = loVar3.c();
        }
        lo loVar4 = (lo) this.e;
        if (loVar4 == null) {
            Intrinsics.h("endVelocityVector");
            throw null;
        }
        int iB = loVar4.b();
        int i2 = 0;
        while (true) {
            lo loVar5 = (lo) this.e;
            if (i2 >= iB) {
                if (loVar5 != null) {
                    return loVar5;
                }
                Intrinsics.h("endVelocityVector");
                throw null;
            }
            if (loVar5 == null) {
                Intrinsics.h("endVelocityVector");
                throw null;
            }
            loVar5.e(((mo) this.b).get(i2).e(loVar.a(i2), loVar2.a(i2), loVar3.a(i2)), i2);
            i2++;
        }
    }

    public void g0() {
        int itemCount;
        gb6 gb6Var = (gb6) this.c;
        e1b e1bVar = (e1b) this.b;
        ViewPager2 viewPager2 = (ViewPager2) this.e;
        int i2 = R.id.accessibilityActionPageLeft;
        d7b.l(R.id.accessibilityActionPageLeft, viewPager2);
        d7b.i(0, viewPager2);
        d7b.l(R.id.accessibilityActionPageRight, viewPager2);
        d7b.i(0, viewPager2);
        d7b.l(R.id.accessibilityActionPageUp, viewPager2);
        d7b.i(0, viewPager2);
        d7b.l(R.id.accessibilityActionPageDown, viewPager2);
        d7b.i(0, viewPager2);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.r) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.d < itemCount - 1) {
                d7b.m(viewPager2, new f4(R.id.accessibilityActionPageDown, (String) null), null, e1bVar);
            }
            if (viewPager2.d > 0) {
                d7b.m(viewPager2, new f4(R.id.accessibilityActionPageUp, (String) null), null, gb6Var);
                return;
            }
            return;
        }
        boolean z = viewPager2.g.getLayoutDirection() == 1;
        int i3 = z ? 16908360 : 16908361;
        if (z) {
            i2 = 16908361;
        }
        if (viewPager2.d < itemCount - 1) {
            d7b.m(viewPager2, new f4(i3, (String) null), null, e1bVar);
        }
        if (viewPager2.d > 0) {
            d7b.m(viewPager2, new f4(i2, (String) null), null, gb6Var);
        }
    }

    @Override // defpackage.av9
    public Object getValue() {
        f0(((fja) this.e).d.c());
        return ((lja) this.b).f3568h.getValue();
    }

    public synchronized void h(Class cls, Class cls2, rl6 rl6Var) {
        dq6 dq6Var = new dq6(cls, cls2, rl6Var);
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.add(arrayList.size(), dq6Var);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:60:0x010c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0146  */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:79:0x0168 A[SYNTHETIC] */
    @Override // defpackage.za4
    public Shader i(float f2, float f3) {
        float fA;
        float f4;
        w34 w34Var;
        ve9 ve9Var;
        kotlin.Pair pairT;
        vq5 vq5Var;
        LengthPercentageType lengthPercentageType;
        LengthPercentageType lengthPercentageType2;
        float fU;
        vq5 vq5Var2;
        float fU2;
        float fFloatValue;
        float fFloatValue2;
        ArrayList arrayListN;
        int size;
        int i2;
        int i3;
        RadialGradient radialGradient;
        Object obj;
        int i4;
        Integer num;
        RadialGradient$GradientSize$KeywordType radialGradient$GradientSize$KeywordType;
        int i5;
        RadialGradient$Shape radialGradient$Shape = (RadialGradient$Shape) this.b;
        float f5 = f2 / 2.0f;
        float fA2 = f3 / 2.0f;
        ve9 ve9Var2 = (ve9) this.d;
        vq5 vq5Var3 = (vq5) ve9Var2.b;
        if (vq5Var3 != null) {
            fA2 = vq5Var3.b == LengthPercentageType.PERCENT ? vq5Var3.a(f3) : jr0.U(vq5Var3.a(f3));
        } else {
            vq5 vq5Var4 = (vq5) ve9Var2.e;
            if (vq5Var4 != null) {
                fA2 = f3 - (vq5Var4.b == LengthPercentageType.PERCENT ? vq5Var4.a(f3) : jr0.U(vq5Var4.a(f3)));
            }
        }
        float f6 = fA2;
        vq5 vq5Var5 = (vq5) ve9Var2.c;
        if (vq5Var5 == null) {
            vq5 vq5Var6 = (vq5) ve9Var2.d;
            if (vq5Var6 != null) {
                fA = f2 - (vq5Var6.b == LengthPercentageType.PERCENT ? vq5Var6.a(f2) : jr0.U(vq5Var6.a(f2)));
            }
            f4 = f5;
            w34Var = (w34) this.c;
            if (w34Var instanceof yf8) {
                radialGradient$GradientSize$KeywordType = ((yf8) w34Var).m;
                i5 = bg8.$EnumSwitchMapping$0[radialGradient$GradientSize$KeywordType.ordinal()];
                if (i5 != 1 || i5 == 2) {
                    ve9Var = this;
                    pairT = ve9Var.U(f4, f6, f2, f3, radialGradient$GradientSize$KeywordType);
                } else {
                    if (i5 != 3 && i5 != 4) {
                        l2c.g();
                        return null;
                    }
                    ve9Var = this;
                    pairT = ve9Var.T(f4, f6, f2, f3, radialGradient$GradientSize$KeywordType);
                }
            } else {
                ve9Var = this;
                if (w34Var instanceof xf8) {
                    xf8 xf8Var = (xf8) w34Var;
                    vq5Var = xf8Var.m;
                    lengthPercentageType = vq5Var.b;
                    lengthPercentageType2 = LengthPercentageType.PERCENT;
                    if (lengthPercentageType == lengthPercentageType2) {
                        fU = vq5Var.a(f2);
                    } else {
                        fU = jr0.U(vq5Var.a(f2));
                    }
                    vq5Var2 = xf8Var.n;
                    if (vq5Var2.b == lengthPercentageType2) {
                        fU2 = vq5Var2.a(f3);
                    } else {
                        fU2 = jr0.U(vq5Var2.a(f3));
                    }
                    if (radialGradient$Shape == RadialGradient$Shape.CIRCLE) {
                        float fMax = Math.max(fU, fU2);
                        pairT = new kotlin.Pair(Float.valueOf(fMax), Float.valueOf(fMax));
                    } else {
                        pairT = new kotlin.Pair(Float.valueOf(fU), Float.valueOf(fU2));
                    }
                } else {
                    pairT = ve9Var.T(f4, f6, f2, f3, RadialGradient$GradientSize$KeywordType.FARTHEST_CORNER);
                }
            }
            fFloatValue = ((Number) pairT.component1()).floatValue();
            fFloatValue2 = ((Number) pairT.component2()).floatValue();
            arrayListN = n39.n((ArrayList) ve9Var.e, Math.max(fFloatValue, fFloatValue2));
            int[] iArr = new int[arrayListN.size()];
            float[] fArr = new float[arrayListN.size()];
            size = arrayListN.size();
            i2 = 0;
            i3 = 0;
            while (i3 < size) {
                obj = arrayListN.get(i3);
                i3++;
                i4 = i2 + 1;
                if (i2 >= 0) {
                    cd1.n();
                    throw null;
                }
                v78 v78Var = (v78) obj;
                num = v78Var.a;
                Float f7 = v78Var.b;
                if (num == null && f7 != null) {
                    iArr[i2] = num.intValue();
                    fArr[i2] = f7.floatValue();
                }
                i2 = i4;
            }
            radialGradient = new RadialGradient(f4, f6, Math.max(fFloatValue, 1.0E-5f), iArr, fArr, Shader.TileMode.CLAMP);
            if (radialGradient$Shape != RadialGradient$Shape.CIRCLE && !tv.o(fFloatValue, fFloatValue2)) {
                Matrix matrix = new Matrix();
                matrix.setScale(1.0f, fFloatValue2 / fFloatValue, f4, f6);
                radialGradient.setLocalMatrix(matrix);
            }
            return radialGradient;
        }
        fA = vq5Var5.b == LengthPercentageType.PERCENT ? vq5Var5.a(f2) : jr0.U(vq5Var5.a(f2));
        f5 = fA;
        f4 = f5;
        w34Var = (w34) this.c;
        if (w34Var instanceof yf8) {
            radialGradient$GradientSize$KeywordType = ((yf8) w34Var).m;
            i5 = bg8.$EnumSwitchMapping$0[radialGradient$GradientSize$KeywordType.ordinal()];
            if (i5 != 1) {
                ve9Var = this;
                pairT = ve9Var.U(f4, f6, f2, f3, radialGradient$GradientSize$KeywordType);
            } else {
                ve9Var = this;
                pairT = ve9Var.U(f4, f6, f2, f3, radialGradient$GradientSize$KeywordType);
            }
        } else {
            ve9Var = this;
            if (w34Var instanceof xf8) {
                xf8 xf8Var2 = (xf8) w34Var;
                vq5Var = xf8Var2.m;
                lengthPercentageType = vq5Var.b;
                lengthPercentageType2 = LengthPercentageType.PERCENT;
                if (lengthPercentageType == lengthPercentageType2) {
                    fU = vq5Var.a(f2);
                } else {
                    fU = jr0.U(vq5Var.a(f2));
                }
                vq5Var2 = xf8Var2.n;
                if (vq5Var2.b == lengthPercentageType2) {
                    fU2 = vq5Var2.a(f3);
                } else {
                    fU2 = jr0.U(vq5Var2.a(f3));
                }
                if (radialGradient$Shape == RadialGradient$Shape.CIRCLE) {
                    float fMax2 = Math.max(fU, fU2);
                    pairT = new kotlin.Pair(Float.valueOf(fMax2), Float.valueOf(fMax2));
                } else {
                    pairT = new kotlin.Pair(Float.valueOf(fU), Float.valueOf(fU2));
                }
            } else {
                pairT = ve9Var.T(f4, f6, f2, f3, RadialGradient$GradientSize$KeywordType.FARTHEST_CORNER);
            }
        }
        fFloatValue = ((Number) pairT.component1()).floatValue();
        fFloatValue2 = ((Number) pairT.component2()).floatValue();
        arrayListN = n39.n((ArrayList) ve9Var.e, Math.max(fFloatValue, fFloatValue2));
        int[] iArr2 = new int[arrayListN.size()];
        float[] fArr2 = new float[arrayListN.size()];
        size = arrayListN.size();
        i2 = 0;
        i3 = 0;
        while (i3 < size) {
            obj = arrayListN.get(i3);
            i3++;
            i4 = i2 + 1;
            if (i2 >= 0) {
                cd1.n();
                throw null;
            }
            v78 v78Var2 = (v78) obj;
            num = v78Var2.a;
            Float f8 = v78Var2.b;
            if (num == null) {
            }
            i2 = i4;
        }
        radialGradient = new RadialGradient(f4, f6, Math.max(fFloatValue, 1.0E-5f), iArr2, fArr2, Shader.TileMode.CLAMP);
        if (radialGradient$Shape != RadialGradient$Shape.CIRCLE) {
            Matrix matrix2 = new Matrix();
            matrix2.setScale(1.0f, fFloatValue2 / fFloatValue, f4, f6);
            radialGradient.setLocalMatrix(matrix2);
        }
        return radialGradient;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0092  */
    @Override // defpackage.z1a
    public void j(byte[] bArr, int i2, int i3, y1a y1aVar, xo1 xo1Var) {
        int[] iArr;
        ArrayList arrayList;
        ax1 ax1Var;
        int i4;
        int i5;
        int iT;
        int i6;
        int i7;
        int iW;
        vp7 vp7Var = (vp7) this.d;
        gl7 gl7Var = (gl7) this.c;
        gl7 gl7Var2 = (gl7) this.b;
        gl7Var2.D(bArr, i2 + i3);
        gl7Var2.F(i2);
        if (((Inflater) this.e) == null) {
            this.e = new Inflater();
        }
        Inflater inflater = (Inflater) this.e;
        int i8 = jya.a;
        if (gl7Var2.a() > 0 && (gl7Var2.a[gl7Var2.b] & 255) == 120 && jya.I(gl7Var2, gl7Var, inflater)) {
            gl7Var2.D(gl7Var.a, gl7Var.c);
        }
        int i9 = 0;
        vp7Var.c = 0;
        int[] iArr2 = vp7Var.a;
        gl7 gl7Var3 = (gl7) vp7Var.f4401i;
        vp7Var.d = 0;
        vp7Var.e = 0;
        vp7Var.f = 0;
        vp7Var.g = 0;
        vp7Var.f4400h = 0;
        gl7Var3.C(0);
        vp7Var.b = false;
        ArrayList arrayList2 = new ArrayList();
        while (gl7Var2.a() >= 3) {
            int i10 = gl7Var2.c;
            int iT2 = gl7Var2.t();
            int iZ = gl7Var2.z();
            int i11 = gl7Var2.b + iZ;
            if (i11 > i10) {
                gl7Var2.F(i10);
                i4 = i9;
                iArr = iArr2;
                arrayList = arrayList2;
                ax1Var = null;
            } else {
                char c = 128;
                if (iT2 != 128) {
                    switch (iT2) {
                        case 20:
                            if (iZ % 5 == 2) {
                                gl7Var2.G(2);
                                Arrays.fill(iArr2, i9);
                                int i12 = iZ / 5;
                                int i13 = i9;
                                while (i13 < i12) {
                                    int iT3 = gl7Var2.t();
                                    char c2 = c;
                                    double dT = gl7Var2.t();
                                    double dT2 = gl7Var2.t() - 128;
                                    int[] iArr3 = iArr2;
                                    double dT3 = gl7Var2.t() - 128;
                                    iArr3[iT3] = jya.h((int) ((dT3 * 1.772d) + dT), 0, 255) | (gl7Var2.t() << 24) | (jya.h((int) ((1.402d * dT2) + dT), 0, 255) << 16) | (jya.h((int) ((dT - (0.34414d * dT3)) - (dT2 * 0.71414d)), 0, 255) << 8);
                                    i13++;
                                    arrayList2 = arrayList2;
                                    c = c2;
                                    iArr2 = iArr3;
                                }
                                iArr = iArr2;
                                arrayList = arrayList2;
                                vp7Var.b = true;
                            } else {
                                iArr = iArr2;
                                arrayList = arrayList2;
                            }
                            break;
                        case 21:
                            if (iZ >= 4) {
                                gl7Var2.G(3);
                                int i14 = iZ - 4;
                                if (((128 & gl7Var2.t()) != 0 ? 1 : i9) == 0) {
                                    i6 = gl7Var3.b;
                                    i7 = gl7Var3.c;
                                    if (i6 < i7 && i14 > 0) {
                                        int iMin = Math.min(i14, i7 - i6);
                                        gl7Var2.e(gl7Var3.a, i6, iMin);
                                        gl7Var3.F(i6 + iMin);
                                    }
                                } else if (i14 >= 7 && (iW = gl7Var2.w()) >= 4) {
                                    vp7Var.g = gl7Var2.z();
                                    vp7Var.f4400h = gl7Var2.z();
                                    gl7Var3.C(iW - 4);
                                    i14 = iZ - 11;
                                    i6 = gl7Var3.b;
                                    i7 = gl7Var3.c;
                                    if (i6 < i7) {
                                        int iMin2 = Math.min(i14, i7 - i6);
                                        gl7Var2.e(gl7Var3.a, i6, iMin2);
                                        gl7Var3.F(i6 + iMin2);
                                    }
                                }
                            }
                            iArr = iArr2;
                            arrayList = arrayList2;
                            break;
                        case 22:
                            if (iZ >= 19) {
                                vp7Var.c = gl7Var2.z();
                                vp7Var.d = gl7Var2.z();
                                gl7Var2.G(11);
                                vp7Var.e = gl7Var2.z();
                                vp7Var.f = gl7Var2.z();
                            }
                            iArr = iArr2;
                            arrayList = arrayList2;
                            break;
                        default:
                            iArr = iArr2;
                            arrayList = arrayList2;
                            break;
                    }
                    i4 = 0;
                    ax1Var = null;
                } else {
                    iArr = iArr2;
                    arrayList = arrayList2;
                    if (vp7Var.c == 0 || vp7Var.d == 0 || vp7Var.g == 0 || vp7Var.f4400h == 0 || (i5 = gl7Var3.c) == 0 || gl7Var3.b != i5 || !vp7Var.b) {
                        ax1Var = null;
                    } else {
                        gl7Var3.F(0);
                        int i15 = vp7Var.g * vp7Var.f4400h;
                        int[] iArr4 = new int[i15];
                        int i16 = 0;
                        while (i16 < i15) {
                            int iT4 = gl7Var3.t();
                            if (iT4 != 0) {
                                iT = i16 + 1;
                                iArr4[i16] = iArr[iT4];
                            } else {
                                int iT5 = gl7Var3.t();
                                if (iT5 != 0) {
                                    iT = ((iT5 & 64) == 0 ? iT5 & 63 : ((iT5 & 63) << 8) | gl7Var3.t()) + i16;
                                    Arrays.fill(iArr4, i16, iT, (iT5 & 128) == 0 ? iArr[0] : iArr[gl7Var3.t()]);
                                }
                            }
                            i16 = iT;
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr4, vp7Var.g, vp7Var.f4400h, Bitmap.Config.ARGB_8888);
                        float f2 = vp7Var.e;
                        float f3 = vp7Var.c;
                        float f4 = f2 / f3;
                        float f5 = vp7Var.f;
                        float f6 = vp7Var.d;
                        ax1Var = new ax1(null, null, null, bitmapCreateBitmap, f5 / f6, 0, 0, f4, 0, Integer.MIN_VALUE, -3.4028235E38f, vp7Var.g / f3, vp7Var.f4400h / f6, false, -16777216, Integer.MIN_VALUE, 0.0f);
                    }
                    i4 = 0;
                    vp7Var.c = 0;
                    vp7Var.d = 0;
                    vp7Var.e = 0;
                    vp7Var.f = 0;
                    vp7Var.g = 0;
                    vp7Var.f4400h = 0;
                    gl7Var3.C(0);
                    vp7Var.b = false;
                }
                gl7Var2.F(i11);
            }
            arrayList2 = arrayList;
            if (ax1Var != null) {
                arrayList2.add(ax1Var);
            }
            i9 = i4;
            iArr2 = iArr;
        }
        xo1Var.accept(new gx1(arrayList2, C.TIME_UNSET, C.TIME_UNSET));
    }

    public ArrayList k(List list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = (HashMap) this.b;
        W(jElapsedRealtime, map);
        HashMap map2 = (HashMap) this.c;
        W(jElapsedRealtime, map2);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            nh0 nh0Var = (nh0) list.get(i2);
            if (!map.containsKey(nh0Var.b) && !map2.containsKey(Integer.valueOf(nh0Var.c))) {
                arrayList.add(nh0Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.d1b
    public lo l(long j, lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        if (((lo) this.d) == null) {
            this.d = loVar3.c();
        }
        lo loVar4 = (lo) this.d;
        if (loVar4 == null) {
            Intrinsics.h("velocityVector");
            throw null;
        }
        int iB = loVar4.b();
        int i2 = 0;
        while (true) {
            lo loVar5 = (lo) this.d;
            if (i2 >= iB) {
                if (loVar5 != null) {
                    return loVar5;
                }
                Intrinsics.h("velocityVector");
                throw null;
            }
            if (loVar5 == null) {
                Intrinsics.h("velocityVector");
                throw null;
            }
            loVar5.e(((mo) this.b).get(i2).b(j, loVar.a(i2), loVar2.a(i2), loVar3.a(i2)), i2);
            i2++;
        }
    }

    @Override // defpackage.w5
    public boolean n(x5 x5Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        n2a n2aVarB = B(x5Var);
        hl9 hl9Var = (hl9) this.e;
        Menu gi6Var = (Menu) hl9Var.get(menu);
        if (gi6Var == null) {
            gi6Var = new gi6((Context) this.c, (hh6) menu);
            hl9Var.put(menu, gi6Var);
        }
        return callback.onCreateActionMode(n2aVarB, gi6Var);
    }

    @Override // defpackage.d1b
    public lo o(long j, lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        if (((lo) this.c) == null) {
            this.c = loVar.c();
        }
        lo loVar4 = (lo) this.c;
        if (loVar4 == null) {
            Intrinsics.h("valueVector");
            throw null;
        }
        int iB = loVar4.b();
        int i2 = 0;
        while (true) {
            lo loVar5 = (lo) this.c;
            if (i2 >= iB) {
                if (loVar5 != null) {
                    return loVar5;
                }
                Intrinsics.h("valueVector");
                throw null;
            }
            if (loVar5 == null) {
                Intrinsics.h("valueVector");
                throw null;
            }
            loVar5.e(((mo) this.b).get(i2).f(j, loVar.a(i2), loVar2.a(i2), loVar3.a(i2)), i2);
            i2++;
        }
    }

    @Override // defpackage.b07
    public void onSuccess(Object obj) {
        zz0 zz0Var = (zz0) this.b;
        if (zz0Var.t() instanceof g67) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(((Function2) this.c).invoke((i07) this.e, obj)));
        }
    }

    @Override // defpackage.w5
    public boolean p(x5 x5Var, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        n2a n2aVarB = B(x5Var);
        hl9 hl9Var = (hl9) this.e;
        Menu gi6Var = (Menu) hl9Var.get(menu);
        if (gi6Var == null) {
            gi6Var = new gi6((Context) this.c, (hh6) menu);
            hl9Var.put(menu, gi6Var);
        }
        return callback.onPrepareActionMode(n2aVarB, gi6Var);
    }

    @Override // defpackage.z1a
    public int q() {
        return 2;
    }

    public synchronized ql6 r(Class cls, Class cls2) {
        int i2;
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            boolean z = false;
            int i3 = 0;
            while (true) {
                i2 = 1;
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList2.get(i3);
                i3++;
                dq6 dq6Var = (dq6) obj;
                if (((HashSet) this.d).contains(dq6Var)) {
                    z = true;
                } else {
                    if (!dq6Var.a.isAssignableFrom(cls) || !dq6Var.b.isAssignableFrom(cls2)) {
                        i2 = 0;
                    }
                    if (i2 != 0) {
                        ((HashSet) this.d).add(dq6Var);
                        arrayList.add(dq6Var.c.a(this));
                        ((HashSet) this.d).remove(dq6Var);
                    }
                }
            }
            if (arrayList.size() > 1) {
                nl4 nl4Var = (nl4) this.c;
                i93 i93Var = (i93) this.e;
                nl4Var.getClass();
                return new f00(i2, arrayList, i93Var);
            }
            if (arrayList.size() == 1) {
                return (ql6) arrayList.get(0);
            }
            if (!z) {
                throw new Registry$NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f4381h;
        } catch (Throwable th) {
            ((HashSet) this.d).clear();
            throw th;
        }
    }

    @Override // defpackage.lf6
    public void s(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var) {
        switch (this.a) {
            case 9:
                if (Q(i2, ye6Var)) {
                    ((v13) this.c).f(fw5Var, R(yd6Var));
                }
                break;
            default:
                if (P(i2, ye6Var)) {
                    ((v13) this.c).f(fw5Var, yd6Var);
                }
                break;
        }
    }

    public synchronized ArrayList t(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                dq6 dq6Var = (dq6) obj;
                if (!((HashSet) this.d).contains(dq6Var) && dq6Var.a.isAssignableFrom(cls)) {
                    ((HashSet) this.d).add(dq6Var);
                    arrayList.add(dq6Var.c.a(this));
                    ((HashSet) this.d).remove(dq6Var);
                }
            }
        } catch (Throwable th) {
            ((HashSet) this.d).clear();
            throw th;
        }
        return arrayList;
    }

    @Override // defpackage.lf6
    public void u(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var) {
        switch (this.a) {
            case 9:
                if (Q(i2, ye6Var)) {
                    ((v13) this.c).c(fw5Var, R(yd6Var));
                }
                break;
            default:
                if (P(i2, ye6Var)) {
                    ((v13) this.c).c(fw5Var, yd6Var);
                }
                break;
        }
    }

    @Override // defpackage.lf6
    public void v(int i2, ye6 ye6Var, fw5 fw5Var, yd6 yd6Var) {
        switch (this.a) {
            case 9:
                if (Q(i2, ye6Var)) {
                    ((v13) this.c).d(fw5Var, R(yd6Var));
                }
                break;
            default:
                if (P(i2, ye6Var)) {
                    ((v13) this.c).d(fw5Var, yd6Var);
                }
                break;
        }
    }

    public boolean w(so9 so9Var, int i2) {
        kh0 kh0Var = (kh0) so9Var.a.get();
        if (kh0Var == null) {
            return false;
        }
        ((Handler) this.c).removeCallbacksAndMessages(so9Var);
        Handler handler = mh0.z;
        handler.sendMessage(handler.obtainMessage(1, i2, 0, kh0Var.a));
        return true;
    }

    public void x(d6 d6Var) {
        fw8 fw8Var;
        synchronized (this) {
            ((HashMap) this.c).remove(d6Var.a);
            if (d6Var.b && (fw8Var = d6Var.c) != null) {
                ((c) this.e).d(d6Var.a, new p93(fw8Var, true, false, d6Var.a, (c) this.e));
            }
        }
    }

    public void y(List list, dt8 dt8Var, qv0 qv0Var) {
        Object objH;
        dt8Var.getClass();
        if (list.isEmpty()) {
            qv0Var.invoke(Boolean.TRUE);
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            yi5 yi5Var = (yi5) CollectionsKt.P(list);
            j8c j8cVar = (j8c) this.b;
            String str = yi5Var.g;
            String str2 = (String) j8cVar.a;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) j8cVar.b;
            if (str != null && !StringsKt.V(str)) {
                String str3 = (String) concurrentHashMap.get(str);
                if (str3 != null) {
                    str2 = str3;
                } else {
                    Lazy lazy = kj8.a;
                    Object objB = kj8.b("jsError.endpoint.".concat(str));
                    if (((String) objB).length() == 0) {
                        objB = null;
                    }
                    str3 = (String) objB;
                    if (str3 != null && (str2 = (String) concurrentHashMap.putIfAbsent(str, str3)) == null) {
                        str2 = str3;
                    }
                }
            }
            ((vx) this.c).getClass();
            String string = vx.a(list, dt8Var, str2).toString();
            string.getClass();
            zy5.a.f("CMSRN-JsError-Arms", "POST " + str2 + " (" + list.size() + " event(s))");
            mu8 mu8Var = new mu8();
            mu8Var.h(str2);
            su8 su8Var = tu8.Companion;
            cg6 cg6Var = (cg6) this.d;
            su8Var.getClass();
            mu8Var.f(su8.b(string, cg6Var), "POST");
            ou8 ou8VarB = mu8Var.b();
            jd7 jd7Var = (jd7) ((Lazy) this.e).getValue();
            jd7Var.getClass();
            new RealCall(jd7Var, ou8VarB, false).enqueue(new cf(qv0Var, 1));
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.e("CMSRN-JsError-Arms", jl5.h("deliver build/send error: ", thM809exceptionOrNullimpl.getMessage()));
            qv0Var.invoke(Boolean.FALSE);
        }
    }

    public void z(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            my5.h("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((hl9) this.c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                z(arrayList2.get(i2), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public /* synthetic */ ve9(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public ve9(EventType eventType, String str, String str2, List list) {
        this.a = 4;
        eventType.getClass();
        str.getClass();
        list.getClass();
        this.c = eventType;
        this.b = str;
        this.d = str2;
        this.e = list;
    }

    public ve9(i93 i93Var) {
        this.a = 1;
        this.b = new ArrayList();
        this.d = new HashSet();
        this.e = i93Var;
        this.c = g;
    }

    public ve9(ArrayList arrayList, lca lcaVar, a36 a36Var, ContentResolver contentResolver) {
        this.a = 2;
        this.b = lcaVar;
        this.c = a36Var;
        this.d = contentResolver;
        this.e = arrayList;
    }

    public ve9(Typeface typeface, bk6 bk6Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        this.a = 13;
        this.e = typeface;
        this.b = bk6Var;
        this.d = new ek6(1024);
        int iA = bk6Var.a(6);
        if (iA != 0) {
            int i6 = iA + bk6Var.a;
            i2 = ((ByteBuffer) bk6Var.d).getInt(((ByteBuffer) bk6Var.d).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        this.c = new char[i2 * 2];
        int iA2 = bk6Var.a(6);
        if (iA2 != 0) {
            int i7 = iA2 + bk6Var.a;
            i3 = ((ByteBuffer) bk6Var.d).getInt(((ByteBuffer) bk6Var.d).getInt(i7) + i7);
        } else {
            i3 = 0;
        }
        for (int i8 = 0; i8 < i3; i8++) {
            bna bnaVar = new bna(this, i8);
            ak6 ak6VarB = bnaVar.b();
            int iA3 = ak6VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) ak6VarB.d).getInt(iA3 + ak6VarB.a) : 0, (char[]) this.c, i8 * 2);
            ak6 ak6VarB2 = bnaVar.b();
            int iA4 = ak6VarB2.a(16);
            if (iA4 != 0) {
                int i9 = iA4 + ak6VarB2.a;
                i4 = ((ByteBuffer) ak6VarB2.d).getInt(((ByteBuffer) ak6VarB2.d).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            abc.n("invalid metadata codepoint length", i4 > 0);
            ek6 ek6Var = (ek6) this.d;
            ak6 ak6VarB3 = bnaVar.b();
            int iA5 = ak6VarB3.a(16);
            if (iA5 != 0) {
                int i10 = iA5 + ak6VarB3.a;
                i5 = ((ByteBuffer) ak6VarB3.d).getInt(((ByteBuffer) ak6VarB3.d).getInt(i10) + i10);
            } else {
                i5 = 0;
            }
            ek6Var.a(bnaVar, 0, i5 - 1);
        }
    }

    public ve9(Context context, ActionMode.Callback callback) {
        this.a = 23;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new hl9(0);
    }

    public ve9(zz0 zz0Var, Function2 function2, Function2 function3) {
        this.a = 11;
        function2.getClass();
        function3.getClass();
        this.b = zz0Var;
        this.c = function2;
        this.d = function3;
    }

    public ve9(ul1 ul1Var, Object obj) {
        this.a = 9;
        this.e = ul1Var;
        int i2 = 0;
        ye6 ye6Var = null;
        this.c = new v13(ul1Var.c.c, i2, ye6Var);
        this.d = new v13(ul1Var.d.c, i2, ye6Var);
        this.b = obj;
    }

    public ve9(ImmutableList immutableList, hu6 hu6Var, ee6 ee6Var, hu6 hu6Var2) {
        this.a = 14;
        this.b = immutableList != null ? ImmutableList.copyOf((Collection) immutableList) : ImmutableList.of();
        this.c = hu6Var;
        this.d = ee6Var;
        this.e = hu6Var2;
    }

    public ve9(ArrayList arrayList, es0 es0Var) {
        this.a = 20;
        this.b = arrayList;
        this.c = es0Var;
        this.d = new HashMap();
    }

    public ve9(yf6 yf6Var, xf6 xf6Var) {
        this.a = 12;
        this.e = yf6Var;
        this.c = (v13) yf6Var.j;
        this.d = (v13) yf6Var.k;
        this.b = xf6Var;
    }

    public ve9(fja fjaVar, lja ljaVar, Function1 function1, Function1 function2) {
        this.a = 24;
        function1.getClass();
        this.e = fjaVar;
        this.b = ljaVar;
        this.c = function1;
        this.d = function2;
    }

    public ve9(mo moVar) {
        this.a = 28;
        this.b = moVar;
    }

    public ve9(iq3 iq3Var) {
        this.a = 28;
        this.b = new e1b(iq3Var, 0);
    }

    public ve9(xga xgaVar, boolean[] zArr) {
        this.a = 17;
        this.b = xgaVar;
        this.c = zArr;
        int i2 = xgaVar.a;
        this.d = new boolean[i2];
        this.e = new boolean[i2];
    }

    public ve9(wga wgaVar, boolean[] zArr) {
        this.a = 16;
        this.b = wgaVar;
        this.c = zArr;
        int i2 = wgaVar.a;
        this.d = new boolean[i2];
        this.e = new boolean[i2];
    }

    public ve9(ViewPager2 viewPager2) {
        this.a = 29;
        this.e = viewPager2;
        this.b = new e1b(this, 1);
        this.c = new gb6(this);
    }
}
