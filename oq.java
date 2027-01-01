package defpackage;

import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class oq implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ oq(int i2, Ref$ObjectRef ref$ObjectRef) {
        this.a = i2;
        this.b = ref$ObjectRef;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object, kotlinx.serialization.json.b] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object, java.lang.Throwable] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        switch (i2) {
            case 0:
                File file = (File) obj;
                file.getClass();
                kr.b().execute(new ae(9, ref$ObjectRef, file));
                break;
            case 1:
                ?? r4 = (b) obj;
                r4.getClass();
                ref$ObjectRef.element = r4;
                break;
            default:
                ?? r5 = (Throwable) obj;
                Regex regex = WebFragment2.M;
                r5.getClass();
                ref$ObjectRef.element = r5;
                break;
        }
        return Unit.a;
    }
}
