package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ot implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public final Iterator f9664k;

    /* renamed from: l, reason: collision with root package name */
    public Collection f9665l = null;

    /* renamed from: m, reason: collision with root package name */
    public Iterator f9666m = EnumC1411wu.f15241k;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Eu f9667n;

    public Ot(Eu eu) {
        this.f9667n = eu;
        this.f9664k = eu.f7934n.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f9664k.hasNext() && !this.f9666m.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f9666m.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f9664k.next();
            entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f9665l = collection;
            this.f9666m = collection.iterator();
        }
        return this.f9666m.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f9666m.remove();
        Collection collection = this.f9665l;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f9664k.remove();
        }
        Eu eu = this.f9667n;
        eu.f7935o--;
    }
}
