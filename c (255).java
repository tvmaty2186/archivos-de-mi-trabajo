package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.R;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.iub;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public final Context a;
    public final Handler b;
    public AtomicReference c;
    public AtomicReference d;

    public c(Context context) {
        context.getClass();
        this.a = context;
        this.b = new Handler(Looper.getMainLooper());
        this.c = new AtomicReference(null);
        this.d = new AtomicReference(null);
    }

    public final void a(File file) throws IOException {
        file.getClass();
        ArrayList arrayList = new ArrayList();
        File file2 = new File(file, "omsdk.js");
        if (!file2.exists()) {
            boolean z = u.a;
            StringBuilder sbA = l.a("injecting omsdk.js to ");
            sbA.append(file2.getAbsolutePath());
            t.a("OMInjector", sbA.toString());
            String strA = a();
            if (strA != null) {
                FileWriter fileWriter = new FileWriter(file2);
                try {
                    fileWriter.write(strA);
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fileWriter, th);
                        throw th2;
                    }
                }
            }
            arrayList.add(file2);
        }
        File file3 = new File(file, "omsdk-session.js");
        if (file3.exists()) {
            return;
        }
        boolean z2 = u.a;
        StringBuilder sbA2 = l.a("injecting omsdk-session.js to ");
        sbA2.append(file3.getAbsolutePath());
        t.a("OMInjector", sbA2.toString());
        String strA2 = (String) this.d.get();
        if (strA2 == null) {
            strA2 = a(R.raw.omid_session_client_v1_6_2);
            this.d.set(strA2);
        }
        if (strA2 != null) {
            FileWriter fileWriter2 = new FileWriter(file3);
            try {
                fileWriter2.write(strA2);
                fileWriter2.flush();
                fileWriter2.close();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    l8c.b(fileWriter2, th3);
                    throw th4;
                }
            }
        }
        arrayList.add(file3);
    }

    public final void b() {
        this.b.post(new iub(this, 13));
    }

    public static final void a(c cVar) {
        Object objH;
        cVar.getClass();
        try {
            px8 px8Var = Result.Companion;
            if (!Omid.isActive()) {
                Omid.activate(cVar.a);
            }
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z = u.a;
            StringBuilder sbA = l.a("error: ");
            sbA.append(thM809exceptionOrNullimpl.getLocalizedMessage());
            t.b("OMInjector", sbA.toString());
        }
    }

    public final String a() {
        String str = (String) this.c.get();
        if (str != null) {
            return str;
        }
        String strA = a(R.raw.omsdk_v1_6_2);
        this.c.set(strA);
        return strA;
    }

    public final String a(int i2) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            InputStream inputStreamOpenRawResource = this.a.getResources().openRawResource(i2);
            inputStreamOpenRawResource.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
            try {
                String strG = ki1.G(bufferedReader);
                bufferedReader.close();
                objH = Result.m806constructorimpl(strG);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th3);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (String) objH;
    }
}
