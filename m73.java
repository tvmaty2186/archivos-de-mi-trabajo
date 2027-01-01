package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class m73 {
    public static final Object j = new Object();
    public static volatile m73 k;
    public final ReentrantReadWriteLock a;
    public final yy b;
    public volatile int c;
    public final Handler d;
    public final xj e;
    public final l73 f;
    public final xj6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e82 f3621i;

    public m73(o73 o73Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        l73 l73Var = o73Var.a;
        this.f = l73Var;
        int i2 = o73Var.b;
        this.f3620h = i2;
        this.f3621i = o73Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new yy(0);
        this.g = new xj6(20);
        xj xjVar = new xj(this);
        this.e = xjVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                l73Var.a(new i73(xjVar));
            } catch (Throwable th2) {
                d(th2);
            }
        }
    }

    public static m73 a() {
        m73 m73Var;
        synchronized (j) {
            try {
                m73Var = k;
                if (!(m73Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m73Var;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.f3620h == 1)) {
            j2b.h("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            xj xjVar = this.e;
            m73 m73Var = (m73) xjVar.a;
            try {
                m73Var.f.a(new i73(xjVar));
            } catch (Throwable th) {
                m73Var.d(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new sy0(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final CharSequence e(CharSequence charSequence, int i2, int i3) {
        if (!(b() == 1)) {
            j2b.h("Not initialized yet");
            return null;
        }
        if (i2 < 0) {
            zg0.p("start cannot be negative");
            return null;
        }
        if (i3 < 0) {
            zg0.p("end cannot be negative");
            return null;
        }
        abc.n("start should be <= than end", i2 <= i3);
        if (charSequence == null) {
            return null;
        }
        abc.n("start should be < than charSequence length", i2 <= charSequence.length());
        abc.n("end should be < than charSequence length", i3 <= charSequence.length());
        return (charSequence.length() == 0 || i2 == i3) ? charSequence : ((mna) this.e.b).C(charSequence, i2, i3, false);
    }

    public final void f(k73 k73Var) {
        abc.q(k73Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new sy0(k73Var, this.c));
            } else {
                this.b.add(k73Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }
}
