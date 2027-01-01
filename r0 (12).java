package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import defpackage.st1;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends AsyncTask {
    public final s0 a;
    public Exception b;

    public r0(s0 s0Var) {
        this.a = s0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.ArrayList] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Set set = st1.a;
        if (!set.contains(this)) {
            try {
                Void[] voidArr = (Void[]) objArr;
                if (!set.contains(this)) {
                    try {
                        voidArr.getClass();
                        try {
                            s0 s0Var = this.a;
                            s0Var.getClass();
                            String str = q0.j;
                            this = g.e(s0Var);
                            return this;
                        } catch (Exception e) {
                            this.b = e;
                        }
                    } catch (Throwable th) {
                        st1.a(this, th);
                    }
                }
            } catch (Throwable th2) {
                st1.a(this, th2);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.facebook.j0] */
    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            List list = (List) obj;
            if (set.contains(this)) {
                return;
            }
            try {
                list.getClass();
                super.onPostExecute(list);
                Exception exc = this.b;
                if (exc != null) {
                    String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{exc.getMessage()}, 1));
                    this = j0.a;
                    return;
                }
                return;
            } catch (Throwable th) {
                st1.a(this, th);
                return;
            }
            st1.a(this, th);
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPreExecute() {
        s0 s0Var = this.a;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            super.onPreExecute();
            j0 j0Var = j0.a;
            if (s0Var.a == null) {
                s0Var.a = Thread.currentThread() instanceof HandlerThread ? new Handler() : new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final String toString() {
        return "{RequestAsyncTask:  connection: null, requests: " + this.a + "}";
    }
}
