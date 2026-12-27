package androidx.lifecycle;

import android.os.Looper;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0195l;
import java.util.Map;
import java.util.Objects;
import k0.AbstractC1854a;
import n.C1966b;
import o.C1976c;
import o.C1977d;
import o.C1979f;

/* loaded from: classes.dex */
public class x {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f6303k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f6304a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final C1979f f6305b = new C1979f();

    /* renamed from: c, reason: collision with root package name */
    public int f6306c = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6307d;
    public volatile Object e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f6308f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6309h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6310i;

    /* renamed from: j, reason: collision with root package name */
    public final A3.h f6311j;

    public x() {
        Object obj = f6303k;
        this.f6308f = obj;
        this.f6311j = new A3.h(26, this);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        C1966b.o0().f23111o.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
        } else {
            throw new IllegalStateException(AbstractC1854a.o("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(w wVar) {
        if (wVar.f6300l) {
            if (!wVar.d()) {
                wVar.b(false);
                return;
            }
            int i6 = wVar.f6301m;
            int i7 = this.g;
            if (i6 < i7) {
                wVar.f6301m = i7;
                R0.f fVar = wVar.f6299k;
                Object obj = this.e;
                fVar.getClass();
                if (((r) obj) != null) {
                    DialogInterfaceOnCancelListenerC0195l dialogInterfaceOnCancelListenerC0195l = (DialogInterfaceOnCancelListenerC0195l) fVar.f2873l;
                    if (dialogInterfaceOnCancelListenerC0195l.f6150h0) {
                        View O5 = dialogInterfaceOnCancelListenerC0195l.O();
                        if (O5.getParent() == null) {
                            if (dialogInterfaceOnCancelListenerC0195l.f6154l0 != null) {
                                if (androidx.fragment.app.B.A(3)) {
                                    Objects.toString(dialogInterfaceOnCancelListenerC0195l.f6154l0);
                                }
                                dialogInterfaceOnCancelListenerC0195l.f6154l0.setContentView(O5);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                }
            }
        }
    }

    public final void c(w wVar) {
        if (this.f6309h) {
            this.f6310i = true;
            return;
        }
        this.f6309h = true;
        do {
            this.f6310i = false;
            if (wVar != null) {
                b(wVar);
                wVar = null;
            } else {
                C1979f c1979f = this.f6305b;
                c1979f.getClass();
                C1977d c1977d = new C1977d(c1979f);
                c1979f.f23245m.put(c1977d, Boolean.FALSE);
                while (c1977d.hasNext()) {
                    b((w) ((Map.Entry) c1977d.next()).getValue());
                    if (this.f6310i) {
                        break;
                    }
                }
            }
        } while (this.f6310i);
        this.f6309h = false;
    }

    public final void d(R0.f fVar) {
        Object obj;
        a("observeForever");
        w wVar = new w(this, fVar);
        C1979f c1979f = this.f6305b;
        C1976c c6 = c1979f.c(fVar);
        if (c6 != null) {
            obj = c6.f23237l;
        } else {
            C1976c c1976c = new C1976c(fVar, wVar);
            c1979f.f23246n++;
            C1976c c1976c2 = c1979f.f23244l;
            if (c1976c2 == null) {
                c1979f.f23243k = c1976c;
                c1979f.f23244l = c1976c;
            } else {
                c1976c2.f23238m = c1976c;
                c1976c.f23239n = c1976c2;
                c1979f.f23244l = c1976c;
            }
            obj = null;
        }
        w wVar2 = (w) obj;
        if (!(wVar2 instanceof LiveData$LifecycleBoundObserver)) {
            if (wVar2 != null) {
                return;
            }
            wVar.b(true);
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    public final void e(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
