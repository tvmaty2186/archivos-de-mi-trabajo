package com.aliyun.sls.android.ot.context;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.aliyun.sls.android.ot.Span;
import com.aliyun.sls.android.producer.utils.Utils;
import defpackage.yz0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum ContextManager {
    INSTANCE;

    private final SharedPreferences sharedPreferences;
    private final ThreadLocal<Context> THREAD_LOCAL_CONTEXT = new ThreadLocal<>();
    private final Map<Span, Context> CONTEXT_CACHE = new ConcurrentHashMap();
    private final AtomicReference<Span> GLOBAL_ACTIVE_SPAN = new AtomicReference<>();
    private final String startupTimestamp = String.valueOf(System.currentTimeMillis());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Context {
        Span span;

        public Context(Span span) {
            this.span = span;
        }
    }

    ContextManager() {
        android.content.Context context = Utils.getContext();
        if (context == null) {
            this.sharedPreferences = null;
        } else {
            this.sharedPreferences = context.getSharedPreferences("sls_cached_span", 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$makeCurrent$0(Context context, Context context2) throws IOException {
        this.THREAD_LOCAL_CONTEXT.set(context);
        this.CONTEXT_CACHE.remove(context2);
    }

    private void removeCachedSpan(List<String> list, int i2) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        for (int i3 = 0; i3 < i2; i3++) {
            editorEdit.remove(list.get(i3));
        }
        editorEdit.apply();
    }

    public Span activeSpan() {
        if (current() == null) {
            return null;
        }
        return current().span;
    }

    public Context current() {
        Context context = this.THREAD_LOCAL_CONTEXT.get();
        if (context != null) {
            return context;
        }
        Context context2 = new Context(null);
        this.THREAD_LOCAL_CONTEXT.set(context2);
        return context2;
    }

    public Span getGlobalActiveSpan() {
        return this.GLOBAL_ACTIVE_SPAN.get();
    }

    public Span getLastGlobalActiveSpan() {
        Map<String, ?> all;
        Set<String> stringSet;
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(all.keySet());
        Collections.sort(arrayList);
        if (arrayList.size() == 1) {
            stringSet = this.sharedPreferences.getStringSet((String) arrayList.get(0), null);
        } else if (arrayList.contains(this.startupTimestamp)) {
            int iIndexOf = arrayList.indexOf(this.startupTimestamp) - 1;
            SharedPreferences sharedPreferences2 = this.sharedPreferences;
            if (iIndexOf >= 0) {
                Set<String> stringSet2 = sharedPreferences2.getStringSet((String) arrayList.get(iIndexOf), null);
                removeCachedSpan(arrayList, iIndexOf);
                stringSet = stringSet2;
            } else {
                stringSet = sharedPreferences2.getStringSet((String) arrayList.get(0), null);
            }
        } else {
            Set<String> stringSet3 = this.sharedPreferences.getStringSet((String) yz0.e(1, arrayList), null);
            removeCachedSpan(arrayList, arrayList.size() - 1);
            stringSet = stringSet3;
        }
        if (stringSet == null) {
            return null;
        }
        CachedSpan cachedSpan = new CachedSpan();
        for (String str : stringSet) {
            if (str.contains("t:")) {
                cachedSpan.setTraceId(str.split(":")[1]);
            } else if (str.contains("s:")) {
                cachedSpan.setSpanId(str.split(":")[1]);
            } else if (str.contains("p:")) {
                String str2 = str.split(":").length > 1 ? str.split(":")[1] : null;
                if (!TextUtils.isEmpty(str2)) {
                    cachedSpan.setParentSpanId(str2);
                }
            }
        }
        return cachedSpan;
    }

    public Scope makeCurrent(Span span) {
        final Context context = this.CONTEXT_CACHE.get(span);
        if (context == null) {
            context = new Context(span);
            this.CONTEXT_CACHE.put(span, context);
        }
        final Context contextCurrent = current();
        if (contextCurrent == context) {
            return NoopScope.INSTANCE;
        }
        this.THREAD_LOCAL_CONTEXT.set(context);
        return new Scope() { // from class: com.aliyun.sls.android.ot.context.a
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                this.a.lambda$makeCurrent$0(contextCurrent, context);
            }
        };
    }

    public void setGlobalActiveSpan(Span span) {
        this.GLOBAL_ACTIVE_SPAN.set(span);
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putStringSet(this.startupTimestamp, new HashSet<String>(span) { // from class: com.aliyun.sls.android.ot.context.ContextManager.1
            final /* synthetic */ Span val$span;

            {
                this.val$span = span;
                add(ContextManager.this.startupTimestamp);
                add("t:" + span.getTraceId());
                add("s:" + span.getSpanId());
                StringBuilder sb = new StringBuilder("p:");
                sb.append(TextUtils.isEmpty(span.getParentSpanId()) ? "" : span.getParentSpanId());
                add(sb.toString());
            }
        }).apply();
    }

    public void update(Span span) {
        current().span = span;
    }
}
