package O;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import w4.AbstractC2212i;

/* renamed from: O.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0091y implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f2294k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public Iterator f2295l;

    public C0091y(V v5) {
        this.f2295l = v5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2295l.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        ViewGroup viewGroup;
        Object next = this.f2295l.next();
        View view = (View) next;
        V v5 = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            v5 = new V(0, viewGroup);
        }
        ArrayList arrayList = this.f2294k;
        if (v5 != null && v5.hasNext()) {
            arrayList.add(this.f2295l);
            this.f2295l = v5;
            return next;
        }
        while (!this.f2295l.hasNext() && !arrayList.isEmpty()) {
            if (!arrayList.isEmpty()) {
                this.f2295l = (Iterator) arrayList.get(AbstractC2212i.p0(arrayList));
                if (!arrayList.isEmpty()) {
                    arrayList.remove(AbstractC2212i.p0(arrayList));
                } else {
                    throw new NoSuchElementException("List is empty.");
                }
            } else {
                throw new NoSuchElementException("List is empty.");
            }
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
