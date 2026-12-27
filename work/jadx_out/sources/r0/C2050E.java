package r0;

import android.database.Observable;

/* renamed from: r0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2050E extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC2051F) ((Observable) this).mObservers.get(size)).a();
        }
    }

    public final void c(int i6, int i7) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC2051F) ((Observable) this).mObservers.get(size)).d(i6, i7);
        }
    }

    public final void d(int i6, int i7, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC2051F) ((Observable) this).mObservers.get(size)).b(i6, i7, obj);
        }
    }

    public final void e(int i6, int i7) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC2051F) ((Observable) this).mObservers.get(size)).c(i6, i7);
        }
    }

    public final void f(int i6) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC2051F) ((Observable) this).mObservers.get(size)).e(i6);
        }
    }
}
