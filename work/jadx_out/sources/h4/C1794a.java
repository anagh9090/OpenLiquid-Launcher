package h4;

import com.bumptech.glide.d;
import com.google.android.gms.internal.ads.Im;
import i4.C1837b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import l4.AbstractC1894a;
import q4.m;
import r4.AbstractC2097b;

/* renamed from: h4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1794a implements InterfaceC1795b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21690k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f21691l;

    /* renamed from: m, reason: collision with root package name */
    public Object f21692m;

    public /* synthetic */ C1794a(int i6) {
        this.f21690k = i6;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.gms.internal.ads.Im, java.lang.Object] */
    private final boolean c(InterfaceC1795b interfaceC1795b) {
        AbstractC1894a.a(interfaceC1795b, "disposable is null");
        if (!this.f21691l) {
            synchronized (this) {
                try {
                    if (!this.f21691l) {
                        Im im = (Im) this.f21692m;
                        Im im2 = im;
                        if (im == null) {
                            ?? obj = new Object();
                            int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            obj.f8762a = numberOfLeadingZeros - 1;
                            obj.f8764c = (int) (0.75f * numberOfLeadingZeros);
                            obj.f8765d = new Object[numberOfLeadingZeros];
                            this.f21692m = obj;
                            im2 = obj;
                        }
                        im2.a(interfaceC1795b);
                        return true;
                    }
                } finally {
                }
            }
        }
        interfaceC1795b.b();
        return false;
    }

    private final boolean g(InterfaceC1795b interfaceC1795b) {
        Object obj;
        if (this.f21691l) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f21691l) {
                    return false;
                }
                Im im = (Im) this.f21692m;
                if (im != null) {
                    Object[] objArr = (Object[]) im.f8765d;
                    int i6 = im.f8762a;
                    int hashCode = interfaceC1795b.hashCode() * (-1640531527);
                    int i7 = (hashCode ^ (hashCode >>> 16)) & i6;
                    Object obj2 = objArr[i7];
                    if (obj2 != null) {
                        if (obj2.equals(interfaceC1795b)) {
                            im.b(i7, i6, objArr);
                            return true;
                        }
                        do {
                            i7 = (i7 + 1) & i6;
                            obj = objArr[i7];
                            if (obj == null) {
                            }
                        } while (!obj.equals(interfaceC1795b));
                        im.b(i7, i6, objArr);
                        return true;
                    }
                }
                return false;
            } finally {
            }
        }
    }

    public static void h(Im im) {
        if (im != null) {
            ArrayList arrayList = null;
            for (Object obj : (Object[]) im.f8765d) {
                if (obj instanceof InterfaceC1795b) {
                    try {
                        ((InterfaceC1795b) obj).b();
                    } catch (Throwable th) {
                        d.h0(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
            }
            if (arrayList != null) {
                if (arrayList.size() == 1) {
                    throw AbstractC2097b.a((Throwable) arrayList.get(0));
                }
                throw new C1837b(arrayList);
            }
        }
    }

    private final void i() {
        if (this.f21691l) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f21691l) {
                    return;
                }
                this.f21691l = true;
                Im im = (Im) this.f21692m;
                this.f21692m = null;
                h(im);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean a(InterfaceC1795b interfaceC1795b) {
        switch (this.f21690k) {
            case 0:
                return c(interfaceC1795b);
            default:
                if (!this.f21691l) {
                    synchronized (this) {
                        try {
                            if (!this.f21691l) {
                                LinkedList linkedList = (LinkedList) this.f21692m;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    this.f21692m = linkedList;
                                }
                                linkedList.add(interfaceC1795b);
                                return true;
                            }
                        } finally {
                        }
                    }
                }
                interfaceC1795b.b();
                return false;
        }
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        switch (this.f21690k) {
            case 0:
                i();
                return;
            default:
                if (!this.f21691l) {
                    synchronized (this) {
                        try {
                            if (!this.f21691l) {
                                this.f21691l = true;
                                LinkedList linkedList = (LinkedList) this.f21692m;
                                ArrayList arrayList = null;
                                this.f21692m = null;
                                if (linkedList != null) {
                                    Iterator it = linkedList.iterator();
                                    while (it.hasNext()) {
                                        try {
                                            ((InterfaceC1795b) it.next()).b();
                                        } catch (Throwable th) {
                                            d.h0(th);
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(th);
                                        }
                                    }
                                    if (arrayList != null) {
                                        if (arrayList.size() == 1) {
                                            throw AbstractC2097b.a((Throwable) arrayList.get(0));
                                        }
                                        throw new C1837b(arrayList);
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
        }
    }

    public void d() {
        if (this.f21691l) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f21691l) {
                    return;
                }
                Im im = (Im) this.f21692m;
                this.f21692m = null;
                h(im);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        switch (this.f21690k) {
            case 0:
                return this.f21691l;
            default:
                return this.f21691l;
        }
    }

    public final boolean f(InterfaceC1795b interfaceC1795b) {
        switch (this.f21690k) {
            case 0:
                return g(interfaceC1795b);
            default:
                boolean z5 = false;
                if (!this.f21691l) {
                    synchronized (this) {
                        try {
                            if (!this.f21691l) {
                                LinkedList linkedList = (LinkedList) this.f21692m;
                                if (linkedList != null && linkedList.remove(interfaceC1795b)) {
                                    z5 = true;
                                }
                            }
                        } finally {
                        }
                    }
                }
                return z5;
        }
    }

    public final boolean j(InterfaceC1795b interfaceC1795b) {
        switch (this.f21690k) {
            case 0:
                if (f(interfaceC1795b)) {
                    interfaceC1795b.b();
                    return true;
                }
                return false;
            default:
                if (f(interfaceC1795b)) {
                    ((m) interfaceC1795b).b();
                    return true;
                }
                return false;
        }
    }
}
