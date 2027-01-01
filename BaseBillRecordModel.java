package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/BaseBillRecordModel;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "info", "Lcom/newleaf/app/android/victor/bean/BillRecordInfo;", "<init>", "(Lcom/newleaf/app/android/victor/bean/BillRecordInfo;)V", "getInfo", "()Lcom/newleaf/app/android/victor/bean/BillRecordInfo;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseBillRecordModel extends BaseBean {

    @NotNull
    private final BillRecordInfo info;

    public BaseBillRecordModel(@NotNull BillRecordInfo billRecordInfo) {
        billRecordInfo.getClass();
        this.info = billRecordInfo;
    }

    @NotNull
    public final BillRecordInfo getInfo() {
        return this.info;
    }
}
