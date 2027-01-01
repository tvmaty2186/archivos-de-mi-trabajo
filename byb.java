package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.SparseArray;
import com.google.android.gms.measurement.internal.zzog;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.bidmachine.ExtraParamsManager;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.SessionManager;
import io.bidmachine.protobuf.AdNetwork;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.t;
import io.bidmachine.x;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class byb implements ud3, zzb, yz6, OnCompleteListener, Continuation {
    public final Object a;
    public final Object b;

    public byb(yw ywVar, py5 py5Var) {
        this.b = py5Var;
        ywVar.a.zza(new wcc(this));
        this.a = new HashSet();
    }

    public int a(Bitmap bitmap, Rect rect) {
        w4c w4cVar = (w4c) this.a;
        bitmap.getClass();
        rect.getClass();
        Rect rect2 = new Rect(Math.max(0, rect.left), Math.max(0, rect.top), Math.min(bitmap.getWidth(), rect.right), Math.min(bitmap.getHeight(), rect.bottom));
        if (rect2.isEmpty()) {
            rect2 = null;
        }
        if (rect2 == null) {
            return w4cVar.a;
        }
        ((p57) this.b).getClass();
        int[] iArrE = p57.e(bitmap, rect2);
        int iWidth = rect2.width();
        int iHeight = rect2.height();
        int i2 = w4cVar.b;
        int iC = m96.c(r34.v(w4cVar.c, w4cVar.d, (iWidth * iHeight) / (i2 * i2)));
        int i3 = bitmap.hasAlpha() ? 4 : 3;
        float[] fArr = new float[i3];
        int length = iArrE.length - 1;
        if (iC <= 0) {
            zg0.p(ij6.o("Step must be positive, was: ", iC, '.'));
            return 0;
        }
        int iT = ki1.t(0, length, iC);
        long j = 0;
        if (iT >= 0) {
            int i4 = 0;
            while (true) {
                int i5 = iArrE[i4];
                fArr[0] = x20.H(i5) + fArr[0];
                fArr[1] = x20.z(i5) + fArr[1];
                fArr[2] = x20.d(i5) + fArr[2];
                if (i3 > 3) {
                    fArr[3] = ofa.a(i5) + fArr[3];
                }
                j++;
                if (i4 == iT) {
                    break;
                }
                i4 += iC;
            }
        }
        float f = j;
        float f2 = fArr[0] / f;
        float f3 = fArr[1] / f;
        float f4 = fArr[2] / f;
        Float fValueOf = 3 < i3 ? Float.valueOf(fArr[3]) : null;
        return x20.N(f2, f3, f4, fValueOf != null ? Float.valueOf(fValueOf.floatValue() / f) : null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    public void c(Throwable th) {
        int i2;
        zzog zzogVar = (zzog) this.a;
        bfc bfcVar = (bfc) this.b;
        bfcVar.I();
        bfcVar.j = false;
        oec oecVar = (oec) bfcVar.b;
        int i3 = 1;
        if (oecVar.g.R(null, vbc.T0)) {
            String message = th.getMessage();
            bfcVar.o = false;
            if (message == null) {
                i2 = 2;
            } else if ((th instanceof IllegalStateException) || message.contains("garbage collected") || th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                if (message.contains("Background")) {
                    bfcVar.o = true;
                }
                i2 = 1;
            } else if (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) {
                i2 = 2;
            } else {
                i2 = 3;
            }
        } else {
            i2 = 2;
        }
        int i4 = i2 - 1;
        if (i4 == 0) {
            bfcVar.zzj().j.c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", odc.O(oecVar.j().P()), odc.O(th.toString()));
            bfcVar.k = 1;
            bfcVar.d0().add(zzogVar);
            return;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                return;
            }
            bfcVar.zzj().g.c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", odc.O(oecVar.j().P()), th);
            e();
            bfcVar.k = 1;
            bfcVar.i0();
            return;
        }
        bfcVar.d0().add(zzogVar);
        if (bfcVar.k > ((Integer) vbc.q0.a(null)).intValue()) {
            bfcVar.k = 1;
            bfcVar.zzj().j.c("registerTriggerAsync failed. May try later. App ID, throwable", odc.O(oecVar.j().P()), odc.O(th.toString()));
            return;
        }
        bfcVar.zzj().j.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", odc.O(oecVar.j().P()), odc.O(String.valueOf(bfcVar.k)), odc.O(th.toString()));
        int i5 = bfcVar.k;
        if (bfcVar.l == null) {
            bfcVar.l = new ifc(bfcVar, oecVar, i3);
        }
        bfcVar.l.b(((long) i5) * 1000);
        bfcVar.k <<= 1;
    }

    @Override // defpackage.ud3
    public void d(t78 t78Var) {
        if (t78Var.a) {
            uwa.c(((Uri) this.a).getQueryParameter("fallbackTrackingUrl"));
        }
        yna ynaVar = fra.a;
        fra.b(t78Var, (ud3) this.b);
    }

    public void e() {
        bfc bfcVar = (bfc) this.b;
        SparseArray sparseArrayQ = bfcVar.G().Q();
        zzog zzogVar = (zzog) this.a;
        sparseArrayQ.put(zzogVar.zzc, Long.valueOf(zzogVar.zzb));
        ydc ydcVarG = bfcVar.G();
        int[] iArr = new int[sparseArrayQ.size()];
        long[] jArr = new long[sparseArrayQ.size()];
        for (int i2 = 0; i2 < sparseArrayQ.size(); i2++) {
            iArr[i2] = sparseArrayQ.keyAt(i2);
            jArr[i2] = ((Long) sparseArrayQ.valueAt(i2)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        ydcVarG.p.c(bundle);
    }

    @Override // defpackage.yz6
    public void o(Object obj) {
        x xVar = (x) this.b;
        ppb ppbVar = xVar.c;
        Objects.requireNonNull(ppbVar);
        xVar.a(new z6c(ppbVar, 1));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        mzb mzbVar = (mzb) this.a;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.b;
        synchronized (mzbVar.f) {
            mzbVar.e.remove(taskCompletionSource);
        }
    }

    @Override // defpackage.yz6
    public void onSuccess(Object obj) {
        InitResponse initResponse = (InitResponse) obj;
        String str = (String) this.a;
        x xVar = (x) this.b;
        xVar.b();
        if (initResponse == null) {
            return;
        }
        Context context = xVar.a;
        try {
            gf8.L(gf8.a(context), "initData", Base64.encodeToString(initResponse.toByteArray(), 0));
            gf8.L(gf8.a(context), "init_data_session_id", str);
        } catch (Exception unused) {
        }
        ppb ppbVar = xVar.c;
        ppbVar.getClass();
        t tVar = (t) ppbVar.a;
        tVar.b(SessionManager.get().getSessionId(), initResponse, str);
        if (tVar.s == null) {
            return;
        }
        ExtraParamsManager.get().setExtras(tVar.s, initResponse.getExtras());
        Context context2 = tVar.s;
        List<AdNetwork> adNetworksList = initResponse.getAdNetworksList();
        if (adNetworksList == null) {
            return;
        }
        Iterator<AdNetwork> it = adNetworksList.iterator();
        while (it.hasNext()) {
            NetworkRegistry.registerInitNetwork(context2, it.next());
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Bundle bundle;
        n19 n19Var = (n19) this.a;
        Bundle bundle2 = (Bundle) this.b;
        n19Var.getClass();
        return (task.isSuccessful() && (bundle = (Bundle) task.getResult()) != null && bundle.containsKey("google.messenger")) ? n19Var.a(bundle2).onSuccessTask(wn2.c, mk3.w) : task;
    }

    public /* synthetic */ byb(Object obj, Object obj2, boolean z) {
        this.b = obj;
        this.a = obj2;
    }

    public byb(w4c w4cVar, p57 p57Var) {
        p57Var.getClass();
        this.a = w4cVar;
        this.b = p57Var;
    }

    public /* synthetic */ byb(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.i1c
    public /* bridge */ /* synthetic */ Object a() {
        xzb xzbVar = (xzb) this.b;
        return new a0c((n1c) ((xzb) this.a).a(), (r1c) xzbVar.a());
    }
}
