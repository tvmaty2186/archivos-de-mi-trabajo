package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class bb implements io.adjoe.sdk.a {
    public static final xa a;
    public static final ya b;
    public static final za c;
    public static final oa d;
    public static final la e;
    public static final pa f;
    public static final na g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ka f3041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ma f3042i;
    public static final ta j;
    public static final ab k;
    public static final ua l;
    public static final va m;
    public static final ia n;
    public static final wa o;
    public static final qa p;
    public static final sa q;
    public static final ra r;
    public static final ja s;
    public static final ha t;
    public static final /* synthetic */ bb[] u;

    static {
        xa xaVar = new xa();
        a = xaVar;
        ya yaVar = new ya();
        b = yaVar;
        za zaVar = new za();
        c = zaVar;
        oa oaVar = new oa();
        d = oaVar;
        la laVar = new la();
        e = laVar;
        pa paVar = new pa();
        f = paVar;
        na naVar = new na();
        g = naVar;
        ka kaVar = new ka();
        f3041h = kaVar;
        ma maVar = new ma();
        f3042i = maVar;
        ta taVar = new ta();
        j = taVar;
        ab abVar = new ab();
        k = abVar;
        ua uaVar = new ua();
        l = uaVar;
        va vaVar = new va();
        m = vaVar;
        ia iaVar = new ia();
        n = iaVar;
        wa waVar = new wa();
        o = waVar;
        qa qaVar = new qa();
        p = qaVar;
        sa saVar = new sa();
        q = saVar;
        ra raVar = new ra();
        r = raVar;
        ja jaVar = new ja();
        s = jaVar;
        ha haVar = new ha();
        t = haVar;
        bb[] bbVarArr = {xaVar, yaVar, zaVar, oaVar, laVar, paVar, naVar, kaVar, maVar, taVar, abVar, uaVar, vaVar, iaVar, waVar, qaVar, saVar, raVar, jaVar, haVar};
        u = bbVarArr;
        kotlin.enums.a.a(bbVarArr);
    }

    public bb(String str, int i2) {
        super(str, i2);
    }

    public static bb valueOf(String str) {
        return (bb) Enum.valueOf(bb.class, str);
    }

    public static bb[] values() {
        return (bb[]) u.clone();
    }

    public final cb a(Exception exc) {
        exc.getClass();
        return new cb(w1.a(this, "PlaytimeServerException", exc), exc, a(), c(), w1.a(this, "PlaytimeServerException"));
    }

    public abstract PlaytimeException.ErrorType a();

    public final cb b() {
        return new cb(w1.a(this, "PlaytimeServerException", null), null, a(), c(), w1.a(this, "PlaytimeServerException"));
    }

    public boolean c() {
        return false;
    }

    @Override // io.adjoe.sdk.a
    public final /* bridge */ /* synthetic */ int getOrdinal() {
        return ordinal();
    }
}
