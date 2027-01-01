package com.newleaf.app.android.victor.base.multitype;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import defpackage.cc7;
import defpackage.dc7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\t\b\u0016¢\u0006\u0004\b\t\u0010\u000bB\u0017\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\rB\u001f\b\u0016\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0014\u0010\rJ\r\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u000bR\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/ObservableListMultiTypeAdapter;", "Lcom/newleaf/app/android/victor/base/multitype/MultiTypeAdapter;", "", "", "item", "", "initialCapacity", "Lcom/newleaf/app/android/victor/base/multitype/Types;", "typePool", "<init>", "(Ljava/util/List;ILcom/newleaf/app/android/victor/base/multitype/Types;)V", "()V", "items", "(Ljava/util/List;)V", "(Ljava/util/List;I)V", RequestParameters.POSITION, "", "getItemId", "(I)J", "", "initItems", "releaseChangedCallback", "Lcc7;", "", "mListChangedCallback", "Lcc7;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ObservableListMultiTypeAdapter extends MultiTypeAdapter {
    private cc7 mListChangedCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public ObservableListMultiTypeAdapter() {
        this(new ArrayList(), 0, new MutableTypes(0, null, 3, 0 == true ? 1 : 0));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter, androidx.recyclerview.widget.q
    public long getItemId(int position) {
        List<Object> items = getItems();
        Object obj = items != null ? items.get(position) : null;
        return obj != null ? obj.hashCode() : 0;
    }

    public final void initItems(@NotNull List<? extends Object> item) {
        item.getClass();
        setItems(item);
        if (getItems() instanceof dc7) {
            if (this.mListChangedCallback == null) {
                this.mListChangedCallback = new OnListChangedCallbackImp(this);
            }
            List<Object> items = getItems();
            items.getClass();
            dc7 dc7Var = (dc7) items;
            cc7 cc7Var = this.mListChangedCallback;
            if (cc7Var != null) {
                dc7Var.addOnListChangedCallback(cc7Var);
            } else {
                Intrinsics.h("mListChangedCallback");
                throw null;
            }
        }
    }

    public final void releaseChangedCallback() {
        if (getItems() instanceof dc7) {
            List<Object> items = getItems();
            items.getClass();
            dc7 dc7Var = (dc7) items;
            cc7 cc7Var = this.mListChangedCallback;
            if (cc7Var != null) {
                dc7Var.removeOnListChangedCallback(cc7Var);
            } else {
                Intrinsics.h("mListChangedCallback");
                throw null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObservableListMultiTypeAdapter(@NotNull List<? extends Object> list, int i2, @NotNull Types types) {
        super(list, 0, types);
        list.getClass();
        types.getClass();
        initItems(list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObservableListMultiTypeAdapter(@NotNull List<? extends Object> list) {
        this(list, 0, new MutableTypes(0, null, 3, 0 == true ? 1 : 0));
        list.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ObservableListMultiTypeAdapter(@NotNull List<? extends Object> list, int i2) {
        this(list, i2, new MutableTypes(0, null, 3, 0 == true ? 1 : 0));
        list.getClass();
    }
}
