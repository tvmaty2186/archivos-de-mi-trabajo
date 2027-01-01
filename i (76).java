package com.google.firebase.sessions;

import android.os.Message;
import android.os.Messenger;
import defpackage.abc;
import defpackage.ki1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final CoroutineContext a;
    public Messenger b;
    public final LinkedBlockingDeque c;
    public final h d;

    public i(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.a = coroutineContext;
        this.c = new LinkedBlockingDeque(20);
        this.d = new h(this);
    }

    public static final Message a(i iVar, List list, int i2) {
        Object obj;
        iVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((Message) obj2).what == i2) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long when = ((Message) next).getWhen();
                do {
                    Object next2 = it.next();
                    long when2 = ((Message) next2).getWhen();
                    if (when < when2) {
                        next = next2;
                        when = when2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Message) obj;
    }

    public final void b(int i2) {
        ArrayList arrayList = new ArrayList();
        this.c.drainTo(arrayList);
        Message messageObtain = Message.obtain(null, i2, 0, 0);
        messageObtain.getClass();
        arrayList.add(messageObtain);
        ki1.C(abc.b(this.a), null, null, new SessionLifecycleClient$sendLifecycleEvents$1(this, arrayList, null), 3);
    }
}
