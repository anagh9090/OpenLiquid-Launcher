package O;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.C1254tC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import w4.AbstractC2206c;

/* loaded from: classes.dex */
public class V implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2220k;

    /* renamed from: l, reason: collision with root package name */
    public int f2221l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f2222m;

    public /* synthetic */ V(int i6, Object obj) {
        this.f2220k = i6;
        this.f2222m = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2220k) {
            case 0:
                if (this.f2221l < ((ViewGroup) this.f2222m).getChildCount()) {
                    return true;
                }
                return false;
            case 1:
                int i6 = this.f2221l;
                C1254tC c1254tC = (C1254tC) this.f2222m;
                if (i6 >= c1254tC.f14237k.size() && !c1254tC.f14238l.hasNext()) {
                    return false;
                }
                return true;
            case 2:
                if (this.f2221l < ((w3.Q) this.f2222m).size()) {
                    return true;
                }
                return false;
            default:
                if (this.f2221l < ((AbstractC2206c) this.f2222m).c()) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2220k) {
            case 0:
                int i6 = this.f2221l;
                this.f2221l = i6 + 1;
                View childAt = ((ViewGroup) this.f2222m).getChildAt(i6);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                int i7 = this.f2221l;
                C1254tC c1254tC = (C1254tC) this.f2222m;
                ArrayList arrayList = c1254tC.f14237k;
                if (i7 < arrayList.size()) {
                    int i8 = this.f2221l;
                    this.f2221l = i8 + 1;
                    return arrayList.get(i8);
                }
                arrayList.add(c1254tC.f14238l.next());
                return next();
            case 2:
                int i9 = this.f2221l;
                this.f2221l = i9 + 1;
                return ((w3.Q) this.f2222m).valueAt(i9);
            default:
                if (hasNext()) {
                    int i10 = this.f2221l;
                    this.f2221l = i10 + 1;
                    return ((AbstractC2206c) this.f2222m).get(i10);
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2220k) {
            case 0:
                int i6 = this.f2221l - 1;
                this.f2221l = i6;
                ((ViewGroup) this.f2222m).removeViewAt(i6);
                return;
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ V(Iterable iterable, int i6) {
        this.f2220k = i6;
        this.f2222m = iterable;
        this.f2221l = 0;
    }
}
