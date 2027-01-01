package com.explorestack.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class y4 implements AbstractMessage.BuilderParent {
    public AbstractMessage.BuilderParent a;
    public AbstractMessage.Builder b;
    public AbstractMessage c;
    public boolean d;

    public y4(AbstractMessage abstractMessage, AbstractMessage.BuilderParent builderParent, boolean z) {
        Charset charset = w3.a;
        abstractMessage.getClass();
        this.c = abstractMessage;
        this.a = builderParent;
        this.d = z;
    }

    public final AbstractMessage a() {
        this.d = true;
        return d();
    }

    public final void b() {
        AbstractMessage abstractMessage = this.c;
        this.c = (AbstractMessage) (abstractMessage != null ? abstractMessage.getDefaultInstanceForType() : this.b.getDefaultInstanceForType());
        AbstractMessage.Builder builder = this.b;
        if (builder != null) {
            builder.dispose();
            this.b = null;
        }
        g();
    }

    public final AbstractMessage.Builder c() {
        if (this.b == null) {
            AbstractMessage.Builder builder = (AbstractMessage.Builder) this.c.newBuilderForType(this);
            this.b = builder;
            builder.mergeFrom((Message) this.c);
            this.b.markClean();
        }
        return this.b;
    }

    public final AbstractMessage d() {
        if (this.c == null) {
            this.c = (AbstractMessage) this.b.buildPartial();
        }
        return this.c;
    }

    public final MessageOrBuilder e() {
        AbstractMessage.Builder builder = this.b;
        return builder != null ? builder : this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public final void f(AbstractMessage abstractMessage) {
        if (this.b == null) {
            Message message = this.c;
            if (message == message.getDefaultInstanceForType()) {
                this.c = abstractMessage;
            } else {
                c().mergeFrom((Message) abstractMessage);
            }
        } else {
            c().mergeFrom((Message) abstractMessage);
        }
        g();
    }

    public final void g() {
        AbstractMessage.BuilderParent builderParent;
        if (this.b != null) {
            this.c = null;
        }
        if (!this.d || (builderParent = this.a) == null) {
            return;
        }
        builderParent.markDirty();
        this.d = false;
    }

    public final void h(AbstractMessage abstractMessage) {
        Charset charset = w3.a;
        abstractMessage.getClass();
        this.c = abstractMessage;
        AbstractMessage.Builder builder = this.b;
        if (builder != null) {
            builder.dispose();
            this.b = null;
        }
        g();
    }

    @Override // com.explorestack.protobuf.AbstractMessage.BuilderParent
    public final void markDirty() {
        g();
    }
}
