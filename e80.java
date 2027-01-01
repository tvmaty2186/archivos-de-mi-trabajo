package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e80 {
    public String a;
    public int b;
    public int c;
    public boolean d;
    public byte e;

    public final f80 a() {
        String str;
        if (this.e == 7 && (str = this.a) != null) {
            return new f80(this.b, this.c, str, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" processName");
        }
        if ((this.e & 1) == 0) {
            sb.append(" pid");
        }
        if ((this.e & 2) == 0) {
            sb.append(" importance");
        }
        if ((this.e & 4) == 0) {
            sb.append(" defaultProcess");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }
}
