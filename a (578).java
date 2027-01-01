package com.explorestack.protobuf;

import defpackage.iq5;
import defpackage.j2b;
import defpackage.m68;
import defpackage.zg0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements MessageLite.Builder {
    public static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        Charset charset = w3.a;
        iterable.getClass();
        if (iterable instanceof iq5) {
            List underlyingElements = ((iq5) iterable).getUnderlyingElements();
            iq5 iq5Var = (iq5) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (iq5Var.size() - size) + " is null.";
                    for (int size2 = iq5Var.size() - 1; size2 >= size; size2--) {
                        iq5Var.remove(size2);
                    }
                    j2b.o(str);
                    return;
                }
                if (obj instanceof ByteString) {
                    iq5Var.a((ByteString) obj);
                } else {
                    iq5Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof m68) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size3 = list.size();
        for (T t : iterable) {
            if (t == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                for (int size4 = list.size() - 1; size4 >= size3; size4--) {
                    list.remove(size4);
                }
                j2b.o(str2);
                return;
            }
            list.add(t);
        }
    }

    public static UninitializedMessageException newUninitializedMessageException(MessageLite messageLite) {
        return new UninitializedMessageException(messageLite);
    }

    public final String a(String str) {
        return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
    }

    public abstract a internalMergeFrom(b bVar);

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public boolean mergeDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        int i2 = inputStream.read();
        if (i2 == -1) {
            return false;
        }
        mergeFrom((InputStream) new defpackage.t1(inputStream, j.y(i2, inputStream)), a2Var);
        return true;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder
    public a mergeFrom(MessageLite messageLite) {
        if (mo387getDefaultInstanceForType().getClass().isInstance(messageLite)) {
            return internalMergeFrom((b) messageLite);
        }
        zg0.p("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public abstract a mergeFrom(InputStream inputStream, a2 a2Var);

    @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
    public boolean mergeDelimitedFrom(InputStream inputStream) {
        return mergeDelimitedFrom(inputStream, a2.a());
    }

    @Deprecated
    public static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        addAll((Iterable) iterable, (List) collection);
    }
}
