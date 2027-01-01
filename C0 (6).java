package io.adjoe.foundation;

import android.content.Context;
import defpackage.l8c;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.LogConfig;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Time f3073h = TimeKt.seconds(5);
    public final Context a;
    public final c1 b;
    public final JoExecutorScope c;
    public final LogConfig d;
    public Time e;
    public final HashMap f;
    public final AtomicBoolean g;

    public C0(Context context, c1 c1Var, JoExecutorScope joExecutorScope, LogConfig logConfig) {
        context.getClass();
        c1Var.getClass();
        joExecutorScope.getClass();
        this.a = context;
        this.b = c1Var;
        this.c = joExecutorScope;
        this.d = logConfig;
        this.f = new HashMap();
        this.g = new AtomicBoolean(false);
    }

    public final void a() {
        this.e = null;
        synchronized (this) {
            if (this.g.get()) {
                return;
            }
            Iterator it = this.f.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f.clear();
                    return;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                try {
                    FileOutputStream fileOutputStreamOpenFileOutput = this.a.openFileOutput(str, 32768);
                    try {
                        byte[] bytes = str2.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        fileOutputStreamOpenFileOutput.write(bytes);
                        Unit unit = Unit.a;
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            l8c.b(fileOutputStreamOpenFileOutput, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                throw th;
            }
        }
    }
}
