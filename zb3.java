package defpackage;

import com.crazymaple.eventtracking.TrackingCallback;
import com.crazymaple.eventtracking.UploadResult;
import com.crazymaple.eventtracking.internal.EventChannelRuntime;
import com.crazymaple.eventtracking.internal.TrackingChannel;
import com.crazymaple.eventtracking.internal.db.EventQueueStore;
import com.crazymaple.eventtracking.internal.db.QueuedEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zb3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ EventChannelRuntime b;

    public /* synthetic */ zb3(EventChannelRuntime eventChannelRuntime, int i2) {
        this.a = i2;
        this.b = eventChannelRuntime;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i2 = this.a;
        EventChannelRuntime eventChannelRuntime = this.b;
        switch (i2) {
            case 0:
                eventChannelRuntime.flush(TrackingCallback.NONE);
                return;
        }
        while (true) {
            int i3 = eventChannelRuntime.d;
            ListBuilder listBuilder = new ListBuilder(i3);
            boolean z = true;
            if (eventChannelRuntime.a != TrackingChannel.NORMAL) {
                i3 = 1;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Long l = (Long) eventChannelRuntime.v.poll();
                if (l == null) {
                    break;
                }
                listBuilder.add(l);
            }
            List<Long> listBuild = listBuilder.build();
            if (listBuild.isEmpty()) {
                return;
            }
            EventQueueStore eventQueueStore = eventChannelRuntime.b;
            ReentrantReadWriteLock.ReadLock lock = eventChannelRuntime.f762h.readLock();
            try {
                eventChannelRuntime.f763i.await();
                if (eventChannelRuntime.j.invoke() == null) {
                    lock.lock();
                    try {
                        try {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = listBuild.iterator();
                            while (it.hasNext()) {
                                QueuedEvent queuedEventFindById = eventQueueStore.findById(((Number) it.next()).longValue());
                                if (queuedEventFindById != null) {
                                    arrayList.add(queuedEventFindById);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj = arrayList.get(i6);
                                i6++;
                                if (!eventChannelRuntime.m.isValidObject(((QueuedEvent) obj).getPayloadJson())) {
                                    arrayList2.add(obj);
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
                                int size2 = arrayList2.size();
                                int i7 = 0;
                                while (i7 < size2) {
                                    Object obj2 = arrayList2.get(i7);
                                    i7++;
                                    arrayList3.add(Long.valueOf(((QueuedEvent) obj2).getId()));
                                }
                                eventQueueStore.deleteByIds(arrayList3);
                                eventChannelRuntime.a("删除 " + arrayList2.size() + " 条无效即时事件", null);
                            }
                            HashSet hashSet = new HashSet();
                            int size3 = arrayList2.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                Object obj3 = arrayList2.get(i8);
                                i8++;
                                hashSet.add(Long.valueOf(((QueuedEvent) obj3).getId()));
                            }
                            ArrayList arrayList4 = new ArrayList();
                            int size4 = arrayList.size();
                            int i9 = 0;
                            while (i9 < size4) {
                                Object obj4 = arrayList.get(i9);
                                i9++;
                                if (!hashSet.contains(Long.valueOf(((QueuedEvent) obj4).getId()))) {
                                    arrayList4.add(obj4);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                ArrayList arrayList5 = new ArrayList(dd1.o(arrayList4, 10));
                                int size5 = arrayList4.size();
                                int i10 = 0;
                                while (i10 < size5) {
                                    Object obj5 = arrayList4.get(i10);
                                    i10++;
                                    arrayList5.add(((QueuedEvent) obj5).toUploadEvent());
                                }
                                UploadResult uploadResultB = eventChannelRuntime.b(arrayList5);
                                if (uploadResultB.getIsSuccessful()) {
                                    ArrayList arrayList6 = new ArrayList(dd1.o(arrayList4, 10));
                                    int size6 = arrayList4.size();
                                    while (i4 < size6) {
                                        Object obj6 = arrayList4.get(i4);
                                        i4++;
                                        arrayList6.add(Long.valueOf(((QueuedEvent) obj6).getId()));
                                    }
                                    eventQueueStore.deleteByIds(arrayList6);
                                } else {
                                    ArrayList arrayList7 = new ArrayList(dd1.o(arrayList4, 10));
                                    int size7 = arrayList4.size();
                                    while (i4 < size7) {
                                        Object obj7 = arrayList4.get(i4);
                                        i4++;
                                        arrayList7.add(Long.valueOf(((QueuedEvent) obj7).getId()));
                                    }
                                    eventQueueStore.downgradeAndIncrementRetries(arrayList7);
                                    eventChannelRuntime.a("即时上传失败并降级：事件数量=" + arrayList4.size(), uploadResultB.getCause());
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            try {
                                eventQueueStore.downgradeAndIncrementRetries(listBuild);
                            } catch (Exception unused) {
                            }
                            eventChannelRuntime.a("即时上传失败并降级：事件数量=" + listBuild.size(), e);
                            if (z) {
                            }
                        }
                        lock.unlock();
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            lock.unlock();
                        }
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
        }
    }
}
