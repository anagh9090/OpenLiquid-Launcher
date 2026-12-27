package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.lB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0902lB extends Wu {

    /* renamed from: l, reason: collision with root package name */
    public final C1034oB f12916l;

    /* renamed from: m, reason: collision with root package name */
    public Wu f12917m;

    public C0902lB(C1078pB c1078pB) {
        super(1);
        this.f12916l = new C1034oB(c1078pB);
        this.f12917m = b();
    }

    @Override // com.google.android.gms.internal.ads.Wu
    public final byte a() {
        Wu wu = this.f12917m;
        if (wu != null) {
            byte a6 = wu.a();
            if (!this.f12917m.hasNext()) {
                this.f12917m = b();
            }
            return a6;
        }
        throw new NoSuchElementException();
    }

    public final C1121qA b() {
        C1034oB c1034oB = this.f12916l;
        if (c1034oB.hasNext()) {
            return new C1121qA(c1034oB.next());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12917m != null;
    }
}
