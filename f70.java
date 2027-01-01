package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f70 {
    public final /* synthetic */ int a = 0;
    public String b;
    public String c;

    public f70(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public g70 a() {
        String str;
        String str2 = this.b;
        if (str2 != null && (str = this.c) != null) {
            return new g70(str2, str);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" key");
        }
        if (this.c == null) {
            sb.append(" value");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public void b(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null key");
        }
    }

    public void c(String str) {
        if (str != null) {
            this.c = str;
        } else {
            j2b.o("Null value");
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ f70() {
    }
}
