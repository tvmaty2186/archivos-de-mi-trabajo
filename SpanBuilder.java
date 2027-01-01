package com.aliyun.sls.android.ot;

import com.aliyun.sls.android.ot.context.ContextManager;
import com.aliyun.sls.android.ot.utils.IdGenerator;
import com.aliyun.sls.android.ot.utils.TimeUtils;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class SpanBuilder {
    private Span parent;
    private final String spanName;
    private final ISpanProcessor spanProcessor;
    private final ISpanProvider spanProvider;
    private boolean active = false;
    private SpanKind kind = SpanKind.CLIENT;
    private final List<Attribute> attributes = new CopyOnWriteArrayList();
    private final Resource resource = new Resource();
    private Long start = null;

    public SpanBuilder(String str, ISpanProcessor iSpanProcessor, ISpanProvider iSpanProvider) {
        this.spanName = str;
        this.spanProcessor = iSpanProcessor;
        this.spanProvider = iSpanProvider;
    }

    public SpanBuilder addAttribute(Attribute attribute) {
        this.attributes.add(attribute);
        return this;
    }

    public SpanBuilder addResource(Resource resource) {
        this.resource.merge(resource);
        return this;
    }

    public Span build() {
        List<Attribute> listProvideAttribute;
        RecordableSpan recordableSpan = new RecordableSpan(this.spanProcessor);
        recordableSpan.setName(this.spanName);
        recordableSpan.setSpanId(IdGenerator.generateSpanId());
        Span spanActiveSpan = this.parent;
        if (spanActiveSpan == null) {
            spanActiveSpan = ContextManager.INSTANCE.activeSpan();
        }
        if (spanActiveSpan != null) {
            recordableSpan.setTraceId(spanActiveSpan.getTraceId());
            recordableSpan.setParentSpanId(spanActiveSpan.getSpanId());
        } else {
            recordableSpan.setTraceId(IdGenerator.generateTraceId());
        }
        recordableSpan.setKind(this.kind);
        ISpanProvider iSpanProvider = this.spanProvider;
        if (iSpanProvider != null && (listProvideAttribute = iSpanProvider.provideAttribute()) != null) {
            recordableSpan.addAttribute(listProvideAttribute);
        }
        recordableSpan.addAttribute(this.attributes);
        Resource resource = Resource.getDefault();
        ISpanProvider iSpanProvider2 = this.spanProvider;
        if (iSpanProvider2 != null) {
            resource.merge(iSpanProvider2.provideResource());
        }
        resource.merge(this.resource);
        recordableSpan.addResource(resource);
        Long lNow = this.start;
        if (lNow == null) {
            lNow = TimeUtils.instance.now();
        }
        recordableSpan.setStart(lNow.longValue());
        if (this.active) {
            recordableSpan.scope = ContextManager.INSTANCE.makeCurrent(recordableSpan);
        }
        ContextManager.INSTANCE.setGlobalActiveSpan(recordableSpan);
        return recordableSpan;
    }

    public SpanBuilder setActive(boolean z) {
        this.active = z;
        return this;
    }

    public SpanBuilder setKind(SpanKind spanKind) {
        this.kind = spanKind;
        return this;
    }

    public SpanBuilder setParent(Span span) {
        this.parent = span;
        return this;
    }

    public SpanBuilder setStart(Long l) {
        this.start = l;
        return this;
    }

    public SpanBuilder addAttribute(List<Attribute> list) {
        this.attributes.addAll(list);
        return this;
    }
}
