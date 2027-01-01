package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.room.RoomDatabase;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n22 {
    public final Context a;
    public final String b;
    public final u2a c;
    public final vz8 d;
    public final List e;
    public final boolean f;
    public final RoomDatabase.JournalMode g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f3694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f3695i;
    public final Intent j;
    public final boolean k;
    public final boolean l;
    public final Set m;
    public final String n;
    public final File o;
    public final Callable p;
    public final List q;
    public final List r;
    public final boolean s;
    public final h29 t;
    public final CoroutineContext u;
    public boolean v;

    public n22(Context context, String str, u2a u2aVar, vz8 vz8Var, List list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, List list2, List list3, boolean z4, h29 h29Var, CoroutineContext coroutineContext) {
        context.getClass();
        vz8Var.getClass();
        journalMode.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        this.a = context;
        this.b = str;
        this.c = u2aVar;
        this.d = vz8Var;
        this.e = list;
        this.f = z;
        this.g = journalMode;
        this.f3694h = executor;
        this.f3695i = executor2;
        this.j = intent;
        this.k = z2;
        this.l = z3;
        this.m = set;
        this.n = str2;
        this.o = file;
        this.p = callable;
        this.q = list2;
        this.r = list3;
        this.s = z4;
        this.t = h29Var;
        this.u = coroutineContext;
        this.v = true;
    }
}
