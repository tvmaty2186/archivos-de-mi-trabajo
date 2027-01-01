package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hqb {
    public final String a;
    public final String b;
    public final gqb c;

    public hqb(String str, gqb gqbVar) {
        if (str.isEmpty() || str.charAt(0) != '/') {
            zg0.p("Path should start with a slash '/'.");
            throw null;
        }
        if (!str.endsWith("/")) {
            zg0.p("Path should end with a slash '/'");
            throw null;
        }
        this.a = "appassets.androidplatform.net";
        this.b = str;
        this.c = gqbVar;
    }
}
