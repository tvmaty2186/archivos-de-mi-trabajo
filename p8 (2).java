package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class p8 implements io.adjoe.sdk.a {
    public static final /* synthetic */ p8[] A;
    public static final r7 a;
    public static final n8 b;
    public static final q7 c;
    public static final k8 d;
    public static final j8 e;
    public static final m8 f;
    public static final l8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p7 f3057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o8 f3058i;
    public static final w7 j;
    public static final d8 k;
    public static final f8 l;
    public static final g8 m;
    public static final c8 n;
    public static final b8 o;
    public static final u7 p;
    public static final t7 q;
    public static final h8 r;
    public static final x7 s;
    public static final z7 t;
    public static final i8 u;
    public static final v7 v;
    public static final e8 w;
    public static final s7 x;
    public static final y7 y;
    public static final a8 z;

    static {
        r7 r7Var = new r7();
        a = r7Var;
        n8 n8Var = new n8();
        b = n8Var;
        q7 q7Var = new q7();
        c = q7Var;
        k8 k8Var = new k8();
        d = k8Var;
        j8 j8Var = new j8();
        e = j8Var;
        m8 m8Var = new m8();
        f = m8Var;
        l8 l8Var = new l8();
        g = l8Var;
        p7 p7Var = new p7();
        f3057h = p7Var;
        o8 o8Var = new o8();
        f3058i = o8Var;
        w7 w7Var = new w7();
        j = w7Var;
        d8 d8Var = new d8();
        k = d8Var;
        f8 f8Var = new f8();
        l = f8Var;
        g8 g8Var = new g8();
        m = g8Var;
        c8 c8Var = new c8();
        n = c8Var;
        b8 b8Var = new b8();
        o = b8Var;
        u7 u7Var = new u7();
        p = u7Var;
        t7 t7Var = new t7();
        q = t7Var;
        h8 h8Var = new h8();
        r = h8Var;
        x7 x7Var = new x7();
        s = x7Var;
        z7 z7Var = new z7();
        t = z7Var;
        i8 i8Var = new i8();
        u = i8Var;
        v7 v7Var = new v7();
        v = v7Var;
        e8 e8Var = new e8();
        w = e8Var;
        s7 s7Var = new s7();
        x = s7Var;
        y7 y7Var = new y7();
        y = y7Var;
        a8 a8Var = new a8();
        z = a8Var;
        p8[] p8VarArr = {r7Var, n8Var, q7Var, k8Var, j8Var, m8Var, l8Var, p7Var, o8Var, w7Var, d8Var, f8Var, g8Var, c8Var, b8Var, u7Var, t7Var, h8Var, x7Var, z7Var, i8Var, v7Var, e8Var, s7Var, y7Var, a8Var};
        A = p8VarArr;
        kotlin.enums.a.a(p8VarArr);
    }

    public p8(String str, int i2) {
        super(str, i2);
    }

    public static p8 valueOf(String str) {
        return (p8) Enum.valueOf(p8.class, str);
    }

    public static p8[] values() {
        return (p8[]) A.clone();
    }

    public final q8 a(Exception exc) {
        exc.getClass();
        return new q8(w1.a(this, "PlaytimeClientException", exc), exc, a(), b(), w1.a(this, "PlaytimeClientException"));
    }

    public boolean b() {
        return false;
    }

    @Override // io.adjoe.sdk.a
    public final /* bridge */ /* synthetic */ int getOrdinal() {
        return ordinal();
    }

    public PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.UNKNOWN;
    }
}
