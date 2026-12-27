package Z2;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class j implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public l f4352k;

    /* renamed from: l, reason: collision with root package name */
    public l f4353l = null;

    /* renamed from: m, reason: collision with root package name */
    public int f4354m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f4355n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4356o;

    public j(m mVar, int i6) {
        this.f4356o = i6;
        this.f4355n = mVar;
        this.f4352k = mVar.f4374p.f4362n;
        this.f4354m = mVar.f4373o;
    }

    public final Object a() {
        return b();
    }

    public final l b() {
        l lVar = this.f4352k;
        m mVar = this.f4355n;
        if (lVar != mVar.f4374p) {
            if (mVar.f4373o == this.f4354m) {
                this.f4352k = lVar.f4362n;
                this.f4353l = lVar;
                return lVar;
            }
            throw new ConcurrentModificationException();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4352k != this.f4355n.f4374p) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f4356o) {
            case 1:
                return b().f4364p;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        l lVar = this.f4353l;
        if (lVar != null) {
            m mVar = this.f4355n;
            mVar.c(lVar, true);
            this.f4353l = null;
            this.f4354m = mVar.f4373o;
            return;
        }
        throw new IllegalStateException();
    }
}
