package defpackage;

import com.newleaf.app.android.victor.bean.LotteryPopupConfig;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.lottery.a;
import com.newleaf.app.android.victor.marketing.bean.LotterySceneEntry;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z06 implements y76 {
    public final LotterySceneEntry a;
    public final String b;
    public final int c;

    public z06(LotterySceneEntry lotterySceneEntry) {
        lotterySceneEntry.getClass();
        this.a = lotterySceneEntry;
        this.b = lotterySceneEntry.getConfig_id();
        this.c = lotterySceneEntry.getDisplay_order();
    }

    @Override // defpackage.y76
    public final String a() {
        return this.b;
    }

    @Override // defpackage.y76
    public final void b(uka ukaVar, jk9 jk9Var) {
        z76 z76Var = jk9Var.a;
        e16 e16Var = e16.a;
        e16.i();
        if (e16.f != null) {
            z76Var.invoke();
            return;
        }
        LotteryPopupConfig popupConfig = this.a.toPopupConfig();
        int i2 = ukaVar.b;
        if (i2 != 101) {
            a.g(ukaVar.a, popupConfig, i2, ukaVar.f4299i, new l25(ukaVar, 2), z76Var, new h63(17, ukaVar, jk9Var));
            return;
        }
        HashMap map = nk2.a;
        nk2.a(TabType.HOME).a(v57.q(popupConfig, 101, null, null, null, null, null, null, null));
        Unit unit = Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:60:0x00be A[Catch: all -> 0x00d0, TRY_ENTER, TryCatch #0 {all -> 0x00d0, blocks: (B:56:0x00b6, B:60:0x00be, B:62:0x00ca, B:65:0x00d2, B:67:0x00de, B:70:0x00e4, B:73:0x00ec, B:78:0x00f6, B:79:0x00fa, B:83:0x0124), top: B:94:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:56:0x00b6, B:60:0x00be, B:62:0x00ca, B:65:0x00d2, B:67:0x00de, B:70:0x00e4, B:73:0x00ec, B:78:0x00f6, B:79:0x00fa, B:83:0x0124), top: B:94:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00de A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:56:0x00b6, B:60:0x00be, B:62:0x00ca, B:65:0x00d2, B:67:0x00de, B:70:0x00e4, B:73:0x00ec, B:78:0x00f6, B:79:0x00fa, B:83:0x0124), top: B:94:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4 A[Catch: all -> 0x00d0, TryCatch #0 {all -> 0x00d0, blocks: (B:56:0x00b6, B:60:0x00be, B:62:0x00ca, B:65:0x00d2, B:67:0x00de, B:70:0x00e4, B:73:0x00ec, B:78:0x00f6, B:79:0x00fa, B:83:0x0124), top: B:94:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ec A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:56:0x00b6, B:60:0x00be, B:62:0x00ca, B:65:0x00d2, B:67:0x00de, B:70:0x00e4, B:73:0x00ec, B:78:0x00f6, B:79:0x00fa, B:83:0x0124), top: B:94:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6 A[Catch: all -> 0x00d0, TRY_ENTER, TryCatch #0 {all -> 0x00d0, blocks: (B:56:0x00b6, B:60:0x00be, B:62:0x00ca, B:65:0x00d2, B:67:0x00de, B:70:0x00e4, B:73:0x00ec, B:78:0x00f6, B:79:0x00fa, B:83:0x0124), top: B:94:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0120  */
    /* JADX WARN: Code duplicated, block: B:94:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
    
        if (defpackage.nk2.a(com.newleaf.app.android.victor.hall.TabType.HOME).i(defpackage.wq8.a(com.newleaf.app.android.victor.dialog.web.LotteryWebDialog.class)) != false) goto L93;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x004b, please report this as an issue */
    @Override // defpackage.y76
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(defpackage.uka r9) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z06.c(uka):boolean");
    }

    @Override // defpackage.y76
    public final int d() {
        return this.c;
    }
}
