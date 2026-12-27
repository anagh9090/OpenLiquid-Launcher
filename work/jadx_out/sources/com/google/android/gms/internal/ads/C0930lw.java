package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.lw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0930lw extends Ct implements Map {

    /* renamed from: l, reason: collision with root package name */
    public final Map f13051l;

    public C0930lw(Map map) {
        super(3);
        this.f13051l = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f13051l.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null && this.f13051l.containsKey(obj)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if (r0.hasNext() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r3.equals(((java.util.Map.Entry) r0.next()).getValue()) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x000d, code lost:
    
        if (r3 == null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r0.hasNext() == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001f, code lost:
    
        if (((java.util.Map.Entry) r0.next()).getValue() != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0038, code lost:
    
        return true;
     */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean containsValue(Object obj) {
        Iterator it = ((Ru) entrySet()).iterator();
        it.getClass();
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return At.A(this.f13051l.entrySet(), new Nv(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != null && At.x(obj, this)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final /* synthetic */ Object g() {
        return this.f13051l;
    }

    @Override // java.util.Map
    public final /* synthetic */ Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f13051l.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return At.b(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.f13051l;
        if (map.isEmpty()) {
            return true;
        }
        if (map.size() == 1 && map.containsKey(null)) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return At.A(this.f13051l.keySet(), new Nv(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f13051l.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f13051l.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f13051l.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.f13051l;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f13051l.values();
    }
}
