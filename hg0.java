package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class hg0 {
    public static volatile hg0 f;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public final String toString() {
        StringBuilder sb = new StringBuilder("StackDumpInfo{className='");
        sb.append(this.a);
        sb.append("', methodName='");
        sb.append(this.b);
        sb.append("', lineNum='");
        sb.append(this.c);
        sb.append("', popupClassName='");
        sb.append(this.d);
        sb.append("', popupAddress='");
        return dv9.l(sb, this.e, "'}");
    }
}
