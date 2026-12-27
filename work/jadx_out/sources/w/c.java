package w;

import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import x.n;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public int f24421b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24422c;

    /* renamed from: d, reason: collision with root package name */
    public final e f24423d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public c f24424f;

    /* renamed from: i, reason: collision with root package name */
    public u.g f24426i;

    /* renamed from: a, reason: collision with root package name */
    public HashSet f24420a = null;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f24425h = Integer.MIN_VALUE;

    public c(e eVar, int i6) {
        this.f24423d = eVar;
        this.e = i6;
    }

    public final void a(c cVar) {
        b(cVar, 0, Integer.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i6, int i7, boolean z5) {
        if (cVar == null) {
            j();
            return true;
        }
        if (!z5 && !i(cVar)) {
            return false;
        }
        this.f24424f = cVar;
        if (cVar.f24420a == null) {
            cVar.f24420a = new HashSet();
        }
        HashSet hashSet = this.f24424f.f24420a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i6;
        this.f24425h = i7;
        return true;
    }

    public final void c(int i6, ArrayList arrayList, n nVar) {
        HashSet hashSet = this.f24420a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                x.h.b(((c) it.next()).f24423d, i6, arrayList, nVar);
            }
        }
    }

    public final int d() {
        if (!this.f24422c) {
            return 0;
        }
        return this.f24421b;
    }

    public final int e() {
        c cVar;
        if (this.f24423d.f24470h0 == 8) {
            return 0;
        }
        int i6 = this.f24425h;
        if (i6 != Integer.MIN_VALUE && (cVar = this.f24424f) != null && cVar.f24423d.f24470h0 == 8) {
            return i6;
        }
        return this.g;
    }

    public final c f() {
        int i6 = this.e;
        int a6 = u.f.a(i6);
        e eVar = this.f24423d;
        switch (a6) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return eVar.f24442K;
            case 2:
                return eVar.f24443L;
            case 3:
                return eVar.f24440I;
            case 4:
                return eVar.f24441J;
            default:
                throw new AssertionError(Up.u(i6));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f24420a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        if (this.f24424f != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0026. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0063 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(c cVar) {
        boolean z5;
        boolean z6;
        if (cVar != null) {
            int i6 = this.e;
            e eVar = cVar.f24423d;
            int i7 = cVar.e;
            if (i7 == i6) {
                if (i6 != 6 || (eVar.f24436E && this.f24423d.f24436E)) {
                    return true;
                }
            } else {
                switch (u.f.a(i6)) {
                    case 0:
                    case 7:
                    case 8:
                        break;
                    case 1:
                    case 3:
                        if (i7 != 2 && i7 != 4) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (eVar instanceof h) {
                            if (z5 || i7 == 8) {
                            }
                        } else {
                            return z5;
                        }
                        break;
                    case 2:
                    case 4:
                        if (i7 != 3 && i7 != 5) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (eVar instanceof h) {
                            if (z6 || i7 == 9) {
                            }
                        } else {
                            return z6;
                        }
                        break;
                    case 5:
                        if (i7 == 2 || i7 == 4) {
                        }
                        break;
                    case 6:
                        if (i7 == 6 || i7 == 8 || i7 == 9) {
                        }
                        break;
                    default:
                        throw new AssertionError(Up.u(i6));
                }
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f24424f;
        if (cVar != null && (hashSet = cVar.f24420a) != null) {
            hashSet.remove(this);
            if (this.f24424f.f24420a.size() == 0) {
                this.f24424f.f24420a = null;
            }
        }
        this.f24420a = null;
        this.f24424f = null;
        this.g = 0;
        this.f24425h = Integer.MIN_VALUE;
        this.f24422c = false;
        this.f24421b = 0;
    }

    public final void k() {
        u.g gVar = this.f24426i;
        if (gVar == null) {
            this.f24426i = new u.g(1);
        } else {
            gVar.c();
        }
    }

    public final void l(int i6) {
        this.f24421b = i6;
        this.f24422c = true;
    }

    public final String toString() {
        return this.f24423d.f24474j0 + ":" + Up.u(this.e);
    }
}
