package defpackage;

import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ww5 extends rw5 {
    public final ds5 a;
    public final vw5 b;

    public ww5(ds5 ds5Var, ebb ebbVar) {
        this.a = ds5Var;
        ebbVar.getClass();
        bw1 bw1Var = bw1.b;
        bw1Var.getClass();
        pq pqVar = new pq(ebbVar, vw5.d, bw1Var);
        c81 c81VarA = wq8.a(vw5.class);
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName != null) {
            this.b = (vw5) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        } else {
            zg0.p("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public final void b(String str, PrintWriter printWriter) {
        vw5 vw5Var = this.b;
        if (vw5Var.b.e() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i2 = 0; i2 < vw5Var.b.e(); i2++) {
                sw5 sw5Var = (sw5) vw5Var.b.f(i2);
                printWriter.print(str);
                printWriter.print("  #");
                gr9 gr9Var = vw5Var.b;
                if (gr9Var.a) {
                    yk7.d(gr9Var);
                }
                printWriter.print(gr9Var.b[i2]);
                printWriter.print(": ");
                printWriter.println(sw5Var.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println(sw5Var.a);
                x8c x8cVar = sw5Var.a;
                String strConcat = str2.concat("  ");
                x8cVar.getClass();
                printWriter.print(strConcat);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mListener=");
                printWriter.println(x8cVar.a);
                if (x8cVar.c || x8cVar.f) {
                    printWriter.print(strConcat);
                    printWriter.print("mStarted=");
                    printWriter.print(x8cVar.c);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(x8cVar.f);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (x8cVar.d || x8cVar.e) {
                    printWriter.print(strConcat);
                    printWriter.print("mAbandoned=");
                    printWriter.print(x8cVar.d);
                    printWriter.print(" mReset=");
                    printWriter.println(x8cVar.e);
                }
                if (x8cVar.f4550h != null) {
                    printWriter.print(strConcat);
                    printWriter.print("mTask=");
                    printWriter.print(x8cVar.f4550h);
                    printWriter.print(" waiting=");
                    x8cVar.f4550h.getClass();
                    printWriter.println(false);
                }
                if (x8cVar.f4551i != null) {
                    printWriter.print(strConcat);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(x8cVar.f4551i);
                    printWriter.print(" waiting=");
                    x8cVar.f4551i.getClass();
                    printWriter.println(false);
                }
                if (sw5Var.c != null) {
                    printWriter.print(str2);
                    printWriter.print("mCallbacks=");
                    printWriter.println(sw5Var.c);
                    tw5 tw5Var = sw5Var.c;
                    String strConcat2 = str2.concat("  ");
                    tw5Var.getClass();
                    printWriter.print(strConcat2);
                    printWriter.print("mDeliveredData=");
                    printWriter.println(tw5Var.b);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                x8c x8cVar2 = sw5Var.a;
                Object value = sw5Var.getValue();
                x8cVar2.getClass();
                StringBuilder sb = new StringBuilder(64);
                if (value == null) {
                    sb.append("null");
                } else {
                    Class<?> cls = value.getClass();
                    sb.append(cls.getSimpleName());
                    sb.append("{");
                    sb.append(Integer.toHexString(System.identityHashCode(cls)));
                    sb.append("}");
                }
                printWriter.println(sb.toString());
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(sw5Var.hasActiveObservers());
            }
        }
    }

    public final void c() {
        gr9 gr9Var = this.b.b;
        int iE = gr9Var.e();
        for (int i2 = 0; i2 < iE; i2++) {
            ((sw5) gr9Var.f(i2)).b();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
