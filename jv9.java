package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface jv9 {
    lv9 getFirstStateRecord();

    default lv9 mergeRecords(lv9 lv9Var, lv9 lv9Var2, lv9 lv9Var3) {
        return null;
    }

    void prependStateRecord(lv9 lv9Var);
}
