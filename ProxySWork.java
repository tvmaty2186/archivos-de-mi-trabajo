package com.newleaf.app.android.victor.proxy;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.ads.RequestConfiguration;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ou0;
import defpackage.vb8;
import defpackage.yz7;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0006B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/proxy/ProxySWork;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/util/LinkedList;", "proxy", "Landroid/os/Looper;", "looper", "Lvb8;", "aboveAndroid12Processor", "<init>", "(Ljava/util/LinkedList;Landroid/os/Looper;Lvb8;)V", "", "clone", "()Ljava/lang/Object;", "element", "", "add", "(Ljava/lang/Object;)Z", "", "clear", "()V", "isEmpty", "()Z", "", "getSize", "()I", TJAdUnitConstants.String.SIZE, "apm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProxySWork<T> extends LinkedList<T> {
    public final LinkedList a;
    public final vb8 b;
    public final Handler c;

    public ProxySWork(@NotNull LinkedList<T> linkedList, @NotNull Looper looper, @NotNull vb8 vb8Var) {
        linkedList.getClass();
        looper.getClass();
        vb8Var.getClass();
        this.a = linkedList;
        this.b = vb8Var;
        this.c = new Handler(looper);
    }

    public static final void a(LinkedList linkedList) {
        ArrayList arrayList = new ArrayList();
        for (T t : linkedList) {
            if (t instanceof Runnable) {
                arrayList.add(t);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public final boolean add(T element) {
        return this.a.add(element);
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.LinkedList
    @NotNull
    public final Object clone() {
        if (Build.VERSION.SDK_INT < 31) {
            a();
            return new LinkedList();
        }
        Object objClone = this.a.clone();
        objClone.getClass();
        return objClone;
    }

    public final int getSize() {
        if (Build.VERSION.SDK_INT < 31) {
            return this.a.size();
        }
        a();
        ((ou0) this.b).i();
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return true;
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i2) {
        return (T) super.remove(i2);
    }

    public final /* bridge */ Object removeAt(int i2) {
        return super.remove(i2);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public final void a() {
        if (this.a.isEmpty()) {
            return;
        }
        Object objClone = this.a.clone();
        objClone.getClass();
        this.a.clear();
        this.c.post(new yz7((LinkedList) objClone, 3));
    }
}
