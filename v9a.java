package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class v9a extends ql4 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v9a(int i2) {
        super(5);
        this.c = i2;
    }

    @Override // defpackage.ql4
    public void B(w83 w83Var, StringBuilder sb) {
        switch (this.c) {
            case 1:
                StringBuilder sb2 = (StringBuilder) w83Var.f;
                w83Var.d(sb2.length());
                int length = ((v3a) w83Var.g).b - sb2.length();
                w83Var.a -= sb.length();
                String str = w83Var.d;
                if ((str.length() - w83Var.c) - w83Var.a > 1 || length > 1 || (str.length() - w83Var.c) - w83Var.a != length) {
                    w83Var.e((char) 254);
                }
                if (w83Var.b < 0) {
                    w83Var.b = 0;
                }
                break;
            default:
                super.B(w83Var, sb);
                break;
        }
    }

    @Override // defpackage.ql4, defpackage.t83
    public void k(w83 w83Var) {
        switch (this.c) {
            case 1:
                StringBuilder sb = new StringBuilder();
                while (w83Var.b()) {
                    char cA = w83Var.a();
                    w83Var.a++;
                    x(cA, sb);
                    if (sb.length() % 3 == 0) {
                        ql4.N(w83Var, sb);
                        if (lu0.Y(w83Var.d, w83Var.a, 3) != 3) {
                            w83Var.b = 0;
                            break;
                        }
                    }
                }
                B(w83Var, sb);
                break;
            default:
                super.k(w83Var);
                break;
        }
    }

    @Override // defpackage.ql4
    public final int x(char c, StringBuilder sb) {
        switch (this.c) {
            case 0:
                if (c == ' ') {
                    sb.append((char) 3);
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                } else {
                    if (c < 'a' || c > 'z') {
                        if (c < ' ') {
                            sb.append((char) 0);
                            sb.append(c);
                            return 2;
                        }
                        if (c >= '!' && c <= '/') {
                            sb.append((char) 1);
                            sb.append((char) (c - '!'));
                            return 2;
                        }
                        if (c >= ':' && c <= '@') {
                            sb.append((char) 1);
                            sb.append((char) (c - '+'));
                            return 2;
                        }
                        if (c >= '[' && c <= '_') {
                            sb.append((char) 1);
                            sb.append((char) (c - 'E'));
                            return 2;
                        }
                        if (c == '`') {
                            sb.append((char) 2);
                            sb.append((char) (c - '`'));
                            return 2;
                        }
                        if (c >= 'A' && c <= 'Z') {
                            sb.append((char) 2);
                            sb.append((char) (c - '@'));
                            return 2;
                        }
                        if (c < '{' || c > 127) {
                            sb.append("\u0001\u001e");
                            return 2 + x((char) (c - 128), sb);
                        }
                        sb.append((char) 2);
                        sb.append((char) (c - '`'));
                        return 2;
                    }
                    sb.append((char) (c - 'S'));
                }
                return 1;
            default:
                if (c == '\r') {
                    sb.append((char) 0);
                } else if (c == ' ') {
                    sb.append((char) 3);
                } else if (c == '*') {
                    sb.append((char) 1);
                } else if (c == '>') {
                    sb.append((char) 2);
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                } else {
                    if (c < 'A' || c > 'Z') {
                        lu0.L(c);
                        throw null;
                    }
                    sb.append((char) (c - '3'));
                }
                return 1;
        }
    }

    @Override // defpackage.ql4
    public final int z() {
        switch (this.c) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }
}
