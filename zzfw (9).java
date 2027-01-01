package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.signals.SecureSignalsAdapter;
import com.google.ads.interactivemedia.v3.impl.data.InstrumentationData;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import defpackage.v10;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfw {
    private final List zza = new ArrayList(0);
    private final TaskCompletionSource zzb = new TaskCompletionSource();
    private final TaskCompletionSource zzc = new TaskCompletionSource();
    private final Context zzd;
    private final ExecutorService zze;
    private final zzet zzf;

    @Nullable
    private Integer zzg;

    public zzfw(Context context, ExecutorService executorService, zzet zzetVar) {
        this.zzd = context;
        this.zze = executorService;
        this.zzf = zzetVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Task zzg(Task task) {
        final List list = (List) task.getResult();
        return Tasks.whenAllComplete(list).continueWith(this.zze, new Continuation() { // from class: com.google.ads.interactivemedia.v3.internal.zzfu
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task2) {
                return list;
            }
        });
    }

    private final void zzm(zzfk zzfkVar) {
        this.zza.remove(zzfkVar);
    }

    private final void zzn(InstrumentationData.Method method, Exception exc) {
        this.zzf.zzh(InstrumentationData.Component.NATIVE_ESP, method, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List zzo(Task task) {
        List<Task> list = (List) task.getResult();
        ArrayList arrayList = new ArrayList(list.size());
        for (Task task2 : list) {
            if (task2.isSuccessful()) {
                arrayList.add(task2.getResult());
            }
        }
        return arrayList;
    }

    private static final Exception zzp(zzfk zzfkVar, Exception exc) {
        String strZza = zzfkVar.zza();
        String strZzb = zzfkVar.zzb();
        return new Exception(v10.j(new StringBuilder(String.valueOf(strZza).length() + 37 + strZzb.length()), "Exception with SecureSignalsAdapter ", strZza, ":", strZzb), exc);
    }

    public final Task zza(@Nullable List list, @Nullable Integer num) {
        if (num.intValue() == 0) {
            TaskCompletionSource taskCompletionSource = this.zzb;
            taskCompletionSource.trySetException(new Exception("No adapters to load"));
            return taskCompletionSource.getTask();
        }
        this.zzg = num;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            zzfk zzfkVar = null;
            try {
                Class<?> cls = Class.forName(str, false, zzfw.class.getClassLoader());
                Class<?>[] interfaces = cls.getInterfaces();
                String name = SecureSignalsAdapter.class.getName();
                for (Class<?> cls2 : interfaces) {
                    if (cls2.getName().equals(name)) {
                        zzfkVar = new zzfk((SecureSignalsAdapter) cls.getDeclaredConstructor(null).newInstance(null), str, this.zzd);
                        break;
                    }
                }
            } catch (Throwable unused) {
            }
            if (zzfkVar != null) {
                try {
                    this.zza.add(zzfkVar);
                } catch (Exception e) {
                    zzn(InstrumentationData.Method.LOAD_ADAPTER, new Exception("Exception with SecureSignalsAdapter ".concat(String.valueOf(str)), e));
                }
            }
        }
        TaskCompletionSource taskCompletionSource2 = this.zzb;
        taskCompletionSource2.trySetResult(this.zza);
        return taskCompletionSource2.getTask();
    }

    public final Task zzb() {
        Task task = this.zzb.getTask();
        Continuation continuation = new Continuation() { // from class: com.google.ads.interactivemedia.v3.internal.zzfv
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task2) {
                List<zzfk> list = (List) task2.getResult();
                ArrayList arrayList = new ArrayList(list.size());
                for (final zzfk zzfkVar : list) {
                    final zzfw zzfwVar = this.zza;
                    Task taskZzc = zzfkVar.zzc();
                    taskZzc.addOnFailureListener(new OnFailureListener() { // from class: com.google.ads.interactivemedia.v3.internal.zzfo
                        @Override // com.google.android.gms.tasks.OnFailureListener
                        public final /* synthetic */ void onFailure(Exception exc) {
                            zzfwVar.zzf(zzfkVar, exc);
                        }
                    });
                    arrayList.add(taskZzc);
                }
                return arrayList;
            }
        };
        ExecutorService executorService = this.zze;
        task.continueWith(executorService, continuation).continueWithTask(executorService, new Continuation() { // from class: com.google.ads.interactivemedia.v3.internal.zzfl
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task2) {
                return this.zza.zzd(task2);
            }
        }).continueWith(executorService, new Continuation(this) { // from class: com.google.ads.interactivemedia.v3.internal.zzfm
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task2) {
                return zzfw.zzo(task2);
            }
        }).continueWith(executorService, new Continuation() { // from class: com.google.ads.interactivemedia.v3.internal.zzfn
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task2) {
                this.zza.zze(task2);
                return null;
            }
        });
        return this.zzc.getTask();
    }

    public final List zzc() {
        try {
            Task task = this.zzc.getTask();
            ExecutorService executorService = this.zze;
            Task taskContinueWith = task.continueWith(executorService, new Continuation() { // from class: com.google.ads.interactivemedia.v3.internal.zzfp
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task2) {
                    List<zzfk> list = (List) task2.getResult();
                    ArrayList arrayList = new ArrayList(list.size());
                    for (final zzfk zzfkVar : list) {
                        final zzfw zzfwVar = this.zza;
                        arrayList.add(zzfkVar.zzd().addOnFailureListener(new OnFailureListener() { // from class: com.google.ads.interactivemedia.v3.internal.zzft
                            @Override // com.google.android.gms.tasks.OnFailureListener
                            public final /* synthetic */ void onFailure(Exception exc) {
                                zzfwVar.zzi(zzfkVar, exc);
                            }
                        }));
                    }
                    return arrayList;
                }
            }).continueWithTask(executorService, new Continuation() { // from class: com.google.ads.interactivemedia.v3.internal.zzfq
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task2) {
                    return this.zza.zzg(task2);
                }
            }).continueWith(executorService, new Continuation(this) { // from class: com.google.ads.interactivemedia.v3.internal.zzfr
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task2) {
                    return zzfw.zzo(task2);
                }
            });
            Integer num = this.zzg;
            return (List) Tasks.await(num == null ? Tasks.forResult(new ArrayList()) : Tasks.withTimeout(taskContinueWith, num.intValue(), TimeUnit.MILLISECONDS).addOnFailureListener(new OnFailureListener() { // from class: com.google.ads.interactivemedia.v3.internal.zzfs
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final /* synthetic */ void onFailure(Exception exc) {
                    this.zza.zzh(exc);
                }
            }));
        } catch (InterruptedException | ExecutionException unused) {
            return new ArrayList();
        }
    }

    public final /* synthetic */ Void zze(Task task) {
        this.zzc.trySetResult(this.zza);
        return null;
    }

    public final /* synthetic */ void zzf(zzfk zzfkVar, Exception exc) {
        zzm(zzfkVar);
        zzn(InstrumentationData.Method.INIT, zzp(zzfkVar, exc));
    }

    public final /* synthetic */ void zzh(Exception exc) {
        zzn(InstrumentationData.Method.COLLECT_SIGNALS, exc);
    }

    public final /* synthetic */ void zzi(zzfk zzfkVar, Exception exc) {
        zzm(zzfkVar);
        zzn(InstrumentationData.Method.COLLECT_SIGNALS, zzp(zzfkVar, exc));
    }
}
